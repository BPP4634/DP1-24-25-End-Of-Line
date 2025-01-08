import "../static/css/util/switchButton.css"

export default function SwitchButton({ idLabel, inputState }){
    function handleInputClick(change) {
        inputState[1](change.target.checked)
    }

    return (
        <div key={"toggle-container"} className="container">
            <div key={"toggle-switch"} className="toggle-switch">
                <input
                    key={"checkbox"}
                    type="checkbox"
                    className="checkbox"
                    name={idLabel}
                    id={idLabel}
                    checked={inputState[0]}
                    onChange={handleInputClick}
                />
                <label key={"label"} className="label" htmlFor={idLabel}>
                    <span key={"inner"} className="inner" />
                    <span key={"switch"} className="switch" />
                </label>
            </div>
        </div>
    );
}