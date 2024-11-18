import defaultCard from "../static/images/cards/Cover.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.svg"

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
                <img src={energyCard} className="player-image" style={{transform: `rotate(${getRotationOfEnergyCard(energyValue)}deg)`, width: "65px", height: "65px"}}></img>
            </>
    

    return(
        <>
            <div className="main-container-player">
                <div className="player-items">
                    <h4 className="player-text">Mazo</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <img src={defaultCard} className="player-image" style={{width: "65px", height: "65px"}}></img>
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