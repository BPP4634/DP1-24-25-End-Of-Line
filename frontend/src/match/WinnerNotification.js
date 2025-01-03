import "../static/css/match/win.css";
import { useEffect } from 'react';
import lolAudio from "../static/audios/Victory.mp3";
import lolWin from "../static/images/lolVictory.png";
import lolButton from "../static/images/lolbutton.jpg";

export default function WinnerNotification({ isVisible, handleExit }) {
    
    useEffect(() => {
        const audio = new Audio(lolAudio);
        if (isVisible) {
            console.log("Hola")
            audio.play();
        } else {
            audio.pause();
            audio.currentTime = 0;
        }
    }, [isVisible]);

    return (
        <>
            {isVisible && (
                <div className="winning">
                    <img src={lolWin} className="image"/>
                    <img src={lolButton} className="button" onClick={handleExit}/>
                </div>
            )}
        </>
    );
}
