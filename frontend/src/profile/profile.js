import "../static/css/profile/profile.css";
import { Button } from "reactstrap";
import { useNavigate } from 'react-router-dom';
import '../App.css';
import '../static/css/lobby/lobby.css'
import '../static/css/profile/profile.css'
import { useEffect, useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table } from "reactstrap";
import getIdFromUrl from "./../util/getIdFromUrl";
import { getMatchesCreatedOfMine, getMatchesPlayedOfMine, getUserById } from "../util/auxiliaryAPICalls.js";

export default function Profile() {
    const id = getIdFromUrl(2)
    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);
    const [details, setDetails] = useState(false);
    const [detailsCreated, setDetailsCreated] = useState(false);
    const [matchesPlayed, setMatchesPlayed] = useState([])
    const [matchesCreated, setMatchesCreated] = useState([])
    const [user, setUser] = useState([])

    useEffect(() => {
        getUserById(id)
            .then((u) => setUser(u))
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
        getMatchesPlayedOfMine(id)
            .then((mp) => setMatchesPlayed(mp))
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
        getMatchesCreatedOfMine(id)
            .then((mc) => setMatchesCreated(mc))
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
    }, [])
    const [alerts,] = useState([]);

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

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

    const showDetails = () => {
        setDetails(!details);
    }

    const showDetailsCreated = () => {
        setDetailsCreated(!detailsCreated);
    }

    const navigate = useNavigate();

    const buttonClick = () => {
        navigate(`/profile/${id}/edit`);
    }

    function parseSeconds(elem) {
        let res = "Loading..."
        if (elem!=null) {
            res=""
            if (elem>60*60) {
                res+=Math.floor(elem/(60*60))+" hours"
                res+=elem%(60*60)>0?`, ${elem%(60*60)%60} minutes`:""
                res+=elem%60>0?` and ${elem%(60)} seconds`:""
            }
            else if (elem>60) {
                res+=Math.floor(elem/60)+" minutes"
                res+=elem%60>0?` and ${elem%(60)+" seconds"}`:""
            }
            else {
                res+=elem+" seconds"
            }
        }
        return res
    }

    //TODO: arreglar scroll (se cortan las cosas)

    return (
        <>
            {errorModal}
            <div className="profile-page-container">
                <div className="vertically-centered">
                    <h1 className="text-center" style={{color: 'white', marginTop: "40px"}}> Profile of {user.username} </h1>
                    <br/>
                    <div className="table-dashboard">
                    <h3 className='text-center' style={{ color: 'white', marginTop: '30px'}}>Matches Played: {matchesPlayedList.length}</h3>
                    <h3 className='text-center'>
                        {!details && <Button className="text-center"
                            onClick={showDetails}> (Click to show details)
                        </Button>}
                        {details && <Button className="text-center" outline
                            onClick={showDetails}> (Click to hide details)
                        </Button>}
                    </h3>
                    {alerts.map((a) => a.alert)}
                    <div>
                        {details && < Table aria-label="clinics" className="mt-4">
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
                        </Table>}
                    </div>
                </div>
                <div className="table-dashboard">
                    <h3 className="text-center" style={{ color: 'white' }}>Matches Created: {matchesCreatedList.length}</h3>
                    <h3 className='text-center'>
                        {!detailsCreated && <Button className="text-center"
                            onClick={showDetailsCreated}> (Click to show details)
                        </Button>}
                        {detailsCreated && <Button className="text-center" outline
                            onClick={showDetailsCreated}> (Click to hide details)
                        </Button>}
                    </h3>
                    {alerts.map((a) => a.alert)}
                    {errorModal}
                    <div>
                        {detailsCreated && <Table aria-label="clinics" className="mt-4">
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
                        </Table>}
                    <h3 className="text-center" style={{ color: 'white' }}>Matches spectated: {user.matchesSpectated}</h3>
                    <h3 className="text-center" style={{ color: 'white' }}>Total energy used: {user.totalEnergyUsed}</h3>
                    <h3 className="text-center" style={{ color: 'white' }}>Total cards placed: {user.totalCardsPlaced}</h3>
                    <h3 className="text-center" style={{ color: 'white' }}>Total played time: {parseSeconds(user.totalPlayTime)}</h3>
                    {user.recordGameTime<2562047788015215/(60*60) && <h3 className="text-center" style={{ color: 'white' }}>Fastest match: {parseSeconds(user.recordGameTime)}</h3>}
                    </div>
                    <div className="hero-div">
                        <h3 style={{ color: 'white' }}>Matches won: {user.matchesWon}</h3>
                        <h3 style={{ color: 'white' }}>Matches lost: {user.matchesLost}</h3>
                    </div>
                <br></br><br></br>
                </div>
                    <div className="button-profile-container">
                        <Button color="success" className="button-bottom-right"
                            style={{ textDecoration: "none" }}
                            onClick={buttonClick}>
                            Edit profile
                        </Button>
                    </div>
                </div>
            </div>
        </>
    )
}