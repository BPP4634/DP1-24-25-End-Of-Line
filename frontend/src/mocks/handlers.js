import { rest } from 'msw'

const authPlayer = {
    "authority": "PLAYER"
}

const userAdmin1 = {
    "id": 1,
    "username": "admin1",
    "authority": {
        "authority": "ADMIN"
    }
}

const userPlayer1 = {
    "id": 2,
    "username": "player1",
    "authority": authPlayer
}

const player1 = {
    "id": 2,
    "username": "player1"
}

const player2 = {
    "id": 3,
    "username": "player2"
}

const player3 = {
    "id": 4,
    "username": "player3"
}

const match1 = {
    "id": 1,
    "name": "Match 1",
    "startDate": null,
    "endDate": null,
    "mode": "BATTLEROYALE",
    "status": "ESPERANDO",
    "maxPlayers": 3,
    "winner": null,
    "creator": player1,
    "players": [player1, player2]
}

const match2 = {
    "id": 2,
    "name": "Match 2",
    "startDate": null,
    "endDate": null,
    "mode": "BATTLEROYALE",
    "status": "ESPERANDO",
    "maxPlayers": 3,
    "winner": null,
    "creator": player3,
    "players": [player3]
}



export const handlers = [
    rest.delete('*/:id', (req, res, ctx) => {
        return res(
            ctx.status(200),
            ctx.json({
                message: "Entity deleted"
            }),
        )
    }),

    rest.get('*/api/v1/matches', (req, res, ctx) => {
        return res(
            ctx.status(200),
            ctx.json([
                match1,
                match2,
            ]),
        )
    }),

    rest.get('*/api/v1/users', (req, res, ctx) => {
        return res(
            ctx.status(200),
            ctx.json([
                userAdmin1,
                userPlayer1,
            ]),
        )
    }),

]
