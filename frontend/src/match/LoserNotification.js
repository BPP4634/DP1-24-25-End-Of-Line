import { useEffect } from 'react';
import youDied from '../static/images/loseScreen/youDied.png';
import respawn from '../static/images/loseScreen/respawn.png';
import tittle from '../static/images/loseScreen/tittleScreen.png';
import critic from '../static/audios/critic.mp3';
import minecraft from '../static/audios/minecraft.mp3';
import "../static/css/match/lose.css"

export default function LoserNotification({ isVisible, handleExit, handleSpectate }) {

    const criticSound = new Audio(critic);
    const minecraftSong = new Audio(minecraft);

    useEffect(() => {
        if (isVisible) {
            criticSound.play();
            minecraftSong.play();
            minecraftSong.loop = true;
        } else {
            minecraftSong.pause();
            minecraftSong.currentTime = 0;
        }
    }, [isVisible]);

    return (
        <>
            {isVisible && (
                <div className="losing">
                    <img src={youDied} style={{ marginBottom: "100px", width: "17%" }} />
                    <div className="buttons">
                        <img src={respawn} style={{ cursor: "pointer", width: "135%" }} onClick={handleSpectate} />
                        <img src={tittle} style={{ cursor: "pointer", width: "135%" }} onClick={handleExit} />
                    </div>
                </div>
            )}
        </>
    );
}
