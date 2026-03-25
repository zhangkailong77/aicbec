<template>
  <div class="advertisement">
    <div class="navTitle">
      <ul>
        <li @click="activeClick(1)" :class="{ active: activeTab === 'table1' }">广告活动</li>
        <li @click="activeClick(2)" :class="{ active: activeTab === 'table2' }">优惠券</li>
      </ul>
    </div>
    <div v-if="activeTab === 'table1'">
      <div class="advert-header">
        <div class="search-div">
          <el-input class="input" v-model="activityVal" placeholder="输入广告活动名称进行搜索" />
          <div class="btn" @click="activitySearch">搜索</div>
        </div>
        <div class="advert-head-btn">
          <div class="advert-create" @click="createAnAd">创建广告活动</div>
          <div class="advert-delete" @click="batchActivity">批量删除</div>
        </div>
      </div>
      <div class="table">
        <el-table :data="tableData" style="width: 100%" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" @selection-change="activitySelectionChange">
          <el-table-column type="selection" />
          <el-table-column prop="title" label="广告活动名称" width="180" />
          <el-table-column prop="startTime" label="开始时间" width="180" />
          <el-table-column prop="endTime" label="结束时间" />
          <el-table-column prop="type" label="类型">
            <template #default="scope">
              <div>{{ scope.row.type == 0 ? '否定类型' : '非否定类型' }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="keyword" label="主关键词" />
          <el-table-column prop="dailyBudget" label="预算" />
          <el-table-column prop="address" label="操作">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="activityDetail(scope.row.id)">查看详情</el-button>
              <el-button link type="primary" size="small" @click="delDetail(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="elPagination">
        <el-pagination v-model:current-page="currentPage1" v-model:page-size="pageSize1" :small="small1" prev-text="上一页" next-text="下一页" :disabled="disabled1" :background="background1" layout="prev, pager, next, jumper" :total="activityTotal" @current-change="activityCurrentChange" />
      </div>
    </div>

    <div v-else-if="activeTab === 'table2'">
      <div class="advert-header">
        <div class="search-div">
          <el-input class="input" v-model="couponVal" placeholder="输入优惠券名称进行搜索" />
          <div class="btn" @click="couponSearch">搜索</div>
        </div>
        <div class="advert-head-btn">
          <div class="advert-create" @click="createCoupons">创建优惠券</div>
          <div class="advert-delete" @click="batchcoupons">批量删除</div>
        </div>
      </div>
      <div class="table">
        <el-table :data="tableData1" style="width: 100%" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" @selection-change="couponSelectionChange">
          <el-table-column type="selection" />
          <el-table-column prop="name" label="优惠券活动名称" width="180" />
          <el-table-column prop="startTime" label="开始时间" width="180" />
          <el-table-column prop="endTime" label="结束时间" />
          <el-table-column prop="discountType" label="类型">
            <template #default="scope">
              <div>{{ scope.row.discountType == 1 ? '现金折扣' : '百分比折扣' }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="keyword" label="关键词" />
          <el-table-column prop="budget" label="预算" />
          <el-table-column prop="address" label="操作">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="couponDetail(scope.row.id)">查看详情</el-button>
              <el-button link type="primary" size="small" @click="couponDel(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="elPagination">
        <el-pagination v-model:current-page="currentPage2" v-model:page-size="pageSize2" :small="small2" prev-text="上一页" next-text="下一页" :disabled="disabled2" :background="background2" layout="prev, pager, next, jumper" :total="couponTotal" @current-change="couponCurrentChange" />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup name="Advertisement">
import { RouterLink, RouterView } from 'vue-router'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import {
  advertisesPage,
  couponsPage,
  advertisesDelete,
  couponDelete,
  couponsDelete,
  advertisesIdsDelete,
  getSellerId
} from '@/api/amazon/index.ts'

const activeTab = ref('table1') // 默认展示第一个表格
const router = useRouter()
const activityVal = ref('') //广告活动搜索
const couponVal = ref('') //优惠券搜索
const tableData = ref([])
const tableData1 = ref([])
const currentPage1 = ref(1)
const pageSize1 = ref(10)
const small1 = ref(false)
const background1 = ref(false)
const disabled1 = ref(false)
const activityTotal = ref() //广告活动总页数
const currentPage2 = ref(1)
const pageSize2 = ref(10)
const small2 = ref(false)
const background2 = ref(false)
const disabled2 = ref(false)
const couponTotal = ref() //优惠券总页数
const activitySelection = ref() //广告活动选择
const couponSelection = ref() //优惠券选择


async function activityList(val) {
  try {
    //广告活动列表
    const result = await advertisesPage({
      pageNo: val || currentPage1.value,
      pageSize: pageSize1.value,
      sellerId: getSellerId()
    })
    tableData.value = result.list
    activityTotal.value = result.total
    console.log('222', result)
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

//优惠券列表
async function couponsList(val) {
  try {
    const res = await couponsPage({
      pageNo: val || currentPage2.value,
      pageSize: pageSize2.value,
      sellerId: getSellerId()
    })
    tableData1.value = res.list
    console.log('333', tableData1.value)
    couponTotal.value = res.total
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  //广告和优惠券分页
  activityList()
  couponsList()
})

//广告活动搜索
const activitySearch = async () => {
  const result = await advertisesPage({
    pageNo: currentPage1.value,
    pageSize: pageSize1.value,
    title: activityVal.value
  })
  tableData.value = result.list
  activityTotal.value = result.total
}

//优惠券搜索
const couponSearch = async () => {
  const res = await couponsPage({
    pageNo: currentPage2.value,
    pageSize: pageSize2.value,
    name: couponVal.value
  })
  tableData1.value = res.list
  couponTotal.value = res.total
}

//广告活动分页
const activityCurrentChange = async (val: number) => {
  activityList(val)
}

//优惠券分页
const couponCurrentChange = async (val: number) => {
  couponsList(val)
}

const activeClick = (e) => {
  if (e == 1) {
    activeTab.value = 'table1'
  } else {
    activeTab.value = 'table2'
  }
}

//广告详情
const activityDetail = (e) => {
  router.push({
    path: '/amazon/advert',
    query: { id: e }
  })
}
//广告活动选择
const activitySelectionChange = (e) => {
  activitySelection.value = e
}

//优惠券选择
const couponSelectionChange = (e) => {
  couponSelection.value = e
}

//广告活动删除
const delDetail = async (e) => {
  console.log(activitySelection.value)
  if (!activitySelection.value) {
    ElMessage.error('请选择需要删除的活动')
    return
  }
  const result = await advertisesDelete({ id: e })
  if (result) {
    ElMessage.success('操作成功')
    setTimeout(() => {
      activityList()
    }, 1000)
  }
}

//广告活动批量删除 advertisesIdsDelete
const batchActivity = async (e) => {
  if (!activitySelection.value) {
    ElMessage.error('请至少选择一个需要删除的活动')
    return
  } else {
    const arr = activitySelection.value.map((item) => `ids=${item.id}`)
    const result = await advertisesIdsDelete(arr.join('&'))
    if (result) {
      ElMessage.success('操作成功')
      setTimeout(() => {
        activityList()
      }, 1000)
    }
  }
}

//优惠券详情
const couponDetail = (e) => {
  router.push({
    path: '/amazon/advertCoupon',
    query: { id: e }
  })
}

//优惠券删除
const couponDel = async (e) => {
  if (!couponSelection.value) {
    ElMessage.error('请选择需要删除的优惠券')
    return
  }
  const result = await couponDelete({ id: e })
  if (result) {
    ElMessage.success('操作成功')
    setTimeout(() => {
      couponsList()
    }, 500)
  }
}

//批量删除优惠券
const batchcoupons = async (e) => {
  if (!couponSelection.value) {
    ElMessage.error('请至少选择一个需要删除的优惠券')
    return
  } else {
    const arr = couponSelection.value.map((item) => `ids=${item.id}`)
    const result = await couponsDelete(arr.join('&'))
    if (result) {
      ElMessage.success('操作成功')
      setTimeout(() => {
        couponsList()
      }, 1000)
    }
  }
}

//创建广告活动
const createAnAd = () => {
  router.push('/amazon/createAnAd')
}

//创建优惠券
const createCoupons = () => {
  router.push('/amazon/createCoupons')
}
</script>

<style scoped>
.advertisement {
  padding: 30px;
}

.navTitle ul {
  display: flex;
  padding-left: 0;
  list-style: none;
}

.navTitle ul li {
  margin-right: 30px;
  font-size: 13px;
  color: #666;
  cursor: pointer;
}

.navTitle ul li.active {
  color: #000 !important;
}

.advert-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.search-div {
  display: flex;
}

.search-div .input {
  width: 300px;
}

.search-div .input ::v-deep .el-input__wrapper {
  border-radius: 0 !important;
}

.search-div .btn {
  width: 80px;
  font-size: 13px;
  line-height: 28px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
}

.advert-head-btn {
  display: flex;
  font-size: 12px;
}

.advert-head-btn div {
  width: 100px;
  height: 30px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
}

.advert-create {
  background: #f7c24e;
}

.advert-delete {
  margin-left: 20px;
  background: #e3e3e3;
}

.table {
  width: 100%;
  margin-top: 30px;
}

.elPagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
