<template>
  <div class="inventory">
    <div class="inventory-header">
      <div class="inventory-header-content">
        <div class="header-content-head">
          <div class="div">
            <div class="txt">物流订单号:</div>
            <el-input class="input" v-model="logistics" placeholder="请输入内容" />
          </div>
          <div class="div">
            <div class="txt">下单时间:</div>
            <el-date-picker class="input" v-model="orderTime" type="daterange" :disabled-date="disabledDate" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD HH:mm:ss" />
          </div>
          <div class="div">
            <div class="txt">物流类型:</div>
            <el-select class="input" v-model="logisticsType" placeholder="请选择" size="large">
              <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </div>
        </div>
        <div class="header-content-head head-content">
          <div class="div">
            <div class="txt">订单状态:</div>
            <el-select v-model="orderStatus" class="input" placeholder="请选择" size="large">
              <el-option v-for="item in orderOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </div>
          <div class="div">
            <div class="txt">审核状态:</div>
            <el-select v-model="examineStatus" class="input" placeholder="请选择" size="large">
              <el-option v-for="item in examine" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </div>
        </div>
      </div>
      <div class="btn-box">
        <div class="btn search" @click="search">查询</div>
        <div class="btn empty" @click="clear">清空</div>
      </div>
    </div>
    <div class="inventory-foter">
      <div class="table">
        <el-table :data="tableData" style="width: 100%" border :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" :pager="true" :page-size="1">
          <el-table-column prop="orderNumber" label="物流订单号" show-overflow-tooltip />
          <el-table-column prop="orderType" label="物流类型" width="120">
            <template #default="scope">
              <span v-if="scope.row.logisticsType == 0">亚马逊配送</span>
              <span v-if="scope.row.logisticsType == 1">卖家自己配送</span>
            </template>
          </el-table-column>
          <el-table-column label="始发地">

            <template #default="scope">
              <span>{{ `${scope.row.originCountry}${scope.row.originProvince}` }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="destination" label="目的地">

            <template #default="scope">
              <span>{{ `${scope.row.destinationCountry}${scope.row.destinationProvince}` }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="orderPlacer" label="下单人" />
          <el-table-column prop="createTime" label="下单日期" />
          <el-table-column prop="orderType" label="订单状态">

            <template #default="scope">
              <span v-if="scope.row.orderType == 1">待确认</span>
              <span v-if="scope.row.orderType == 2">待支付</span>
              <span v-if="scope.row.orderType == 3">待发货</span>
              <span v-if="scope.row.orderType == 4">待收货</span>
              <span v-if="scope.row.orderType == 5">确认收货</span>
            </template>
          </el-table-column>
          <el-table-column prop="auditStatus" label="修改审核状态">

            <template #default="scope">
              <span v-if="scope.row.auditStatus == 0">未审核</span>
              <span v-if="scope.row.auditStatus == 1">已审核</span>
            </template>
          </el-table-column>
          <el-table-column prop="ladingStatus" label="提单状态">

            <template #default="scope">
              <span v-if="scope.row">未完成</span>
            </template>
          </el-table-column>
          <el-table-column label="操作">

            <template #default="scope">
              <span v-if="scope.row.orderType == 1">
                <el-button link type="primary" size="small" @click="confirmOrder(scope.row, 1)">确认订单</el-button>
              </span>
              <span v-if="scope.row.orderType == 2">
                <el-button link type="primary" size="small" @click="collection(scope.row, 1)">催收款</el-button>
              </span>
              <span v-if="scope.row.orderType == 3">
                <el-button link type="primary" size="small" @click="sendGoods(scope.row, 1)">立即发货</el-button>
              </span>
              <span v-if="scope.row.orderType == 4">
                <el-button link type="primary" size="small" @click="confirmReceive(scope.row, 1)">确认收货</el-button>
              </span>
              <span v-if="scope.row.orderType == 5">
                <el-button link type="primary" size="small" @click="delOrder(scope.row, 1)">删除订单</el-button>
              </span>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="elPagination">
        <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize" prev-text="上一页" next-text="下一页" :small="small" :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="total" @current-change="handleCurrentChange" />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { ElNotification, ElScrollbar, ElMessage } from 'element-plus'
import { ordersPage, ordersUpdate, ordersDelete, getSellerId } from '@/api/amazon/index.ts'
const logistics = ref('') //物流单号
const orderTime = ref('') //下单时间
const logisticsType = ref('') //物流状态
const orderStatus = ref('') //订单状态
const examineStatus = ref('') //审核状态
const tableData = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const small = ref(false)
const background = ref(false)
const disabled = ref(false)
const info = ref()
const total = ref()
//物流类型
const options = [
  { value: '', label: '全部' },
  { value: '0', label: '亚马逊配送' },
  { value: '1', label: '卖家配送' }
]
//订单状态
const orderOptions = [
  { value: '0', label: '全部' },
  { value: '1', label: '待确认' },
  { value: '2', label: '待支付' },
  { value: '3', label: '待发货' },
  { value: '4', label: '发货中' },
  { value: '5', label: '已完成' }
]
//审核状态
const examine = [
  { value: '', label: '全部' },
  { value: '0', label: '待审核' },
  { value: '1', label: '已完成' }
]

const disabledDate = (time: Date) => {
  return time.getTime() > Date.now()
}

async function init(val) {
  try {
    const result = await ordersPage({
      pageNo: val || currentPage.value,
      pageSize: pageSize.value,
      sellerId: getSellerId()
    })
    tableData.value = result.list
    total.value = result.total
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  init()
})
//查询
const search = async () => {
  const result = await ordersPage({
    pageNo: currentPage.value,
    pageSize: pageSize.value,
    orderNumber: logistics.value,
    createTime: orderTime.value,
    logisticsType: logisticsType.value,
    orderType: orderStatus.value,
    auditStatus: examineStatus.value,
    sellerId: getSellerId()
  })
  tableData.value = result.list
  total.value = result.total
}

//清空
const clear = () => {
  logistics.value = '' //物流单号
  orderTime.value = '' //下单时间
  logisticsType.value = '' //物流状态
  orderStatus.value = '' //订单状态
  examineStatus.value = '' //审核状态
  init()
}

async function orderOperate(e) {
  try {
    const result = await ordersUpdate({
      id: e.id,
      orderType: e.orderType + 1
    })
    if (result) {
      ElMessage.success({ message: '操作成功' })
      init()
    }
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

//确认订单
const confirmOrder = async (e) => {
  orderOperate(e)
}

//催收款
const collection = async (e) => {
  orderOperate(e)
}

//立即发货
const sendGoods = async (e) => {
  orderOperate(e)
}

//确认收货
const confirmReceive = async (e) => {
  orderOperate(e)
}

//删除订单
const delOrder = async (e) => {
  if (e.orderType == 5) {
    const result = await ordersDelete({ id: e.id })
    if (result) {
      ElMessage.success({ message: '操作成功' })
      init()
    }
  }
}

//分页
const handleCurrentChange = async (val: number) => {
  init(val)
}
</script>

<style scoped>
.inventory {
  padding: 0 40px;
}

.inventory-header {
  display: flex;
  height: 120px;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.inventory-header-content {
  padding: 15px 30px;
  background: #f3f3f5;
  box-sizing: border-box;
  flex: 1;
}

.btn-box {
  display: flex;
  width: 200px;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.btn-box .btn {
  width: 100px;
  height: 30px;
  font-size: 13px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  border-radius: 100px;
}

.btn-box .search {
  background: #febd69;
}

.btn-box .empty {
  margin-top: 15px;
  background: #e0e0e0;
}

.header-content-head {
  display: flex;
}

.header-content-head .div {
  display: flex;
  align-items: center;
}

.header-content-head .div ::v-deep .input {
  width: 200px;
  margin-right: 20px;
}

.header-content-head .div .txt {
  width: 80px;
  margin-right: 10px;
  font-size: 13px;
}

.header-content-head .div .input {
  width: 220px;
  margin-right: 20px;
}

.head-content {
  margin-top: 10px;
}

.inventory-foter {
  margin-top: 30px;
}

.table {
  width: 100%;
}

.elPagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
