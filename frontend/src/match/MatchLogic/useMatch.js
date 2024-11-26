import { useEffect, useState } from 'react'
import tokenService from '../../services/token.service.js'
import useFetchState from '../../util/useFetchState.js'
import { Match } from './match'
import { getAllCardsPlaced, getHandCardsOfPlayer } from './deleteMe'

/**
 * @param {Object} match match
 * @param {number} match.id match id
 * @returns {Match} match
 */
export function useMatch({ id }) {
    const jwt = tokenService.getLocalAccessToken();

    const [m] = useFetchState(
        null,
        `/api/v1/matches/${id}`,
        jwt,
        null,
        null,
        null,
    )

    const [match, setMatch] = useState(null)

    useEffect(() => {
        if (!m) {
            return
        }

        const match = new Match(9)
        match.loadBoard(getAllCardsPlaced())
        match.turn = m.turn
        match.round = m.round

        // TODO: hacer de verdad
        match.players[0].hand = getHandCardsOfPlayer(4)
        match.players[1].hand = getHandCardsOfPlayer(5)
        match.matchOrder = match.players

        setMatch(match)
    }, [m])

    return match
}
