import cardCovered from "../static/images/cards/Cover.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.svg"
import playerColoring from "../static/images/cards/ColorCardTranslation";
import { Text } from 'react'

export default function PlayerPOV({ playerData, parentStates}) {
    const isModifiable = playerData.isModifiable;
    const playerObject = playerData.playerObject;
    const playerState = playerData.state;
    const playerHandCards = playerData.handCards;

    const playerHandCardsSvg = playerColoring[playerHandCards[0].color];

    const [cardSelected, setCardSelected] = isModifiable ? parentStates.cardSelected : [null, null];
    const [isEnergySelected, setIsEnergySelected] = isModifiable ? parentStates.energySelected : [null, null];

    const clickStyle = isModifiable ? "pointer" : "default";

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

    async function handleExpandHand(){
        if(isModifiable && playerHandCards.length < 5){
            console.log("TODO: Petición de robar cartas");
        }
        //Aquí debería de ir un fetch al backend para añadir cartas a mi mano después de que termine el turno del resto
    }

    async function handleClickHand(cardClicked) {
        if(isModifiable){
            setCardSelected(cardClicked);
        }
    }

    async function handleClickEnergy() {
        if (isModifiable && playerState.energy !== 0){
            setIsEnergySelected(true);
        }
    }

    const playerHand = playerHandCards.map((playerCard) => {
        const rawCardId = playerCard.rawCard.id;
        console.log(cardSelected);
        console.log(playerCard === cardSelected);
        return(
            <>
                <img src={playerHandCardsSvg[rawCardId]} onClick={() => handleClickHand(playerCard)} className="player-image" style={{cursor: clickStyle, border: cardSelected == playerCard ? "10px solid white" : "none"}}></img>
            </>
            
        ); 
    })

    const playerEnergy = 
    <>
        <img src={playerHandCardsSvg[10]} className="player-image" onClick={() => handleClickEnergy()} style={{transform: `rotate(${getRotationOfEnergyCard(playerState.energy)}deg)`, cursor: playerState.energy == 0 || !isModifiable ? "default" : "pointer"}}></img>
    </>
    
    

    return(
        <>
            <div className="main-container-player">
                <div className="player-items">
                    <h3 className="username-text">
                        {playerHandCards[0].color}:
                    </h3>
                    <h3 className="username-text">
                        {playerObject.username}
                    </h3>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Mazo</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <img src={cardCovered} onClick={() => handleExpandHand()} className="player-image" style={{cursor: clickStyle}}></img>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Cartas</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <div className="player-hand">
                        {playerHand}
                    </div>
                </div>
                <div className="player-items" style={{filter: playerState.energy == 0 ? "opacity(20%)": "none"}}>
                    <h4 className="player-text">Energía</h4>
                    <img src={arrowImage} style={{width: "20px", height: "20px"}}/>
                    {playerEnergy}
                </div>
            </div>
        </>
    );
}