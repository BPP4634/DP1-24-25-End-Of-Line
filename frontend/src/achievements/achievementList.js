import {
    Table, Button
} from "reactstrap";
import tokenService from "../services/token.service";
import { Link } from "react-router-dom";
import "../static/css/achievements/achievements.css";
import deleteFromList from "./../util/deleteFromList";
import { useEffect, useState } from "react";
import getErrorModal from "./../util/getErrorModal";
import jwt_decode from "jwt-decode";
import { getAllAchievements, getOwnUser } from "../util/auxiliaryAPICalls";

export default function AchievementList() {
    const imgnotfound = "https://cdn-icons-png.flaticon.com/512/5778/5778223.png";
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);
    const [alerts, setAlerts] = useState([]);

    const [achievements, setAchievements] = useState([])
    const [user, setUser] = useState([])

    useEffect(() => {
        getAllAchievements()
            .then((a) => setAchievements(a))
            .catch((errMsg) =>  { setMessage(errMsg); setIsErrorVisible(true) })
        getOwnUser()
            .then((u) => setUser(u))
            .catch((errMsg) =>  { setMessage(errMsg); setIsErrorVisible(true) })
    }, [])
    
    //TODO: finish this
    const accomplishedAchievement = (metric, treshold) => {
        switch (metric) {
        case "GAMES_PLAYED":
            return user.matchesPlayed>=treshold;
        case "VICTORIES":
            return user.matchesWon>=treshold;
        case "TOTAL_PLAY_TIME":
            return user.totalPlayTime>=treshold;
        case "SPECTATOR":
            return user.matchesSpectated>=treshold;
        case "IN_GAME":
            return user.recordGameTime<=treshold;
        case "ENERGY_USED":
            return user.totalEnergyUsed>=treshold;
        case "CARDS_PLACED":
            return user.totalCardsPlaced>=treshold;
        default:
            return false;
    }}

    const roles = jwt_decode(jwt).authorities;
    const isAdmin = roles.includes("ADMIN");

    const achievementList = achievements.map((a) => {
        return (
            <tr key={a.id}>
                <td className="text-center">{a.name}</td>
                <td className="text-center">{a.description}</td>
                <td className="text-center">
                    <img
                        src={a.badgeImage ? a.badgeImage : imgnotfound}
                        alt={a.name}
                        width="50px"
                    />
                </td>
                <td className="text-center">{a.threshold}</td>
                <td className="text-center">{a.metric}</td>
                <td className="text-center">{accomplishedAchievement(a.metric,a.threshold)?"Yes":"No"}</td>
                {isAdmin && (
                    <td className="text-center">
                        <Button outline color="warning">
                            <Link
                                to={`/achievements/` + a.id}
                                className="btn sm"
                                style={{ textDecoration: "none" }}
                            >
                                Edit
                            </Link>
                        </Button>
                        <Button
                            outline
                            color="danger"
                            onClick={() =>
                                deleteFromList(
                                    `/api/v1/achievements/${a.id}`,
                                    a.id,
                                    [achievements, setAchievements],
                                    [alerts, setAlerts],
                                    { modal: errorModal },
                                    setMessage,
                                    setIsErrorVisible
                                )
                            }
                        >
                            Delete
                        </Button>
                    </td>
                )}
            </tr>
        );
    });
    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);
    return (
        <>
            {errorModal}
            <div className="achievements-page-container">
                <h1 className="text-center" style={{ color: 'white', marginTop: '20px' }}>Achievements</h1>
                <div>
                    <Table aria-label="achievements" className="mt-4">
                        <thead>
                            <tr>
                                <th className="text-center">Name</th>
                                <th className="text-center">Description</th>
                                <th className="text-center">Image</th>
                                <th className="text-center">Threshold</th>
                                <th className="text-center">Metric</th>
                                <td className="text-center">Accomplished</td>
                                {isAdmin && <th className="text-center">Actions</th>}
                            </tr>
                        </thead>
                        <tbody>{achievementList}</tbody>
                    </Table>
                </div>
                {isAdmin && <Button outline color="success" >
                    <Link
                        to={`/achievements/new`} className="btn sm"
                        style={{ textDecoration: "none"}}>Create achievement</Link>
                </Button>}
            </div>
        </>
    );
}