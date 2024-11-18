import '../static/css/match/match.css';
import Board from './board.js';
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter} from "reactstrap";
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
    const [cardSelected, setCardSelected] = useState(null);
    const navigate = useNavigate();
    const matchId = getIdFromUrl(2);
    const [isCardSelected, setIsCardSelected] = useState(false);
    const [isEnergySelected, setIsEnergySelected] = useState(false);

    const [playerEnergy, setPlayerEnergy] = useState(3);
    const [handCards, setHandCards] = useState([card0, card1, card2]);

    const toggleCardSelected = () => setIsCardSelected(!isCardSelected);
    const toggleEnergySelectedFailure = () => setIsEnergySelected(!isEnergySelected);
    const toggleEnergySelectedSuccess = () => {
        setPlayerEnergy(playerEnergy - 1);
        toggleEnergySelectedFailure();
    };

    const modal = getErrorModal(setVisible, visible, message);


    //TODO: DEMASIADAS LLAMADAS. Mirar el TODO de navigateToRightPlace para más info
    /*
    useEffect(() => {
        retrieveUserIsPlaying(navigate, jwt, null);
    })*/

    
    const exampleEnergyValue = playerEnergy;
    const exampleEnergyCard = energyCard;
    const exampleCards = handCards;

    console.log(exampleEnergyValue);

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

    function placeCard(){
        //Modal temporal
        if(cardSelected){
            setIsCardSelected(true);
        } else {
            setIsCardSelected(false);
        }
    }

    useEffect(() => {
        placeCard()
    }, [cardSelected])


    //TODO: exit match le faltaría confirmación
    return (
        <>
            <div className="match-page-container">
                <br/>
                <PlayerPOV playerCards={{
                    energyValue: exampleEnergyValue,
                    energyCard: exampleEnergyCard,
                    cards: exampleCards
                }} states={{
                    cardSelected: [cardSelected, setCardSelected],
                    energySelected: [isEnergySelected, setIsEnergySelected],
                    handCards: [handCards, setHandCards]
                }}/>
                <br/>
                <Board />
                <br/>
                <PlayerPOV playerCards={{
                    energyValue: exampleEnergyValue,
                    energyCard: exampleEnergyCard,
                    cards: exampleCards
                }} states={{
                    cardSelected: [cardSelected, setCardSelected],
                    energySelected: [isEnergySelected, setIsEnergySelected],
                    handCards: [handCards, setHandCards]
                }}/>
                <div className="button-match-container">
                    <Button outline color="danger" className="button-bottom"
                        onClick={() => handleClickExit(matchId)}>
                        Exit match
                    </Button>
                </div>
            </div>
            <Modal isOpen={isCardSelected} toggle={toggleCardSelected}>
                <ModalHeader toggle={toggleCardSelected}>Card selected</ModalHeader>
                <ModalBody>
                    You have selected a card
                </ModalBody>
            </Modal>
            <Modal isOpen={isEnergySelected} toggle={toggleEnergySelectedFailure}>
                <ModalHeader toggle={toggleEnergySelectedFailure}>Energy selected</ModalHeader>
                <ModalBody>
                    You have selected the energy card
                </ModalBody>
                <ModalFooter>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Speed up</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Brake</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Reverse</Button>
                    <Button color="success" onClick={toggleEnergySelectedSuccess}>Extra gas</Button>
                </ModalFooter>
            </Modal>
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