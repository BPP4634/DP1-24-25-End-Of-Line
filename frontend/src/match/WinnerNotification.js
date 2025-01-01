import "../static/css/match/win.css";
import { useEffect } from 'react';
import lolAudio from "../static/audios/victory.mp3";
import lolWin from "../static/images/lolVictory.png";
import lolButton from "../static/images/lolbutton.jpg";

export default function WinnerNotification({ isVisible, handleExit }) {
    const audio = new Audio(lolAudio);
    useEffect(() => {
        if (isVisible) {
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
