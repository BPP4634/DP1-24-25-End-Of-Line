import tokenService from '../services/token.service.js'
import { Card } from '../match/MatchLogic/card.js'


const jwt = tokenService.getLocalAccessToken();
const userJWT = tokenService.getUser();

//Añadir manejo de errores
//getErrorModal()

async function createRequestNoDataBack(uri, method, body) {
    let response = undefined
    try{
        response = await fetch(uri, {
            method: method,
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json",
            },
            body: JSON.stringify(body)
        }).then((r) => {
            if(r.ok){
                return r
            } else {
                return Promise.reject(r)
            }
        }).catch((r) => {
            return Promise.reject(r)
        })
    } catch(err) {
        response = Promise.reject(err)
    }
    return response
}

async function createRequestWithDataBack(uri, method, body){
    const response = await createRequestNoDataBack(uri, method, body)
    let responseJSON = undefined 
    try{
        responseJSON = await response.json()
    } catch(err) {
        responseJSON = response
    }
    return responseJSON
}

export async function sendMovesToBackend(match, playerId, cards){
    return await createRequestNoDataBack("/api/v1/cards/matches/" + match.id + "/users/" + playerId, "PATCH", cards)
    .then(async () => {
        return await getMatchById(match.id).then((m) => {
            
            const playerUpdating = match.getPlayerById(playerId)
            playerUpdating.placed = []
            playerUpdating.energyUsing = null
            return match.updateMatch(m)
        })
    }).catch(() => { return Promise.reject("Your cards were lost via internet, ... 2nd chance I guess") })

    
}

export async function getAllCardsPlaced(match) {
    return await createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "?placed=true&orderBy=placedDate", "GET").catch(() => { return Promise.reject("Backend didn't want to send us the cards placed, so...") })
}

export async function updateAllInfoFromPlayer(match, playerId) {
    return await updateHandCardsOfPlayer(match, playerId).then(async () => {
        return await updateStateOfPlayer(match, playerId)
    })
    
}

export async function updateHandCardsOfPlayer(match, playerId) {
    const handJSON = createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "/users/ " + playerId + "?placed=false", "GET")
    return await handJSON.then((hand) => {
        match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
    }).catch(() => { return Promise.reject("We're getting an error when trying to obtain the hand of players") })
}

export async function reloadHand(match, playerId) {
    const handJSON = createRequestWithDataBack("/api/v1/cards/matches/" + match.id + "/users/ " + playerId, "PUT")
    return await handJSON.then(async (hand) => {
        match.getPlayerById(playerId).hand = hand.map(c => Card.initCard(c));
        return await updateStateOfPlayer(match, playerId)
    }).catch(() => { return Promise.reject("Backend told us you can't use anything but this hand cards") })
}

export async function updateStateOfPlayer(match, playerId){
    const stateJSON = createRequestWithDataBack("/api/v1/states/matches/"+ match.id + "/users/" + playerId, "GET")
    return await stateJSON.then((state) => {
        const player = match.getPlayerById(playerId)
        player.startTime = state.startTime
        player.energy = state.energy
        player.energyUsing = state.energyType
        player.hasReloadedHand = state.hasReloadedHand
    }).catch(() => { return Promise.reject("We are having trouble getting info from players, we're sorry") })
}

export async function exitPlayerFromMatch(match, playerId){
    return await createRequestNoDataBack("/api/v1/matches/" + match.id + "/users/" + playerId, "DELETE").catch(() => { return Promise.reject("OH SHI... You can't exit this match :(") })
}

export async function makeEnergyMessage(match, energyType) {
    const actualPlayer = match.getPlayerById(match.idOfActualPlayer)
    actualPlayer.energy -= 1
    actualPlayer.energyUsing = energyType

    return await createRequestNoDataBack("/api/v1/states/matches/" + match.id + "/users/" + match.idOfActualPlayer + "/energy/" + energyType, "PATCH").catch(() => { return Promise.reject("An error occurred when telling the server you want to use energy (Probably it is having a bad day or so)") })
}

export async function getMatchById(matchId){
    return await createRequestWithDataBack(`/api/v1/matches/${matchId}`, "GET").catch(() => { return Promise.reject("We couldn't get the info for the match") })
}

export async function getAllMatches(statusFilter, page, pageSize) {
    return await createRequestWithDataBack(`/api/v1/matches?${statusFilter}page=${page}&size=${pageSize}`, "GET").catch(() => { return Promise.reject("We couldn't get the list of matches for you") })
}

export async function getMatchOfMine(){
    return await createRequestWithDataBack(`/api/v1/matches/users/${userJWT.id}?filter=started`, "GET").catch(() => { return Promise.reject("An error occurred when fetching the match you are in!") })
}

export async function getMatchesPlayedOfMine(playerId){
    return await createRequestWithDataBack(`/api/v1/matches/users/${playerId}?filter=played`, "GET").catch(() => { return Promise.reject("We couldn't get the list of matches you have played") })
}

export async function getMatchesCreatedOfMine(playerId){
    return await createRequestWithDataBack(`/api/v1/matches/users/${playerId}?filter=created`, "GET").catch(() => { return Promise.reject("We couldn't get the list of matches you have created") })
}

export async function getMessagesOfMatch(matchId){
    return await createRequestWithDataBack(`/api/v1/comments/matches/${matchId}`, "GET").catch(() => { return Promise.reject("An error occurred when trying to get all the messages of this match") })
}

export async function startMatch(matchId){
    return await createRequestNoDataBack("/api/v1/matches/" + matchId + "/start", "PATCH").catch(() => { return Promise.reject("You can't start the match due to an error") })
}

export async function kickPlayerFromMatch(matchId, playerId){
    return await createRequestNoDataBack("/api/v1/matches/" + matchId + "/users/" + playerId, "DELETE").catch(() => { return Promise.reject("You can't kick this player, an error may be the reason") })
}

export async function joinMatch(matchId, playerId){
    return await createRequestWithDataBack("/api/v1/matches/" + matchId + "/users/" + playerId, "POST").catch(() => { return Promise.reject("We weren't able to make you join the match") })
}

export async function getAllUsers(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users?page=${page}&size=${pageSize}`, "GET").catch(() => { return Promise.reject("The list of users is not feasible") })
}

export async function getAllFriendsOnlineOfMinePageable(){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friends?online=true`, "GET").catch(() => { return Promise.reject("An error occurred when trying to fetch your online friends list") })
}

export async function getAllFriendsOfMine(){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friends`, "GET").catch(() => { return Promise.reject("An error occurred when trying to fetch your friends list") })
}

export async function getAllFriendsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friends?page=${page}&size=${pageSize}`, "GET").catch(() => { return Promise.reject("An error occurred when trying to fetch your friends list") })
}

export async function getAllFriendRequestsOfMinePageable(page, pageSize){
    return await createRequestWithDataBack(`/api/v1/users/${userJWT.id}/friendrequests?page=${page}&size=${pageSize}`, "GET").catch(() => { return Promise.reject("Seems like we're having trouble retrieving your friend requests") })
}

export async function acceptFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "PATCH").catch(() => { return Promise.reject("Seems like we're having trouble accepting this friend request") })
}

export async function denyFriendRequestOf(playerId){
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests/${playerId}`, "DELETE").catch(() => { return Promise.reject("Seems like we're having trouble denying this friend request") })
}

export async function createComment(matchId, playerId, comment){
    return await createRequestNoDataBack(`/api/v1/comments/matches/${matchId}/users/${playerId}`, "POST", comment).catch(() => { return Promise.reject("An error occurred when uploading your comment") })
}

export async function createMatch(newMatch){
    return await createRequestWithDataBack("/api/v1/matches", "POST", newMatch).catch(() => { return Promise.reject("An error occurred when creating this match") })
}

export async function createFriendRequest(body) {
    return await createRequestNoDataBack(`/api/v1/users/${userJWT.id}/friendrequests`, "POST", body).catch((response) => {
        if (response.status === 404) {
            return Promise.reject("Username not found")
        } else if(!response.ok){
            return Promise.reject("Invalid follow request")
        }
    })
}

export async function spectateMatch(matchId, userId){
    return await createRequestNoDataBack(`/api/v1/matches/${matchId}/spectate/${userId}`, "PATCH").catch(() => { return Promise.reject("An error ocurred when spectating this match") })
}

export async function editUser(userId, user) {
    const userJSON = createRequestWithDataBack("/api/v1/users/" + userId, "PUT", user)
    return userJSON.then((user) => {
        if (userJWT.id === user.id) {
            tokenService.setUser(user);
            tokenService.updateLocalAccessToken(user.token);
            window.location.href = "/dashboard/active";
        }
    }).catch((response) => {
        if (response.status === 400) {
            return Promise.reject("Username already in use")
        } else if(!response.ok) {
            return Promise.reject("That modification wasn`t posible, we're sorry")
        }
    })
}

export async function createUser(user){
    return await createRequestNoDataBack("/api/v1/users", "POST", user).catch(() => { return Promise.reject("You shall not pa.. EJEM; You shall not create this user") })
}

export async function getUserById(userId){
    return await createRequestWithDataBack(`/api/v1/users/${userId}`, "GET").catch(() => { return Promise.reject("Your info was not visible by you (what?)") })
}

export async function getOwnUser(){
    return await getUserById(userJWT.id)
}

export async function getAllAuthorities(){
    return await createRequestWithDataBack(`/api/v1/users/authorities`, "GET").catch(() => { return Promise.reject("Backend didn't help us when trying to fetch all types of authorities") })
}

export async function getAllAchievements(){
    return await createRequestWithDataBack(`/api/v1/achievements`, "GET").catch(() => { return Promise.reject("Oopsies, We could't get the achievements for you") })
}

export async function getAchievementInfo(achievementId){
    return await createRequestWithDataBack(`/api/v1/achievements/${achievementId}`, "GET").catch(() => { return Promise.reject("An error occurred when trying to visualize an achievement") })
}

export async function editAchievement(achievementId, achievement){
    return await createRequestNoDataBack("/api/v1/achievements/" + achievementId, "PUT", achievement).catch(() => { return Promise.reject("Something wrong happened when editing this achievement") })
}

export async function createAchievement(achievement){
    return await createRequestNoDataBack("/api/v1/achievements", "POST", achievement).catch(() => { return Promise.reject("Something wrong happened when creating this achievement") })
}

export async function getStatistics(){
    return await createRequestWithDataBack(`/api/v1/statistics`, "GET").catch(() => { return Promise.reject("An error occurred while trying to show statistics") })
}

export async function getAllDevelopers(){
    return await createRequestWithDataBack(`/api/v1/developers`, "GET").catch(() => { return Promise.reject("An error occurred while trying to retrieve the list of developers") })
}