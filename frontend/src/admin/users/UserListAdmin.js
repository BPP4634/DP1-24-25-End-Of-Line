import { useState, useEffect } from "react";
import { Link } from "react-router-dom";
import { Button, ButtonGroup, Table } from "reactstrap";
import tokenService from "../../services/token.service";
import "../../static/css/admin/adminPage.css";
import deleteFromList from "../../util/deleteFromList";
import getErrorModal from "../../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function UserListAdmin() {
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const [alerts, setAlerts] = useState([]);
  const [page, setPage] = useState(0);
  const [, setCount] = useState(0);
  const [pageSize, ] = useState(8);
  const [data, setData] = useState({ content: [], size: 8, first: true, last: false });
  const [users, setUsers] = useState(data.content);

  useEffect(() => {
    fetch(`/api/v1/users?page=${page}&size=${pageSize}`, {
      headers: {
        "Authorization": `Bearer ${jwt}`,
      },
    }).then((response) => response.json()).then(json => {
      if (json.message) {
        setMessage(json.message);
        setVisible(json.setVisible);
      } else {
        setData(json);
        setCount(json.totalElements);
      }
    }).catch((error) => { window.alert(error); });
  }, [page, pageSize]);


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
              to={"/users/" + user.id}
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
                  setVisible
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
  const modal = getErrorModal(setVisible, visible, message);

  return (
    <div className="admin-page-container">
      <h1 className="text-center" style={{ color: 'white' }}>Users</h1>
      {alerts.map((a) => a.alert)}
      {modal}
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
        {!data.first && <Button color="success" onClick={handlePreviousPage}>
          {"<<"}
        </Button>}
        <span style={{ color: 'white' }}>  Page {page + 1}  </span>
        {!data.last && <Button color="success" onClick={handleNextPage}>
          {">>"}
        </Button>}
      </div>
    </div>
  );
}
