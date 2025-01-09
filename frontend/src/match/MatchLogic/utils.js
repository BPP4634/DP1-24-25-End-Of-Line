export const mod = (n, m) => {
    return ((n % m) + m) % m;
}

export const beautifyEnergy = (energy) => {
    let energyFormatted = energy.charAt(0).toUpperCase() + energy.slice(1).toLowerCase()
    energyFormatted = energyFormatted.replace("_", " ")
    return energyFormatted
} 

export function parseSeconds(elem) {
    let res = "Loading..."
    if (elem!=null) {
        res=""
        if (elem>60*60) {
            res+=Math.floor(elem/(60*60))+" hours"
            res+=elem%(60*60)>0?`, ${elem%(60*60)%60} minutes`:""
            res+=elem%60>0?` and ${elem%(60)} seconds`:""
        }
        else if (elem>60) {
            res+=Math.floor(elem/60)+" minutes"
            res+=elem%60>0?` and ${elem%(60)+" seconds"}`:""
        }
        else {
            res+=elem+" seconds"
        }
    }
    return res
}

