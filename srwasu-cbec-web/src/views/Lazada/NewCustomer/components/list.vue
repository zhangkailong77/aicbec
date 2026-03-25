<template>
  <div class="page-container">
    <div class="box" style="margin-top: 20px;">
      <div style="text-align: center;">
        <h2>店铺新客券</h2>
        <span class="title">促进新买家转化</span>
      </div>
      <div class="flex" style="justify-content: center;">
        <img src="@/assets/imgs/NewCustomer.png" alt="" />
      </div>
      <div style="margin-top: 20px;text-align: center;">
        <el-button class="btn" type="primary" :icon="Plus" @click="FlashpurchaseAdd">马上创建</el-button>
      </div>
    </div>

    <div class="box" style="margin-top: 20px;">
      <h3>店铺卷列表</h3>
      <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
        <el-tab-pane label="所有状态" name="所有状态" />
        <el-tab-pane label="未开始" name="未开始" />
        <el-tab-pane label="进行中" name="进行中" />
        <el-tab-pane label="暂停" name="暂停" />
        <el-tab-pane label="已过期" name="已过期" />
      </el-tabs>
      <div class="flex">
        <el-input v-model="searchForm.sid" style="width: 400px" placeholder="营销ID" />
        <el-button size="small" type="primary" plain class="card-button" style="margin-top: 4px;margin-left: 50px;"
          @click="getList">搜索</el-button>
      </div>
      <el-table :data="tableData" style="width: 100%; margin-top: 20px;" border>
        <el-table-column prop="name" label="优惠券名称">
          <template #default="scope">
            <p>优惠券名称：{{ scope.row.name }}</p>
            <p>ID: {{ scope.row.sid }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="activity_period" label="活动时间（从领取开始计算）" width="300">
          <template #default="scope">
            <p>从 {{ scope.row.useBeginTime }}</p>
            <p>至 {{ scope.row.useEndTime }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="applicable_range" label="适用范围">
          <p>全部商品</p>
        </el-table-column>
        <el-table-column prop="claimed" label="已领取">
          <template #default="scope">
            <p>0/{{ scope.row.count }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="coupon_type" label="优惠券类型">
          <p>优惠卷</p>
        </el-table-column>
        <el-table-column prop="discount_details" label="优惠详情" width="300">
          <template #default="scope">
            <p>优惠为: ฿{{ scope.row.limitMax }}</p>
            <p>当订单金额大于等于: ฿{{ scope.row.limitMin }}</p>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template #default="scope">
            <span class="status-indicator"
              :class="{ 'status-active': scope.row.status === 0, 'status-paused': scope.row.status === 1 }"></span>
            <span v-if="scope.row.status === 1">暂停</span>
            <span v-else>进行中</span>
          </template>
        </el-table-column>
        <el-table-column prop="actions" label="操作">
          <template #default="scope">
            <p style="color: #1a71ff;cursor: pointer;" @click="editCoupon(scope.row)">编辑</p>
            <p style="color: #1a71ff;cursor: pointer;" @click="copyCoupon(scope.row)">复制</p>
            <p style="color: #1a71ff;cursor: pointer;" @click="toggleCouponStatus(scope.row)">
              {{ scope.row.status === 1 ? '激活' : '暂停' }}
            </p>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination style="margin-top: 20px;" layout="prev, pager, next, sizes" :total="total"
        @current-change="getListNo" :page-sizes="[12, 24, 48]" @size-change="getListSize"
        v-model:current-page="searchForm.pageNo" v-model:current-size="searchForm.pageSize" />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import * as AliExpressApi from '@/api/lazada/commodity'
import { Plus } from '@element-plus/icons-vue'

const activeName = ref('所有状态')
const { push } = useRouter()
const total = ref(0)
const tableData = ref([])
const searchForm = reactive({
  sid: '',
  earlyTime: '',
  pageNo: 1,
  pageSize: 12,
})

const FlashpurchaseAdd = () => {
  push({ path: '/lazada/newcustomer/add' })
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
  await AliExpressApi.toggleNewCustomerCouponStatus({ id: row.id })
  getList()
}

const getListNo = (val: number) => {
  searchForm.pageNo = val
  getList()
}

const getListSize = (val: number) => {
  searchForm.pageSize = val
  getList()
}

onMounted(async () => {
  getList()
})

const getList = async () => {
  const data = await AliExpressApi.lazadanewcustomerpage(searchForm)
  console.log(data)
  tableData.value = data.list
  total.value = data.total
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
  color: rgb(255, 127, 0);
  font-size: 22px;
}

.btn {
  width: 240px;
  height: 42px;
  border-radius: 6px;
  font-size: 20px;
}
.status-indicator {
  display: inline-block;
  width: 10px;
  height: 10px;
  border-radius: 50%;
  margin-right: 5px;
}
.status-active {
  background-color: green;
}

.status-paused {
  background-color: red;
}
</style>
