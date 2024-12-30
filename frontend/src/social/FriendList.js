import tokenService from "../services/token.service.js";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';

const userJWT = tokenService.getUser();

export default function FriendList() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [friends,] = useIntervalFetchState(
        [],
        `/api/v1/users/${userJWT.id}/friends?following=true&online=false&page=${page}&size=${pageSize}`,
        jwt,
        setMessage,
        setVisible,
        null,
        500
    );
    const [alerts,] = useState([]);

    function handleNextPage() {
        if (friends.length === pageSize) {
            setPage(page + 1);
        }
    }

    function handlePreviousPage() {
        if (page > 0) {
            setPage(page - 1);
        }
    }

    async function handleClickUnfollow(friend) {
        setMessage(null);
        await fetch(`/api/v1/users/${userJWT.id}/friends/${friend.id}`, {
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
            method: "PUT"
        })
    }

    const friendList = friends.map(friend => {

        return (
            <tr key={friend.id}>
                <td className='text-center'>{friend.username}</td>
                <td className="text-center">
                    <Button
                        size="sm"
                        color="danger"
                        aria-label={"follow request-" + friend.id}
                        onClick={() => handleClickUnfollow(friend)}>Unfollow</Button>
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
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Friends</h1>
            {alerts.map((a) => a.alert)}
            {modal}
            {friendList.length === 0 ?
                <div className="hero-div" style={{ color: 'white' }}>You don't have any friends yet</div> :
                <div>
                    <div className="table-container">
                        <Table aria-label="users" className="mt-4">
                            <thead>
                                <tr>
                                    <th className="text-center">User</th>
                                    <th className="text-center">Actions</th>
                                </tr>
                            </thead>
                            <tbody>{friendList}</tbody>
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