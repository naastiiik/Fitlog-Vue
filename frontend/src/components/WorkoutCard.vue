<template>
  <article class="workout-card">
    <div>
      <h3>{{ workout.title }}</h3>
      <p class="muted">{{ workout.date }}</p>
    </div>

    <button
        class="button button--danger"
        type="button"
        @click="emit('remove', workout.id)"
    >
      Удалить
    </button>
  </article>
</template>


<script setup>
defineProps({
  workout: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['remove'])
</script>