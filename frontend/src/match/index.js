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
    const [isCreatorExitModalOpen, setIsCreatorExitModalOpen] = useState(false);

    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const toggleCreatorExitModal = () => setIsCreatorExitModalOpen(!isCreatorExitModalOpen);

    const toggleEnergySelectedFailure = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedSuccess = () => {
        makeEnergyMessage();
        toggleEnergySelectedFailure();
    };

    const match = useMatch({ matchId: matchId, ownPlayerId: currentUser.id });

    useEffect(() => {
        if (!match || !selectedCard) {
            if (!selectedCard) {
                setLegalMoves([]);
            } 
            return;
        }
        const moves = match.getLegalPositions(currentUser.id);
        setLegalMoves(moves);
    }, [match, selectedCard, currentUser.id]);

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
                                maxNumberOfCards={match.getMaxCardsToPlace()} 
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
                    Si sales ahora de la partida, se te sumará como derrota ¿Seguro que quieres salir de la partida ahora?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleClickExit}>Sí, salir</Button>
                    <Button color="secondary" onClick={toggleExitModal}>Cancelar</Button>
                </ModalFooter>
            </Modal>
            <Modal isOpen={isCreatorExitModalOpen} toggle={toggleCreatorExitModal}>
                <ModalBody>
                    Como creador de la partida, si sales ahora, la partida finalizará para todos. ¿Estás seguro de que quieres salir?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={handleClickExit}>Sí, salir</Button>
                    <Button color="secondary" onClick={toggleCreatorExitModal}>Cancelar</Button>
                </ModalFooter>
            </Modal>
        </>
    );
}

