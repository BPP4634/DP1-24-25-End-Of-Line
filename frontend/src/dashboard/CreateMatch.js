import React, { useEffect, useState } from "react"
import { Alert } from "reactstrap"
import "../static/css/dashboard/createMatch.css"
import FormGenerator from "../components/formGenerator/formGenerator"
import { createMatchForm } from "./form/createMatchForm"
import { useNavigate } from 'react-router-dom'
import retrieveUserIsPlaying from "../util/navigateToRightPlace"
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import Select from "react-select"
import { getAllFriendsOfMinePageable, createMatch } from "../util/auxiliaryAPICalls.js";
import getErrorModal from "../util/getErrorModal.js"

export default function CreateMatch() {
    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null);

    const [selectedFriends, setSelectedFriends] = useState([]);
    const createMatchFormRef = React.createRef();
    const navigate = useNavigate();
    const [page, ] = useState(0);
    const [pageSize,] = useState(30);
    const [friends, setFriends] = useState([])
    
    useEnhancedInterval(() => { 
        if(!isErrorVisible){
            getAllFriendsOfMinePageable(page, pageSize)
            .then((fs) => setFriends(fs.content)) 
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})
        }
    }, 1000)

    const friendOptions = friends.map(f => ({ value: f.id, label: f.username }));

    async function handleSubmit({ values }) {
        const reqBody = { ...values, matchGuests: selectedFriends.map(f => f.label) };
        reqBody.mode = reqBody.mode === "Battle Royale" ? "BATTLEROYALE" : "COOPERATIVE";
        createMatch(reqBody).then((matchCreated) => {
            navigate("/lobby/" + matchCreated.id,
                {
                    state: {
                        match: matchCreated
                    }
                })
        }).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
    }

    useEffect(() => {
        retrieveUserIsPlaying(navigate)
    }, [])

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return <>
        {message ? (
            <Alert color="primary">{message}</Alert>
        ) : (
            <></>
        )}
        {errorModal}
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
