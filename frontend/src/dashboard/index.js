import MatchList from './MatchList';
import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import tokenService from "../services/token.service";
import retrieveUserIsPlaying from '../util/navigateToRightPlace';
import getIdFromUrl from '../util/getIdFromUrl.js';

const jwt = tokenService.getLocalAccessToken();

export default function Dashboard() {
    const navigate = useNavigate();
    const page = getIdFromUrl(2);


    useEffect(() => {
        retrieveUserIsPlaying(navigate, jwt, null, null);
    })

    const onlyActive = () => {
        navigate('/dashboard/active');
    }

    const onlyJoinable = () => {
        navigate('/dashboard/joinable');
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
            return filter!==page?"primary":"secondary";
        else
            return filter?"primary":"secondary"
    }

    return (
        <div className='dashboard-page-container'>
            <div className='filter-container-dashboard'> 
                <ButtonGroup style={{marginTop: "70px"}}>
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
                        aria-label="active"
                        color={colorButton("finished")}
                        onClick={onlyFinished}>
                        Finished</Button>
                    <Button size="sm"
                        aria-label="all"
                        color={colorButton("")}
                        onClick={showAll}>
                        All</Button>
                </ButtonGroup>
            </div>
            <MatchList/>
            <div className="button-dashboard-container">
                <Button outline color="success" className="button-bottom-right"
                    style={{ textDecoration: "none" }}
                    onClick={buttonClick}>
                    Create match
                </Button>
            </div>
        </div>
    );
}
