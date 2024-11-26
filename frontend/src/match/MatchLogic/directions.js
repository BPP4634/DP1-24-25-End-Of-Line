export const Directions = Object.freeze({
    NORTH: 0, // Norte
    EAST: 1, // Este
    SOUTH: 2, // Sur
    WEST: 3, // Oeste
})

export const isDirection = (dir) => {
    return dir === Directions.NORTH || dir === Directions.SOUTH || dir === Directions.EAST || dir === Directions.WEST || dir === null || dir === undefined
}
