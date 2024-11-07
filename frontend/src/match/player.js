export class Player {
    id
    color
    energy
    start

    /**
     * The list of points where the player has put a card.
     */
    history

    constructor(id, start) {
        if (!id) {
            throw new Error(`id can't be empty`)
        }

        this.id = id
        this.start = start
        this.energy = 3
        this.cards = Array.of()
        this.history = Array.of()
    }

    get position() {
        let pos
        if (this.history.length === 0) {
            pos = this.start
        } else {
            pos = this.history[this.history.length - 1]
        }
        return pos
    }



}