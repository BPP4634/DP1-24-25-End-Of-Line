import { useState } from "react";
import { Table, Button, ButtonGroup } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/dashboard/dashboard.css";
import getErrorModal from "../util/getErrorModal";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { useNavigate } from "react-router-dom";
import deleteFromList from "../util/deleteFromList";
import getIdFromUrl from "../util/getIdFromUrl";
import useEnhancedInterval from "../util/useEnhancedInterval.js"
import { getAllMatches } from "../match/MatchLogic/useMatch.js";

export default function MatchList() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null)
    const [page, setPage] = useState(0);
    const [pageSize, ] = useState(5);
    const [visible, setVisible] = useState(false)
    let status = getIdFromUrl(2)
    let statusFilter = status ? `filter=${status}&` : ''
    const actualUser = tokenService.getUser();

    const [matches, setMatches] = useState([])

    useEnhancedInterval(() => { getAllMatches(statusFilter, page, pageSize).then((ms) => setMatches(ms)) }, 500)

    if (matches.length===0 & page>0) {
        setPage(page - 1);
    }

    function handleNextPage() {
        if (matches.length === pageSize) {
            setPage(page + 1);
        }
    }
    
    function handlePreviousPage() {
        if (page > 0) {
            setPage(page - 1);
        }
    }

    const navigate = useNavigate()
    const [alerts, setAlerts] = useState([])


    async function handleClickJoin(matchToJoin) {
        setMessage(null);
        await fetch("/api/v1/matches/" + matchToJoin.id + "/users/" + actualUser.id + "?filter=join", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "POST"
        }).then(function (response) {
            if (response.status === 200) {
                const matchJSON = response.json();
                matchJSON.then((matchJoined) => {
                    navigate("/lobby/" + matchJoined.id, { 
                        state: {
                            match: matchJoined
                        }
                    })
                })
                return matchJSON;
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Invalid join to match")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    async function handleClickWatch(matchToWatch) {
        setMessage(null);
        await fetch("/api/v1/matches/" + matchToWatch.id + "/users/" + actualUser.id + "?filter=watch", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "POST"
        }).then(function (response) {
            if (response.status === 200) {
                const matchJSON = response.json();
                matchJSON.then((matchToWatch) => {
                    navigate("/match/" + matchToWatch.id + "/spectate")
                })
                return matchJSON;
            } else {
                window.alert("You are not friend of all players in this match")
                return Promise.reject("Invalid join to watch match")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    const roles = tokenService.getUser()?.roles;
    const isAdmin = roles?.includes("ADMIN");

    const matchesList = matches.map(match => {
        const playersList = match.players.map(p => p.username).join(", ");

        const isJoinable = match.status === "ESPERANDO";
        const isFinished = match.status === "TERMINADO";

        return (
            <tr key={match.id}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.mode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList}</td>
                <td className='text-center'>{match.players.length}/{match.maxPlayers}</td>
                <td className="text-center">
                    <ButtonGroup>
                        {isJoinable && <Button
                            size="sm"
                            aria-label={"join-" + match.id}
                            color="primary"
                            onClick={() => handleClickJoin(match)}>Join</Button>}
                        {!isJoinable && !isFinished && <Button
                            size="sm"
                            color="primary"
                            aria-label={"watch-" + match.id}
                            onClick={() => handleClickWatch(match)}>Watch</Button>}
                        {isAdmin && <Button
                            size="sm"
                            color="danger"
                            aria-label={"delete-" + match.id}
                            onClick={() =>
                                deleteFromList(
                                    `/api/v1/matches/${match.id}`,
                                    match.id,
                                    [matches, setMatches],
                                    [alerts, setAlerts],
                                    { modal },
                                    setMessage,
                                    setVisible
                                )}>
                            Delete
                        </Button>}
                    </ButtonGroup>
                </td>
            </tr>
        );
    });

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <>
            <div className="table-dashboard">
                <h1 className='text-center' style={{color: 'white'}}>Matches</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <Table aria-label="matches" className="match-list-table">
                    <thead>
                        <tr>
                            <th className='text-center'>Match name</th>
                            <th className='text-center'>Creator</th>
                            <th className='text-center'>Game mode</th>
                            <th className='text-center'>State</th>
                            <th className='text-center'>In match</th>
                            <th className="text-center">Players</th>
                            <th className="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>{matchesList}</tbody>
                </Table>
            </div>
            <div>
            {page!==0 && <Button color="success" onClick={handlePreviousPage}>
            {"<<"}
            </Button>}
            <font color="white">  Page {page + 1}  </font>
            {matches.length === pageSize && <Button color="success" onClick={handleNextPage}>
            {">>"}
            </Button>}
        </div>
        </>
    )
}
