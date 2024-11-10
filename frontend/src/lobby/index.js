import '../App.css';
import '../static/css/lobby/lobby.css';
import tokenService from '../services/token.service.js';
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Button } from "reactstrap";
import getIdFromUrl from '../util/getIdFromUrl.js';
import MatchInfo from './MatchInfo.js';

const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
    const matchId = getIdFromUrl(2);
    //const { matchId } = useParams();
    const navigate = useNavigate();


    async function retrieveUserIsPlaying() {
        try {
            const response = await fetch("/api/v1/matches/actual", {
                method: "GET",
                headers: {
                    "Content-Type": "application/json",
                    Authorization: `Bearer ${jwt}`,
                    Accept: "application/json"
                },
            })
            if (response.status === 200) {
                const match = await response.json();
                if ((match !== null) && (matchId != match.id)) {
                    navigate("/lobby/" + match.id);
                    window.alert("That wasn't your match!")
                } else if(!match){
                    navigate("/dashboard");
                    window.alert("You aren't in a match!")
                }
            } else {
                window.alert("Something wrong happened")
            }
        } catch (err) {
            console.error(err)
        }
    }

    useEffect(() => {
        retrieveUserIsPlaying();
    })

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

    const handleClickStart = () => {
        navigate('/match/'+getIdFromUrl(2));
    }

    //TODO: start match solo visible para el creador
    return (
        <div className="home-page-container">
            <MatchInfo />
            <br/>
            <div className="button-lobby-container">
                <Button outline color="success" className="button-bottom"
                    onClick={() => handleClickStart(matchId)}>
                    Start match
                </Button>
                <Button outline color="danger" className="button-bottom"
                    onClick={() => handleClickExit(matchId)}>
                    Exit match
                </Button>
            </div>
            
        </div>
    );
}
