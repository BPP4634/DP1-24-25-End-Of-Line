import tokenService from "../services/token.service.js";
import { useState } from "react";
import useFetchState from '../util/useFetchState.js';
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';

const userJWT = tokenService.getUser();

export default function FriendRequestList() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const navigate = useNavigate();
    const [friendRequest, setFriendRequest] = useFetchState(
        [],
        `/api/v1/profile/friendrequests/${userJWT.id}`,
        jwt,
        setMessage,
        setVisible,
        null,
        500
    );
    const [alerts, setAlerts] = useState([]);

    const friendRequestList = friendRequest.map(fr => {

        return (
            <tr key={fr.id}>
                <td className='text-center'>{fr.username}</td>
                <td className="text-center">
                </td>
            </tr>
        );
    });

    const buttonClick = () => {
        navigate('/social');
    };

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <div className="social-page-container">
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Follow requests</h1>
            {alerts.map((a) => a.alert)}
            {modal}
            <div className="table-container">
                <Table aria-label="users" className="mt-4">
                    <thead>
                        <tr>
                            <th className="text-center">User</th>
                            <th className="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>{friendRequestList}</tbody>
                </Table>
            </div>
            <br />
            <div className="button-social-container">
                <Button outline color="success" className="button-bottom"
                    onClick={buttonClick}>
                    Go back
                </Button>
            </div>
        </div>
    )

}