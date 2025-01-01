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
    const handJSON = getHandCardsOfPlayer(match, playerId)
    handJSON.then((hand) => {
        match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
    })
    const stateJSON = getStateOfPlayer(match, playerId)
    stateJSON.then((state) => {
        const player = match.getPlayerById(playerId)
        player.startTime = state.startTime
        player.energy = state.energy
        player.energyUsing = state.energyType
    })
}

export async function getHandCardsOfPlayer(match, playerId) {
    return await createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "/users/ " + playerId + "?placed=false", "GET")
}

export async function getStateOfPlayer(match, playerId){
    return await createRequestWithDataBack("/api/v1/states/matches/"+ match.id + "/users/" + playerId, "GET")
}

export async function exitPlayerFromMatch(match, playerId){
    return await createRequestNoDataBack("/api/v1/matches/" + match.id + "/users/" + playerId, "DELETE")
}

export async function makeEnergyMessage(match, energyType) {
    const actualPlayer = match.getPlayerById(match.idOfActualPlayer)
    actualPlayer.energy -= 1
    actualPlayer.energyUsing = energyType

    const response = createRequestNoDataBack("/api/v1/states/matches/" + match.id + "/users/" + match.idOfActualPlayer + "/energy/" + energyType, "PATCH")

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
    return await createRequestWithDataBack("/api/v1/matches/" + matchId + "/users/" + playerId + "?filter=join", "POST")
}

export async function getAllFriendsOnlineOfMine(){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}?following=true&online=true`, "GET")
}

export async function getAllFriendsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}?following=true&page=${page}&size=${pageSize}`, "GET")
}

//PETICIÓN CON MÉTODO A CAMBIAR
export async function deleteFriend(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friends/${playerId}`, "DELETE")
}

//PETICIÓN CON MÉTODO A CAMBIAR
export async function getAllFriendRequestsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friendrequests?page=${page}&size=${pageSize}`, "GET")
}

//PETICIÓN CON MÉTODO A CAMBIAR 
export async function createFriendRequest(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "POST")
}

//PETICIÓN CON MÉTODO A CAMBIAR 
export async function acceptFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "PUT")
}

//PETICIÓN CON MÉTODO A CAMBIAR 
export async function denyFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "DELETE")
}

//PETICIÓN CON MÉTODO A CAMBIAR 
export async function getAllNoFriendsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}?following=false&page=${page}&size=${pageSize}`, "GET")
}
