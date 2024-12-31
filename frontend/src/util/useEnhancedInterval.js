import { useEffect, useState } from "react";

export default function useEnhancedInterval( func, delay ){
    const [interval, setInterval] = useState(true)
    useEffect(() => {
        if(interval){
            func()
            setTimeout(() => {
                setInterval(false);
                setTimeout(() => {
                    setInterval(true);
                }, delay/2);
            }, delay/2);
        }
    }, [interval])
}