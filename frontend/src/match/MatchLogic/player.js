export class Player {
    id
    username
    color
    energy
    energyUsing
    start
    startTime

    /**
     * The list of points where the player has put a card.
     */
    history

    hand
    placed

    constructor(id, start) {
        if (!id) {
            throw new Error(`id can't be empty`)
        }

        this.id = id
        this.start = start
        this.energy = 3
        this.cards = Array.of()
        this.history = Array.of()
        this.hand = Array.of()
        this.placed = Array.of()
    }

    get position() {
        let pos
        if (this.history.length === 0) {
            pos = this.start
        } else {
            pos = this.history[this.history.length - 1]
            if (this.energyUsing === "REVERSE") {
                pos = this.history[this.history.length - 2]
            } else {
                pos = this.history[this.history.length - 1]
            }
        }
        return pos
    }

    getMaxCardsInHand(){
        switch(this.energyUsing){
            case "EXTRA_GAS": return 6
            default: return 5
        }
    }

}
