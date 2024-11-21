import card from "../static/images/cards/j1/CJ10.svg"
export default function Board({ cards }) {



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

    const boardSize = "auto ".repeat(calculateBoardSize(match.boardSize));

    const boardTiles = cards.map(c => c ? <img src={c.src} style={{ rotate: `${c.rotation}deg` }} className="card-image" /> : <div className="card-image"></div>)

    console.log(boardTiles);

    return (
        <>
            <div className="board-container" style={{ gridTemplateColumns: boardSize }}>
                {boardTiles}
            </div>
        </>
    );
}
