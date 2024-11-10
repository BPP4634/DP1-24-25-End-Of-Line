import '../App.css';
import '../static/css/home/home.css';
import tokenService from "../services/token.service.js";
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Button } from "reactstrap";
import MatchInfo from "./MatchInfo.js"
import getIdFromUrl from "../util/getIdFromUrl";

const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
    const { matchId } = useParams();
    const [message, setMessage] = useState(null);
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
                if (match.length !== 0 && matchId !== match[0].id) {
                    navigate("/lobby/" + match[0].id)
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
        setMessage(null);
        const response = await fetch("/api/v1/matches/exit/", {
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
        <>
            <Button outline color="success" className="button-bottom-left"
                style={{ textDecoration: "none" }}
                onClick={() => handleClickStart(matchId)}>
                Start match
            </Button>
            <MatchInfo />
            <Button outline color="secondary" className="button-bottom-right"
                style={{ textDecoration: "none" }}
                onClick={() => handleClickExit(matchId)}>
                Exit match
            </Button>
        </>
    );
}
