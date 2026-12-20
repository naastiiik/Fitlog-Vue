<template>
  <section class="page-intro">
    <p class="eyebrow">Твоя цель на неделю</p>
    <h1>План и мотивация</h1>
    <p class="muted">
      Выбери удобную цель и следи за прогрессом.
    </p>
  </section>

  <section class="panel">
    <h2>Недельная цель</h2>

    <label class="goal-control" for="weekly-goal">
      Сколько тренировок планируешь за неделю?
      <select id="weekly-goal" v-model.number="weeklyGoal">
        <option v-for="number in 7" :key="number" :value="number">
          {{ number }}
        </option>
      </select>
    </label>

    <p class="goal-count">
      Выполнено: {{ weeklyWorkouts }} из {{ weeklyGoal }}
    </p>

    <div
        class="progress-track"
        role="progressbar"
        :aria-valuenow="progressPercent"
        aria-valuemin="0"
        aria-valuemax="100"
        aria-label="Прогресс недельной цели"
    >
      <div
          class="progress-fill"
          :style="{ width: `${progressPercent}%` }"
      ></div>
    </div>

    <p class="muted">{{ progressPercent }}% от недельной цели</p>
  </section>

  <section class="panel motivation-panel">
    <h2>Мотивация</h2>
    <p class="motivation-text">{{ motivation }}</p>

    <button class="button" type="button" @click="getMotivation">
      Получить фразу
    </button>
  </section>
</template>


<script setup>
import { computed, ref, watch } from 'vue'
import { useWeeklyWorkouts } from '../composables/useWeeklyWorkouts'

const savedGoal = Number(localStorage.getItem('fitlog_weekly_goal'))
const weeklyGoal = ref(
    Number.isInteger(savedGoal) && savedGoal >= 1 && savedGoal <= 7
        ? savedGoal
        : 3
)

const motivation = ref('Нажми кнопку, чтобы получить мотивационную фразу.')

const motivationQuotes = [
  'Регулярность важнее идеального плана.',
  'Каждая тренировка - вклад в твоё самочувствие.',
  'Не обязательно быть быстрее всех. Важно продолжать.',
  'Маленький шаг сегодня - хороший старт для завтра.',
  'Прогресс складывается из повторяющихся усилий.',
  'Сделанная тренировка лучше отложенной идеальной.'
]

const { weeklyWorkouts } = useWeeklyWorkouts()

const progressPercent = computed(() => {
  if (weeklyGoal.value < 1) return 0

  return Math.min(
      Math.round((weeklyWorkouts.value / weeklyGoal.value) * 100),
      100
  )
})

watch(weeklyGoal, newGoal => {
  const safeGoal = Math.min(7, Math.max(1, Number(newGoal) || 1))
  weeklyGoal.value = safeGoal
  localStorage.setItem('fitlog_weekly_goal', String(safeGoal))
})

function getMotivation() {
  const randomIndex = Math.floor(Math.random() * motivationQuotes.length)
  motivation.value = motivationQuotes[randomIndex]
}
</script>
