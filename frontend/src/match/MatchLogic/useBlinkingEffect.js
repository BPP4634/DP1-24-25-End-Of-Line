import { useEffect, useState } from "react";

export default function useBlinkingEffect(){
    const [blinkingEffect, setBlinkingEffect] = useState(true)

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