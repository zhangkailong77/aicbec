<template>
  <OzonBaseDropdown
    :triggerType="'click'"
    :alignment="alignment"
    :maxHeight="200"
    :style="{width:'auto'}"
    :isOpen="isOpen"
    @update:is-open="handleDropdownToggle"
    @close="handleDropdownClose"
  >
    <template #trigger>
      <div
        ref="contentRef"
        class="content"
        :class="{
          'is-active': (isActive && selectedOption) || isOpen,
          'is-dropdown-open': isOpen,
          'disabled': disabled
        }"
      >
        <div class="button-content">
          <div class="button-label">
            {{ displayText }}
          </div>
          <div class="suffix-icon-group">
            <template v-if="!canClear || !selectedOption">
              <ElIcon v-show="!isOpen" class="cursor-pointer">
                <ArrowDownBold />
              </ElIcon>
              <ElIcon v-show="isOpen" class="cursor-pointer">
                <ArrowUpBold />
              </ElIcon>
            </template>

            <span
              v-else
              class="clear-button"
              @click="clearSelection"
            >
              <ElIcon><Close /></ElIcon>
            </span>
          </div>
        </div>
      </div>
    </template>

    <template #menu>
      <div class="dropdown-options" :style="{ width: dropdownWidth, minWidth: minCardWidth }">
        <div
          v-for="option in options"
          :key="option.id"
          class="dropdown-option"
          :class="{ 'is-selected': selectedOption?.id === option.id }"
          @click.stop="selectOption(option)"
        >
          <slot name="option" :option="option" :isSelected="selectedOption?.id === option.id">
            <span class="option-text">{{ option[displayField] }}</span>
            <ElIcon v-if="selectedOption?.id === option.id" class="check-icon">
              <Select />
            </ElIcon>
          </slot>
        </div>
      </div>
    </template>
  </OzonBaseDropdown>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from "vue";
import { ArrowDownBold, ArrowUpBold, Close } from '@element-plus/icons-vue';
import OzonBaseDropdown from "./OzonBaseDropdown.vue";

defineOptions({ name: "OzonDropdownButton" });

const props = defineProps({
  options: {
    type: Array as () => Array<{ [key: string]: any }> ,
    required: true,
  },
  label: {
    type: String,
    default: "菜单",
  },
  displayField: {
    type: String,
    default: "label",
  },
  disabled: {
    type: Boolean,
    default: false,
  },
  handleChange: {
    type: Function,
    required: true,
  },
  isActive: {
    type: Boolean,
    default: true,
  },
  canClear: {
    type: Boolean,
    default: true,
  },
  modelValue: {
    type: Object as () => { [key: string]: any } | null,
    default: null,
  },
  minCardWidth: {
    type: String,
    default: "100px",
  },
  alignment: {
    type: String,
    default: 'auto',
    validator: (value: string) => ['left', 'right', 'auto'].includes(value),
  },
  externalMatchField: {
    type: String,
    default: 'id',
  },
});

const emit = defineEmits(["update:modelValue", "clear", "no-option"]);

const isOpen = ref(false); // 使用 OzonBaseDropdown 的 isOpen 状态
const selectedOption = computed({
  get: () => props.modelValue,
  set: (value) => emit("update:modelValue", value),
});

const contentRef = ref<HTMLElement | null>(null);
const dropdownWidth = ref<string | null>(null);

// 计算显示的文本
const displayText = computed(() => {
  if (selectedOption.value) {
    return `${props.label}: ${selectedOption.value[props.displayField]}`;
  }
  return props.label;
});

// 处理下拉菜单的显示/隐藏
function handleDropdownToggle(value: boolean) {
  if (props.disabled) return;
  isOpen.value = value;
  if (value) {
    updateDropdownWidth();
  }
}

// 处理下拉菜单关闭
function handleDropdownClose() {
  isOpen.value = false;
}

// 选择选项
function selectOption(option: { [key: string]: any }) {
  selectedOption.value = option;
  isOpen.value = false;
  props.handleChange?.(option);
}

// 清除选项
function clearSelection() {
  selectedOption.value = null;
  isOpen.value = false;
  props.handleChange?.(null);
  emit("clear");
}

// 更新下拉菜单的宽度
function updateDropdownWidth() {
  if (contentRef.value) {
    dropdownWidth.value = `${contentRef.value.offsetWidth}px`;
  }
}

// 监听 content 的宽度变化
onMounted(() => {
  updateDropdownWidth();
  window.addEventListener('resize', updateDropdownWidth);

  // 初始化时匹配 modelValue
  if (props.modelValue && props.options.length > 0) {
    const matchedOption = props.options.find(
      (option) => option[props.externalMatchField] === props.modelValue[props.externalMatchField]
    );
    if (matchedOption) {
      selectedOption.value = matchedOption;
    }else {
      clearSelection();
    }

  }
});

// 组件卸载时移除事件监听器
onUnmounted(() => {
  window.removeEventListener('resize', updateDropdownWidth);
});
</script>

<style scoped>
.wrapper {
  position: relative;
  display: inline-block;
  width: auto;
}

.content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 100%;
  padding: 0 10px;
  border-radius: 8px;
  background-color: rgba(230, 233, 240, 0.53);
  border: 2px solid transparent;
  color: #606266;
  cursor: pointer;
  transition: all 0.3s ease;
  box-sizing: border-box;
}

.content:hover {
  background-color: #ffffff;
  border-color: #d4d9e2;
}

.content.is-active {
  background-color: rgba(230, 233, 240, 0.53);
  color: #000000;
  border: 2px solid #409eff;
  box-shadow: 0 0 3px rgba(64, 158, 255, 0.3);
}

.content.is-active:hover {
  background-color: #ffffff;
}

.content.is-active.is-dropdown-open {
  background-color: #ffffff;
}

.content.disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.button-content {
  display: flex;
  align-items: center;
  width: 100%;
  height: 100%;
}

.button-label {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  flex-grow: 1;
  margin-right: 8px;
  user-select: none;
}

.suffix-icon-group {
  display: flex;
  align-items: center;
  gap: 6px;
}

.clear-button {
  display: flex;
  align-items: center;
  cursor: pointer;
  font-size: 16px;
  color: #606266;
}

.clear-button:hover {
  color: #409eff;
}

.dropdown-options {
  max-height: 200px;
  min-width: 100px;
  overflow-y: auto;
  background: white;
  border-radius: 10px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  z-index: 1000;
  padding: 5px 0;
}

.dropdown-option {
  padding: 8px 10px;
  cursor: pointer;
  transition: background-color 0.2s ease;
  display: flex;
  align-items: center;
}

.dropdown-option:hover {
  background-color: #f5f5f5;
}

.dropdown-option.is-selected {
  background-color: rgba(200, 194, 194, 0.4);
  color: #000000;
}

.option-text {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  flex-grow: 1;
}

.check-icon {
  margin-left: auto;
  font-size: 20px;
  color: #3e67ff;
}
</style>
