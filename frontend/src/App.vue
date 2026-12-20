<template>
  <div class="app-shell">
    <div class="container">
      <AppHeader />

      <p v-if="store.notice" class="notice-banner">
        {{ store.notice }}
      </p>

      <p v-if="store.error" class="error-message" role="alert">
        {{ store.error }}
      </p>

      <main>
        <RouterView />
      </main>

      <AppFooter />
    </div>
  </div>
</template>


<script setup>
import { onMounted } from 'vue'
import { useWorkoutsStore } from './stores/workouts'
import AppHeader from './components/AppHeader.vue'
import AppFooter from './components/AppFooter.vue'

const store = useWorkoutsStore()

onMounted(() => {
  store.fetchWorkouts()
})
</script>
