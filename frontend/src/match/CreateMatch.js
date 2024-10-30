import "../static/css/match/match.css";
import FormGenerator from "../components/formGenerator/formGenerator";
import { createMatchForm } from "./form/createMatchForm";


export default function CreateMatch() {

    return (
        <div className="create-match-page-container">
            <div className="create-match-form-container">
                <h2 className="text-center">New Match</h2>
                <FormGenerator
                    inputs={createMatchForm}
                    buttonText="Create match"
                    buttonClassName="auth-button"
                />
            </div>
        </div>
    );
}
