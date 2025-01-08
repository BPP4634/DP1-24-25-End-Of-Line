
import SwitchButton from "../util/SwitchButton"

import { useEffect, useState } from "react"

import "../static/css/match/playerSelection.css"
import { updateHandCardsOfPlayer } from "../util/auxiliaryAPICalls"
import getErrorModal from "../util/getErrorModal"

export default function PlayerSelection({ match, playerSelectedState, autoWatchState }){

    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)

    const [playerSelected, setPlayerSelected] = playerSelectedState
    const [autoWatch, setAutoWatch] = autoWatchState

    function handlePlayerClick(player){
        if(!autoWatch){
            setPlayerSelected(player)
            updateHandCardsOfPlayer(match, player.id).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})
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

        return <h4 key={"Watch: " + player.id} className='players-button' style={{cursor: autoWatch ? "default": "pointer", backgroundColor: isSelected ? "red" : "transparent"}} onClick={() => handlePlayerClick(player)}>{player.username}</h4>
    })

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
        <>
            {errorModal}
            <div className='players-container'>
                <h4 key={"players-title"} className='match-players-text'>Watch players</h4>
                <SwitchButton key={"switch-autowatch"} idLabel='autoWatch' inputState={autoWatchState}/>
                <div key={"watch-players-container"} className="watch-players-container" style={{ gridTemplateColumns: "auto auto", filter: autoWatchState[0] ? "blur(10px)" : "none"}}>
                    {playersToWatch}
                </div>
            </div>
        </>
    )
}