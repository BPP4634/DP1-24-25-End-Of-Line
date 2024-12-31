import '../static/css/match/match.css';
import Board from './Board.js';
import { useState, useEffect } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import useIntervalFetchState from '../util/useIntervalFetchState.js'
import tokenService from '../services/token.service.js';
import PlayerPOV from "./PlayerPOV.js";
import { exitPlayerFromMatch, sendMovesToBackend, useMatch } from './MatchLogic/useMatch';
import MatchInfo from './MatchInfo.js';
import retrieveUserIsPlaying from '../util/navigateToRightPlace.js';
import { mod } from './MatchLogic/utils';
import getIdFromUrl from '../util/getIdFromUrl.js';
import LoserNotification from './LoserNotification.js';
import WinnerNotification from './WinnerNotification.js';
import { beautifyEnergy } from './MatchLogic/utils';
import PlayerSelection from './PlayerSelection.js';
import Chat from './Chat.js';
import Clock from './Clock.js';
import { getAllCardsPlaced, getAllInfoFromPlayer, makeEnergyMessage} from './MatchLogic/useMatch';
import { Match } from './MatchLogic/match.js';
import HintMessage from '../util/Hint.js';
import updateMatchState from './MatchLogic/updateMatchState.js';

//TODO: COMPLEJO E IMPORTANTE: EVITAR QUE SE REFRESQUE TANTAS VECES LA PÁGINA

export default function MatchApp() {

    const listOfEnergies = ["ACCELERATION", "BRAKE", "REVERSE", "EXTRA_GAS"]

    const { matchId } = useParams();
    const page = getIdFromUrl(1);
    const isPlaying = getIdFromUrl(3) === "spectate" ? false : true;

    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const currentUser = tokenService.getUser();

    const props = useLocation()
    const initialMatch = props.state ? 
                            props.state.match : 
                            null;

    //Estado para la partida
    const [match, setMatch] = useState(null);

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

    //Estado para el mensaje de ayuda
    const [isHintVisible, setIsHintVisible] = useState(false)

    //Funciones anónimas para controlar los modales
    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const toggleCreatorExitModal = () => setIsCreatorExitModalOpen(!isCreatorExitModalOpen);

    const toggleEnergySelectedNoValue = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedWithValue = (energyUsed) => {
        makeEnergyMessage(match, energyUsed);
        toggleEnergySelectedNoValue();
    };

    const [matchAutoRefresh, setMatchAutoRefresh] = useState(true)
    
    useEffect(() => {
        if(matchAutoRefresh){
            updateMatchState([match, setMatch], matchId, jwt, currentUser.id, isPlaying)
            setTimeout(() => {
                setMatchAutoRefresh(false);
                setTimeout(() => {
                    setMatchAutoRefresh(true);
                }, 500);
            }, 500);
        }
    }, [matchAutoRefresh])
    
    useEffect(() => {
        retrieveUserIsPlaying(navigate, matchId, page, !isPlaying);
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
    } else if(match && isPlaying && !isWinnerScreenVisible && match.winner && match.winner.id == match.idOfActualPlayer){
        setIsWinnerScreenVisible(true);
    }

    const handlePlaceCard = async (pos, rotation) => {
        const card = selectedCard.clone();
        const ownPlayer = match.getPlayerById(match.idOfActualPlayer);
        const indexOfCard = ownPlayer.hand.indexOf(selectedCard);
        if (indexOfCard > -1) {
            ownPlayer.hand.splice(indexOfCard, 1);
        }
        card.rotation = mod(rotation - 2, 4) * 90;

        match.makeMove(match.idOfActualPlayer, pos, card, true);
        setSelectedCard(null);
        setLegalMoves([]);
    };

    async function handleClickExit() {
        const response = exitPlayerFromMatch(match, match.idOfActualPlayer)
        if(response === 200){
            navigate('/dashboard/active')
        }
        toggleExitModal();
    }

    const energyOptions = listOfEnergies.map((energy) => {
        return <Button color="success" onClick={() => toggleEnergySelectedWithValue(energy)}>{beautifyEnergy(energy)}</Button>
    })

    return (
        <>  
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
                        <Chat match={match} />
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
        </>
        
    );
}