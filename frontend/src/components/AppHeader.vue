<template>
  <header class="header">
    <RouterLink class="brand" to="/">FitLog</RouterLink>

    <nav class="navigation">
      <RouterLink to="/">Обзор</RouterLink>
      <RouterLink to="/workouts">Тренировки</RouterLink>
      <RouterLink to="/plan">План и мотивация</RouterLink>
    </nav>


    <form class="name-form" @submit.prevent="saveName">
      <label class="visually-hidden" for="user-name">Имя пользователя</label>
      <input
          id="user-name"
          v-model="nameDraft"
          maxlength="30"
          placeholder="Ваше имя"
      >
      <button class="button button--small" type="submit">Сохранить</button>
    </form>
  </header>
</template>

<script setup>
import { ref } from 'vue'
import { useWorkoutsStore } from '../stores/workouts'

const store = useWorkoutsStore()
const nameDraft = ref(store.userName)

async function saveName() {
  try {
    await store.setUserName(nameDraft.value)
  } catch (exception) {
    store.error = exception.message
  }
}
</script>
