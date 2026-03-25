<template>
  <div class="page-container">
    <div class="box" style="margin-top: 20px;">
      <div style="text-align: center;">
        <h2>商家包邮活动</h2>
        <span class="title">通过向顾客提供邮费补贴来增加销量</span>
      </div>
      <div class="flex" style="justify-content: center;">
        <img src="@/assets/imgs/FreeShipping.png" alt=""/>
      </div>
      <div style="margin-top: 20px; text-align: center;">
        <el-button class='btn' type="primary"  @click="FlashpurchaseAdd">马上创建</el-button>
      </div>    
    </div>
    
    <div class="box" style="margin-top: 20px;">
      <h3>包邮列表</h3>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="所有状态" name="所有状态"/>
        <el-tab-pane label="未开始" name="未开始"/>
        <el-tab-pane label="进行中" name="进行中"/>
        <el-tab-pane label="暂停" name="暂停"/>
        <el-tab-pane label="已过期" name="已过期"/>
      </el-tabs>
      <div class="flex">
        <el-input v-model="searchForm.sid" style="width: 400px" placeholder="营销ID"/>
        <el-button size="small" type="primary" plain class="card-button" style="margin-top: 4px; margin-left: 50px;" @click="getList">搜索</el-button>
      </div>
      <el-table :data="tableData" style="width: 100%; margin-top: 20px;" border>
        <el-table-column prop="name" label="活动名称">
          <template #default="scope">
            <p>{{ scope.row.name }}</p>
            <p>ID: {{ scope.row.sid }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="activity_period" label="活动时间" width="300">
          <template #default="scope">
            <p>从 {{ scope.row.useBeginTime }}</p>
            <p>至 {{ scope.row.useEndTime }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="applicable_range" label="邮费补贴适用范围">
          
            <p>全部商品</p>
          
        </el-table-column>
        <el-table-column prop="area" label="区域">
          <template #default="scope">
            <p>{{ scope.row.area === 1 ? '所有地区' : '部分区域' }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="budget_usage" label="预算使用情况">
          <template #default="scope">
            <p>{{ scope.row.budgetType === 1 ? '无预算上限' : `预算金额: ฿${scope.row.budgetAmount}` }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="subsidy_details" label="邮费补贴详情" width="300">
          <template #default="scope">
            <p>{{ scope.row.subsidyType === 1 ? '全部包邮' : `部分包邮，单笔订单最多补贴邮费金额: ฿${scope.row.maxSubsidy}` }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template #default="scope">
            <span :style="{ color: getStatusColor(scope.row.status, scope.row.useBeginTime, scope.row.useEndTime) }">●</span>
            <span v-if="scope.row.status === 1" style="color: red;">暂停</span>
            <span v-else-if="new Date() < new Date(scope.row.useBeginTime)" style="color: gray;">未开始</span>
            <span v-else-if="new Date() > new Date(scope.row.useEndTime)" style="color: gray;">已过期</span>
            <span v-else style="color: green;">进行中</span>
          </template>
        </el-table-column>
        <el-table-column prop="actions" label="操作">
          <template #default="scope">
            <p style="color: #1a71ff; cursor: pointer;" @click="editCoupon(scope.row)">编辑</p>
            <p style="color: #1a71ff; cursor: pointer;" @click="copyCoupon(scope.row)">复制</p>
            <p v-if="scope.row.status !== 1 && new Date() > new Date(scope.row.useBeginTime) && new Date() < new Date(scope.row.useEndTime)" style="color: #1a71ff; cursor: pointer;" @click="toggleCouponStatus(scope.row)">
              {{ scope.row.status === 1 ? '激活' : '暂停' }}
            </p>
            <p v-if="scope.row.status === 1" style="color: #1a71ff; cursor: pointer;" @click="toggleCouponStatus(scope.row)">
              激活
            </p>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination style="margin-top: 20px;" layout="prev, pager, next, sizes" :total="total" @current-change="getListNo" :page-sizes="[12, 24, 48]" @size-change="getListSize" v-model:current-page="searchForm.pageNo" v-model:current-size="searchForm.pageSize"/>
    </div>
  </div>
</template>

<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const activeName = ref('所有状态')
const { push } = useRouter()
const total = ref(0)
const tableData = ref([])
const FlashpurchaseAdd = () => {
  push({ path: "/lazada/FreeShipping/add" })
}
const searchForm = reactive({
  sid: '',
  earlyTime: '',
  pageNo: 1,
  pageSize: 12,
})
const getListNo = (val: number) => {
  searchForm.pageNo = val
  getList()
}
const getListSize = (val: number) => {
  searchForm.pageSize = val
  getList()
}

const getStatusColor = (status: number, useBeginTime: string, useEndTime: string) => {
  if (status === 1) return 'red'
  if (new Date() < new Date(useBeginTime)) return 'gray'
  if (new Date() > new Date(useEndTime)) return 'gray'
  return 'green'
}

/** 初始化 **/
onMounted(async () => {
  getList()
})
const getList = async () => {
  const data = await AliExpressApi.lazadaFreeShippingPage(searchForm)
  console.log(data.list)
  tableData.value = data.list
  total.value = data.total
}
const editCoupon = (row) => {
  console.log('编辑优惠券', row)
  // 跳转到编辑页面
}
const copyCoupon = (row) => {
  console.log('复制优惠券', row)
  // 实现复制优惠券的逻辑
}
const toggleCouponStatus = async (row) => {
  await AliExpressApi.toggleFreeShippingStatus({ id: row.id })
  getList()
}
</script>

<style scoped lang="less">
.page-container {
  max-width: 1800px;
  width: 100%;
  margin: 0 auto;
}
.box {
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
p {
  font-size: 14px;
  margin-top: 6px;
  margin-bottom: 6px;
}
.tableImgTextIcon {
  margin-left: 4px;
  position: relative;
  top: 8px;
  margin-right: 10px;
}
.title {
  font-size: 22px;
}
.btn {
  width: 240px;
  height: 42px;
  border-radius: 6px;
  font-size: 20px;
}
</style>
