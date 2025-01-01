import useIntervalFetchState from "../../util/useIntervalFetchState";
import { Match } from "./match"
import { updateAllInfoFromPlayer, getAllCardsPlaced, getMatchById } from "../../util/auxiliaryAPICalls"

export default function updateMatchState(matchState, matchId, jwt, currentUserId, isPlaying){

    const [match, setMatch] = matchState
    getMatchById(matchId).then((m) => {
        if(m && !match){
            //console.log("Inicialización match")
            const newMatch = new Match(m.players.length)
            
            const ownPlayerId = currentUserId
            newMatch.id = m.id;
            newMatch.idOfActualPlayer = ownPlayerId;
            newMatch.mode = m.mode
            
            newMatch.updateMatch(m)
    
            getAllCardsPlaced(newMatch)
                .then((cards) => {
                    newMatch.loadBoard(cards);
                    if(isPlaying){
                        updateAllInfoFromPlayer(newMatch, ownPlayerId);
                    }
                    const playerPlaying = newMatch.playerPlaying;
                    if (playerPlaying.id !== ownPlayerId){
                        updateAllInfoFromPlayer(newMatch, playerPlaying.id);
                    }
                })
                .then(() => {
                    setMatch(newMatch)
                })
            
        } else if(m) {
            //console.log("Actualización match")
            match.updateMatch(m)
        } 
    })
}