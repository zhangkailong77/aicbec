<template>
  <div class="date-picker">
    <div class="calendar">
      <!-- 第一个月 -->
      <div class="calendar-month">
        <div class="calendar-header">
          <button @click="prevMonth">
            <svg width="24" height="24">
              <use :href="`${icons}#icon-prev`" class="icon" @click="handleSearch"/>
            </svg>
          </button>
          <span>{{ currentMonth }} {{ currentYear }}年</span>
        </div>
        <div class="calendar-body">
          <div class="weekdays">
            <div v-for="day in weekdays" :key="day" class="weekday">{{ day }}</div>
          </div>
          <div class="days">
            <div
              v-for="day in currentMonthDays"
              :key="day.date"
              :class="[
                'day',
                {
                  'selected': day.isSelected,
                  'in-range': day.isInRange,
                  'current-month': day.isCurrentMonth,
                  'start-date': day.isStartDate,
                  'end-date': day.isEndDate,
                  'hovered': day.isHovered,
                  'weekend': day.isWeekend,
                  'selecting-end': isSelectingEndDate,
                  'today': day.isToday, // 添加 today 类
                }
              ]"
              @click="selectDate(day.date)"
              @mouseenter="hoveredDate = day.date ? new Date(day.date.split('-').map(Number)) : null"
              @mouseleave="hoveredDate = null"
            >
              {{ day.day }}
            </div>
          </div>
        </div>
      </div>

      <!-- 第二个月 -->
      <div class="calendar-month">
        <div class="calendar-header">
          <span>{{ nextMonthName }} {{ nextYear }}年</span>
          <button @click="nextMonth">
            <svg width="24" height="24">
              <use :href="`${icons}#icon-next`" class="icon" @click="handleSearch"/>
            </svg>
          </button>
        </div>
        <div class="calendar-body">
          <div class="weekdays">
            <div v-for="day in weekdays" :key="day" class="weekday">{{ day }}</div>
          </div>
          <div class="days">
            <div
              v-for="day in nextMonthDays"
              :key="day.date"
              :class="[
                'day',
                {
                  'selected': day.isSelected,
                  'in-range': day.isInRange,
                  'current-month': day.isCurrentMonth,
                  'start-date': day.isStartDate,
                  'end-date': day.isEndDate,
                  'hovered': day.isHovered,
                  'weekend': day.isWeekend,
                  'selecting-end': isSelectingEndDate,
                  'today': day.isToday, // 添加 today 类
                }
              ]"
              @click="selectDate(day.date)"
              @mouseenter="hoveredDate = day.date ? new Date(day.date.split('-').map(Number)) : null"
              @mouseleave="hoveredDate = null"
            >
              {{ day.day }}
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, shallowRef, watch } from 'vue';
import icons from '@/assets/svgs/ozon/icons.svg';

defineOptions({ name: 'OzonDatePicker' });

interface Day {
  day: number | string;
  date: string | null;
  isCurrentMonth: boolean;
  isSelected: boolean;
  isInRange: boolean;
  isStartDate: boolean;
  isEndDate: boolean;
  isHovered: boolean;
  isWeekend: boolean;
  isToday: boolean;
}

// 定义 props
const props = defineProps({
  startDate: {
    type: Date,
    default: null,
  },
  endDate: {
    type: Date,
    default: null,
  },
});

// 定义 emit 事件
const emit = defineEmits(['date-selected']);

const currentDate = ref(new Date());
const startDate = shallowRef<Date | null>(props.startDate);
const endDate = shallowRef<Date | null>(props.endDate);
const hoveredDate = shallowRef<Date | null>(null);
const weekdays = ['周一', '周二', '周三', '周四', '周五', '周六', '周日'];

// 监听 props 的变化，更新内部状态
watch(
    () => [props.startDate, props.endDate],
    ([newStartDate, newEndDate]) => {
      startDate.value = newStartDate;
      endDate.value = newEndDate;
    }
);

// 判断是否处于选择截止日期的状态
const isSelectingEndDate = computed(() => {
  return !!startDate.value && !endDate.value;
});

// 格式化日期
const formatDate = (date: Date | null): string => {
  if (!date) return '';
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

const selectDate = (date: string | null) => {
  if (!date) return;

  // 解析日期字符串为本地时间的 Date 对象
  const [year, month, day] = date.split('-').map(Number);
  const selectedDate = new Date(year, month - 1, day);

  if (!startDate.value || (startDate.value && endDate.value)) {
    startDate.value = selectedDate;
    endDate.value = null;
    hoveredDate.value = null;
  } else {
    if (selectedDate.getTime() === startDate.value.getTime()) {
      endDate.value = selectedDate;
    } else if (selectedDate > startDate.value) {
      endDate.value = selectedDate;
    } else {
      endDate.value = startDate.value;
      startDate.value = selectedDate;
    }
    hoveredDate.value = null;

    // 选择完成后触发事件
    emit('date-selected', {
      startDate: startDate.value,
      endDate: endDate.value,
    });
  }
};

// 计算当前年份和月份
const currentYear = computed(() => currentDate.value.getFullYear());
const currentMonth = computed(() => currentDate.value.toLocaleString('default', { month: 'long' }));

// 计算下一个月的年份和月份
const nextMonthDate = computed(() => new Date(currentDate.value.getFullYear(), currentDate.value.getMonth() + 1, 1));
const nextYear = computed(() => nextMonthDate.value.getFullYear());
const nextMonthName = computed(() => nextMonthDate.value.toLocaleString('default', { month: 'long' }));

// 计算当前月份的日期
const getDaysForMonth = (year: number, month: number): Day[] => {
  const firstDayOfMonth = new Date(year, month, 1);
  const lastDayOfMonth = new Date(year, month + 1, 0);
  const daysInMonth = lastDayOfMonth.getDate();
  const startDay = firstDayOfMonth.getDay();

  const today = new Date();
  const isToday = (date: Date) => {
    return date.getFullYear() === today.getFullYear() &&
        date.getMonth() === today.getMonth() &&
        date.getDate() === today.getDate();
  };

  const daysArray: Day[] = [];

  const offset = startDay === 0 ? 6 : startDay - 1;
  for (let i = 0; i < offset; i++) {
    daysArray.push({ day: '', date: null, isCurrentMonth: false, isSelected: false, isInRange: false, isStartDate: false, isEndDate: false, isHovered: false, isWeekend: false, isToday: false });
  }

  for (let i = 1; i <= daysInMonth; i++) {
    const date = new Date(year, month, i);
    const formattedDate = formatDate(date);
    const isStartDate = formattedDate === formatDate(startDate.value);
    const isEndDate = formattedDate === formatDate(endDate.value);
    const isHovered = formattedDate === formatDate(hoveredDate.value);
    const isWeekend = date.getDay() === 0 || date.getDay() === 6;
    const isTodayDate = isToday(date);

    let isInRange = false;

    if (startDate.value && endDate.value) {
      const start = startDate.value < endDate.value ? startDate.value : endDate.value;
      const end = startDate.value < endDate.value ? endDate.value : startDate.value;
      isInRange = date > start && date < end;
    } else if (startDate.value && hoveredDate.value) {
      const start = startDate.value < hoveredDate.value ? startDate.value : hoveredDate.value;
      const end = startDate.value < hoveredDate.value ? hoveredDate.value : startDate.value;
      isInRange = date > start && date < end && !isHovered;
    }

    daysArray.push({
      day: i,
      date: formattedDate,
      isCurrentMonth: true,
      isSelected: isStartDate || isEndDate,
      isInRange,
      isStartDate,
      isEndDate,
      isHovered,
      isWeekend,
      isToday: isTodayDate,
    });
  }

  const remainingDays = 7 - (daysArray.length % 7);
  if (remainingDays < 7) {
    for (let i = 1; i <= remainingDays; i++) {
      daysArray.push({ day: '', date: null, isCurrentMonth: false, isSelected: false, isInRange: false, isStartDate: false, isEndDate: false, isHovered: false, isWeekend: false, isToday: false });
    }
  }

  return daysArray;
};

// 当前月的日期
const currentMonthDays = computed(() => {
  const year = currentDate.value.getFullYear();
  const month = currentDate.value.getMonth();
  return getDaysForMonth(year, month);
});

// 下一个月的日期
const nextMonthDays = computed(() => {
  const year = nextMonthDate.value.getFullYear();
  const month = nextMonthDate.value.getMonth();
  return getDaysForMonth(year, month);
});

// 切换月份
const prevMonth = () => {
  currentDate.value = new Date(currentDate.value.getFullYear(), currentDate.value.getMonth() - 1, 1);
};

const nextMonth = () => {
  currentDate.value = new Date(currentDate.value.getFullYear(), currentDate.value.getMonth() + 1, 1);
};

// 格式化显示的日期
const startDateFormatted = computed(() => formatDate(startDate.value));
const endDateFormatted = computed(() => formatDate(endDate.value));
</script>

<style scoped>
.date-picker {
  position: relative;
  font-family: 'Arial', sans-serif;
  height: auto;
  width: auto;
}

.calendar {
  position: relative;
  top: auto;
  left: auto;
  background: white;
  border-radius: 6px;
  padding: 12px;
  z-index: 1000;
  display: flex;
  gap: 10px;
  margin-top: 8px;
  min-height: 314px;
}

.calendar-month {
  flex: 1;
}

.calendar-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.calendar-header button {
  display: flex;
  justify-content: center;
  align-items: center;
  background: none;
  border: none;
  font-size: 14px;
  cursor: pointer;
  color: #666;
  transition: color 0.3s ease;
  width: 25px;
  height: 25px;
  border-radius: 5px;
  padding: 0;
}

.calendar-header button:hover {
  background: rgba(102, 102, 102, 0.12);
}

.calendar-header span {
  flex-grow: 1;
  text-align: center;
  font-size: 14px;
  font-weight: bold;
  color: #333;
}

.calendar-body {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  row-gap: 5px; /* 保留行间距 */
  column-gap: 0; /* 移除列间距 */
}

.calendar-month {
  flex: 1;
  margin-right: 30px;
}

.calendar-month:last-child {
  margin-right: 0;
}

.weekdays,
.days {
  display: contents;
}

.weekday,
.day {
  text-align: center;
  padding: 4px;
  font-size: 13px;
  width: 28px;
  height: 28px;
  display: flex;
  justify-content: center;
  align-items: center;
}

.weekday {
  font-weight: normal;
  color: #666;
}

.day {
  cursor: pointer;
  border-radius: 3px;
  transition: background-color 0.3s ease, color 0.3s ease;
  user-select: none;
  color: #333;
}

.day:hover:not(.selected) {
  background-color: #f0f0f0;
}

.day.selecting-end:hover:not(.selected) {
  background-color: #19518f;
  color: white;
}

.day.selected {
  background-color: #007bff;
  color: white;
}

.day.selected.weekend {
  color: white;
}

.day.in-range {
  background-color: #f0f0f0;
  border-radius: 0;
}

.day.in-range.selected {
  background-color: #007bff;
  color: white;
}

.day.start-date,
.day.end-date {
  background-color: #007bff;
  color: white;
}

.day:not(.current-month) {
  color: #ccc;
  pointer-events: none;
}

.day.weekend {
  color: red;
}

.day.weekend:not(.current-month) {
  color: #ffcccc;
}

.day.today {
  position: relative;
}

.day.today:not(.weekend)::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: 0;
  width: 40%;
  height: 2px;
  background-color: #66d1ff;
  transform: translateX(-50%);
  margin-bottom: 5px;
}

.day.today.weekend::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: 0;
  width: 40%;
  height: 2px;
  background-color: red;
  transform: translateX(-50%);
  margin-bottom: 5px;
}

.day.today.selected::after {
  background-color: #fdfdfd;
}

.day.today:hover::after{
  background-color: #aaa9a9;
}

.day.today.weekend:hover::after{
  background-color: #881717;
}
</style>
