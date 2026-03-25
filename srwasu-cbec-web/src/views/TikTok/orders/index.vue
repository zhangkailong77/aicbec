<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-05-09 17:13:31
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="color-b font-b" style="font-size: 28px">Manage Orders</div>
    <div class="flex-box flex-jc-sb font-14 font-b-500" style="margin: 10px 0 15px">
      <div class="flex-box">
        <el-icon class="m-r-10" color="#009995">
          <Bell />
        </el-icon>
        <span class="color-c"
          >Updating fulfilment metrics calculation
          <span class="font-16 font-b-500 hover-pointer" @click="goWebLink">View Policy</span></span
        >
      </div>
      <div class="flex-box" style="width: 55%">
        <el-input
          style="margin-right: 10px"
          :suffix-icon="Search"
          placeholder="Search order ID/product ID/product name/SKU ID"
        />
        <el-button color="#ddd" :icon="QuestionFilled" />
        <el-button color="#ddd" @click="goPage('/orders/labels')">Shipping labels</el-button>
        <el-button color="#ddd" :icon="MoreFilled" />
      </div>
    </div>

    <el-card shadow="never">
      <div class="flex-box font-20 font-b-500 color-b m-b-20">
        <el-icon class="m-r-10" color="#000000eb">
          <Calendar />
        </el-icon>
        <span>Action needed</span>
      </div>
      <div class="flex-box flex-jc-sa">
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Ship within 24 hours or less </div>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Auto-cancelling within 24 hours or less </div>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Shipping overdue </div>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Cancellation requested </div>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Abnormal packages </div>
          </template>
        </el-statistic>
        <el-statistic :value="0">
          <template #title>
            <div class="font-12 color-c font-b-500"> Return/refund requested </div>
          </template>
        </el-statistic>
      </div>
    </el-card>

    <div style="height: 20px"></div>

    <el-card shadow="never">
      <el-tabs v-model="activeTab" @tab-click="tabChange">
        <el-tab-pane label="All" name="all" />
        <el-tab-pane label="To ship" name="toShip">
          <template #label>
            <div>
              To ship
              <span class="font-b" style="color: #a6a6a6">{{ orderNum[0] + orderNum[1] }}</span>
            </div>
          </template>
        </el-tab-pane>
        <el-tab-pane label="Shipped" name="shipped">
          <template #label>
            <div>
              Shipped <span class="font-b" style="color: #a6a6a6">{{ orderNum[2] }}</span>
            </div>
          </template>
        </el-tab-pane>
        <el-tab-pane label="Completed" name="completed" />
        <el-tab-pane label="Pending" name="pending" />
        <el-tab-pane label="Cancalled" name="cancalled" />
      </el-tabs>

      <div class="flex-box flex-al-s flex-jc-sb">
        <div class="flex-box flex-wrap">
          <el-button color="#eee" :icon="Filter" class="m-b-10 m-r-10">Fllter (1)</el-button>

          <template v-if="activeTab == 'toShip'">
            <el-select
              clearable
              placeholder="Order status"
              class="m-b-10 m-r-10"
              style="min-width: 130px"
              v-model="formData.toship"
              @change="handlerSelect"
            >
              <el-option :label="`Awaiting Shipment(${orderNum[0]})`" value="0" />
              <el-option :label="`Awaiting Collection(${orderNum[1]})`" value="1" />
              <el-option label=" " value="0,2">
                <template #default>
                  <div class="font-b font-14 color-g" style="border-top: 1px solid #ccc">
                    Clear
                  </div>
                </template>
              </el-option>
            </el-select>

            <el-select
              clearable
              placeholder="Label status"
              class="m-b-10 m-r-10"
              style="width: 130px"
              v-model="formData.unprinted"
            >
              <el-option label="Unprinted" value="Unprinted" />
              <el-option label="Printed" value="Printed" />
              <el-option label="Printing failed" value="failed" />

              <el-option label="Clear" value="Clear" @click="formData.unprinted = ''">
                <template #default>
                  <div class="font-b font-14 color-g-dis" style="border-top: 1px solid #ccc">
                    Clear
                  </div>
                </template>
              </el-option>
            </el-select>

            <el-select
              clearable
              placeholder="Shipping provider"
              class="m-b-10 m-r-10"
              style="min-width: 160px"
              v-model="formData.provider"
            >
              <el-option label="J&T Express" value="J&T Express" />
              <el-option label="GDEX" value="GDEX" />
              <el-option label="Ninja Van Malaysia" value="Ninja Van Malaysia" />
              <el-option label="BEST Express" value="BEST Express" />
              <el-option label="Flash Express Malaysia" value="Flash Express Malaysia" />
              <el-option label="Kerry Express Malaysia" value="Kerry Express Malaysia" />
              <el-option label="Best Bulky" value="Best Bulky" />

              <el-option label="Clear" value="Clear" @click="formData.provider = ''">
                <template #default>
                  <div class="font-b font-14 color-g-dis" style="border-top: 1px solid #ccc">
                    Clear
                  </div>
                </template>
              </el-option>
            </el-select>

            <el-select
              clearable
              placeholder="Order contents"
              class="m-b-10 m-r-10"
              style="min-width: 140px"
              v-model="formData.contents"
            >
              <el-option label="Single item" value="Single item" />
              <el-option label="Single SKU" value="Single SKU" />
              <el-option label="Multiple SKUs" value="Multiple SKUs" />

              <el-option label="Clear" value="Clear" @click="formData.contents = ''">
                <template #default>
                  <div class="font-b font-14 color-g-dis" style="border-top: 1px solid #ccc">
                    Clear
                  </div>
                </template>
              </el-option>
            </el-select>

            <el-button color="#eee" :icon="RefreshLeft" class="m-b-10 m-r-10" />
          </template>

          <div class="m-r-10 font-12 color-c font-b-500">
            Found <span class="color-b">165526</span> orders
          </div>
        </div>

        <div class="flex-box flex-jc-e" style="min-width: 25%">
          <el-button color="#eee" :icon="Sort">Sort by</el-button>
          <el-button color="#eee" :icon="Download" @click="handlerDrawer">Export</el-button>
          <el-button color="#eee" :icon="MoreFilled" />
        </div>
      </div>
    </el-card>

    <div class="table-wrap">
      <el-table
        :data="orderlist"
        :header-cell-style="{ background: '#f8f8f8' }"
        @selection-change="selectionChange"
        v-loading="loading"
      >
        <el-table-column type="selection" width="30" />
        <el-table-column prop="orderNumber" label="Order" show-overflow-tooltip fixed width="200px">
          <template #default="scope">
            <div class="" style="margin-top: 20px">
              <div
                class="font-14 color-b font-b-500 hover-pointer copy-text"
                @click="copyContext(scope.row.orderNumber)"
              >
                {{ scope.row.orderNumber || '--' }}
                <el-icon class="m-r-10" color="#009995">
                  <CopyDocument />
                </el-icon>
              </div>
              <div class="font-12 color-c font-b-500">{{ scope.row.createTime || '--' }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="owner" label="Buyer" show-overflow-tooltip width="120px" />
        <el-table-column prop="items" label="Items" show-overflow-tooltip width="120px">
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
                      style="width: 20px; height: 20px; margin-right: 10px"
                    />
                  </div>
                </template>
                <div class="">
                  <div class="flex-box m-b-10">
                    <img
                      :src="scope.row.tikTokProductDO.productImages.split(',')[0] || ''"
                      style="width: 50px; height: 50px; margin-right: 10px"
                    />
                    <div>
                      <div class="flex-box flex-jc-sb" style="width: 100%">
                        <el-tooltip
                          placement="top"
                          :content="scope.row.tikTokProductDO.productName || '--'"
                        >
                          <div class="flex-box font-14 color-b font-b-500" style="width: 300px">
                            <el-text truncated>
                              {{ scope.row.tikTokProductDO.productName || '--' }}
                            </el-text>
                          </div>
                        </el-tooltip>
                        <div style="width: max-content"> x1</div>
                      </div>
                      <div class="font-12 color-c font-b-500">{{
                        scope.row.tikTokProductDO.brand || '--'
                      }}</div>
                    </div>
                  </div>

                  <el-text truncated>
                    <el-tooltip
                      placement="top"
                      :content="scope.row.tikTokProductDO.SKU || 'YZ3CYQ38WH*1+YZ3CSO32SD*1'"
                    >
                      <div class="font-12 color-c font-b-500"
                        >Seller SKU:
                        {{ scope.row.tikTokProductDO.SKU || 'YZ3CYQ38WH*1+YZ3CSO32SD*1' }}</div
                      >
                    </el-tooltip>
                  </el-text>

                  <el-tooltip
                    placement="top"
                    :content="`邮寄账户: ${scope.row.tikTokProductDO.createName || '--'}`"
                  >
                    <el-tag class="m-b-10" type="info">{{
                      scope.row.tikTokProductDO.productCategory || '--'
                    }}</el-tag>
                  </el-tooltip>
                </div>
              </el-popover>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="Order status" show-overflow-tooltip width="150px">
          <template #default="scope">
            <div>
              <div v-if="scope.row.status == 5" style="margin-top: 20px">
                <div>Completed</div>
                <div class="flex-box font-12 color-c font-b-500 hover-pointer">
                  Refund issued
                  <el-icon color="#000000eb">
                    <ArrowRight />
                  </el-icon>
                </div>
              </div>
              <div v-else-if="scope.row.status == 3">
                <el-popover width="300px" trigger="click">
                  <template #reference>
                    <div class="flex-box flex-jc-sb">
                      <div>Canceled</div>
                      <el-icon class="m-l-10">
                        <ArrowDown />
                      </el-icon>
                    </div>
                  </template>
                  <div class="">
                    <div class="m-b-10 color-c">Package 1</div>
                    <div class="m-b-10 color-b font-b-500">Canceled by buyer</div>
                    <div class="flex-box m-b-10">
                      <img
                        :src="scope.row.tikTokProductDO.productImages.split(',')[0] || ''"
                        style="width: 30px; height: 30px; margin-right: 10px"
                      />
                      <div class="color-c">1 items</div>
                    </div>
                    <div class="m-b-5 color-c">Reason: {{ scope.row.reason || '' }}</div>
                    <div class="color-c"
                      >Cancellation time: {{ scope.row.tikTokProductDO.updateTime }}</div
                    >
                  </div>
                </el-popover>
              </div>
              <div v-else>{{ orderStatus(scope.row.status) }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column
          prop="shippingMethod"
          label="Shipping method"
          show-overflow-tooltip
          width="150px"
        >
          <template #default="scope">
            <div style="margin-top: 20px">
              <div class="font-14 color-b font-b-500">{{
                scope.row.shippingtype || 'Shipped via platform'
              }}</div>
              <div class="font-12 color-c font-b-500">{{ scope.row.shippingMethod }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column
          prop="deliveryOption"
          label="Delivery option"
          show-overflow-tooltip
          width="200px"
        >
          <template #header>
            <div class="flex-box">
              <div>Delivery option</div>
              <el-tooltip placement="top" content="Delivery option selected by customers">
                <el-icon class="m-r-10">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
          <template #default>
            <div>shippingMethodStandard Shipping</div>
          </template>
        </el-table-column>
        <el-table-column prop="total" label="Total" show-overflow-tooltip width="100px">
          <template #default>
            <div>RM -- </div>
          </template>
        </el-table-column>
        <el-table-column label="Action" fixed="right" width="240px">
          <template #default="scope">
            <el-button
              color="#009995"
              style="width: 70%"
              v-if="scope.row.status == 0"
              @click="openPickDrop(scope.row)"
              >Arrange shipment</el-button
            >

            <el-button
              color="#009995"
              style="width: 70%"
              @click="handlerLabelPrint(scope.row)"
              v-else-if="scope.row.status == 1"
              >Print label</el-button
            >
            <el-button color="#009995" style="width: 70%" v-else>View logistics</el-button>

            <el-popover placement="bottom-end" trigger="hover" :width="200">
              <template #reference>
                <el-button color="#009995" :icon="ArrowDown" />
              </template>
              <div>
                <template v-if="scope.row.status == 0 || scope.row.status == 1">
                  <div class="btn-style" @click="cancelOrder">Cancel</div>
                  <div class="btn-style" @click="openDialog(scope.row)">Print packing list</div>
                  <div class="btn-style" v-if="scope.row.status == 1">View logistics</div>
                </template>

                <div class="btn-style" v-if="scope.row.status == 2" @click="pickUp(scope.row)"
                  >Pick Up</div
                >

                <div class="btn-style" v-if="scope.row.status == 3">View return records</div>

                <div class="btn-style">Add note</div>

                <div class="btn-style" v-if="scope.row.status != 3">Contact buyer</div>

                <div class="btn-style" @click="resetStatus(scope.row)">Edit Status</div>
              </div>
            </el-popover>
          </template>
        </el-table-column>
      </el-table>

      <div class="table-btn" v-show="selectList.length">
        <el-button color="#028380" :disabled="disabledSelect()" @click="batchShipment"
          >Arrange batch shipment</el-button
        >
        <el-button color="#eee" class="b-l-5">Print document</el-button>
      </div>
    </div>
    <el-pagination
      style="justify-content: flex-end; margin-top: 20px"
      :total="total"
      :page-sizes="[10, 20, 50]"
      layout="prev, pager, next, sizes"
      v-model:page-size="params.pageSize"
      v-model:current-page="params.pageNo"
      @current-change="getOrders()"
      @size-change="getOrders()"
    />
  </div>

  <el-dialog v-model="dialogVisible" :title="isPrinted ? 'Print result' : 'Print documents'">
    <div class="bg-box-c" v-if="!isPrinted">
      <el-form label-position="left" label-width="100px">
        <el-form-item label="Documents">
          <el-checkbox-group v-model="documentsList">
            <el-checkbox label="Shipping label" value="Shipping label" />
            <el-checkbox label="Packing list" value="Packing list" />
            <el-checkbox label="Picking list" value="Picking list" />
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="File format">
          <el-radio-group v-model="fileGroup">
            <el-radio value="PDF" label="PDF" />
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Size">
          <el-radio-group v-model="sizeGroup">
            <el-radio value="A6" label="A6" />
            <el-radio value="A5" label="A5" />
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Layout" v-if="layOutGroup">
          <el-radio-group v-model="layOutGroup">
            <el-radio value="1" label="1"> Print on 1 page </el-radio>
            <el-radio value="2" label="2"> Print on 2 page </el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
    </div>
    <div v-else class="flex-box flex-jc-c">
      <img
        src="@/assets/imgs/tiktok/label-print.png"
        mode="contain"
        style="width: 400px; border: 1px solid #ccc"
      />
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button color="#009995" v-if="!isPrinted" @click="isPrinted = true">Print</el-button>
        <el-button color="#009995" v-else @click="okDialog">OK</el-button>
      </div>
    </template>
  </el-dialog>
  <PickDrop v-model:visiable="visable" @save="handlerSave" v-if="visable" />
  <ExportDrawer v-model:visiable="drawer" v-if="drawer" :status="params?.status || ''" />
</template>

<script lang="ts" setup>
import {
  QuestionFilled,
  MoreFilled,
  Search,
  Filter,
  RefreshLeft,
  Sort,
  Download,
  ArrowDown
} from '@element-plus/icons-vue'
import PickDrop from './components/PickDrop.vue'
import ExportDrawer from './components/ExportDrawer.vue'
import { reqOrders, updateOrder, exportExcel } from '@/api/tiktok/orders'

import { useRouter } from 'vue-router'
const $router = useRouter()
const visable = ref(false)
const drawer = ref(false)
const loading = ref(false)
const total = ref(0)
const formData = reactive({
  toship: '0',
  unprinted: '',
  provider: '',
  contents: ''
})

let activeTab = ref('toShip')
let orderNum = ref([0, 0, 0])
const tabChange = (event) => {
  params.value.pageNo = 1
  const tabName = event.props.name
  if (tabName === 'all') {
    params.value.status = ''
  } else if (tabName === 'toShip') {
    formData.toship = '0'
    params.value.status = '0'
  } else if (tabName === 'shipped') {
    params.value.status = '2'
  } else if (tabName === 'completed') {
    params.value.status = '4'
  } else if (tabName === 'pending') {
    //pending为争议订单不在当前列表展示
    orderlist.value = []
    return
  } else if (tabName === 'cancalled') {
    params.value.status = '3'
  }
  getOrders()
}

const params = ref<any>({
  pageNo: 1,
  pageSize: 10,
  status: '0'
})
const orderlist = ref([])
const getOrders = async () => {
  loading.value = true
  const res = await reqOrders(params.value)
  orderlist.value = res.list
  total.value = res.total
  loading.value = false
}

const getOrderNums = async () => {
  const num0 = await reqOrders({ pageNo: 1, pageSize: 10, status: '0' }) //待发货数量
  orderNum.value[0] = num0.total

  const num1 = await reqOrders({ pageNo: 1, pageSize: 10, status: '1' }) //待收款数量
  orderNum.value[1] = num1.total

  const num2 = await reqOrders({ pageNo: 1, pageSize: 10, status: '2' }) //已发货数量
  orderNum.value[2] = num2.total
}

onMounted(async () => {
  getOrders()
  getOrderNums()
})

let selectList = ref([])
const selectionChange = (val) => {
  selectList.value = val
}

const handlerSelect = (e) => {
  params.value.status = e
  getOrders()
}

//订单批量发货
const batchShipment = async () => {
  loading.value = true
  for (let i = 0; i < selectList.value.length; i++) {
    const item: any = selectList.value[i]
    if (item.status == '0') {
      item.status = '2'
    }
    await updateOrder(item)
  }
  loading.value = false
  ElMessage({
    message: 'Success',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}

//订单取消
const cancelOrder = async (row) => {
  row.status = 3
  await updateOrder(row)
  ElMessage({
    message: 'Cancel Success.',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}

//取货：订单完成
const pickUp = async (row) => {
  row.status = 4
  await updateOrder(row)
  ElMessage({
    message: 'Success',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}

//订单状态修改
const resetStatus = async (row) => {
  row.status = 0
  await updateOrder(row)
  ElMessage({
    message: 'Success.',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}

const orderStatus = (status) => {
  let textStatus = ''
  if (status == '0') {
    textStatus = 'Awaiting shipment' //待发货
  } else if (status == '1') {
    textStatus = 'Awaiting collection' //待收款
  } else if (status == '2') {
    textStatus = 'In transit' //已发货
  } else if (status == '3') {
    textStatus = 'Canceling' //取消
  } else if (status == '4') {
    textStatus = 'Completed' //完成/收货
  }
  return textStatus
}
const disabledSelect = computed(() => {
  return () => {
    let index = selectList.value.findIndex((itc) => itc?.status == '0')
    return index == -1
  }
})
//打印弹框相关--------------------------------------------------------
let dialogVisible = ref(false)
const actionLabel = ref<any>({})
let documentsList = ref(['Shipping label', 'Packing list'])
let fileGroup = ref('PDF')
let sizeGroup = ref('A6')
let layOutGroup = ref('')
let isPrinted = ref(false)

const openDialog = (row) => {
  isPrinted.value = false
  actionLabel.value = row
  documentsList.value = ['Shipping label', 'Packing list']
  fileGroup.value = 'PDF'
  sizeGroup.value = 'A6'
  dialogVisible.value = true
}
const handlerLabelPrint = (row) => {
  isPrinted.value = false
  layOutGroup.value = '1'
  actionLabel.value = row
  documentsList.value = ['Shipping label', 'Packing list', 'Picking list']
  fileGroup.value = 'PDF'
  sizeGroup.value = 'A6'
  dialogVisible.value = true
}
const openPickDrop = (record) => {
  actionLabel.value = record
  visable.value = true
}
const handlerSave = async () => {
  actionLabel.value.status = 2
  await updateOrder(actionLabel.value)
  visable.value = false
  ElMessage({
    message: 'Merchants need to process orders within 72 hours of receiving them',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}
const okDialog = async () => {
  actionLabel.value.status = 2
  await updateOrder(actionLabel.value)
  dialogVisible.value = false
  ElMessage({
    message: 'Print Success.',
    type: 'success'
  })
  getOrders()
  getOrderNums()
}
//----------------------------------------------------------------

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

const goPage = (path) => {
  $router.push(path)
}

const goWebLink = () => {
  // tiktok 官方说明
  window.open(
    'https://seller-my.tiktok.com/university/essay?knowledge_id=6837758652106497&shop_region=MY&identity=1',
    '_blank'
  )
}
// 导出
const handlerDrawer = () => {
  drawer.value = true
}
</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.table-wrap {
  position: relative;

  .table-btn {
    position: absolute;
    bottom: 5%;
    left: 25%;
    z-index: 99;
    padding: 10px;
    background-color: #fff;
    border-radius: 10px;
    box-shadow: 0 0 10px -5px #000;
  }
}
</style>
