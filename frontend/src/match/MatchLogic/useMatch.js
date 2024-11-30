import { useEffect, useState } from 'react'
import tokenService from '../../services/token.service.js'
import useIntervalFetchState from '../../util/useIntervalFetchState.js'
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
    
    const [m] = useIntervalFetchState(
        null,
        `/api/v1/matches/${matchId}`,
        jwt,
        null,
        null,
        null,
        2000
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
        const response = await fetch("/api/v1/cards/matches/" + match.id + "?placed=true&orderBy=placedDate", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        })

        const json = await response.json()

        return json;
        // TODO: hay que implementar este código ya que lo he quitado
        /*.then(function (response) {
            if (response.status === 200) {
                const cardsJSON = response.json();
                return cardsJSON;
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Cannot get cards placed")
            }
        }).catch((error) => {
            console.log(error);
        });*/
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
        if(!match){
            const newMatch = new Match(getSizeOfBoard(m.players.length))
            
            newMatch.id = m.id;
            newMatch.idOfActualPlayer = newMatch.ownPlayerId;
            
            newMatch.updateMatch(m, null)

            getAllCardsPlaced(newMatch)
                .then((cards) => {
                    newMatch.loadBoard(cards);
                })
                .then(() => {
                    getHandCardsOfPlayer(newMatch, ownPlayerId);
                    const playerPlaying = newMatch.playerPlaying;
                    if (playerPlaying.id !== ownPlayerId){
                        getHandCardsOfPlayer(newMatch, playerPlaying.id);
                    }
                })
                .then(() => {
                    console.log(newMatch)
                    setMatch(newMatch);
                });
            
        } else {
            match.updateMatch(m, setMatch)
        }
       
    }, [m])

    return match
}

export async function sendMovesToBackend(matchId, playerId, cards){
    const response = await fetch("/api/v1/cards/matches/" + matchId + "/users/" + playerId, {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
        body: JSON.stringify(cards)
    })

    if (response.status === 200) {
        window.alert("Turn sent");
    } else {
        window.alert("Invalid cards");
    }
}
