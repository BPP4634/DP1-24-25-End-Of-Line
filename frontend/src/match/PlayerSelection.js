
import SwitchButton from "../util/SwitchButton"

import { useEffect, useState } from "react"

import "../static/css/match/playerSelection.css"
import { getHandCardsOfPlayer } from "./MatchLogic/useMatch"

export default function PlayerSelection({ match, playerSelectedState, autoWatchState }){

    function handlePlayerClick(player){
        if(!autoWatchState[0]){
            playerSelectedState[1](player)
            getHandCardsOfPlayer(match, player.id)
                .then(() => {
                    match.refresh(match)
                })
        }
    }

    useEffect(() => {
        playerSelectedState[1](match.playerPlaying)
    }, [autoWatchState[0]])

    useEffect(() => {
        if(playerSelectedState[0]){
            playerSelectedState[1](match.getPlayerById(playerSelectedState[0].id))
        }
    }, [match])

    const playersToWatch = match.players.map((player) => {
        if(match.losers.find((p) => p.id === player.id) || player.id === match.idOfActualPlayer){
            return
        }

        const isSelected = playerSelectedState[0] && playerSelectedState[0].id === player.id

        return <h4 className='players-button' style={{cursor: autoWatchState[0] ? "default": "pointer", backgroundColor: isSelected ? "red" : "transparent"}} onClick={() => handlePlayerClick(player)}>{player.username}</h4>
    })

    return (
        <div className='players-container'>
            <h4 className='match-players-text'>Watch players</h4>
            <SwitchButton idLabel='autoWatchState[0]' inputState={autoWatchState}/>
            <div className="watch-players-container" style={{ gridTemplateColumns: "auto auto", filter: autoWatchState[0] ? "blur(10px)" : "none"}}>
                {playersToWatch}
            </div>
        </div>
    )
}