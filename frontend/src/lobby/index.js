import '../App.css';
import '../static/css/home/home.css';
import tokenService from "../services/token.service.js";
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Button } from "reactstrap";
import MatchInfo from "./MatchInfo.js"

const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
    const { matchId } = useParams();
    const [message, setMessage] = useState(null);
    const navigate = useNavigate();
    

    async function retrieveUserIsPlaying() {
        await fetch("/api/v1/matches/actual", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "GET"
        })
            .then(function (response) {
                if (response.status === 200) {
                    const matchJSON = response.json();
                    matchJSON.then((matchPlaying) => {
                        if (matchPlaying.length !== 0 && matchId !== matchPlaying[0].id) {
                            navigate("/lobby/" + matchPlaying[0].id)
                        }
                    });

                } else {
                    window.alert("Something wrong happened")
                    return Promise.reject("Something wrong happened");
                }
            })
            .catch((error) => {
                console.log(error);
            });
    }

    useEffect(() => {
        retrieveUserIsPlaying();
    },[])

    async function handleClickExit () {
        setMessage(null);
        await fetch("/api/v1/matches/exit/", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "DELETE"
        })
        .then(function (response) {
            if (response.status === 200) {
                const matchJSON = response.json();
                matchJSON.then((matchExited) => {                    
                    navigate('/dashboard');
                    const creator=matchExited.creator.id;
                    let creatorIsAbsent=true;
                    let i=0;
                    while (i<matchExited.players.length) {
                        if (matchExited.players[i].id === creator) {
                            creatorIsAbsent=false;
                            break;
                        }
                        i++;
                    }
                    if (creatorIsAbsent) {
                        deleteMatch(matchExited.id);
                    }


                    /*
                                        window.alert(matchExited.players[0].id);
                    matchExited.players.filter(function (p) {return p === creator});
                    for p in window.alert(matchExited.players)
 
                    if (matchExited.players.contains(matchExited.creator.id)) {
                        deleteMatch(matchExited.id);
                    }*/
                })

                return matchJSON;
            } else {
                window.alert("Invalid exit from match")
                return Promise.reject("Invalid exit from match")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    async function deleteMatch (matchId) {
        setMessage(null);
        await fetch("/api/v1/matches/"+matchId, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "DELETE"
        })
        .then(function (response) {
            if (response.status === 200) {
                const deleteMessage = response.json();
                return deleteMessage;
            } else {
                window.alert("Invalid delete match")
                return Promise.reject("Invalid delete match")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    return (
        <>
        <MatchInfo/>
        <Button outline color="secondary" className="button-bottom-right"
            style={{ textDecoration: "none" }}
            onClick={() => handleClickExit(matchId)}>
            Exit match
        </Button>
        </>
    );
}
