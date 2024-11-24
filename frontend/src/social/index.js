import getErrorModal from "../util/getErrorModal.js";
import { Button } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import { useState } from "react";

export default function UserList() {
    const navigate = useNavigate();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);

    const handleClickToUserList = () => {
        navigate('/social/users');
    };

    const handleClickToFriendList = () => {
        navigate('/social/friends');
    };

    const handleClickToUserFriendRequestList = () => {
        navigate('/social/friendrequests');
    };

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <div className="social-page-container">
            <h1 className='text-center'style={{ color: 'white', marginTop: '20px' }}>Social</h1>
            {modal}
            <div className="button-social-container">
                <Button outline color="success" className="button-bottom"
                    onClick={handleClickToFriendList}>
                    Friends
                </Button>
                <Button outline color="success" className="button-bottom"
                    onClick={handleClickToUserFriendRequestList}>
                    Follow requests
                </Button>
                <Button outline color="success" className="button-bottom"
                    onClick={handleClickToUserList}>
                    Send follow request
                </Button>
            </div>
        </div>
    )

}