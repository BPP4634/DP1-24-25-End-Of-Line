import MatchList from './MatchList';
import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import tokenService from "../services/token.service";
import retrieveUserIsPlaying from '../util/navigateToRightPlace';
import getIdFromUrl from '../util/getIdFromUrl.js';
import useIntervalFetchState from "../util/useIntervalFetchState";
import { useState } from "react";

const jwt = tokenService.getLocalAccessToken();
const userJWT = tokenService.getUser();

export default function Dashboard() {
    const navigate = useNavigate();
    const page = getIdFromUrl(2);
    const [, setMessage] = useState(null);
    const [, setVisible] = useState(false);

    const [friends,] = useIntervalFetchState(
        [],
        `/api/v1/users/${userJWT.id}/friends?following=true&online=true`,
        jwt,
        setMessage,
        setVisible,
        null
    )

    const friendsList = friends.map(f => f.username).join(", ");

    const isAdmin = userJWT.roles?.includes("ADMIN");

    useEffect(() => {
        retrieveUserIsPlaying(navigate);
    })

    const onlyActive = () => {
        navigate('/dashboard/active');
    }

    const onlyJoinable = () => {
        navigate('/dashboard/joinable');
    }

    const onlyInvitations = () => {
        navigate('/dashboard/invitations');
    }

    const onlyWatchable = () => {
        navigate('/dashboard/watchable');
    }

    const onlyFinished = () => {
        navigate('/dashboard/finished');
    }

    const showAll = () => {
        navigate('/dashboard');
    }

    const buttonClick = () => {
        navigate('/create');
    }

    const colorButton = (filter) => {
        if (page)
            return filter !== page ? "primary" : "secondary";
        else
            return filter ? "primary" : "secondary"
    }

    return (
        <div className='dashboard-page-container'>
            <div className='filter-container-dashboard'>
                <ButtonGroup style={{ marginTop: "70px" }}>
                    <Button size="sm"
                        aria-label="active"
                        color={colorButton("active")}
                        onClick={onlyActive}>
                        Active</Button>
                    <Button size="sm"
                        aria-label="joinable"
                        color={colorButton("joinable")}
                        onClick={onlyJoinable}>
                        Joinable</Button>
                    <Button size="sm"
                        aria-label="watchable"
                        color={colorButton("watchable")}
                        onClick={onlyWatchable}>
                        Watchable</Button>
                    <Button size="sm"
                        aria-label="invitations"
                        color={colorButton("invitations")}
                        onClick={onlyInvitations}>
                        Invitations</Button>
                    <Button size="sm"
                        aria-label="active"
                        color={colorButton("finished")}
                        onClick={onlyFinished}>
                        Finished</Button>
                    {isAdmin && <Button size="sm"
                        aria-label="all"
                        color={colorButton("")}
                        onClick={showAll}>
                        All</Button>}
                </ButtonGroup>
            </div>
            <MatchList />
            <div className="button-dashboard-container">
                <Button outline color="success" className="button-bottom-right"
                    style={{ textDecoration: "none" }}
                    onClick={buttonClick}>
                    Create match
                </Button>
            </div>
            <div className="hero-div">
                <h3 style={{ color: 'white' }}>
                    {friendsList.length === 0
                        ? "No friends are online"
                        : friends.length === 1
                            ? `${friendsList} is online`
                            : `${friendsList} are online`}
                </h3>
            </div>
        </div>
    );
}
