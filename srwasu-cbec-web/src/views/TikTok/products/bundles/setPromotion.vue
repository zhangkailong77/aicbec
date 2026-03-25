<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-11 14:13:08
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-29 11:24:35
 * @FilePath: setPromotion.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">

    <div class="wrap-head">
      <div class="head-left">
        <div class="flex-box hover-pointer" @click="goBack">
          <el-icon color="#0000008c">
            <ArrowLeft />
          </el-icon>
          <span class="color-c">Bundle Deal</span>
        </div>
        <div class="head-title color-b">Create new promotion</div>
      </div>
    </div>

    <div class="wrap-main flex-box flex-al-s flex-jc-sb">
      <div style="width: 50%">
        <div class="font-b color-b">Basic information</div>
        <div style="margin: 30px 0 10px">Promotion name</div>
        <el-input maxlength="50" show-word-limit />
        <div class="flex-box" style="margin: 15px 0 10px">
          <span>Promotion period</span>
          <el-icon class="m-l-10" color="#0000008c">
            <QuestionFilled />
          </el-icon>
        </div>
        <div>
          <el-date-picker
style="width: 48.5%" v-model="startTime" type="datetime"
            placeholder="Promotion period start time" :editable="false" :clearable="false" :disabled-date="disabledDate"
            format="DD/MM/YYYY hh:mm(GMT+8)" value-format="DD/MM/YYYY hh:mm(GMT+8)" />
          <span> - </span>
          <el-date-picker
style="width: 48.5%" v-model="endTime" type="datetime"
            placeholder="Promotion period start time" :disabled="!startTime" :editable="false" :clearable="false"
            :disabled-date="disabledDate" format="DD/MM/YYYY hh:mm(GMT+8)" value-format="DD/MM/YYYY hh:mm(GMT+8)" />
        </div>

      </div>
      <div class="flex-box" style="width: 40%;padding: 50px 0 20px">
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/1a8ce7db.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">Product detail page</span>
        </div>
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/49f57d45.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">Basket</span>
        </div>
      </div>
    </div>

    <div class="wrap-main">
      <div class="font-b color-b">Discount settings</div>
      <div class="flex-box" style="margin: 30px 0 10px">
        <span>Discount type</span>
        <el-icon class="m-l-10" color="#0000008c">
          <QuestionFilled />
        </el-icon>
      </div>

      <el-radio-group v-model="radioSetting">
        <el-radio value="1">Percentage Off</el-radio>
        <el-radio value="2">Fixed Price</el-radio>
      </el-radio-group>

      <div class="flex-box" style="margin: 15px 0 10px">
        <span>Buyer Purchase Limit</span>
        <el-icon class="m-l-10" color="#0000008c">
          <QuestionFilled />
        </el-icon>
      </div>
      <el-select v-model="selectSetting" placeholder="No limit" style="width: 130px">
        <el-option label="No limit" value="value1" />
        <el-option label="Set limit" value="value2" />
      </el-select>
    </div>

    <div class="wrap-main">
      <div class="font-b color-b">Products</div>
      <div class="font-12 font-b color-c" style="margin: 10px 0 20px">
        <span>Create or select an product selection with 2 to 3 products to create a bundle deal promotion. </span>
        <span class="font-b color-g hover-pointer" @click="openTipsDialog('bundle')">Product bundle introduction</span>
      </div>
      <div class="flex-box font-14 font-b color-c"> Selected Product Bundle </div>

      <div style="margin: 10px 0">
        <el-input style="width: 50%;margin-right: 10px" disabled />
        <el-button color="#f2f2f2" @click="openTipsDialog('reselect')">Reselect</el-button>
      </div>

      <div class="font-12 font-b color-c" style="margin: 20px 0 30px">
        <span>After selecting an existing product selection, you can no longer add or delete the products in it, but you
          can instead choose to </span>
        <span class="color-g hover-pointer" @click="openTipsDialog('reselect')">create a new product selection.</span>
      </div>

      <div class="flex-box font-14 font-b color-c"> Bundle deal price range:-- </div>
      <div class="" style="margin: 30px 0 25px">
        <span class="color-b"> <code class="font-14 font-b color-g">2</code> products</span>
        <span> | </span>
        <span class="color-b"> <code class="font-14 font-b color-g">0</code> selected</span>
      </div>

      <div class="table-wrap">
        <el-table
:data="tableData" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh"
          @selection-change="selectionChange">
          <el-table-column type="selection" width="30" />
          <el-table-column label="Product Name" align="right" show-overflow-tooltip min-width="200px">
            <template #default="scope">
              <div class="flex-box">
                <img :src="scope.row.product.pics" style="width: 40px;height: 40px;margin-right: 10px" />
                <div style="flex: 1;text-align: start">
                  <div class="font-14 color-b font-b-500 two-lines" style="width: 100%;">
                    {{ scope.row.product.name }}
                  </div>
                  <div class="font-12 color-c font-b-500">
                    <span>ID: {{ scope.row.product.id }}</span>
                    <el-icon class="m-l-10" color="#0000008c">
                      <CopyDocument />
                    </el-icon>
                  </div>
                </div>
              </div>
              <div style="margin-top: 12px">{{ scope.row.ProductName }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="OriginalPrice" label="Original Price" show-overflow-tooltip>
            <template #default="scope">
              <div style="margin-top: 60px">RM{{ scope.row.OriginalPrice }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="DealPrice" label="Deal Price" show-overflow-tooltip>
            <template #default="scope">
              <div style="margin-top: 60px">
                <span class="m-r-10 font-b-500 color-b">RM</span>
                <el-input style="width: 80%;" v-model="scope.row.DealPrice" prefix-icon="RM" />
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="Stock" label="Stock" show-overflow-tooltip>
            <template #default="scope">
              <div style="margin-top: 60px">{{ scope.row.Stock }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="Status" label="Status" show-overflow-tooltip>
            <template #default="scope">
              <el-tag type="success"> {{ scope.row.status || 'Live' }}</el-tag>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <el-pagination
style="justify-content: flex-end;margin-top: 20px;" small :total="40" :page-sizes="[10, 20, 50]"
        layout="prev, pager, next, sizes" />
    </div>


    <el-affix position="bottom" :offset="0">
      <div class="wrap-footer flex-box flex-jc-sb">
        <div class="font-14">
          <span class="color-b font-b-500">By clicking "Agree & Publish", you agree to </span>
          <span class="color-g font-b-500 hover-pointer" @click="goWebLink"> the TikTok Shop Seller Promotional Tools
            Terms &
            Conditions</span>
        </div>
        <div class="">
          <el-button color="#ddd" @click="Cancel">Cancel</el-button>
          <el-button color="#009995">Agree & Publish</el-button>
        </div>
      </div>
    </el-affix>


  </div>

  <el-dialog v-model="isDialogShow" width="40%" align-center :show-close="false">
    <template #header>
      <div class="flex-box font-20">
        <el-icon class="m-r-10" color="#000">
          <WarningFilled />
        </el-icon>
        <span class="font-b color-b" v-if="isDialogType === 'bundle'">Product bundle introduction</span>
        <span class="font-b color-b" v-else>Are you sure to reselect the product bundle?</span>
      </div>
    </template>

    <template v-if="isDialogType === 'bundle'">
      <div class="" style="padding: 0 25px">
        <div class="font-14 color-b font-b-500">What is product bundle?</div>
        <div class="font-12 color-c font-b-500">Product bundle is a group of products that can sold together</div>
        <div class="font-14 color-b font-b-500" style="margin-top: 10px">Where can I go to manage product selections?
        </div>
        <div class="font-12 color-c font-b-500">You can manage this from the Products-Product bundle</div>
      </div>
    </template>
    <template v-else>
      <div style="padding: 0 25px" class="font-12 color-c font-b-500">The information of the added products will be
        cleared.</div>
    </template>

    <template #footer>
      <div class="dialog-footer">
        <el-button v-if="isDialogType === 'reselect'" @click="isDialogShow = false">Cancel</el-button>
        <el-button color="#009995" @click="dialogEnter"> OK </el-button>
      </div>
    </template>
  </el-dialog>

</template>

<script lang="ts" setup>
import { ElMessage, ElMessageBox } from 'element-plus'
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router';
const router = useRouter()

let startTime = ref('')
let endTime = ref('')
let radioSetting = ref('2')
let selectSetting = ref('value1')

const tableData = reactive([
  { product: { pics: import('@/assets/imgs/icon1.png'), name: 'product name', id: '546846436556132165611' }, ProductName: 'CCTV-SD card', OriginalPrice: '158.00', DealPrice: '', Stock: '100', Status: '111' },
  { product: { pics: import('@/assets/imgs/icon1.png'), name: 'product name', id: '546846436556132165612' }, ProductName: 'CCTV-SD card', OriginalPrice: '158.00', DealPrice: '', Stock: '100', Status: '111' },
  { product: { pics: import('@/assets/imgs/icon1.png'), name: 'product name', id: '546846436556132165613' }, ProductName: 'CCTV-SD card', OriginalPrice: '158.00', DealPrice: '', Stock: '100', Status: '111' },
])

let selectList = ref([])
const selectionChange = (val) => {
  selectList.value = val
}

let isDialogShow = ref(false)
let isDialogType = ref('')
const openTipsDialog = (type) => {
  isDialogType.value = type
  isDialogShow.value = true
}
const dialogEnter = () => {
  isDialogShow.value = false
  if (isDialogType.value === 'reselect') {
    ElMessage({
      message: 'success',
      type: 'success',
    })
  }
}

//时间选择器禁用
const disabledDate = (datetime) => {
  const date = +new Date(datetime)
  const newDate = +new Date().setHours(0, 0, 0, 0)
  if (date < newDate) {
    return true
  } else {
    return false
  }
}

let isCancel = ref(false)
const Cancel = () => {
  isCancel.value = true
  ElMessageBox.confirm('Discard your changes?', '', {
    confirmButtonText: 'Discard',
    cancelButtonText: 'Cancel',
    type: 'warning',
  }).then(() => {
    goBack()
  })
}

const goWebLink = () => {
  // tiktok 官方说明
  window.open('https://seller-my.tiktok.com/university/essay?role=1&knowledge_id=5392160199411457&from=other&article_type=agreement&identity=2', '_blank')
}

const goBack = () => {
  router.push('/products/bundles')
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.img-wrap {
  position: relative;
  margin-right: 30px;

  .img-tips {
    position: absolute;
    bottom: -20px;
    left: 0;
    width: max-content;
  }

  img {
    width: 140px;
    height: 240px;
    border-radius: 5px;
  }
}

.wrap-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  margin-bottom: 20px;
  background-color: #f5f7f9;

  .head-left {
    width: max-content;

    .head-title {
      font-size: 28px;
      font-weight: 500;
    }
  }

  .head-right {
    display: flex;
    align-items: center
  }
}

.wrap-main {
  padding: 30px 20px;
  margin-bottom: 20px;
  background-color: #fff;
  border-radius: 10px;
}

.wrap-footer {
  padding: 20px 0;
  background-color: #f5f7f9;
}
</style>
