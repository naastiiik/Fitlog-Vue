<template>
  <form class="workout-form" @submit.prevent="submitForm">
    <label for="workout-title">Название тренировки</label>

    <div class="form-row">
      <input
          id="workout-title"
          :value="modelValue"
          maxlength="100"
          required
          placeholder="Например, пробежка 5 км"
          @input="updateTitle"
      >

      <button class="button" type="submit" :disabled="loading">
        {{ loading ? 'Сохраняю…' : 'Добавить' }}
      </button>
    </div>
  </form>
</template>


<script setup>
defineProps({
  modelValue: {
    type: String,
    required: true
  },
  loading: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update:modelValue', 'create'])

function updateTitle(event) {
  emit('update:modelValue', event.target.value)
}

function submitForm() {
  emit('create')
}
</script>