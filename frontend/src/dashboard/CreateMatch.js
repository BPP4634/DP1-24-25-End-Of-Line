import React, { useEffect, useState } from "react"
import { Alert } from "reactstrap"
import "../static/css/dashboard/createMatch.css"
import FormGenerator from "../components/formGenerator/formGenerator"
import { createMatchForm } from "./form/createMatchForm"
import tokenService from "../services/token.service"
import { useNavigate } from 'react-router-dom'
import retrieveUserIsPlaying from "../util/navigateToRightPlace"


export default function CreateMatch() {
    const [message, setMessage] = useState(null);
    const createMatchFormRef = React.createRef();
    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();

    async function handleSubmit({ values }) {
        const reqBody = values;
        reqBody.mode = reqBody.mode === "Battle Royale" ? "BATTLEROYALE" : "COOPERATIVO";
        setMessage(null);
        await fetch("/api/v1/matches", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "POST",
            body: JSON.stringify(values),
        }).then(function (response) {
            if (response.status === 201) {
                const matchJSON = response.json();
                matchJSON.then((matchCreated) => {
                    navigate("/lobby/" + matchCreated.id, 
                        {state: {
                                match: matchCreated
                            }
                        })
                })
                return matchJSON;
            } else {
                //TODO: hay que hacer que los errores se muestren por pantalla
                return Promise.reject("Invalid match creation")
            }
        }).catch((error) => {
            setMessage(error);
        });
    }

    useEffect(() => {
        retrieveUserIsPlaying(navigate)
    })

    return <>
        {message ? (
            <Alert color="primary">{message}</Alert>
        ) : (
            <></>
        )}
        <div className="create-match-page-container">
            <div className="create-match-form-container">
                    <h2 className="text-center">New Match</h2>
                    <FormGenerator
                        ref={createMatchFormRef}
                        inputs={createMatchForm}
                        onSubmit={handleSubmit}
                        buttonText="Create match"
                        listenEnterKey
                        buttonClassName="create-match-button"
                    />
            </div>
        </div>
    </>
}
