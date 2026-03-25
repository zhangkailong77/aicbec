<template>
  <OzonTabsBar
    :tabs="tabs"
    v-model:selectedTab="selectedTab"
    @update:selected-tab="handleTabChange"
  >
    <template #tabItem="{ tab, isActive }">
      <div v-if="tab.value === 'customDate'">
        <OzonBaseDropdown
          class="drop-down"
          :class="{
          'is-dropdown-open': isDropdownOpen,
        }"
          trigger-type="click"
          :max-height="400"
          :dynamic-position="true"
          :is-click-close-menu="false"
          v-model:isOpen="isDropdownOpen"
        >
          <template #trigger>
            <button class="custom-trigger">
              <span>{{ isActive ? dateRangeText : '自己的日期' }}</span>
              <span v-if="hasSelectedDate && isActive" class="clear-button" @click="handleClear">
                <el-icon><Close /></el-icon>
              </span>
              <span v-else>
                <ElIcon v-show="isDropdownOpen" class="cursor-pointer"><ArrowUpBold /></ElIcon>
                <ElIcon v-show="!isDropdownOpen" class="cursor-pointer"><ArrowDownBold /></ElIcon>
              </span>
            </button>
          </template>

          <template #menu="{ toggleDropdown }">
            <OzonDatePicker
              :start-date="startDate"
              :end-date="endDate"
              @date-selected="handleDateSelected(toggleDropdown, $event)"
            />
          </template>
        </OzonBaseDropdown>
      </div>
    </template>
  </OzonTabsBar>
</template>


<script lang="ts" setup>
import { ref, computed, watch } from 'vue';
import { OzonTabsBar, OzonBaseDropdown, OzonDatePicker } from '@/views/Ozon/components';
import { ArrowDownBold, ArrowUpBold, Close } from '@element-plus/icons-vue';

const props = defineProps({
  modelValue: {
    type: String,
    required: true,
  },
  startDate: {
    type: Date,
    default: null,
  },
  endDate: {
    type: Date,
    default: null,
  },
});

const emit = defineEmits(['update:modelValue', 'update:startDate', 'update:endDate']);

const tabs = [
  { label: '所有天', value: 'allDays' },
  { label: '今日', value: 'today' },
  { label: '明天', value: 'tomorrow' },
  { label: '自己的日期', value: 'customDate' },
];

const isDropdownOpen = ref(false);
const hasSelectedDate = computed(() => props.startDate !== null && props.endDate !== null);

const dateRangeText = computed(() => {
  if (props.startDate && props.endDate) {
    return props.startDate.getTime() === props.endDate.getTime()
      ? `自己的日期：${formatDate(props.startDate)}`
      : `自己的日期：${formatDate(props.startDate)} - ${formatDate(props.endDate)}`;
  } else {
    return '自己的日期';
  }
});

const selectedTab = computed({
  get: () => props.modelValue,
  set: (newTab) => emit('update:modelValue', newTab),
});

function handleTabChange(newTab: string) {
  const today = new Date();
  const tomorrow = new Date();
  tomorrow.setDate(today.getDate() + 1);

  switch (newTab) {
    case 'allDays':
      emit('update:startDate', null);
      emit('update:endDate', null);
      break;

    case 'today':
      emit('update:startDate', today);
      emit('update:endDate', today);

      break;

    case 'tomorrow':
      emit('update:startDate', tomorrow);
      emit('update:endDate', tomorrow);
      break;

    case 'customDate':
      break;

    default:
      break;
  }

  emit('update:modelValue', newTab);
}

function handleDateSelected(closeDropdown: () => void, selectedDates: { startDate: Date; endDate: Date }) {
  emit('update:startDate', selectedDates.startDate);
  emit('update:endDate', selectedDates.endDate);

  selectedTab.value = 'customDate';
  emit('update:modelValue', 'customDate');

  closeDropdown();
}

function handleClear() {
  emit('update:startDate', null);
  emit('update:endDate', null);
  emit('update:modelValue', 'allDays');
}

const formatDate = (date: Date | null): string => {
  if (!date) return '';
  return date.toLocaleDateString('en-US', { day: 'numeric', month: 'short' });
};

</script>



<style scoped>
.custom-trigger {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 100%;
  background-color: transparent;
  border: none;
  cursor: pointer;
  font-size: 15px;
  color: #606266;
  padding: 0 10px;
  gap: 8px;
}

.clear-button {
  cursor: pointer;
  font-size: 16px;
  color: #606266;
  margin-left: 8px;
  display: flex;
  align-items: center;
}

.clear-button:hover {
  color: #409eff;
}

span,
.el-icon {
  display: flex;
  align-items: center;
}

.arrow {
  border: solid #606266;
  border-width: 0 1px 1px 0;
  display: inline-block;
  padding: 3px;
  transform: rotate(45deg);
  transition: transform 0.2s ease;
}

.arrow-up {
  transform: rotate(-135deg);
}

.arrow-down {
  transform: rotate(45deg);
}

.el-icon {
  font-size: 18px;
}

.drop-down.is-dropdown-open{
  background-color: #fdfdfd;
  color: #000000;
  border-radius: 8px;
  box-shadow: 0 0 3px rgba(64, 158, 255, 0.3);
}
</style>
