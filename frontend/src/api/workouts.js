const API_URL = '/api/workouts'
const STORAGE_PREFIX = 'fitlog_workouts:'

function getStorageKey(userName) {
    return `${STORAGE_PREFIX}${encodeURIComponent(userName.trim())}`
}

export function readLocalWorkouts(userName) {
    try {
        const saved = localStorage.getItem(getStorageKey(userName))
        return saved ? JSON.parse(saved) : []
    } catch {
        return []
    }
}

export function saveLocalWorkouts(userName, workouts) {
    localStorage.setItem(getStorageKey(userName), JSON.stringify(workouts))
}

export function createLocalWorkout(workout) {
    return {
        ...workout,
        id: Date.now()
    }
}

async function readResponse(response) {
    const data = await response.json().catch(() => ({}))

    if (!response.ok) {
        throw new Error(data.error || `Ошибка сервера: ${response.status}`)
    }

    return data
}

export async function fetchWorkoutsFromApi(userName) {
    const query = new URLSearchParams({ userName })
    const response = await fetch(`${API_URL}?${query}`)

    return readResponse(response)
}

export async function createWorkoutInApi(workout) {
    const response = await fetch(API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(workout)
    })

    return readResponse(response)
}

export async function deleteWorkoutFromApi(id, userName) {
    const query = new URLSearchParams({ userName })
    const response = await fetch(`${API_URL}/${id}?${query}`, {
        method: 'DELETE'
    })

    return readResponse(response)
}

