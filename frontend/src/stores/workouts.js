import { defineStore } from 'pinia'
import { ref } from 'vue'

import {
    createLocalWorkout,
    createWorkoutInApi,
    deleteWorkoutFromApi,
    fetchWorkoutsFromApi,
    readLocalWorkouts,
    saveLocalWorkouts
} from '../api/workouts'

const apiEnabled = import.meta.env.VITE_USE_API === 'true'

export const useWorkoutsStore = defineStore('workouts', () => {
    const workouts = ref([])
    const userName = ref(localStorage.getItem('fitlog_userName') || 'Гость')
    const loading = ref(false)
    const error = ref('')
    const storageMode = ref(apiEnabled ? 'api' : 'local')

    const notice = ref(
        apiEnabled
            ? ''
            : 'Локальный режим: тренировки сохраняются в браузере.'
    )

    function switchToLocalMode() {
        storageMode.value = 'local'
        notice.value =
            'Сервер недоступен. Продолжаю работу локально: данные сохраняются в этом браузере и не отправляются в базу.'
    }

    async function fetchWorkouts() {
        loading.value = true
        error.value = ''

        if (storageMode.value === 'local') {
            workouts.value = readLocalWorkouts(userName.value)
            loading.value = false
            return
        }

        try {
            workouts.value = await fetchWorkoutsFromApi(userName.value)
            saveLocalWorkouts(userName.value, workouts.value)
            notice.value = 'Подключено к серверу. Тренировки сохраняются в PostgreSQL.'
        } catch {
            switchToLocalMode()
            workouts.value = readLocalWorkouts(userName.value)
        } finally {
            loading.value = false
        }
    }

    async function setUserName(value) {
        const name = value.trim()

        if (!name) {
            throw new Error('Введите имя')
        }

        if (name.length > 30) {
            throw new Error('Имя должно быть не длиннее 30 символов')
        }

        userName.value = name
        localStorage.setItem('fitlog_userName', name)

        await fetchWorkouts()
    }

    async function addWorkout(title, date) {
        error.value = ''

        const workout = {
            title: title.trim(),
            date,
            userName: userName.value
        }

        if (storageMode.value === 'local') {
            const created = createLocalWorkout(workout)
            workouts.value.unshift(created)
            saveLocalWorkouts(userName.value, workouts.value)
            return created
        }

        try {
            const created = await createWorkoutInApi(workout)
            workouts.value.unshift(created)
            saveLocalWorkouts(userName.value, workouts.value)
            return created
        } catch {
            switchToLocalMode()

            const created = createLocalWorkout(workout)
            workouts.value.unshift(created)
            saveLocalWorkouts(userName.value, workouts.value)
            return created
        }
    }

    async function deleteWorkout(id) {
        error.value = ''

        if (storageMode.value === 'api') {
            try {
                await deleteWorkoutFromApi(id, userName.value)
            } catch {
                switchToLocalMode()
            }
        }

        workouts.value = workouts.value.filter(workout => workout.id !== id)
        saveLocalWorkouts(userName.value, workouts.value)
    }

    return {
        workouts,
        userName,
        loading,
        error,
        notice,
        storageMode,
        fetchWorkouts,
        setUserName,
        addWorkout,
        deleteWorkout
    }
})
