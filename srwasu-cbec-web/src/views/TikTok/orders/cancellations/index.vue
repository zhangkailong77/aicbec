<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-23 11:22:22
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="color-b font-b m-b-20" style="font-size: 28px">Manage Cancellations</div>
    <el-affix :offset="62">
      <el-card shadow="never" class="m-b-10">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="All" name="all" />
          <el-tab-pane label="To Process" name="Process" />
          <el-tab-pane label="Completed" name="Completed" />
          <el-tab-pane label="Closed" name="Closed" />
        </el-tabs>

        <div class="flex-box m-b-10" v-if="activeTab == 'Process'">
          Urgent:  <el-button class="m-l-10" color="#eee">To respond within 24 hours</el-button>
        </div>

        <div class="flex-box m-b-10" v-if="activeTab == 'Completed'">
          <el-button color="#eee">Timeout auto-approved</el-button>
          <el-button color="#eee">Policy-related auto-approved</el-button>
          <el-button color="#eee">Seller self-handled</el-button>
        </div>

        <div class="flex-box flex-al-s flex-jc-sb">
          <el-input
class="m-r-10" :suffix-icon="Search"
            placeholder="Search using return order ID , order ID, or return tracking number" />

          <el-date-picker
type="daterange" v-model="timePicker" :disabled-date="disabledDate" format="YYYY/MM/DD"
            value-format="YYYY/MM/DD" start-placeholder="From" end-placeholder="To" />

          <el-button class="m-l-10 m-r-10" color="#eee" :icon="StarFilled" />

          <el-select clearable placeholder="Sort by" class="m-b-10" style="width: 150px">
            <el-option label="Time Updated (oldest first)" value="oldest" />
            <el-option label="Time Updated (newest first)" value="newest" />
            <el-option label="Refund Total (lowest first)" value="lowest" />
            <el-option label="Refund Total (highest first)" value="highest" />
          </el-select>
        </div>
      </el-card>
    </el-affix>


    <el-card shadow="never">
      <div class="flex-box">
        <span class="m-r-10 color-b font-14 font-b-500">7417 cancellation orders filtered</span>
        <el-button color="#eee">Export Orders</el-button>
        <el-button color="#eee">Export History</el-button>
      </div>
    </el-card>

    <TikToklColumnTabe />

  </div>
</template>

<script lang="ts" setup>
import TikToklColumnTabe from '@/views/TikTok/components/TikToklColumnTabe.vue'
import { StarFilled, Search } from '@element-plus/icons-vue'
import { ref, reactive, onMounted } from 'vue'

let activeTab = ref('all')

let timePicker = ref([])
//时间选择器禁用
const disabledDate = (datetime) => {
  const date = +new Date(datetime)
  const newDate = +new Date().setHours(0, 0, 0, 0)
  if (date > newDate) {
    return true
  } else {
    return false
  }
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');
</style>
