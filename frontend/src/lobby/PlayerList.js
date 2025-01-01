import '../App.css';
import '../static/css/lobby/lobby.css'
import tokenService from "../services/token.service.js";
import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import symbolColoring from '../static/images/cards/SymbolColoring.js';
import { kickPlayerFromMatch } from '../util/auxiliaryAPICalls.js';

const actualUser = tokenService.getUser();
const jwt = tokenService.getLocalAccessToken();

export default function PlayerList({ match }) {

    async function handleKickButton(playerId) {
        const response = await kickPlayerFromMatch(match.id, playerId)
        if (response.status === 200) {
            window.alert("Player kicked :(")
        } else {
            window.alert("Invalid kick from match")
        }
    }

    const isCreator = match && match.creator.id === actualUser.id;

    const playersList = match && match.players.map(player => {

        const isTableRowCreator = player.id === match.creator.id;

        const playerIdInGame = match.players.indexOf(player) + 1;
        const colorImage = match.mode === "COOPERATIVE" ? symbolColoring["J" + (Math.floor((playerIdInGame) / match.players.length) + 1)] : symbolColoring["J" + playerIdInGame];
    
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

    return (
        <>
            <div className="hero-div">
                <h1>Lobby</h1>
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
                <h5>{match.mode} MODE</h5>
            </div>
        </>
    );
}