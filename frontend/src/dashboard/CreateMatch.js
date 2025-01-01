import React, { useEffect, useState } from "react"
import { Alert } from "reactstrap"
import "../static/css/dashboard/createMatch.css"
import FormGenerator from "../components/formGenerator/formGenerator"
import { createMatchForm } from "./form/createMatchForm"
import tokenService from "../services/token.service"
import { useNavigate } from 'react-router-dom'
import retrieveUserIsPlaying from "../util/navigateToRightPlace"
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import Select from "react-select"
import { getAllFriendsOfMinePageable } from "../util/auxiliaryAPICalls.js";

export default function CreateMatch() {
    const [message, setMessage] = useState(null);
    const [, setVisible] = useState(false);
    const [selectedFriends, setSelectedFriends] = useState([]);
    const createMatchFormRef = React.createRef();
    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const [page, ] = useState(0);
    const [pageSize,] = useState(30);
    const [friends, setFriends] = useState([])

    useEnhancedInterval(() => { getAllFriendsOfMinePageable(page, pageSize).then((fs) => setFriends(fs.content)) }, 1000)

    const friendOptions = friends.map(f => ({ value: f.id, label: f.username }));

    async function handleSubmit({ values }) {
        const reqBody = { ...values, matchGuests: selectedFriends.map(f => f.label) };
        reqBody.mode = reqBody.mode === "Battle Royale" ? "BATTLEROYALE" : "COOPERATIVE";
        setMessage(null);
        await fetch("/api/v1/matches", {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "POST",
            body: JSON.stringify(reqBody),
        }).then(function (response) {
            if (response.status === 201) {
                const matchJSON = response.json();
                matchJSON.then((matchCreated) => {
                    navigate("/lobby/" + matchCreated.id,
                        {
                            state: {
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
                <br></br>
                <h5 className="text-center">Invite your friends to create a private match</h5>
                <br></br>
                <Select
                    defaultValue={[]}
                    closeMenuOnSelect={false}
                    isMulti
                    name="friends"
                    options={friendOptions}
                    className="basic-multi-select"
                    classNamePrefix="select"
                    onChange={(selectedOptions) => { setSelectedFriends(selectedOptions) }}
                />
            </div>
        </div>
    </>
}
