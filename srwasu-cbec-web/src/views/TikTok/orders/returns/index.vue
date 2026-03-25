<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-23 11:19:02
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="flex-box flex-jc-sb m-b-20">
      <div class="color-b font-b" style="font-size: 28px">Manage Orders</div>
      <el-input
style="width: 40%;margin-right: 10px;" :suffix-icon="Search"
        placeholder="Search using return order ID, order ID, or return tracking number" />
    </div>

    <el-card shadow="never">
      <div class="flex-box font-20 font-b-500 color-b m-b-20">
        <el-icon class="m-r-10" color="#000000eb">
          <Calendar />
        </el-icon>
        <span>Action required</span>
      </div>
      <div class="flex-box flex-jc-sa">
        <el-statistic :value="0">
          <template #title>
            <el-tooltip
placement="top"
              content="To protect customer rights, TikTok Shop has a policy that customer return and refund requests need to be handled within the required time. Return and refund requests not handled within this time will be approved automatically.">
              <div class="font-12 color-c font-b-500">
                Respond within 24 hours
              </div>
            </el-tooltip>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <el-tooltip
placement="top"
              content="The seller must authorize customer return requests before the customers can return products.">
              <div class="font-12 color-c font-b-500">
                Awaiting return request approval
              </div>
            </el-tooltip>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <el-tooltip
placement="top"
              content="The seller must authorize customer refund requests before customers can receive refunds.">
              <div class="font-12 color-c font-b-500">
                Awaiting return parcel receipt
              </div>
            </el-tooltip>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <el-tooltip
placement="top"
              content="If you authorize a refund-only request, customers will be refunded without returning purchased items.">
              <div class="font-12 color-c font-b-500">
                Awaiting refund-only approval
              </div>
            </el-tooltip>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <el-tooltip
placement="top"
              content="To help create a smooth cancellation, return, and refunds process for both sellers and buyers, TikTok Shop will auto-approve customer requests in some scenarios.">
              <div class="font-12 color-c font-b-500">
                Platform auto-approved request in the last 7 days
              </div>
            </el-tooltip>
          </template>
        </el-statistic>
      </div>
    </el-card>

    <div style="height: 20px"></div>

    <el-card shadow="never">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="All" name="all" />
        <el-tab-pane label="Awaiting action" name="action">
          <template #label>
            <div>
              Awaiting action <span class="font-b" style="color: #a6a6a6">6</span>
            </div>
          </template>
        </el-tab-pane>
        <el-tab-pane label="Completed" name="completed" />
        <el-tab-pane label="Disputed" name="disputed" />
      </el-tabs>

      <div class="flex-box flex-al-s flex-jc-sb">
        <div class="flex-box flex-wrap">
          <el-button color="#eee" :icon="Filter" class="m-b-10 m-r-10">Fllter</el-button>
        </div>

        <div class="flex-box flex-jc-e" style="min-width: 25%">
          <el-button color="#eee" :icon="Sort">Sort by</el-button>
          <el-button color="#eee" :icon="Download">Export</el-button>
          <el-button color="#eee" :icon="MoreFilled" />
        </div>

      </div>
    </el-card>

    <div class="table-wrap">
      <el-table :data="orderlist" :header-cell-style="{ background: '#f8f8f8' }">
        <el-table-column prop="orderNumber" label="Order" show-overflow-tooltip fixed width="200px">
          <template #default="scope">
            <div class="" style="margin-top: 20px">
              <div class="font-14 color-b font-b-500 hover-pointer copy-text" @click="copyContext(scope.row.orderNumber)">
                {{ scope.row.orderNumber }} <el-icon class="m-r-10" color="#009995">
                  <CopyDocument />
                </el-icon>
              </div>
              <div class="font-12 color-c font-b-500">{{ scope.row.createTime }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="ReturnReason" label="Return reason" show-overflow-tooltip width="160px">
          <template #default="scope">
            <div class="font-14 color-b font-b-500" style="margin-top: 20px;white-space: normal;">
              {{ scope.row.reason }}
              <el-tooltip placement="top" :content="`Buyer message: ${scope.row.reason}`">
                <el-icon class="m-r-10">
                  <WarningFilled />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="owner" label="Buyer" show-overflow-tooltip width="120px" />
        <el-table-column prop="Product" label="Product" show-overflow-tooltip width="120px">
          <template #default="scope">
            <div>
              <div class="flex-box flex-jc-sb">
                <div>1 item</div>
                <el-icon class="m-r-10">
                  <ArrowDown />
                </el-icon>
              </div>
              <el-popover width="400px" trigger="click">
                <template #reference>
                  <div class="flex-box">
                    <img
:src="scope.row.tikTokProductDO.productImages.split(',')[0] || ''"
                      style="width: 20px;height: 20px;margin-right: 10px" />
                  </div>
                </template>
                <div class="">
                  <div class="flex-box m-b-10">
                    <img
:src="scope.row.tikTokProductDO.productImages.split(',')[0] || ''"
                      style="width: 50px;height: 50px;margin-right: 10px" />
                    <div>
                      <div class="flex-box flex-jc-sb" style="width: 100%">
                        <el-tooltip placement="top" :content="scope.row.tikTokProductDO.productName || '--'">
                          <div class="flex-box font-14 color-b font-b-500" style="width: 300px">
                            <el-text truncated>
                              {{ scope.row.tikTokProductDO.productName || '--' }}
                            </el-text>
                          </div>
                        </el-tooltip>
                        <div style="width: max-content"> x1</div>
                      </div>
                      <div class="font-12 color-c font-b-500">{{ scope.row.tikTokProductDO.brand || '--' }}</div>
                    </div>
                  </div>

                  <el-text truncated>
                    <el-tooltip placement="top" :content="scope.row.tikTokProductDO.SKU || 'YZ3CYQ38WH*1+YZ3CSO32SD*1'">
                      <div class="font-12 color-c font-b-500">Seller SKU: {{ scope.row.tikTokProductDO.SKU ||
                        'YZ3CYQ38WH*1+YZ3CSO32SD*1' }}</div>
                    </el-tooltip>
                  </el-text>

                  <el-tooltip placement="top" :content="`邮寄账户: ${scope.row.tikTokProductDO.createName || '--'}`">
                    <el-tag class="m-b-10" type="info">{{ scope.row.tikTokProductDO.productCategory || '--' }}</el-tag>
                  </el-tooltip>
                </div>
              </el-popover>

            </div>
          </template>
        </el-table-column>
        <el-table-column prop="returnFlag" label="Return status" show-overflow-tooltip width="300px">
          <template #default="scope">
            <div>
              <div class="font-14 color-b font-b">
                {{ returnStatus(scope.row.returnFlag) }}
                <!-- <el-icon color="#000000eb" class="m-l-10">
                  <WarningFilled />
                </el-icon> -->
              </div>
              <div class="font-14 color-b font-b" v-if="scope.row.returnFlag == 0">
                <el-tag type="danger">23h 54m left before auto-approval</el-tag>
              </div>
              <div class="font-12 color-c font-b-500" v-if="scope.row.returnFlag == 0">Refund requested</div>
              <div
class="flex-box font-12 color-c font-b-500 hover-pointer"
                v-if="scope.row.returnFlag == 1 || scope.row.returnFlag == 2">
                {{ scope.row.returnFlag == 1 ? 'Support for buyer' : 'Disputing' }}
                <el-icon color="#000000eb" class="m-l-5">
                  <ArrowRight />
                </el-icon>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="Order status" show-overflow-tooltip width="150px">
          <template #default="scope">
            <div> {{ orderStatus(scope.row.status) }} </div>
          </template>
        </el-table-column>
        <el-table-column v-if="activeTab === 'disputed'" prop="Dispute" label="Dispute status" show-overflow-tooltip width="150px">
          <template #default>
            <div class="flex-box hover-pointer">
              Disputing
              <el-icon color="#000000eb" class="m-l-5">
                <ArrowRight />
              </el-icon>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="ReturnType" label="Return type" show-overflow-tooltip width="150px">
          <template #default>
            <div>Return and refund</div>
          </template>
        </el-table-column>
        <el-table-column prop="RefundAmount" label="Refund amount" show-overflow-tooltip width="100px">
          <template #default>
            <div>RM --</div>
          </template>
        </el-table-column>
        <el-table-column label="Action" fixed="right" width="240px">
          <template #default="scope">
            <el-button v-if="scope.row.returnFlag == 0" color="#009995" style="width: 70%" @click="orderUpdate(scope.row, 1)">Approve</el-button>
            <el-button v-else color="#009995" style="width: 70%">Issue refund</el-button>

            <el-popover placement="bottom-end" trigger="hover" :width="200">
              <template #reference>
                <el-button color="#009995" :icon="ArrowDown" />
              </template>
              <div v-if="scope.row.returnFlag == 0">
                <div class="btn-style" @click="orderUpdate(scope.row, 2)">Reject</div>
                <div class="btn-style">Add note</div>
              </div>
              <div v-else>
                <div class="btn-style">Issue full refund</div>
                <div class="btn-style">View return records</div>
                <div class="btn-style">Contact buyer</div>
                <div class="btn-style">Add flag</div>
              </div>
            </el-popover>

          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-pagination
style="justify-content: flex-end;margin-top: 20px;" :total="40" :page-sizes="[10, 20, 50]"
      layout="prev, pager, next, sizes" />

  </div>
</template>

<script lang="ts" setup>
import { QuestionFilled, MoreFilled, Search, Filter, RefreshLeft, Sort, Download, ArrowDown } from '@element-plus/icons-vue'
import { reqOrders, updateOrder } from '@/api/tiktok/orders'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()

let activeTab = ref('all')

const tableData = reactive([
  {
    id: '123045678910123001', Buyer: 'mmarbunga', type: 'Pre-order', time: 'Today 07:56:34', status: 1, methods: 'Shipped via platform', methodType: 'J&T Express', option: 'Standard shipping', total: '100.40',
    reason: `Product is defective or doesn't work`, message: 'Dashcam x dapat dibuka', ReturnType: 'Refund only',
    items: [
      {
        img: 'https://t14.baidu.com/it/u=2167408755,2110356652&fm=224&app=112&f=JPEG?w=500&h=500', name: '【FREE SD card】Full HD 1080P Car DVR Double lens Car camera G-sendor Night vision free camera belakang and 32GB sd card',
        num: 1, type: 'D208+SD Card', price: '50.20', SKU: 'YZ7QD208-A43*1+YZ3CSO32SD*1', tag: 'Seller-signed creator', creator: 'electronics.so'
      },
      {
        img: 'https://t14.baidu.com/it/u=2167408755,2110356652&fm=224&app=112&f=JPEG?w=500&h=500', name: '【FREE SD card】Full HD 1080P Car DVR Double lens Car camera G-sendor Night vision free camera belakang and 32GB sd card',
        num: 1, type: 'D208+SD Card', price: '50.20', SKU: 'YZ7QD208-A43*1+YZ3CSO32SD*1', tag: 'Seller-signed creator', creator: 'electronics.so'
      },
    ],
  },
  {
    id: '123045678910123002', Buyer: 'mmarbunga', type: 'Pre-order', time: 'Today 07:56:34', status: 2, methods: 'Shipped via platform', methodType: 'J&T Express', option: 'Standard shipping', total: '50.20',
    reason: `Product is defective or doesn't work`, message: 'Dashcam x dapat dibuka', ReturnType: 'Refund only',
    items: [
      {
        img: 'https://t14.baidu.com/it/u=2167408755,2110356652&fm=224&app=112&f=JPEG?w=500&h=500', name: '【FREE SD card】Full HD 1080P Car DVR Double lens Car camera G-sendor Night vision free camera belakang and 32GB sd card',
        num: 1, type: 'D208+SD Card', price: '50.20', SKU: 'YZ7QD208-A43*1+YZ3CSO32SD*1', tag: 'Seller-signed creator', creator: 'electronics.so'
      },
    ],
  },
  {
    id: '123045678910123003', Buyer: 'mmarbunga', type: 'Pre-order', time: 'Today 07:56:34', status: 3, methods: 'Shipped via platform', methodType: 'J&T Express', option: 'Standard shipping', total: '50.20',
    reason: `Product is defective or doesn't work`, message: 'Dashcam x dapat dibuka', ReturnType: 'Refund only',
    items: [
      {
        img: 'https://t14.baidu.com/it/u=2167408755,2110356652&fm=224&app=112&f=JPEG?w=500&h=500', name: '【FREE SD card】Full HD 1080P Car DVR Double lens Car camera G-sendor Night vision free camera belakang and 32GB sd card',
        num: 1, type: 'D208+SD Card', price: '50.20', SKU: 'YZ7QD208-A43*1+YZ3CSO32SD*1', tag: 'Seller-signed creator', creator: 'electronics.so'
      },
    ],
  },

])

onMounted(() => {
  getOrders()
})

const params = reactive({
  pageNo: 1,
  pageSize: 10,
})
const orderlist = ref([])
const getOrders = async () => {
  const { list } = await reqOrders(params)
  if (list && list.length) {
    orderlist.value = list.filter(item => { return item.returnFlag !== null })
    console.log(orderlist.value)
  }
}

const orderUpdate = async (item, status) => {
  item.returnFlag = status
  await updateOrder(item)
  ElMessage({
    message: 'Success.',
    type:'success',
  })
  getOrders()
}

const returnStatus = (status) => {
  let textStatus = ''
  if (status == 0) {
    textStatus = 'Awaiting return approval' //等待退货批准
  }else if (status == 1) {
    textStatus = 'Request closed' //批准结束
  } else if (status == 2) {
    textStatus = 'Return not authorized' //拒绝
  }
  return textStatus
}
const orderStatus = (status) => {
  let textStatus = ''
  if (status == 0) {
    textStatus = 'Awaiting shipment' //待发货
  } else if (status == 1) {
    textStatus = 'In transit' //已发货
  } else if (status == 2) {
    textStatus = 'Delivered' //交付
  } else if (status == 3) {
    textStatus = 'Completed' //完成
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

const goWebLink = () => {
  // tiktok 官方说明
  window.open('https://seller-my.tiktok.com/university/essay?knowledge_id=6837758652106497&shop_region=MY&identity=1', '_blank')
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');
</style>
