import '../static/css/match/board.css'
import { Point } from './MatchLogic/point';
import { makeEnergyMessage } from '../util/auxiliaryAPICalls';


export default function Board({ size, cards, legalMoves, onPlaceCard}) {
    const boardSize = "auto ".repeat(size);

    const boardTiles = cards.map((card, i) => {
        if (!card) {
            
            const pos = new Point(i % size, Math.floor(i / size))
            const move = legalMoves.find(p => p[0].equals(pos))
            const s = move ? { backgroundColor: 'red' } : {}

            return <div className="empty-place" style={s} onClick={() => { move && onPlaceCard(pos, move[1], move.length === 3) }}></div>
        } else {
            return <img src={card.src} style={{ rotate: `${card.rotation}deg` }} className="card-placed-image" />
        }
    })

    return (
        <>
            <div className="board-container" style={{ gridTemplateColumns: boardSize }}>
                {boardTiles}
            </div>
        </>
    );
}
