<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-11 14:13:08
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-29 17:58:48
 * @FilePath: OzonStepWizard.vue
 * @Descripttion: 创建促销
-->

<template>
  <div class="view-wrap">

    <div class="wrap-head">
      <div class="head-left">
        <div class="flex-box hover-pointer" @click="goBack">
          <el-icon color="#0000008c">
            <ArrowLeft />
          </el-icon>
          <span class="color-c">Shipping fee discount</span>
        </div>
        <div class="head-title color-b">Create new promotion</div>
      </div>
    </div>

    <div class="wrap-main flex-box flex-al-s flex-jc-sb">
      <div style="width: 50%">
        <div class="font-b color-b">Basic information</div>
        <div style="margin: 30px 0 10px">Promotion name</div>
        <el-input v-model="promotionName" maxlength="50" show-word-limit />

        <div style="margin: 15px 0 10px">
          <div class="font-b-500 color-b m-b-10">Promotion period</div>
          <el-radio-group :disabled="fromType == 'edit'" v-model="periodType" class="m-b-10">
            <el-radio value="Indefinite" label="Indefinite">
              <template #default>
                <div class="flex-box">
                  <div class="">Indefinite</div>
                  <el-tooltip
                    content="The promotion will take effect as soon as it is created, and won't expire unless deactivated by the seller."
                    placement="top-start">
                    <el-icon class="m-l-5" color="#0000008c">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
              </template>
            </el-radio>
            <el-radio value="Specific period" label="Specific period" />
          </el-radio-group>
          <div v-if="periodType === 'Specific period'" class="flex-box">
            <el-date-picker
style="width: 48.5%" v-model="specificStartTime" type="datetime" placeholder="Start time"
              :disabled="fromType == 'edit'" :editable="false" :clearable="false" :disabled-date="disabledDate"
              format="MM/DD/YYYY hh:mm(GMT+8)" value-format="YYYY-MM-DD hh:mm:ss" />
            <span> - </span>
            <el-date-picker
style="width: 48.5%" v-model="specificEndTime" type="datetime" placeholder="End time"
              :editable="false" :clearable="false" :disabled-date="disabledDate" format="MM/DD/YYYY hh:mm(GMT+8)"
              value-format="YYYY-MM-DD hh:mm:ss" />
          </div>
        </div>

        <div style="margin: 15px 0 10px">
          <div class="font-b-500 color-b m-b-10">Shipping areas</div>
          <el-radio-group :disabled="fromType == 'edit'" v-model="areasType" class="m-b-10">
            <el-radio value="All areas" label="All areas" />
            <el-radio value="Specific areas" label="Specific areas" />
          </el-radio-group>
          <div v-if="areasType === 'Specific areas'" class="flex-box">
            <el-select v-model="specificAreas" multiple placeholder="Select areas" style="width: 100%">
              <el-option label="Federal Territory of Kuala Lumpur" value="Federal Territory of Kuala Lumpur" />
              <el-option label="Federal Territory of Labuan" value="Federal Territory of Labuan" />
              <el-option label="Federal Territory of Putrajaya" value="Federal Territory of Putrajaya" />
              <el-option label="Johor State" value="Johor State" />
              <el-option label="Kedah State" value="Kedah State" />
              <el-option label="Kelantan State" value="Kelantan State" />
              <el-option label="Melaka State" value="Melaka State" />
              <el-option label="Negeri Sembilan State" value="Negeri Sembilan State" />
              <el-option label="Pahang Darul Makmur State" value="Pahang Darul Makmur State" />
              <el-option label="Penang State" value="Penang State" />
              <el-option label="Perak State" value="Perak State" />
              <el-option label="Perlis State" value="Perlis State" />
              <el-option label="Sabah State" value="Sabah State" />
              <el-option label="Sarawak State" value="Sarawak State" />
              <el-option label="Selangor State" value="Selangor State" />
              <el-option label="Terengganu State" value="Terengganu State" />
            </el-select>
          </div>
        </div>

      </div>
      <div class="flex-box" style="width: 45%;padding: 50px 0 20px">
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/44e2094f.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">Product tag</span>
        </div>
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/22873580.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">Product detail page</span>
        </div>
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/68d770d2.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">Shopping cart</span>
        </div>
      </div>
    </div>

    <div class="wrap-main">
      <div class="flex-box">
        <div class="font-b color-b m-r-5">Discount settings</div>
        <el-tag type="primary">
          <el-tooltip
content="The shipping fee discount is offered to the customer and covered by the seller."
            placement="top">
            <div class="flex-box">
              <span class="m-r-5">Cost borne by seller</span>
              <el-icon color="#409EFF">
                <QuestionFilled />
              </el-icon>
            </div>
          </el-tooltip>
        </el-tag>
      </div>

      <div style="margin: 30px 0 10px">
        <div class="font-b-500 color-b m-b-10">Shipping fee discount type</div>
        <el-radio-group :disabled="fromType == 'edit'" v-model="discountType" class="m-b-10">
          <el-radio value="Free shipping" label="Free shipping">
            <template #default>
              <div class="flex-box">
                <div class="">Free shipping</div>
                <el-tooltip content="You will cover the entire shipping fee for the customer." placement="top-start">
                  <el-icon class="m-l-5" color="#0000008c">
                    <QuestionFilled />
                  </el-icon>
                </el-tooltip>
              </div>
            </template>
          </el-radio>
          <el-radio value="Partial discount" label="Partial discount" />
        </el-radio-group>
        <div v-if="discountType === 'Partial discount'" class="flex-box">
          <el-input type="number" v-model="discountNum" placeholder="Please enter a value" style="width: 300px">
            <template #prepend>
              <span class="font-b color-b">RM</span>
            </template>
          </el-input>
        </div>

        <div style="margin: 30px 0 10px">
          <div class="font-b-500 color-b m-b-10">Promotion criteria</div>
          <el-radio-group v-model="criteriaType" class="m-b-10">
            <el-radio value="None" label="None" />
            <el-radio value="Minimum spend" label="Minimum spend">
              <template #default>
                <div class="flex-box">
                  <div class="">Minimum spend</div>
                  <el-tooltip
content="The order total that must be accrued to apply the shipping fee discount."
                    placement="top-start">
                    <el-icon class="m-l-5" color="#0000008c">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
              </template>
            </el-radio>
            <el-radio value="Minimum quantity of items" label="Minimum quantity of items">
              <template #default>
                <div class="flex-box">
                  <div class="">Minimum quantity of items</div>
                  <el-tooltip
content="The order total that must be accrued to apply the shipping fee discount."
                    placement="top-start">
                    <el-icon class="m-l-5" color="#0000008c">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
              </template>
            </el-radio>
          </el-radio-group>
          <div v-if="criteriaType === 'Minimum spend'">
            <el-input type="number" v-model="minSpend" placeholder="Please enter a value" style="width: 300px">
              <template #prepend>
                <span class="font-b color-b">RM</span>
              </template>
            </el-input>
          </div>
          <div v-if="criteriaType === 'Minimum quantity of items'">
            <el-input-number v-model="minNum" :min="1" :max="10" />
          </div>
        </div>


      </div>
    </div>

    <div class="wrap-main">
      <div class="font-b color-b m-b-5">Applies to</div>
      <div class="font-12 font-b-500 color-c m-b-20">The promotion can apply to either the entire shop or specific
        products
        only.</div>

      <el-radio-group v-model="appliesType" class="m-b-10">
        <el-radio value="Entire shop" label="Entire shop" />
        <el-radio value="Specific products" label="Specific products" />
      </el-radio-group>

      <div v-if="appliesType === 'Specific products'" class="m-b-20">
        <el-button v-if="appliesType === 'Specific products'" color="#eee" @click="openDialog">Select
          Products</el-button>
      </div>

      <div class="table-wrap" v-if="productsList.length">
        <el-table :data="productsList" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh">
          <el-table-column label="Product Name" show-overflow-tooltip width="300px">
            <template #default="scope">
              <div class="flex-box">
                <img
:src="scope.row.productImages.split(',')[0] || ''"
                  style="width: 40px;height: 40px;margin-right: 10px" />
                <div style="flex: 1;text-align: start">
                  <div class="font-14 color-b font-b-500 two-lines" style="width: 100%;">
                    {{ scope.row.productName }}
                  </div>
                  <div class="font-12 color-c font-b-500">
                    <span>ID: {{ scope.row.id }}</span>
                    <el-icon class="m-l-10" color="#0000008c">
                      <CopyDocument />
                    </el-icon>
                  </div>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="OriginalPrice" label="Original Price" show-overflow-tooltip>
            <template #default>
              <div>RM --</div>
            </template>
          </el-table-column>
          <el-table-column prop="Stock" label="Stock" show-overflow-tooltip>
            <template #default="scope">
              <div>{{ scope.row.stock || '--' }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="Status" label="Status" show-overflow-tooltip>
            <template #default="scope">
              <el-tag type="success"> {{ scope.row.status || 'Live' }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Action" show-overflow-tooltip>
            <template #default="scope">
              <div class="font-14 font-b color-g hover-pointer" @click="removeProduct(scope.$index)">Delete</div>
            </template>
          </el-table-column>
        </el-table>
      </div>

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
          <el-button color="#009995" @click="agreePublish">Agree & Publish</el-button>
        </div>
      </div>
    </el-affix>

  </div>

  <el-dialog v-model="dialogVisible" title="Add products">
    <div class="dialog-wrap">
      <div class="dialog-search">
        <el-select placeholder="All Categories" style="width: 200px;margin-right: 10px">
          <el-option label=" " value=" " />
        </el-select>
        <el-input
v-model="params.productName" :suffix-icon="Search" placeholder="Search product name/ID"
          @keydown.enter="getProducts" />
      </div>
      <div class="table-wrap">
        <el-table
:data="productTable" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh"
          @selection-change="selectionChange">
          <el-table-column type="selection" width="30" />
          <el-table-column prop="productName" label="Product" show-overflow-tooltip min-width="200px">
            <template #default="scope">
              <div class="flex-box">
                <img
:src="scope.row.productImages.split(',')[0] || ''"
                  style="width: 40px;height: 40px;margin-right: 10px" />
                <div style="flex: 1">
                  <el-tooltip effect="dark" :content="scope.row.productName" placement="top">
                    <div class="font-14 font-b color-b two-lines" style="width: 100%;">
                      {{ scope.row.productName }}
                    </div>
                  </el-tooltip>
                  <div class="font-12 color-c ">ID: {{ scope.row.id }}</div>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="price" label="Price" show-overflow-tooltip>
            <template #default>
              <div>RM--</div>
            </template>
          </el-table-column>
          <el-table-column prop="stock" label="Stock" show-overflow-tooltip>
            <template #default>
              <div>--</div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <el-pagination
style="justify-content: flex-end" small v-model:current-page="params.pageNo"
        v-model:page-size="params.pageSize" :total="total" :page-sizes="[10, 20, 50]"
        layout="prev, pager, next, sizes" />

    </div>
    <template #footer>
      <div class="dialog-footer">
        <div class="btn-left color-c font-14 font-b">
          <span :style="{ color: selectList.length > 1000 ? 'red' : '#009995' }">{{ selectList.length }}</span> / 1000
          products
          selected
        </div>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button
color="#009995" :disabled="!(selectList.length > 0 && selectList.length < 1000)"
          @click="submitDialog">
          Done
        </el-button>
      </div>
    </template>
  </el-dialog>

</template>

<script lang="ts" setup>
import { Search } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ref, reactive, onMounted } from 'vue'
import { queryProdectPage } from '@/api/tiktok/product'
import { addPromotions, reqPromotionById, updatePromotion } from '@/api/tiktok/promotions'
import { useRouter, useRoute } from 'vue-router';
const router = useRouter()
const route = useRoute()
const promotionID = route.query.id || null
const fromType = route.query.from || ''

onMounted(() => {
  if (promotionID) getPromotionById()
})

const getPromotionById = async () => {
  const res = await reqPromotionById(promotionID)
  promotionName.value = res.name || ''

  if (res.sanPromotionType == 1) {
    periodType.value = 'Specific period'
    specificStartTime.value = res.beginTime
    specificEndTime.value = res.endTime
  }else {
    periodType.value = 'Indefinite'
  }

  if (res.sanPromotionType == 1) {
    areasType.value = 'Specific areas'
    specificAreas.value = res.shippingAreas.split(',')
  }else {
    areasType.value = 'All areas'
  }

  if (res.shippingDiscountType == 1) {
    discountType.value = 'Partial discount'
    discountNum.value = res.shippingDiscounts
  } else {
    discountType.value = 'Free shipping'
  }

  if (res.shippingCriteria == 1) {
    criteriaType.value = 'Minimum spend'
    minSpend.value = res.shippingMinMoney
  } else if (res.shippingCriteria == 2) {
    criteriaType.value = 'Minimum quantity of items'
    minNum.value = res.shippingMinCount
  } else {
    criteriaType.value = 'None'
  }

  if (res.appliesTo == 1) {
    appliesType.value = 'Specific products'
    productsList.value = res.activityProductsDOList.map((item: any) => {
      return {
        id: item.productIdNumber || '',
        productName: item.productName || '',
        productImages: item.productImages || '',
        brand: item.brand || '',
      }
    })
  } else {
    appliesType.value = 'Entire shop'
  }
}

// 获取最新时间，并将格式转化为：04/28/2024 9:58:03 AM/PM
const getTime = (milli = 0, type = '') => {
  const Timestamp = (+new Date()) + milli
  const currentDate = new Date(Timestamp)
  const day = String(currentDate.getDate()).padStart(2, '0');
  const month = String(currentDate.getMonth() + 1).padStart(2, '0');
  const year = currentDate.getFullYear();
  let hours = currentDate.getHours();
  let minutes = currentDate.getMinutes();
  let seconds = type == 'GMT' ? currentDate.setSeconds(0) : currentDate.getSeconds();

  const period = (hours >= 12) ? 'PM' : 'AM';
  hours %= 12;
  hours = (hours === 0) ? 12 : hours;

  const timeString =
    type == 'GMT' ?
      `${month}/${day}/${year} ${hours}:${minutes.toString().padStart(2, '0')}} ${period}(GMT + 8)`
      :
      `${month}/${day}/${year} ${hours}:${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')} ${period}`;
  return timeString;
}

let promotionName = ref(`Shipping Discount ${getTime(0, '')}`) //促销名称
let periodType = ref('') //推广类型
let specificStartTime = ref('') //推广开始时间
let specificEndTime = ref('') //推广结束时间
let areasType = ref('') //区域类型
let specificAreas = ref([]) //具体区域
let discountType = ref('') //折扣类型
let discountNum = ref(null) //折扣数额
let criteriaType = ref('') // 标准类型
let minSpend = ref(null)//最低花费
let minNum = ref(3)//最小数量
let appliesType = ref('')//适用类型
let productsList = ref([])//选择的产品

// 添加产品弹框------------------------------------------------
const params = reactive({
  pageNo: 1,
  pageSize: 10,
  productName: ''
})
let total = ref(0)
const productTable = ref([])
const getProducts = async () => {
  const res = await queryProdectPage(params)
  productTable.value = res.list || []
  total.value = res.total || 0
}
let dialogVisible = ref(false)
const openDialog = () => {
  productsList.value = []
  selectList.value = []
  Object.assign(params, {
    pageNo: 1,
    pageSize: 10,
    productName: ''
  })
  getProducts()
  dialogVisible.value = true
}
let selectList = ref([])
const selectionChange = (val) => {
  selectList.value = val
}
const submitDialog = () => {
  dialogVisible.value = false
  productsList.value = selectList.value
}
//------------------------------------------------------------

const removeProduct = (index) => {
  productsList.value.splice(index, 1)
}
const agreePublish = async () => {
  // let promotionName = ref(`Shipping Discount ${getTime(0, '')}`) //促销名称
  // let periodType = ref('All channels') //推广类型
  // let specificStartTime = ref('') //推广开始时间
  // let specificEndTime = ref('') //推广结束时间
  // let areasType = ref('') //区域类型
  // let specificAreas = ref([]) //具体区域
  // let discountType = ref('') //折扣类型
  // let discountNum = ref(0) //折扣数额
  // let criteriaType = ref('') // 标准类型
  // let minSpend = ref(0)//最低花费
  // let minNum = ref(3)//最小数量
  // let appliesType = ref('')//适用类型
  // let productsList = ref([])//选择的产品

  if (!promotionName.value) return ElMessage.error('Please enter promotion name')

  const params: any = {
    type: 4,//活动类型 0产品折扣 1闪购 2买的多省的多 3购买赠礼 4运费折扣 5优惠券 6捆绑交易
    name: promotionName.value,//促销活动名称

    sanPromotionType: 0,//促销时间类型(闪购使用） 0是立即生效 1是安排时间
    // beginTime: '',//开始使用期限
    // endTime: '',//结束使用期限

    shippingType: 0,//发货地区类型（运费） 0所有区域 1指定区域
    // shippingAreas: '',//发货地址 用,隔开

    shippingDiscountType: 0,//运费折扣类型 0免运费 1部分折扣
    // shippingDiscounts: 0,//运费折扣值

    shippingCriteria: 0,//运费折扣标准 0无限制 1最低消费 2最小购买数量
    // shippingMinMoney: 0,//最低消费额
    // shippingMinCount: 3,//最低购买数量

    appliesTo: 0,//适用于类型 0整个商店 1部分产品
    // voucherSettingDO: [],
  }

  if (!periodType.value) return ElMessage.error('Please choose promotion period type')
  else if (periodType.value === 'Specific period') {
    params.sanPromotionType = 1
    if (!specificStartTime.value || !specificEndTime.value) return ElMessage.error('Please choose specific period')
    params.beginTime = specificStartTime.value
    params.endTime = specificEndTime.value
  } else {
    params.beginTime = getCurrentDate()
    specificStartTime.value = ''
    specificEndTime.value = ''
  }

  if (!areasType.value) return ElMessage.error('Please choose shipping areas type')
  else if (areasType.value === 'Specific areas') {
    params.shippingType = 1
    if (!specificAreas.value.length) return ElMessage.error('Please choose specific areas value')
    params.shippingAreas = specificAreas.value.join(',')
  } else specificAreas.value = []

  if (!discountType.value) return ElMessage.error('Please choose shipping fee discount type')
  else if (discountType.value === 'Partial discount') {
    params.shippingDiscountType = 1
    if (!discountNum.value) return ElMessage.error('Please enter partial discount value')
    params.shippingDiscounts = +discountNum.value
  } else discountNum.value = null

  if (!criteriaType.value) return ElMessage.error('Please choose promotion criteria type')
  else if (criteriaType.value === 'Minimum spend') {
    params.shippingCriteria = 1
    if (!minSpend.value) return ElMessage.error('Please enter minimum spend value')
    params.shippingMinMoney = +minSpend.value
  } else if (criteriaType.value === 'Minimum quantity of items') {
    params.shippingCriteria = 2
    if (!minNum.value) return ElMessage.error('Please enter minimum quantity of items value')
    params.shippingMinCount = minNum.value
  } else {
    minSpend.value = null
    minNum.value = 3
  }

  if (!appliesType.value) return ElMessage.error('Please choose applies to type')
  else if (appliesType.value === 'Specific products') {
    params.appliesTo = 1
    if (!productsList.value.length) return ElMessage.error('Please select products value')
    params.voucherSettingDO = productsList.value.map((item: any) => {
      return {
        productIdNumber: item.id,//产品id
        productName: item.productName,
        productImages: item.productImages,
        brand: item.brand,
      }
    })
  } else productsList.value = []

  if(fromType === 'edit') {
    params.id = promotionID
    await updatePromotion(params)
  }else {
    await addPromotions(params)
  }
  ElMessage.success('Create Success')
  goBack()
}

const getCurrentDate = () => {
  const date = new Date()
  // 获取年、月、日、小时和分钟
  let year = date.getFullYear();
  let month = String(date.getMonth() + 1).padStart(2, '0');
  let day = String(date.getDate()).padStart(2, '0');
  let hours = String(date.getHours()).padStart(2, '0');
  let minutes = String(date.getMinutes()).padStart(2, '0');
  let seconds = String(date.getSeconds()).padStart(2, '0');

  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
}
// ------------------------------------------------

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

const goBack = () => {
  router.push('/promotions/tools')
}

const goWebLink = () => {
  // tiktok 官方说明
  window.open('https://seller-my.tiktok.com/university/essay?role=1&knowledge_id=5392160199411457&from=other&article_type=agreement&identity=2', '_blank')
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
    left: 50%;
    width: max-content;
    transform: translateX(-50%);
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

.bg-c-box {
  padding: 30px;
  background-color: #f5f5f5;
  border-radius: 5px;
}

.dialog-footer {
  position: relative;

  .btn-left {
    position: absolute;
    bottom: 0;
    left: 0;
  }

}

.dialog-wrap {
  position: relative;

  .dialog-search {
    display: flex;
    margin: 20px 0;
  }

  .table-wrap {
    margin: 20px 0;
    border: 1px solid #f5f5f5;
  }

}
</style>
