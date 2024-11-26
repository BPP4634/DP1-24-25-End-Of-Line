import { describe, expect, test } from '@jest/globals'
import { Player } from './player'

describe('Player', () => {

    test('create player', () => {
        const p = new Player(1)

        expect(p).toBeTruthy()
    })

    test('create player without id', () => {
        expect(() => new Player()).toThrow(`id can't be empty`)
    })


})
