import cardCovered from "../static/images/cards/Cover.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.svg"
import playerColoring from "../static/images/cards/ColorCardTranslation";
import { updateHandCardsOfPlayer, reloadHand } from "../util/auxiliaryAPICalls";
import { beautifyEnergy } from "./MatchLogic/utils";
import getErrorModal from "../util/getErrorModal";
import { useState } from "react";

export default function PlayerPOV({ isModifiable, isVisible, player, selectedCardState, onSelectEnergy, match}) {

    const [selectedCard, setSelectedCard] = selectedCardState ? selectedCardState : []

    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)

    const playerHandCardsSvg = playerColoring[player.color];
    const needToDraw = isModifiable && player.placed.length === 0 && player.hand.length < player.getMaxCardsInHand() && player.hand.length > 0
    const canReloadHand = match.round === 1 && !player.hasReloadedHand && isModifiable
    const canUseEnergy = player.placed.length === 0 && !player.energyUsing && !selectedCard && match.round >= 3
    const clickStyle = isModifiable && !needToDraw ? "pointer" : "default";
    const isAllowedInThisTurn = player.placed.length < match.getMaxCardsToPlace(player.id);

    function getRotationOfEnergyCard(value) {
        return 270 - value * 90;
    }

    async function handleExpandHand() {
        if (needToDraw) {
            updateHandCardsOfPlayer(match, player.id).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})
        } else if (canReloadHand) {
            reloadHand(match, player.id).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
        }
    }

    async function handleClickHand(card) {
        if (isModifiable && isAllowedInThisTurn && !needToDraw) {
            setSelectedCard(selectedCard === card ? null : card)
        }
    }

    async function handleClickEnergy() {
        if (isModifiable && player.energy !== 0 && !needToDraw && canUseEnergy) {
            onSelectEnergy(true);
        }
    }

    const playerHand = player.hand.map((card) => {
        return (
            <>
                <img key={card.id} src={card.src} onClick={() => handleClickHand(card)} className="player-image" style={{ cursor: clickStyle, border: selectedCard == card ? "3px solid white" : "none", borderRadius: "10px"}}></img>
            </>

        );
    })

    const playerEnergy =
        <>
            <img src={playerHandCardsSvg[0]} className="player-image" onClick={() => handleClickEnergy()} style={{ transform: `rotate(${getRotationOfEnergyCard(player.energy)}deg)`, cursor: player.energy == 0 || !isModifiable || needToDraw || !canUseEnergy ? "default" : "pointer" }}></img>
        </>


    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
        <>
            {errorModal}
            {player.id === match.playerPlaying.id && player.id !== match.idOfActualPlayer && <h4 className="player-text" style={{visibility: isVisible ? "visible" : "hidden", marginTop: "10px"}}>Now playing:</h4>}
            {isModifiable && player.energyUsing && <h4 className="player-text" style={{visibility: isVisible ? "visible" : "hidden", marginTop: "10px"}}>Now using: {beautifyEnergy(player.energyUsing)}</h4>}
            <div className="main-container-player" style={{visibility: isVisible ? "visible" : "hidden", filter: (!isModifiable && player.id === match.idOfActualPlayer) || !isAllowedInThisTurn? "opacity(20%)" : "none"}}>
                <div className="player-items">
                    <h3 className="username-text">
                        {player.color}:
                    </h3>
                    <h3 className="username-text">
                        {player.username}
                    </h3>
                </div>
                <div className="player-items" style={{filter: (needToDraw || canReloadHand) ? "none" : "opacity(20%)"}}>
                    <h4 className="player-text">Deck</h4>
                    <img src={arrowImage} style={{ width: "20px", height: "20px", visibility: needToDraw ? "visible": "hidden"}} />
                    <img src={cardCovered} onClick={() => handleExpandHand()} className="player-image" style={{ cursor: (needToDraw || canReloadHand) ? "pointer" : "default"}}></img>
                    {canReloadHand && <font className="small-text">Click above for new hand</font>}
                </div>
                <div className="player-items" style={{filter: needToDraw ? "opacity(20%)" : "none"}}>
                    <h4 className="player-text">Hand</h4>
                    <div style={{ width: "20px", height: "20px" }} />
                    <div className="player-hand">
                        {playerHand}
                    </div>
                </div>
                <div className="player-items" style={{ filter: player.energy === 0 || needToDraw || !canUseEnergy ? "opacity(20%)" : "none" }}>
                    <h4 className="player-text">Energy</h4>
                    <img src={arrowImage} style={{ width: "20px", height: "20px" }} />
                    {playerEnergy}
                </div>
            </div>
        </>
    );
}
