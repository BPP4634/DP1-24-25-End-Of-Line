import { useState } from "react";
import { Table, Button, ButtonGroup } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/admin/adminPage.css";
import getErrorModal from "../util/getErrorModal";
import useFetchState from "../util/useFetchState";
import { useNavigate } from "react-router-dom";
import deleteFromList from "./../util/deleteFromList";
import jwt_decode from "jwt-decode";

//const [buttonPressed, setButtonPressed] = useState(false);
const jwt = tokenService.getLocalAccessToken();


export default function UserListAdmin() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    //const [matchId, setMatchId] = useState(null);
    const [matches, setMatches] = useFetchState(
        [],
        '/api/v1/matches',
        jwt,
        setMessage,
        setVisible,
    );
    const navigate = useNavigate();
    const [alerts, setAlerts] = useState([]);

    const handleClick = (match) => {
        navigate("/lobby/" + match);
    }

    const roles = jwt_decode(jwt).authorities;
    const isAdmin = roles.includes("ADMIN");

    const matchesList = matches.map(match => {
        const playersList = match.players.map(p => p.username).join(", ");
        const numPlayers = match.players ? match.players.length : 0;

        return (
            <tr>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.gamemode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList}</td>
                <td className='text-center'>{numPlayers}/{match.maxPlayers}</td>
                {isAdmin && <td className="text-center">
                    <ButtonGroup>
                        <Button
                            size="sm"
                            color="primary"
                            onClick={function () { if (match.status === 'ESPERANDO') handleClick(match.id); }} style={{ cursor: match.status === 'ESPERANDO' ? 'pointer' : 'not-allowed' }}
                        >Join</Button>
                        <Button
                            size="sm"
                            color="danger"
                            onClick={() =>
                                deleteFromList(
                                    `/api/v1/matches/${match.id}`,
                                    match.id,
                                    [matches, setMatches],
                                    [alerts, setAlerts],
                                    { modal },
                                    setMessage,
                                    setVisible
                                )}>
                            Delete
                        </Button>
                    </ButtonGroup>
                </td>}
            </tr>
        );
    });

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <div>
            <div className='match-page-container'>
                <h1 className='text-center'>Matches</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <Table hover>
                    <thead>
                        <tr>
                            <th className='text-center'>Match name</th>
                            <th className='text-center'>Creator</th>
                            <th className='text-center'>Game mode</th>
                            <th className='text-center'>State</th>
                            <th className='text-center'>In match</th>
                            <th className="text-center">Players</th>
                            {isAdmin && <th className="text-center">Actions</th>}
                        </tr>
                    </thead>
                    <tbody>{matchesList}</tbody>
                </Table>
            </div>
        </div>
    )
}
