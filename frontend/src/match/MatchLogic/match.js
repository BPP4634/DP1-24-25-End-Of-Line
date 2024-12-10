/* eslint-disable no-unused-vars */
import { Player } from "./player"
import { Card } from "./card"
import { Point } from "./point"
/* eslint-enable */
import { mod } from "./utils"
import { getAllInfoFromPlayer, sendMovesToBackend } from "./useMatch"
import { getAllCardsPlaced } from "./useMatch"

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

    idOfActualPlayer

    matchOrder
    turn
    round

    startDate
    endDate
    creator
    mode

    losers
    winner

    setMatch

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
        this.losers = []
        this.winner = null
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
            const card = Card.initCard(c)

            const player = this.players.find(p => p.id === c.player.id)
            if(!this.board[this.getIndex(new Point(c.x, c.y))])
                if (!player) {
                    // Es una carta de inicio
                    const player = new Player(c.player.id, new Point(c.x, c.y))
                    player.username = c.player.username
                    player.color = c.color
                    this.players.push(player)
                    this.setCard(new Point(c.x, c.y), card)
                } else {
                    // Otra carta
                    this.makeMove(player.id, new Point(c.x, c.y), card, false)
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
    makeMove(playerId, pos, card, isNewMove) {
        
        if (card.input===null) {
            throw new Error(`card has no input: ${card.input}`)
        }

        // No sé cuándo se ha usado la energía, así que no sé calcular si los movimientos son legales.
        // const moves = this.getLegalPositions(playerId)
        // const move = moves.find(m => m[0].equals(pos))

        // if (!move) {
        //     throw new Error(`illegal move ${card} on ${pos} for playerId ${playerId}`)
        // }
        this.setCard(pos, card.rotateInput(mod((card.rotation / 90) + 2, 4)))
        const truePlacedDate = new Date()
        truePlacedDate.setHours(truePlacedDate.getHours()+1)
        if(this.getPlayerById(playerId).energyUsing === "REVERSE" ) {
            this.getPlayerById(playerId).energyUsing = null
        }
        card.placedDate = truePlacedDate.toJSON();

        const player = this.getPlayerById(playerId)
        player.history.push(pos)
        if(isNewMove){
            player.placed.push({ card, pos })
            const legalMoves = this.getLegalPositions(playerId)
            if (player.placed.length === this.getMaxCardsToPlace(playerId) || legalMoves.length === 0) {
                const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
                sendMovesToBackend(this, player.id, cardsFormatted);
            }
        }

        
    }

    getLastCardOfPlayer(playerId) {
        const player = this.getPlayerById(playerId);

        if (!player) {
            throw new Error(`player with id ${playerId} is not in the match`)
        }

        return this.board[this.getIndex(player.position)]
    }

    getLegalPositions(playerId) {
        const player = this.getPlayerById(playerId);

        const lastCard = this.getLastCardOfPlayer(playerId)
        const positions = lastCard.outputs.map(dir => {
            return [
                player.position.go(dir, this.size),
                mod(dir + 2, 4), // Mirror direction
            ]
        })

        return positions.filter(p => this.board[this.getIndex(p[0])] === null)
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

    getPlayerById(playerId) {
        return this.players.find(p => p.id === playerId);
    }

    get playerPlaying() {
        return this.players.find(p => p.id === this.matchOrder[this.turn].id);
    }

    getMaxCardsToPlace(playerId) {
        const requestedPlayer = this.getPlayerById(playerId)
        
        let modifier

        switch (requestedPlayer.energyUsing){
            case "ACCELERATION": modifier = 1; break;
            case "BRAKE": modifier = -1; break;
            default: modifier = 0; break;
        }

        switch (this.round) {
            case 1:
                return 1 + modifier;
            default:
                return 2 + modifier;
        }
    }



    updateMatch(newMatchData, needsRefresh){
        let changed = false

        if(newMatchData.turn !== this.turn) { this.turn = newMatchData.turn; changed = true }
        if(newMatchData.winner !== this.winner) { this.winner = newMatchData.winner; changed = true }
        if(newMatchData.round !== this.round) { this.round = newMatchData.round; changed = true }
        if(!Match.areListOfPlayersEquals(newMatchData.matchOrder, this.matchOrder)) { this.matchOrder = newMatchData.matchOrder; changed = true }
        if(!Match.areListOfPlayersEquals(newMatchData.losers, this.losers)) { this.losers = newMatchData.losers; changed = true }
        
        //TODO: hacer que se recargue la mano del jugador que le toca ahora cuando pulse su mazo y que no le deje colocar cartas a no ser que clique ahí

        if(changed && needsRefresh){
            getAllCardsPlaced(this)
                .then((cards) => {
                    this.loadBoard(cards);
                })
                .then(() => {
                    if (this.playerPlaying.id !== this.idOfActualPlayer){
                        getAllInfoFromPlayer(this, this.playerPlaying.id);
                    }
                })
                .then(() => {
                    this.refresh(this);
                });
        }
    }

    static areListOfPlayersEquals(list1, list2){

        if(!list1) list1 = []
        if(!list2) list2 = []
        if(list1.map((p) => p.id).join(',') === list2.map((p) => p.id).join(',')){
            return true
        }
        else {
            return false
        }
    }

    refresh(match){
        this.setMatch(match)
    }
}
