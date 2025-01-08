import { isDirection } from "./directions"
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

    rotate(n) {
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

    clone() {
        return new Card(this.input, this.outputs, this.value, this.src, this.rotation, this.id)
    }

    static initCard(c) {
        const card = this.RawCards[c.rawCard.id].clone().rotate(c.rotation)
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
