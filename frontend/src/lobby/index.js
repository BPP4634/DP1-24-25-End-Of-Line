import '../App.css';
import '../static/css/home/home.css';
import tokenService from "../services/token.service.js";
import { useState, useEffect } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { useNavigate, useParams } from "react-router-dom";
import { ReactComponent as Card } from '../static/images/cards/j8/white/CJ8En.svg';


const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
    const {matchId} = useParams();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);

    const navigate = useNavigate();
    //Auto refrescable que no obtiene datos, pero al menos se auto refresca
    /*const [players] = useIntervalFetchState(
        [],
        `/api/v1/matches/${matchId}/players`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );*/

    async function retrieveUserIsPlaying(){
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
                    if(matchPlaying.length !== 0 && matchId !== matchPlaying[0].id){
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
