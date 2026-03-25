<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-05 10:58:15
 * @FilePath: tableAll.vue
 * @Descripttion: 
-->
<template>
  <div class="table-boxs">
    <el-table :data="tableData" v-loading="loading" :header-cell-style="{ backgroundColor: '#967ffe', color: '#fff' }">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column prop="maiInfo" label="卖家信息" align="center">
        <template #default="{ row }">
          <div class="maiInfo">
            <div class="column-item">
              <span class="tubiao"></span>
              <span>订单号：{{ row.id }}</span>
            </div>
            <div class="flags-box">
              <!-- <div class="img"></div> -->
              <span class="flags-title">{{ row.sellName }}</span>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="product" label="产品信息" align="center">
        <template #default="{ row }">
          <div class="maiInfo">
            <div class="column-item">
              <span>{{ row.createTime }}</span>
            </div>
            <div class="flags-box">
              <img class="img" :src="row?.product?.productSpecificationsImg" alt="" />
              <div class="flags-title">
                <p>{{ row?.product?.productName }}</p>
                <p class="color-red">USD: {{ row.orderMoney }}x1</p>
                <p>数量: 1</p>
              </div>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="orderMoney" label="订单金额" align="center">
        <template #default="{ row }">
          <span class="color-red">{{ row.orderMoney }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="outIng" label="出口/运输" align="center" />
      <el-table-column prop="status" label="状态" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.status == 0">待付款</el-tag>
          <el-tag v-else-if="row.status == 1">待支付</el-tag>
          <el-tag v-else-if="row.status == 2">待发货</el-tag>
          <el-tag v-else-if="row.status == 3">发货中</el-tag>
          <el-tag v-else-if="row.status == 4">已完成</el-tag>
          <el-tag v-else-if="row.status == 5">退款</el-tag>
          <el-tag v-else-if="row.status == 6">丢件</el-tag>
          <el-tag v-else-if="row.status == 7">退货</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="{ row }">
          <el-button color="#7e4afb" plain @click="delOrder(row)">删除订单</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="pagination m-t-20px">
      <el-pagination background layout="total, sizes, prev, pager, next, jumper" :page-sizes="[10, 20, 30, 40]" v-model:current-page="searchForm.pageNo" v-model:page-size="searchForm.pageSize" :total="total" prev-text="上一页" next-text="下一页" @current-change="getTableData" @size-change="getTableData" />
    </div>
  </div>
</template>
<script setup lang="ts">
import { page as orderPage, PageFace, del } from '@/api/B2B/order/index'
import { get as baseinfoGet } from '@/api/B2B/baseinfo/index'
import { ElMessageBox } from 'element-plus'

const searchForm = ref<PageFace>({
  pageNo: 1,
  pageSize: 10,
  orderNo: '',
  status: ''
})

const emit = defineEmits(['load'])
const loading = ref(false)
const total = ref<number>(0)
const tableData = ref<any>([])
const getTableData = async () => {
  loading.value = true
  const res = await orderPage(searchForm.value)
  for (const item of res.list) {
    await getProduction(item);
  }
  tableData.value = res.list
  total.value = res.total
  loading.value = false

}

const getProduction = async (item) => {
  const res = await baseinfoGet({ id: item.productId })
  if (res && res.productSpecificationsImg) {
    res.productSpecificationsImg = res.productSpecificationsImg.split(',')[0]
  }
  item.product = res
}

const props = defineProps<{
  status: string | number
}>()

// 监听status,如果值改变则请求数据
watch(() => props.status, () => {
  searchForm.value.status = String(props.status)
  getTableData()
})


const delOrder = async (row) => {
  ElMessageBox.confirm('此操作将永久删除该订单, 是否继续?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    await del({ id: row.id })
    getTableData()
  }).catch(() => {
    console.log('取消删除')
  })

}

onMounted(() => {
  getTableData()
})
</script>

<style lang="less" scoped>
.table-boxs {
  width: 100%;

  :deep(.el-table) {
    thead th {
      background-color: #967ffe !important;
    }
  }

  .maiInfo {
    width: 100%;
    display: flex;
    flex-direction: column;

    .column-item {
      height: 50px;
      width: 100%;
      font-size: 12px;
      color: #666;
      display: flex;
      align-items: center;

      .tubiao {
        width: 10px;
        height: 10px;
        // background-color: #666;
      }
    }

    .flags-box {
      height: 70px;
      width: 100%;
      display: flex;
      align-items: center;

      .img {
        width: 90px;
        height: 100%;
        object-fit: contain;
      }

      .flags-title {
        padding-left: 30px;

        p {
          margin: 5px 0;
          text-align: left;
        }
      }
    }
  }
}

.flex-center {
  display: flex;
  align-items: center;
}

.pagination {
  width: 100%;
}

.color-red {
  color: #ff7519;
}
</style>
