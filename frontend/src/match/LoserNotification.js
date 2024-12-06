import youDied from '../static/images/loseScreen/youDied.png';
import respawn from '../static/images/loseScreen/respawn.png';
import tittle from '../static/images/loseScreen/tittleScreen.png';
import critic from '../static/audios/critic.mp3';
import minecraft from '../static/audios/minecraft.mp3';
export default function LoserNotification({ isVisible, handleExit, handleSpectate }){

    const minecraftSound = new Audio(critic);
    const minecraftSong = new Audio(minecraft);

    //TODO: Crear un css para todos los estilos de este componente

    return(
    <>
        {isVisible && <div 
            id="lose-screen" 
            style={{
                position: "fixed",
                top: 0,
                left: 0,
                width: "100vw",
                height: "100vh",
                backgroundColor: "rgba(255, 0, 0, 0.7)",
                display: "flex",
                flexDirection: "column", 
                alignItems: "center", 
                justifyContent: "center", 
                zIndex: 1000}}>
            <img src={youDied}style={{ marginBottom: "100px", width:"17%" }} />
            <div style={{ display: "flex", flexDirection: "column", alignItems: "center", gap: "20px" }}>
                <img src={respawn} style={{ cursor: "pointer", width:"135%" }} onClick={handleSpectate} />
                <img src={tittle} style={{ cursor: "pointer", width:"135%" }} onClick={handleExit} />
            </div>
        </div>}
    </>)
}