import type {Performance, PerformanceNoID} from "../types/Performance.ts";

const BASE_URL = "http://localhost:8081/api/performances";

export async function getAllPerformances(): Promise<Performance[]> {
    const response = await fetch(BASE_URL)

    if (!response.ok) {
        throw new Error("Failed to fetch all performances.");
    }
    return response.json();
}

export async function deletePerformance(id: number): Promise<void> {
    const response = await fetch(`${BASE_URL}/${id}`,{
        method: "DELETE",
    });

    if (!response.ok) {
        throw new Error("Failed to delete performance.");
    }
}
export async function updatePerformance(id: number, performance: Performance): Promise<Performance> {
    const response = await fetch(`${BASE_URL}/${id}`,{
        method: "PUT",
        body: JSON.stringify(performance),
        headers: {
            "Content-Type": "application/json",
        }
    })
    if (!response.ok) {
        throw new Error("Failed to update performance.");
    }
    return response.json();
}

export async function createPerformance(performance: PerformanceNoID): Promise<PerformanceNoID> {
    const response = await fetch(`${BASE_URL}`,{
        method: "POST",
        body: JSON.stringify(performance),
        headers: {
            "Content-Type": "application/json",
        }
    })
    if (!response.ok) {
        throw new Error("Failed to create performance.");
    }
    return response.json();
}