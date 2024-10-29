import { useState } from "react";
import { Table } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/admin/adminPage.css";
import getErrorModal from "../util/getErrorModal";
import useFetchState from "../util/useFetchState";
import { useNavigate } from "react-router-dom";

//const [buttonPressed, setButtonPressed] = useState(false);
const jwt = tokenService.getLocalAccessToken();


export default function UserListAdmin() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    //const [matchId, setMatchId] = useState(null);
    const [matches] = useFetchState(
        [],
        '/api/v1/matches',
        jwt,
        setMessage,
        setVisible,
    );
    const navigate = useNavigate();

    const handleClick = (match) => {
        navigate("/lobby/"+match);
    }

    const matchesList = matches.map(match => {
        return (
            <tr onClick={function() { if (match.status === 'ESPERANDO') handleClick(match.id);}} style={{ cursor: match.status === 'ESPERANDO' ? 'pointer' : 'not-allowed' }}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.gamemode}</td>
                <td className='text-center'>{match.status}</td>
                <td className='text-center'>{/* TODO: {actualPlayers}/{match.maxPlayers} */}</td>
            </tr>
        )
    })

    const modal = getErrorModal(setVisible, visible, message)

    return (
        <div>
            <div className='match-page-container'>
                <h1 className='text-center'>Partidas</h1>
                {modal}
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
                    <tbody>{matchesList}</tbody>
                </Table>
            </div>
        </div>
    )
}
