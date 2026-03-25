<template>
  <div>
    <div class="dataper">
      <div class="dataper-header">
        <div class="dataper-range">
          <p class="txt">显示以下范围的订单：</p>
          <el-date-picker v-model="startDate" type="date" placeholder="选择开始日期" :default-value="new Date(2010, 9, 1)" />
          <span>To</span>
          <el-date-picker v-model="endDate" type="date" placeholder="选择结束日期" :default-value="new Date(2010, 9, 1)" />
          <div class="update">更新</div>
        </div>
        <div class="dataper-range">
          <p class="txt">订单配送方：</p>
          <el-select v-model="value" class="m-2" placeholder="Select" size="large">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </div>
      </div>
      <div class="dataper-container">
        <div class="div">
          <div class="div-title"></div>
          <el-table :data="tableData" style="width: 100%" :cell-style="{ textAlign: 'center' }"
            :header-cell-style="{ textAlign: 'center' }">
            <el-table-column prop="date" label="日期范围" />
            <el-table-column prop="order" label="总订单数" />
            <el-table-column prop="delivery" label="配送前取消" />
            <el-table-column prop="delivery" label="近期货件" />
          </el-table>
        </div>
        <div class="div">
          <div class="div-title">订单缺失率</div>
          <el-table :data="tableData" style="width: 100%" :cell-style="{ textAlign: 'center' }"
            :header-cell-style="{ textAlign: 'center' }">
            <el-table-column prop="date" label="有缺陷的总订单" />
            <el-table-column prop="order" label="负面反馈" />
            <el-table-column prop="delivery" label="亚马逊商城交易保障索赔" />
            <el-table-column prop="delivery" label="信用卡拒付索赔" />
          </el-table>
        </div>
      </div>
    </div>
    <p class="tisp">请注意：整合的报告每天计算并记录一次，这个页面上最近订单的报告至少是24小时前的数据。
      此信息仅用于帮助您了解并改善您的业务，请不要用这些信息来进行任何财务决定。</p>
    <div class="elPagination">
      <el-pagination v-model:current-page="currentPage3" v-model:page-size="pageSize3" :small="small" :disabled="disabled"
        :background="background" layout="prev, pager, next, jumper" :total="10" @size-change="handleSizeChange"
        @current-change="handleCurrentChange" />
    </div>  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

const startDate = ref()
const endDate = ref()
const value = ref('Option1')

const options = [
  { value: 'Option1', label: '全部' },
  { value: 'Option2', label: '亚马逊' },
  { value: 'Option3', label: 'FBA' }
]

const tableData = [
  {
    date: '2018-9-1-2018-9-1',
    order: '5',
    delivery: '0%'
  },
  {
    date: '2018-9-1-2018-9-1',
    order: '5',
    delivery: '0%'
  }
]

const currentPage3 = ref(1)
const pageSize3 = ref(100)
const small = ref(false)
const background = ref(false)
const disabled = ref(false)

const handleSizeChange = (val: number) => {
  console.log(`${val} items per page`)
}
const handleCurrentChange = (val: number) => {
  console.log(`current page: ${val}`)
}
</script>

<style scoped>
.dataper {
  margin-top: 30px;
  border: 1px solid #d1d1d1;
}

.dataper-header {
  padding: 10px 30px;
}

.dataper-range {
  display: flex;
  flex-direction: row;
  align-items: center;
}

.dataper-range .txt {
  font-size: 12px;
}

.dataper-range span {
  margin: 0 20px;
  font-size: 12px;
}

.dataper-range .update {
  width: 50px;
  height: 30px;
  margin-left: 20px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  background: #f7c24e;
  border-radius: 3px;
}

.dataper-container {
  display: flex;
}

.dataper-container .div {
  flex: 1;
  border: 1px solid #d1d1d1;
}

.dataper-container .firstdiv {
  border-right: 1px solid #d1d1d1;
}

.div-header {
  background: #f3f3f5;
}

.div-title {
  height: 40px;
  font-size: 12px;
  line-height: 40px;
  text-align: center;
}

.tisp {
  font-size: 12px;
}

.elPagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
