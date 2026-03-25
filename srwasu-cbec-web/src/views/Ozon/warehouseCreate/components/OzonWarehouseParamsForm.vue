<template>
  <div class="form-container">
    <div class="main-content">
      <section class="preparationTime-content">
        <div class="preparationTime">
          <h3>订单准备时间</h3>
          <span class="sub-title-h3">请指出您完成订单备货并将其运到接收点所需的时间</span>
          <div class="slider-container">
            <div class="tag-wrapper">
              <ElTag :type="errorTag ? 'danger' : 'info'" v-if="!hasChanged">
                {{ errorTag ? '请选择时间' : '未选择' }}
              </ElTag>
            </div>
            <el-slider
              v-model="formData.preparationTime"
              :min="1"
              :max="15"
              step="1"
              show-tooltip
              tooltip-placement="bottom"
              :marks="marks"
              @change="onSliderChange"
            />
          </div>
        </div>
      </section>

      <section class="workDays-content">
        <h3>节假日和非工作日</h3>
        <span class="sub-title-h3">请选择仓库工作的日期——我们将在计算配送时间时考虑到这一点</span>
        <div class="calendar-container">
          <div class="dates">
            <div
              v-for="(date, index) in displayedDates"
              :key="index"
              class="date-item"
              :class="{ selected: date.checked }"
              @click="toggleChecked(date)"
            >
              <div class="date-line">
                <div class="date-text">{{ date.date }} {{ date.month }}</div>
                <input type="checkbox" v-model="date.checked" class="custom-checkbox" />
              </div>
              <div class="date-type">{{ date.checked ? '工作日' : '休息日' }}</div>
            </div>
          </div>
          <el-button
            v-if="formData.dates.length > 10"
            @click="toggleVisibility"
            class="button-white"
            :style="{ width: '110px', height: '45px', fontSize: '15px' }"
          >
            {{ showDates ? '隐藏' : '显示更多' }}
          </el-button>
        </div>
      </section>
    </div>

    <div class="tips-content">
      <div class="tip-card-info">
        <p>
          买家将更愿意选择不需要等太长时间的商品。请不要缩短时间，否则您将无法按时准备好订单
        </p>

      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, defineProps, defineExpose, watch, reactive, onMounted } from 'vue';

const props = defineProps({
  modelValue: {
    type: Object,
    required: true,
    default: () => ({
      preparationTime: 0,
      workDays: [],
    })
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
});

const hasChanged = ref(false);
const errorTag = ref(false);
const showDates = ref(false);

const formData = reactive({
  preparationTime: props.modelValue.preparationTime || 0,
  workDays: props.modelValue.workDays || [],
  dates: [
    { month: 'Jan', date: '28', checked: false },
    { month: 'Jan', date: '29', checked: false },
    { month: 'Jan', date: '30', checked: false },
    { month: 'Jan', date: '31', checked: false },
    { month: 'Feb', date: '1', checked: false },
    { month: 'Apr', date: '5', checked: false },
    { month: 'May', date: '2', checked: false },
    { month: 'Jun', date: '1', checked: false },
    { month: 'Oct', date: '3', checked: false },
    { month: 'Oct', date: '4', checked: false },
    { month: 'Oct', date: '5', checked: false }
  ]
});

const emit = defineEmits(['update:modelValue']);

const syncWorkDays = () => {
  formData.dates.forEach((date) => {
    const isChecked = props.modelValue.workDays.some(
      (workDay) => workDay.month === date.month && workDay.date === date.date
    );
    date.checked = isChecked;
  });
};

watch(
  () => props.modelValue,
  (newValue) => {
    Object.assign(formData, newValue);
    if(props.isEditMode){
      hasChanged.value = true;
    }
    syncWorkDays();
  },
  { immediate: true, deep: true }
);

// 监听 formData 的变化，触发 update:modelValue 事件
watch(
  formData,
  (newValue) => {
    emit('update:modelValue', newValue);
  },
  { deep: true }
);

onMounted(() => {
  syncWorkDays();
  if (props.initialData?.preparationTime > 0) {
    hasChanged.value = true;
  }
});


const marks = { 1: '1天', 15: '15天' };

const displayedDates = computed(() => showDates.value ? formData.dates : formData.dates.slice(0, 10));

const toggleVisibility = () => {
  showDates.value = !showDates.value;
};

const toggleChecked = (date) => {
  date.checked = !date.checked;

  if (date.checked) {
    formData.workDays.push({ month: date.month, date: date.date });
  } else {
    formData.workDays = formData.workDays.filter(
      (workDay) => !(workDay.month === date.month && workDay.date === date.date)
    );
  }
};

const onSliderChange = (value) => {
  hasChanged.value = true;
  errorTag.value = false;
};

// 定义验证方法
async function validate(): Promise<boolean> {
  if (formData.preparationTime === 0 || !hasChanged.value) {
    errorTag.value = true;
    throw new Error('请设置备货时间');
  }
  errorTag.value = false;
  return true;
}

// 定义获取数据的方法
function getData() {
  return formData
}

// 提交函数，检查滑动条是否设置了有效值
defineExpose({
  validate,
  getData
});
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

section {
  margin-bottom: 20px;
}

.preparationTime-content, .workDays-content {
  display: flex;
  flex-direction: column;
}

.preparationTime-content h3, .workDays-content h3 {
  margin-bottom: 8px;
  font-size: 18px;
  font-weight: bold;
}

.preparationTime-content span, .workDays-content span {
  font-size: 14px;
  color: #666;
}

.slider-container {
  width: 100%;
  padding: 20px 5px 10px;
}

.tag-wrapper{
  height: 20px;
  padding-bottom: 10px;
}

.calendar-container {
  display: flex;
  flex-direction: column;
  padding-top: 20px;
  gap: 20px;
}

.dates {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  padding-top: 10px;
}

.date-item {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  background-color: #f4f6f9;
  padding: 3px 8px;
  border-radius: 14px;
  width: calc(20% - 10px);
  height: auto;
  text-align: center;
  cursor: pointer;
  transition: background-color 0.3s ease, border 0.3s ease;
  border: 3px solid transparent;
  box-sizing: border-box;
  user-select: none;
}

.date-item.selected {
  border: 3px solid #3e9fff;
}

.date-line {
  display: flex;
  justify-content: space-between;
  width: 100%;
  margin-top: 4px;
  padding-bottom: 14px;
}

.date-text {
  font-weight: bold;
  font-size: 18px;
}

.date-type {
  margin-top: 4px;
  font-size: 12px;
  color: #666;
  text-align: left;
}

.custom-checkbox {
  appearance: none;
  width: 16px;
  height: 16px;
  border: 2px solid #ccc;
  border-radius: 4px;
  position: relative;
  cursor: pointer;
  transition: background-color 0.3s, border-color 0.3s;
  margin: 0;
}

.custom-checkbox:checked {
  background-color: #1938d2;
  border: none;
}

.custom-checkbox:checked::after {
  content: '';
  position: absolute;
  top: 2px;
  left: 6px;
  width: 4px;
  height: 8px;
  border: solid white;
  border-width: 0 2px 2px 0;
  transform: rotate(45deg);
}

.date-item:hover {
  background-color: #e2f0fc;
}
</style>
