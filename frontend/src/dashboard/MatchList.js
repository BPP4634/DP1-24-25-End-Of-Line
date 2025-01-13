import { useState } from "react";
import { Table, Button, ButtonGroup } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/dashboard/dashboard.css";
import getErrorModal from "../util/getErrorModal";
import { useNavigate } from "react-router-dom";
import deleteFromList from "../util/DeleteFromList.js";
import getIdFromUrl from "../util/getIdFromUrl";
import useEnhancedInterval from "../util/useEnhancedInterval.js"
import { getAllMatches, joinMatch } from "../util/auxiliaryAPICalls.js";

const currentUser = tokenService.getUser()

export default function MatchList( { friends } ) {
    const [message, setMessage] = useState(null)
    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const navigate = useNavigate()
    const [alerts, setAlerts] = useState([])

    const [page, setPage] = useState(0);
    const [pageSize, ] = useState(5);
    
    let status = getIdFromUrl(2)
    let statusFilter = status ? `filter=${status}&` : ''
    const actualUser = tokenService.getUser();
    const [data, setData] = useState({ content: [], size: 5, first: true, last: false });
    const [isDeleteModalOpen, setIsDeleteModalOpen] = useState(null);


    const [matches, setMatches] = useState(data.content)

    useEnhancedInterval(() => { 
        if(!isErrorVisible){
            getAllMatches(statusFilter, page, pageSize)
            .then((ms) => setData(ms))
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})}
        }, 500)

    if (data.content.length === 0 & page > 0) {
        setPage(page - 1);
      }

      function handleNextPage() {
        if (!data.last) {
          setPage(page + 1);
        }
      }
    
    function handlePreviousPage() {
        if (!data.first) {
          setPage(page - 1);
        }
      }

    async function handleClickJoin(matchToJoin) {
        setMessage(null);
        const matchJSON = joinMatch(matchToJoin.id, actualUser.id)
        matchJSON.then((matchJoined) => {
            navigate("/lobby/" + matchJoined.id, { 
                state: {
                    match: matchJoined
                }
            })
        }).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
    }

    async function handleClickWatch(matchToWatch) {
        navigate('/match/' + matchToWatch.id + '/spectate')
    }

    const roles = tokenService.getUser()?.roles;
    const isAdmin = roles?.includes("ADMIN");
    const friendsList = friends.map(f => f.username);

    const matchesList = data.content.map(match => {
        const playersList = match.players.map(p => p.username);
        const matchGuestsList = match.matchGuests.map(g => g.username);

        const isJoinable = match.status === "WAITING" && (matchGuestsList.length === 0 || matchGuestsList.includes(currentUser.username));
        const isWatchable = match.status === "STARTED" && (playersList.includes(currentUser.username) || isAdmin  || 
            (matchGuestsList.length !== 0 && matchGuestsList.includes(currentUser.username))|| (matchGuestsList.length === 0 && playersList.every((pUserName) => friendsList.includes(pUserName))));

            return (
            <tr key={match.id}>
                <td className='text-center'>{match.name}</td>
                <td className='text-center'>{match.creator.username}</td>
                <td className='text-center'>{match.mode}</td>
                <td className='text-center'>{match.status}</td>
                <td className="text-center">{playersList.join(", ")}</td>
                <td className='text-center'>{match.players.length}/{match.maxPlayers}</td>
                <td className="text-center">
                    <ButtonGroup>
                        {isJoinable && <Button
                            size="sm"
                            aria-label={"join-" + match.id}
                            color="primary"
                            onClick={() => handleClickJoin(match)}>Join</Button>}
                        {isWatchable && <Button
                            size="sm"
                            color="primary"
                            aria-label={"watch-" + match.id}
                            onClick={() => handleClickWatch(match)}>Watch</Button>}
                        {isAdmin && <Button
                            size="sm"
                            color="danger"
                            aria-label={"delete-" + match.id}
                            onClick={() => setIsDeleteModalOpen(match.id)}>
                            Delete
                        </Button>}
                    </ButtonGroup>
                </td>
            </tr>
        );
    });

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

        const deleteElement = deleteFromList(
            `/api/v1/matches/${isDeleteModalOpen}`,
            isDeleteModalOpen,
            [matches, setMatches],
            [alerts, setAlerts],
            [isDeleteModalOpen, setIsDeleteModalOpen],
            setMessage,
            setIsErrorVisible,
            "match",
            { modal: errorModal }
        );

    return (
        <>
            {errorModal}
            {deleteElement}
            <div className="table-dashboard">
                <h1 className='text-center' style={{color: 'white'}}>Matches</h1>
                {alerts.map((a) => a.alert)}
                {data.content.length !== 0 ? <Table aria-label="matches" className="match-list-table">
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
                </Table> : 
                <>
                    <h4 className="text-center" style={{color: 'white', marginTop: "30px"}}>HELLO WORLD!!!!</h4>
                    <br/>
                    <h4 className="text-center" style={{color: 'white', marginTop: "30px"}}>Just kidding: No matches were found here</h4>
                </>
            }
            </div>
            <div>
            {page!==0 && <Button color="success" onClick={handlePreviousPage}>
            {"<<"}
            </Button>}
            {!(page === 0 && data.last) && <font color="white">  Page {page + 1}  </font>}
            {!data.last && <Button color="success" onClick={handleNextPage}>
            {">>"}
            </Button>}
        </div>
        </>
    )
}
