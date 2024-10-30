import MatchList from '../match/MatchList';
import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button } from "reactstrap";
import '../static/css/dashboard/dashboard.css';

export default function Dashboard() {
    const navigate = useNavigate();
    const [buttonPressed, setButtonPressed] = useState(false);

    const buttonClick = () => {
        setButtonPressed(true);
        navigate('/create');
    };

    return (
        <>
            <MatchList />
            <Button outline color="success" className="button-bottom-right"
                style={{ textDecoration: "none" }}
                onClick={buttonClick}>
                Create match
            </Button>
        </>
    );
}