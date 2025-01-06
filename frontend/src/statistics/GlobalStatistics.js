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

    return (
        <div className="profile-page-container">
            <div className="vertically-centered">
                <h1 className="text-center" style={{color: 'white'}}> Global Statistics </h1>
                <br/>
                <div className="table-dashboard">
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Matches played: {globalstatistics.totalMatchesPlayed}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of matches played by player: {roundUp(globalstatistics.totalMatchesPlayed/globalstatistics.totalPlayers)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parsLista(globalstatistics.playersThatPlayedMoreMatches,"played more matches")} with {parsElem(globalstatistics.maxMatchesPlayedByPlayer," match"," matches")} played</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>{parsLista(globalstatistics.playersThatWonMoreMatches,"won more matches")} with {parsElem(globalstatistics.maxMatchesWonByPlayer," match"," matches")} won</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>Average of players in matches: {roundUp(globalstatistics.avgNumberOfPlayersInMatch)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of players in battle royale matches: {roundUp(globalstatistics.avgNumberOfPlayersInBattleRoyale)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of players in cooperative matches: {roundUp(globalstatistics.avgNumberOfPlayersInCooperative)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>Total number of placed cards: {globalstatistics.totalCardsPlacedInGame}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of placed cards: {roundUp(globalstatistics.totalCardsPlacedInGame/globalstatistics.totalPlayers)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parsLista(globalstatistics.playersThatPlacedMoreCards,"placed more cards")} with {parsElem(globalstatistics.maxCardsPlacedByPlayer," card"," cards")} placed</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '20px', fontSize: '25px'}}>Total played time by players: {parseSeconds(globalstatistics.totalPlayTimeByPlayer)}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>Average of played time by player: {parseSeconds(Math.floor(globalstatistics.totalPlayTimeByPlayer/globalstatistics.totalPlayers))}</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parsLista(globalstatistics.playersThatPlayedMoreTime,"played more time")} with {parseSeconds(globalstatistics.maxPlayTimeByPlayer)} played</h3>
                <h3 className='text-center' style={{ color: 'white', marginTop: '5px', fontSize: '25px'}}>{parsLista(globalstatistics.playersThatPlayedFaster,"played faster")} with {parseSeconds(globalstatistics.minTimeByPlayerInOneMatch)} played</h3>
                {modal}
                </div>
            </div>
        </div>
    )
}