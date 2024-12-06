export const mod = (n, m) => {
    return ((n % m) + m) % m;
}

export const beautifyEnergy = (energy) => {
    let energyFormatted = energy.charAt(0).toUpperCase() + energy.slice(1).toLowerCase()
    energyFormatted = energyFormatted.replace("_", " ")
    return energyFormatted
} 

