import { useEffect } from "react";

export default function useBlinkingEffect({ blinkingEffect, setBlinkingEffect }){
    useEffect(() => {
        if (blinkingEffect) {
            setTimeout(() => {
                setBlinkingEffect(false);
                setTimeout(() => {
                    setBlinkingEffect(true);
                }, 700);
            }, 700);
        }
    }, [blinkingEffect])
    return blinkingEffect;
}