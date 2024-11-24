import tokenService from "../services/token.service.js";
import { useState } from "react";
import useFetchState from '../util/useFetchState.js';
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';

export default function UserList() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const navigate = useNavigate();
    const [users, setUsers] = useFetchState(
        [],
        `/api/v1/profile`,
        jwt,
        setMessage,
        setVisible,
        null
    );
    const [alerts, setAlerts] = useState([]);

    async function handleClickFollow(userToFollow) {

    }

    const userList = users.map(user => {

        return (
            <tr key={user.id}>
                <td className='text-center'>{user.username}</td>
                <td className="text-center">
                    {<Button
                        size="sm"
                        color="primary"
                        aria-label={"follow request-" + user.id}
                        onClick={() => handleClickFollow(user)}>Send follow request</Button>}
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
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Users</h1>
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
                    <tbody>{userList}</tbody>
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