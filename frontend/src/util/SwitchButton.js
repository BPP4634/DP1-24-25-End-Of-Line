import "../static/css/util/switchButton.css"

export default function SwitchButton({ idLabel, inputState }){
    function handleInputClick(change) {
        inputState[1](change.target.checked)
    }

    return (
        <div className="container">
            <div className="toggle-switch">
                <input
                    type="checkbox"
                    className="checkbox"
                    name={idLabel}
                    id={idLabel}
                    checked={inputState[0]}
                    onChange={handleInputClick}
                />
                <label className="label" htmlFor={idLabel}>
                    <span className="inner" />
                    <span className="switch" />
                </label>
            </div>
        </div>
    );
}