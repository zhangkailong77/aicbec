<template>
  <div class="tabs-bar">

      <div
        v-for="(tab, index) in tabs"
        :key="index"
        :class="['tab-item', { active: tab?.value === selectedTab }] "
      >
        <slot name="tabItem" :tab="tab" :isActive="tab?.value === selectedTab">
            <div class="default-content" @click="() => onTabClick(tab.value)">
              <slot name="tabItem-content" :tab="tab" :isActive="tab?.value === selectedTab">
                <span>{{ tab.label }}</span>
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
      </div>

  </div>
</template>

<script lang="ts" setup>
import { defineProps, defineEmits } from 'vue';

defineOptions({ name: 'OzonTabsBar' });

const props = defineProps({
  tabs: {
    type: Array as () => Array<{
      label: string;
      value: string;
      showCount?: boolean;
      count?: number;
      countColor?: string;
      countTextColor?: string;
    }>,
    default: () => [],
  },
  selectedTab: {
    type: String,
    default: '',
  },
});

const emits = defineEmits(['update:selectedTab']);

function onTabClick(value: string) {
  emits('update:selectedTab', value);
}
</script>

<style scoped>
.tabs-bar {
  display: inline-flex;
  background-color: rgba(230, 233, 240, 0.53);
  border-radius: 8px;
  gap: 2px;
  font-size: 15px;
  height: 100%;
}

.tab-item {
  display: flex;
  cursor: pointer;
  width: auto;
  height: auto;
  border-radius: 8px;
  font-size: 1em;
  color: #606266;
  background-color: rgba(255, 255, 255, 0);
  border: 2px solid transparent;
  transition: all 0.3s ease;
  user-select: none;
}

.tab-item:hover {
  background-color: #ffffff;
  color: #606266;
  border-color: #d4d9e2;
}

.tab-item.active {
  background-color: #f5f7fa;
  color: #000000;
  border: 2px solid #409eff;
  border-radius: 8px;
  box-shadow: 0 0 3px rgba(64, 158, 255, 0.3);
}

.tab-item.active:hover {
  cursor: default;
}

.tab-count {
  margin-left: 6px;
  font-size: 8px;
  line-height: 10px;
  height: 15px;
  width: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  padding-top: 1px;
  white-space: nowrap;
}

.default-content{
  display: flex;
  align-items: center;
  padding: 5px 10px;
}
</style>
