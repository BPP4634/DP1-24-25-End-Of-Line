export default async function retrieveUserIsPlaying(navigate, jwt, matchId, page) {
    try {
        const response = await fetch("/api/v1/matches/actual", {
            method: "GET",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${jwt}`,
                Accept: "application/json"
            },
        })
        if (response.status === 200) {
            const match = await response.json();
            //Quitados los window alert ya que se muestran dos veces
            //TODO: arreglar que en los componentes que usan esta función, solo se muestre una vez el mensajito
            if(!matchId && match){
                //window.alert("You're already in a match!")
                if(match.startDate){
                    //TODO: no hacer que redirija aquí todo el tiempo
                    navigate("/match/" + match.id);
                } else {
                    navigate("/lobby/" + match.id);
                }
                
            } else if (matchId){
                if(!match) {
                    navigate("/dashboard");
                    //window.alert("You aren't in a match!");
                } else if (match.id !== matchId){
                    if(match.startDate) {
                        navigate("/match/" + match.id);
                    } else {
                        navigate("/lobby/" + match.id);
                    }
                    //window.alert("That wasn't your match!");
                } else if (match.startDate && page !== "match"){
                    navigate("/match/" + match.id);
                } else if (!match.startDate && page === "match"){
                    navigate("/lobby/" + match.id);
                }
            } 
        } else {
            window.alert("Something wrong happened")
        }
    } catch (err) {
        console.error(err)
    }
}