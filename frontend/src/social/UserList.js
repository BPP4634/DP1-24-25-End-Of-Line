import tokenService from "../services/token.service.js";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import { createFriendRequest, getAllNoFriendsOfMinePageable } from "../util/auxiliaryAPICalls.js";

const userJWT = tokenService.getUser();

export default function UserList() {
    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [users, setUsers] = useState([])

    useEnhancedInterval(() => { getAllNoFriendsOfMinePageable(page, pageSize).then((nf) => { setUsers(nf) }) }, 2000)

    if (users.length===0 & page>0) {
        setPage(page - 1);
    }

    function handleNextPage() {
        if (users.length === pageSize) {
            setPage(page + 1);
        }
    }

    function handlePreviousPage() {
        if (page > 0) {
            setPage(page - 1);
        }
    }

    async function handleClickFollow(userToFollow) {
        const response = await createFriendRequest(userToFollow.id)
        if(response !== 201){
            window.alert('Cannot create friend request')
        }
    }

    const userList = users.map(user => {

        const friendRequestList = user.friendRequests;

        return (
            <tr key={user.id}>
                <td className='text-center'>{user.username}</td>
                <td className="text-center">
                    {!friendRequestList.includes(userJWT.username)
                        && <Button
                            size="sm"
                            color="primary"
                            aria-label={"follow request-" + user.id}
                            onClick={() => handleClickFollow(user)}>Send follow request</Button>}
                    {friendRequestList.includes(userJWT.username) &&
                        <>Request sent!</>}
                </td>
            </tr>
        )
    })

    const buttonClick = () => {
        navigate('/social');
    }

    return (
        <div className="social-page-container">
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Users</h1>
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
            <div>
                <Button color="success" onClick={handlePreviousPage}>
                    {"<<"}
                </Button>
                <span style={{ color: 'white' }}>  Page {page + 1}  </span>
                <Button color="success" onClick={handleNextPage}>
                    {">>"}
                </Button>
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