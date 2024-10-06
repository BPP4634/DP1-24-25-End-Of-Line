import { Table } from 'reactstrap';

export default function Dashboard() {
    const activeGames = [
        { name: 'Sala 1', startDate: Date.now(), endDate: Date.now(), winner: null, status: 'Esperando', maxPlayers: 6, gamemode: 'BattleRoyale' },
        { name: 'Sala 2', startDate: Date.now(), endDate: Date.now(), winner: null, status: 'Completo', maxPlayers: 4, gamemode: 'BattleRoyale' },
        { name: 'Sala 3', startDate: Date.now(), endDate: Date.now(), winner: null, status: 'En partida', maxPlayers: 3, gamemode: 'Cooperativo' }
    ]

    //Decisión de diseño: la energía de cualquier jugador será null hasta que la partida comience
    const players = [
        { username: '1', isCreator: true, energy: null, playing: activeGames[0] },
        { username: '2', isCreator: true, energy: null, playing: activeGames[0] },
        { username: '3', isCreator: true, energy: null, playing: activeGames[0] },
        { username: '4', isCreator: true, energy: null, playing: activeGames[1] },
        { username: '5', isCreator: true, energy: null, playing: activeGames[1] },
        { username: '6', isCreator: true, energy: null, playing: activeGames[1] },
        { username: '7', isCreator: true, energy: null, playing: activeGames[1] },
        { username: '8', isCreator: true, energy: null, playing: activeGames[2] },
        { username: '9', isCreator: true, energy: null, playing: activeGames[2] }
    ]

    function handleClick(match) {
        console.log('Has pulsado el botón')
    }

    const activeGamesList = activeGames.map((match) => {
        const actualPlayers = players.filter((player) => match === player.playing).length
        return (
            <tr onClick={handleClick(match)} style={{ cursor: match.status === 'Esperando' ? 'pointer' : 'not-allowed' }}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator}</td>
                <td className='text-center'>{match.gamemode}</td>
                <td className='text-center'>{match.status}</td>
                <td className='text-center'>{actualPlayers}/{match.maxPlayers}</td>
            </tr>
        );
    })

    return (
        <div>
            <div className='match-page-container'>
                <h1 className='text-center'>Partidas</h1>
                <Table hover>
                    <thead>
                        <tr>
                            <th className='text-center'>Nombre de sala</th>
                            <th className='text-center'>Creador</th>
                            <th className='text-center'>Modo de juego</th>
                            <th className='text-center'>Estado</th>
                            <th className='text-center'>Jugadores</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>{activeGamesList}</tbody>
                </Table>
            </div>
        </div>
    );
}