import { Cards } from "./cards";
//TODO: Función a implementar para obtener los datos del backend de las cartas sin colocar de un jugador
//Objetos temporales para el player1 y player2
export function getHandCardsOfPlayer(playerId) {
    let handCards;
    switch (playerId) {
        case 4: {
            handCards = [
                Cards[1].clone(),
                Cards[5].clone(),
                Cards[2].clone(),
                Cards[8].clone(),
            ]
            break;
        }
        case 5: {
            handCards = [
                Cards[2].clone(),
                Cards[1].clone(),
                Cards[2].clone(),
                Cards[6].clone(),
                Cards[7].clone(),
            ]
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

