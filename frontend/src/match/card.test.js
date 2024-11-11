import { describe, expect, test } from '@jest/globals'
import { Card } from "./card"
import { Directions } from "./directions"

describe('Card', () => {

    test('create card', () => {
        const c = new Card(Directions.SOUTH, [Directions.NORTH, Directions.EAST])

        expect(c).toBeTruthy()
    })

    test('create card with invalid input', () => {
        expect(() => {
            new Card(7, [Directions.NORTH, Directions.EAST])
        }).toThrow('is not a valid direction')
    })

    test('create card with invalid outputs', () => {
        expect(() => {
            new Card(Directions.SOUTH, Directions.NORTH)
        }).toThrow('outputs must be an array of directions')
    })

    test('rotate card', () => {
        const c1 = new Card(Directions.SOUTH, [Directions.NORTH], 1)
        expect(c1.rotate(2)).toEqual(new Card(Directions.NORTH, [Directions.SOUTH], 1))
        
        const c2 = new Card(Directions.SOUTH, [Directions.WEST], 2)
        expect(c2.rotate(1)).toEqual(new Card(Directions.WEST, [Directions.NORTH], 2))

        const c3 = new Card(Directions.WEST, [Directions.NORTH, Directions.SOUTH], 2)
        expect(c3.rotate(1)).toEqual(new Card(Directions.NORTH, [Directions.EAST, Directions.WEST], 2))
    })

    test('rotate input', () => {
        const c1 = new Card(Directions.SOUTH, [Directions.NORTH], 1)
        expect(c1.rotateInput(Directions.EAST)).toEqual(new Card(Directions.EAST, [Directions.WEST], 1))
        
        const c2 = new Card(Directions.SOUTH, [Directions.WEST], 2)
        expect(c2.rotateInput(Directions.NORTH)).toEqual(new Card(Directions.NORTH, [Directions.EAST], 2))

        const c3 = new Card(Directions.WEST, [Directions.NORTH, Directions.SOUTH], 2)
        expect(c3.rotateInput(Directions.SOUTH)).toEqual(new Card(Directions.SOUTH, [Directions.WEST, Directions.EAST], 2))
    })

})
