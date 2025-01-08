import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Form, Input, Label } from "reactstrap";
import "../static/css/admin/adminPage.css";
import getErrorModal from "../util/getErrorModal";
import { editUser, getAllAuthorities, createUser, getUserById } from "../util/auxiliaryAPICalls";
import getIdFromUrl from "../util/getIdFromUrl";

export default function UserEdit() {
  const emptyItem = {
    id: null,
    username: "",
    password: "",
    authority: null,
  };

  const userId = getIdFromUrl(2);
  const isCreatingUser = userId === "new";
  const navigate = useNavigate()
  const [message, setMessage] = useState(null)
  const [isErrorVisible, setIsErrorVisible] = useState(false)
  const [user, setUser] = useState(emptyItem)
  const [auths, setAuths] = useState([])

  useEffect(() => {
    if(!isCreatingUser) {
    getUserById(userId)
      .then((u) => { setUser(u) })
      .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) }) 
    }
    getAllAuthorities()
      .then((au) => { setAuths(au) })
      .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) }) 
  }, [])

  function handleChange(event) {
    const target = event.target;
    const value = target.value;
    const name = target.name;
    if (name === "authority") {
      const auth = auths.find((a) => a.id === Number(value));
      setUser({ ...user, authority: auth });
    } else setUser({ ...user, [name]: value });
  }

  function handleSubmit(event) {
    event.preventDefault();
    const action = !isCreatingUser ? editUser(user.id, user) : createUser(user)
    action
    .then(() => navigate('/dashboard/active'))
    .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) });
  }

  const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);
  const authOptions = auths.map((auth) => (
    <option key={auth.id} value={auth.id}>
      {auth.authority}
    </option>
  ));

  return (
    <>
      {errorModal}
      <div className="auth-page-container">
        {<h2>{!isCreatingUser ? "Edit User" : "Add User"}</h2>}
        <div className="auth-form-container">
          <Form onSubmit={handleSubmit}>
            <div className="custom-form-input">
              <Label for="username" className="custom-form-input-label">
                Username
              </Label>
              <Input
                type="text"
                required
                name="username"
                id="username"
                value={user.username}
                onChange={handleChange}
                className="custom-input"
              />
            </div>
            <div className="custom-form-input">
              <Label for="lastName" className="custom-form-input-label">
                Password
              </Label>
              <Input
                type="password"
                required
                name="password"
                id="password"
                value={user.password || ""}
                onChange={handleChange}
                className="custom-input"
              />
            </div>
            <Label for="authority" className="custom-form-input-label">
              Authority
            </Label>
            <div className="custom-form-input">
              {user.id ? (
                <Input
                  type="select"
                  disabled
                  name="authority"
                  id="authority"
                  value={user.authority?.id || ""}
                  onChange={handleChange}
                  className="custom-input"
                >
                  <option value="">None</option>
                  {authOptions}
                </Input>
              ) : (
                <Input
                  type="select"
                  required
                  name="authority"
                  id="authority"
                  value={user.authority?.id || ""}
                  onChange={handleChange}
                  className="custom-input"
                >
                  <option value="">None</option>
                  {authOptions}
                </Input>
              )}
            </div>
            <div className="custom-button-row">
              <button className="auth-button">Save</button>
              <Link
                to={`/dashboard/active`}
                className="auth-button"
                style={{ textDecoration: "none" }}
              >
                Cancel
              </Link>
            </div>
          </Form>
        </div>
      </div>
    </>
  );
}
