import { useEffect, useState } from 'react';
import '../static/css/match/clock.css';

export default function Clock({ start }) {

    const TIMEOUT = 60

    let time = Math.floor(TIMEOUT - ((new Date() - new Date(start)))/ 1000);

    if(time < 0){
        time = 0
    }

    return <div className='clock'>
        {time}
    </div>
}
