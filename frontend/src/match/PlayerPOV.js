import cardCovered from "../static/images/cards/Cover.svg"
import "../static/css/match/playerPOV.css"
import arrowImage from "../static/images/misc/down_arrow.svg"
import playerColoring from "../static/images/cards/ColorCardTranslation";
import { getHandCardsOfPlayer } from "./MatchLogic/useMatch";

// TODO: unificar selectedCard y onSelectCard en un único parámetro
export default function PlayerPOV({ isModifiable, isVisible, player, selectedCard, onSelectCard, onSelectEnergy, maxNumberOfCards, match}) {
    if (!player) return

    const playerHandCardsSvg = playerColoring[player.color];
    const clickStyle = isModifiable ? "pointer" : "default";

    function getRotationOfEnergyCard(value) {
        return 270 - value * 90;
    }

    async function handleExpandHand() {
        if (isModifiable && player.hand.length < 5) {
            getHandCardsOfPlayer(match, player.id)
                .then(() => {
                    match.refresh(match)
                })
            //TODO: falta un setMatch, esta operación debería de tenerla el match dentro?
            //TODO: LOS ATRIBUTOS SETMATCH Y MATCH SON TEMPORALES PARA QUE FUNCIONE
        }
    }

    async function handleClickHand(card) {
        const isAllowedInThisTurn = player.placed.length < maxNumberOfCards;
        if (isModifiable && isAllowedInThisTurn) {
            onSelectCard(selectedCard === card ? null : card)
        }
    }

    async function handleClickEnergy() {
        if (isModifiable && player.energy !== 0) {
            onSelectEnergy(true);
        }
    }

    const playerHand = player.hand.map((card) => {
        return (
            <>
                <img src={card.src} onClick={() => handleClickHand(card)} className="player-image" style={{ cursor: clickStyle, border: selectedCard == card ? "3px solid white" : "none" }}></img>
            </>

        );
    })

    const playerEnergy =
        <>
            <img src={playerHandCardsSvg[0]} className="player-image" onClick={() => handleClickEnergy()} style={{ transform: `rotate(${getRotationOfEnergyCard(player.energy)}deg)`, cursor: player.energy == 0 || !isModifiable ? "default" : "pointer" }}></img>
        </>



    return (
        <>
            <div className="main-container-player" style={{visibility: isVisible ? "visible" : "hidden"}}>
                <div className="player-items">
                    <h3 className="username-text">
                        {player.color}:
                    </h3>
                    <h3 className="username-text">
                        {player.username}
                    </h3>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Mazo</h4>
                    <div style={{ width: "20px", height: "20px" }} />
                    <img src={cardCovered} onClick={() => handleExpandHand()} className="player-image" style={{ cursor: clickStyle }}></img>
                </div>
                <div className="player-items">
                    <h4 className="player-text">Cartas</h4>
                    <div style={{ width: "20px", height: "20px" }} />
                    <div className="player-hand">
                        {playerHand}
                    </div>
                </div>
                <div className="player-items" style={{ filter: player.energy == 0 ? "opacity(20%)" : "none" }}>
                    <h4 className="player-text">Energía</h4>
                    <img src={arrowImage} style={{ width: "20px", height: "20px" }} />
                    {playerEnergy}
                </div>
            </div>
        </>
    );
}
