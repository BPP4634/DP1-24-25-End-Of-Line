import tokenService from "../services/token.service.js";
import { useState, useEffect } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { Alert, Button, Input } from "reactstrap"
import '../static/css/match/chat.css'
import useEnhancedInterval from "../util/useEnhancedInterval.js"
import { getMessagesOfMatch } from "./MatchLogic/useMatch.js";

const currentUser = tokenService.getUser();

export default function Chat({ matchId }) {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [, setVisible] = useState(false);
    const [comment, setComment] = useState({ text: "" });

    const [chat, setChat] = useState([])

    useEnhancedInterval(() => { getMessagesOfMatch(matchId).then((c) => { setChat(c) }) }, 2000)


    const messageList = chat.map(m => {
        return (
            <div style={{paddingLeft: "10px"}}>
                {m.user.username + ": " + m.text}
            </div>
        )
    })

    function handlePostComment(values) {
        const reqBody = values;
        setMessage(null);
        fetch(`/api/v1/comments/matches/${matchId}/users/${currentUser.id}`, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json",
            },
            method: "POST",
            body: JSON.stringify(reqBody)
        }).then((response) => {
            if (response.status === 201) {
                return response.json()
            } else {
                return Promise.reject("Invalid comment")
            }
        }).then((json) => {
            setComment({ text: "" })
        }).catch((error) => {
            setMessage(error)
            setComment({ text: "" })
        })
    }


    function handleChangeComment(event) {
        const target = event.target;
        const text = target.value;
        setComment({ ...comment, text: text })
    }

    return (
        <div className="match-chat-container">
            <h4 className='match-chat-text'>Chat</h4>
            <div className="chat-container">
                {messageList}
            </div>
            {message && (
                <Alert color="primary">{message}</Alert>
            )}
            <div className="comment-container">
                <Input
                    type="text"
                    required
                    value={comment.text}
                    onChange={handleChangeComment}
                    placeholder="Type something"
                    className="text-input"
                    onKeyUp={event => {
                        if (event.key === 'Enter') {
                          handlePostComment(comment)
                        }
                      }}
                />
                <Button className="comment-button"
                    onClick={() => handlePostComment(comment)}>Send</Button>
            </div>
        </div>
    )

}