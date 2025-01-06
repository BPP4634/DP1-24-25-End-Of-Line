import React from "react";
import { Route, Routes, Navigate } from "react-router-dom";
import jwt_decode from "jwt-decode";
import { ErrorBoundary } from "react-error-boundary";
import AppNavbar from "./AppNavbar";
import Home from "./home";
import PrivateRoute from "./privateRoute";
import Register from "./auth/register";
import Login from "./auth/login";
import Logout from "./auth/logout";
import tokenService from "./services/token.service";
import UserListAdmin from "./admin/users/UserListAdmin";
import UserEditAdmin from "./admin/users/UserEditAdmin";
import SwaggerDocs from "./public/swagger";
import Dashboard from "./dashboard";
import DeveloperList from "./developers";
import AchievementList from "./achievements/achievementList";
import AchievementEdit from "./achievements/achievementEdit";
import Lobby from "./lobby";
import CreateMatch from "./dashboard/CreateMatch";
import Match from "./match/index";
import UserEdit from "./profile/userEdit";
import Profile from "./profile/profile";
import Social from "./social";
import FriendList from "./social/FriendList";
import GlobalStatistics from "./statistics/GlobalStatistics";
import FriendRequestList from "./social/FriendRequestList";


function ErrorFallback({ error, resetErrorBoundary }) {
    return (
        <div role="alert">
            <p>Something went wrong:</p>
            <pre>{error.message}</pre>
            <button onClick={resetErrorBoundary}>Try again</button>
        </div>
    )
}

function App() {
    const jwt = tokenService.getLocalAccessToken();
    let roles = []
    if (jwt) {
        roles = getRolesFromJWT(jwt);
    }

    function getRolesFromJWT(jwt) {
        return jwt_decode(jwt).authorities;
    }

    let adminRoutes = <></>;
    let playerRoutes = <></>;
    let userRoutes = <></>;
    let publicRoutes = <></>;

    roles.forEach((role) => {
        if (role === "ADMIN") {
            adminRoutes = (
                <>
                    <Route path="/users" exact={true} element={<PrivateRoute><UserListAdmin /></PrivateRoute>} />
                    <Route path="/users/:username" exact={true} element={<PrivateRoute><UserEditAdmin /></PrivateRoute>} />
                    <Route path="/achievements/" exact={true} element={<PrivateRoute><AchievementList /></PrivateRoute>} />
                    <Route path="/achievements/:achievementId" exact={true} element={<PrivateRoute><AchievementEdit /></PrivateRoute>} />
                </>)
        }
        if (role === "PLAYER") {
            playerRoutes = (
                <>
                    <Route path="/achievements/" exact={true} element={<PrivateRoute><AchievementList /></PrivateRoute>} />
                </>)
        }
    })
    if (!jwt) {
        publicRoutes = (
            <>
                <Route path="/register" element={<Register />} />
                <Route path="/login" element={<Login />} />
                <Route path="/developers" element={<DeveloperList />} />
            </>
        )
    } else {
        userRoutes = (
            <>
                {<Route path="/dashboard" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/dashboard/active" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/dashboard/joinable" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/dashboard/invitations" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/dashboard/watchable" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/dashboard/finished" element={<PrivateRoute><Dashboard /></PrivateRoute>} />}
                {<Route path="/lobby" exact={true} element={<PrivateRoute><Lobby /></PrivateRoute>} />}
                {<Route path="/create" exact={true} element={<PrivateRoute><CreateMatch /></PrivateRoute>} />}
                <Route path="/lobby/:matchId" exact={true} element={<PrivateRoute><Lobby /></PrivateRoute>} />
                <Route path="/match/:matchId" exact={true} element={<PrivateRoute><Match /></PrivateRoute>} />
                <Route path="/match/:matchId/spectate" exact={true} element={<PrivateRoute><Match /></PrivateRoute>} />
                <Route path="/logout" element={<Logout />} />
                <Route path="/login" element={<Login />} />
                <Route path="/developers" element={<DeveloperList />} />
                <Route path="/profile/:userId" exact={true} element={<PrivateRoute><Profile /></PrivateRoute>} />
                <Route path="/profile/:userId/edit" exact={true} element={<PrivateRoute><UserEdit /></PrivateRoute>} />
                <Route path="/globalstatistics" exact={true} element={<GlobalStatistics />} />
                <Route path="/social" exact={true} element={<PrivateRoute><Social /></PrivateRoute>} />
                <Route path="/social/friends" exact={true} element={<PrivateRoute><FriendList /></PrivateRoute>} />
                <Route path="/social/friendrequests" exact={true} element={<PrivateRoute><FriendRequestList /></PrivateRoute>} />
            </>
        )
    }

    return (
        <div>
            <ErrorBoundary FallbackComponent={ErrorFallback} >
                <AppNavbar />
                <Routes>
                    <Route path="/" exact={true} element={<Home />} />
                    <Route path="/docs" element={<SwaggerDocs />} />
                    {publicRoutes}
                    {userRoutes}
                    {adminRoutes}
                    {playerRoutes}
                    <Route path="*" element={<Navigate to='/' replace></Navigate>}/>
                </Routes>
            </ErrorBoundary>
        </div>
    );
}

export default App;
