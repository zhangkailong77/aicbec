<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-27 09:50:53
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-02 10:55:25
 * @FilePath: timePicker.vue
 * @Descripttion: 
-->
<template>
  <div class="time-picker">
    <el-button @click="handlerSelect">
      <el-space>
        <el-icon>
          <Calendar />
        </el-icon>
        <span>{{ currentTimeText?.text || '选择时段' }}</span>
      </el-space>
    </el-button>
    <el-dialog v-model="dialogVisible" title="选择店内限时选购的时间段" width="825">
      <div class="main-content">
        <section class="time-picker-box">
          <section class="time-picker-left time-picker-item">
            <header class="title">日期</header>
            <main class="content">
              <el-calendar ref="calendar" v-model="calendarDate">
                <template #header="{ date }">
                  <el-space>
                    <el-icon>
                      <DArrowLeft @click="selectDate('prev-year')" />
                    </el-icon>
                    <el-icon @click="selectDate('prev-month')">
                      <ArrowLeft />
                    </el-icon>
                  </el-space>
                  <span>{{ date }}</span>
                  <el-space>
                    <el-icon @click="selectDate('next-month')">
                      <ArrowRight />
                    </el-icon>
                    <el-icon @click="selectDate('next-year')">
                      <DArrowRight />
                    </el-icon>
                  </el-space>
                </template>
                <template #date-cell="{ data }">
                  <div class="time-cell" @click="handlerData(dayCom(data.day))">
                    <span :class="{ selectday: dayCom(data.day) }">{{
      data.day.split('-')[2]
    }}</span>
                    <span :class="[
      'txt',
      { today: todayCom(data.day) },
      { selectday: dayCom(data.day) }
    ]" v-if="dayCom(data.day)?.value?.length > 0">{{ dayCom(data.day)?.value?.length }}个阶段</span>
                    <span class="txt" v-else></span>
                  </div>
                </template>
              </el-calendar>
            </main>
          </section>
          <section class="time-picker-right time-picker-item">
            <header class="title">时段</header>
            <main class="content">
              <el-table :data="tableData" class="time-picker-table">
                <el-table-column prop="time" label="时段">
                  <template #default="{ row }">
                    <el-space>
                      <el-radio v-model="selectData" :label="row.time" name="time">{{
      row.time
    }}</el-radio>
                    </el-space>
                  </template>
                </el-table-column>
                <el-table-column prop="limt" label="商品">
                  <template #default="{ row }">
                    <el-space>
                      <span>剩余限额：</span><span>{{ row.limt }}</span>
                    </el-space>
                  </template>
                </el-table-column>
              </el-table>
            </main>
          </section>
        </section>
      </div>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handlerSubmit" :disabled="!selectData"> 确认 </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { Calendar, DArrowLeft, ArrowLeft, DArrowRight, ArrowRight } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const emit = defineEmits(['update:visiable', 'submit'])
// data
const calendar = ref()
const calendarDate = ref(new Date())
const selectData = ref()
const tableData = ref([])
const timesArr = ref([])
const currentTimeText = ref({})
// computed
const dialogVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})
const todayCom = computed(() => {
  return (tims) => {
    return dayjs().format('YYYY-MM-DD').valueOf() == dayjs(tims).format('YYYY-MM-DD').valueOf()
  }
})
const dayCom = computed(() => {
  return (tims) => {
    let index = timesArr.value.findIndex(
      (itc) => dayjs(itc.label).valueOf() == dayjs(tims).valueOf()
    )
    return index != -1 ? timesArr.value[index] : null
  }
})
const timeRange = (startDate, endDate) => {
  let startDay = dayjs(startDate).startOf('day');
  let endDay = dayjs(endDate).startOf('day');

  while (startDay.isBefore(endDay) || startDay.isSame(endDay)) {
    let timsv = [];
    let labelTime = startDay.format('YYYY-MM-DD');

    for (let j = 0; j < 8; j++) {
      let startTime = startDay.add(j * 3, 'hour');
      let endTime = startTime.add(3, 'hour');

      timsv.push({
        id: j,
        time: `${startTime.format('HH:mm:ss')}-${endTime.format('HH:mm:ss')}`,
        limt: parseInt(Math.random() * 10) // 根据需要调整限额
      });
    }

    timesArr.value.push({
      label: labelTime,
      value: timsv
    });

    // 移动到下一天
    startDay = startDay.add(1, 'day').startOf('day');
  }
};

onMounted(() => {
  let startDate = '2024-12-25';
  let endDate = '2024-12-25';
  timeRange(startDate, endDate);
  tableData.value = timesArr.value.length > 0 ? timesArr.value[0].value : [];
})
// function
const selectDate = (val) => {
  if (!calendar.value) return
  calendar.value.selectDate(val)
}
const handlerData = (record) => {
  selectData.value = ''
  tableData.value = record ? record.value : []
}
const handlerSelect = () => {
  dialogVisible.value = true
}
const handlerSubmit = () => {
  dialogVisible.value = false

  currentTimeText.value = {
    text: selectData.value
      ? `${dayjs(calendarDate.value).format('YYYY-MM-DD')} ${selectData.value}`
      : '',
    beginTime: `${dayjs(calendarDate.value).format('YYYY-MM-DD')} ${selectData.value.split('-')[0]}`,
    endTime: `${dayjs(calendarDate.value).format('YYYY-MM-DD')} ${selectData.value.split('-')[1]}`
  }
  emit('submit', currentTimeText.value)
}
</script>

<style lang="scss" scoped>
.time-picker {
  :deep(.el-dialog__body) {
    padding: 0;
  }

  .time-picker-box {
    display: flex;
    width: 100%;
    height: 498px;

    .time-picker-item {
      flex: 1;

      .title {
        font-size: 16px;
        font-weight: 500;
        line-height: 24px;
        color: #333;
      }

      .content {
        // max-height: 466px;
        margin-top: 8px;
        overflow: hidden;
        border: 1px solid #e8e8e8;
      }
    }

    .time-picker-left {
      .time-cell {
        display: flex;
        flex-direction: column;
        justify-content: space-around;

        .txt {
          margin-top: 4px;
          font-size: 12px;
          line-height: 12px;
          color: #fff;
          text-align: center;
          opacity: 0.5;
          transform: scale(0.75);
        }

        .today {
          position: relative;

          &::after {
            position: absolute;
            bottom: 18px;
            left: 50%;
            width: 4px;
            height: 4px;
            margin-left: -2px;
            background-color: #fff;
            border-radius: 50%;
            content: '';
          }
        }

        .selectday {
          color: #ee4d2d;
        }
      }

      :deep(.el-calendar-table td) {
        border: none;
      }

      /*
      :deep(.el-calendar-table td){
        color: #ee4d2d;

        .txt{
          margin-top: 4px;
          font-size: 12px;
          line-height: 12px;
        color: #ee4d2d;
          text-align: center;
          opacity: .5;
          transform: scale(.75);
        }
      }
      */
      :deep(.el-calendar-table td.is-today) {
        color: #606266;
        background-color: #fff;

        .today {
          &::after {
            background-color: #ee4d2d;
          }
        }
      }

      :deep(.el-calendar-table td.is-selected) {
        color: #fff;
        background-color: #ee4d2d !important;
        border-radius: 3px;

        .selectday {
          color: #fff;
        }

        .today {
          &::after {
            background-color: #fff;
          }
        }
      }

      :deep(.el-calendar-table td.is-selected .el-calendar-day:hover) {
        color: #fff;
        background-color: #ee4d2d !important;
        border-radius: 3px;
      }

      :deep(.el-calendar-table .el-calendar-day) {
        height: 60px;
        padding: 0;

        .time-cell {
          flex-direction: column;
          justify-content: space-around;
          align-items: center;
        }
      }
    }

    .time-picker-right {
      .content {
        min-height: 500px;
      }

      .time-picker-table {
        border-bottom: none;
      }

      :deep(.time-picker-table th.el-table__cell) {
        background-color: #f6f6f6;
      }

      :deep(.time-picker-table td.el-table__cell .cell) {
        display: flex;
        height: 29px;
        align-items: center;
      }
    }
  }

  .main-content {
    padding: 0 20px 30px;
    overflow: hidden;
    box-sizing: border-box;
  }

  .dialog-footer {
    display: flex;
    padding: 24px;
    background-color: #fff;
    box-shadow: 0 -4px 4px 0 rgb(0 0 0 / 4%);
    flex-shrink: 0;
    justify-content: flex-end;
  }
}
</style>
