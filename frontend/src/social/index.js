import getErrorModal from "../util/getErrorModal.js";
import tokenService from "../services/token.service.js";
import { Button, Input, Alert } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import { useState } from "react";

const currentUser = tokenService.getUser();

export default function UserList() {
    const jwt = tokenService.getLocalAccessToken();
    const navigate = useNavigate();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [text, setText] = useState("");

    const handleClickToFriendList = () => {
        navigate('/social/friends');
    };

    const handleClickToUserFriendRequestList = () => {
        navigate('/social/friendrequests');
    };

    function handleSendFriendRequest() {
        const reqBody = { username: text };
        setMessage(null);
        fetch(`/api/v1/users/${currentUser.id}/friendrequests`, {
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
            } else if (response.status === 404) {
                return Promise.reject("Username not found")
            } else {
                return Promise.reject("Invalid follow request")
            }
        }).then((json) => {
            setMessage("Follow request sent")
            setText("")
        }).catch((error) => {
            setMessage(error)
            setText("")
        })
    }

    const modal = getErrorModal(setVisible, visible, message);

    function handleChangeUsername(event) {
        setText(event.target.value)
    }

    return (
        <div className="social-page-container">
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Social</h1>
            {modal}
            {message && (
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