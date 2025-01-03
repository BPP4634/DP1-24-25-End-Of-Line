import { useEffect } from 'react';
import youDied from '../static/images/loseScreen/youDied.png';
import respawn from '../static/images/loseScreen/respawn.png';
import tittle from '../static/images/loseScreen/tittleScreen.png';
import critic from '../static/audios/critic.mp3';
import minecraft from '../static/audios/minecraft.mp3';
import "../static/css/match/lose.css"

export default function LoserNotification({ isVisible, setIsVisible, handleExit, handleSpectate }) {

    

    useEffect(() => {
        const criticSound = new Audio(critic);
        const minecraftSong = new Audio(minecraft);
        if (isVisible) {
            criticSound.play();
            //minecraftSong.play();
            minecraftSong.loop = true;
        } else {
            minecraftSong.pause();
            minecraftSong.currentTime = 0;
        }
    }, [isVisible]);

    //TODO: cambiar el index por una constante para indicar si es la pantalla de salida o la de espectear
    function handleAnyClick(index){
        setIsVisible(false);
        switch(index){
            case 0: handleSpectate(); break;
            default: handleExit(); break;
        }
    }

    return (
        <>
            {isVisible && (
                <div className="losing">
                    <img src={youDied} style={{ marginBottom: "100px", width: "17%" }} />
                    <div className="buttons">
                        <img src={respawn} style={{ cursor: "pointer", width: "135%" }} onClick={() => handleAnyClick(0)}/>
                        <img src={tittle} style={{ cursor: "pointer", width: "135%" }} onClick={() => handleAnyClick(1)} />
                    </div>
                </div>
            )}
        </>
    );
}
