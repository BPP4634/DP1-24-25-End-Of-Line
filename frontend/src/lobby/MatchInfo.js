import '../App.css';
import '../static/css/lobby/lobby.css'
import tokenService from "../services/token.service.js";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { ReactComponent as Card } from '../static/images/cards/j8/CJ8En.svg';
import getErrorModal from "../util/getErrorModal";
import { Table, Button, ButtonGroup } from "reactstrap";
import deleteFromList from "../util/deleteFromList";
import getIdFromUrl from "../util/getIdFromUrl";
import playerColoring from '../static/images/cards/CardsColoring.js';

const actualUser = tokenService.getUser();
const jwt = tokenService.getLocalAccessToken();

export default function MatchInfo() {
    //TODO: arreglar importante: al refrescarse los estados de este, o el padre, se hacen demasiadas llamadas a la API 
    //(más de las que están puestas en el intervalFetchState)
    const id = getIdFromUrl(2);
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);
    const [match, setMatch] = useIntervalFetchState(
        {   
            players:[],
            creator: { username: null }
        },
        `/api/v1/matches/${id}`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );

    async function handleKickButton(playerId) {
        const response = await fetch("/api/v1/matches/" + match.id + "/player/" + playerId, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })

        if (response.status === 200) {
            window.alert("Player kicked :(")
        } else {
            window.alert("Invalid exit from match")
        }
    }

    const isCreator = match.creator.username === actualUser.username;

    const playersList = match.players.map(player => {

        const isTableRowCreator = player.id === match.creator.id;

        const playerIdInGame = match.players.indexOf(player) + 1;
        const colorImage = playerColoring[playerIdInGame];
    
        return (
            <tr>
                <td className='text-center'>{'J' + playerIdInGame}</td>
                <td className='text-center'><img src={colorImage}/></td>
                <td className="text-center">{player.username} {isTableRowCreator ? "(Creator)" : ""}</td>
                {isCreator && <td className="text-center">
                    {!isTableRowCreator && <ButtonGroup>
                        <Button
                            size="sm"
                            color="danger"
                            onClick={() => handleKickButton(player.id)}>
                            Expulsar
                        </Button>
                    </ButtonGroup>}
                </td>}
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
                {match && <Table hover='true' className='table'>
                    <thead>
                        <tr>
                            <th className='text-center'>Player ID</th>
                            <th className='text-center'>Color</th>
                            <th className='text-center'>Username</th>
                            {isCreator && <th className='text-center'>Actions</th>}
                        </tr>
                    </thead>
                    <tbody>{playersList}</tbody>
                </Table>}
            </div>
        </>
    );
}