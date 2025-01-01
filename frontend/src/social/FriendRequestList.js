import tokenService from "../services/token.service.js";
import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import { acceptFriendRequestOf, denyFriendRequestOf, getAllFriendRequestsOfMinePageable } from "../util/auxiliaryAPICalls.js";

export default function FriendRequestList() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [friendRequests, setFriendRequests] = useState([])

    useEnhancedInterval(() => { getAllFriendRequestsOfMinePageable(page, pageSize).then((fr) => { setFriendRequests(fr) }) }, 2000)

    const [alerts,] = useState([]);

    if (friendRequests.length===0 & page>0) {
        setPage(page - 1);
    }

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
        const response = await acceptFriendRequestOf(userToFollow.id)
        if(response !== 201){
            window.alert('Not today')
        }
    }

    async function handleClickDeny(userToFollow) {
        setMessage(null);
        const response = await denyFriendRequestOf(userToFollow.id)
        if(response !== 200){
            window.alert('You shall not pass')
        }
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