<template>
  <section class="page-intro">
    <p class="eyebrow">История активности</p>
    <h1>Мои тренировки</h1>
    <p class="muted">Добавляй записи и находи их через поиск.</p>
  </section>

  <section class="panel">
    <h2>Новая тренировка</h2>

    <WorkoutForm
        v-model="title"
        :loading="store.loading"
        @create="addWorkout"
    />
  </section>

  <section class="panel">
    <div class="list-heading">
      <h2>История</h2>
      <input
          v-model="searchQuery"
          class="search-input"
          type="search"
          placeholder="Поиск по названию"
      >
    </div>

    <p v-if="store.loading" class="notice">Загружаю тренировки…</p>

    <p v-else-if="store.workouts.length === 0" class="empty-state">
      Пока нет тренировок. Добавь первую.
    </p>

    <p v-else-if="filteredWorkouts.length === 0" class="empty-state">
      По этому запросу ничего не найдено.
    </p>

    <div v-else class="workouts-list">
      <WorkoutCard
          v-for="workout in filteredWorkouts"
          :key="workout.id"
          :workout="workout"
          @remove="deleteWorkout"
      />
    </div>
  </section>
</template>



<script setup>
import { computed, ref } from 'vue'
import { useWorkoutsStore } from '../stores/workouts'
import WorkoutCard from '../components/WorkoutCard.vue'
import WorkoutForm from '../components/WorkoutForm.vue'

const store = useWorkoutsStore()
const title = ref('')
const searchQuery = ref('')

const filteredWorkouts = computed(() => {
  const query = searchQuery.value.trim().toLowerCase()

  return store.workouts.filter(workout =>
      workout.title.toLowerCase().includes(query)
  )
})

async function addWorkout() {
  const cleanTitle = title.value.trim()
  if (!cleanTitle) return

  const today = new Date()
  const date = [
    today.getFullYear(),
    String(today.getMonth() + 1).padStart(2, '0'),
    String(today.getDate()).padStart(2, '0')
  ].join('-')

  await store.addWorkout(cleanTitle, date)
  title.value = ''
}

async function deleteWorkout(id) {
  await store.deleteWorkout(id)
}
</script>