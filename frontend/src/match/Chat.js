import tokenService from "../services/token.service.js";
import { useState } from "react";
import { Alert, Button, Input } from "reactstrap"
import '../static/css/match/chat.css'
import { createComment } from "../util/auxiliaryAPICalls.js";
import getErrorModal from "../util/getErrorModal.js";

const currentUser = tokenService.getUser();

export default function Chat({ matchId, chat}) {

    const [isErrorVisible, setIsErrorVisible] = useState(false)
    const [message, setMessage] = useState(null);
    const [comment, setComment] = useState({ text: "" });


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
        createComment(matchId, currentUser.id, reqBody)
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) }) 
        setComment({ text: "" })
    }


    function handleChangeComment(event) {
        const target = event.target;
        const text = target.value;
        setComment({ ...comment, text: text })
    }

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message)

    return (
    <>  
        {errorModal}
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
    </>
    )

}