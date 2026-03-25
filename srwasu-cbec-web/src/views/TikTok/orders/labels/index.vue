<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-22 16:34:06
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goPage('/orders/index')">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Manage Orders</span>
    </div>
    <div class="flex-box flex-jc-sb m-b-20">
      <div class="color-b font-b" style="font-size: 28px">Shipping labels</div>
      <div>
        <el-button color="#ddd" :icon="QuestionFilled" />
        <el-button color="#ddd">Print history</el-button>
      </div>
    </div>
    <div class="font-14 color-c font-b-500 m-b-10">Manage and print created shipping labels for orders shipped via
      platform</div>

    <el-card shadow="never">
      <el-row :gutter="10">
        <el-col :span="8" class="m-b-10">
          <el-input placeholder="Search batch ID, order ID or product name" />
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-select clearable placeholder="Select label status" style="width: 100%">
            <el-option label="Unprinted" value="Unprinted" />
            <el-option label="Printing failed" value="failed" />
            <el-option label="Printed" value="Printed" />
          </el-select>
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-date-picker
type="daterange" v-model="timePicker" :disabled-date="disabledDate" format="YYYY/MM/DD"
            value-format="YYYY/MM/DD" start-placeholder="From" end-placeholder="To" style="width: 94.5%" />
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-select clearable placeholder="Package type" style="width: 100%">
            <el-option label="1 item in 1 package (1Qty)" value="1item" />
            <el-option label="1 SKU in 1 package" value="1SKU" />
            <el-option label="Multiple SKU in 1 package" value="SKU" />
            <el-option label="Combined package" value="combined" />
            <el-option label="Split order package" value="split" />
          </el-select>
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-select clearable placeholder="Order tag" style="width: 100%">
            <el-option label="Not pre-order" value="notPre" />
            <el-option label="pre-order" value="pre" />
          </el-select>
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-select clearable placeholder="Shipping provider" style="width: 100%">
            <el-option label="J&T Express" value="J&T" />
            <el-option label="GDEX" value="GDEX" />
            <el-option label="Ninja Van Malaysia" value="Ninja" />
            <el-option label="BEST Express" value="BEST" />
            <el-option label="Flash Express Malaysia" value="Flash" />
          </el-select>
        </el-col>
        <el-col :span="8" class="m-b-10">
          <el-select clearable placeholder="Collection method" style="width: 100%">
            <el-option label="Pick-up" value="up" />
            <el-option label="Drop-off" value="off" />
          </el-select>
        </el-col>
      </el-row>
    </el-card>

    <div class="table-wrap">
      <el-table :data="labelList" :header-cell-style="{ background: '#f8f8f8' }">
        <el-table-column type="selection" width="30" />
        <el-table-column prop="orderNumber" label="Batch ID" show-overflow-tooltip fixed width="200px">
          <template #default="scope">
            <div class="" style="margin-top: 20px">
              <div class="font-14 color-b font-b-500">{{ scope.row.orderNumber || '--' }}</div>
              <div class="font-12 color-c font-b-500">{{ scope.row.createTime || '--' }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="Order" label="Order" show-overflow-tooltip width="200px">
          <template #default="scope">
            <div class="font-14 color-b font-b-500 hover-pointer copy-text" @click="copyContext(scope.row.orderNumber)">
              {{ scope.row.orderNumber || '--' }} <el-icon class="m-r-10" color="#009995">
                <CopyDocument />
              </el-icon>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="printFlag" label="Label status" show-overflow-tooltip width="200px">
          <template #header>
            <div class=flex-box>
              <div>Label status</div>
              <el-tooltip
placement="bottom" content="Unprinted: The shipping label hasn't been printed or failed to be printed. You can hover on the label to learn more.
Printed: The shipping label has been printed.">
                <el-icon class="m-r-10">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
          <template #default="scope">
            <div :class="scope.row.printFlag == 0 ? 'color-c' : 'color-g'">{{ scope.row.printFlag == 0 ? 'Unprinted' :
              'Printed' }}</div>
          </template>
        </el-table-column>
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
        <el-table-column prop="shippingMethod" label="Shipping provider" show-overflow-tooltip width="200px">
          <template #default>
            <div class="flex-box">
              <img src="" style="width: 30px;height: 30px;border: 1px solid #ccc;border-radius: 5px;" />
              <span class="m-l-5">J&T Express</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="shippingMethod" label="Shipping method" show-overflow-tooltip width="200px" />
        <el-table-column label="Action" fixed="right" width="240px">
          <template #default="scope">
            <el-button color="#009995" style="width: 70%" @click="openDialog(scope.row)">Reprint</el-button>
            <el-popover placement="bottom-end" trigger="hover" :width="200">
              <template #reference>
                <el-button color="#009995" :icon="ArrowDown" />
              </template>
              <div>
                <div class="btn-style">View History</div>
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
        <el-form-item label="Layout">
          <el-radio-group v-model="layoutGroup">
            <el-radio value="Print on 1 page" label="Print on 1 page" />
            <el-radio value="Print on 2 page" label="Print on 2 page" />
          </el-radio-group>
        </el-form-item>
      </el-form>
    </div>
    <div v-else class="flex-box flex-jc-c">
      <img src="@/assets/imgs/tiktok/label-print.png" mode="contain" style="width: 400px;border: 1px solid #ccc" />
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button color="#009995" v-if="!isPrinted" @click="submitDialog">Print</el-button>
        <el-button color="#009995" v-else @click="okDialog">OK</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { QuestionFilled, MoreFilled, Search, Filter, RefreshLeft, Sort, Download, ArrowDown } from '@element-plus/icons-vue'
import { ref, reactive, onMounted } from 'vue'
import { reqOrders, updateOrder } from '@/api/tiktok/orders'
import { useRouter, useRoute } from 'vue-router'
const $router = useRouter()
const $route = useRoute()

onMounted(() => {
  getLabelList()
})

let dialogVisible = ref(false)
const actionLabel = ref<any>({})
let documentsList = ref(['Shipping label', 'Packing list'])
let fileGroup = ref('PDF')
let sizeGroup = ref('A6')
let layoutGroup = ref('Print on 1 page')
let isPrinted = ref(false)

const openDialog = (row) => {
  isPrinted.value = false
  actionLabel.value = row
  documentsList.value = ['Shipping label', 'Packing list']
  fileGroup.value = 'PDF'
  sizeGroup.value = 'A6'
  layoutGroup.value = 'Print on 1 page'
  dialogVisible.value = true
}

const submitDialog = async () => {
  actionLabel.value.printFlag = 1
  await updateOrder(actionLabel.value)
  ElMessage({
    message: 'Print Success.',
    type: 'success',
  })
  isPrinted.value = true
  getLabelList()
}

const okDialog = () => {
  dialogVisible.value = false
  setTimeout(() => {
    isPrinted.value = false
  }, 200);
}

// 接口有缺陷，所以这样获取数据
const getLabelList = () => {
  labelList.value = []
  getLabels(0)
  getLabels(1)
}
const params = reactive({
  pageNo: 1,
  pageSize: 10,
  printFlag: 0,
})
const labelList = ref<any>([])
const getLabels = async (printFlag) => {
  params.printFlag = printFlag || 0
  const { list } = await reqOrders(params)
  if (list && list.length) {
    labelList.value = [...labelList.value, ...list]
  }
}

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

const goPage = (path) => {
  $router.push(path)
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

.bg-box-c {
  padding: 10px;
  background-color: #f5f5f5;
  border-radius: 5px;
}

.bg-box-b {
  padding: 10px;
  background-color: #e1ecfe;
  border-radius: 5px;
}
</style>
