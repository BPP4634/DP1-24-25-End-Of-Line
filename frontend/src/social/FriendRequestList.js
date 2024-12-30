import tokenService from "../services/token.service.js";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';

const userJWT = tokenService.getUser();

export default function FriendRequestList() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [friendRequests,] = useIntervalFetchState(
        [],
        `/api/v1/users/${userJWT.id}/friendrequests?page=${page}&size=${pageSize}`,
        jwt,
        setMessage,
        setVisible,
        null,
        500
    );
    const [alerts,] = useState([]);

    function handleNextPage() {
        if (friendRequests.length === pageSize) {
            setPage(page + 1);
        }
    }

    function handlePreviousPage() {
        if (page > 0) {
            setPage(page - 1);
        }
    }

    async function handleClickAccept(userToFollow) {
        setMessage(null);
        await fetch(`/api/v1/users/${userJWT.id}/friendrequests/${userToFollow.id}?accept=true&send=false`, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "PUT"
        })
    }

    async function handleClickDeny(userToFollow) {
        setMessage(null);
        await fetch(`/api/v1/users/${userJWT.id}/friendrequests/${userToFollow.id}?accept=false&send=false`, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "PUT"
        })
    }

    const friendRequestList = friendRequests.map(fr => {

        return (
            <tr key={fr.id}>
                <td className='text-center'>{fr.username}</td>
                <td className="text-center">
                    <ButtonGroup>
                        <Button
                            size="sm"
                            color="primary"
                            aria-label={"follow request-" + fr.id}
                            onClick={() => handleClickAccept(fr)}>Accept</Button>
                        <Button
                            size="sm"
                            color="danger"
                            aria-label={"follow request-" + fr.id}
                            onClick={() => handleClickDeny(fr)}>Deny</Button>
                    </ButtonGroup>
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
            {friendRequestList.length === 0 ?
                <div className="hero-div" style={{ color: 'white' }}>There are no friend requests</div> :
                <div>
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
                    <div className="text-center">
                        <Button color="success" onClick={handlePreviousPage}>
                            {"<<"}
                        </Button>
                        <span style={{ color: 'white' }}>  Page {page + 1}  </span>
                        <Button color="success" onClick={handleNextPage}>
                            {">>"}
                        </Button>
                    </div>
                </div>}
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