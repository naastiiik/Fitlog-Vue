import { computed } from 'vue'
import { useWorkoutsStore } from '../stores/workouts'

export function useWeeklyWorkouts() {
    const store = useWorkoutsStore()

    const weeklyWorkouts = computed(() => {
        const now = new Date()
        const weekStart = new Date(now)
        const dayFromMonday = (now.getDay() + 6) % 7

        weekStart.setDate(now.getDate() - dayFromMonday)
        weekStart.setHours(0, 0, 0, 0)

        return store.workouts.filter(workout => {
            const workoutDate = new Date(`${workout.date}T00:00:00`)
            return workoutDate >= weekStart && workoutDate <= now
        }).length
    })

    return { weeklyWorkouts }
}
