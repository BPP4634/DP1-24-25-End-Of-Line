import '../App.css';
import '../static/css/home/home.css';
import tokenService from "../services/token.service.js";
import { useState, useEffect } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { useNavigate, useParams } from "react-router-dom";
import { ReactComponent as Card } from '../static/images/cards/j8/white/CJ8En.svg';
import getErrorModal from "../util/getErrorModal";
import { Table, Button, ButtonGroup } from "reactstrap";
import deleteFromList from "../util/deleteFromList";
import getIdFromUrl from "../util/getIdFromUrl";

const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
    const { matchId } = useParams();
    const id = getIdFromUrl(2);
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);
    const navigate = useNavigate();
    const [match, setMatch] = useIntervalFetchState(
        null,
        `/api/v1/matches/${id}`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );

    async function retrieveUserIsPlaying() {
        await fetch("/api/v1/matches/actual", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        })
            .then(function (response) {
                if (response.status === 200) {
                    const matchJSON = response.json();
                    matchJSON.then((matchPlaying) => {
                        if (matchPlaying.length !== 0 && id !== matchPlaying[0].id) {
                            navigate("/lobby/" + matchPlaying[0].id)
                        }
                    });

                } else return Promise.reject("Something wrong happened");
            })
            .catch((error) => {
                console.log(error);
            });
    }

    useEffect(() => {
        retrieveUserIsPlaying();
    }, [])

    const playersList = match?.players?.map(player => {
        return (
            <tr>
                <td className='text-center'>{player.username === match.creator.username ? "Creator" : "Player"}</td>
                <td className="text-center">{player.username}</td>
            </tr>
        );
    });

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <div className="home-page-container">
            <div className="hero-div">
                <h1>Lobby</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <h3>---</h3>
                <Card />
                <h3>(Work in progress, please wait!)</h3>
                {match && (<Table hover>
                    <thead>
                        <tr>
                            <th className='text-center'>Creator/Player</th>
                            <th className='text-center'>Username</th>
                            <th className='text-center'>Actions</th>
                        </tr>
                    </thead>
                    <tbody>{playersList}</tbody>
                </Table>)}
            </div>
        </div>
    );
}
