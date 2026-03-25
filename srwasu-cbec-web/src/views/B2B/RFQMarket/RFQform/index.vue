<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 17:33:15
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <div class="rfq-form">
    <div class="rfq-form-box">
      <div class="rfq-form-left" v-if="fold">
        <header class="title">
          <span>采购需求详情</span>
        </header>
        <div class="form-left-content">
          <h3>
            <!-- {{ formData?.productName }} -->
            SAMSUNG Galaxy A14 4G LTE (128GB + 4GB) Unlocked Worldwide (Only T-Mobile/Mint/Metro USA Market) 6.6"" 50MP Triple Camera + (15W Wall Charger)
          </h3>
          <div class="form-left-item" v-for="(item, index) in leftList" :key="index">
            <template v-if="item.name == 'destinationCountryImg'">
              <div class="t">
                {{ item.label }}
              </div>
              <p>
                <el-image :src="item.value" v-if="item.value" />
              </p>
            </template>

            <template v-else-if="item.name == 'details'">
              <div class="t">
                <!-- {{ item.label }} -->
                [Shockproof Protection] Shockproof case specially designed for Samsung Galaxy A14 4G/5G (2023 released).Double layer structure made by premium flexible rubber and hard polycarbonate material can provide additional shock absorption protection.Reinforced corner effectively absorb bumps from any angle when dropping.

              </div>
              <p>
                <el-image :src="item.value" v-if="item.value" />
              </p>
            </template>

            <template v-else>
              <div class="t">{{ item.label }}</div>
              <p>
                {{ item.value }}
              </p>
            </template>
          </div>
          <div class="fold" @click="fold = !fold">
            <img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACgAAAA1CAYAAAAztqkoAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAABIAAAASABGyWs+AAAACXZwQWcAAAAoAAAANQBcHPjkAAABA0lEQVRo3u3Yvw7BUBQG8HvrDnQoRVJ7ExND4yW8gD8LMQuewWj2BNLJn91jMApJH0BCLobWUGWSiLW3uTd83wN8+SXn5AyH5iebMVE4mmwAgADKBgAIoGwAgADKBgAIoGwAgAAmUepYurEfVge7QaWvHNCxdGPVsntFnRU0SmP3CwW+cWaGmTwIeXvpucoAv3GNhTfbHv2bEsBaKRkcIYQwESXrTnnENJq63B9XkThC/uXM1N3DlAchz6VT2VXL7jmWbigF3B79W2PhzXgQcjPDTJFIYSNOCil0B7+R86bdVQr4iTz54Tl6PqO4fRQPTAABBBBAtQMggLIDIICyA+DPA19u8XAuABOqyAAAACV0RVh0ZGF0ZTpjcmVhdGUAMjAxNS0wMy0yMVQyMjozNTo1MSswODowMD0o3mwAAAAldEVYdGRhdGU6bW9kaWZ5ADIwMTUtMDMtMjFUMjI6MzU6NTErMDg6MDBMdWbQAAAAGXRFWHRTb2Z0d2FyZQBBZG9iZSBJbWFnZVJlYWR5ccllPAAAAABJRU5ErkJggg==" />
          </div>
        </div>
      </div>
      <div class="form-left-fold" v-else @click="fold = !fold">
        <div class="fold-item">
          采购需求详情
          <el-icon>
            <ArrowRight />
          </el-icon>
        </div>
      </div>
      <div class="rfq-form-right">
        <header class="title">
          <el-space :alignment="center" size="20">
            <span>报价表单</span>
            <el-button size="small" @click="handlerOpenOffer">我的报价模板</el-button>
          </el-space>
        </header>
        <div class="form-right-content">
          <div class="header">
            <div class="img-tip"></div>
            <span class="tip">
              您有充裕的报价时间，请详细填写报价详情，或者“使用<el-button type="text" @click="handlerOpenOffer">报价模板</el-button>”，提升交易转化
            </span>
          </div>
          <div class="content">
            <div class="content-form">
              <el-form label-position="top" v-loading="loading" ref="formRef" label-width="100px" :model="formLabelAlign" label-suffix=":">
                <div class="product-item" v-for="(item, index) in formLabelAlign.productList" :key="index">
                  <div class="form-item-margin item-margin-bewwten">
                    <span> 产品及价格{{ index + 1 }} </span>
                    <el-icon color="#409EFF" size="16px">
                      <Close v-if="formLabelAlign.productList.length > 1" @click="deleteProduct(index)" />
                    </el-icon>
                  </div>
                  <div class="form-item-margin">
                    <span>产品信息</span>
                    <span>
                      <el-button type="text" @click="handlerOpenProduct(index)">从我发布的产品导入</el-button>
                    </span>
                  </div>
                  <div class="form-item-margin">
                    <el-form-item
label="产品名称" :rules="{
        required: true,
        message: '产品名称不能为空',
        trigger: 'change'
      }" :prop="`productList[${index}].productName`">
                      <el-input v-model="item.productName" style="width: 456px" placeholder="请输入产品名称" />
                    </el-form-item>
                  </div>
                  <div class="form-item-margin">
                    <el-form-item label="产品编号" prop="productCode">
                      <el-input v-model="item.productCode" readonly disabled style="width: 304px" placeholder="请输入产品编号" />
                    </el-form-item>
                  </div>
                  <div class="form-item-margin" style="width: 684px">
                    <el-form-item
label="产品详情" :rules="{
        required: true,
        message: '产品详情不能为空',
        trigger: 'change'
      }" :prop="`productList[${index}].productInfo`">
                      <el-input type="textarea" resize="none" :maxlength="areaLength" v-model="item.productInfo" input-style="height:117px" style="width: 684px" show-word-limit placeholder="材料、尺寸、用途、工艺等等" />
                      <div class="tips">
                        <span class="color">{{
        8000 - item.productInfo.length
      }}</span>
                        <span>Characters Remaining</span>
                      </div>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin">
                    <el-form-item label="产品图片/文件" :prop="'productList' + index + '.productImgUrl'">
                      <div class="text-gray">
                        最多可添加<span class="color">6</span>个附件,每个附件大小不超过<span class="color">5MB</span>,支持的格式：jpg,jpeg,png,gif,tif,bmp,doc,xls,txt,pdf,zip,rar,docx,xlsx;
                      </div>
                      <div style="display: flex;width: 100%">
                        <mx-upload v-model:list="item.productImgUrl" />
           
                      </div>
                    </el-form-item>
                  </div>
                  <div class="price-list">
                    <span>价格详情</span>
                    <div class="price-box">
                      <div class="form-item-margin">
                        <el-form-item
label="装运条款" :rules="{
        required: true,
        message: '请选择装运条款',
        trigger: 'blur'
      }" :prop="`productList[${index}].shippingTerms`">
                          <el-select v-model="item.shippingTerms" class="m-2" placeholder="请选择装运条款">
                            <el-option v-for="ite in deliveryTermsList" :key="ite" :label="ite" :value="ite" />
                          </el-select>
                        </el-form-item>
                      </div>
                      <div class="form-item-margin">
                        <el-form-item
label="港口" :rules="{
        required: true,
        message: '请输入港口',
        trigger: 'blur'
      }" :prop="`productList[${index}].port`">
                          <el-input v-model="item.port" placeholder="请输入港口" />
                        </el-form-item>
                      </div>
                      <div class="form-item-margin">
                        <el-form-item
label="报价有效期" :rules="{
        required: true,
        message: '请选择报价有效期',
        trigger: 'blur'
      }" :prop="`productList[${index}].period`">
                          <el-date-picker value-format="YYYY-MM-DD HH:mm:ss" v-model="item.period" placeholder="选择日期" />
                        </el-form-item>
                      </div>
                      <div class="form-item-margin">
                        <el-form-item
label="货币单位" :rules="{
        required: true,
        message: '请选择货币单位',
        trigger: 'blur'
      }" :prop="`productList[${index}].unit`">
                          <el-select v-model="item.unit" class="m-2" placeholder="请选择货币单位">
                            <el-option v-for="ite in paymentCurrencyList" :key="ite" :label="ite" :value="ite" />
                          </el-select>
                        </el-form-item>
                      </div>
                      <div class="form-item-margin">
                        <el-form-item
label="数量单位" :rules="{
        required: true,
        message: '请选择数量单位',
        trigger: 'blur'
      }" :prop="`productList[${index}].numberUnit`">
                          <el-select v-model="item.numberUnit" class="m-2" placeholder="请选择数量单位">
                            <el-option v-for="ite in numUnitList" :key="ite.id" :label="ite.name" :value="ite.id" />
                          </el-select>
                        </el-form-item>
                      </div>
                      <div class="form-item-margin">
                        <el-form-item
label="付款方式" :rules="{
        required: true,
        message: '请选择付款方式',
        trigger: 'blur'
      }" :prop="`productList[${index}].payType`">
                          <el-select v-model="item.payType" class="m-2" placeholder="请选择付款方式">
                            <el-option v-for="ite in payTypeList" :key="ite" :label="ite" :value="ite" />
                          </el-select>
                        </el-form-item>
                      </div>
                    </div>
                  </div>
                  <div class="price-interval">
                    <div class="interval-item" v-for="(itv, $index) in item.intervalPrice" :key="$index">
                      <div class="form-item-margin">
                        <el-form-item
label="订购数量" :rules="{
        required: true,
        message: '请输入订购数量',
        trigger: 'blur'
      }" :prop="`productList[${index}].intervalPrice[${$index}].num`">
                          <el-input v-model="itv.num" style="width: 114px" placeholder="请输入订购数量" />
                          <span style="padding-left: 5px; font-size: 12px; color: #666">
                            Pieces 以上
                          </span>
                          <span style="font-size: 12px; color: #666">FOB USD</span>
                        </el-form-item>
                      </div>

                      <div class="form-item-margin">
                        <el-form-item
label="产品单价" :rules="{
        required: true,
        message: '请输入产品单价',
        trigger: 'blur'
      }" :prop="`productList[${index}].intervalPrice[${$index}].price`">
                          <el-input v-model="itv.price" style="width: 114px" placeholder="请输入产品单价" />
                          <span style="padding-left: 5px; font-size: 12px; color: #666">/ Pieces</span>
                        </el-form-item>
                      </div>
                      <span class="close" v-if="item.intervalPrice?.length > 1">
                        <el-icon color="#409EFF" size="16px">
                          <Close @click="handlerClose(index, $index)" />
                        </el-icon>
                      </span>
                    </div>
                    <div class="quo-add-price" v-if="3 - item.intervalPrice.length">
                      <el-button type="text" @click="hanlerAddPrice(index)">添加区间价格</el-button>
                      <span>（最多添加<span class="num">{{ 3 - item.intervalPrice.length }}</span>组）</span>
                    </div>
                  </div>
                </div>
                <div class="product-item add-product-price">
                  <div class="add-item" v-if="10 - formLabelAlign.productList.length">
                    <el-button type="text" @click="handlerAddMore">添加更多产品及价格 </el-button>
                    <span>（最多添加<span class="color">{{ 10 - formLabelAlign.productList.length }}</span>组）</span>
                  </div>
                  <div class="form-item-margin">
                    <span>报价补充信息</span>
                  </div>
                  <div class="form-item-margin">
                    <el-form-item label="">
                      <span class="item-margin-label label-nowrap">提供样品:</span>
                      <el-radio-group v-model="formLabelAlign.provideFlag" text-color="#ff6a00">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="0">否</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin" v-if="formLabelAlign.provideFlag == 1">
                    <el-form-item label="">
                      <div class="item-margin-label">提供免费样品:</div>
                      <el-radio-group v-model="formLabelAlign.provideFreeFlag" text-color="#ff6a00">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="0">否</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin" v-if="formLabelAlign.provideFlag == 1">
                    <el-form-item label="">
                      <span class="item-margin-label">样品运费支付方:</span>
                      <el-radio-group v-model="formLabelAlign.freightPayer">
                        <el-radio :label="0">买家</el-radio>
                        <el-radio :label="1">卖家</el-radio>
                        <el-radio :label="2">协商</el-radio>
                      </el-radio-group>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin" v-if="formLabelAlign.provideFlag == 1">
                    <el-form-item label="">
                      <span class="item-margin-label">提供样品:</span>
                      <div>
                        <span>确定后</span>
                        <el-input-number v-model="formLabelAlign.days" class="mx-4" :min="1" />
                        <span>天</span>
                      </div>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin" style="width: 684px">
                    <el-form-item
label="给买家的消息" :rules="{
        required: true,
        message: '给买家的消息不能为空',
        trigger: 'blur'
      }" prop="message">
                      <el-input type="textarea" resize="none" :maxlength="messageLength" v-model="formLabelAlign.message" input-style="height:117px" style="width: 684px" show-word-limit placeholder="您可以在此简要介绍公司，添加更多报价细节或其他相关信息。" />
                      <div class="tips">
                        <span class="color">{{
        messageLength - formLabelAlign.message.length
      }}</span>
                        <span>Characters Remaining</span>
                      </div>
                    </el-form-item>
                  </div>
                  <div class="form-item-margin">
                    <el-form-item label="文件上传" prop="fileList">
                      <div class="text-gray">
                        你可以上传更多详细信息，如：附件报价，过往成功解决方案，等（最多上传<span class="color">6</span>个附件,每个附件大小不超过<span class="color">5MB</span>
                      </div>
                      <div style="display: flex;width: 100%">
                        <el-upload action="#" list-type="picture-card" :limit="6" :auto-upload="false">
                          <el-icon>
                            <UploadFilled />
                          </el-icon>

                          <template #file="{ file }">
                            <div>
                              <el-image class="el-upload-list__item-thumbnail" :src="file.url" alt="" />
                              <span class="el-upload-list__item-actions">
                                <span v-if="!disabled" class="el-upload-list__item-delete" @click="handleDownload(file)">
                                  <el-icon>
                                    <Download />
                                  </el-icon>
                                </span>
                                <span v-if="!disabled" class="el-upload-list__item-delete" @click="handleRemove(file)">
                                  <el-icon>
                                    <Delete />
                                  </el-icon>
                                </span>
                              </span>
                            </div>
                          </template>
                        </el-upload>
                      </div>
                    </el-form-item>
                  </div>
                </div>
                <div class="product-item add-product-footer">
                  <h3 class="big-title"> 增值服务(非必选) </h3>
                  <el-checkbox v-model="formLabelAlign.addedServicesFlag" :false-label="0" :true-label="1">
                    <div class="footer-checked">
                      <el-icon>
                        <img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABYAAAASCAYAAABfJS4tAAAAvklEQVR42tWUPQrCQBSEvZLxAsJ6AH9qZUNSBBRs0ttpOgMpvUIgIKbxIoFcZuRZCGF48CIJYjHw2J35mH3FTgCMovHB3u8RTOe9FIYHfN04TU8QDbqK7JIjio5vyTwIODtfBfiBySxnVrACzTvQLtzWXHu+GrauhaAxQVkxw3VwUdyUpnrzXqt41E8KaJ6maWEGO7dks92jgxduxSH2/DH49zvebRNUVa0Gy/IO8VjApM3aYxbwNylncscZ1gvdZGjMZ+stPgAAAABJRU5ErkJggg==" />
                      </el-icon>
                      <span>报价置顶服务</span>
                      <span class="top-style">选择此服务该条报价将在买家查看报价列表中置顶。</span>
                      <el-icon :color="formLabelAlign.addedServicesFlag == 1 ? '#409EFF' : '#333'" size="12px">
                        <QuestionFilled />
                      </el-icon>
                    </div>
                  </el-checkbox>
                  <div class="big-title-tips">
                    <el-icon size="12px" color="#333">
                      <WarningFilled />
                    </el-icon>
                    <span style="padding-left: 5px">报价顶服务次数为0，无法选择此服务。</span>
                  </div>
                </div>
              </el-form>
            </div>
          </div>
        </div>
        <div class="userinfo">
          <el-button type="text" link size="small" @click="show = !show">您的联系方式和公司信息将随报价一同发送给买家
            <el-icon>
              <CaretBottom />
            </el-icon>
          </el-button>
          <div class="userbox" v-show="show">
            <div class="items">
              <div class="items-content">
                <span class="label">公司名称:</span>
                <span class="value">公司名称21</span>
              </div>
              <el-button type="text" @click="updateUserInfo">修改</el-button>
            </div>
            <div class="items">
              <div class="items-content">
                <span class="label">邮箱:</span>
                <span class="value"> 850490791@qq.com </span>
              </div>
            </div>
          </div>
        </div>
        <div class="footer">
          <el-button @click="handlerSave">保存报价模板</el-button>
          <el-button color="#ff6a00" style="color: #fff" @click="handlerSubmit">提交报价</el-button>
        </div>
      </div>
    </div>
  </div>
  <offer-dialog v-model:visiable="offerVisiable" v-if="offerVisiable" @submit="offerSubmit" />
  <product-dialog v-model:visiable="productVisiable" v-if="productVisiable" @submit="productSubmit" />
</template>

<script lang="ts" setup>
import {
  ArrowRight,
  UploadFilled,
  Close,
  QuestionFilled,
  WarningFilled,
  CaretBottom,
  Delete,
  Download
} from '@element-plus/icons-vue'
import offerDialog from './components/offerDialog.vue'
import productDialog from './components/productDialog.vue'
import { create as offerCreate, update as offerUpdate } from '@/api/B2B/offer/index'
import { get as businessInfoGet, FormFace } from '@/api/B2B/businessInfo/index'
import mxUpload from './components/mxUpload.vue'
import { get as offerGet } from '@/api/B2B/offer/index'
import { ElMessage, ElMessageBox } from 'element-plus'
import { uploadImgs } from '@/api/B2B/attestation/index'
import { page as dictPage } from '@/api/B2B/dict/index'
import { create as offerConcernCreate } from '@/api/B2B/offerConcern/index'
import { create as modelCreate, update as modelUpdate } from '@/api/B2B/rfq/model'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()


const router = useRouter()
const { currentRoute } = router
const show = ref<boolean>(false)
const offerVisiable = ref<boolean>(false)
const productVisiable = ref<boolean>(false)

const areaLength: number = 8000
const messageLength: number = 2000
// 要导入的产品index
const loading = ref(false)
const currentIndex = ref(0)
const fold = ref<boolean>(true)
const idsState = reactive({
  productPriceInfoId: '',
  ids: ''
})
const formData = ref({})
const imgUpload = ref([[]])
const productList = [
  {
    productName: '',
    productCode: '',
    productInfo: '',
    productImgUrl: [],
    shippingTerms: '',
    port: '',
    period: '',
    unit: '',
    numberUnit: '',
    payType: '',
    intervalPrice: [
      {
        num: '',
        price: ''
      }
    ]

  }
]
const formLabelAlign = reactive({
  productList,
  productPriceInfoId: '',
  provideFlag: null,
  message: '',
  provideFreeFlag: null,
  freightPayer: null,
  days: null,
  addedServicesFlag: null,
  createUser: null,
  fileList: []
})
const formRef = ref()
const deliveryTermsList: string[] = [
  'FOB',
  'CFR',
  'CIF',
  'EXW',
  'FAS',
  'CIP',
  'FCA',
  'CPT',
  'DEQ',
  'DDP',
  'DDU',
  'Express Delivery',
  'DAF',
  'DES'
]
const paymentCurrencyList: string[] = [
  'USD',
  'EUR',
  'JPY',
  'CAD',
  'AUD',
  'HKD',
  'GBP',
  'CNY',
  'CHF'
]
const payTypeList: string[] = [
  'T/T',
  'L/C',
  'D/P D/A',
  'MoneyGram',
  'Credit Card',
  'PayPal',
  'Western Union',
  'Cash',
  'Escrow'
]
const leftList = reactive<{ label: string; value: string, name: string }[]>([
  {
    name: 'details',
    label: '采购详细描述',
    value: ''
  },
  { name: 'num', label: '采购量', value: '' },
  { name: 'overTime', label: '采购有效期至', value: '' },
  { name: 'companyName', label: '公司名称', value: '' },
  { name: 'personCharge', label: '联系人', value: '' },
  { name: 'other', label: '公司类型', value: 'Other' },
  { name: 'destinationCountryImg', label: '国家/地区', value: '' }
])

const numUnitList = ref([])

const textNumber = computed(() => {
  return (str, num) => {
    if (str) {
      let strArr = str.split('')
      return num - strArr.length
    } else {
      return num
    }
  }
})
const offerSubmit = async (val) => {
  loading.value = true
  console.log(val, 'val---')

  let { productPriceInfoId, provideFlag, message, provideFreeFlag, freightPayer, addedServicesFlag, days } = val.affect
  // 获取ids 用来判断是否弹出修改或保存
  idsState.productPriceInfoId = val.affect.productPriceInfoId
  idsState.ids = val.affect.id
  const list = await offerGet({ ids: val.affect.productPriceInfoId })

  if (list?.length > 0) {
    list.map(itc => {
      itc.productImgUrl = itc?.productImgUrl?.split(',') || []
      itc.intervalPrice = isJson(itc.intervalPrice)
    })
    formLabelAlign.productList = list
  }
  formLabelAlign.productPriceInfoId = productPriceInfoId
  formLabelAlign.provideFlag = provideFlag
  formLabelAlign.message = message
  formLabelAlign.provideFreeFlag = provideFreeFlag
  formLabelAlign.freightPayer = freightPayer
  formLabelAlign.days = days
  formLabelAlign.addedServicesFlag = addedServicesFlag
  loading.value = false

}
const productSubmit = (val) => {
  let obj = formLabelAlign.productList[currentIndex.value]
  let selectItem = val[0]
  if (obj) {
    obj.productName = selectItem.productName

    obj.productCode = selectItem.id
    let a = document.createElement('p')
    a.innerHTML = selectItem.productDescription
    obj.productInfo = a.innerText
    const arr = selectItem.productSpecificationsImg?.split(',')
    console.log(arr, selectItem)
    obj.productImgUrl = selectItem.productSpecificationsImg?.split(',')

    obj.payType = selectItem.paymentType
  }

}
onMounted(async () => {
  await numUnitData()
  await loadData(currentRoute.value.query.id)
})
const numUnitData = async () => {
  const res = await dictPage({ pageNo: 1, pageSize: 100, type: 9 })
  console.log(res)
  numUnitList.value = res.list
}
// 图片删除
const handleRemove = (file, index, name, record) => {
  console.log(file, 'file', index, 'index', record, 'record')
  let indes: number = formLabelAlign.productList[index][name].findIndex(itc => itc.url == file.url)
  if (indes != -1) {
    formLabelAlign.productList[index][name].splice(indes)
  }
}
// 初始化数据
const loadData = async (id) => {
  const res = await businessInfoGet({ id })
  formData.value = res
  leftList.map(itv => {
    if (itv.name == 'num') {
      // itv.value = `${formData.value.num}  ${formData.value.pieces}`
      itv.value = `${formData.value.num}`
    } else if (itv.name == 'other') {

    } else {
      itv.value = formData.value[itv.name]
    }
  })
}
// 图片上传
const handlerUpload = async (index, UploadFile) => {
  console.log(UploadFile, index)
  const res = await uploadImgs({ file: UploadFile.raw })
  formLabelAlign.productList[index].productImgUrl.push({ url: res.data })
  imgUpload.value[index].push(UploadFile.raw)
}
const handlerAddMore = () => {
  if (formLabelAlign.productList.length < 6) {
    formLabelAlign.productList.push({
      productName: '',
      productCode: '',
      productInfo: '',
      productImgUrl: [],
      shippingTerms: '',
      port: '',
      period: '',
      unit: '',
      numberUnit: '',
      payType: '',
      intervalPrice: [
        {
          num: '',
          price: ''
        }
      ]

    })
  }

}
const hanlerAddPrice = (index) => {
  if (formLabelAlign.productList[index].intervalPrice.length < 3) {
    formLabelAlign.productList[index].intervalPrice.push({
      num: '',
      price: ''
    })
  }

}

const handlerClose = (index, $index) => {
  formLabelAlign.productList[index].intervalPrice.splice($index, 1)
}
const deleteProduct = (index) => {
  formLabelAlign.productList.splice(index, 1)
}
const updateUserInfo = () => {
  router.push('/b2b/userInfo')
}
const handlerOpenOffer = () => {
  offerVisiable.value = true
}
const handlerOpenProduct = (index) => {
  currentIndex.value = index
  productVisiable.value = true
}
const handlerSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid, fields) => {
    if (valid) {
      let newFormData = JSON.parse(JSON.stringify(formLabelAlign))
      newFormData.productList.map(itc => {
        itc.intervalPrice = JSON.stringify(itc.intervalPrice)
        itc.productImgUrl = itc.productImgUrl?.join(',')
        delete itc.id

      })

      const res = await offerCreate(newFormData.productList)
      await offerConcernCreate({ rfqPriceQuotationIds: res, businessOpportunityId: currentRoute.value.query.id })
      ElMessage.success('提交成功')
      router.go(-1)
    } else {
      console.log('error submit!', fields)
    }
  })
}
const handlerSave = async () => {
  let newFormData = JSON.parse(JSON.stringify(formLabelAlign))
  newFormData.productList.map(itc => {
    itc.intervalPrice = JSON.stringify(itc.intervalPrice)
    itc.productImgUrl = itc.productImgUrl?.join(',')
  })
  if (idsState.productPriceInfoId) {
    ElMessageBox.confirm(
      '选择模板操作类型',
      '消息提示',
      {
        confirmButtonText: '更新模板',
        cancelButtonText: '新增模板'
      }
    )
      .then(async () => {
        let newData = JSON.parse(JSON.stringify(formLabelAlign))
        newData.productList.map(itc => {
          itc.intervalPrice = JSON.stringify(itc.intervalPrice)
          itc.productImgUrl = itc.productImgUrl?.join(',')
        })
        await offerUpdate(newData.productList)
        let { provideFlag, message, provideFreeFlag, freightPayer, days, addedServicesFlag } = formLabelAlign
        const obj = {
          id: idsState.ids,
          productPriceInfoId: idsState.productPriceInfoId,
          provideFlag,
          message,
          provideFreeFlag,
          freightPayer,
          days,
          addedServicesFlag,
          createUser: store.$state.user.id,
        }
        await modelUpdate(obj)
        return ElNotification({
          title: '修改成功',
          type: 'success',
        })
      })
      .catch(async (e) => {
        console.log(e)
        if (e == 'cancel') {
          newFormData.productList.map(itc => {
            delete itc.id
          })
          const res = await offerCreate(newFormData.productList)
          let { provideFlag, message, provideFreeFlag, freightPayer, days, addedServicesFlag } = formLabelAlign
          const obj = {
            productPriceInfoId: res,
            provideFlag,
            message,
            provideFreeFlag,
            freightPayer,
            days,
            addedServicesFlag,
            createUser: store.$state.user.id,
          }
          const res2 = await modelCreate(obj)
          idsState.productPriceInfoId = res
          idsState.ids = res2
          ElNotification({
            title: '新增成功',
            type: 'success',
          })
        }

      })
  } else {
    const res = await offerCreate(newFormData.productList)
    let { provideFlag, message, provideFreeFlag, freightPayer, days, addedServicesFlag } = formLabelAlign
    const obj = {
      productPriceInfoId: res,
      provideFlag,
      message,
      provideFreeFlag,
      freightPayer,
      days,
      addedServicesFlag,
      createUser: store.$state.user.id,
    }
    const res2 = await modelCreate(obj)
    idsState.productPriceInfoId = res
    idsState.ids = res2
    ElNotification({
      title: '保存成功',
      type: 'success',
    })
  }



}
function isJson(val) {
  let str: any = []
  try {
    str = JSON.parse(val)
  } catch {
    str = []
  } finally {
    return str
  }
}
</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}

.rfq-form {
  padding-top: 39px;
  background-color: #f2f3f7;
  min-height: 100vh;

  .rfq-form-box {
    width: 70%;
    margin: 0 auto;
    padding-bottom: 108px;
    display: flex;

    .rfq-form-left {
      position: relative;
      flex: 1;
      margin-right: 15px;

      .title {
        color: #333;
        margin-bottom: 12px;
        font-size: 18px;
        font-weight: 400;
      }

      .form-left-content {
        position: relative;
        padding: 20px;
        background-color: #fff;

        h3 {
          font-size: 14px;
          color: #1686cc;
          overflow: hidden;
          text-overflow: ellipsis;
          text-decoration: none;
          display: -webkit-box;
          -webkit-line-clamp: 2;
        }

        .form-left-item {
          border-top: 1px dotted #dae2ed;
          padding-bottom: 12px;
          padding-top: 12px;
          margin-top: 12px;

          .t {
            margin: 0;
            overflow: hidden;
            color: #333;
            font-size: 16px;
            font-weight: 700;
            line-height: 20px;
            margin-bottom: 20px;
          }

          p {
            margin: 0;
            font-size: 14px;
            line-height: 17px;
            max-width: 250px;
            overflow: hidden;
            text-overflow: ellipsis;
          }
        }
      }

      .fold {
        position: absolute;
        top: 50%;
        left: auto;
        right: 0px;
        width: 30px;
        height: 40px;
        cursor: pointer;

        img {
          width: 100%;
          height: 100%;
        }
      }
    }

    .form-left-fold {
      margin-right: 15px;
      padding: 10px 20px;
      font-size: 16px;
      height: 160px;
      vertical-align: middle;
      color: rgb(255, 255, 255);
      background-color: rgb(18, 136, 206);
      text-align: center;

      z-index: 20;
      cursor: pointer;

      .fold-item {
        width: 10px;
      }
    }
  }

  .rfq-form-right {
    flex: 2.5;

    .title {
      color: #333;
      margin-bottom: 12px;
      font-size: 18px;
      font-weight: 400;
    }

    .form-right-content {
      width: 100%;

      .header {
        background: #ffe4d0;
        display: -ms-flexbox;
        display: flex;
        -ms-flex-direction: row;
        flex-direction: row;
        -ms-flex-wrap: flex-start;
        flex-wrap: flex-start;
        -ms-flex-align: center;
        align-items: center;
        padding: 10px 20px;

        .img-tip {
          width: 22px;
          height: 28px;
          margin-right: 10px;
          color: transparent;
          font-size: 0;
          border: 0;
          vertical-align: middle;

          img {
            width: 100%;
            height: 100%;
          }
        }

        .tip {
          font-size: 14px;
          color: #333;
        }
      }

      .content {
        width: 100%;

        .content-form {
          width: 100%;

          .product-item {
            font-size: 14px;
            color: #333;
            width: 100%;
            padding: 20px;
            margin-bottom: 19px;
            background-color: #fff;

            .title {}

            .form-item-margin {
              margin-bottom: 17px;
              display: flex;
              align-items: center;

              span {
                &:nth-of-type(2) {
                  margin-left: 11px;
                }
              }

              :deep(.el-upload-list--picture-card) {
                width: 100%;
                --el-upload-list-picture-card-size: 97px;
                display: flex;
              }

              .tips {
                color: #999;
                font-size: 12px;
                margin-top: 3px;
                margin-left: 9px;

                >span {
                  margin-left: 0;
                }
              }

              .text-gray {
                width: 100%;
                font-size: 12px;

                color: #999;
              }

              :deep(.el-upload--picture-card) {
                width: 97px;
                height: 97px;
              }
            }

            .item-margin-bewwten {
              justify-content: space-between;
              align-items: center;
            }

            .price-list {
              width: 100%;
              margin-bottom: 17px;
              display: block;

              .price-box {
                width: 90%;
                display: flex;
                flex-wrap: wrap;

                >div {
                  width: 253px;
                  border-right: 1px solid #dae2ed;
                  border-bottom: 1px solid #dae2ed;
                  padding: 19px 12px;
                  margin-bottom: 0;

                  &:nth-of-type(1),
                  &:nth-of-type(4) {
                    width: 139px;
                  }

                  &:nth-of-type(3n) {
                    border-right: 0;
                  }
                }
              }
            }

            .price-interval {
              background-color: #f5f7fa;
              border: 1px solid #dae2ed;
              width: 652px;
              margin-top: 19px;
              padding: 19px 12px;

              .interval-item {
                position: relative;
                display: flex;
                padding-bottom: 11px;

                .close {
                  position: absolute;
                  right: 5px;
                  top: 50%;
                  transform: translateY(-50%);
                }
              }

              .quo-add-price {
                >span {
                  font-size: 12px;
                  color: #999;

                  .num {
                    margin: 0 5px;
                  }
                }
              }
            }
          }

          .add-product-price {
            padding-top: 72px;
            position: relative;

            .item-margin-label {
              color: #666;
              padding-right: 5px;
              width: 100%;
            }

            .label-nowrap {
              width: auto;
            }

            .add-item {
              width: 100%;
              position: absolute;
              top: 0;
              left: 0;
              display: flex;
              justify-content: center;
              align-items: center;
              margin: -4px 0 0;
              padding: 10px 0;
              border: 1px dashed #dae2ed;
              background: #fff;
              text-align: center;
              font-size: 12px;
              color: #999;
            }
          }

          .add-product-footer {
            .big-title {
              color: #333;
              font-size: 16px;
              font-weight: 700;
              margin-bottom: 10px;
              padding-bottom: 8px;
            }

            .footer-checked {
              background-color: #f5f7fa;
              padding: 5px;
              font-size: 14px;
              margin-left: 5px;

              .top-style {
                color: #ccc;
                padding: 5px;
              }
            }

            .big-title-tips {
              padding: 12px 0;
              font-size: 14px;
              color: #333;
              margin-left: 23px;
            }
          }
        }
      }
    }

    .userinfo {
      .userbox {
        padding: 20px;
        width: 290px;
        height: 145px;
        border: 1px solid #ddd;
        background-color: #fff;
        font-size: 14px;
        color: #666;

        .items {
          display: flex;
          justify-content: space-between;
          align-items: center;

          .items-content {
            >span {
              &:nth-of-type(1) {
                display: inline-block;
                width: 65px;
                color: #999;
                text-align: right;
                padding-right: 5px;
              }

              &:nth-of-type(2) {
                color: #666;
              }
            }
          }
        }
      }
    }

    .footer {
      width: 100%;
      height: 80px;
      display: flex;
      justify-content: center;
      align-items: flex-end;
    }

    .color {
      color: #ff7535;
      margin: 5px;
    }
  }

  :deep(.el-form-item--default) {
    margin-bottom: 0;
  }
}
</style>
