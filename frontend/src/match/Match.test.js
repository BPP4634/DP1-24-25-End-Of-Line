import { Card, Match } from "./Match";

describe('Match', () => {

    test('board size is required', () => {
        expect(() => {
            new Match()
        }).toThrow('no board size')
    })

    test('board size cannot be even', () => {
        expect(() => {
            new Match(6)
        }).toThrow('board size must be odd')
    })

    test('board is initialized', () => {
        const m = new Match(7)

        expect(m.board).toHaveLength(49)
    })

    test('set card', () => {
        const m = new Match(7)
        m.setCard(3, 3, new Card())

        expect(m.board[24]).toBeTruthy()
    })

    test('set card outside of board limits', () => {
        const m = new Match(7)

        expect(() => {
            m.setCard(30, 3, new Card())
        }).toThrow('index out of bounds')

        expect(() => {
            m.setCard(3, 30, new Card())
        }).toThrow('index out of bounds')
    })

})
