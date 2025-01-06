/* eslint-disable no-unused-vars */
import { Player } from "./player"
import { Card } from "./card"
import { Point } from "./point"
/* eslint-enable */
import { mod } from "./utils"
import { updateAllInfoFromPlayer, updateStateOfPlayer, sendMovesToBackend } from "../../util/auxiliaryAPICalls"
import { getAllCardsPlaced } from "../../util/auxiliaryAPICalls"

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
    winners

    constructor(numPlayers) {
        
        const size = Match.getSizeOfBoard(numPlayers)

        this.size = size
        this.board = Array.from({ length: this.size * this.size }, () => null)
        this.players = []
        this.matchOrder = []
        this.turn = 0
        this.round = 0
        this.losers = []
        this.winners = []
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


    //Antes de hacer el movimiento, en vez de pasarle la rotación como parámetro, ya es la propia carta la que tiene el parámetro de rotación
    async makeMove(playerId, pos, card, isNewMove) {
        this.setCard(pos, isNewMove ? card.rotate(card.rotation / 90) : card)
        
        const truePlacedDate = new Date()
        truePlacedDate.setHours(truePlacedDate.getHours()+1)
        
        card.placedDate = truePlacedDate.toJSON();

        const player = this.getPlayerById(playerId)
        player.history.push(pos)
        if(isNewMove){
            player.placed.push({ card, pos })
            
            if(player.energyUsing === "REVERSE"){
                player.energyUsing = null
            }

            const legalMoves = this.getLegalPositions(false)

            if (player.placed.length === this.getMaxCardsToPlace(playerId) || legalMoves.length === 0) {
                const cardsFormatted = player.placed.map(({ card, pos }) => card.exportPlacedCard(pos))
                return sendMovesToBackend(this, player.id, cardsFormatted);
            }
        }
        return Promise.resolve()
    }

    //Index indica si quieres la última carta (1) o la penúltima (2) TODO: reformatear a constante
    getLastCardOfPlayer(playerId, index) {
        const player = this.getPlayerById(playerId);

        if (!player) {
            throw new Error(`player with id ${playerId} is not in the match`)
        }

        return this.board[this.getIndex(player.getPosition(index))]
    }

    getLegalPositions(isUsingReverse) {
        const playerId = this.idOfActualPlayer
        const player = this.getPlayerById(playerId)

        const index = isUsingReverse && this.round > 2? 2:1;

        const lastCard = this.getLastCardOfPlayer(playerId, index);

        const positions = lastCard.outputs.map(dir => {
            return [
                player.getPosition(index).go(dir, this.size),
                dir // Rotación que hay que aplicarle a la carta cuando se coloque
            ]
        })

        const validPositions = []
        let cardObstacle, playerOfObstacle, cardBypass, positionBypass

        for(let pos of positions){
            cardObstacle = this.board[this.getIndex(pos[0])]
            if(cardObstacle === null){
                validPositions.push([...pos, false])
            } else if(this.mode === "COOPERATIVE" && !player.energyUsing && player.energy > 0 && this.round > 2){
                playerOfObstacle = this.players.filter((p) => p.history.find((po) => po.x === pos[0].x && po.y === pos[0].y ))[0]
                if(playerOfObstacle && playerOfObstacle.id !== player.id && playerOfObstacle.color === player.color){
                    positionBypass = pos[0].go(pos[1], this.size)
                    cardBypass = this.board[this.getIndex(positionBypass)]
                    if(cardBypass === null){
                        validPositions.push([positionBypass, pos[1], true])
                    }
                }
            }
        }
        
        return validPositions
    }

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

    async updateMatch(newMatchData){
        let changed = false

        if(newMatchData.turn !== this.turn || 
            newMatchData.round !== this.round ||
            !Match.areListOfPlayersEquals(newMatchData.winners, this.winners) ||
            !Match.areListOfPlayersEquals(newMatchData.matchOrder, this.matchOrder) ||
            !Match.areListOfPlayersEquals(newMatchData.losers, this.losers)) {  changed = true }
        if(changed){
            this.turn = newMatchData.turn;
            this.winners = newMatchData.winners;
            this.round = newMatchData.round;
            this.matchOrder = newMatchData.matchOrder;
            this.losers = newMatchData.losers;
            
            return getAllCardsPlaced(this)
                .then((cards) => {
                    this.loadBoard(cards);
                })
                .then(() => {
                    if (this.playerPlaying.id !== this.idOfActualPlayer){
                        return updateAllInfoFromPlayer(this, this.playerPlaying.id);
                    } else {
                        return updateStateOfPlayer(this, this.idOfActualPlayer)
                    }
                })
        }

        return Promise.resolve()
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


    static getSizeOfBoard(numPlayers) {
        switch (numPlayers) {
            case 2:
            case 3:
                return 7;
            case 4:
            case 5:
                return 9;
            case 6:
            case 7:
                return 11;
            default:
                return 13;
        }
    }
}
