import '../static/css/match/board.css'


export default function Board({ cards, legalMoves }) {


    const match = {
        boardSize: "MEDIUM"
    }


    function calculateBoardSize(boardSize) {
        let size;
        switch (boardSize) {
            case "SMALL":
                size = 7;
                break;
            case "MEDIUM":
                size = 9;
                break;
        }
        return size;
    }

    const size = calculateBoardSize(match.boardSize)
    const boardSize = "auto ".repeat(size);

    const boardTiles = cards.map((c, i) => {
        if (!c) {
            const highlight = legalMoves.find(p => (i % size === p[0].x) && (Math.floor(i / size) === p[0].y))
            const s = highlight ? { backgroundColor: 'red' } : {}
            return <div className="empty-place" style={s}></div>
        }
        return <img src={c.src} style={{ rotate: `${c.rotation}deg` }} className="card-placed-image" />
    })

    return (
        <>
            <div className="board-container" style={{ gridTemplateColumns: boardSize }}>
                {boardTiles}
            </div>
        </>
    );
}
