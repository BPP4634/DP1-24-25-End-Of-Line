import tokenService from "../services/token.service";
import "../static/css/profile/profile.css";
import { Button } from "reactstrap";
import { useNavigate } from 'react-router-dom';
import MatchPlayedList from './MatchPlayedList.js';

const userJWT = tokenService.getUser();

export default function Profile() {
    const navigate = useNavigate();

    const buttonClick = () => {
        navigate('/profile/edit');
    }

    return (
        <>
            <div className="profile-page-container">
                <h1 className="text-center" style={{color: 'white'}}> Profile of {userJWT.username} </h1>
                <MatchPlayedList userJWT={userJWT} />
                <br/>
                <div className="button-profile-container">
                    <Button color="success" className="button-bottom-right"
                        style={{ textDecoration: "none" }}
                        onClick={buttonClick}>
                        Edit profile
                    </Button>
                </div>
            </div>
        </>
    )
}