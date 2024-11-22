import tokenService from "../services/token.service";
import { useState } from "react";
import useIntervalFetchState from '../util/useIntervalFetchState.js';
import { Table, Button } from "reactstrap";
import deleteFromList from "../util/deleteFromList";
import getErrorModal from "../util/getErrorModal.js";

const userJWT = tokenService.getUser();

export default function Friends() {
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [friends, setFriends] = useIntervalFetchState(
        [],
        `/api/v1/profile/friends/${userJWT.id}`,
        jwt,
        setMessage,
        setVisible,
        null,
        500
    );
    const [alerts, setAlerts] = useState([]);

    const friendsList = friends.map(friend => {

        return (
            <tr key={friend.id}>
                <td className='text-center'>{friend.username}</td>
                <td className="text-center">
                        <Button
                            size="sm"
                            color="danger"
                            aria-label={"delete-" + friend.id}
                            onClick={() =>
                                deleteFromList(
                                    `/api/v1/profile/friends/${friend.id}`,
                                    friend.id,
                                    [friends, setFriends],
                                    [alerts, setAlerts],
                                    { modal },
                                    setMessage,
                                    setVisible
                                )}>
                            Delete
                        </Button>
                </td>
            </tr>
        );
    });

    const modal = getErrorModal(setVisible, visible, message);

    return (
        <>
            <div className="table-dashboard">
                <h1 className='text-center'>Friends</h1>
                {alerts.map((a) => a.alert)}
                {modal}
                <Table aria-label="matches" className="match-list-table">
                    <thead>
                        <tr>
                            <th className='text-center'>Friend</th>
                            <th className="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>{friendsList}</tbody>
                </Table>
            </div>
        </>
    )
}