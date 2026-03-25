<template>
  <div class="ozon-select-with-search">
    <OzonInput
      v-model="inputValue"
      :placeholder="placeholder"
      :is-show-float-label="isShowFloatLabel"
      @input="handleInput"
      @focus="handleFocus"
      @blur="handleBlur"
      :disabled="disabled"
      :class="{ 'is-error': formItem?.validateState === 'error', disabled: disabled }"
    >
      <template #suffixIcon>
        <span class="loading-indicator" v-show="isLoading"></span>
        <ElIcon v-show="shouldShowDropdown && !isLoading"><ArrowUpBold /></ElIcon>
        <ElIcon v-show="!shouldShowDropdown && !isLoading"><ArrowDownBold /></ElIcon>
      </template>
    </OzonInput>
    <!-- 下拉选择框 -->
    <div v-show="shouldShowDropdown" class="dropdown-options">
      <div
        v-for="option in filteredOptions"
        :key="option.id"
        class="dropdown-option"
        :class="{ 'is-selected': isOptionSelected(option) }"
        @mousedown.prevent
        @click.stop="handleSelect(option)"
      >
      <slot name="option" :option="option" :isSelected="isOptionSelected(option)">
        {{ option.label }}
        <ElIcon class="check-icon" v-if="isOptionSelected(option)">
          <Select />
        </ElIcon>
      </slot>
    </div>
    <div v-if="!isLoading && filteredOptions.length === 0" class="no-options">
      No options found
    </div>
  </div>
  </div>
</template>

<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import OzonInput from './OzonInput.vue'
import { ArrowDownBold, ArrowUpBold, Select } from '@element-plus/icons-vue'
import { debounce } from 'lodash-es'
import { useFormItem } from 'element-plus'

const { formItem } = useFormItem()
const props = defineProps({
  placeholder: {
    type: String,
    default: ''
  },
  options: {
    type: Array as () => Array<Option | string>,
    required: false,
  },
  asyncOptions: {
    type: Function,
    default: null
  },
  allowCustomValue: {
    type: Boolean,
    default: false
  },
  debounceTime: {
    type: Number,
    default: 300
  },
  minQueryLength: {
    type: Number,
    default: 1
  },
  modelValue: {
    type: [String, Number, Object],
    default: null
  },
  disabled: {
    type: Boolean,
    default: false
  },
  labelField: {
    type: String,
    default: 'label'
  },
  returnValueField: {
    type: String,
    default: 'label'
  },
  enableDynamicSearch: {
    type: Boolean,
    default: false
  },
  isShowFloatLabel: {
    type: Boolean,
    default: true,
  },
  isAutoClearSearchKeyword: {
    type: Boolean,
    default: false, //是否在聚焦时清除搜索关键词
  },
  isFixedOption: {
    type: Boolean,
    default: false, //是否在选项中没有匹配当前选项时仍然保留
  },
  externalMatchField: {
    type: String,
    default: 'label', // 默认使用 label 字段进行传入值时的匹配
  },
})

defineOptions({ name: 'OzonSelectWithSearch' })
type Option = { [key: string | number]: any };

const emit = defineEmits(['update:modelValue', 'select', 'focus'])

const inputValue = ref('')
const lastInputValue = ref('')
const isDropdownOpen = ref(false)
const isLoading = ref(false)
const selectedOption = ref<Option | null>(null)
const optionCache = new Map<string, Array<{ label: string; id: string | number }>>()
const isInternalChange = ref(false)

const normalizedOptions = computed(() => {
  return (props.options || []).map((option, index) => {
    if (typeof option === 'string') {
      return {
        label: option,
        id: index
      };
    } else {
      return option;
    }
  });
});
const staticOptions = ref<Array<Option>>(normalizedOptions.value || []);
const dynamicOptions = ref<Array<Option>>([]);

// 重新组合动态选项
const normalizeDynamicOptions = (
  options: Array<Option | string>
) => {
  return options.map((option, index) => {
    if (typeof option === 'string') {
      return {
        label: option,
        id: index
      }
    } else {
      return {
        label: option[props.labelField],
        id: option.id || index,
        ...option
      }
    }
  })
}

// 加载动态选项
const debouncedLoadOptions = debounce(async (value: string) => {
  if (props.asyncOptions && value.trim().length >= props.minQueryLength) {
    if (optionCache.has(value)) {
      dynamicOptions.value = optionCache.get(value)!
      isLoading.value = false
    } else {
      isLoading.value = true
      try {
        const options = await props.asyncOptions(value)
        dynamicOptions.value = normalizeDynamicOptions(options)
        optionCache.set(value, dynamicOptions.value)
      } catch (error) {
        console.error('Failed to load options:', error)
      } finally {
        isLoading.value = false
      }
    }
  } else {
    dynamicOptions.value = []
  }
}, props.debounceTime)

/**
 * 处理外部传入的 modelValue 变化
 */
async function handleExternalModelValueChange(newValue: any) {
  if (newValue === null || newValue === undefined || !newValue.toString().trim()) {
    selectedOption.value = null;
    inputValue.value = '';
    return;
  }
  // 查找是否已经有匹配的选项
  const allOptions = [...staticOptions.value, ...dynamicOptions.value];
  let matchedOption = findMatchedOption(newValue, allOptions);

  // 如果没有找到匹配的选项，并且存在动态选项函数，则执行动态搜索
  if (!matchedOption && props.asyncOptions) {
    try {
      isLoading.value = true;
      const options = await props.asyncOptions(newValue.toString());
      dynamicOptions.value = normalizeDynamicOptions(options);

      matchedOption = findMatchedOption(newValue, dynamicOptions.value);
      console.log(newValue)
    } catch (error) {
      console.error('Failed to load options:', error);
    } finally {
      isLoading.value = false;
    }
  }

  if (matchedOption) {
    selectedOption.value = matchedOption;
    inputValue.value = matchedOption[props.labelField];
  } else {
    // 如果没有找到匹配的选项，新增一个静态项目
    const newOption = {
      id: 'default',
      label: newValue.toString(),
    };

    // 将新选项添加到静态选项中
    staticOptions.value.push(newOption);

    // 更新 selectedOption 和 inputValue
    selectedOption.value = newOption;
    inputValue.value = newOption.label;

    // 触发更新事件
    isInternalChange.value = true;
    emit('update:modelValue', newOption[props.returnValueField] || newOption.label || newOption.id);
    emit('select', newOption);
  }
}

/**
 * 查找匹配的选项
 */
function findMatchedOption(value: any, options: Option[]): Option | undefined {
  if (typeof value === 'object') {
    // 如果传入的是选项对象，则尝试匹配 labelField 或 id
    return options.find(
      (option) =>
        option[props.externalMatchField] === value[props.externalMatchField]
    );
  } else {
    // 如果传入的是值，则尝试匹配 labelField 或 id
    return options.find(
      (option) =>
        option[props.externalMatchField] === value
    );
  }
}

// onMounted(async () => {
//   await handleExternalModelValueChange(props.modelValue);
// });

const filteredOptions = computed(() => {
  // 如果未开启动态搜索，则只对静态选项过滤
  if (!props.enableDynamicSearch) {
    const filteredStaticOptions = (staticOptions.value || []).filter((option) =>
      option.label?.toLowerCase().includes(inputValue.value?.toLowerCase())
    );
    return [...filteredStaticOptions, ...(dynamicOptions.value || [])];
  }

  const allOptions = [...(staticOptions.value || []), ...(dynamicOptions.value || [])];
  if (allOptions.length > 0) {
    const uniqueOptions = Array.from(
      new Map(allOptions.map((option) => [option.id, option])).values()
    );
    return uniqueOptions.filter((option) =>
      option.label?.toLowerCase().includes(inputValue.value?.toLowerCase())
    );
  }
  return [];
});

const shouldShowDropdown = computed(() => {
  return (
    isDropdownOpen.value &&
    filteredOptions.value.length > 0 &&
    !(filteredOptions.value.length === 1 && isOptionSelected(filteredOptions.value[0]))
  )
})

function isOptionSelected(option: Option) {
  return selectedOption.value?.id === option.id;
}

function handleInput() {
  console.log(inputValue.value)
  if (!props.isFixedOption){
    selectedOption.value = null;
  }

  if (inputValue.value.trim().length >= props.minQueryLength) {
    isDropdownOpen.value = true;
    debouncedLoadOptions(inputValue.value);
  } else {
    isDropdownOpen.value = false;
    dynamicOptions.value = [];
  }

  if (formItem && typeof formItem.validate === 'function') {
    formItem.validate('input').catch(() => {});
  }
}

function handleBlur() {
  isDropdownOpen.value = false;

  if (props.allowCustomValue && inputValue.value) {
    selectedOption.value = { label: inputValue.value, id: inputValue.value };
    isInternalChange.value = true;
    emit('update:modelValue', inputValue.value);
    emit('select', selectedOption.value);
  } else if (!props.isAutoClearSearchKeyword) {
    if (!lastInputValue.value || lastInputValue.value !== inputValue.value || !selectedOption.value) {
      const matchedOption = filteredOptions.value.find((option) => option.label === inputValue.value);
      if (matchedOption) {
        selectedOption.value = matchedOption;
        const submittedValue = matchedOption[props.returnValueField] || matchedOption.label || matchedOption.id;
        isInternalChange.value = true;
        emit('update:modelValue', submittedValue);
      } else {
        inputValue.value = '';
        selectedOption.value = null;
        isInternalChange.value = true;
        emit('update:modelValue', null);
      }
    }
  } else {
    inputValue.value = selectedOption.value?.label || '';
  }

  setTimeout(() => {
    if (formItem && typeof formItem.validate === 'function') {
      formItem.validate('blur').catch(() => {});
    }
  }, 200);
}

function handleFocus() {
  clearCache();
  emit('focus');
  if (props.isAutoClearSearchKeyword) {
    inputValue.value = '';
  }
  if (inputValue.value?.trim().length >= props.minQueryLength && !props.asyncOptions) {
    isDropdownOpen.value = true;
  }
}

function handleSelect(option: Option) {
  console.log(option)
  inputValue.value = option.label;
  selectedOption.value = option;
  isDropdownOpen.value = false;
  const submittedValue = option[props.returnValueField] || option.label || option.id;

  lastInputValue.value = inputValue.value;

  isInternalChange.value = true;
  emit('update:modelValue', submittedValue);
  emit('select', option);

  if (formItem && typeof formItem.validate === 'function') {
    formItem.validate('change').catch(() => {});
  }

  dynamicOptions.value = [];
}

function clearCache() {
  optionCache.clear();
}

watch(
  () => props.modelValue,
  async (newValue) => {
    if (isInternalChange.value) {
      // 如果是内部变化，重置标志位并跳过逻辑
      isInternalChange.value = false;
      return;
    }
    console.log(isInternalChange.value)
    // 外部变化时执行逻辑
    await handleExternalModelValueChange(newValue);
  },
  { immediate: true }
)

onUnmounted(() => {
  clearCache();
})
</script>

<style scoped>
@import url('@/views/Ozon/components/ozonBox.scss');

/*下拉框样式*/
.dropdown-options {
  position: absolute;
  top: 110%;
  left: 0;
  max-height: 200px;
  width: 100%;
  overflow: hidden;
  background: white;
  border: 1px solid #ccc;
  border-radius: 10px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  z-index: 2;
  padding: 5px 0;
}

.dropdown-option {
  padding: 8px 10px;
  cursor: pointer;
  transition: background-color 0.2s ease;
  display: flex;
  align-items: center;
  text-overflow: ellipsis;
}

.option-label {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.dropdown-option:hover {
  background-color: #f5f5f5;
}

.dropdown-option.is-selected {
  background-color: rgba(200, 194, 194, 0.4);
  color: #000000;
}

.check-icon {
  margin-left: auto;
  font-size: 20px;
  color: #3e67ff;
}

.ozon-select-with-search {
  position: relative;
  width: auto;
}

.no-options {
  padding: 8px;
  text-align: center;
  color: #888;
}
.dropdown-options{
  overflow: auto;
}
</style>
