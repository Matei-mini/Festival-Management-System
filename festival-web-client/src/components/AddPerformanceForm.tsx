import type { PerformanceNoID } from "../types/Performance.ts";
import {useState} from "react";

type Props = {
    onAdd: (p: PerformanceNoID) => void
}

export function AddPerformanceForm({onAdd}: Props){
    const [artistId, setArtistId] = useState(0);
    const [artistName, setArtistName] = useState("");
    const [date, setDate] = useState("")
    const [time, setTime] = useState("")
    const [location, setLocation] = useState("")
    const [sold, setSold] = useState(0)
    const [total, setTotal] = useState(0)

    function handleAdd(e: React.FormEvent) {
        e.preventDefault();

        const newPerformance: PerformanceNoID = {
            artist:{
                id:artistId,
                name:artistName
            },
            date,
            time,
            location,
            soldSeats : sold,
            totalSeats : total
        }
        onAdd(newPerformance);

        setArtistId(0)
        setArtistName("")
        setDate("")
        setTime("")
        setLocation("")
        setSold(0)
        setTotal(0)
    }

    return (
        <form onSubmit={handleAdd} className="mb-8 rounded-xl bg-white p-6 shadow-md">
            <h2 className="mb-4 text-2xl font-bold text-gray-800">
                Add Performance
            </h2>

            <div className="grid grid-cols-1 gap-4 md:grid-cols-2">
                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Artist Id" onChange={(e) => setArtistId(Number(e.target.value))} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Artist" onChange={(e) => setArtistName(e.target.value)} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Date" onChange={(e) => setDate(e.target.value)} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Time" onChange={(e) => setTime(e.target.value)} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Location" onChange={(e) => setLocation(e.target.value)} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Sold" onChange={(e) => setSold(Number(e.target.value))} />

                <input className="rounded-lg border border-gray-300 px-4 py-2 outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                       placeholder="Total" onChange={(e) => setTotal(Number(e.target.value))} />
            </div>

            <button
                type="submit"
                className="mt-5 rounded-lg bg-blue-600 px-5 py-2 font-semibold text-white shadow hover:bg-blue-700"
            >
                Add performance
            </button>
        </form>
    )
}