import '../App.css';
import '../static/css/home/home.css';
import tokenService from "../services/token.service";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { useNavigate, useParams } from "react-router-dom";
import { ReactComponent as Card } from '../static/images/cards/j8/white/CJ8En.svg';


const jwt = tokenService.getLocalAccessToken();

export default function PlayerList() {
    const {matchId} = useParams();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    //Auto refrescable que no obtiene datos, pero al menos se auto refresca
    const [players] = useIntervalFetchState(
        [],
        `/api/v1/matches/${matchId}/players`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );

    return (
        <div className="home-page-container">
            <div className="hero-div">
                <h1>Lobby</h1>
                <h3>---</h3>
                <Card />
                <h3>(Work in progress, please wait!)</h3>
            </div>
        </div>
    );
}
