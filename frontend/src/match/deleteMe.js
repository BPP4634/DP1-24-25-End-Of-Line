//TODO: Función a implementar para obtener los datos del backend de las cartas colocadas
//Objetos temporales para el player1 y player2
export function getAllCardsPlaced() {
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
export function getHandCardsOfPlayer(playerId) {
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

export function getStateOfPlayer(playerId) {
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

