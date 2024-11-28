/* eslint-disable no-unused-vars */
import { Player } from "./player"
import { Card } from "./card"
import { Point } from "./point"
/* eslint-enable */
import { mod } from "./utils"
import { Cards } from "./cards"
import playerColoring from "../../static/images/cards/ColorCardTranslation"

/**
 * 
 */
export class Match {
    id
    name

    /**
     * Board size
     */
    size

    /**
     * The board is represented by an array of size*size Card objects.
     * The first element is the top left corner and the last element is the bottom rigth corner.
     */
    board

    /**
     * Array of the players of the match.
     */
    players

    matchOrder
    turn
    round

    startDate
    endDate
    creator
    mode

    constructor(size) {
        if (!size) {
            throw new Error('no board size')
        }
        if (size % 2 === 0 || size < 3) {
            throw new Error('board size must be an odd integer >= 3')
        }
        
        this.size = size
        this.board = Array.from({ length: this.size * this.size }, () => null)
        this.players = []
        this.matchOrder = []
        this.turn = 0
        this.round = 0
    }

    setCard(pos, card) {
        if (pos.x >= this.size || pos.y >= this.size) {
            throw new Error(`index out of bounds (board size is ${this.size})`)
        }

        this.board[this.getIndex(pos)] = card
    }

    /**
     * Las cartas deben estar ordenadas según se añadieron al tablero,
     * con las cartas de inicio al principio.
     */
    loadBoard(cards) {
        cards.forEach(c => {
            const card = Cards[c.rawCard.id].clone()
            card.src = playerColoring[c.color][c.rawCard.id]
            card.rotation = c.rotation

            const player = this.players.find(p => p.id === c.player.id)
            if (!player) {
                // Es una carta de inicio
                const player = new Player(c.player.id, new Point(c.x, c.y))
                player.username = c.player.username
                player.color = c.color
                this.players.push(player)
                this.setCard(new Point(c.x, c.y), card)
            } else {
                // Otra carta
                this.makeMove(this.players.indexOf(player), new Point(c.x, c.y), card)
            }
        })
    }

    /**
     * Sets the card in the position of the board, checking that it's a legal move.
     * 
     * @param {number} player the player
     * @param {Point} pos position
     * @param {Card} card the card
     */
    makeMove(player, pos, card) {
        if (!card.input) {
            throw new Error(`card has no input: ${card.input}`)
        }

        const moves = this.getLegalPositions(player)
        const move = moves.find(m => m[0].equals(pos))

        if (!move) {
            throw new Error(`illegal move ${card} on ${pos} for player ${player}`)
        }

        this.setCard(pos, card.rotateInput(move[1]))
        this.players[player].history.push(pos)
    }

    getLastCardOfPlayer(player) {
        const p = this.players[player]

        return this.board[this.getIndex(p.position)]
    }

    getLegalPositions(player) {
        const p = this.players[player]

        const lastCard = this.getLastCardOfPlayer(player)
        const positions = lastCard.outputs.map(dir => {
            return [
                p.position.go(dir, this.size),
                mod(dir + 2, 4), // Mirror direction
            ]
        })

        return positions.filter(p => this.board[this.getIndex(p[0])] === null)
    }

    get loosers() {
        // TODO: hacer algo con esto
        return []
    }

    /**
     * Returns the index of the board for the point pos
     * 
     * @param {Point} pos the point
     * @returns {number} index of the board
     */
    getIndex(pos) {
        return pos.y * this.size + pos.x
    }

}
