//import defaultCard from "../static/images/cards/*" añadir cuando bea ponga la imagen de carta boca abajo
import upsideDownCard from "../static/images/cards/j8/CJ80.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.png"

//TODO: convertir la flecha en un vector para ahorrar espacio

export default function PlayerPOV({ playerCards }) {
    const energyValue = playerCards.energyValue;
    const energyCard = playerCards.energyCard;
    const cards = playerCards.cards;

    function getRotationOfEnergyCard(value){
        let rotation;
        switch(value){
            case 0:
                rotation = 270;
                break;
            case 1:
                rotation = 180;
                break;
            case 2: 
                rotation = 90;
                break;
            default:
                rotation = 0;
                break;
        }
        return rotation
    }

    const playerHand = cards.map((playerCard) => {
        return(
            <>
                <img src={playerCard} className="player-image"></img>
            </>
            
        ); 
    })

    const playerEnergy = 
            <>
                <img src={energyCard} className="player-image" style={{transform: `rotate(${getRotationOfEnergyCard(energyValue)}deg)`}}></img>
            </>
    

    return(
        <>
            <div className="main-container-player">
                <div className="player-items">
                    <h4 className="player-text">Mazo</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <img src={upsideDownCard} className="player-image"></img>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Cartas</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <div className="player-hand">
                        {playerHand}
                    </div>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Energía</h4>
                    <img src={arrowImage} style={{width: "20px", height: "20px"}}/>
                    {playerEnergy}
                </div>
            </div>
        </>
    );
}