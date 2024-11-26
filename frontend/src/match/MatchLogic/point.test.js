import { Point } from "./point"

describe('Point', () => {

    test('create point', () => {
        const p = new Point(0, 3)

        expect(p).toBeTruthy()
    })

    test('create negative point', () => {
        expect(() => new Point(-1, 2)).toThrow('point coordinates cannot be negative')
    })

})
