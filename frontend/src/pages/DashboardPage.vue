<template>
  <section class="page-intro">
    <p class="eyebrow">Личный дневник активности</p>
    <h1>Обзор тренировок</h1>
    <p class="muted">Привет, {{ store.userName }}. Здесь твой текущий прогресс.</p>
  </section>

  <p v-if="store.loading" class="notice">Загружаю статистику…</p>

  <div v-else class="stats-grid">
    <StatCard title="Всего тренировок">{{ totalWorkouts }}</StatCard>
    <StatCard title="На этой неделе">{{ weeklyWorkouts }}</StatCard>
    <StatCard title="Серия активных дней">{{ streakDays }}</StatCard>
  </div>

  <section class="panel">
    <h2>Последние тренировки</h2>

    <p v-if="store.workouts.length === 0" class="empty-state">
      Тренировок пока нет. Добавь первую на странице «Тренировки».
    </p>

    <ul v-else class="recent-list">
      <li
          v-for="workout in store.workouts.slice(0, 5)"
          :key="workout.id"
      >
        <span>{{ workout.title }}</span>
        <span class="muted">{{ workout.date }}</span>
      </li>
    </ul>
  </section>
</template>


<script setup>
import { computed } from 'vue'
import { useWorkoutsStore } from '../stores/workouts'
import { useWeeklyWorkouts } from '../composables/useWeeklyWorkouts'
import StatCard from '../components/StatCard.vue'

const store = useWorkoutsStore()

const totalWorkouts = computed(() => store.workouts.length)

const { weeklyWorkouts } = useWeeklyWorkouts()

const streakDays = computed(() => {
  const dates = [...new Set(store.workouts.map(workout => workout.date))]
      .sort((a, b) => b.localeCompare(a))

  if (dates.length === 0) return 0

  const today = new Date()
  today.setHours(0, 0, 0, 0)

  const latestDate = new Date(`${dates[0]}T00:00:00`)
  const daysFromToday = Math.round((today - latestDate) / 86400000)

  if (daysFromToday > 1) return 0

  let streak = 1

  for (let index = 0; index < dates.length - 1; index += 1) {
    const current = new Date(`${dates[index]}T00:00:00`)
    const next = new Date(`${dates[index + 1]}T00:00:00`)
    const difference = Math.round((current - next) / 86400000)

    if (difference !== 1) break
    streak += 1
  }

  return streak
})
</script>
