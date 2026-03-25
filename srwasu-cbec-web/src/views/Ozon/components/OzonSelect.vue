<template>
  <div class="wrapper" :class="[customClass, { disabled: disabled }]">
    <div
      class="content"
      :class="{
        'is-active': isDropdownOpen,
        'is-error': formItem?.validateState === 'error',
        'has-contend': hasSelection,
        'disabled': disabled,
      }"
      :style="{ width: props.width, ...$attrs.style }"
      v-bind="containerAttrs"
    >
      <!-- 前缀图标插槽 -->
      <div v-if="$slots.prefixIcon || prefixIcon" class="prefix-icon">
        <slot name="prefixIcon">
          <i :class="prefixIcon"></i>
        </slot>
      </div>

      <!-- 下拉框主体 -->
      <div class="box-body cursor-pointer" @click.stop="toggleDropdown">
        <div v-show="!isDropdownOpen && !hasSelection" class="normal-label" :for="props.id">
          {{ placeholder }}
        </div>

        <div v-show="isDropdownOpen || hasSelection" class="main">
          <div class="active-label" :for="props.id" v-if="isShowFloatLabel">
            <span class="label">{{ placeholder }}</span>
          </div>
          <div class="value-box">
            {{ selectedOption?.label || '  ' }}
          </div>

          <!-- 下拉框选项 -->
          <div v-if="isDropdownOpen" class="dropdown-options" ref="dropdownRef">
            <div
              v-for="(option) in processedOptions"
              :key="option.id"
              class="dropdown-option"
              :class="{ 'is-selected': selectedOption?.id === option.id }"
              @mousedown="selectOption(option)"
            >
              <!-- 选项内容插槽 -->
              <slot name="option" :option="option" :isSelected="selectedOption?.id === option.id">
                <!-- 默认的选项内容 -->
                <span class="option-label">{{ option.label }}</span>
                <ElIcon v-if="selectedOption?.id === option.id" class="check-icon">
                  <Select />
                </ElIcon>
              </slot>
            </div>
          </div>
        </div>
      </div>

      <!-- 后缀图标插槽 -->
      <div v-if="$slots.suffixIcon || suffixIcon" class="suffix-icon">
        <slot name="suffixIcon">
          <i :class="suffixIcon"></i>
        </slot>
      </div>

      <!-- 下拉箭头 -->
      <div class="suffix-icon">
        <ElIcon v-show="isDropdownOpen" @click.stop="toggleDropdown" class="cursor-pointer">
          <ArrowUpBold />
        </ElIcon>
        <ElIcon v-show="!isDropdownOpen" @click.stop="toggleDropdown" class="cursor-pointer">
          <ArrowDownBold />
        </ElIcon>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import {
  defineProps,
  defineEmits,
  ref,
  computed,
  useAttrs,
  onMounted,
  onUnmounted,
  watch,
} from "vue";
import { useFormItem } from "element-plus";

defineOptions({ name: "OzonSelect" });

const { formItem } = useFormItem();

const props = defineProps({
  modelValue: {
    type: [String, Number],
    default: "",
  },
  options: {
    type: Array as () => Array<Option | string>,
    required: true,
  },
  id: {
    type: String,
    default: "",
  },
  width: {
    type: String,
    default: "auto",
  },
  disabled: {
    type: Boolean,
    default: false,
  },
  placeholder: {
    type: String,
    default: "",
  },
  prefixIcon: {
    type: String,
    default: "",
  },
  suffixIcon: {
    type: String,
    default: "",
  },
  isShowFloatLabel: {
    type: Boolean,
    default: true,
  },
  labelField: {
    type: String,
    default: 'label', // 默认使用 label 字段
  },
  valueField: {
    type: String,
    default: 'value', // 默认使用 value 字段
  },
  returnValueField: {
    type: String,
    default: 'value', // 默认返回 value 字段
  },
  externalMatchField: {
    type: String,
    default: 'label', // 默认使用 label 字段进行传入值时的匹配
  },
  isReturnOption:{
    type: Boolean,
    default: false,
  }
});

const attrs = useAttrs();

const emit = defineEmits([
  "update:modelValue",
  "change",
]);

import {ArrowDownBold, ArrowUpBold} from '@element-plus/icons-vue';

const isDropdownOpen = ref(false);
const dropdownRef = ref<HTMLElement | null>(null);
const selectedOption = ref<Option>(null);
const isInternalChange = ref(false);

type Option = { [key: string]: any };

const processedOptions = computed(() => {
  return props.options?.map((option, index) => {
    if (typeof option === 'string') {
      return { label: option, value: option, id: index.toString() };
    }
    // 动态提取 label 和 value
    const label = option[props.labelField] || 'Unknown Label';
    const value = option[props.valueField] || option[props.labelField] || 'Unknown Value';
    const id = option.id || index.toString();
    return { label, value, id, ...option };
  });
});

onMounted(() => {
  document.addEventListener('click', handleClickOutside);
});

// 监听 modelValue 的变化
watch(() => props.modelValue, (newValue) => {
  if (isInternalChange.value) {
    // 如果是内部变化，重置标志位并跳过逻辑
    isInternalChange.value = false;
    return;
  }

  if (newValue !== null && newValue !== undefined && newValue !== '') {
    let initialSelectedOption: Option | undefined;

    // 情况 1：传入的是值（如 value 或 label）
    if (typeof newValue === 'string' || typeof newValue === 'number') {
      initialSelectedOption = processedOptions.value?.find(
        option => option[props.externalMatchField] === newValue
      );
    }
    // 情况 2：传入的是整个选项对象
    else if (typeof newValue === 'object') {
      initialSelectedOption = processedOptions.value?.find(
        option => option[props.externalMatchField] === newValue[props.externalMatchField]
      );
    }

    if (initialSelectedOption) {
      selectedOption.value = initialSelectedOption;
    } else {
      if(typeof newValue === 'object'){
        processedOptions.value.push(newValue);
        selectedOption.value = newValue;
      }else {
        // 如果选项不存在，则添加一项
        const newOption = {
          label: newValue[props.labelField] || newValue.toString(),
          value: newValue[props.valueField] || newValue,
          id: newValue.id || newValue.toString(),
        };

        processedOptions.value.push(newOption);
        selectedOption.value = newOption;
      }

    }
  } else {
    selectedOption.value = null;
  }
}, { immediate: true });

const hasSelection = computed(() => {
  return props.modelValue !== null && props.modelValue !== undefined && props.modelValue !== '';
});

function toggleDropdown() {
  if (props.disabled) return;
  isDropdownOpen.value = !isDropdownOpen.value;
}

function selectOption(option: Option) {
  selectedOption.value = option;
  const submittedValue = props.isReturnOption ? option : option[props.returnValueField] || option.value;
  isInternalChange.value = true;
  emit("update:modelValue", submittedValue);
  emit("change", submittedValue);
  isDropdownOpen.value = false;

  if (formItem && typeof formItem.validate === 'function') {
    formItem.validate('change').catch(() => {});
  }
}

// 监听全局点击事件
function handleClickOutside(event: MouseEvent) {
  if (dropdownRef.value && !dropdownRef.value.contains(event.target as Node)) {
    isDropdownOpen.value = false;
  }
}

// 移除全局点击事件监听器
onUnmounted(() => {
  document.removeEventListener('click', handleClickOutside);
});

const customClass = computed(() => {
  return attrs.class || '';
});

const containerAttrs = computed(() => {
  const { class: _, style: __, ...rest } = attrs;
  return rest;
});
</script>

<style scoped>
@import url('@/views/Ozon/components/ozonBox.scss');

.wrapper,
.content,
.main,
.active-label,
.dropdown-options,
.dropdown-option {
  font-family: "Microsoft YaHei", sans-serif;
}
</style>
