import '../static/css/match/clock.css';

import { sendMovesToBackend } from '../util/auxiliaryAPICalls';
import { useState } from 'react';
import getErrorModal from '../util/getErrorModal';

export default function Clock({ player, match }) {

    const TIMEOUT = 60

    const [sent, setSent] = useState(false)
    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)
    
    const startTimePlayerPlaying = match.playerPlaying.startTime
    let time = startTimePlayerPlaying ? Math.ceil(TIMEOUT - ((new Date() - new Date(startTimePlayerPlaying)))/ 1000) : 60;

    if(time < 0){
        time = 0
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
            {time}
        </div>
    </>)
}
