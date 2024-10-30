import '../App.css';
import '../static/css/home/home.css';
import { ReactComponent as Card } from '../cards/j4/yellow/CEn.svg';


export default function Home() {

    return (
        <div className="home-page-container">
            <div className="hero-div">
                <h1>Lobby</h1>
                <h3>---</h3>
                <Card />
                <h3>(Work in progress, please wait!)</h3>
            </div>
        </div>
    );
}
