import { useState } from "react";
import { Link } from "react-router-dom";
import { Button, ButtonGroup, Table } from "reactstrap";
import "../../static/css/admin/adminPage.css";
import deleteFromList from "../../util/deleteFromList";
import getErrorModal from "../../util/getErrorModal";
import useEnhancedInterval from "../../util/useEnhancedInterval.js"
import { getAllUsers } from "../../util/auxiliaryAPICalls.js";

export default function UserListAdmin() {
  const [message, setMessage] = useState(null);
  const [isErrorVisible, setIsErrorVisible] = useState(false);
  const [alerts, setAlerts] = useState([]);
  const [page, setPage] = useState(0);
  const [pageSize,] = useState(8);
  const [data, setData] = useState({ content: [], size: 8, first: true, last: false });
  const [users, setUsers] = useState(data.content);

  useEnhancedInterval(() => {
    if (!isErrorVisible) {
      getAllUsers(page, pageSize)
        .then((fs) => { setData(fs) })
        .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)})
    }
  }, 1000)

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

  const userList = data.content.map((user) => {
    return (
      <tr key={user.id}>
        <td>{user.username}</td>
        <td>{user.authority.authority}</td>
        <td>
          <ButtonGroup>
            <Button
              size="sm"
              color="primary"
              aria-label={"edit-" + user.id}
              tag={Link}
              to={"/profile/" + user.id + "/edit"}
            >
              Edit
            </Button>
            <Button
              size="sm"
              color="danger"
              aria-label={"delete-" + user.id}
              onClick={() =>
                deleteFromList(
                  `/api/v1/users/${user.id}`,
                  user.id,
                  [users, setUsers],
                  [alerts, setAlerts],
                  setMessage,
                  setIsErrorVisible
                )
              }
            >
              Delete
            </Button>
          </ButtonGroup>
        </td>
      </tr>
    );
  });
  const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

  return (
    <>
      {errorModal}
      <div className="admin-page-container">
        <h1 className="text-center" style={{ color: 'white' }}>Users</h1>
        {alerts.map((a) => a.alert)}
        <Button color="success" tag={Link} to="/users/new">
          Add User
        </Button>
        <div>
          <Table aria-label="users" className="mt-4">
            <thead>
              <tr>
                <th>Username</th>
                <th>Authority</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>{userList}</tbody>
          </Table>
        </div>
        <div>
          {page !== 0 && <Button color="success" onClick={handlePreviousPage}>
            {"<<"}
          </Button>}
          <span style={{ color: 'white' }}>  Page {page + 1}  </span>
          {!data.last && <Button color="success" onClick={handleNextPage}>
            {">>"}
          </Button>}
        </div>
      </div>
    </>
  );
}
