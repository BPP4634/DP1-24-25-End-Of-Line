import MatchList from './MatchList';
import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import retrieveUserIsPlaying from '../util/navigateToRightPlace';
import getIdFromUrl from '../util/getIdFromUrl.js';
import { useState } from "react";
import useEnhancedInterval from '../util/useEnhancedInterval.js';
import { getAllFriendsOnlineOfMinePageable } from '../util/auxiliaryAPICalls.js';
import getErrorModal from '../util/getErrorModal.js';

export default function Dashboard() {

    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null)

    const navigate = useNavigate();
    const site = getIdFromUrl(2);
    const [page,] = useState(0);
    const [pageSize,] = useState(10);

    const [friends, setFriends] = useState([])

    
    useEnhancedInterval(() => { 
        if(!isErrorVisible){
            getAllFriendsOnlineOfMinePageable(page, pageSize)
            .then((fs) => { setFriends(fs.content) })
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})}
        }, 2000)

    const friendsList = friends.map(f => f.username).join(", ");

    useEffect(() => {
        retrieveUserIsPlaying(navigate);
    }, [])

    const onlyFilter = (filterClicked) => {
        navigate('/dashboard' + filterClicked);
    }

    const buttonClick = () => {
        navigate('/create');
    }

    const colorButton = (filter) => {
        if (site)
            return filter !== site ? "primary" : "secondary";
        else
            return filter ? "primary" : "secondary"
    }

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

    return (
        <>
            {errorModal}
            <div className='dashboard-page-container'>
                <div className='filter-container-dashboard'>
                    <ButtonGroup style={{ marginTop: "70px" }}>
                        <Button size="sm"
                            aria-label="active"
                            color={colorButton("active")}
                            onClick={() => onlyFilter("/active")}>
                            Active</Button>
                        <Button size="sm"
                            aria-label="joinable"
                            color={colorButton("joinable")}
                            onClick={() => onlyFilter("/joinable")}>
                            Joinable</Button>
                        <Button size="sm"
                            aria-label="watchable"
                            color={colorButton("watchable")}
                            onClick={() => onlyFilter("/watchable")}>
                            Watchable</Button>
                        <Button size="sm"
                            aria-label="invitations"
                            color={colorButton("invitations")}
                            onClick={() => onlyFilter("/invitations")}>
                            Invitations</Button>
                        <Button size="sm"
                            aria-label="active"
                            color={colorButton("finished")}
                            onClick={() => onlyFilter("/finished")}>
                            Finished</Button>
                        <Button size="sm"
                            aria-label="all"
                            color={colorButton("")}
                            onClick={() => onlyFilter("")}>
                            All</Button>
                    </ButtonGroup>
                </div>
                <MatchList friends={friends} />
                <br></br>
                <div className="button-dashboard-container">
                    <Button outline color="success" className="button-bottom-right"
                        style={{ textDecoration: "none" }}
                        onClick={buttonClick}>
                        Create match
                    </Button>
                </div>
                <div className="hero-div" style={{ marginTop: '20px' }}>
                    <h3 style={{ color: 'white' }}>
                        {friendsList.length === 0
                            ? "No friends are online"
                            : friends.length === 1
                                ? `${friendsList} is online`
                                : `${friendsList} are online`}
                    </h3>
                </div>
            </div>
        </>
    );
}
