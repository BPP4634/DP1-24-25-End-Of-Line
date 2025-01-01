import '../static/css/match/clock.css';

import { sendMovesToBackend } from '../util/auxiliaryAPICalls';
import { useState } from 'react';

export default function Clock({ player, match }) {

    const TIMEOUT = 60

    const [sent, setSent] = useState(false)
    
    const startTimePlayerPlaying = match.playerPlaying.startTime
    let time = startTimePlayerPlaying ? Math.ceil(TIMEOUT - ((new Date() - new Date(startTimePlayerPlaying)))/ 1000) : 60;

    if(time < 0){
        time = 0
        if(!sent && player && player.id === match.playerPlaying.id && startTimePlayerPlaying && match.winners.length === 0 && match.playerPlaying.startTime){
            const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
            sendMovesToBackend(match, player.id, cardsFormatted);
            setSent(true)
        }
    }

    

    return <div className='clock'>
        {time}
    </div>
}
