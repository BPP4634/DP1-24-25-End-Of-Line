import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, ButtonGroup } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import { acceptFriendRequestOf, denyFriendRequestOf, getAllFriendRequestsOfMinePageable } from "../util/auxiliaryAPICalls.js";

export default function FriendRequestList() {
    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);
    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [data, setData] = useState({ content: [], size: 6, first: true, last: false });

    useEnhancedInterval(() => { 
        if(!isErrorVisible){
            getAllFriendRequestsOfMinePageable(page, pageSize)
            .then((fr) => { setData(fr) })
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
        }
    }, 2000)

    const [alerts,] = useState([]);

    if (data.content.length === 0 & page > 0) {
        setPage(page - 1);
    }

    function handleNextPage() {
        if (!data.last) {
            setPage(page + 1);
        }
    }

    function handlePreviousPage() {
        if (!data.first) {
            setPage(page - 1);
        }
    }

    async function handleClickAccept(userToFollow) {
        await acceptFriendRequestOf(userToFollow.id)
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
    }

    async function handleClickDeny(userToFollow) {
        await denyFriendRequestOf(userToFollow.id)
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
    }

    const friendRequestList = data.content.map(fr => {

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

    const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

    return (
    <>
        {errorModal}
        <div className="social-page-container">
            <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Follow requests</h1>
            {alerts.map((a) => a.alert)}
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
                        {page !== 0 && <Button color="success" onClick={handlePreviousPage}>
                            {"<<"}
                        </Button>}
                        <span style={{ color: 'white' }}>  Page {page + 1}  </span>
                        {!data.last && <Button color="success" onClick={handleNextPage}>
                            {">>"}
                        </Button>}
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
    </>
    )

}