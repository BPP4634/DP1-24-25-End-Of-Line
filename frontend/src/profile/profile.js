import { Table } from "reactstrap";
import useFetchState from "../util/useFetchState";
import tokenService from "../services/token.service";
import { useState } from "react";
import getErrorModal from "../util/getErrorModal";
import "../static/css/dashboard/dashboard.css";
import { Button } from "reactstrap";
import { useNavigate } from 'react-router-dom';


const jwt = tokenService.getLocalAccessToken();
const userJWT = tokenService.getUser();

export default function Profile() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [matchesPlayed,] = useFetchState(
        [], 
        `/api/v1/matches/played/${userJWT.id}`,
        jwt,
        setMessage,
        setVisible);
    const [matchesCreated,] = useFetchState(
            [], 
            `/api/v1/matches/created/${userJWT.id}`,
            jwt,
            setMessage,
            setVisible);
    const [alerts,] = useState([]);
    const navigate = useNavigate();

    const buttonClick = () => {
        navigate('/profile/edit');
    }

    const matchesPlayedList = matchesPlayed.map((match) => {
        const playersList = match.players.map(p => p.username).join(", ");
        return (
            <tr key={match.id}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.mode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList}</td>
            </tr>
        );
    });

    const matchesCreatedList = matchesCreated.map((match) => {
        const playersList = match.players.map(p => p.username).join(", ");
        return (
            <tr key={match.id}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.mode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList}</td>
            </tr>
        );
    });

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <div>
            <div className="table-dashboard">
                <h1 className="text-center">Matches Played</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <div>
                    <Table aria-label="clinics" className="mt-4">
                        <thead>
                            <tr>
                            <th className='text-center'>Match name</th>
                            <th className='text-center'>Creator</th>
                            <th className='text-center'>Game mode</th>
                            <th className='text-center'>State</th>
                            <th className='text-center'>Players</th>
                            </tr>
                        </thead>
                        <tbody>{matchesPlayedList}</tbody>
                    </Table>
                </div>
            </div>
            <div className="table-dashboard">
                <h1 className="text-center">Matches Created</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <div>
                    <Table aria-label="clinics" className="mt-4">
                        <thead>
                            <tr>
                            <th className='text-center'>Match name</th>
                            <th className='text-center'>Creator</th>
                            <th className='text-center'>Game mode</th>
                            <th className='text-center'>State</th>
                            <th className='text-center'>Players</th>
                            </tr>
                        </thead>
                        <tbody>{matchesCreatedList}</tbody>
                    </Table>
                </div>
            </div>
            <div className="button-dashboard-container">
                <Button outline color="success" className="button-bottom-right"
                    style={{ textDecoration: "none" }}
                    onClick={buttonClick}>
                    Edit profile
                </Button>
            </div>
        </div>
    )
}