import type { Performance} from "../types/Performance.ts";
import {useEffect, useState} from "react";

type Props = {
    selectedPerformance: Performance | null,
    onUpdate: (performance: Performance) => void,
}

export function PerformanceForm({selectedPerformance, onUpdate }: Props){
    const [date, setDate] = useState("")
    const [time, setTime] = useState("")
    const [location, setLocation] = useState("")
    const [sold, setSold] = useState(0)
    const [total, setTotal] = useState(0)

    useEffect(() => {
        if(!selectedPerformance)
            return

        setDate(selectedPerformance.date)
        setTime(selectedPerformance.time)
        setLocation(selectedPerformance.location)
        setSold(selectedPerformance.soldSeats)
        setTotal(selectedPerformance.totalSeats)

    },[selectedPerformance]);

    function handleSubmit(e : React.FormEvent) {
        e.preventDefault()

        if (!selectedPerformance) {
            return
        }

        const updatedPerformance : Performance = {
            ...selectedPerformance,
            date,
            time,
            location,
            soldSeats : sold,
            totalSeats : total,
        }
        onUpdate(updatedPerformance)
    }

    return (
        <div className="rounded-xl bg-white p-6 shadow-md">
            <h2 className="mb-4 text-2xl font-bold text-gray-800">
                Update Performance
            </h2>

            {selectedPerformance ? (
                <form onSubmit={handleSubmit}>
                    <div>
                        <input
                            value={date}
                            onChange={(e) => setDate(e.target.value)}
                        />
                        <input
                            value={time}
                            onChange={(e) => setTime(e.target.value)}
                        />
                        <input
                            value={location}
                            onChange={(e) => setLocation(e.target.value)}
                        />
                        <input
                            value={sold}
                            onChange={(e) => setSold(Number(e.target.value))}
                        />
                        <input
                            value={total}
                            onChange={(e) => setTotal(Number(e.target.value))}
                        />
                        <button type="submit" className="rounded bg-blue-500 px-3 py-1 text-white hover:bg-blue-600">
                            Save changes
                        </button>
                    </div>
                </form>
            ) : (
                <p>Select a performance to edit.</p>
            )}
        </div>
    )
}

export default PerformanceForm