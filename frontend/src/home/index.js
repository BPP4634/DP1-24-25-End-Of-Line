import React, { useState } from 'react';
import '../App.css';
import '../static/css/home/home.css';
import logo from '../static/images/end_of_line_logo.png';
import { useNavigate } from 'react-router-dom';
import jwt_decode from "jwt-decode";
import tokenService from "../services/token.service";
import { Button } from "reactstrap";


export default function Home() {
    const navigate = useNavigate();
    const [buttonPressed, setButtonPressed] = useState(false);
    const jwt = tokenService.getLocalAccessToken();

    const buttonClick = () => {
        setButtonPressed(true);

        if (jwt) {
            const roles = getRolesFromJWT(jwt);
            if (roles.includes("ADMIN") || roles.includes("PLAYER")) {
                navigate('/dashboard');
            }
        } else {
            navigate('/login');
        }
    };

    function getRolesFromJWT(jwt) {
        return jwt_decode(jwt).authorities;
    }

    return (
        <div className="home-page-container">
            <div className="hero-div">
                <h1>End Of Line</h1>
                <h3>---</h3>
                <img src={logo} />
                <h3>Do you want to play?</h3>
                <Button outline color="success" className="btm sm"
                    style={{ textDecoration: "none" }}
                    onClick={buttonClick}>
                    Yes
                </Button>           
            </div>
        </div>
    );
}
