import MatchList from './MatchList';
import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import tokenService from "../services/token.service";

const jwt = tokenService.getLocalAccessToken();

export default function Dashboard() {
    const [message, setMessage] = useState(null);
    const navigate = useNavigate();

    async function retrieveUserIsPlaying() {
        const response = await fetch("/api/v1/matches/actual", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        })
        if (response.status === 200) {
            const match = await response.json();
            if (match && match.length !== 0) {
                navigate("/lobby/" + match.id)
            }
        } else {
            console.error(response)
        }
    }

    useEffect(() => {
        retrieveUserIsPlaying();
    })


    const onlyJoinable = () => {
        navigate('/dashboard/joinable');
    }

    const onlyWatchable = () => {
        navigate('/dashboard/watchable');
    }

    const stayHere = () => {
        navigate('/dashboard');
    }

    const buttonClick = () => {
        navigate('/create');
    }

    return (
        <>
            <ButtonGroup>
                <Button size="sm"
                    aria-label="joinable"
                    color="primary"
                    onClick={onlyJoinable}>
                    Joinable</Button>
                <Button size="sm"
                    aria-label="watchable"
                    color="primary"
                    onClick={onlyWatchable}>
                    Watchable</Button>
                <Button size="sm"
                    aria-label="all"
                    color="primary"
                    onClick={stayHere}>
                    All</Button>
            </ButtonGroup>
            <MatchList />
            <Button outline color="success" className="button-bottom-right"
                style={{ textDecoration: "none" }}
                onClick={buttonClick}>
                Create match
            </Button>
        </>
    );
}
