import { useEffect, useState } from 'react';
import '../static/css/match/clock.css';

export default function Clock({ start, duration }) {
    const [time, setTime] = useState((new Date(start) - new Date() + duration * 1000) / 1000)

    useEffect(() => {
        const interval = setInterval(() => {
            setTime((new Date(start) - new Date() + duration * 1000) / 1000)
        }, 200)
        return () => clearInterval(interval)
    }, [start, duration])

    return <div className='clock'>
        {time / 60 | 0}:{Math.abs(time % 60) | 0}
    </div>
}
