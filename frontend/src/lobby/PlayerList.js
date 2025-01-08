import '../App.css';
import '../static/css/lobby/lobby.css'
import tokenService from "../services/token.service.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import symbolColoring from '../static/images/cards/SymbolColoring.js';
import { kickPlayerFromMatch } from '../util/auxiliaryAPICalls.js';
import { useState } from 'react';
import getErrorModal from '../util/getErrorModal.js';

const actualUser = tokenService.getUser();

export default function PlayerList({ match }) {

    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)

    async function handleKickButton(playerId) {
        await kickPlayerFromMatch(match.id, playerId)
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
    }

    const isCreator = match && match.creator.id === actualUser.id;

    const playersList = match && match.players.map(player => {

        const isTableRowCreator = player.id === match.creator.id;

        const playerIdInGame = match.players.indexOf(player) + 1;
        const colorImage = match.mode === "COOPERATIVE" ? symbolColoring["J" + (playerIdInGame > Math.ceil(match.players.length / 2) ? 2 : 1)] : symbolColoring["J" + playerIdInGame];
    
        return (
            <tr key={player.id} className='table-players'>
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

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
        <>
            {errorModal}
            <div className="hero-div">
                <h1>Lobby</h1>
                <h3>Ready to win?</h3>
                <br />
                {match && <Table hover={true}>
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
                <h5>{match.mode} MODE</h5>
            </div>
        </>
    );
}