import tokenService from "../services/token.service";

export default async function retrieveUserIsPlaying(navigate, matchId, page, isSpectating) {
    //TODO: arreglar que en los componentes que usan esta función, solo se muestre una vez el mensajito
    const userJWT = tokenService.getUser();
    try {
        const response = await fetch(`/api/v1/matches/users/${userJWT.id}?filter=started`, {
            method: "GET",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${userJWT}`,
                Accept: "application/json"
            },
        })
        if (response.status === 200) {
            const jsonResponse = await response.json();
            const match = jsonResponse[0];
            //El jugador está en el dashboard y está metido en partida
            if (!matchId && match) {
                //window.alert("You're already in a match!")
                if (match.status != "ESPERANDO") {
                    navigate("/match/" + match.id, {
                        state: {
                            match: match
                        }
                    });
                } else {
                    navigate("/lobby/" + match.id, {
                        state: {
                            match: match
                        }
                    });
                }
                //El jugador está en lobby o match
            } else if (matchId) {

                //Pero el jugador no está en partida
                if (!match && !isSpectating) {
                    navigate("/dashboard/active");
                    //window.alert("You aren't in a match!");
                } else {
                    if (!match) {

                        const response = await fetch(`/api/v1/matches/${matchId}`, {
                            method: "GET",
                            headers: {
                                "Content-Type": "application/json",
                                Authorization: `Bearer ${userJWT}`,
                                Accept: "application/json"
                            },
                        })
                        const matchFromId = await response.json();

                        const matchGuestsIds = matchFromId.matchGuests.map(g => g.id)
                        if (isSpectating && !matchGuestsIds.includes(userJWT.id)) {
                            navigate("/dashboard/active");
                        }

                        //Pero el jugador no está en la partida que le corresponde
                    } else if (match.id != matchId) {
                        if (match.status != "ESPERANDO") {
                            navigate("/match/" + match.id, {
                                state: {
                                    match: match
                                }
                            });
                        } else {
                            navigate("/lobby/" + match.id, {
                                state: {
                                    match: match
                                }
                            });
                        }
                        //window.alert("That wasn't your match!");
                        //Pero el jugador está en el lobby y la partida ya está empezada
                    } else if (match.status != "ESPERANDO" && page != "match") {
                        navigate("/match/" + match.id, {
                            state: {
                                match: match
                            }
                        });
                        //Pero el jugador está en la partida y la partida no ha empezado
                    } else if (match.status == "ESPERANDO" && page != "lobby") {
                        navigate("/lobby/" + match.id, {
                            state: {
                                match: match
                            }
                        });
                        //Pero el jugador está en una partida y quiere mirar su misma partida
                    } else if (match.status != "ESPERANDO" && page === "match" && isSpectating) {
                        navigate("/match/" + match.id, {
                            state: {
                                match: match
                            }
                        })
                    }
                }
            }
        } else {
            window.alert("Something wrong happened when retrieving the match you are in!")
        }
    } catch (err) {
        console.error(err)
    }
}