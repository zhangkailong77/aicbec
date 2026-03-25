<template>
  <div class="floating-input" :class="{ 'error-state': showError }" @click="handleInputClick">
    <span class="floating-label" :class="{ 'is-focused': isFocused || innerValue.length > 0 }">
      {{ label }}<span v-if="required" class="required">*</span>
    </span>
    <el-cascader
v-model="innerValue" :options="options" :props="{
      expandTrigger: 'hover',
      checkStrictly: false,
      emitPath: true,
      value: 'value',
      label: 'label',
      children: 'children'
    }" clearable class="custom-input" @change="handleChange" @focus="handleFocus" @blur="handleValidate"
      placeholder=" " ref="cascaderRef" :show-all-levels="true" :disabled="disabled"
      popper-class="custom-cascader-dropdown" :popper-options="{
        modifiers: [
          {
            name: 'computeStyles',
            options: {
              adaptive: true,
              gpuAcceleration: true
            }
          }
        ]
      }" />
    <div class="error-message" v-if="showError" role="alert">{{ errorMessage }}</div>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'

interface Props {
  label: string
  required?: boolean
  errorMessage?: string
  modelValue: string | number
  options: any[]
  disabled?: boolean
}

const props = withDefaults(defineProps<Props>(), {
  required: false,
  errorMessage: '请选择内容',
  options: () => [],
  disabled: false
})

const emit = defineEmits(['update:modelValue', 'change', 'get-selected'])

const isFocused = ref(false)
const showError = ref(false)
const innerValue = ref<any[]>([])
const cascaderRef = ref()
// 递归查找完整路径
const findFullPath = (options: any[], targetValue: any): any[] | null => {
  for (const option of options) {
    if (option.value === Number(targetValue)) {  // 转换为数字进行比较
      return [option] // 找到目标节点
    }
    if (option.children) {
      const childPath = findFullPath(option.children, targetValue)
      if (childPath) {
        return [option, ...childPath] // 拼接父节点和子节点路径
      }
    }
  }
  return null
}
// 监听外部值变化
watch(() => props.modelValue, (newVal) => {
  if (!newVal) {
    innerValue.value = []
  } else {

    // 获取完整路径
    const fullPath = findFullPath(props.options, newVal)
    if (fullPath) {
      // 设置级联选择器的值为完整路径的 value 数组
      innerValue.value = fullPath.map(node => node.value)

      // 触发选中事件，确保父组件能获取到完整的节点数据
      const lastNode = fullPath[fullPath.length - 1]
      emit('get-selected', {
        value: lastNode.value,
        label: lastNode.label,
        property: lastNode.property,
        variantProperty: lastNode.variantProperty,
        path: innerValue.value
      })
    } else {
      innerValue.value = []
    }
  }
}, {
  immediate: true,
  deep: true  // 添加深度监听
})

// 监听 options 变化，当 options 加载完成后重新设置值
watch(() => props.options, () => {
  if (props.modelValue && props.options.length > 0) {
    const fullPath = findFullPath(props.options, props.modelValue)
    if (fullPath) {
      innerValue.value = fullPath.map(node => node.value)
    }
  }
}, {
  immediate: true,
  deep: true
})

// 处理级联选择器的变化
const handleChange = (value: any[]) => {
  if (!value || value.length === 0) {
    emit('update:modelValue', '')
    emit('change', '')
    emit('get-selected', null)
    showError.value = props.required
    return
  }

  const selectedNode = cascaderRef.value?.getCheckedNodes()[0]
  if (selectedNode) {
    // 发送最后一个值和完整的节点数据
    const finalValue = value[value.length - 1]
    emit('update:modelValue', finalValue)
    emit('change', finalValue)
    emit('get-selected', {
      value: selectedNode.value,
      label: selectedNode.label,
      property: selectedNode.data?.property,
      variantProperty: selectedNode.data?.variantProperty,
      path: value
    })
    showError.value = false
  }
}

const handleFocus = () => {
  isFocused.value = true
  showError.value = false
}

const handleValidate = () => {
  isFocused.value = false
  if (props.required && !innerValue.value) {
    showError.value = true
  }
}

const handleInputClick = (e: MouseEvent) => {
  if (!props.disabled) {
    // 直接设置焦点状态
    isFocused.value = true
  }
}
</script>

<style scoped lang="less">
.floating-input {
  box-sizing: border-box;
  width: 100%;
  position: relative;
  background-color: #eff2f6;
  border-radius: 8px;
  padding: 0 12px;
  border: 2px solid transparent;
  transition: all 0.3s ease;
  cursor: pointer;

  &:hover {
    background-color: #fff;
    border-color: #bbcad7;
  }

  &:focus-within {
    background-color: #fff;
    border-color: #2f9bf9;
  }

  &.error-state {
    background-color: #ffefec !important;
    border-color: #ffccc3 !important;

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
    z-index: 1;

    &.is-focused {
      top: 5px;
      transform: scale(0.75) translateY(0);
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

  :deep(.el-cascader) {
    width: 100%;

    .el-input {
      background: transparent;
      position: relative;
      z-index: 1;
    }

    .el-input__wrapper {
      box-shadow: none !important;
      background-color: transparent;
      padding: 20px 0 8px;
      position: relative;
      z-index: 1;
    }

    .el-input__inner {
      height: 24px;
      line-height: 24px;
      padding: 0;
      font-size: 16px;
      color: #333;
      background: transparent;
      position: relative;
      z-index: 1;
    }

    .el-input,
    .el-input__wrapper,
    .el-input__inner {
      cursor: pointer;
      width: 100%;
      height: 100%;
    }
  }
}

:deep(.el-cascader__dropdown) {
  border: none;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  margin-top: 4px;
  position: absolute;
  z-index: 2000;

  .el-cascader-panel {
    border-radius: 8px;
  }

  .el-cascader-menu {
    border: none;
    border-right: 1px solid #ebeef5;

    &:last-child {
      border-right: none;
    }

    .el-scrollbar__view {
      height: auto !important;
    }
  }

  .el-cascader-node {
    padding: 8px 20px;
    outline: none;

    &:focus {
      outline: none;
    }

    &.is-active {
      color: #2f9bf9;
      font-weight: normal;
      background-color: #f0f7ff;
    }

    &:hover {
      background-color: #f5f7fa;
    }

    &[aria-hidden="true"] {
      display: none;
    }
  }
}
</style>

<style lang="less">
.custom-cascader-dropdown {
  border: none !important;
  border-radius: 8px !important;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1) !important;
  margin-top: 4px !important;

  .el-cascader-panel {
    border-radius: 8px;
  }

  .el-cascader-menu {
    border: none;
    border-right: 1px solid #ebeef5;
    min-width: 200px;
    height: auto;
    max-height: 220px;

    &:last-child {
      border-right: none;
    }
  }

  .el-cascader-node {
    padding: 8px 20px;

    &.is-active {
      color: #2f9bf9;
      font-weight: normal;
      background-color: #f0f7ff;
    }

    &:hover {
      background-color: #f5f7fa;
    }

    .el-cascader-node__label {
      padding-left: 0;
    }
  }
}
</style>
