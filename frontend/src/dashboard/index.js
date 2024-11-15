import MatchList from './MatchList';
import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import tokenService from "../services/token.service";
import retrieveUserIsPlaying from '../util/navigateToRightPlace';

const jwt = tokenService.getLocalAccessToken();

export default function Dashboard() {
    const [message, setMessage] = useState(null);
    const navigate = useNavigate();


    //TODO: DEMASIADAS LLAMADAS. Mirar el TODO de navigateToRightPlace para más info
    /*
    useEffect(() => {
        retrieveUserIsPlaying(navigate, jwt, null);
    })*/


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
        <div className='dashboard-page-container'>
            <div className='filter-container-dashboard'> 
                <ButtonGroup style={{marginTop: "70px"}}>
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
