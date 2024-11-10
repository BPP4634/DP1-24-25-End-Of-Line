import '../App.css';
import '../static/css/home/home.css';
import { useState } from "react";
import { ReactComponent as Card } from '../static/images/cards/j5/magenta/CJ5En.svg';
import getErrorModal from "../util/getErrorModal";

export default function MatchInfo() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);


    const modal = getErrorModal(setVisible, visible, message);


return (
    <>
    <div className="home-page-container">
        <div className="hero-div">
            <h1>WELCOME TO THE GAME!!!</h1>
            {alerts.map((a) => a.alert)}
            {modal}
            <h3>---</h3>
            <Card />
            <h3>(Please take a seat, this will take a lot of time)</h3>
        </div>
    </div>
    </>
);
}