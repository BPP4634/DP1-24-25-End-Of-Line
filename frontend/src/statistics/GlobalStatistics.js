import "../static/css/statistics/statistics.css";
import '../App.css';
import '../static/css/lobby/lobby.css'
import '../static/css/profile/profile.css'
import { useEffect, useState } from "react";
import { Table, Button } from "reactstrap";
import getErrorModal from "../util/getErrorModal.js";
import { getStatistics } from "../util/auxiliaryAPICalls.js";

export default function GlobalStatistics() {
    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);
    
    const [globalstatistics, setGlobalstatistics] = useState([])
    const [detailsPlayed, setDetailsPlayed] = useState(false);
    const [detailsWon, setDetailsWon] = useState(false);
    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

    useEffect(() => {
        getStatistics()
            .then((s) => setGlobalstatistics(s))
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
    }, [])

    function parsLista(list, action) {
        if (list!=null) {
            return list.length === 1  ?
            `The player who ${action} is ${list},`
                : `The players who ${action} are ${list.join(", ")};`
        }
    }

    function parsElem(elem, sing, plur) {
        return elem === 1  ? elem+sing : elem+plur
    }

    function roundUp(elem) {
        return elem ? elem.toFixed(1) : "Loading..."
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

    const showDetailsPlayed = () => {
        setDetailsPlayed(!detailsPlayed);
    }

    const showDetailsWon = () => {
        setDetailsWon(!detailsWon);
    }

    const matchesPlayedByPlayerList = globalstatistics.rankingOfMorePlayedGames==null? [] :
    globalstatistics.rankingOfMorePlayedGames.map((player) => {
        return (
            <tr key={player.id}>
                <td className='text-center'>{player.username}</td>
                <td className='text-center'>{player.id}</td>
                <td className='text-center'>{player.matchesPlayed}</td>
            </tr>
        );
    });

    const matchesWonByPlayerList = globalstatistics.rankingOfMoreWonGames==null? [] :
    globalstatistics.rankingOfMoreWonGames.map((player) => {
        return (
            <tr key={player.id}>
                <td className='text-center'>{player.username}</td>
                <td className='text-center'>{player.id}</td>
                <td className='text-center'>{player.matchesWon}</td>
            </tr>
        );
    });

    return (
        <>
            {errorModal}
            <div className="profile-page-container">
                <div className="vertically-centered" style={{overflow: 'scroll' }}>
                    <h1 className="text-center" style={{color: 'white', marginTop: '100px'}}> Global Statistics </h1>
                    <br/>
                    <div className="table-dashboard">
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Matches played: {globalstatistics.totalMatchesPlayed}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Average of matches played by player: {roundUp(globalstatistics.totalMatchesPlayed/globalstatistics.totalPlayers)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>{parsLista(globalstatistics.playersThatPlayedMoreMatches,"played more matches")} with {parsElem(globalstatistics.maxMatchesPlayedByPlayer," match"," matches")} played</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '20px'}}>{parsLista(globalstatistics.playersThatWonMoreMatches,"won more matches")} with {parsElem(globalstatistics.maxMatchesWonByPlayer," match"," matches")} won</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '20px'}}>Average of players in matches: {roundUp(globalstatistics.avgNumberOfPlayersInMatch)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Average of players in battle royale matches: {roundUp(globalstatistics.avgNumberOfPlayersInBattleRoyale)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Average of players in cooperative matches: {roundUp(globalstatistics.avgNumberOfPlayersInCooperative)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '20px'}}>Total number of placed cards: {globalstatistics.totalCardsPlacedInGame}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Average of placed cards: {roundUp(globalstatistics.totalCardsPlacedInGame/globalstatistics.totalPlayers)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>{parsLista(globalstatistics.playersThatPlacedMoreCards,"placed more cards")} with {parsElem(globalstatistics.maxCardsPlacedByPlayer," card"," cards")} placed</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '20px'}}>Total played time by players: {parseSeconds(globalstatistics.totalPlayTimeByPlayer)}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>Average of played time by player: {parseSeconds(Math.floor(globalstatistics.totalPlayTimeByPlayer/globalstatistics.totalPlayers))}</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>{parsLista(globalstatistics.playersThatPlayedMoreTime,"played more time")} with {parseSeconds(globalstatistics.maxPlayTimeByPlayer)} played</h3>
                    <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '20px'}}>{parsLista(globalstatistics.playersThatPlayedFaster,"played faster")} with {parseSeconds(globalstatistics.minTimeByPlayerInOneMatch)} played</h3>
                    </div>
                    <h1 className="text-center" style={{color: 'white'}}> Rankings </h1>
                    <h3 className='text-center'>
                        {!detailsPlayed && <Button className="text-center"
                            onClick={showDetailsPlayed}> (Show ranking of played games)
                        </Button>}
                        {detailsPlayed && <Button className="text-center" outline
                            onClick={showDetailsPlayed}> (Hide ranking of played games)
                        </Button>}
                    </h3>
                    {detailsPlayed && <Table aria-label="clinics" className="mt-4">
                            <thead>
                                <tr>
                                    <th className='text-center'>Player</th>
                                    <th className='text-center'>Id</th>
                                    <th className='text-center'>Matches played</th>
                                </tr>
                            </thead>
                            <tbody>{matchesPlayedByPlayerList}</tbody>
                    </Table>}
                    <h3 className='text-center'>
                        {!detailsWon && <Button className="text-center"
                            onClick={showDetailsWon}> (Show ranking of won games)
                        </Button>}
                        {detailsWon && <Button className="text-center" outline
                            onClick={showDetailsWon}> (Hide ranking of won games)
                        </Button>}
                    </h3>
                    {detailsWon && <Table aria-label="clinics" className="mt-4">
                            <thead>
                                <tr>
                                    <th className='text-center'>Player</th>
                                    <th className='text-center'>Id</th>
                                    <th className='text-center'>Matches won</th>
                                </tr>
                            </thead>
                            <tbody>{matchesWonByPlayerList}</tbody>
                    </Table>}
                </div>
            </div>
        </>
    )
}