import { useState } from "react";
import { Table, Button, ButtonGroup } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/admin/adminPage.css";
import getErrorModal from "../util/getErrorModal";
import useFetchState from "../util/useFetchState";
import { useNavigate } from "react-router-dom";
import deleteFromList from "../util/deleteFromList";
import jwt_decode from "jwt-decode";

//const [buttonPressed, setButtonPressed] = useState(false);
const jwt = tokenService.getLocalAccessToken();


export default function UserListAdmin() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [matches, setMatches] = useFetchState(
        [],
        '/api/v1/matches',
        jwt,
        setMessage,
        setVisible,
    );
    const navigate = useNavigate();
    const [alerts, setAlerts] = useState([]);


    async function handleClickJoin(matchId){
        
        setMessage(null);
        await fetch("/api/v1/matches/join/" + matchId, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "PUT"
        }).then(function (response) {
            if (response.status === 200) {
                const matchJSON = response.json();
                matchJSON.then((matchCreated) => {
                    navigate("/lobby/" + matchCreated.id)
                })
                return matchJSON;
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Invalid join to match")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    const handleClickWatch = (matchId) => {
        //TODO
    }

    const roles = jwt_decode(jwt).authorities;
    const isAdmin = roles.includes("ADMIN");

    const matchesList = matches.map(match => {
        const playersList = match.players.join(", ");

        const isJoinable = match.status === "ESPERANDO";
        const isFinished = match.status === "TERMINADO";

        return (
            <tr>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator}</td>
                <td className='text-center'>{match.mode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList}</td>
                <td className='text-center'>{match.players.length}/{match.maxPlayers}</td>
                <td className="text-center">
                    <ButtonGroup>
                        {isJoinable && <Button
                            size="sm"
                            color="primary"
                            onClick={() => handleClickJoin(match.id)}>Join</Button>}
                        {!isJoinable && !isFinished && <Button
                            size="sm"
                            color="primary"
                            onClick={() => handleClickWatch(match.id)}>Watch</Button>}
                        {isAdmin && <Button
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
                        </Button>}
                    </ButtonGroup>
                </td>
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
                            <th className="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>{matchesList}</tbody>
                </Table>
            </div>
        </div>
    )
}
