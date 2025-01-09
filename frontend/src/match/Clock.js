import '../static/css/match/clock.css';

import { sendMovesToBackend } from '../util/auxiliaryAPICalls';
import { useState } from 'react';
import getErrorModal from '../util/getErrorModal';
import { parseSeconds } from './MatchLogic/utils';

export default function Clock({ player, match }) {

    const TIMEOUT = 60

    const [sent, setSent] = useState(false)
    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)
    
    const startTimePlayerPlaying = match.playerPlaying.startTime
    let timeRemaining = startTimePlayerPlaying ? Math.ceil(TIMEOUT - ((new Date() - new Date(startTimePlayerPlaying)))/ 1000) : 60;
    const elapsedTime = parseSeconds(Math.ceil((new Date() - new Date(match.startDate)) / 1000))

    if(timeRemaining < 0){
        timeRemaining = 0
        if(!sent && player && player.id === match.playerPlaying.id && startTimePlayerPlaying && match.winners.length === 0){
            const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
            sendMovesToBackend(match, player.id, cardsFormatted).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
            setSent(true)
        }
    }

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
    <>  
        {errorModal}
        <div className='clock'>
            <h5 className='text-clock'>Elapsed time: {elapsedTime}</h5>
            <h5 className='text-clock'>Turn time remaining: {timeRemaining} seconds</h5>
        </div>
    </>)
}
