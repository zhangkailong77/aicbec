<template>
  <div class="floating-input" :class="{ 'error-state': showError, 'is-disabled': disabled }" @click="handleInputClick">
    <span class="floating-label" :class="{ 'is-focused': isFocused || modelValue }">
      {{ label }}<span v-if="required" class="required">*</span>
    </span>
    <el-input
:model-value="modelValue" clearable class="custom-input" :disabled="disabled" @update:model-value="handleInput"
      @focus="handleFocus" @blur="handleValidate" />
    <div class="error-message" v-if="showError">{{ errorMessage }}</div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

interface Props {
  label: string
  required?: boolean
  errorMessage?: string
  modelValue: string
  disabled?: boolean
}

const props = withDefaults(defineProps<Props>(), {
  required: false,
  errorMessage: '请输入内容',
  disabled: false
})

const emit = defineEmits(['update:modelValue'])

const isFocused = ref(false)
const showError = ref(false)

const handleInputClick = (e: MouseEvent) => {
  if (props.disabled) return
  const target = e.currentTarget as HTMLElement
  const input = target.querySelector('input')
  if (input) {
    input.focus()
  }
}

const handleInput = (value: string) => {
  emit('update:modelValue', value)
  if (value) {
    showError.value = false
  }
}

const handleFocus = () => {
  isFocused.value = true
  showError.value = false
}

const handleValidate = () => {
  isFocused.value = false
  if (props.required && !props.modelValue) {
    showError.value = true
  } else {
    showError.value = false
  }
}
</script>

<style scoped lang="less">
.floating-input {
  box-sizing: border-box;
  width: 100%;
  height: 100%;
  position: relative;
  background-color: #eff2f6;
  border-radius: 8px;
  cursor: text;
  padding: 0 12px;
  border: 2px solid transparent;
  transition: all 0.3s ease;

  &:hover {
    background-color: #fff;
    border-color: #bbcad7;
  }

  &:focus-within,
  &.has-value {
    background-color: #fff;
    border-color: #2f9bf9;
  }

  &.error-state {
    background-color: #ffefec !important;
    border-color: #ffccc3 !important;

    &:hover,
    &:focus-within {
      background-color: #ffefec !important;
      border-color: #ffccc3 !important;
    }

    .floating-label {
      color: #f56c6c;
    }
  }

  &.is-disabled {
    background-color: #f5f7fa;
    cursor: not-allowed;
    border-color: #e4e7ed;

    &:hover {
      background-color: #f5f7fa;
      border-color: #e4e7ed;
    }

    .floating-label {
      color: #999;
    }

    :deep(.el-input__wrapper) {
      cursor: not-allowed;
      
      .el-input__inner {
        color: #999;
        cursor: not-allowed;
      }
    }
  }

  .floating-label {
    position: absolute;
    left: 12px;
    top: 55%;
    transform: translateY(-50%);
    font-size: 16px;
    color: #999;
    transition: all 0.3s ease;
    pointer-events: none;
    z-index: 100;

    &.is-focused {
      color: #d4d2d2;
      top: 5px;
      transform: scale(0.75);
      line-height: 1;
      transform-origin: left top;
      margin-bottom: 5px;
    }

    .required {
      color: #f56c6c;
      margin-left: 4px;
    }
  }

  .error-message {
    position: absolute;
    left: 12px;
    bottom: -20px;
    font-size: 12px;
    color: #f56c6c;
  }

  :deep(.custom-input) {
    border: none;

    .el-input__wrapper {
      box-shadow: none;
      background-color: transparent;
      padding: 24px 0 8px;
    }

    .el-input__inner {
      border: none;
      outline: none;
      background-color: transparent;
      height: 24px;
      line-height: 24px;
      padding: 0 0 4px;
      font-size: 16px;
      color: #333;

      &:focus {
        outline: none;
      }
    }
  }
}
</style>
