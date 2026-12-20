<template>
  <article class="stat-card">
    <p class="stat-card__title">{{ title }}</p>
    <strong class="stat-card__value"><slot /></strong>
  </article>
</template>

<script setup>
defineProps({
  title: {
    type: String,
    required: true
  }
})
</script>
