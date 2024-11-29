import { useEffect, useState } from 'react'
import tokenService from '../../services/token.service.js'
import useFetchState from '../../util/useFetchState.js'
import { Match } from './match'
import { Card } from './card.js'

/**
 * @param {Object} match match
 * @param {number} match.id match id
 * @returns {Match} match
 */
const jwt = tokenService.getLocalAccessToken();
export function useMatch({ matchId, ownPlayerId }) {
    

    const [m] = useFetchState(
        null,
        `/api/v1/matches/${matchId}`,
        jwt,
        null,
        null,
        null,
    )

    const [match, setMatch] = useState(null)

    async function getHandCardsOfPlayer(match, playerId) {
        await fetch("/api/v1/cards/matches/" + match.id + "/users/ " + playerId + "?placed=false", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        }).then(function (response) {
            if (response.status === 200) {
                const handJSON = response.json();
                handJSON.then((hand) => {
                    match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
                    setMatch(match);
                })
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Cannot get cards in hand")
            }
        }).catch((error) => {
            console.log(error);
        });
    }

    async function getAllCardsPlaced(match) {
        await fetch("/api/v1/cards/matches/" + match.id + "?placed=true&orderBy=placedDate", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        }).then(function (response) {
            if (response.status === 200) {
                const cardsJSON = response.json();
                cardsJSON.then((cards) => {
                    match.loadBoard(cards);
                    getHandCardsOfPlayer(match, ownPlayerId);
                    const playerPlaying = match.playerPlaying;
                    if (playerPlaying.id !== ownPlayerId){
                        getHandCardsOfPlayer(playerPlaying.id);
                    }
                })
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Cannot get cards placed")
            }
        }).catch((error) => {
            console.log(error);
        });
    }

    function getSizeOfBoard(numPlayers) {
        switch (numPlayers) {
            case 1: //TODO: temporal
            case 2:
            case 3:
                return 7;
            case 4:
            case 5:
                return 9;
            case 6:
            case 7:
                return 11;
            default:
                return 13;
        }
    }

    useEffect(() => {
        if (!m) {
            return
        }

        const match = new Match(getSizeOfBoard(m.players.length))
        match.id = m.id;
        match.idOfActualPlayer = match.ownPlayerId;
        match.turn = m.turn
        match.round = m.round
        match.matchOrder = m.matchOrder;

        //TODO: Estaría bien que no fueran dos fetch anidados o al menos cambiarle el nombre a la función inicial
        getAllCardsPlaced(match);
    }, [m])

    // TODO: debería de hacerse que se obtuviera todo el rato el match y que se fuera actualizando solo los cambios

    return match
}

export async function sendMovesToBackend(matchId, playerId, cards){
    const response = await fetch("/api/v1/matches/" + matchId + "/users/" + playerId, {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
        body: cards
    })

    if (response.status === 200) {
        window.alert("Turn sent");
    } else {
        window.alert("Invalid cards");
    }
}
