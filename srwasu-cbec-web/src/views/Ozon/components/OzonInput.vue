<template>
  <div class="wrapper" :class="[customClass, { disabled: disabled }]">
    <div
      class="content"
      :class="{
        'is-active': isActive,
        'is-error': formItem?.validateState === 'error',
        'has-content': hasContent,
        'disabled': disabled
      }"
      :style="{ width: props.width, ...$attrs.style }"
      v-bind="containerAttrs"
    >
      <div v-if="$slots.prefixIcon || prefixIcon" class="prefix-icon">
        <slot name="prefixIcon">
          <i :class="prefixIcon"></i>
        </slot>
      </div>

      <div class="box-body" @click.stop="activateInput" tabindex="-1" @focusout="onBlur">
        <div v-show="!isActive && !hasContent" class="normal-label cursor-text" :for="props.id">
          {{ placeholder }}
        </div>

        <div v-show="isActive || hasContent" class="main">
          <div class="active-label" :for="props.id" v-if="isShowFloatLabel"
          ><span class="label">{{ placeholder }}</span></div
          >
          <input
            v-if="!props.multiline"
            v-bind="inputProps"
            :value="inputDisplayValue"
            :type="type"
            @input="onInput"
            @focus="onFocus"
            @keydown="onKeyDown"
            ref="inputRef"
            class="value-box"
          />
          <textarea
            v-else
            v-bind="inputProps"
            :value="inputDisplayValue"
            @input="onInput"
            @focus="onFocus"
            @keydown="onKeyDown"
            ref="inputRef"
            class="value-box"
          ></textarea>
        </div>
      </div>

      <div v-if="$slots.suffixIcon || suffixIcon" class="suffix-icon">
        <slot name="suffixIcon">
          <i :class="suffixIcon"></i>
        </slot>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { defineProps, defineEmits, ref, nextTick, computed, useAttrs, watchEffect } from 'vue'
import { useFormItem } from 'element-plus'

defineOptions({ name: 'OzonInput' })

const { formItem } = useFormItem()

const props = defineProps({
  modelValue: {
    type: [String, Number],
    default: ''
  },
  type: {
    type: String,
    default: 'text'
  },
  placeholder: {
    type: String,
    default: ''
  },
  id: {
    type: String,
    default: ''
  },
  width: {
    type: String,
    default: 'auto'
  },
  disabled: {
    type: Boolean,
    default: false
  },
  readonly: {
    type: Boolean,
    default: false
  },
  multiline: {
    type: Boolean,
    default: false
  },
  prefixIcon: {
    type: String,
    default: ''
  },
  suffixIcon: {
    type: String,
    default: ''
  },
  isShowFloatLabel: {
    type: Boolean,
    default: true
  },
  isShowPlaceholderInput: {
    type: Boolean,
    default: false
  },
  min: {
    type: Number,
    default: -Infinity
  },
  max: {
    type: Number,
    default: Infinity
  }
})

const attrs = useAttrs()

const emit = defineEmits(['update:modelValue', 'focus', 'blur', 'keydown', 'keyup', 'input'])

const isActive = ref(false)
const inputRef = ref<HTMLInputElement | HTMLTextAreaElement | null>(null)

const inputProps = computed(() => ({
  id: props.id,
  type: props.type,
  placeholder: props.isShowPlaceholderInput ? props.placeholder : null,
  disabled: props.disabled,
  readonly: props.readonly,
  min: props.type === 'number' ? props.min : undefined,
  max: props.type === 'number' ? props.max : undefined,
  ...attrs,
}));

const inputDisplayValue = computed(() => {
  return props.modelValue !== null && props.modelValue !== undefined ? String(props.modelValue) : ''
})

const hasContent = computed(() => {
  return props.modelValue !== null && props.modelValue !== undefined && props.modelValue !== ''
})

function onInput(event: Event) {
  const inputVal = (event.target as HTMLInputElement | HTMLTextAreaElement).value;
  let value: string | number | null = inputVal;

  if (props.type === 'number') {
    value = inputVal === '' ? props.min : Number(inputVal);
    if (value !== null && (value < props.min || value > props.max)) {
      value = Math.min(Math.max(value, props.min), props.max);
      if (inputRef.value) {
        inputRef.value.value = String(value);
      }
    }
  }

  emit('update:modelValue', value);
  emit('input', event);

  // 确保 formItem 存在后再调用 validate
  if (formItem && typeof formItem.validate === 'function') {
    formItem.validate('change').catch(() => {})
  }
}

function activateInput() {
  if (props.disabled || props.readonly || isActive.value) return;
  isActive.value = true;
  nextTick(() => {
    inputRef.value?.focus();
    // 检查输入框类型，如果不是 number 类型，则设置光标位置
    if (inputRef.value && props.type !== 'number') {
      const length = inputRef.value.value.length;
      inputRef.value.setSelectionRange(length, length);
    }
  });
}

function onBlur(event: FocusEvent) {
  const boxBody = event.currentTarget as HTMLElement;
  const relatedTarget = event.relatedTarget as HTMLElement | null;

  // 如果 relatedTarget 不在 box-body 内，说明焦点移出了 box-body
  if (!boxBody.contains(relatedTarget)) {
    isActive.value = false;
    emit('blur', event);

    if (formItem && typeof formItem.validate === 'function') {
      formItem.validate('blur').catch(() => {});
    }
  }
}

function onFocus(event: FocusEvent) {
  isActive.value = true
  emit('focus', event)
}

function onKeyDown(event: KeyboardEvent) {
  emit('keydown', event)
  // 支持按下 Enter 键提交表单
  if (event.key === 'Enter' && formItem && typeof formItem.validate === 'function') {
    formItem.validate('submit').catch(() => {})
  }
}

const customClass = computed(() => {
  return attrs.class || ''
})

const containerAttrs = computed(() => {
  const { class: _, style: __, ...rest } = attrs
  return rest
})

// 监听 modelValue 的变化，确保 isActive 状态同步
watchEffect(() => {
  if (props.modelValue === '' || props.modelValue === null || props.modelValue === undefined) {
    if (!isActive.value) {
      isActive.value = false
    }
  }
})
</script>

<style scoped>
@import url('@/views/Ozon/components/ozonBox.scss');

.wrapper,
.content,
.main,
.active-label,
input,
textarea {
  font-family: 'Microsoft YaHei', sans-serif;
}
</style>
