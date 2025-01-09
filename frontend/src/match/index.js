import '../static/css/match/match.css';
import Board from './Board.js';
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import tokenService from '../services/token.service.js';
import PlayerPOV from "./PlayerPOV.js";
import { exitPlayerFromMatch} from '../util/auxiliaryAPICalls.js';
import MatchInfo from './MatchInfo.js';
import retrieveUserIsPlaying from '../util/navigateToRightPlace.js';
import getIdFromUrl from '../util/getIdFromUrl.js';
import LoserNotification from './LoserNotification.js';
import WinnerNotification from './WinnerNotification.js';
import { beautifyEnergy } from './MatchLogic/utils';
import PlayerSelection from './PlayerSelection.js';
import Chat from './Chat.js';
import Clock from './Clock.js';
import { makeEnergyMessage, getMessagesOfMatch, spectateMatch} from '../util/auxiliaryAPICalls.js';
import HintMessage from '../util/Hint.js';
import updateMatchState from './MatchLogic/updateMatchState.js';
import useEnhancedInterval from '../util/useEnhancedInterval.js';
import getErrorModal from '../util/getErrorModal.js';

export default function MatchApp() {

    const listOfEnergies = ["ACCELERATION", "BRAKE", "REVERSE", "EXTRA_GAS"]

    const { matchId } = useParams();
    const page = getIdFromUrl(1);
    const isPlaying = getIdFromUrl(3) === "spectate" ? false : true;

    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const currentUser = tokenService.getUser();

    //Estado para la partida y los mensajes del chat
    const [match, setMatch] = useState(null);
    const [chat, setChat] = useState([]);

    //Estado para la carta seleccionada en el momento
    const [selectedCard, setSelectedCard] = useState(null);

    //Estados para la visualización de contringantes
    const [autoWatch, setAutoWatch] = useState(true)
    const [playerSelected, setPlayerSelected] = useState(null);

    //Estados para controlar las jugadas
    const [isEnergySelected, setIsEnergySelected] = useState(false);
    const [legalMoves, setLegalMoves] = useState([]);

    //Estados para manejar los modales
    const [isExitModalOpen, setIsExitModalOpen] = useState(false);
    const [isCreatorExitModalOpen, setIsCreatorExitModalOpen] = useState(false);
    const [isLoserScreenVisible, setIsLoserScreenVisible] = useState(false);
    const [isWinnerScreenVisible, setIsWinnerScreenVisible] = useState(false);
    const [moveSelectedForJumpingTeammate, setMoveSelectedForJumpingTeammate] = useState(null);

    //Estado para el mensaje de ayuda
    const [isHintVisible, setIsHintVisible] = useState(false)

    //Estados para la gestión de errores
    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)

    //Funciones anónimas para controlar los modales
    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const toggleCreatorExitModal = () => setIsCreatorExitModalOpen(!isCreatorExitModalOpen);
    const toggleJumpTeammateModal = (move) => setMoveSelectedForJumpingTeammate(moveSelectedForJumpingTeammate ? null : move)

    const toggleEnergySelectedNoValue = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedWithValue = (energyUsed) => {
        makeEnergyMessage(match, energyUsed).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});;
        toggleEnergySelectedNoValue();
    };

    useEnhancedInterval(() => { 
        if(!isErrorVisible){
            updateMatchState([match, setMatch], matchId, jwt, currentUser.id, isPlaying)
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) }) 

            getMessagesOfMatch(matchId).then((c) => { setChat(c) })
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) }) 
        }
        
    }, 1000)
    
    useEffect(() => {
        retrieveUserIsPlaying(navigate, matchId, page, !isPlaying);
        if (!isPlaying) {
            spectateMatch(matchId,currentUser.id).catch((errMsg) => { navigate('/dashboard/active')})
        }
    }, []);

    useEffect(() => {
        if(match && !playerSelected){
            setPlayerSelected(match.playerPlaying)
        }
    }, [match])

    useEffect(() => {        
        if (!selectedCard) {
            setLegalMoves([]);
        } else if(match){
            const moves = match.getLegalPositions(match.playerPlaying.energyUsing === "REVERSE");
            const ownPlayer = match.getPlayerById(match.idOfActualPlayer)
            if(moves.length === 0 && ownPlayer.placed.length === 0 && ownPlayer.energy > 0 && match.round > 2){
                setIsHintVisible(true)
            } else {
                setIsHintVisible(false)
            }

            setLegalMoves(moves);
        }
    }, [selectedCard]);

    if (match && isPlaying && !isLoserScreenVisible && match.losers.find((p) => p.id == match.idOfActualPlayer)) {
        setIsLoserScreenVisible(true);
    } else if(match && isPlaying && !isWinnerScreenVisible && match.winners.find((p) => p.id == match.idOfActualPlayer)){
        setIsLoserScreenVisible(false);
        setIsWinnerScreenVisible(true);
    }

    const handlePlaceCard = async (pos, rotation, needsJumpTeammateEnergy) => {
        if(!needsJumpTeammateEnergy){
            const ownPlayer = match.getPlayerById(match.idOfActualPlayer);

            const card = selectedCard.clone();
            
            const indexOfCard = ownPlayer.hand.indexOf(selectedCard);
            if (indexOfCard > -1) {
                ownPlayer.hand.splice(indexOfCard, 1);
            }
            card.rotation = rotation * 90;
    
            match.makeMove(match.idOfActualPlayer, pos, card, true).catch((errMsg) => {setMessage(errMsg); setIsErrorVisible(true)})
            setSelectedCard(null);
            setLegalMoves([]);
        } else {
            toggleJumpTeammateModal([pos, rotation])
        }
        
        
    };

    async function handleClickExit() {
        await exitPlayerFromMatch(match, match.idOfActualPlayer)
        .then(() => navigate('/dashboard/active'))
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
        toggleExitModal();
    }

    async function handleMakeMoveJumping(){
        makeEnergyMessage(match, "JUMP_TEAMMATE").catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
        toggleJumpTeammateModal()
        handlePlaceCard(moveSelectedForJumpingTeammate[0], moveSelectedForJumpingTeammate[1], false)
    }

    const energyOptions = listOfEnergies.map((energy) => {
        if(isPlaying){
            if(match && ((energy === "REVERSE" && match.getLegalPositions(true).length === 0) || energy !== "REVERSE" && match.getLegalPositions(false) === 0)){ 
                return <Button key={energy} color="danger" style={{cursor: "default"}}>{beautifyEnergy(energy)}</Button>
            } else {
                return <Button key={energy} color="success" onClick={() => toggleEnergySelectedWithValue(energy)}>{beautifyEnergy(energy)}</Button>
            }
        } else {
            return <></>
        }
        
    })

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
        <>  
            {errorModal}
            <>
                <LoserNotification isVisible={ isLoserScreenVisible } setIsVisible = { setIsLoserScreenVisible } handleExit={ () => { navigate('/dashboard/active')} } handleSpectate={ () => { navigate("/match/" + matchId + "/spectate") } } />
                <WinnerNotification isVisible={ isWinnerScreenVisible } handleExit={ () => navigate('/dashboard/active') }/>
            </>
            <div className='match-page-container'>
                <div className='match-status-container'>
                    <HintMessage isVisible={isHintVisible} title={"Hey!"} body={"You should be using reverse now ;)"}/>
                    {match && ( 
                    <>
                        <PlayerSelection match={match} playerSelectedState={[playerSelected, setPlayerSelected]} autoWatchState={[autoWatch, setAutoWatch]}/>
                        <Chat matchId={matchId} chat={chat}/>
                        <Clock player={isPlaying ? match.getPlayerById(match.idOfActualPlayer) : null} match={match}/>
                    </>)}
                </div>
                <div className="main-info-match-container">
                    {match && (
                        <>
                            <div style={{height: "20px", width: "100%"}}/>
                            <PlayerPOV 
                                isModifiable={false} 
                                player={autoWatch ? match.playerPlaying : playerSelected} 
                                isVisible={autoWatch ? match.playerPlaying.id !== match.idOfActualPlayer : playerSelected.id !== match.idOfActualPlayer} 
                                match={match}
                            />
                            <div style={{height: "20px", width: "100%"}}/>
                            <Board 
                                size={match.size} 
                                cards={match.board} 
                                legalMoves={legalMoves} 
                                onPlaceCard={handlePlaceCard} 
                            />
                            <div style={{height: "20px", width: "100%"}}/>
                            <PlayerPOV 
                                isModifiable={ match.playerPlaying.id === match.idOfActualPlayer } 
                                player={ isPlaying ? match.getPlayerById(match.idOfActualPlayer) : match.playerPlaying } 
                                selectedCardState={[selectedCard, setSelectedCard]}
                                onSelectEnergy={toggleEnergySelectedNoValue} 
                                isVisible={ isPlaying }  
                                match={ match }
                            />
                        </>
                    )}
                </div>
                <div className='match-status-container'>
                    {match && (
                        <>
                            <MatchInfo match={match} />
                            <div className="button-match-container">
                                <Button 
                                    outline 
                                    color="danger" 
                                    className="button-bottom"
                                    onClick={match.creator && match.creator.id === match.idOfActualPlayer ? toggleCreatorExitModal : toggleExitModal}>
                                Exit match
                                </Button>  
                            </div>
                        </>)}
                </div>

            </div>

            <Modal isOpen={isEnergySelected} toggle={toggleEnergySelectedNoValue}>
                <ModalHeader toggle={toggleEnergySelectedNoValue}>Energy selected</ModalHeader>
                <ModalBody>
                    You have selected the energy card
                </ModalBody>
                <ModalFooter>
                    {energyOptions}
                </ModalFooter>
            </Modal>


            <Modal isOpen={isExitModalOpen} toggle={toggleExitModal}>
                <ModalBody>
                    { isPlaying ? 
                        "If you leave, this match will be saved as lost. Do you still want to leave?" :
                        "Are you sure you want to leave spectating this match?"}
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={() => isPlaying? handleClickExit():navigate('/dashboard/active')}>Yes, leave</Button>
                    <Button color="secondary" onClick={toggleExitModal}>Cancel</Button>
                </ModalFooter>
            </Modal>
            <Modal isOpen={isCreatorExitModalOpen} toggle={toggleCreatorExitModal}>
                <ModalBody>
                    As the creator, if you leave now, this match will be deleted for everyone. Do you really want to leave?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleClickExit}>Yes, leave</Button>
                    <Button color="secondary" onClick={toggleCreatorExitModal}>Cancel</Button>
                </ModalFooter>
            </Modal>
            <Modal isOpen={moveSelectedForJumpingTeammate} toggle={toggleJumpTeammateModal}>
                <ModalBody>
                    You are about to jump your teammate, that will lead to using your energy. Do you want to continue?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleMakeMoveJumping}>Yes, proceed</Button>
                    <Button color="secondary" onClick={toggleJumpTeammateModal}>Cancel</Button>
                </ModalFooter>
            </Modal>
        </>
        
    );
}