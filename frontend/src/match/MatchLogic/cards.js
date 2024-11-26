import { Card } from "./card"
import { Directions } from "./directions"

export const Cards = Object.freeze({
    9: new Card(null, [Directions.NORTH], null, null, null, 9),
    2: new Card(Directions.SOUTH, [Directions.NORTH], 1, null, null, 2),
    4: new Card(Directions.SOUTH, [Directions.WEST], 2, null, null, 4),
    3: new Card(Directions.SOUTH, [Directions.EAST], 2, null, null, 3),
    6: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH], 3, null, null, 6),
    5: new Card(Directions.SOUTH, [Directions.EAST, Directions.NORTH], 3, null, null, 5),
    7: new Card(Directions.SOUTH, [Directions.WEST, Directions.EAST], 4, null, null, 7),
    8: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 5, null, null, 8),
    1: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 0, null, null, 1),
})
