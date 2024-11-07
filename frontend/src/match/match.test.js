import { describe, expect, test } from '@jest/globals'
import { Card } from './card'
import { Match } from './match'
import { Point } from './point'
import { Player } from './player'
import { Cards } from './cards'
import { Directions } from './directions'

describe('Match', () => {

    test('board size is required', () => {
        expect(() => {
            new Match()
        }).toThrow('no board size')
    })

    test('board size cannot be even', () => {
        expect(() => {
            new Match(6)
        }).toThrow('board size must be an odd integer')
    })

    test('board size cannot be less that 3', () => {
        expect(() => {
            new Match(-1)
        }).toThrow('board size must be an odd integer')
    })

    test('board is initialized', () => {
        const m = new Match(7)

        expect(m.board).toHaveLength(49)
    })

    test('set card', () => {
        const m = new Match(7)
        m.setCard(new Point(3, 3), new Card(null))

        expect(m.board[24]).toBeTruthy()
    })

    test('set card outside of board limits', () => {
        const m = new Match(7)

        expect(() => {
            m.setCard(new Point(30, 3), new Card(null))
        }).toThrow('index out of bounds')

        expect(() => {
            m.setCard(new Point(3, 30), new Card(null))
        }).toThrow('index out of bounds')
    })

    test('last card of empty board', () => {
        const players = [
            new Player(1, new Point(1, 2)),
            new Player(2, new Point(3, 2)),
        ]

        const m = new Match(5)
        m.players = players
        m.board = [
            null, null, null, null, null,
            null, null, null, null, null,
            null, Cards[0], null, Cards[0], null,
            null, null, null, null, null,
            null, null, null, null, null,
        ]

        expect(m.getLastCardOfPlayer(0)).toEqual(Cards[0])
        expect(m.getLastCardOfPlayer(1)).toEqual(Cards[0])
    })

    test('legal positions of empty board', () => {
        const players = [
            new Player(1, new Point(1, 2)),
            new Player(2, new Point(3, 2)),
        ]

        const m = new Match(5)
        m.players = players
        m.board = [
            null, null, null, null, null,
            null, null, null, null, null,
            null, Cards[0], null, Cards[0], null,
            null, null, null, null, null,
            null, null, null, null, null,
        ]

        const moves = m.getLegalPositions(0)

        expect(moves).toEqual([
            [new Point(1, 1), Directions.SOUTH]
        ])
    })

    test('make move with card without input', () => {
        const m = new Match(5)

        expect(() => {
            m.makeMove(0, new Point(1, 1), new Card())
        }).toThrow('card has no input')
    })

    test('make move', () => {
        const players = [
            new Player(1, new Point(1, 2)),
            new Player(2, new Point(3, 2)),
        ]

        const m = new Match(5)
        m.players = players
        m.board = [
            null, null, null, null, null,
            null, null, null, null, null,
            null, Cards[0], null, Cards[0], null,
            null, null, null, null, null,
            null, null, null, null, null,
        ]

        m.makeMove(0, new Point(1, 1), Cards[2])
        m.makeMove(1, new Point(3, 1), Cards[4])
        m.makeMove(0, new Point(0, 1), Cards[7])
        m.makeMove(0, new Point(4, 1), Cards[1])

        expect(m.board[m.getIndex(new Point(1, 1))]).toEqual(Cards[2])
        expect(m.board[m.getIndex(new Point(3, 1))]).toEqual(Cards[4])
        expect(m.board[m.getIndex(new Point(0, 1))]).toEqual(
            new Card(Directions.EAST, [Directions.SOUTH, Directions.WEST, Directions.NORTH], 5)
        )
        expect(m.board[m.getIndex(new Point(4, 1))]).toEqual(
            new Card(Directions.EAST, [Directions.WEST], 1)
        )
    })

})
