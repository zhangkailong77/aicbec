<!--
 * @Author: lijiangdong
 * @Date: 2024-01-26 17:56:33
 * @LastEditTime: 2024-03-04 16:03:22
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: marketing.vue
 * @Description: 产品发布-营销信息
-->
<template>
  <section class="page-title">
    <div class="header-pulish">
      <!-- 产品发布+蓝色问号图标 -->
      <div class="header-pulish">
        <div class="header-pulish-left">
          <span class="left-font">发布产品</span>
          <span>
            <el-tooltip class="box-item flex-center" effect="light" placement="right">
              <template #content>
                <a style="color: #5584ff; cursor: pointer">如何发布产品？</a>
              </template>
              <el-icon class="quest-icon" color="#5584ff" size="18">
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </span>
        </div>
        <div class="header-pulish-right">
          <el-button type="text" size="small" @click="handlerProduct">前往管理产品</el-button>
        </div>
      </div>
    </div>
  </section>
  <div class="page-flex">
    <div class="body-left">
      <section class="title-tab">
        <div class="nav-item"> 选择语言市场及类目 </div>
        <div class="nav-item active"> 填写产品营销信息 </div>
        <div class="nav-item"> 进入审核 </div>
      </section>
      <el-affix :offset="50">
        <div class="flex-bet box-item tabs-body">
          <div>
            <span :class="`tabs-item ${item.active ? 'active' : ''}`" v-for="(item, index) in tabsList" :key="index" @click="goPoint(item.id)">{{ item.name }}</span>
          </div>
          <div class="tabs-right">
            <span>智能发布已关闭</span>
            <img width="16" height="16" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" alt="" />
            <el-switch style="margin-left: 10px" v-model="switchFalse" disabled />
          </div>
        </div>
      </el-affix>
      <div class="box-item types-body">
        <span v-if="!queryId">当前类目：{{ props.categoriesForm.selectText }} | {{ props.categoriesForm.types }}</span>
        <span v-else>当前类目：{{ productGroupName }} | {{ productForm.productType }}</span>
        <span class="change-typs" @click="returnPage"> 切换类目和产品类型 </span>
      </div>
      <div class="form">
        <!-- 基本信息部分 -->
        <div class="box-item basic-form" id="point1">
          <basicForm v-model="productForm" ref="basicFormRef" />
        </div>

        <!-- 商品描述部分 -->
        <div class="box-item basic-form" id="point2">
          <describeForm v-model="productForm" />
        </div>

        <!-- 交易信息部分 -->
        <div class="box-item basic-form" id="point3">
          <transactionForm v-model="productForm" />
        </div>

        <!-- 物流信息部分 -->
        <div class="box-item basic-form" id="point4">
          <logisticsForm v-model="productForm" />
        </div>

        <!-- 特殊服务及其它部分 -->
        <div class="box-item basic-form" id="point5">
          <otherForm v-model="productForm" />
        </div>

        <el-form ref="ruleFormRef" label-width="130px" class="basic-infor-ruleForm" :size="formSize" status-icon>
          <!-- 目标国家/地区偏好部分 -->
          <div class="box-item basic-form" id="point6">
            <div class="basic-form-title">
              <span class="item-title">目标国家/地区偏好</span>
            </div>
            <div class="basic-form-body">
              <el-form-item label="销售范围">
                <div>
                  <div>全球买家</div>
                  <div class="text-small">该产品售卖范围是全球买家，对所有国家/地区买家可见（部分特殊产品因为国家有特殊法规可能存在不能展示情况）</div>
                </div>
              </el-form-item>
              <el-form-item label="国家/地区">
                <div>
                  <div class="m-b-10px" v-if="productForm.targetCountry.length > 0">
                    <el-tag v-for="tag in productForm.targetCountry" :key="tag" class="m-l-10px" closable @close="delCountry">
                      {{ tag }}
                    </el-tag>
                  </div>
                  <div class="flex">
                    <el-input v-model="country" placeholder="请输入国家/地区" style="width: 230px" />
                    <el-button class="m-l-10px" @click="addCountry" round> +添加 </el-button>
                  </div>
                </div>
              </el-form-item>
            </div>
          </div>
        </el-form>
      </div>

      <!-- 提交部分 -->
      <div class="left-bottom">
        <div class="left-bottom-agreement">
          <div class="botom-left">
            <div class="text-red">*</div>
            <el-checkbox class="m-t-10px" v-model="agreement" />
          </div>
          <div class="botom-right">
            <div class="text-blob">商品发布协议</div>
            <div class="botom-check-text">请再次检查并确认提交的信息真实、<a>合法</a>和<a>有效</a>。</div>
            <div class="text-small p-t-10px">信息发布上网或被退回后，您方可对此产品信息进行编辑。</div>
          </div>
        </div>
        <div class="btn-body">
          <span class="btn" @click="toCreate(0)">保存</span>
          <span class="btn" @click="toCreate(1)">提交</span>
        </div>
      </div>
    </div>
    <!-- 右侧产品信息质量 -->
    <div class="body-right">
      <el-affix :offset="50">
        <div class="box-item box-p">
          <div>产品信息质量</div>
          <div class="detection" v-if="!isDetection">
            <div class="detection-circle" v-if="!productForm.productSpecificationsImg"> 填写核心信息后点击检测 </div>
            <div class="up-circle" v-else @click="detection">{{ detectionText }}</div>
          </div>
          <div class="detection" v-else>
            <div class="successs-circle" @click="detection">
              <p style=" margin: 5px 0;font-size: 36px;">{{ detectionText }}<span style="font-size: 16px;">分</span></p>
              <span>重新检测</span>
            </div>
          </div>
          <p class="detection-tips" v-if="!isDetection">产品信息质量将直接影响搜索排序， <a>查看详情</a></p>
          <p class="detection-tips" v-else>问题产品将严重影响产品自身排序及买家搜索体验，请务必及时优化！</p>
        </div>
      </el-affix>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, defineEmits, defineProps } from 'vue'
import { FormInstance, ElMessage } from 'element-plus';
import basicForm from './basicForm.vue'
import describeForm from './describeForm.vue'
import transactionForm from './transactionForm.vue'
import logisticsForm from './logisticsForm.vue'
import otherForm from './otherForm.vue'
import { FormFace, update, create, get as getProductInfo } from '@/api/B2B/baseinfo/index'
import { getIndustry } from '@/api/B2B/inquiry/category'

const router = useRouter()
const switchFalse = false
const formSize = 'default'
const agreement = ref(false)

const country = ref('')
const addCountry = () => {
  console.log(country)
  if (country.value) {
    // 如果有重复的,提示用户请勿重复添加
    if (productForm.value.targetCountry.includes(country.value)) {
      return
    }
    productForm.value.targetCountry.push(country.value)
    country.value = ''
  }
}
const delCountry = (e: any) => {
  const index = productForm.value.targetCountry.indexOf(e)
  productForm.value.targetCountry.splice(index, 1)
}

const isDetection = ref(false)
const detectionText = ref('点击检测')

const detection = () => {
  isDetection.value = false
  detectionText.value = '检测中...'
  setTimeout(() => {
    isDetection.value = true
    detectionText.value = '1.0'
  }, 2000)
};

// 通过分组id查询分组名称
const productGroupName = ref('')
const getGroupName = async (productForm: any) => {
  if (!productForm.value.productCategoryId) {
    return
  }
  const res = await getIndustry({ id: productForm.value.productCategoryId })

  // 递归查询分组名称
  eachGroupName(res)
}

const eachGroupName = (res: any) => {
  // 递归查询分组名称,如果item有children,则递归 productGroupName的格式为 name >> name >> name

  if (res.children) {
    productGroupName.value += res.title + ' >> '
    eachGroupName(res.children[0])
  } else {
    productGroupName.value += res.title
  }
}

const getProduct = async (queryId: number) => {
  const res = await getProductInfo({ id: queryId })
  console.log('res', res)
  productForm.value = {
    ...res
  }

  if (productForm.value.productKeyword) {
    productForm.value.productKeyword = JSON.parse(productForm.value.productKeyword)
  }
  if (productForm.value.color) {
    productForm.value.color = JSON.parse(productForm.value.color)
  }
  if (productForm.value.attribute) {
    productForm.value.attribute = JSON.parse(productForm.value.attribute)
  }
  if (productForm.value.fobPrice) {
    productForm.value.fobPrice = JSON.parse(productForm.value.fobPrice)
  }
  if (productForm.value.priceCountry) {
    productForm.value.priceCountry = JSON.parse(productForm.value.priceCountry)
  }
  if (productForm.value.productSpecificationsColor) {
    productForm.value.productSpecificationsColor = JSON.parse(productForm.value.productSpecificationsColor)
  }
  if (productForm.value.productDelivery) {
    productForm.value.productDelivery = JSON.parse(productForm.value.productDelivery)
  }
  if (productForm.value.supportContent) {
    productForm.value.supportContent = JSON.parse(productForm.value.supportContent)
  }
  if (productForm.value.targetCountry) {
    productForm.value.targetCountry = JSON.parse(productForm.value.targetCountry)
  }
  if (productForm.value.nationalFloatPrice) {
    productForm.value.nationalFloatPrice = JSON.parse(productForm.value.nationalFloatPrice)
  }

  productForm.value.productGroup = Number(productForm.value.productGroup)
  productForm.value.productOrigin = Number(productForm.value.productOrigin)
  productForm.value.priceUnit = Number(productForm.value.priceUnit)
  productForm.value.productCategoryId = Number(productForm.value.productCategoryId)

  if (productForm.value.oneBatchPrice) {
    productForm.value.priceType = 2
  }

  await getGroupName(productForm)
}

const queryId = ref(-1)

onMounted(() => {
  // 获取url传值
  const route = useRoute()
  queryId.value = route.query.id
  console.log('queryParam', queryId)

  // 通过Id获取产品信息
  if (queryId.value && queryId.value > -1) {
    getProduct(Number(queryId.value))
  }
})


interface ProductForm {
  productCategory: any;
  productType: number;
  productName: string;
  productKeyword: any;
  productGroup: string | number;
  productOrigin: string | number;
  productBrand: string;
  productSpecificationsType: number;
  productSpecificationsColor: any;
  productSpecificationsSize: string;
  productSpecificationsImg: any;
  productDescription: string;
  priceUnit: string | number;
  fobPrice: any;
  oneBatchPrice: number | string;
  lessQty: number;
  paymentType: number;
  saleNumber: string;
  nationalPricing: number;
  priceSaleColor: string;
  metalType: number;
  color: any;
  model: string;
  beadColor: string;
  otherColor: string;
  attribute: any;
  projectDiameter: string;
  length: string;
  width: string;
  height: string;
  grossWeight: string;
  productDelivery: any;
  freightTemplate: string | number;
  productPackage: string;
  packageImg: string;
  sampleServiceSettings: number;
  maxSearchNumber: number | string;
  sampleDescription: string;
  productTraceability: number;
  downstreamPlatforms: string;
  downstreamCode: string;
  supportFlag: number;
  supportContent: any;
  privateFlag: number;
  targetCountry: any;
  marketingStatus: number;
  productHeadName: string;
  productHeadId: string;
  productLayering: number;
  groundingFlag: number;
  monthlyExposure: string;
  freightId: number;
  maketId: number;
  groupId: number;
  updateUser: string;
  createUser: string;
  deleted: number;
  priceType: number;
  priceSet: number;
  nationalFloatPrice: any;
  measurementName: string;
  priceCountry: any;
  samplePrice: string | number;
  productCategoryId: number;
}

const productForm = ref<ProductForm>({
  productName: '',
  productKeyword: [''],
  productGroup: '',
  model: '',
  productBrand: '',
  productOrigin: '',
  color: [{
    value: '',
    image: ''
  }],
  attribute: [{
    name: "",
    value: ""
  }],
  productSpecificationsImg: '',
  productDescription: '',
  priceUnit: '',
  fobPrice: [
    {
      num: null,
      price: null
    }
  ],
  priceCountry: [],
  saleNumber: '',
  productCategory: '',
  productType: 0,
  productSpecificationsType: 0,
  productSpecificationsColor: [
    {
      value: "",
      image: "",
      saleNum: '',
      price: '',
      code: '',
      disabled: false
    }
  ],
  productSpecificationsSize: '',
  oneBatchPrice: '',
  lessQty: 0,
  paymentType: 0,
  nationalPricing: 1,
  priceSaleColor: '',
  metalType: 0,
  beadColor: '',
  otherColor: '',
  projectDiameter: '',
  length: '',
  width: '',
  height: '',
  grossWeight: '',
  productDelivery: [
    {
      num: '',
      time: ''
    }
  ],
  freightTemplate: '',
  productPackage: '',
  packageImg: '',
  sampleServiceSettings: 0,
  maxSearchNumber: '',
  sampleDescription: '',
  productTraceability: 0,
  downstreamPlatforms: '',
  downstreamCode: '',
  supportFlag: 0,
  supportContent: [
    {
      name: '',
      value: ''
    }
  ],
  privateFlag: 0,
  targetCountry: [],
  marketingStatus: 0,
  productHeadName: '',
  productHeadId: '',
  productLayering: 0,
  groundingFlag: 0,
  monthlyExposure: '',
  freightId: 0,
  maketId: 0,
  groupId: 0,
  updateUser: '',
  createUser: '',
  deleted: 0,
  priceType: 1,
  priceSet: 1,
  nationalFloatPrice: [
    {
      price: ''
    }
  ],
  measurementName: '计量单位',
  samplePrice: '',
  productCategoryId: 0
})

const basicFormRef = ref<FormInstance>()
const toCreate = async (status: number) => {
  console.log('productForm', productForm)

  // agreement
  if (!agreement.value) {
    // 提示用户勾选 ElMessage
    ElMessage({
      message: '请勾选商品发布协议',
      type: 'warning'
    })
    return;
  }

  // await basicForm.value.validateForm()
  console.log('验证通过')
  // 对FormFace进行赋值
  const formFace: FormFace = {
    ...productForm.value,
    productKeyword: arrayToJson(productForm.value.productKeyword),
    color: arrayToJson(productForm.value.color),
    attribute: arrayToJson(productForm.value.attribute),
    fobPrice: arrayToJson(productForm.value.fobPrice),
    priceCountry: arrayToJson(productForm.value.priceCountry),
    productSpecificationsColor: arrayToJson(productForm.value.productSpecificationsColor),
    productDelivery: arrayToJson(productForm.value.productDelivery),
    supportContent: arrayToJson(productForm.value.supportContent),
    targetCountry: arrayToJson(productForm.value.targetCountry),
    nationalFloatPrice: arrayToJson(productForm.value.nationalFloatPrice),
    oneBatchPrice: Number(productForm.value.oneBatchPrice),
    saleNumber: Number(productForm.value.saleNumber),
    samplePrice: Number(productForm.value.samplePrice),
    freightTemplate: Number(productForm.value.freightTemplate),
    maxSearchNumber: Number(productForm.value.maxSearchNumber),
    productGroup: String(productForm.value.productGroup),
    productOrigin: String(productForm.value.productOrigin),
    priceUnit: String(productForm.value.priceUnit),
    productCategory: props.categoriesForm.language,
    productType: props.categoriesForm.types,
    productCategoryId: Number(props.categoriesForm.categoriesId),
    marketingStatus: status
  }
  // 调用接口
  console.log(formFace)
  if (!formFace.id) {
    const res = await create(formFace)
    console.log('res', res)
  } else {
    const res = await update(formFace)
    console.log('res', res)
  }

  router.push('/b2b/productManage')

}

// 数组转json字符串,如果是空数组返回空字符
const arrayToJson = (arr: any) => {
  if (arr.length === 0) {
    return ''
  }
  return JSON.stringify(arr)
}

const emit = defineEmits(['returnPage'])
// 返回上一部通知父组件
const returnPage = () => {
  emit('returnPage', true)
}

// 获取父组件传递过来的值
const props = defineProps({
  categoriesForm: {
    type: Object,
    default: () => ({
      categoriesId: '',
      selectText: '',
      types: ''
    })
  }
})

const tabsList = [
  { active: true, name: '基本信息', id: 'point1' },
  { active: false, name: '商品描述', id: 'point2' },
  { active: false, name: '交易信息', id: 'point3' },
  { active: false, name: '物流信息', id: 'point4' },
  { active: false, name: '特殊服务及其它', id: 'point5' },
  { active: false, name: '目标国家/地区偏好', id: 'point6' }
]

// 进行锚点跳跃
const goPoint = (id: string) => {
  const el = document.getElementById(id)
  if (el) {
    el.scrollIntoView({
      behavior: 'smooth',
      block: 'start'
    })
    for (let i = 0; i < tabsList.length; i++) {
      tabsList[i].active = false
      if (tabsList[i].id === id) {
        tabsList[i].active = true
      }
    }
  }
}

// 监听滚动事件,判断用户是否滚动到锚点位置,如果滚动到锚点位置tabs-item的样式改变
// const scrollEvent = () => {
//   const el = document.getElementById('point1')
//   if (el) {
//     const scrollTop = document.documentElement.scrollTop || document.body.scrollTop
//     const offsetTop = el.offsetTop
//     const offsetHeight = el.offsetHeight
//     const tabsItem = document.getElementsByClassName('tabs-item')
//     if (scrollTop >= offsetTop && scrollTop <= offsetTop + offsetHeight) {
//       for (let i = 0; i < tabsItem.length; i++) {
//         tabsItem[i].classList.remove('active')
//       }
//       tabsItem[0].classList.add('active')
//     }
//   }
// }

const handlerProduct = () => {
  router.push('/b2b/productManage')
}

</script>

<style lang="scss" scoped>
::v-deep(input[type="number"]) {
  appearance: textfield;

  &::-webkit-inner-spin-button {
    margin: 0;
    appearance: none;
  }
}

a {
  color: #5584ff;
  cursor: pointer;

  &:hover {
    color: #5584ff;
    text-decoration: underline;
  }
}

.flex {
  display: flex;
}

.p-tips {
  width: 100%;
  font-size: 12px;
  color: #999;
}

.page-title {
  width: 100%;
  padding: 0 20px;
  box-sizing: border-box;
}

.flex-bet {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.flex-center {
  display: flex;
  align-items: center;
}

.page-flex {
  display: flex;
  width: 100%;
  padding: 10px 20px;
  padding-top: 0;
  box-sizing: border-box;
  flex-flow: row;
}

.header-pulish {
  display: flex;
  width: 100%;
  align-items: center;
  justify-content: space-between;

  .header-pulish-left {
    display: flex;
    height: 20px;

    .left-font {
      font-size: 16px;
    }

    .quest-icon {
      margin-top: 2px;
      margin-left: 5px;
    }
  }
}

.title-tab {
  display: flex;
  width: 100%;
  margin-top: 10px;

  .nav-item {
    height: 32px;
    font-size: 16px;
    font-weight: 300;
    line-height: 32px;
    color: #999;
    text-align: center;
    cursor: pointer;

    &:first-child {
      width: 33%;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAACXBIWXMAAAsTAAALEwEAmpwYAAAF+mlUWHRYTUw6Y29tLmFkb2JlLnhtcAAAAAAAPD94cGFja2V0IGJlZ2luPSLvu78iIGlkPSJXNU0wTXBDZWhpSHpyZVN6TlRjemtjOWQiPz4gPHg6eG1wbWV0YSB4bWxuczp4PSJhZG9iZTpuczptZXRhLyIgeDp4bXB0az0iQWRvYmUgWE1QIENvcmUgNS42LWMxNDIgNzkuMTYwOTI0LCAyMDE3LzA3LzEzLTAxOjA2OjM5ICAgICAgICAiPiA8cmRmOlJERiB4bWxuczpyZGY9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkvMDIvMjItcmRmLXN5bnRheC1ucyMiPiA8cmRmOkRlc2NyaXB0aW9uIHJkZjphYm91dD0iIiB4bWxuczp4bXA9Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC8iIHhtbG5zOmRjPSJodHRwOi8vcHVybC5vcmcvZGMvZWxlbWVudHMvMS4xLyIgeG1sbnM6cGhvdG9zaG9wPSJodHRwOi8vbnMuYWRvYmUuY29tL3Bob3Rvc2hvcC8xLjAvIiB4bWxuczp4bXBNTT0iaHR0cDovL25zLmFkb2JlLmNvbS94YXAvMS4wL21tLyIgeG1sbnM6c3RFdnQ9Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC9zVHlwZS9SZXNvdXJjZUV2ZW50IyIgeG1wOkNyZWF0b3JUb29sPSJBZG9iZSBQaG90b3Nob3AgQ0MgMjAxOCAoV2luZG93cykiIHhtcDpDcmVhdGVEYXRlPSIyMDIxLTA4LTI1VDE0OjM0OjE5KzA4OjAwIiB4bXA6TW9kaWZ5RGF0ZT0iMjAyMS0wOC0yNVQxNDozNTo1NyswODowMCIgeG1wOk1ldGFkYXRhRGF0ZT0iMjAyMS0wOC0yNVQxNDozNTo1NyswODowMCIgZGM6Zm9ybWF0PSJpbWFnZS9wbmciIHBob3Rvc2hvcDpDb2xvck1vZGU9IjMiIHBob3Rvc2hvcDpJQ0NQcm9maWxlPSJzUkdCIElFQzYxOTY2LTIuMSIgeG1wTU06SW5zdGFuY2VJRD0ieG1wLmlpZDowNjIyMjJkNC0wNDZkLTE5NDUtOGFjMi04ZTFkMzg3NTVhODAiIHhtcE1NOkRvY3VtZW50SUQ9ImFkb2JlOmRvY2lkOnBob3Rvc2hvcDowYTEwNTNiYS1mY2MwLTk5NGUtOGNkNy02NWZjNTRjYzU0OTUiIHhtcE1NOk9yaWdpbmFsRG9jdW1lbnRJRD0ieG1wLmRpZDpkNGVmOTUzNi1hYmQ0LTYxNDItOWUxZS05YzZkNGRiNmU0N2MiPiA8eG1wTU06SGlzdG9yeT4gPHJkZjpTZXE+IDxyZGY6bGkgc3RFdnQ6YWN0aW9uPSJjcmVhdGVkIiBzdEV2dDppbnN0YW5jZUlEPSJ4bXAuaWlkOmQ0ZWY5NTM2LWFiZDQtNjE0Mi05ZTFlLTljNmQ0ZGI2ZTQ3YyIgc3RFdnQ6d2hlbj0iMjAyMS0wOC0yNVQxNDozNDoxOSswODowMCIgc3RFdnQ6c29mdHdhcmVBZ2VudD0iQWRvYmUgUGhvdG9zaG9wIENDIDIwMTggKFdpbmRvd3MpIi8+IDxyZGY6bGkgc3RFdnQ6YWN0aW9uPSJzYXZlZCIgc3RFdnQ6aW5zdGFuY2VJRD0ieG1wLmlpZDowNjIyMjJkNC0wNDZkLTE5NDUtOGFjMi04ZTFkMzg3NTVhODAiIHN0RXZ0OndoZW49IjIwMjEtMDgtMjVUMTQ6MzU6NTcrMDg6MDAiIHN0RXZ0OnNvZnR3YXJlQWdlbnQ9IkFkb2JlIFBob3Rvc2hvcCBDQyAyMDE4IChXaW5kb3dzKSIgc3RFdnQ6Y2hhbmdlZD0iLyIvPiA8L3JkZjpTZXE+IDwveG1wTU06SGlzdG9yeT4gPC9yZGY6RGVzY3JpcHRpb24+IDwvcmRmOlJERj4gPC94OnhtcG1ldGE+IDw/eHBhY2tldCBlbmQ9InIiPz6ZtX2VAAAB4klEQVR4nO3aP2gUQRTH8e9pBAsrQcZBsLCwSGMhQQJWgYAWip6NnYixEa3s7CyClVU6LWIlgpZaiGAIqGAMIjaBFEIKHQdBBMU/1VmEgITceZfN7U7g+yl33nts9WPesq1PnzsdJGk47gLXgD8bHcYw2LAd1d9Hkrq6DMwBB7ZimIEladjGgUXgeNVBBpakOuwHngNXqwwxsCTVZRcwA9wDdm9mgIElqW4XgBfAwUEbDSxJTTgKLKbMxCBNBpakpuwDnqbM9X4bWv6HJakAD4BLMfCzV5E3LEklOA+8SplDvYoMLEmlOAK8SZkT3QoMLEkl2Qs8TpkbKdNaf2hgSSrNTmAaeJgye/49MLAkleoc8DplDq89MLAklWwUWEiZU+BvDZK2hw5w0xuWpO3gO/BupOm3kKT/WAbOxMCSNyxJJXsCHIuBJfCju6QydYBbwOkY+Lb20JVQUml+ABdj4NH6AwNLUkk+AGdj4P1Gh66EkkrxDBjrFlZgYEkqw23gZAx87VXkSiipSb+AqRi430+xgSWpKStAOwbe9tvgSiipCfOsfq/qO6zAwJJUvxlgEvgyaKMroaS6/AauALObHWBgSarDR6ANLFQZ4kooadheAmNUDCswsCQN1x1gAkhbMewvZgFS8bO+mMcAAAAASUVORK5CYII=') no-repeat;
      background-size: 100% 100%;
    }

    &:nth-child(2) {
      position: relative;
      left: -20px;
      z-index: 3;
      width: 33%;
      color: #fff;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAC4ElEQVR4nO3dT6ilYxwH8M89cyeT0CS3lJpiIVmw4PpTLBgMiWJSU5TQyAIbouwsJGHBUEKxkfwLZYoU+VsGQzZqFjRFFOmGYeTPWDz3TOe+nXPuOe/zLL+fzXvOed/312/17bxPz/O8C5u3HbgFj2KjiIi2nsJt+KtFsQGewFb81KJgRMSInXgXJ7QoNlg9foBlfNGiaETEiHPxGc6rLTQY+bx/teCLtUUjIjqOxzu4tabIoPP9D+zAPfivpnBERMdG7MKz2NSnQDew4BDux5X4tW9nERETXI8PsWXeG8cF1tBunIN9PZuKiJjkDGVc68J5bpoWWPA1zsZbPZuKiJhkScmWO2a9Yb3AghVcjgd7NhURMckiHsLzOHK9i2cJLPgXd+E6HOzdWkTEeDvwMU6adtGsgTX0HM7Hdz2bioiY5HR8iksnXTBvYFEGypaVNIyIaOlYvKFMrVronuwTWPCjMrr/dP++IiLG2oD78BKOGj3RN7Aoixl3Kgsb/6moExExznZ8gpOHP9QE1tBjuAQ/N6gVETHqVOzBFbCweduBVoVPxGs4rVXBiIhVh3Bvi39YQ9/ikYb1IiKGfsOXrQJrUZlYmkH4iGhtn7JM8PXFBsWW8AIuaFArImLUbmXC+gr1g+5nYa+EVUS0NbprzMrwx5p/WDcre8EfUddXRMQav+MGvNw90SewNuFx3FjZVERE1ze4Cl+NOzlvYG3BKzizsqmIiK63lUXQv0y6YJ4xrIvwuYRVRLT3MC4zJayYLbAWcDfexHH1fUVEHPYnrsWdyjZWU633SHgMnsHV9X1FRKyxX8mWvbPeMC2wTsGrq8eIiJbewzXmfIHzpEfC7cqCw4RVRLS2Cxfr8bb5bmBtwAPKPjRH1/cVEXHYQWU61O34u0+B0UfCJWUj+K31fUVErPG9Ml61p6bIMLCWlVmlc7/YMCJiHR8p41U/1BYa4Ca8L2EVEe09qWynXh1W8D9+h2obffGISQAAAABJRU5ErkJggg==') no-repeat;
      background-size: 100% 100%;
    }

    &:nth-child(3) {
      position: relative;
      left: -40px;
      z-index: 2;
      width: 34%;
      color: #999;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAC4ElEQVR4nO3dT6ilYxwH8M89cyeTsJBbU2qKhWTBgutPsWAQiWJSU6NkNLLAhii7WUjCgqGEYiP5F8oUKfK3zDBko2ZBUxyKdEOMDGPx3DOdezrn3HPe51l+P5v3nPO+76/f6tt5n57neRf6/f7teBwbRUS09QzuxN8tivXwFLbi5xYFIyKG7ML7OLVFsd7q8SMs48sWRSMihlyEz3FxbaHe0OdDqwVfri0aETFiM97DHTVFeiPf/8R23I//agpHRIzYiD14Hpu6FBgNLDiKB3EdfuvaWUTEBDfjY2yZ98ZxgTWwFxfiYMemIiImOVcZ17psnpumBRZ8gwvwTsemIiImWVKy5e5Zb1gvsGAF1+Dhjk1FREyyiEfwIo5f7+JZAgv+xb24CYc7txYRMd52fIrTp100a2ANvIBL8H3HpiIiJjkH+3HVpAvmDSzKQNmykoYRES2djLeUqVULoye7BBb8pIzuP9u9r4iIsTbgAbyCE4ZPdA0symLGXcrCxiMVdSIixtmGz3DG4IeawBp4Alfilwa1IiKGnYV9uBYW+v1+q8Kn4Q2c3apgRMSqo9jd4h/WwHd4rGG9iIiB3/FVq8BaVCaWZhA+Ilo7qCwTfHOxQbElvIRLG9SKiBi2V5mwvkL9oPv5OCBhFRFtDe8aszL4seYf1m3KXvDH1fUVEbHGH7gFr46e6BJYm/AkdlY2FREx6ltcj6/HnZw3sLbgNZxX2VRExKh3lUXQv066YJ4xrMvxhYRVRLT3KK42JayYLbAWcB/exin1fUVEHPMXduAeZRurqdZ7JDwJz+GG+r4iItY4pGTLgVlvmBZYZ+L11WNEREsf4EZzvsB50iPhNmXBYcIqIlrbgyt0eNv8aGBtwEPKPjQn1vcVEXHMYWU61F34p0uB4UfCJWUj+K31fUVErPGDMl61r6bIILCWlVmlc7/YMCJiHZ8o41U/1hbq4VZ8KGEVEe09rWynXh1W8D8GPWzntPUpSQAAAABJRU5ErkJggg==') no-repeat;
      background-size: 100% 100%;

      &::after {
        position: absolute;
        right: -40px;
        width: 80px;
        height: 100%;
        background-color: #e6e6e6;
        content: ' ';
      }
    }

    &.active {
      color: #fff;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAC4ElEQVR4nO3dT6ilYxwH8M89cyeT0CS3lJpiIVmw4PpTLBgMiWJSU5TQyAIbouwsJGHBUEKxkfwLZYoU+VsGQzZqFjRFFOmGYeTPWDz3TOe+nXPuOe/zLL+fzXvOed/312/17bxPz/O8C5u3HbgFj2KjiIi2nsJt+KtFsQGewFb81KJgRMSInXgXJ7QoNlg9foBlfNGiaETEiHPxGc6rLTQY+bx/teCLtUUjIjqOxzu4tabIoPP9D+zAPfivpnBERMdG7MKz2NSnQDew4BDux5X4tW9nERETXI8PsWXeG8cF1tBunIN9PZuKiJjkDGVc68J5bpoWWPA1zsZbPZuKiJhkScmWO2a9Yb3AghVcjgd7NhURMckiHsLzOHK9i2cJLPgXd+E6HOzdWkTEeDvwMU6adtGsgTX0HM7Hdz2bioiY5HR8iksnXTBvYFEGypaVNIyIaOlYvKFMrVronuwTWPCjMrr/dP++IiLG2oD78BKOGj3RN7Aoixl3Kgsb/6moExExznZ8gpOHP9QE1tBjuAQ/N6gVETHqVOzBFbCweduBVoVPxGs4rVXBiIhVh3Bvi39YQ9/ikYb1IiKGfsOXrQJrUZlYmkH4iGhtn7JM8PXFBsWW8AIuaFArImLUbmXC+gr1g+5nYa+EVUS0NbprzMrwx5p/WDcre8EfUddXRMQav+MGvNw90SewNuFx3FjZVERE1ze4Cl+NOzlvYG3BKzizsqmIiK63lUXQv0y6YJ4xrIvwuYRVRLT3MC4zJayYLbAWcDfexHH1fUVEHPYnrsWdyjZWU633SHgMnsHV9X1FRKyxX8mWvbPeMC2wTsGrq8eIiJbewzXmfIHzpEfC7cqCw4RVRLS2Cxfr8bb5bmBtwAPKPjRH1/cVEXHYQWU61O34u0+B0UfCJWUj+K31fUVErPG9Ml61p6bIMLCWlVmlc7/YMCJiHR8p41U/1BYa4Ca8L2EVEe09qWynXh1W8D9+h2obffGISQAAAABJRU5ErkJggg==') no-repeat;
      background-size: 100% 100%;
    }
  }
}

.form-body {
  margin-top: 10px;
}

.box-item {
  padding: 0 20px;
  margin-top: 20px;
  color: #333;
  background: #fff;
  border-radius: 0;
  border-radius: 6px;
  box-shadow: 2px 2px 14px 0 rgb(0 0 0 / 10%);
  box-sizing: border-box;
}

.body-right {
  width: 450px;
  height: 400px;
  padding: 10px;
  margin-top: 50px;
  margin-left: 50px;

  .box-p {
    padding: 20px;
  }

  .detection {
    width: 100%;

    .detection-circle {
      display: flex;
      width: 140px;
      height: 140px;
      margin: 0 auto;
      color: #e8e8e8;
      text-align: center;
      cursor: not-allowed;
      border: 1px solid #e8e8e8;
      border-radius: 50%;
      align-items: center;
      justify-content: space-between;
    }

    .up-circle {
      display: flex;
      width: 140px;
      height: 140px;
      margin: 0 auto;
      color: #1047f5;
      text-align: center;
      cursor: pointer;
      background: #fff;
      border: 2px solid #1047f5;
      border-radius: 50%;
      box-sizing: border-box;
      align-items: center;
      justify-content: center;
    }

    .successs-circle {
      display: flex;
      width: 140px;
      height: 140px;
      margin: 0 auto;
      color: #00ac54;
      text-align: center;
      cursor: pointer;
      background: #fff;
      border: 2px solid #00ac54;
      border-radius: 50%;
      box-sizing: border-box;
      align-items: center;
      justify-content: center;
      flex-direction: column;
    }
  }

  .detection-tips {
    text-align: center;
  }
}

.p-tips {
  margin: 0;
}

.body-left {
  margin-top: 6px;
  box-sizing: border-box;
  flex: 1;

  .left-bottom {
    padding-top: 30px;
    margin: 0 auto;

    .left-bottom-agreement {
      display: flex;
      justify-content: center;
    }

    .botom-left {
      text-align: right;
    }

    .botom-right {
      padding-left: 15px;
    }

    .botom-check-text {
      padding-top: 15px;
    }

    .text-blob {
      font-weight: 700;
    }

    .btn-body {
      display: flex;
      padding-right: 200px;
      margin-top: 70px;
      align-items: center;
      justify-content: center;

      .btn {
        display: inline-block;
        width: 150px;
        height: 34px;
        line-height: 34px;
        color: #333;
        text-align: center;
        cursor: pointer;
        border: 1px solid #333;
        border-radius: 17px;

        &+.btn {
          margin-left: 20px;
        }
      }
    }
  }

  .item-title {
    font-size: 18px;
  }

  .item-title-small {
    padding-left: 10px;
    font-size: 14px;
    color: #999;
  }

  .tabs-body {
    height: 45px;
    line-height: 45px;

    .tabs-item {
      padding: 0 20px;
      font-size: 16px;
      color: #333;
      cursor: pointer;

      &.active {
        color: rgb(0 127 252);
      }
    }

    .tabs-right {
      display: flex;
      font-size: 14px;
      color: #999;
      align-items: center;

      span {
        padding-right: 5px;
      }
    }
  }

  .types-body {
    display: flex;
    height: 68px;
    align-items: center;

    .change-typs {
      height: 30px;
      padding: 0 20px;
      margin-left: 30px;
      font-size: 13px;
      font-weight: 300;
      line-height: 30px;
      color: #1047f5;
      cursor: pointer;
      border: 1px solid #1047f5;
      border-radius: 15px;
    }
  }

  .form {
    width: 100%;

    .basic-form {
      padding: 0;
      border-radius: 20px;

      .basic-form-title {
        width: 100%;
        padding: 30px 20px;
        border-bottom: 1px solid rgb(230 230 230);
        box-sizing: border-box;
      }

      .basic-form-body {
        width: 80%;
        padding: 30px 0;
        margin: 0 auto;
        box-sizing: border-box;
      }

    }

    .text {
      font-size: 12px;
      line-height: 24px;
      color: #999;
    }

    .img-list {
      margin-top: 10px;

      img {
        width: 130px;
        height: 130px;

        &+img {
          margin-left: 20px;
        }
      }
    }

    .bor {
      padding-top: 10px;
      font-size: 14px;
      color: #bbb;
      border-top: 1px dashed #999;
    }

    .custom-icon {
      padding: 0 8px;
    }

    .editor-body {
      width: 100%;
    }

    .editor-insert {
      width: 300px;
      height: 500px;
      padding: 0 20px;
      border: 1px solid #ccc;
      box-sizing: border-box;
    }

    .check-box {
      width: 100%;
      margin-top: 15px;
    }

    .check-box-text {
      display: inline-block;
      width: 120px;
    }
  }

  .img-uploader .avatar {
    display: block;
    width: 178px;
    height: 178px;
  }
}

.text-small {
  font-size: 12px;
  color: #999;
}

::v-deep(.color-uploader) {
  display: flex;
  width: 30px;
  height: 30px;
  margin-left: 10px;
  border: 1px solid var(--el-border-color);
  align-items: center;
  justify-content: center;
}

.text-red {
  color: red;
}
</style>

<style>
.img-uploader .el-upload {
  position: relative;
  overflow: hidden;
  cursor: pointer;
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  transition: var(--el-transition-duration-fast);
}

.img-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.img-uploader-icon {
  width: 178px;
  height: 178px;
  font-size: 28px;
  color: #8c939d;
  text-align: center;
}

body {
  margin: 0;
}
</style>
