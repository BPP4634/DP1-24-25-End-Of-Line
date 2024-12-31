import { useEffect, useState } from 'react'
import tokenService from '../../services/token.service.js'
import useIntervalFetchState from '../../util/useIntervalFetchState.js'
import { Match } from './match'
import { Card } from './card.js'

/**
 * @param {Object} match match
 * @param {number} match.id match id
 * @returns {Match} match
 */
const jwt = tokenService.getLocalAccessToken();

export async function sendMovesToBackend(match, playerId, cards){
    const response = await fetch("/api/v1/cards/matches/" + match.id + "/users/" + playerId, {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
        body: JSON.stringify(cards)
    }).then((response) => {
        if (response.status !== 200) {
            window.alert("Whoopsies");
        }
        getMatchById(match.id).then((m) => {
            match.updateMatch(m)
            const playerUpdating = match.getPlayerById(playerId)
            playerUpdating.placed = []
            playerUpdating.energyUsing = null
        })
        
    })

    
}

export async function getAllCardsPlaced(match) {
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
}

export async function getAllInfoFromPlayer(match, playerId) {
    await getHandCardsOfPlayer(match, playerId)
    await getStateOfPlayer(match, playerId)
}

export async function getHandCardsOfPlayer(match, playerId) {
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

export async function getStateOfPlayer(match, playerId){
    await fetch("/api/v1/states/matches/"+ match.id + "/users/" + playerId, {
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
        method: "GET"
    }).then(function (response) {
        if (response.status === 200) {
            
            const handJSON = response.json();
            handJSON.then((state) => {
                const player = match.getPlayerById(playerId)
                player.startTime = state.startTime
                player.energy = state.energy
                player.energyUsing = state.energyType
            })
        } else {
            //TODO: hay que hacer que los errores se muestren por pantalla
            return Promise.reject("Cannot get state of player")
        }
    }).catch((error) => {
        console.log(error);
    });
}

export async function exitPlayerFromMatch(match, playerId){
    const response = await fetch("/api/v1/matches/" + match.id + "/users/" + playerId, {
        method: "DELETE",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
    });

    return response;

}

export async function makeEnergyMessage(match, energyType) {
    const actualPlayer = match.getPlayerById(match.idOfActualPlayer)
    actualPlayer.energy -= 1
    actualPlayer.energyUsing = energyType

    const response = await fetch("/api/v1/states/matches/" + match.id + "/users/" + match.idOfActualPlayer + "/energy/" + energyType, {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
    })

    if (response.status !== 200) {
        window.alert("Something wrong happened when patching energy");
    } 

}

export async function getMatchById(matchId){
    const response = await fetch(`/api/v1/matches/${matchId}`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
    })

    const json = await response.json()

    return json;
}

export async function getAllMatches(statusFilter, page, pageSize) {
    const response = await fetch(`/api/v1/matches?${statusFilter}page=${page}&size=${pageSize}`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
    })

    const json = await response.json()

    return json;
}

export async function getMessagesOfMatch(matchId){
    const response = await fetch(`/api/v1/comments/matches/${matchId}`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
    })

    const json = await response.json()

    return json
}

