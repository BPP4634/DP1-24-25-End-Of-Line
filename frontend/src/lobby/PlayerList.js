import '../App.css';
import '../static/css/lobby/lobby.css'
import tokenService from "../services/token.service.js";
import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import symbolColoring from '../static/images/cards/SymbolColoring.js';

const actualUser = tokenService.getUser();
const jwt = tokenService.getLocalAccessToken();

export default function PlayerList(props) {
    const match = props.match
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);

    async function handleKickButton(playerId) {
        const response = await fetch("/api/v1/matches/" + match.id + "/users/" + playerId, {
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

    const isCreator = match.creator.id === actualUser.id;

    const playersList = match.players.map(player => {

        const isTableRowCreator = player.id === match.creator.id;

        const playerIdInGame = match.players.indexOf(player) + 1;
        const colorImage = match.mode == "COOPERATIVE" ? symbolColoring["J" + (Math.floor((playerIdInGame) / match.players.length) + 1)] : symbolColoring["J" + playerIdInGame];
    
        return (
            <tr className='table-players'>
                <td className='text-center'>{'J' + playerIdInGame}</td>
                <td className='svg-center'><img src={colorImage}/></td>
                <td className="text-center">{player.username} {isTableRowCreator ? "(Creator)" : ""}</td>
                {isCreator && <td className="text-center">
                    {!isTableRowCreator && <ButtonGroup>
                        <Button
                            size="sm"
                            color="danger"
                            onClick={() => handleKickButton(player.id)}>
                            Kick
                        </Button>
                    </ButtonGroup>}
                </td>}
            </tr>
        );
    });

    
    
    const modal = getErrorModal(setVisible, visible, message);
    
    return (
        <>
            <div className="hero-div">
                <h1>Lobby</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <h3>Ready to win?</h3>
                <br />
                {match && <Table hover='true'>
                    <thead className='table-players'>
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