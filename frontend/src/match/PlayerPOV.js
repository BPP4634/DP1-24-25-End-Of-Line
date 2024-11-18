import defaultCard from "../static/images/cards/Cover.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.svg"
import { useEffect, useState } from "react";

export default function PlayerPOV({ playerCards, states}) {
    const energyValue = playerCards.energyValue;
    const energyCard = playerCards.energyCard;

    const [cardSelected, setCardSelected] = states.cardSelected;
    const [isEnergySelected, setIsEnergySelected] = states.energySelected;
    const [handCards, setHandCards] = states.handCards;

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
        console.log("Por hacer");
        if(handCards.length < 5){
            const copyOfHandCards = handCards;
            copyOfHandCards.push(copyOfHandCards[0]);
            setHandCards(copyOfHandCards);
        }
        //Aquí debería de ir un fetch al backend para añadir cartas a mi mano después de que termine el turno del resto
    }

    async function handleClickHand(cardClicked) {
        setCardSelected(cardClicked);
    }

    async function handleClickEnergy() {
        if (energyValue !== 0){
            setIsEnergySelected(true);
        }
    }

    const playerHand = handCards.map((playerCard) => {
        return(
            <>
                <img src={playerCard} onClick={() => handleClickHand(playerCard)} className="player-image"></img>
            </>
            
        ); 
    })

    const playerEnergy = 
            <>
                <img src={energyCard} className="player-image" onClick={() => handleClickEnergy()} style={{transform: `rotate(${getRotationOfEnergyCard(energyValue)}deg)`, cursor: energyValue == 0 ? "default" : "pointer"}}></img>
            </>
    
    

    return(
        <>
            <div className="main-container-player">
                <div className="player-items">
                    <h4 className="player-text">Mazo</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <img src={defaultCard} onClick={() => handleExpandHand()} className="player-image"></img>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Cartas</h4>
                    <div style={{width: "20px", height: "20px"}}/>
                    <div className="player-hand">
                        {playerHand}
                    </div>
                </div>
                <div className="player-items" style={{filter: energyValue == 0 ? "opacity(20%)": "none"}}>
                    <h4 className="player-text">Energía</h4>
                    <img src={arrowImage} style={{width: "20px", height: "20px"}}/>
                    {playerEnergy}
                </div>
            </div>
        </>
    );
}