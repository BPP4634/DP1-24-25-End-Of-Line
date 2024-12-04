import '../static/css/match/match.css';
import Board from './Board.js';
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import tokenService from '../services/token.service.js';
import PlayerPOV from "./PlayerPOV.js";
import { useMatch } from './MatchLogic/useMatch';
import MatchInfo from './MatchInfo.js';
import retrieveUserIsPlaying from '../util/navigateToRightPlace.js';
import { mod } from './MatchLogic/utils';
import getIdFromUrl from '../util/getIdFromUrl.js';
import youDied from '../static/images/loseScreen/youDied.png';
import respawn from '../static/images/loseScreen/respawn.png';
import tittle from '../static/images/loseScreen/tittleScreen.png';
import critic from '../static/audios/critic.mp3';
import minecraft from '../static/audios/minecraft.mp3';


export default function Match() {
    const { matchId } = useParams();
    const page = getIdFromUrl(1);

    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const currentUser = tokenService.getUser();

    const [selectedCard, setSelectedCard] = useState(null);
    const [isEnergySelected, setIsEnergySelected] = useState(false);
    const [legalMoves, setLegalMoves] = useState([]);
    const [isExitModalOpen, setIsExitModalOpen] = useState(false);
    const [isExitModalLostOpen, setIsExitModalLostOpen] = useState(false);
    const [isCreatorExitModalOpen, setIsCreatorExitModalOpen] = useState(false);
    const [isLoseScreenVisible, setIsLoseScreenVisible] = useState(false);

    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const toggleExitModalLost = () => setIsExitModalLostOpen(!isExitModalLostOpen);
    const toggleCreatorExitModal = () => setIsCreatorExitModalOpen(!isCreatorExitModalOpen);

    const toggleEnergySelectedFailure = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedSuccess = () => {
        makeEnergyMessage();
        toggleEnergySelectedFailure();
    };

    const match = useMatch({ matchId: matchId, ownPlayerId: currentUser.id });
    const minecraftSound = new Audio(critic);
    const minecraftSong = new Audio(minecraft);

    useEffect(() => {
        if (!match || !selectedCard) {
            if (!selectedCard) {
                setLegalMoves([]);
            }
            return;
        }
        const moves = match.getLegalPositions(currentUser.id);
        if (moves.length === 0) {
            setIsLoseScreenVisible(true);
        } else {
            setIsLoseScreenVisible(false);
        }
    }, [match, selectedCard, currentUser.id]);

    useEffect(() => {
        if (isLoseScreenVisible) {
            minecraftSound.play();
            minecraftSong.play();
        }
    }, [isLoseScreenVisible]);

    const spectate = () => {
        setIsLoseScreenVisible(false);
    };

    const handlePlaceCard = async (pos, rotation) => {
        const card = selectedCard.clone();
        const ownPlayer = match.getPlayerById(currentUser.id);
        const indexOfCard = ownPlayer.hand.indexOf(selectedCard);
        if (indexOfCard > -1) {
            ownPlayer.hand.splice(indexOfCard, 1);
        }
        card.rotation = mod(rotation - 2, 4) * 90;

        match.makeMove(currentUser.id, pos, card, true);
        setSelectedCard(null);
        setLegalMoves([]);
    };

    async function makeEnergyMessage(energyType) {
        console.log("TODO: Petición de usar energía");
    }

    useEffect(() => {
        retrieveUserIsPlaying(navigate, jwt, matchId, page);
    });

    async function handleClickExit() {
        const response = await fetch("/api/v1/matches/" + matchId + "/users/" + currentUser.id, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        });

        if (response.status === 200) {
            navigate('/dashboard/active');
        } else {
            window.alert("Invalid exit from match");
        }
        toggleExitModal();
    }

    async function handleClickExitLost() {
        const response = await fetch("/api/v1/matches/" + matchId + "/users/" + currentUser.id, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        });

        if (response.status === 200) {
            navigate('/dashboard/active');
        } else {
            window.alert("Invalid exit from match");
        }
        toggleExitModalLost();
    }

    return (
        <>
            <div className='match-page-container'>
                <div className='match-status-container' />
                <div className="main-info-match-container">
                    {match && (
                        <>
                            <br />
                            <PlayerPOV 
                                isModifiable={false} 
                                player={match.playerPlaying} 
                                isVisible={match.playerPlaying.id !== currentUser.id} 
                            />
                            <br />
                            <Board 
                                size={match.size} 
                                cards={match.board} 
                                legalMoves={legalMoves} 
                                onPlaceCard={handlePlaceCard} 
                            />
                            <br />
                            <PlayerPOV 
                                isModifiable={ match.playerPlaying.id === currentUser.id } 
                                player={match.getPlayerById(currentUser.id)} 
                                selectedCard={selectedCard} 
                                onSelectCard={setSelectedCard} 
                                onSelectEnergy={toggleEnergySelectedFailure} 
                                isVisible={true}  
                                match={match}
                            />
                            <div className="button-match-container">
                                <Button 
                                    outline 
                                    color="danger" 
                                    className="button-bottom"
                                    onClick={match.creator && match.creator.username === currentUser.username ? toggleCreatorExitModal : toggleExitModal}
                                >
                                    Exit match
                                </Button>
                            </div>
                        </>
                    )}
                </div>
                <div className='match-status-container'>
                    {match && <MatchInfo match={match} />}
                </div>
                <div 
                    id="lose-screen" 
                    style={{
                        visibility: isLoseScreenVisible? "visible":"hidden",
                        position: "fixed",
                        top: 0,
                        left: 0,
                        width: "100vw",
                        height: "100vh",
                        backgroundColor: "rgba(255, 0, 0, 0.7)",
                        display: "flex",
                        flexDirection: "column", 
                        alignItems: "center", 
                        justifyContent: "center", 
                        zIndex: 1000}}>
                    <img src={youDied}style={{ marginBottom: "100px", width:"17%" }} />
                    <div style={{ display: "flex", flexDirection: "column", alignItems: "center", gap: "20px" }}>
                        <img src={respawn} style={{ cursor: "pointer", width:"135%" }} onClick={spectate} />
                        <img src={tittle} style={{ cursor: "pointer", width:"135%" }} onClick={toggleExitModalLost} />
                    </div>
                </div>
            </div>

            <Modal isOpen={isEnergySelected} toggle={toggleEnergySelectedFailure}>
                <ModalHeader toggle={toggleEnergySelectedFailure}>Energy selected</ModalHeader>
                <ModalBody>
                    You have selected the energy card
                </ModalBody>
                <ModalFooter>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Speed up</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Brake</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Reverse</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Extra gas</Button>
                </ModalFooter>
            </Modal>
            <Modal isOpen={isExitModalOpen} toggle={toggleExitModal}>
                <ModalBody>
                    If you leave, this match will be saved as lost. Do you still want to leave?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleClickExit}>Yes, leave</Button>
                    <Button color="secondary" onClick={toggleExitModal}>Cancel</Button>
                </ModalFooter>
            </Modal>
            <Modal isOpen={isExitModalLostOpen} toggle={toggleExitModalLost}>
                <ModalBody>
                    This button will lead you back to the dashboard. Do you still want to continue?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleClickExitLost}>Yes</Button>
                    <Button color="secondary" onClick={toggleExitModalLost}>No</Button>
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


