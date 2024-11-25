import { useEffect, useState } from 'react';
import '../static/css/match/matchOrder.css'
import arrowImage from "../static/images/misc/down_arrow.svg"

export default function MatchInfo({ match }){

    const [blinkingEffect, setBlinkingEffect] = useState(true);

    const matchOrder = match.matchOrder;
    const turn = match.turn;
    const round = match.round;
    const losers = match.losers;
    const actualPlayers = match.players.length - match.losers.length;

    useEffect(() => {
        if(blinkingEffect){
            setTimeout(() => {
                setBlinkingEffect(false);
                setTimeout(() => {
                    setBlinkingEffect(true);
                }, 700);
            }, 700);
        }
    }, [blinkingEffect])

    const playersPlaying = matchOrder.map((player) => {
        const index = matchOrder.indexOf(player);
        const isPlayerTurn = index === turn;
        const hasPlayerLost = losers.some((loser) => loser.id == player.id);
        return (
            <div className='match-order-player'>
                <h5 className='match-order-player-text' style={{textDecoration: hasPlayerLost ? "line-through" : "none"}}>
                    {index + 1}.- {player.username}
                </h5>
                {isPlayerTurn && blinkingEffect && <img src={arrowImage} style={{width: "20px", height: "20px", rotate: "90deg"}}/>}
            </div>
        );
    })

    return( 
    <>  
        <div className='match-order-container' style={{marginBottom: "100px"}}>
            <h4 className='match-round-text'>Round {round}</h4>
            <h4 className='match-players-text'>{actualPlayers} of {match.players.length} players left</h4>
        </div>
        <div className="match-order-container">
            <h4 className='match-order-title'>Match flow</h4>
            {playersPlaying}
        </div>
    </>
    );
}