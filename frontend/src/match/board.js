import card from "../static/images/cards/j1/CJ10.svg"
export default function Board() {

    

    const match = {
        boardSize: "MEDIUM"
    }


    function calculateBoardSize(boardSize){
        let size;
        switch (boardSize){
            case "SMALL":
                size = 7;
                break;
            case "MEDIUM":
                size = 9;
                break;
        }
        return size;
    }

    const square = <img src={card} className="card-image"></img>;

    const boardSize = "auto ".repeat(calculateBoardSize(match.boardSize));

    const boardTiles = Array.from({ length: calculateBoardSize(match.boardSize)**2 }, (_, i) =>square);

    console.log(boardTiles);

    return (
        <>
            <div className="board-container" style={{gridTemplateColumns: boardSize}}>
                {boardTiles}
            </div>
        </>
    );
}