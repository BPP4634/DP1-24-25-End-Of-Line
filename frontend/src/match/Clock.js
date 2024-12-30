import { useEffect, useState } from 'react';
import '../static/css/match/clock.css';

import { sendMovesToBackend } from './MatchLogic/useMatch';

export default function Clock({ start, player, match }) {

    const TIMEOUT = 60

    let sent = false;

    let time = Math.floor(TIMEOUT - ((new Date() - new Date(start)))/ 1000);

    if(time < 0){
        time = 0
        if(!sent && player && start){
            sent = true;
            const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
            sendMovesToBackend(match, player.id, cardsFormatted);
            
        }
    }

    

    return <div className='clock'>
        {time}
    </div>
}
