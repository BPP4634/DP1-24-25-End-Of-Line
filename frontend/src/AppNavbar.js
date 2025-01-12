import React, { useState, useEffect } from 'react';
import { Navbar, NavbarBrand, NavLink, NavItem, Nav, NavbarToggler, Collapse, Modal, ModalHeader, ModalBody, ModalFooter, Button } from 'reactstrap';
import { Link } from 'react-router-dom';
import tokenService from './services/token.service';
import jwt_decode from "jwt-decode";

const userJWT = tokenService.getUser()

function AppNavbar() {

    const [roles, setRoles] = useState([]);
    const [username, setUsername] = useState("");
    const [collapsed, setCollapsed] = useState(false);
    const [isModalOpen, setIsModalOpen] = useState(false);
    const jwt = tokenService.getLocalAccessToken();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);

    const toggleNavbar = () => setCollapsed(!collapsed);
    const toggleModal = () => setIsModalOpen(!isModalOpen);

    useEffect(() => {
        if (jwt) {
            setRoles(jwt_decode(jwt).authorities);
            setUsername(jwt_decode(jwt).sub);
        }
    }, [jwt]);

    function sendLogoutRequest() {
        if (jwt || typeof jwt === "undefined") {
            fetch(
                `/api/v1/auth/logout/${userJWT.id}`,
                {
                    method: "PATCH",
                    headers: {
                        Authorization: `Bearer ${jwt}`,
                        Accept: "application/json",
                        "Content-Type": "application/json",
                    }
                }
            )
                .then((response) => response.json())
                .then((json) => {
                    if (json.message) {
                        setMessage(json.message);
                        setVisible(true);
                    }
                    tokenService.removeUser();
                    window.location.href = "/";
                })
                .catch((message) => alert(message));
        } else {
            alert("There is no user logged in");
        }
    }


    let adminLinks = <></>;
    let ownerLinks = <></>;
    let userLinks = <></>;
    let userLogout = <></>;
    let publicLinks = <></>;

    roles.forEach((role) => {
        if (role === "ADMIN") {
            adminLinks = (
                <>
                    <NavItem>
                        <NavLink style={{ color: "white" }} tag={Link} to="/users">Users</NavLink>
                    </NavItem>
                    <NavItem>
                        <NavLink style={{ color: "white" }} tag={Link} to="/achievements">Achievements</NavLink>
                    </NavItem>
                </>
            );
        }
        if (role === "PLAYER") {
            ownerLinks = (
                <>
                    <NavItem>
                        <NavLink style={{ color: "white" }} tag={Link} to="/achievements">Achievements</NavLink>
                    </NavItem>
                </>
            );
        }
    });

    if (!jwt) {
        publicLinks = (
            <>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="globalstatistics" tag={Link} to="/globalstatistics">Global Statistics</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="docs" tag={Link} to="/docs">Docs</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="register" tag={Link} to="/register">Register</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="login" tag={Link} to="/login">Login</NavLink>
                </NavItem>
            </>
        );
    } else {
        userLinks = (
            <>
                <NavItem>
                    <NavLink style={{ color: "white" }} tag={Link} to="/dashboard/active">Dashboard</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} tag={Link} to="/developers">Developers</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} tag={Link} to="/social">Social</NavLink>
                </NavItem>
            </>
        );
        userLogout = (
            <>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="globalstatistics" tag={Link} to="/globalstatistics">Global Statistics</NavLink>
                </NavItem>
                <NavItem>
                    <NavLink style={{ color: "white" }} id="docs" tag={Link} to="/docs">Docs</NavLink>
                </NavItem>
                <NavItem>
                <NavLink style={{ color: "white" }} id="profile" tag={Link} to={`/profile/${userJWT.id}`}>{username}</NavLink>
                </NavItem>
                <NavItem className="d-flex">
                    <NavLink style={{ color: "white", cursor: "pointer" }} id="logout" onClick={toggleModal}>
                        Logout
                    </NavLink>
                </NavItem>
            </>
        );
    }

    return (
        <div>
            <Navbar expand="md" dark color="dark" display>
                <NavbarBrand href="/">
                    <img alt="logo" src="/logo1-recortado.png" style={{ height: 40, width: 40 }} />
                    End of Line
                </NavbarBrand>
                <NavbarToggler onClick={toggleNavbar} className="ms-2" />
                <Collapse isOpen={!collapsed} navbar>
                    <Nav className="me-auto mb-2 mb-lg-0" navbar>
                        {userLinks}
                        {adminLinks}
                        {ownerLinks}
                    </Nav>
                    <Nav className="ms-auto mb-2 mb-lg-0" navbar>
                        {publicLinks}
                        {userLogout}
                    </Nav>
                </Collapse>
            </Navbar>
            <Modal isOpen={isModalOpen} toggle={toggleModal}>
                <ModalHeader toggle={toggleModal}>Confirm Logout</ModalHeader>
                <ModalBody>
                    Are you sure you want to log out?
                </ModalBody>
                <ModalFooter>
                    <Button color="danger" onClick={sendLogoutRequest}>Yes, Log Out</Button>
                    <Button color="secondary" onClick={toggleModal}>Cancel</Button>
                </ModalFooter>
            </Modal>
        </div>
    );
}

export default AppNavbar;
