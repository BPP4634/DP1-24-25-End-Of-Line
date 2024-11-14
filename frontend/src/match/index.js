import '../static/css/match/match.css';
import { useState } from "react";
import { ReactComponent as Card } from '../static/images/cards/j5/CJ5En.svg';
import getErrorModal from "../util/getErrorModal";
import energyCard from "../static/images/cards/j1/CJ1En.svg"
import card0 from "../static/images/cards/j1/CJ10.svg"
import card1 from "../static/images/cards/j1/CJ11.svg"
import card2 from "../static/images/cards/j1/CJ12.svg"
import card3 from "../static/images/cards/j1/CJ13.svg"
import PlayerPOV from "./PlayerPOV.js";

export default function MatchStarted() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);


    const modal = getErrorModal(setVisible, visible, message);

    
    const exampleEnergyValue = 3;
    const exampleEnergyCard = energyCard;
    const exampleCards = [card0, card1, card2, card3];


    return (
        <>
            <div className="match-page-container">
                <div className="hero-div">
                    <h1>WELCOME TO THE GAME!!!</h1>
                    {alerts.map((a) => a.alert)}
                    {modal}
                    <h3>---</h3>
                    <Card />
                    <h3>(Please take a seat, this will take a lot of time)</h3>
                </div>
                <br/>
                <PlayerPOV playerCards={{
                    energyValue: exampleEnergyValue,
                    energyCard: exampleEnergyCard,
                    cards: exampleCards
                }}/>
            </div>
        </>
    );
}
