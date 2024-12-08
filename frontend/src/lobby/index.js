import '../App.css';
import '../static/css/lobby/lobby.css';
import tokenService from '../services/token.service.js';
import { useState, useEffect } from "react";
import { useNavigate, useLocation, useParams} from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import getIdFromUrl from '../util/getIdFromUrl.js';
import PlayerList from './PlayerList.js';
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import retrieveUserIsPlaying from '../util/navigateToRightPlace.js';


const jwt = tokenService.getLocalAccessToken();

export default function Lobby( ) {
    const actualUser = tokenService.getUser();
    const { matchId } = useParams();
    const page = getIdFromUrl(1);
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [isExitModalOpen, setIsExitModalOpen] = useState(false);
    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const navigate = useNavigate();
    const props = useLocation();
    const initialMatch = props.state ? 
                            props.state.match : 
                            {   
                                players:[],
                                creator: { username: null }
                            }
    const [match, setMatch] = useIntervalFetchState(
        initialMatch,
        `/api/v1/matches/${matchId}`,
        jwt,
        setMessage,
        setVisible,
        null,
        1000
    );

    useEffect(() => {
        retrieveUserIsPlaying(navigate, matchId, page);
    })

    async function handleClickExit() {
        const response = await fetch("/api/v1/matches/"+matchId+"/users/" + actualUser.id, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })

        if (response.status === 200) {
            navigate('/dashboard/active')
        } else {
            window.alert("Invalid exit from match")
        }
        toggleExitModal();
    }

    async function handleClickStart() {
        const response = await fetch("/api/v1/matches/" + matchId + "/start", {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })

        if (response.status === 200) {
            navigate("/match/ " + matchId, { 
                state: {
                    match: match
                }
            })
            window.alert("Match started!");
        } else {
            window.alert("Invalid exit from match");
        }
    }

    const isCreator = match.creator.username === actualUser.username;

    return (
        <>
        <div className="lobby-page-container">
            <PlayerList match={match}/>
            <br/>
            <div className="button-lobby-container">
                {isCreator && match.players.length > 1 && <Button outline color="success" className="button-bottom"
                    onClick={() => handleClickStart(matchId)}>
                    Start match
                </Button>}
                <Button outline color="danger" className="button-bottom"
                    onClick={toggleExitModal}>
                    Exit match
                </Button>
            </div>
        </div>
        <Modal isOpen={isExitModalOpen} toggle={toggleExitModal}>
            <ModalBody>
                Do you really want to exit the match?
            </ModalBody>
            <ModalFooter>
                <Button color="danger" onClick={handleClickExit}>Yes, leave</Button>
                <Button color="secondary" onClick={toggleExitModal}>Cancel</Button>
            </ModalFooter>
        </Modal>
    </>
    );
}
