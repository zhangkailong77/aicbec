<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-09 09:25:11
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-10 14:34:57
 * @FilePath: timePicker.vue
 * @Descripttion: 
-->
<template>
  <div class="time-picker-box">
    <section class="top">
      <el-checkbox-group v-model="checkboxDataCom" size="large">
        <el-space :size="16">
          <el-checkbox-button v-for="(item, index) in weekList" :key="index" :label="item">
            {{ dateCom(item.label) }}
          </el-checkbox-button>
          <el-select v-model="selectDataCom" size="large" style="width: 240px">
            <el-option v-for="(item, index) in options" :key="index" :label="item" :value="item" />
          </el-select>
        </el-space>
      </el-checkbox-group>
    </section>
    <section class="bottom" v-if="checkboxDataCom.length > 0">
      <el-form :model="form" label-width="96px" style="max-width: 600px">
        <el-form-item :label="item.text" v-for="(item, index) in checkboxDataCom" :key="index">
          <el-space>
            <el-time-select
              v-model="item.beginTime"
              style="width: 120px"
              start="00:00"
              :max-time="item.endTime || '18:00'"
              step="00:30"
              end="23:30"
            />

            <span>to</span>
            <el-time-select
              v-model="item.endTime"
              style="width: 120px"
              start="00:00"
              :min-time="item.beginTime || '18:00'"
              step="00:30"
              end="23:30"
            />

            <span></span>
            <span></span>

            <el-text type="primary" v-if="index == 0">
              <el-icon>
                <CopyDocument />
              </el-icon>
              套用在每天
            </el-text>
          </el-space>
        </el-form-item>
      </el-form>
    </section>
  </div>
</template>

<script setup lang="ts">
import { CopyDocument } from '@element-plus/icons-vue'
const emit = defineEmits(['update:selectData', 'update:checkboxData'])

const props = defineProps({
  selectData: {
    type: String,
    default: ''
  },
  checkboxData: {
    type: Array,
    default: () => [
      {
        label: 'Sunday',
        value: 0,
        text: '星期日',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Monday',
        value: 1,
        text: '星期一',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Tuesday',
        value: 2,
        text: '星期二',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Wednesday',
        value: 3,
        text: '星期三',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Thursday',
        value: 4,
        text: '星期四',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Friday',
        value: 5,
        text: '星期五',
        beginTime: '9:00',
        endTime: '18:00'
      },
      {
        label: 'Saturday',
        value: 6,
        text: '星期六',
        beginTime: '9:00',
        endTime: '18:00'
      }
    ]
  }
})
const weekList = [
  {
    label: 'Sunday',
    value: 0,
    text: '星期日',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Monday',
    value: 1,
    text: '星期一',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Tuesday',
    value: 2,
    text: '星期二',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Wednesday',
    value: 3,
    text: '星期三',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Thursday',
    value: 4,
    text: '星期四',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Friday',
    value: 5,
    text: '星期五',
    beginTime: '9:00',
    endTime: '18:00'
  },
  {
    label: 'Saturday',
    value: 6,
    text: '星期六',
    beginTime: '9:00',
    endTime: '18:00'
  }
]
const options = [
  'GMT+8 SG/MY/PH/TW',
  'GMT+7 TH/ID/VN',
  'GMT+2 ES',
  'GMT+1 FR/PL',
  'GMT-3 BR/CL',
  'GMT-5 CO',
  'GMT-6 MX'
]

// const checkboxData = ref(weekList)
const form = ref(weekList)

// computed
const checkboxDataCom = computed({
  set: (val) => {
    emit('update:checkboxData', val)
  },
  get: () => {
    const arr = props.checkboxData

    return arr.sort((a, b) => a.value - b.value)
  }
})
const selectDataCom = computed({
  set: (val) => {
    emit('update:selectData', val)
  },
  get: () => props.selectData
})
const dateCom = computed(() => {
  return (text) => {
    return text.charAt(0)
  }
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

.time-picker-box {
  .top {
    :deep(.el-checkbox-button) {
      width: 40px;
      height: 40px;
      border-radius: 100%;
    }

    :deep(.el-checkbox-button__inner) {
      width: 40px;
      height: 40px;
      padding: 0;
      line-height: 40px;
      text-align: center;
      border-radius: 100%;
    }
  }

  .bottom {
    position: relative;
    width: 100%;
    padding: 16px;
    margin-top: 16px;
    background: #f6f6f6;

    :deep(.el-form-item) {
      margin-top: 8px;
    }
  }
}
</style>
