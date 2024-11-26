import { useEffect, useState } from 'react'
import '../static/css/match/matchOrder.css'
import arrowImage from "../static/images/misc/down_arrow.svg"

export default function MatchInfo({ match }) {

    const [blinkingEffect, setBlinkingEffect] = useState(true);

    const actualPlayers = match.players.length - match.loosers.length;

    useEffect(() => {
        if (blinkingEffect) {
            setTimeout(() => {
                setBlinkingEffect(false);
                setTimeout(() => {
                    setBlinkingEffect(true);
                }, 700);
            }, 700);
        }
    }, [blinkingEffect])

    const playersPlaying = match.matchOrder.map((player, index) => {
        const isPlayerTurn = index === match.turn;
        const hasPlayerLost = match.loosers.some((loser) => loser.id === player.id)
        return (
            <div className='match-order-player'>
                <h5 className='match-order-player-text' style={{ textDecoration: hasPlayerLost ? "line-through" : "none" }}>
                    {index + 1}.- {player.username}
                </h5>
                {isPlayerTurn && blinkingEffect && <img src={arrowImage} style={{ width: "20px", height: "20px", rotate: "90deg" }} />}
            </div>
        );
    })

    return (
        <>
            <div className='match-order-container' style={{ marginBottom: "100px" }}>
                <h4 className='match-round-text'>Round {match.round}</h4>
                <h4 className='match-players-text'>{actualPlayers} of {match.players.length} players left</h4>
            </div>
            <div className="match-order-container">
                <h4 className='match-order-title'>Match flow</h4>
                {playersPlaying}
            </div>
        </>
    );
}
