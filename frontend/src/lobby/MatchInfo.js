import '../App.css';
import '../static/css/lobby/lobby.css'
import tokenService from "../services/token.service.js";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { ReactComponent as Card } from '../static/images/cards/j8/white/CJ8En.svg';
import getErrorModal from "../util/getErrorModal";
import { Table, Button, ButtonGroup } from "reactstrap";
import deleteFromList from "../util/deleteFromList";
import getIdFromUrl from "../util/getIdFromUrl";
import playerColoring from '../static/images/cards/CardsColoring.js';

const user = tokenService.getUser();
const jwt = tokenService.getLocalAccessToken();

export default function MatchInfo() {
    const id = getIdFromUrl(2);
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);
    const [match, setMatch] = useIntervalFetchState(
        null,
        `/api/v1/matches/${id}`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );

    const playersList = match?.players?.map(player => {

        const isActualUserCreator = (user.username === match.creator);
        const isPlayerCreator = (player === match.creator);

        const playerId = match.players.indexOf(player) + 1;
        const colorId = playerColoring[playerId];
    
        return (
            <tr>
                <td className='text-center'>{'J' + playerId}</td>
                <td className='text-center'>{colorId}</td>
                <td className="text-center">{player} {isPlayerCreator ? "(Creator)" : ""}</td>
                <td className="text-center">
                    <ButtonGroup>
                        {isActualUserCreator && !isPlayerCreator && <Button
                            size="sm"
                            color="danger"
                            onClick={() =>
                                deleteFromList(
                                    `/api/v1/matches/${match.id}/players/${player.id}`, //TODO: Implementar expulsar jugador en el backend
                                    match.id,
                                    [match, setMatch],
                                    [alerts, setAlerts],
                                    { modal },
                                    setMessage,
                                    setVisible
                                )}>
                            Expulsar
                        </Button>}
                    </ButtonGroup>
                </td>
            </tr>
        );
    });
    
    const modal = getErrorModal(setVisible, visible, message);
    
    //TODO: la columna de actions solo la ve el creador
    return (
        <>
            <div className="hero-div">
                <h1>Lobby</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <h3>Ready to win?</h3>
                <Card />
                <br/>
                <Table hover='true'>
                    <thead>
                        <tr>
                            <th className='text-center'>Player ID</th>
                            <th className='text-center'>Color</th>
                            <th className='text-center'>Username</th>
                            <th className='text-center'>Actions</th>
                        </tr>
                    </thead>
                    <tbody>{playersList}</tbody>
                </Table>
            </div>
        </>
    );
}