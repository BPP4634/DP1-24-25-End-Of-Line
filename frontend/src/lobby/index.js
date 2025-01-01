import '../App.css';
import '../static/css/lobby/lobby.css';
import tokenService from '../services/token.service.js';
import { useState, useEffect } from "react";
import { useNavigate, useLocation, useParams } from "react-router-dom";
import { Button, Modal, ModalHeader, ModalBody, ModalFooter } from "reactstrap";
import getIdFromUrl from '../util/getIdFromUrl.js';
import PlayerList from './PlayerList.js';
import retrieveUserIsPlaying from '../util/navigateToRightPlace.js';
import { exitPlayerFromMatch, getMatchById, startMatch } from '../util/auxiliaryAPICalls.js'
import useEnhancedInterval from '../util/useEnhancedInterval.js';

export default function Lobby() {
    const actualUser = tokenService.getUser();
    const { matchId } = useParams();
    const page = getIdFromUrl(1);
    const [isExitModalOpen, setIsExitModalOpen] = useState(false);
    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);
    const navigate = useNavigate();
    const props = useLocation();
    const initialMatch = props.state ?
        props.state.match :
        {
            status: null,
            players: [],
            creator: { username: null }
        }

    const [match, setMatch] = useState(initialMatch)

    useEnhancedInterval(() => { getMatchById(matchId).then((m) => { setMatch(m) }) }, 1000)

    //TODO: si el creador se sale de la partida, al eliminarse el match, da error

    if (match.status === "EMPEZADO") {
        navigate('/match/' + matchId)
    } else if(!match){
        navigate('/dashboard/active')
    }

    useEffect(() => {
        retrieveUserIsPlaying(navigate, matchId, page);
    }, [])

    async function handleClickExit() {
        const response = await exitPlayerFromMatch(match, actualUser.id)
        if (response.status === 200) {
            navigate('/dashboard/active')
        }
        toggleExitModal();
    }

    async function handleClickStart() {
        const response = await startMatch(matchId)
        if (response.status === 200) {
            navigate("/match/" + matchId)
        } else {
            window.alert("Invalid start of match");
        }
    }

    const isCreator = match && match.creator.id === actualUser.id;

    const minPlayersSatisfied = match && ((match.players.length > 1 && !(match.mode === "COOPERATIVE")) || match.players.length > 2)

    return (
        <>
            <div className="lobby-page-container">
                <PlayerList match={match} />
                <br />
                <div className="button-lobby-container">
                    {isCreator && minPlayersSatisfied &&
                    <Button outline color="success" className="button-bottom"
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
