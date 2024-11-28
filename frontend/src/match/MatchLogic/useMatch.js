import { useEffect, useState } from 'react'
import tokenService from '../../services/token.service.js'
import useFetchState from '../../util/useFetchState.js'
import { Match } from './match'
import { Cards } from './cards.js'

/**
 * @param {Object} match match
 * @param {number} match.id match id
 * @returns {Match} match
 */
export function useMatch({ matchId, ownPlayerId }) {
    const jwt = tokenService.getLocalAccessToken();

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
                    const player = match.getPlayerById(playerId)
                    player.hand = hand.map(c => Cards[c.rawCard.id]);
                    player.placed = []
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

    return match
}
