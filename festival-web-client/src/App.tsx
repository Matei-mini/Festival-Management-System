import {useEffect, useState} from "react";
import type { Performance, PerformanceNoID} from "./types/Performance.ts";
import {getAllPerformances, deletePerformance, updatePerformance, createPerformance} from "./api/performanceApi.ts";
import PerformanceTable from "./components/PerformanceTable.tsx";
import PerformanceForm from "./components/PerformanceForm.tsx";
import {AddPerformanceForm} from "./components/AddPerformanceForm.tsx";

function App() {
    const [performances, setPerformances] = useState<Performance[]>([]);
    const [error, setError] = useState("");
    const [selectedPerformance, setSelectedPerformance] = useState<Performance | null>(null);

    async function loadPerformances() {
        try{
            const data = await getAllPerformances();
            setPerformances(data);
        }catch {
            setError("Could not load performances.");
        }
    }
    useEffect(() => {
        void loadPerformances();

        const socket = new WebSocket("ws://localhost:8081/api/ws/performances");
        socket.onmessage = () => {
            void loadPerformances();
        }

        return () => {
            socket.close();
        }

    },[]);

    async function deletePerf(id: number) {
        try{
            await deletePerformance(id);
            await loadPerformances();
        }catch {
            setError("Could not delete performance.");
        }
    }

    function handleEdit(performance: Performance) {
        setSelectedPerformance(performance);
    }

    async function handleUpdate(performance: Performance) {
        try{
            await updatePerformance(performance.id, performance);
            await loadPerformances();
            setSelectedPerformance(null);
        } catch {
            setError("Could not update performance.");
        }
    }

    async function handleAdd(performance: PerformanceNoID) {
        try {
            await createPerformance(performance);
            await loadPerformances();
        }catch {
            setError("Could not create performance.");
        }
    }

  return (
      <div className="min-h-screen bg-gray-100 p-8">
          <h1 className="mb-8 text-5xl font-extrabold tracking-tight text-gray-800 text-center">
              Festival Performances
          </h1>
          <PerformanceForm
              selectedPerformance={selectedPerformance}
              onUpdate={handleUpdate}
          ></PerformanceForm>
          {error && <p>{error}</p>}
          <PerformanceTable
              performances={performances}
              onDelete={deletePerf}
              onEdit={handleEdit}
          />
          <AddPerformanceForm
              onAdd={handleAdd}
          ></AddPerformanceForm>
      </div>

  )}

export default App