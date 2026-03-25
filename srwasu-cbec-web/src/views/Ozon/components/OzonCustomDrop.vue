<template>
  <div class="floating-input" :class="{ 'error-state': showError }" @click="handleInputClick">
    <span class="floating-label" :class="{ 'is-focused': isFocused || modelValue }">
      {{ label }}<span v-if="required" class="required">*</span>
    </span>
    <el-select
      :model-value="modelValue"
      clearable
      class="custom-input"
      :disabled="disabled"
      @update:model-value="handleInput"
      @focus="handleFocus"
      @blur="handleValidate"
      popper-class="custom-select-dropdown"
      placeholder=" "
    >
      <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
    </el-select>
    <div class="error-message" v-if="showError">{{ errorMessage }}</div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

interface Option {
  label: string
  value: string | number
}

interface Props {
  label: string
  required?: boolean
  errorMessage?: string
  modelValue: string | number
  options: Option[]
  disabled?: boolean
}

const props = withDefaults(defineProps<Props>(), {
  required: false,
  errorMessage: '请选择内容',
  options: () => [],
  disabled: false
})

const emit = defineEmits(['update:modelValue', 'change', 'getSelected'])

const isFocused = ref(false)
const showError = ref(false)

const handleInputClick = (e: MouseEvent) => {
  const target = e.currentTarget as HTMLElement
  const input = target.querySelector('.el-select') as HTMLElement
  if (input) {
    input.click()
  }
}

const handleInput = (value: string | number) => {
  const selectedOption = props.options.find(item => item.value === value)
  emit('update:modelValue', value)
  emit('change', value)
  emit('getSelected', selectedOption)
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

  .floating-label {
    position: absolute;
    left: 12px;
    top: 50%;
    transform: translateY(-50%);
    font-size: 16px;
    color: #999;
    transition: all 0.3s ease;
    pointer-events: none;
    z-index: 100;

    &.is-focused {
      top: 5px;
      transform: scale(0.75);
      transform-origin: left top;
      color: #d4d2d2;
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
    width: 100%;

    .el-input__wrapper {
      box-shadow: none !important;
      background-color: transparent;
      padding: 20px 0 0;
      border: none;

      &.is-focus {
        box-shadow: none !important;
      }

      .el-select__placeholder {
        display: none;
      }
    }

    .el-input__inner {
      border: none;
      outline: none;
      background-color: transparent;
      height: 24px;
      line-height: 24px;
      padding: 0;
      font-size: 16px;
      color: #333;

      &:focus {
        outline: none;
      }
    }

    .el-select__caret {
      color: #999;
      font-size: 16px;
      transition: transform 0.3s;
    }

    &.is-focus {
      .el-select__caret {
        transform: rotate(180deg);
      }
    }

    &.is-disabled {
      .el-input__wrapper {
        cursor: not-allowed;
        background-color: #f5f7fa;
      }
      
      .el-input__inner {
        color: #999;
        cursor: not-allowed;
      }
      
      .el-select__caret {
        cursor: not-allowed;
      }
    }
  }
}

:deep(.el-select__popper) {
  .el-select-dropdown__wrap {
    box-shadow: none !important;
  }
}
</style>

<style lang="less">
.custom-select-dropdown {
  border: none;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  margin-top: 4px !important;

  .el-select-dropdown__item {
    height: 40px;
    line-height: 40px;
    padding: 0 16px;
    font-size: 14px;
    color: #333;

    &.selected {
      color: #2f9bf9;
      font-weight: normal;
      background-color: #f0f7ff;
    }

    &:hover {
      background-color: #f5f7fa;
    }
  }
}
</style>
