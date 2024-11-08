import MatchList from './MatchList';
import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button } from "reactstrap";
import '../static/css/dashboard/dashboard.css';
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";

const jwt = tokenService.getLocalAccessToken();

export default function Dashboard() {
    
    const [message, setMessage] = useState(null);
    const navigate = useNavigate();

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
                    if(matchPlaying.length !== 0){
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


    const buttonClick = () => {
        navigate('/create');
    }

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