import { isDirection } from "./directions"
import { mod } from "./utils"

export class Card {
    id
    input
    outputs
    value
    src
    rotation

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
        return new Card(
            (this.input + n) % 4,
            this.outputs.map(o => (o + n) % 4),
            this.value,
            this.src,
            this.rotation,
            this.id,
        )
    }

    rotateInput(dir) {
        return this.rotate(mod(dir - this.input, 4))
    }

    clone() {
        return new Card(this.input, this.outputs, this.value, this.src, this.rotation, this.id)
    }
}
