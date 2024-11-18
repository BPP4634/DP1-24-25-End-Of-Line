import '../static/css/match/match.css';
import Board from './board.js';
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { Button } from "reactstrap";
import getIdFromUrl from '../util/getIdFromUrl.js';
import { ReactComponent as Card } from '../static/images/cards/j5/CJ5En.svg';
import getErrorModal from "../util/getErrorModal";
import tokenService from '../services/token.service.js';
import energyCard from "../static/images/cards/j1/CJ1En.svg"
import card0 from "../static/images/cards/j1/CJ10.svg"
import card1 from "../static/images/cards/j1/CJ11.svg"
import card2 from "../static/images/cards/j1/CJ12a.svg"
import card3 from "../static/images/cards/j1/CJ12b.svg"
import PlayerPOV from "./PlayerPOV.js";
import retrieveUserIsPlaying from '../util/navigateToRightPlace';


const jwt = tokenService.getLocalAccessToken();


export default function MatchStarted() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);
    const navigate = useNavigate();
    const matchId = getIdFromUrl(2);


    const modal = getErrorModal(setVisible, visible, message);


    //TODO: DEMASIADAS LLAMADAS. Mirar el TODO de navigateToRightPlace para más info
    /*
    useEffect(() => {
        retrieveUserIsPlaying(navigate, jwt, null);
    })*/

    
    const exampleEnergyValue = 3;
    const exampleEnergyCard = energyCard;
    const exampleCards = [card0, card1, card2, card3];

    async function handleClickExit() {
        const response = await fetch("/api/v1/matches/exit", {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })

        if (response.status === 200) {
            navigate('/dashboard')
        } else {
            window.alert("Invalid exit from match")
        }
    }


    //TODO: exit match le faltaría confirmación
    return (
        <>
            <div className="match-page-container">
                <br/>
                <PlayerPOV playerCards={{
                        energyValue: exampleEnergyValue,
                        energyCard: exampleEnergyCard,
                        cards: exampleCards
                }}/>
                <br/>
                <Board />
                <br/>
                <PlayerPOV playerCards={{
                    energyValue: exampleEnergyValue,
                    energyCard: exampleEnergyCard,
                    cards: exampleCards
                }}/>
                <div className="button-match-container">
                    <Button outline color="danger" className="button-bottom"
                        onClick={() => handleClickExit(matchId)}>
                        Exit match
                    </Button>
                </div>
            </div>
        </>
    );
}
/*
<div className="hero-div">
                    <h1>WELCOME TO THE GAME!!!</h1>
                    {alerts.map((a) => a.alert)}
                    {modal}
                    <h3>---</h3>
                    <Card />
                    <h3>(Please take a seat, this will take a lot of time)</h3>
</div>
*/