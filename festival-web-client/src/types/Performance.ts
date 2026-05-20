export type Performance = {
    id: number
    artist: {
        id: number
        name: string
    }
    date: string
    time: string
    location: string
    soldSeats: number
    totalSeats: number
}

export type PerformanceNoID = {
    artist: {
        id: number
        name: string
    }
    date: string
    time: string
    location: string
    soldSeats: number
    totalSeats: number
}