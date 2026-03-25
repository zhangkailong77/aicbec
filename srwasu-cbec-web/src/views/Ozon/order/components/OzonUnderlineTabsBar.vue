<template>
  <div class="tab-container">
    <div
      v-for="(tab, index) in tabs"
      :key="index"
      class="tab-item"
      :class="{ active: selectedTab === getFieldValue(tab, valueField), 'is-open': dropdownStates[index] }"
      @click="setActiveTab(tab)"
      :ref="el => { if (el) tabItems[index] = el }"
    >
      <template v-if="useDropdown && tab.useDropDown">
        <OzonBaseDropdown
          trigger-type="hover"
          alignment="left"
          :max-height="400"
          :offset-y="0"
          :dynamic-position="true"
          v-model:isOpen="dropdownStates[index]"
        >
          <template #trigger>
            <button class="tab-button">
              <slot name="tabItem" :tab="tab" :isActive="selectedTab === getFieldValue(tab, valueField)">
                <div class="default-content">
                  <slot name="tabItem-content" :tab="tab" :isActive="selectedTab === getFieldValue(tab, valueField)">
                    <span class="tab-text">{{ getFieldValue(tab, labelField) }}</span>
                    <span
                      v-if="tab.showCount && tab.count"
                      class="tab-count"
                      :style="{
                        backgroundColor: tab.countColor || 'rgba(140,169,174,0.51)',
                        color: tab.countTextColor || '#403d3d',
                      }"
                    >
                      {{ tab.count }}
                    </span>
                  </slot>
                </div>
              </slot>
            </button>
          </template>
          <template #menu>
            <slot name="dropdown-menu" :tab="tab">
            </slot>
          </template>
        </OzonBaseDropdown>
      </template>
      <template v-else>
        <button class="tab-button">
          <slot name="tabItem" :tab="tab" :isActive="selectedTab === getFieldValue(tab, valueField)">
            <div class="default-content">
              <slot name="tabItem-content" :tab="tab" :isActive="selectedTab === getFieldValue(tab, valueField)">
                <span class="tab-text">{{ getFieldValue(tab, labelField) }}</span>
                <span
                  v-if="tab.showCount"
                  class="tab-count"
                  :style="{
                    backgroundColor: tab.countColor || 'rgba(140,169,174,0.51)',
                    color: tab.countTextColor || '#403d3d',
                  }"
                >
                  {{ tab.count || 0 }}
                </span>
              </slot>
            </div>
          </slot>
        </button>
      </template>
    </div>

    <!-- 分割线 -->
    <div class="divider"></div>

    <!-- 激活线 -->
    <div
      class="active-line"
      :style="activeLineStyle"
    ></div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted, nextTick, watch } from 'vue';
import { OzonBaseDropdown } from "@/views/Ozon/components";

const props = defineProps({
  tabs: {
    type: Array as () => Array<{
      [key: string]: any;
      useDropDown?: boolean;
      showCount?: boolean;
      count?: number;
      countColor?: string;
      countTextColor?: string;
    }>,
    required: true,
  },
  selectedTab: {
    type: String,
    default: '',
  },
  useDropdown: {
    type: Boolean,
    default: false,
  },
  handleChange: {
    type: Function,
  },
  labelField: {
    type: String,
    default: 'label', // 默认使用 label 字段
  },
  valueField: {
    type: String,
    default: 'value', // 默认使用 value 字段
  },
});

const emit = defineEmits(['update:selectedTab']);

const activeTab = ref(props.selectedTab);
const tabItems = ref<HTMLElement[]>([]);
const activeLineWidth = ref('0px');
const activeLineTranslateX = ref('0px');

// 为每个标签页创建一个独立的下拉状态
const dropdownStates = ref<boolean[]>(props.tabs.map(() => false));

// 获取字段值的方法
const getFieldValue = (tab: any, field: string) => {
  return tab[field];
};

const setActiveTab = (tab) => {
  activeTab.value = getFieldValue(tab, props.valueField);
  if (props.handleChange){
    props.handleChange(tab)
  }
  emit('update:selectedTab', getFieldValue(tab, props.valueField));
  nextTick(() => {
    updateActiveLinePosition();
  });
};

const updateActiveLinePosition = () => {
  const activeIndex = props.tabs.findIndex(tab => getFieldValue(tab, props.valueField) === activeTab.value);
  const activeTabElement = tabItems.value[activeIndex];
  if (!activeTabElement) return;
  const { offsetWidth, offsetLeft } = activeTabElement;
  activeLineWidth.value = `${offsetWidth}px`;
  activeLineTranslateX.value = `${offsetLeft}px`;
};

const activeLineStyle = computed(() => ({
  width: activeLineWidth.value,
  transform: `translateX(${activeLineTranslateX.value})`,
}));

// 监听 selectedTab 的变化
watch(() => props.selectedTab, (newVal) => {
  activeTab.value = newVal;
  nextTick(() => {
    updateActiveLinePosition();
  });
});

onMounted(() => {
  updateActiveLinePosition();
  window.addEventListener('resize', updateActiveLinePosition);
});

onUnmounted(() => {
  window.removeEventListener('resize', updateActiveLinePosition);
});
</script>

<style scoped>
.tab-container {
  position: relative;
  display: flex;
  gap: 20px;
  padding-bottom: 2px;
}

.tab-item {
  text-align: center;
  height: auto;
  cursor: pointer;
}

.tab-button {
  background: transparent;
  border: transparent;
  cursor: pointer;
  margin: 5px 0;
  display: flex;
  align-items: baseline;
  gap: 6px;
  padding: 0;
}

.tab-text {
  color: gray;
  font-size: 15px;
  transition: color 0.3s ease;
  line-height: 1;
  vertical-align: middle;
  user-select: none;
}

.tab-item.active .tab-text {
  color: black;
}

.tab-item:hover .tab-text,
.tab-item.is-open .tab-text {
  color: blue;
}

.tab-count {
  font-size: 10px;
  line-height: 1;
  min-width: 15px;
  min-height: 15px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  background-color: rgba(140, 169, 174, 0.51);
  color: #403d3d;
  margin-left: 5px;
  vertical-align: middle;
  position: relative;
  top: -1px;
}

.divider {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #ccc;
  z-index: 1;
}

.active-line {
  position: absolute;
  bottom: 0;
  left: 0;
  height: 2px;
  background-color: blue;
  transition: transform 0.3s ease, width 0.3s ease;
  z-index: 2;
  border-radius: 10px;
}
</style>
