import { useEffect, useState } from 'react';
import '../static/css/match/clock.css';

import { sendMovesToBackend } from './MatchLogic/useMatch';

export default function Clock({ player, match }) {

    const TIMEOUT = 60

    let sent = false;
    
    const startTimePlayerPlaying = match.playerPlaying.startTime
    let time = Math.ceil(TIMEOUT - ((new Date() - new Date(startTimePlayerPlaying)))/ 1000);

    if(time < 0){
        time = 0
        if(!sent && player && startTimePlayerPlaying){
            sent = true;
            const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
            //sendMovesToBackend(match, player.id, cardsFormatted);
        }
    }

    

    return <div className='clock'>
        {time}
    </div>
}
