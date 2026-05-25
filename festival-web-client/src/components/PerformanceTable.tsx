import type { Performance } from "../types/Performance.ts";


type Props = {
    performances: Performance[]
    onDelete: (id: number) => void
    onEdit: (performance: Performance) => void
}

function PerformanceTable({ performances, onDelete, onEdit }: Props) {
    return (
        <div>
            <table className="w-full border-collapse overflow-hidden rounded-xl bg-white shadow-md">
                <thead className="bg-gray-800 text-white">
                <tr>
                    <th className="px-4 py-3 text-left">Artist</th>
                    <th className="px-4 py-3 text-left">Date</th>
                    <th className="px-4 py-3 text-left">Time</th>
                    <th className="px-4 py-3 text-left">Location</th>
                    <th className="px-4 py-3 text-left">Available seats</th>
                    <th className="px-4 py-3 text-left">Sold seats</th>
                    <th className="px-4 py-3 text-left">Actions</th>
                </tr>
                </thead>

                <tbody>
                {performances.map((p) => (
                    <tr key={p.id} className="border-b hover:bg-gray-100">
                        <td className="px-4 py-3">{p.artist.name}</td>
                        <td className="px-4 py-3">{p.date}</td>
                        <td className="px-4 py-3">{p.time}</td>
                        <td className="px-4 py-3">{p.location}</td>
                        <td className="px-4 py-3">{p.totalSeats - p.soldSeats}</td>
                        <td className="px-4 py-3">{p.soldSeats}</td>
                        <td>
                            <button className="rounded bg-red-500 px-3 py-1 text-white hover:bg-red-600" onClick={() => onDelete(p.id)}>
                                Delete
                            </button>
                            <button className="rounded bg-blue-500 px-3 py-1 text-white hover:bg-blue-600" onClick={() => onEdit(p)}>
                                Edit
                            </button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    )
}

export default PerformanceTable;
