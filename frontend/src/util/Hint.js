import '../static/css/util/hint.css'


export default function HintMessage({ isVisible, title, body }){
    return (
        <>
            <div className="main-hint-container" style={{visibility: isVisible ? "visible" : "hidden"}}>
                <h3 className="title-hint">{title}</h3>
                <h3 className="body-hint">{body}</h3>
            </div>
        </>
    )
}