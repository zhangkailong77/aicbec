<template>
  <div class="ozon-date-picker" :class="{ 'is-active': dateValue || focused }" @click="handleContainerClick">
    <span class="select-label" :class="{ 'is-active': dateValue || focused }">
      {{ label }}<span v-if="required" class="required">*</span>
    </span>
    <el-date-picker
      ref="datePicker"
      v-model="dateValue"
      type="date"
      :placeholder="' '"
      :disabled="disabled"
      :clearable="clearable"
      :format="format"
      :value-format="valueFormat"
      class="custom-date-picker"
      @focus="handleFocus"
      @blur="handleBlur"
      @change="handleChange"
    >
      <template #suffix>
        <el-icon>
          <Calendar />
        </el-icon>
      </template>
    </el-date-picker>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { Calendar } from '@element-plus/icons-vue'

const props = defineProps({
  modelValue: {
    type: [String, Number, Date],
    default: ''
  },
  label: {
    type: String,
    default: ''
  },
  required: {
    type: Boolean,
    default: false
  },
  disabled: {
    type: Boolean,
    default: false
  },
  clearable: {
    type: Boolean,
    default: true
  },
  format: {
    type: String,
    default: 'YYYY-MM-DD'
  },
  valueFormat: {
    type: String,
    default: 'YYYY-MM-DD'
  }
})

const emit = defineEmits(['update:modelValue', 'change'])

const dateValue = ref(props.modelValue)
const focused = ref(false)

watch(() => props.modelValue, (newVal) => {
  dateValue.value = newVal
})

watch(dateValue, (newVal) => {
  emit('update:modelValue', newVal)
})

const handleFocus = () => {
  focused.value = true
}

const handleBlur = () => {
  focused.value = false
}

const handleChange = (val: any) => {
  emit('change', val)
}

const datePicker = ref()
const handleContainerClick = () => {
  datePicker.value?.focus()
}
</script>

<style scoped lang="less">
.ozon-date-picker {
  box-sizing: border-box;
  position: relative;
  width: 100%;
  height: 100%;
  background-color: #f5f7fa;
  border: 1px solid #dcdfe6;
  border-radius: 8px;
  padding: 0 12px;
  box-shadow: none !important;
  transition: all 0.3s;
  cursor: pointer;

  &:hover {
    border-color: #005bff;
  }

  &.is-active {
    background-color: #fff;
    border-color: #005bff;
    box-shadow: 0 0 0 1px #005bff !important;

    .select-label {
      background-color: #fff;
    }
  }

  :deep(.el-input__wrapper) {
    width: 100%;
    height: 100%;
    box-shadow: none !important;
    border: none;
    background-color: transparent !important;
    padding: 20px 30px 4px 0 !important;
  }

  :deep(.el-input__inner) {
    font-size: 14px;
    color: #333;
    height: 100%;
    line-height: normal;
    padding: 0;
  }

  :deep(.el-input__prefix) {
    display: none;
  }

  :deep(.el-input__suffix) {
    right: 8px;
    color: #999;
    font-size: 16px;
    height: 100%;
    display: flex;
    align-items: center;
  }

  .select-label {
    position: absolute;
    left: 12px;
    top: 50%;
    transform: translateY(-50%);
    font-size: 16px;
    color: #606266;
    transition: all 0.3s;
    transform-origin: left top;
    pointer-events: none;
    padding: 0 4px;
    background-color: transparent;
    z-index: 1;

    &.is-active {
      top: 8px;
      transform: scale(0.85);
      color: #005bff;
      background-color: #fff;
    }

    .required {
      color: #f56c6c;
      margin-left: 4px;
    }
  }
}
</style>