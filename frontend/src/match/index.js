import '../static/css/match/match.css';
import Board from './Board.js';
import { useState, useEffect } from "react";
import { useNavigate, useLocation } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import getIdFromUrl from '../util/getIdFromUrl.js';
import getErrorModal from "../util/getErrorModal";
import tokenService from '../services/token.service.js';
import PlayerPOV from "./PlayerPOV.js";
import retrieveUserIsPlaying from '../util/navigateToRightPlace';
import useFetchState from '../util/useFetchState.js'
import { Match } from './match';
import MatchInfo from './MatchInfo.js';


export default function MatchStarted() {
    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const matchId = getIdFromUrl(2);
    const page = getIdFromUrl(1);
    const actualUser = tokenService.getUser();

    const [cardSelected, setCardSelected] = useState(null);
    const [isEnergySelected, setIsEnergySelected] = useState(false);
    const [legalMoves, setLegalMoves] = useState([])

    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);

    const toggleCardSelected = () => {
        console.log("TODO: Seleccionar las posiciones posibles para colocar")
        const moves = game.getLegalPositions(0);
        setLegalMoves(moves) // TODO: usar el player correcto
        setCardSelected(cardSelected ? null : {})
    }
    const toggleEnergySelectedFailure = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedSuccess = () => {
        makeEnergyMessage();
        toggleEnergySelectedFailure();
    };

    const props = useLocation();
    const initialMatch = props.state ?
        props.state.match :
        {
            players: [],
            creator: { username: null },
            matchOrder: [],
            losers: []
        }

    const [match, setMatch] = useFetchState(
        initialMatch,
        `/api/v1/matches/${matchId}`,
        jwt,
        setMessage,
        setVisible,
        null
    );


    //TODO: Función a implementar para obtener los datos del backend de las cartas colocadas
    //Objetos temporales para el player1 y player2
    function getAllCardsPlaced() {
        const cards = [
            {
                id: 1,
                y: 4,
                x: 3,
                rotation: 0,
                color: "J1",
                rawCard: {
                    id: 9
                },
                player: {
                    id: 4,
                    username: "player1"
                }
            },
            {
                id: 2,
                y: 4,
                x: 5,
                rotation: 0,
                color: "J2",
                rawCard: {
                    id: 9
                },
                player: {
                    id: 5,
                    username: "player2"
                }
            },
            {
                id: 3,
                y: 3,
                x: 3,
                rotation: 0,
                color: "J1",
                rawCard: {
                    id: 1
                },
                player: {
                    id: 4,
                    username: "player1"
                }
            },
            {
                id: 4,
                y: 3,
                x: 2,
                rotation: 270,
                color: "J1",
                rawCard: {
                    id: 1
                },
                player: {
                    id: 4,
                    username: "player1"
                }
            }
        ]
        return cards;
    }

    //TODO: Función a implementar para obtener los datos del backend de las cartas sin colocar de un jugador
    //Objetos temporales para el player1 y player2
    function getHandCardsOfPlayer(playerId) {
        let handCards;
        switch (playerId) {
            case 4: {
                handCards = [
                    {
                        id: 4,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J1",
                        rawCard: {
                            id: 1
                        },
                        player: {
                            id: 4,
                            username: "player1"
                        }
                    },
                    {
                        id: 5,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J1",
                        rawCard: {
                            id: 5
                        },
                        player: {
                            id: 4,
                            username: "player1"
                        }
                    },
                    {
                        id: 6,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J1",
                        rawCard: {
                            id: 2
                        },
                        player: {
                            id: 4,
                            username: "player1"
                        }
                    },
                    {
                        id: 7,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J1",
                        rawCard: {
                            id: 8
                        },
                        player: {
                            id: 4,
                            username: "player1"
                        }
                    }
                ];
                break;
            }
            case 5: {
                handCards = [
                    {
                        id: 8,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J2",
                        rawCard: {
                            id: 2
                        },
                        player: {
                            id: 5,
                            username: "player2"
                        }
                    },
                    {
                        id: 9,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J2",
                        rawCard: {
                            id: 1
                        },
                        player: {
                            id: 5,
                            username: "player2"
                        }
                    },
                    {
                        id: 10,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J2",
                        rawCard: {
                            id: 2
                        },
                        player: {
                            id: 5,
                            username: "player2"
                        }
                    },
                    {
                        id: 11,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J2",
                        rawCard: {
                            id: 6
                        },
                        player: {
                            id: 5,
                            username: "player2"
                        }
                    },
                    {
                        id: 12,
                        y: null,
                        x: null,
                        rotation: null,
                        color: "J2",
                        rawCard: {
                            id: 7
                        },
                        player: {
                            id: 5,
                            username: "player2"
                        }
                    }
                ];
                break;
            }
            default: break;
        }
        return handCards;
    }

    function getStateOfPlayer(playerId) {
        let state;
        switch (playerId) {
            case 4: {
                state = {
                    energy: 3,
                    turnStart: null //Sin implementar aún
                }
                break;
            }
            case 5: {
                state = {
                    energy: 3,
                    turnStart: null //Sin implementar aún
                }
                break;
            }
            default: break;
        }
        return state;
    }

    async function makeEnergyMessage(energyType) {
        console.log("TODO: Petición de usar energía");
    }

    useEffect(() => {
        //retrieveUserIsPlaying(navigate, jwt, matchId, page);
    })

    async function handleClickExit() {
        const response = await fetch("/api/v1/matches/users/" + actualUser.id, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })

        if (response.status === 200) {
            navigate('/dashboard')
        } else {
            window.alert("Invalid exit from match")
        }
    }

    const game = new Match(9)
    game.loadBoard(getAllCardsPlaced())


    //TODO: exit match le faltaría confirmación
    return (
        <>
            <div className='match-page-container'>
                <div className='match-status-container'>
                    
                </div>
                <div className="main-info-match-container">
                    <br />
                    <PlayerPOV playerData={{
                        state: getStateOfPlayer(5),
                        handCards: getHandCardsOfPlayer(5),
                        isModifiable: false,
                        playerObject: getHandCardsOfPlayer(5)[0].player //Temporal
                    }} />
                    <br />
                    <Board cards={game.board} legalMoves={legalMoves} />
                    <br />
                    <PlayerPOV playerData={{
                        state: getStateOfPlayer(4),
                        handCards: getHandCardsOfPlayer(4),
                        isModifiable: true,
                        playerObject: getHandCardsOfPlayer(4)[0].player //Temporal
                    }} parentStates={{
                        cardSelected: [cardSelected, setCardSelected],
                        energySelected: [isEnergySelected, setIsEnergySelected]
                    }} />
                    <div className="button-match-container">
                        <Button outline color="danger" className="button-bottom"
                            onClick={() => handleClickExit(matchId)}>
                            Exit match
                        </Button>
                    </div>
                </div>
                <div className='match-status-container'>
                    <MatchInfo match={match}/>
                </div>
            </div>
            <Modal isOpen={cardSelected} toggle={toggleCardSelected}>
                <ModalHeader toggle={toggleCardSelected}>Card selected</ModalHeader>
                <ModalBody>
                    You have selected a card
                </ModalBody>
            </Modal>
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
        </>
    );
}
