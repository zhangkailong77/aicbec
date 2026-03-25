<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-11 14:13:08
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-29 19:02:41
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
          <span class="color-c">Flash Deal</span>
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
          <div class="font-b-500 color-b m-b-10">Display channel</div>
          <el-radio-group :disabled="fromType == 'edit'" v-model="displayType" class="m-b-10">
            <el-radio value="All channels" label="All channels" />
            <el-radio value="LIVE only" label="LIVE only" />
          </el-radio-group>
          <div class="font-12 color-c font-b-500">
            <span v-show="displayType == 'All channels'">Customers will see the promotion across TikTok (in your
              shop, Shopping Center, LIVE videos, and more).</span>
            <span v-show="displayType == 'LIVE only'">Only viewers of your shop's LIVE will see the promotion.</span>
          </div>
        </div>

        <template v-if="displayType == 'All channels'">
          <div class="flex-box" style="margin: 15px 0 10px">
            <span>Promotion period</span>
            <el-icon class="m-l-10" color="#0000008c">
              <QuestionFilled />
            </el-icon>
          </div>
          <div>
            <el-date-picker
style="width: 48.5%" v-model="startTime" type="datetime"
              placeholder="Promotion period start time" :disabled="fromType == 'edit'" :editable="false"
              :clearable="false" :disabled-date="disabledDate" format="MM/DD/YYYY hh:mm(GMT+8)"
              value-format="YYYY-MM-DD hh:mm:ss" />
            <span> - </span>
            <el-date-picker
style="width: 48.5%" v-model="endTime" type="datetime"
              placeholder="Promotion period end time" :disabled="!startTime" :editable="false" :clearable="false"
              :disabled-date="disabledDate" format="MM/DD/YYYY hh:mm(GMT+8)" value-format="YYYY-MM-DD hh:mm:ss" />
          </div>
        </template>
        <template v-else>
          <div class="font-b color-b m-b-10">Promotion period</div>
          <div class="font-12 color-c font-b-500 m-b-10">
            LIVE Flash Deal duration must be no less than 1 minute and no more than 20 minutes. As a pre-launch, viewers
            will see a countdown timer for up to 5 minutes, depending on the promotion start time.
          </div>
          <el-radio-group :disabled="fromType == 'edit'" v-model="promotionPType" class="m-b-10">
            <el-radio value="Effective immediately" label="Effective immediately" />
            <el-radio value="Schedule start date" label="Schedule start date" />
          </el-radio-group>
          <div class="font-12 color-c font-b-500 m-b-20">
            <span v-show="promotionPType == 'Effective immediately'">
              Flash Deal will appear in your LIVE 1 minute after submitting. Suitable for ongoing LIVE videos.
            </span>
            <span v-show="promotionPType == 'Schedule start date'">
              Once you go LIVE, viewers will see Flash Deal at the start date and time you schedule.
            </span>
          </div>

          <template v-if="promotionPType == 'Schedule start date'">
            <div class="m-b-20">
              <div class="font-b color-b m-b-10">Start date</div>
              <el-date-picker
v-model="durationStartTime" type="datetime" placeholder="Promotion period start time"
                :disabled="fromType == 'edit'" :editable="false" :clearable="false" :disabled-date="disabledDate"
                format="MM/DD/YYYY hh:mm:ss(GMT+8)" value-format="YYYY-MM-DD hh:mm:ss" />
            </div>
          </template>

          <template v-if="promotionPType">
            <div class="font-b color-b m-b-10">Duration (minutes)</div>
            <el-input-number v-model="durationMinutes" :min="1" :max="20" />
          </template>

        </template>

      </div>
      <div class="flex-box" style="width: 40%;padding: 50px 0 20px">
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/4f011f36.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">All channels</span>
        </div>
        <div class="img-wrap">
          <img src="@/assets/imgs/tiktok/46481e09.png" class="img-style" />
          <span class="img-tips color-c font-12 font-b">LIVE only</span>
        </div>
      </div>
    </div>

    <div class="wrap-main">
      <div class="font-b color-b m-b-10">Products</div>
      <div v-if="promotionID" class="font-12 color-c font-b-500 m-b-20">
        The discount can apply to either specific products or specific variations. View
        <span class="font-b color-g"> flash deal requirements</span>
      </div>
      <div v-else class="font-12 color-c font-b-500 m-b-20">
        The discount can apply to either specific products or specific variations.
      </div>
      <el-radio-group :disabled="fromType == 'edit'" v-model="productDiscountType" class="m-b-20">
        <el-radio value="Product-level" label="Product-level" />
        <el-radio value="Variation-level" label="Variation-level" />
      </el-radio-group>

      <div class="flex-box flex-jc-sb m-b-20">
        <div class="" v-if="productsList.length">
          <span class="color-g">{{ productsList.length }} </span>
          products
        </div>
        <el-button color="#eee" @click="openDialog">Select Product</el-button>
      </div>

      <div class="bg-c-box">
        <template v-if="!productsList.length">
          <div class="font-14 font-b color-b m-b-20">LIVE Flash Deal requirements</div>

          <div class="flex-box flex-jc-sb">
            <div class="" style="width: 50%;padding-right: 100px">
              <div class="font-12 font-b color-b m-b-10">Lowest price in 30 days</div>
              <div class="font-12 font-b-500 color-c">
                LIVE Flash Deal price must be lower than or equal to the lowest product price in the past 30 days,
                including seller-funded campaign price, co-funded platform incentives, seller product discount price,
                but excluding Brands Crazy Deals, and TikTok Shopping Center Flash Sale.
              </div>

            </div>
            <div class="" style="width: 50%;padding-right: 100px">
              <div class="font-12 font-b color-b m-b-10">Flash deal price is prioritized</div>
              <div class="font-12 font-b-500 color-c">
                LIVE Flash deal price takes precedence over campaign price. If a product you add to LIVE Flash Deal is
                also regirestered in the campaign, customers will see this product with Flash Deal price when you go
                LIVE.
              </div>
            </div>
          </div>
        </template>
        <template v-else>
          <div class="table-wrap">
            <el-table
:data="productsList" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh"
              @selection-change="selectionChange">
              <el-table-column type="selection" width="30" />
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
                  <div style="margin-top: 12px">
                    <span class="m-r-10">1 items</span>
                    {{ scope.row.brand }}
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="OriginalPrice" label="Original Price" show-overflow-tooltip>
                <template #default>
                  <div style="margin-top: 60px">RM --</div>
                </template>
              </el-table-column>
              <el-table-column prop="DealPrice" label="Deal Price" show-overflow-tooltip>
                <template #default="scope">
                  <div style="margin-top: 60px">
                    <span class="m-r-10 font-b-500 color-b">RM</span>
                    <el-input style="width: 80%;" v-model="scope.row.rate" prefix-icon="RM" />
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="Stock" label="Stock" show-overflow-tooltip>
                <template #default="scope">
                  <div style="margin-top: 60px">{{ scope.row.stock || '--' }}</div>
                </template>
              </el-table-column>
              <el-table-column prop="limit" label="Total Purchase Limit" show-overflow-tooltip width="170">
                <template #default>
                  <div style="margin-top: 60px">No limit</div>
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
        </template>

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

  if (res.sanDisplayChannel == 0) {
    displayType.value = 'All channels'
    startTime.value = res.beginTime
    endTime.value = res.endTime
  } else {
    displayType.value = 'LIVE only'
    if (res.sanPromotionType == 1) {
      promotionPType.value = 'Schedule start date'
      durationStartTime.value = res.beginTime
    } else {
      promotionPType.value = 'Effective immediately'
    }
    durationMinutes.value = res.sanDurationTime
  }

  productsList.value = res.activityProductsDOList.map((item: any) => {
    return {
      id: item.productIdNumber || '',
      productName: item.productName || '',
      productImages: item.productImages || '',
      brand: item.brand || '',
      rate: item.rate || 0
    }
  })
}

// 获取最新时间，并将格式转化为：04/28/2024 9:58:03 AM
const getTime = (milli = 0, type = '') => {
  const Timestamp = (+new Date()) + milli
  const date = new Date(Timestamp)
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  let hours = date.getHours();
  const minutes = String(date.getMinutes()).padStart(2, '0');
  const seconds = String(date.getSeconds()).padStart(2, '0');

  const period = (hours >= 12) ? 'PM' : 'AM';

  if(type === 'name') {
    return `${month}/${day}/${year} ${hours.toString().padStart(2, '0')}:${minutes}:${seconds} ${period}`
  }
  return `${year}-${month}-${day} ${hours.toString().padStart(2, '0')}:${minutes}:${seconds}`;
}

let promotionName = ref(`Flash Deal ${getTime(0, 'name')}`) //促销名称
const hTimestamp = 1000 * 60 * 60 //小时毫秒数
let startTime = ref(`${getTime(hTimestamp * 3)}`) //促销开始时间
let endTime = ref(`${getTime((hTimestamp * 3) + (hTimestamp * 24 * 2))}`) //促销结束时间

let displayType = ref('All channels') //促销类型 默认所有
let promotionPType = ref('') //推广期类型
let durationMinutes = ref(5) //促销时间
let durationStartTime = ref(`${getTime(hTimestamp * 3)}`) //促销开始时间
let productDiscountType = ref('Product-level')

// 添加产品弹框------------------------------------------------
let productsList = ref([])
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

let selectList = ref([])
const selectionChange = (val) => {
  selectList.value = val
}

const submitDialog = () => {
  dialogVisible.value = false
  productsList.value = selectList.value
}

const removeProduct = (index) => {
  productsList.value.splice(index, 1)
}

const agreePublish = async () => {
  if (!promotionName.value) return ElMessage.error('Please enter promotion name')

  const params: any = {
    type: 1,//活动类型 0产品折扣 1闪购 2买的多省的多 3购买赠礼 4 运费折扣 5优惠券 6 捆绑交易
    name: promotionName.value,//促销活动名称

    sanDisplayChannel: 0,//显示频道(用于闪购) 0是所有频道 1是仅限直播
    // beginTime: '',//开始使用期限
    // endTime: '',//结束使用期限
    // sanPromotionType: 0,//促销时间类型(闪购使用） 0是立即生效 1是安排时间
    // sanDurationTime: '',//持续时间（闪购）分钟数
    // beginTime: '',//安排时间
    
    activityProductsDOList: [],//所选产品列表
  }

  if (displayType.value == 'All channels') {
    if(!startTime.value || !endTime.value) return ElMessage.error('Please choose Promotion period')
    params.beginTime = startTime.value
    params.endTime = endTime.value
  } else {
    params.sanDisplayChannel = 1
    if (!promotionPType.value) return ElMessage.error('Please choose promotion period type')
    if(promotionPType.value == 'Effective immediately') {
      params.sanPromotionType = 0
    } else {
      params.sanPromotionType = 1
      if(!durationStartTime.value) return ElMessage.error('Please choose schedule start date')
      params.beginTime = durationStartTime.value
    }
    if(!durationMinutes.value) return ElMessage.error('Please enter duration (minutes) value')
    params.sanDurationTime = durationMinutes.value
  }

  // if(!productsList.value.length) return ElMessage.error('Please select product')
  params.activityProductsDOList = productsList.value.map((item: any) => {
    return {
      productIdNumber: item.id,//产品id
      productName: item.productName,
      productImages: item.productImages,
      brand: item.brand,
      // actualPrice: item.BigDecimal,//原价
      rate: item.rate,//现价
      // amount: 999,//库存
      // flag: 0,//是否开启活动
      // totalBuyFlag: 0,//0无限制购买1设定限制
      // totalBuyLimit: 0,//总购买限定值
      // rateMoney: 0,//折扣金额
      // buyFlag: 0,//买家购买限制0无限制购买1设定限制
      // buyLimit: 0,//买家购买限定值
    }
  })

  if (fromType === 'edit') {
    params.id = promotionID
    await updatePromotion(params)
  } else {
    await addPromotions(params)
  }
  ElMessage.success('Create Success')
  goBack()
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

const goWebLink = () => {
  // tiktok 官方说明
  window.open('https://seller-my.tiktok.com/university/essay?role=1&knowledge_id=5392160199411457&from=other&article_type=agreement&identity=2', '_blank')
}

const goBack = () => {
  router.push('/promotions/tools')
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
