import useIntervalFetchState from "../../util/useIntervalFetchState";
import { Match } from "./match"
import { getAllInfoFromPlayer, getAllCardsPlaced } from "./useMatch"

export default function updateMatchState(matchState, matchId, jwt, currentUserId, isPlaying){

    const [match, setMatch] = matchState
    getMatchById(matchId, jwt).then((m) => {
        if(m && !match){
            console.log("Inicialización match")
            const newMatch = new Match(m.players.length)
            
            const ownPlayerId = currentUserId
            newMatch.id = m.id;
            newMatch.idOfActualPlayer = ownPlayerId;
            
            newMatch.updateMatch(m)
    
            getAllCardsPlaced(newMatch)
                .then((cards) => {
                    newMatch.loadBoard(cards);
                    if(isPlaying){
                        getAllInfoFromPlayer(newMatch, ownPlayerId);
                    }
                    const playerPlaying = newMatch.playerPlaying;
                    if (playerPlaying.id !== ownPlayerId){
                        getAllInfoFromPlayer(newMatch, playerPlaying.id);
                    }
                })
                .then(() => {
                    setMatch(newMatch)
                })
            
        } else if(m) {
            console.log("Actualización match")
            match.updateMatch(m)
        } 
    })
}

async function getMatchById(matchId, jwt){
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