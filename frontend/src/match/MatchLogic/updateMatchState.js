import { Match } from "./match"
import { updateAllInfoFromPlayer, getAllCardsPlaced, getMatchById } from "../../util/auxiliaryAPICalls"

export default async function updateMatchState(matchState, matchId, jwt, currentUserId, isPlaying){

    const [match, setMatch] = matchState
    return getMatchById(matchId).then((m) => {
        if(m && !match){
            const newMatch = new Match(m.players.length)
            
            const ownPlayerId = currentUserId
            newMatch.id = m.id;
            newMatch.idOfActualPlayer = ownPlayerId;
            newMatch.mode = m.mode
            
            newMatch.turn = m.turn;
            newMatch.winners = m.winners;
            newMatch.round = m.round;
            newMatch.matchOrder = m.matchOrder;
            newMatch.losers = m.losers;
    
            return getAllCardsPlaced(newMatch)
                .then((cards) => {
                    newMatch.loadBoard(cards);
                    if(isPlaying){
                        return updateAllInfoFromPlayer(newMatch, ownPlayerId).then(() => {
                            const playerPlaying = newMatch.playerPlaying;
                            if (playerPlaying.id !== ownPlayerId){
                                return updateAllInfoFromPlayer(newMatch, playerPlaying.id);
                            }
                        })
                    }
                    
                })
                .then(() => {
                    setMatch(newMatch)
                })
            
        } else if(m) {
            return match.updateMatch(m).then(() => {
                if(currentUserId != match.playerPlaying.id){
                    return updateAllInfoFromPlayer(match, match.playerPlaying.id)
                }
            })
        } 
    })
}