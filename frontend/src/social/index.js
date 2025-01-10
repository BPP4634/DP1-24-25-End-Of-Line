import getErrorModal from "../util/getErrorModal.js";
import { Button, Input, Alert } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import { useState } from "react";
import { createFriendRequest } from "../util/auxiliaryAPICalls.js";

export default function UserList() {
    const navigate = useNavigate();

    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);

    const [text, setText] = useState("");

    const handleClickToFriendList = () => {
        navigate('/social/friends');
    };

    const handleClickToUserFriendRequestList = () => {
        navigate('/social/friendrequests');
    };

    function handleSendFriendRequest() {
        const reqBody = { username: text };
        createFriendRequest(reqBody).then(setMessage(successMessage))
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})
        setText("")
    }

    const successMessage = "Follow request sent"
    const modal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

    function handleChangeUsername(event) {
        setText(event.target.value)
    }

    return (
        <div className="social-page-container">
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Social</h1>
            {modal}
            {message === successMessage && (
                <Alert color="primary">{message}</Alert>
            )}
            <div className="hero-div" style={{ width: '33%' , marginTop: '20px'}}>
                <div className="text-area-container">
                    <Input
                        type="text"
                        required
                        value={text}
                        onChange={handleChangeUsername}
                        placeholder="Enter username to send follow request"
                        className="text-input"
                        onKeyUp={event => {
                            if (event.key === 'Enter') {
                                handleSendFriendRequest()
                            }
                        }}
                    />
                    <Button className="text-button"
                        onClick={() => handleSendFriendRequest()}>Send</Button>
                </div>
            </div>
            <div className="button-social-container">
                <Button outline color="success" className="button-bottom"
                    onClick={handleClickToFriendList}>
                    Friends
                </Button>
                <Button outline color="success" className="button-bottom"
                    onClick={handleClickToUserFriendRequestList}>
                    Follow requests
                </Button>
            </div>
        </div>
    )

}