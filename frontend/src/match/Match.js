export const Directions = Object.freeze({
    NORTH: 0, // Norte
    SOUTH: 1, // Sur
    EAST: 2, // Este
    WEST: 3, // Oeste
})


export class Card {
    input
    outputs

    constructor(input, outputs) {
        this.input = input
        this.outputs = outputs
    }
}

/**
 * 
 */
export class Match {
    size

    /**
     * Board is represented by an array of size*size Card objects.
     * The first element is the top left corner and the last element is the bottom rigth corner.
     */
    #board

    constructor(size) {
        if (!size) {
            throw new Error('no board size')
        }
        if (size % 2 === 0) {
            throw new Error('board size must be odd')
        }

        this.size = size
        this.#board = Array.from({ length: this.size * this.size }, () => null)
    }

    get board() {
        return this.#board
    }

    setCard(x, y, card) {
        if (x < 0 || x >= this.size || y < 0 || y >= this.size) {
            throw new Error(`index out of bounds (board size is ${this.size})`)
        }

        this.#board[y * this.size + x] = card
    }

    /**
     * Sets the Card card in the position (x, y) of the board, checking that it's a legal move.
     * 
     * @param {number} x x position
     * @param {number} y y position
     * @param {Card} card the card
     */
    putCard(x, y, card) {

    }

}
