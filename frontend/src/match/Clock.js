import '../static/css/match/clock.css';

import { sendMovesToBackend } from './MatchLogic/useMatch';
import { useState } from 'react';

export default function Clock({ player, match }) {

    const TIMEOUT = 60

    const [sent, setSent] = useState(false)
    
    const startTimePlayerPlaying = match.playerPlaying.startTime
    let time = Math.ceil(TIMEOUT - ((new Date() - new Date(startTimePlayerPlaying)))/ 1000);

    if(time < 0){
        time = 0
        if(!sent && player && player.id === match.playerPlaying.id && startTimePlayerPlaying && !match.winner && match.playerPlaying.startTime){
            const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
            sendMovesToBackend(match, player.id, cardsFormatted);
            setSent(true)
        }
    }

    

    return <div className='clock'>
        {time}
    </div>
}
