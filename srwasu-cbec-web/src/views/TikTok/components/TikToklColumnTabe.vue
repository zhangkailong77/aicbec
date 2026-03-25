<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-17 10:05:32
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-23 11:21:51
 * @FilePath: TikToklColumnTabe.vue
 * @Descripttion: 
-->

<template>
  <div class="tabel-column">
    <el-affix :offset="155 || 200">
      <div class="table-header">
        <div class="header-item" style="width: 30%">Return Order ID</div>
        <div class="header-item" style="width: 20%">Order ID</div>
        <div class="header-item" style="width: 15%">Reason for cancellation</div>
        <div class="header-item text-a-c" style="width: 10%">Total Refund</div>
        <div class="header-item" style="width: 10%">Status</div>
        <div class="header-item" style="width: 15%">Action</div>
      </div>
    </el-affix>

    <div class="tabel-item" v-for="(item, index) in orderlist" :key="index">

      <div class="item-header">
        <div class="flex-box">
          <div class="flex-box m-r-10 color-b font-b hover-pointer copy-text" @click="copyContext(item.orderNumber)">
            {{ item.orderNumber }}
            &nbsp;<el-icon color="#0000008c">
              <CopyDocument />
            </el-icon>
          </div>
          <div class="flex-box color-c font-b-500">{{ item.owner }}
            &nbsp;<el-icon color="#009995">
              <ChatDotSquare />
            </el-icon>
          </div>
        </div>
        <div class="flex-box">
          <span class="m-l-5">{{ item.createTime }}</span>
          <el-icon color="#0000008c" size="20">
            <StarFilled />
          </el-icon>
        </div>
      </div>

      <!-- 产品基本信息 -->
      <div class="item-content">
        <div class="content-item flex-box" style="width: 30%">
          <img :src="item.tikTokProductDO.productImages.split(',')[0] || ''" style="width: 50px;height: 50px;margin-right: 10px" />
          <div>
            <div class="flex-box flex-jc-sb" style="width: 100%">
              <el-tooltip placement="top" :content="item.tikTokProductDO.productName">
                <div class="flex-box font-14 color-b font-b-500" style="width: 240px">
                  <el-text truncated>
                    {{ item.tikTokProductDO.productName }}
                  </el-text>
                </div>
              </el-tooltip>
              <div style="width: max-content"> x1</div>
            </div>
            <div class="font-12 color-c font-b-500">{{ item.tikTokProductDO.brand || 'Default' }}</div>
            <el-text truncated>
              <el-tooltip placement="top" :content="item.tikTokProductDO.SKU || ''">
                <div class="font-12 color-c font-b-500">Seller SKU: {{ item.tikTokProductDO.SKU || '' }}</div>
              </el-tooltip>
            </el-text>
          </div>
        </div>

        <!-- 产品订单id -->
        <div class="content-item" @click="copyContext(item.orderNumber)" style="width: 20%">
          <div class="font-14 font-b-500 color-g hover-pointer copy-text">
            {{ item.orderNumber }}
            &nbsp;<el-icon color="#0000008c">
              <CopyDocument />
            </el-icon>
          </div>
          <div v-if="item.status == 2" class="flex-box color-r font-12 font-b-500" style="margin-top: 10px;">
            <div>Returned to shipper</div>
            <el-tooltip placement="top" content="The package was returned to the seller and successfully delivered.">
              <el-icon color="#0000008c">
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </div>
        </div>

        <!-- 原因 -->
        <div class="content-item" style="width: 15%">
          <el-tooltip placement="top" :content="item.reason">
            <div class="font-14 color-b font-b-500">
              <el-text truncated>
                {{ item.reason }}
              </el-text>
            </div>
          </el-tooltip>
        </div>

        <!-- 退款金额 -->
        <div class="content-item" style="width: 10%">
          <div class="m-b-10 text-a-e"> -- </div>
          <div class="font-12 color-c font-b-500 text-a-e">Cash on Delivery</div>
        </div>

        <!-- 状态 -->
        <div class="content-item" style="width: 10%">
          <el-tag class="m-b-10" type="success">{{ orderStatus(item.status) }}</el-tag>
          <div class="font-12 color-b font-b-500" v-if="item.status == 1">Request Canceling</div>
          <div class="font-12 color-b font-b-500" v-if="item.status == 2">Request rejected</div>
          <div class="font-12 color-b font-b-500" v-if="item.status == 3">Request canceled</div>
        </div>

        <!-- 操作 -->
        <div class="content-item" style="width: 15%">
          <el-button color="#009995" style="width: 60%">Add note</el-button>
          <el-popover placement="bottom-end" trigger="hover" :width="200" v-if="item.status == 1">
            <template #reference>
              <el-button color="#009995" :icon="ArrowDown" />
            </template>
            <div>
              <div class="btn-style" @click="orderUpdate(item, 2)">Reject</div>
              <div class="btn-style" @click="orderUpdate(item, 3)">Cancel</div>
            </div>
          </el-popover>
        </div>
      </div>

    </div>

    <el-pagination
style="justify-content: flex-end;margin-top: 20px;" :total="40" :page-sizes="[10, 20, 50]"
      layout="prev, pager, next, sizes" />
  </div>
</template>

<script lang="ts" setup>
import { QuestionFilled, MoreFilled, Search, Filter, RefreshLeft, Sort, Download, ArrowDown } from '@element-plus/icons-vue'
import { ref, reactive, onMounted } from 'vue'
import { reqOrders, updateOrder } from '@/api/tiktok/orders'

onMounted(() => {
  getOrders()
})

const params = reactive({
  pageNo: 1,
  pageSize: 10,
})
const orderlist = ref<any>([])
const getOrders = async () => {
  const { list } = await reqOrders(params)
  if (list && list.length) {
    orderlist.value = list.filter(item => { return item.cancelFlag !== null })
    console.log(orderlist.value)
  }
}

const orderUpdate = async (item, status) => {
  item.status = status
  await updateOrder(item)
  ElMessage({
    message: 'Success.',
    type:'success',
  })
  getOrders()
}

const orderStatus = (status) => {
  let textStatus = ''
  if (status == 1) {
    textStatus = 'Canceling' //取消中
  } else if (status == 2) {
    textStatus = 'Closed' //已取消
  } else if (status == 3) {
    textStatus = 'Completed' //已完成
  }
  return textStatus
}

const copyContext = (context) => {
  const textarea = document.createElement('textarea')
  textarea.setAttribute('readonly', 'readonly')
  textarea.value = context
  document.body.appendChild(textarea)
  textarea.select()
  if (document.execCommand) {
    document.execCommand('copy')
    ElMessage({
      message: 'Copy Success',
      type: 'success'
    })
  }
  document.body.removeChild(textarea)
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.tabel-column {

  .table-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 20px 0;
    font-size: 12px;
    font-weight: bold;
    color: #0000008c;

    .header-item {
      padding: 0 10px;
    }
  }

  .tabel-item {
    margin-bottom: 20px;
    overflow: hidden;
    background-color: #fff;
    border-radius: 8px;

    .item-title {
      font-size: 14px;
      font-weight: bold;
      color: #0000008c;
    }

    .item-header {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 10px;
      font-size: 14px;
      font-weight: 500;
      color: #0000008c;
      border-bottom: 3px solid #f5f5f5;
    }

    .item-content {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 15px 0;
      padding-bottom: 30px;

      .content-item {
        padding: 0 10px;
      }
    }
  }
}
</style>
