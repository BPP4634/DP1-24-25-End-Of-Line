import { Card } from "./card"
import { Directions } from "./directions"

export const Cards = Object.freeze({
    9: new Card(null, [Directions.NORTH]),
    2: new Card(Directions.SOUTH, [Directions.NORTH], 1),
    4: new Card(Directions.SOUTH, [Directions.WEST], 2),
    3: new Card(Directions.SOUTH, [Directions.EAST], 2),
    6: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH], 3),
    5: new Card(Directions.SOUTH, [Directions.EAST, Directions.NORTH], 3),
    7: new Card(Directions.SOUTH, [Directions.WEST, Directions.EAST], 4),
    8: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 5),
    1: new Card(Directions.SOUTH, [Directions.WEST, Directions.NORTH, Directions.EAST], 0),
})
