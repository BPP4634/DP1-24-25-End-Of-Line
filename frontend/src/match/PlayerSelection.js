
import SwitchButton from "../util/SwitchButton"

import { useEffect, useState } from "react"

import "../static/css/match/playerSelection.css"
import { getHandCardsOfPlayer } from "./MatchLogic/useMatch"

export default function PlayerSelection({ match, playerSelectedState, autoWatchState }){

    const [playerSelected, setPlayerSelected] = playerSelectedState
    const [autoWatch, setAutoWatch] = autoWatchState

    function handlePlayerClick(player){
        if(!autoWatch){
            setPlayerSelected(player)
            getHandCardsOfPlayer(match, player.id)
                .then(() => {
                    match.refresh(match)
                })
        }
    }

    useEffect(() => {
        setPlayerSelected(match.playerPlaying)
    }, [autoWatch])

    useEffect(() => {
        if(playerSelected){
            setPlayerSelected(match.getPlayerById(playerSelected.id))
        }
    }, [match])

    const playersToWatch = match.players.map((player) => {
        if(match.losers.find((p) => p.id === player.id) || player.id === match.idOfActualPlayer){
            return <></>
        }

        const isSelected = playerSelected && playerSelected.id === player.id

        return <h4 className='players-button' style={{cursor: autoWatch ? "default": "pointer", backgroundColor: isSelected ? "red" : "transparent"}} onClick={() => handlePlayerClick(player)}>{player.username}</h4>
    })

    return (
        <div className='players-container'>
            <h4 className='match-players-text'>Watch players</h4>
            <SwitchButton idLabel='autoWatch' inputState={autoWatchState}/>
            <div className="watch-players-container" style={{ gridTemplateColumns: "auto auto", filter: autoWatchState[0] ? "blur(10px)" : "none"}}>
                {playersToWatch}
            </div>
        </div>
    )
}