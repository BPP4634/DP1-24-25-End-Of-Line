import "../static/css/statistics/statistics.css";
import '../App.css';
import '../static/css/lobby/lobby.css'
import '../static/css/profile/profile.css'
import useFetchState from "../util/useFetchState";
import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";

export default function GlobalStatistics() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [globalstatistics,] = useFetchState(
        [],
        `/api/v1/statistics`,
        null,
        setMessage,
        setVisible);

    const modal = getErrorModal(setVisible, visible, message);

    function parseaLista(list, action) {
        if (list!=null) {
            return list.length === 1  ?
            `The player who ${action} is ${list},`
                : `The players who ${action} are ${list.join(", ")};`
        }
    }

    function parseaElem(elem, sing, plur) {
        return elem === 1  ? elem+sing : elem+plur
    }

    return (
        <div className="profile-page-container">
            <div className="vertically-centered">
                <h1 className="text-center" style={{color: 'white'}}> Global Statistics </h1>
                <br/>
                <div className="table-dashboard">
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Matches played: {globalstatistics.totalMatchesPlayed}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of matches played by player: {globalstatistics.avgMatchesPlayedByPlayer}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parseaLista(globalstatistics.playersThatPlayedMoreMatches,"played more matches")} with {parseaElem(globalstatistics.maxMatchesPlayedByPlayer," match"," matches")} played</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>{parseaLista(globalstatistics.playersThatWonMoreMatches,"won more matches")} with {parseaElem(globalstatistics.maxMatchesWonByPlayer," match"," matches")} won</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>Average of players in matches: {globalstatistics.avgNumberOfPlayersInMatch}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of players in battle royale matches: {globalstatistics.avgNumberOfPlayersInBattleRoyale}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of players in cooperative matches: {globalstatistics.avgNumberOfPlayersInCooperative}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>Total number of placed cards: {globalstatistics.totalCardsPlacedInGame}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of placed cards: {globalstatistics.avgCardsPlaced}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parseaLista(globalstatistics.playersThatPlacedMoreCards,"placed more cards")} with {parseaElem(globalstatistics.maxCardsPlacedByPlayer," card"," cards")} placed</h3>
                {modal}
                </div>
            </div>
        </div>
    )
}