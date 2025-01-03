import tokenService from '../services/token.service.js'
import { Card } from '../match/MatchLogic/card.js'


const jwt = tokenService.getLocalAccessToken();
const userJWT = tokenService.getUser();

//Añadir manejo de errores
//getErrorModal()

async function createRequestNoDataBack(uri, method, body) {
    const response = await fetch(uri, {
        method: method,
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json"
        },
        body: body
    })

    return response
}

async function createRequestWithDataBack(uri, method, body){
    const response = await createRequestNoDataBack(uri, method, body)
    return await response.json()
}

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
    return await createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "?placed=true&orderBy=placedDate", "GET")
}

export async function updateAllInfoFromPlayer(match, playerId) {
    await updateHandCardsOfPlayer(match, playerId)
    await updateStateOfPlayer(match, playerId)   
}

export async function updateHandCardsOfPlayer(match, playerId) {
    const handJSON = createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "/users/ " + playerId + "?placed=false", "GET")
    handJSON.then((hand) => {
        match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
    })
}

export async function reloadHand(match, playerId) {
    const handJSON = createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "/users/ " + playerId, "PUT")
    handJSON.then((hand) => {
        updateStateOfPlayer(match, playerId)
        match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
    })
}

export async function updateStateOfPlayer(match, playerId){
    const stateJSON = createRequestWithDataBack("/api/v1/states/matches/"+ match.id + "/users/" + playerId, "GET")
    stateJSON.then((state) => {
        const player = match.getPlayerById(playerId)
        player.startTime = state.startTime
        player.energy = state.energy
        player.energyUsing = state.energyType
        player.hasReloadedHand = state.hasReloadedHand
    })
}

export async function exitPlayerFromMatch(match, playerId){
    return await createRequestNoDataBack("/api/v1/matches/" + match.id + "/users/" + playerId, "DELETE")
}

export async function makeEnergyMessage(match, energyType) {
    const actualPlayer = match.getPlayerById(match.idOfActualPlayer)
    actualPlayer.energy -= 1
    actualPlayer.energyUsing = energyType

    const response = await createRequestNoDataBack("/api/v1/states/matches/" + match.id + "/users/" + match.idOfActualPlayer + "/energy/" + energyType, "PATCH")

    if (response.status !== 200) {
        window.alert("Something wrong happened when patching energy");
    } 
}

export async function getMatchById(matchId){
    return await createRequestWithDataBack(`/api/v1/matches/${matchId}`, "GET")
}

export async function getAllMatches(statusFilter, page, pageSize) {
    return await createRequestWithDataBack(`/api/v1/matches?${statusFilter}page=${page}&size=${pageSize}`, "GET")
}

export async function getMatchOfMine(){
    return await createRequestNoDataBack(`/api/v1/matches/users/${userJWT.id}?filter=started`, "GET")
}

export async function getMessagesOfMatch(matchId){
    return await createRequestWithDataBack(`/api/v1/comments/matches/${matchId}`, "GET")
}

export async function startMatch(matchId){
    return await createRequestNoDataBack("/api/v1/matches/" + matchId + "/start", "PATCH")
}

export async function kickPlayerFromMatch(matchId, playerId){
    return await createRequestNoDataBack("/api/v1/matches/" + matchId + "/users/" + playerId, "DELETE")
}

export async function joinMatch(matchId, playerId){
    return await createRequestWithDataBack("/api/v1/matches/" + matchId + "/users/" + playerId, "POST")
}

export async function getAllUsers(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users?page=${page}&size=${pageSize}`, "GET")
}

export async function getAllFriendsOnlineOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users?following=true&online=true&page=${page}&size=${pageSize}`, "GET")
}

export async function getAllFriendsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users?following=true&page=${page}&size=${pageSize}`, "GET")
}

export async function deleteFriend(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friends/${playerId}`, "DELETE")
}

export async function getAllFriendRequestsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friendrequests?page=${page}&size=${pageSize}`, "GET")
}

export async function createFriendRequest(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "POST")
}

export async function acceptFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "PUT")
}

export async function denyFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "DELETE")
}

export async function getAllNoFriendsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users?following=false&page=${page}&size=${pageSize}`, "GET")
}
