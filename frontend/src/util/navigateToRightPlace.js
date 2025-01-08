import tokenService from "../services/token.service";
import { getMatchOfMine } from "./auxiliaryAPICalls";

export default async function retrieveUserIsPlaying(navigate, matchId, page, isSpectating) {
    const userJWT = tokenService.getUser();
    try {
        getMatchOfMine()
        .then((response) => { 
            const match = response[0];
            //El jugador está en el dashboard y está metido en partida
            if (!matchId && match) {
                if(match.status == "EMPEZADO" && match.losers.find((p) => p.id === userJWT.id) === undefined){
                    console.log("You should be in the match not in the dashboard!")
                    navigate("/match/" + match.id, { 
                        state: {
                            match: match
                        }
                    });
                } else if(match.status == "ESPERANDO" || match.status == "COMPLETO"){
                    console.log("You should be in the lobby not in the dashboard!")
                    navigate("/lobby/" + match.id, { 
                        state: {
                            match: match
                        }
                    });
                }
            } else if (matchId) {

                //Pero el jugador no está en partida
                if(!match && !isSpectating) {
                    console.log("You should be in the dashboard not everywhere else!")
                    navigate("/dashboard/active");
                //Pero el jugador no está en la partida que le corresponde
                } else if (match && match.id != matchId){
                    
                    if(match.status == "EMPEZADO") {
                        console.log("You should be in your match not others!")
                        navigate("/match/" + match.id, { 
                            state: {
                                match: match
                            }
                        });
                    } else {
                        console.log("You should be in your lobby not others!")
                        navigate("/lobby/" + match.id, { 
                            state: {
                                match: match
                            }
                        });
                    }
                //Pero el jugador está en el lobby y la partida ya está empezada
                } else if (match && match.status == "EMPEZADO" && page != "match"){
                    console.log("You should be in your match not in lobby!")
                    navigate("/match/" + match.id, { 
                        state: {
                            match: match
                        }
                    });
                //Pero el jugador está en la partida y la partida no ha empezado
                } else if (match && (match.status == "ESPERANDO" || match.status == "COMPLETO") && page != "lobby"){
                    console.log("You should be in lobby not in match!")
                    navigate("/lobby/" + match.id, { 
                        state: {
                            match: match
                        }
                    });
                //Pero el jugador está en una partida y quiere mirar su misma partida
                } else if (match && match.status == "EMPEZADO" && page === "match" && isSpectating){
                    console.log("You should be playing not watching this game!")
                    navigate("/match/" + match.id, { 
                        state: {
                            match: match
                        }
                    })
                }
            }
        }).catch((errMsg) => window.alert(errMsg))
    } catch (err) {
        console.error(err)
    }
}