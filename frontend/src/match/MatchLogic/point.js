import { Directions } from "./directions"
import { mod } from "./utils"

export class Point {
    x
    y

    constructor(x, y) {
        if (x < 0 || y < 0) {
            throw new Error(`point coordinates cannot be negative: (${x}, ${y})`)
        }

        this.x = x
        this.y = y
    }

    equals(point) {
        return this.x === point.x && this.y === point.y
    }

    go(dir, size) {
        switch (dir) {
            case Directions.NORTH:
                return new Point(this.x, mod(this.y - 1, size))
            case Directions.EAST:
                return new Point(mod(this.x + 1, size), this.y)
            case Directions.SOUTH:
                return new Point(this.x, mod(this.y + 1, size))
            case Directions.WEST:
                return new Point(mod(this.x - 1, size), this.y)
            default:
                throw new Error('unreachable');
        }
    }

}
