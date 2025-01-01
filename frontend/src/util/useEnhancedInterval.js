import { useEffect, useState } from "react";

export default function useEnhancedInterval( func, delay ){
    const [interval, setInterval] = useState(true)
    useEffect(() => {
        setTimeout(() => {
            setInterval(!interval);
        }, delay);
        func()
    }, [interval])
}