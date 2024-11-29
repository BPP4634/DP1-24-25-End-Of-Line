import { isDirection } from "./directions"
import { mod } from "./utils"
import playerColoring from "../../static/images/cards/ColorCardTranslation"
import { Directions } from "./directions"

export class Card {
    id
    input
    outputs
    value
    src
    rotation
    placedDate

    static RawCards = Object.freeze({
        9: new Card(null, [Directions.NORTH], null, null, null, null),
        2: new Card(Directions.SOUTH, [Directions.NORTH], 1, null, null, null),
        4: new Card(Directions.SOUTH, [Directions.WEST], 2, null, null, null),
        3: new Card(Directions.SOUTH, [Directions.EAST], 2, null, null, null),
        6: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH], 3, null, null, null),
        5: new Card(Directions.SOUTH, [Directions.EAST, Directions.NORTH], 3, null, null, null),
        7: new Card(Directions.SOUTH, [Directions.WEST, Directions.EAST], 4, null, null, null),
        8: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 5, null, null, null),
        1: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 0, null, null, null),
    })

    constructor(input, outputs, value, src, rotation, id) {
        if (!isDirection(input)) {
            throw new Error(`input ${input} is not a valid direction`)
        }

        if (typeof outputs !== "object" && typeof outputs !== "undefined") {
            throw new Error(`outputs must be an array of directions, it's ${typeof outputs}`)
        }

        if (!value) {
            value = 0
        }

        this.input = input
        this.outputs = outputs
        this.value = value
        this.src = src
        this.rotation = rotation
        this.id = id
    }

    /**
     * Returns a new card rotated n times clockwise
     * 
     * @param {number} n times to rotate the card clockwise
     * @returns the rotated card
     */
    rotate(n) {
        //TODO: este código es lioso, se puede simplificar y aporta poco ahora mismo
        const newCard = new Card(
            (this.input + n) % 4,
            this.outputs.map(o => (o + n) % 4),
            this.value,
            this.src,
            this.rotation,
            this.id
        )
        newCard.placedDate = this.placedDate
        return newCard;
    }

    rotateInput(dir) {
        return this.rotate(mod(dir - this.input, 4))
    }

    clone() {
        return new Card(this.input, this.outputs, this.value, this.src, this.rotation, this.id)
    }

    static initCard(c) {
        if(c.rotation == null){
            c.rotation = 2
        }
        if(c.placedDate) console.log(c.placedDate)
        const card = this.RawCards[c.rawCard.id].rotateInput(c.rotation)
        card.src = playerColoring[c.color][c.rawCard.id]
        card.rotation = c.rotation * 90
        card.id = c.id
        card.placedDate = c.placedDate
        return card
    }

    exportPlacedCard(pos) {
        return {
            id: this.id,
            x: pos.x,
            y: pos.y,
            rotation: this.rotation / 90,
            placedDate: this.placedDate
        }
    }
}
