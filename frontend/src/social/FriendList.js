import { useState } from "react";
import getErrorModal from "../util/getErrorModal.js";
import { Table, Button, Modal, ModalBody, ModalFooter } from "reactstrap";
import '../static/css/social/social.css'
import { useNavigate } from 'react-router-dom';
import useEnhancedInterval from '../util/useEnhancedInterval.js'
import { deleteFriend, getAllFriendsOfMinePageable } from "../util/auxiliaryAPICalls.js";

export default function FriendList() {
    const [message, setMessage] = useState(null);
    const [isErrorVisible, setIsErrorVisible] = useState(false);
    const [isExitModalOpen, setIsExitModalOpen] = useState(false);
    const toggleExitModal = () => setIsExitModalOpen(!isExitModalOpen);

    const [page, setPage] = useState(0);
    const [pageSize,] = useState(6);
    const navigate = useNavigate();
    const [alerts,] = useState([]);
    const [data, setData] = useState({ content: [], size: 6, first: true, last: false });

    useEnhancedInterval(() => {
        if (!isErrorVisible) {
            getAllFriendsOfMinePageable(page, pageSize)
                .then((fs) => setData(fs))
                .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
        }
    }, 2000)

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

    async function handleClickUnfollow(friend) {
        await deleteFriend(friend.id)
            .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) });
    }

    const friendList = data.content.map(friend => {

        return (
            <>
                <tr key={friend.id}>
                    <td className='text-center'>{friend.username}</td>
                    <td className="text-center">
                        <Button
                            size="sm"
                            color="danger"
                            aria-label={"follow request-" + friend.id}
                            onClick={toggleExitModal}>Unfollow</Button>
                    </td>
                </tr>
                <Modal isOpen={isExitModalOpen} toggle={toggleExitModal}>
                    <ModalBody>
                        {`Do you really want to unfollow ${friend.username}?`}
                    </ModalBody>
                    <ModalFooter>
                        <Button color="danger" onClick={() => handleClickUnfollow(friend)}>Yes</Button>
                        <Button color="secondary" onClick={toggleExitModal}>No</Button>
                    </ModalFooter>
                </Modal>
            </>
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
                <h1 className='text-center' style={{ color: 'white', marginTop: '20px' }}>Friends</h1>
                {alerts.map((a) => a.alert)}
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