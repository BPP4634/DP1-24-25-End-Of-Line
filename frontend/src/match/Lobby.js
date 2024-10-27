import '../App.css';
import '../static/css/home/home.css';
import logo from '../static/images/end_of_line_logo.png';


export default function Home() {

    return (
        <div className="home-page-container">
            <div className="hero-div">
                <h1>Lobby</h1>
                <h3>---</h3>
                <img src={logo} />
                <h3>(Work in progress, please wait!)</h3>
            </div>
        </div>
    );
}
