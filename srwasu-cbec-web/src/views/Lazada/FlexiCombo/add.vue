<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
         <el-breadcrumb-item :to="{ path: '/lazada/FlexiCombo/list' }"> Flexi Combo/满减、多件优惠</el-breadcrumb-item>
        <el-breadcrumb-item>创建Flexi Combo/满减、多件优惠</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建Flexi Combo/满减、多件优惠</h3>
    <section class="card-item tip">
      <img :src="toolsSvg" />
      <span class="text">
        感谢您使用营销工具，请留下您的宝贵
        <span class="link">建议</span>
      </span>
    </section>
    <div class="container">
      <div class="card-container">
        <section class="card">
          <div>
            <b>活动设置</b>
            <p> <span class="required">*</span>活动名称</p>
            <div class="input-group">
              <el-input v-model="name" placeholder=" " />
            </div>
            <p> <span class="required">*</span>优惠卷使用时间</p>
            <div class="block">
              <span class="demonstration">
                <el-date-picker v-model="useDate" type="datetimerange" range-separator="-" start-placeholder="开始时间"
                  end-placeholder="结束时间" />
                <div class="setTime">
                  <el-button type="primary" plain class="btn" @click="setWeek">设置一星期</el-button>
                  <el-button type="primary" plain class="btn" @click="setMonth">设置一个月</el-button>
                </div>
              </span>
            </div>
          </div>
        </section>
        <section class="card">
          <b>优惠设置</b>
          <img src="@/assets/imgs/smartCoupon.png" alt="" class="img" />
          <div class="tabs-container">
            <div class="tabs">
              <div v-for="tab in tabs" :key="tab.name" :class="['tab', { active: activeTab === tab.name }]"
                @click="selectTab(tab.name)">
                <img :src="tab.icon" alt="tab icon" class="tab-icon" />
                <strong>{{ tab.label }}</strong>
              </div>
            </div>
            <div class="tab-content">
              <component :is="activeComponentComputed" ref="activeComponent" />
            </div>
          </div>
        </section>
        <section class="card">
          <b>产品设置</b>
          <p> <span class="required">*</span>优惠卷适用于</p>
            <div class="mb-2 flex items-center text-sm">
              <el-radio-group v-model="apply" class="ml-6">
                <el-radio label="1" size="large">全店商品</el-radio>
              </el-radio-group>
            </div>
            <div class="form-container">
            <div class="input-group">
              <label for="input3"> <span class="required">*</span>Flexi Combo订单总数</label>
              <el-input v-model="count" placeholder="" />
            </div>
            <div class="input-group">
              <label for="input4"> <span class="required">*</span>总价</label>
              <el-input v-model="limit" placeholder="" />
            </div>
          </div>
        </section>
        <section class="card upbtn">
          <div class="upbtn">
            <el-button class="cancel-btn">取消</el-button>
            <el-button class="submit-btn" @click="submitForm()">提交</el-button>
          </div>
        </section>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import toolsSvg from '@/assets/svgs/tiktok/tools.svg'
import { ref, computed } from 'vue'
import DiscountForm from './components/discount.vue'
import SampleGiftForm from './components/sample_gift.vue'
import FixedPriceForm from './components/fixed_price.vue'
import { ArrowRight } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const name = ref('')
const useDate = ref<Date[]>([])
const apply = ref()
const count = ref('')
const limit = ref('')
const activeComponent = ref(null)
const tabs = ref([
  { name: 'discount', label: '满减/打折', icon: '/src/assets/imgs/discount-icon.png' },
  { name: 'sample_gift', label: '小样/赠品', icon: '/src/assets/imgs/sample-gift-icon.png' },
  { name: 'fixed_price', label: '一口价', icon: '/src/assets/imgs/fixed-price-icon.png' }
])
const activeTab = ref('discount')
const components = {
  discount: DiscountForm,
  sample_gift: SampleGiftForm,
  fixed_price: FixedPriceForm
}
const activeComponentComputed = computed(() => components[activeTab.value])

const setWeek = () => {
  const now = new Date()
  const weekLater = new Date(now.getTime() + 7 * 24 * 60 * 60 * 1000) // 加7天
  useDate.value = [now, weekLater]
}

const setMonth = () => {
  const now = new Date()
  const monthLater = new Date(now.setMonth(now.getMonth() + 1)) // 加1个月
  useDate.value = [new Date(), monthLater]
}

function formatDateTime(date) {
  const year = date.getFullYear()
  const month = ('0' + (date.getMonth() + 1)).slice(-2)
  const day = ('0' + date.getDate()).slice(-2)
  const hours = ('0' + date.getHours()).slice(-2)
  const minutes = ('0' + date.getMinutes()).slice(-2)
  const seconds = ('0' + date.getSeconds()).slice(-2)
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
}

const submitForm = async () => {
  const formData = {
    name: name.value,
    useBeginTime: useDate.value.length === 2 ? formatDateTime(useDate.value[0]) : '',
    useEndTime: useDate.value.length === 2 ? formatDateTime(useDate.value[1]) : '',
    apply: apply.value,
    count: parseInt(count.value),
    limit: parseFloat(limit.value),
    tiers: [] // 用于存储多个门槛的数据
  }

  // 获取当前激活tab组件的数据
  const activeComponentRef = activeComponent.value;

  if (activeComponentRef && activeComponentRef.tiers) {
    formData.tiers = activeComponentRef.tiers
  }

  console.log('提交的数据:', formData)

  if (!formData.name) {
    ElMessage.error('活动名称不能为空')
    return
  }
  if (!formData.useBeginTime || !formData.useEndTime) {
    ElMessage.error('优惠券使用时间不能为空')
    return
  }
  if (formData.apply === null || formData.apply === undefined) {
    ElMessage.error('优惠券适用范围不能为空')
    return
  }
  if (!formData.count) {
    ElMessage.error('Flexi Combo订单总数不能为空')
    return
  }
  if (!formData.limit) {
    ElMessage.error('总价不能为空')
    return
  }

  try {
    console.log('提交的数据:', formData)
    //await AliExpressApi.lazadaFlexiComboCreate(formData)
    ElMessage.success('提交成功')
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败')
  }
}

const selectTab = (tabName) => {
  activeTab.value = tabName
}
</script>


<style lang="scss" scoped>
$ct1: rgb(0, 0, 0, 0.65);
$ct2: #1a71ff;
$ct3: #4f5669;

.required {
  color: red;
  /* 设置星号颜色为红色 */
}

.img {
  width: 100%;
}

.card-item {
  min-width: 100px;
  padding: 12px 20px 16px;
  margin-bottom: 16px;
  background: #fff;
  border: 0 solid transparent;
  border-radius: 18px;
  box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);
}

.tip {
  color: $ct1;

  img {
    vertical-align: middle;
  }

  .text {
    margin: 0 8px 0 12px;
    vertical-align: middle;
    cursor: pointer;
  }

  .link {
    color: $ct2;
  }
}

.card {
  width: 90%;
  min-width: 100px;
  padding: 12px 20px 16px;
  margin-bottom: 16px;
  background: #fff;
  border: 0 solid transparent;
  border-radius: 18px;
  box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);


}

.demonstration {
  width: 65%;
  display: flex;
  /* 启用 Flexbox 布局 */
  align-items: center;
  /* 垂直居中对齐子元素 */
}

.setTime {
  display: flex;
  /* 同样应用 Flexbox 以便按钮也能并排显示 */
  margin-left: 20px;
  /* 在时间选择器和按钮组之间添加一些空间 */
}

.el-date-picker {
  flex-grow: 1;
  /* 让日期选择器占据可用空间，以填满与按钮之间的空隙 */
}

.btn {
  margin-left: 10px;
  /* 在按钮之间添加一些间隔 */
}

.container {
  display: flex;
  justify-content: space-between; // 分散对齐，确保两边元素分别靠近两边

  width: 100%; // 设置容器宽度为100%
}

.right {
  width: 20%;
  min-width: 100px;
  height: 30%;
  padding: 12px 20px 16px;
  margin-bottom: 16px;
  background: #fff;
  border: 0 solid transparent;
  border-radius: 18px;
  box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);
}

.card-container {
  display: flex;
  flex-direction: column; // 设置竖直方向排列
  width: 80%; // 占据剩余宽度的大部分
}


.form-container {
  display: flex;
  flex-wrap: wrap;
  /* 允许子元素换行 */
  justify-content: flex-start;
  /* 子元素靠左对齐 */

  width: 100%;
  /* 容器宽度 */
}

.input-group {
  display: flex;
  flex-direction: column;
  /* 使标签在输入框上方 */
  width: 25%;
  /* 减小宽度以允许每行显示更多元素或保留更多空间 */
  margin-right: 2%;
  /* 右边距用于分隔两个并排的元素 */
  margin-top: 2%;

}

.input-group:nth-child(2n) {
  margin-right: 0;
}

.input-group label {
  margin-bottom: 0px;
  /* 标签与输入框之间的间距 */
}

.input-group input[type="text"] {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.group1 label {
  margin-bottom: 8px;
}

.upbtn {
  display: flex;
  justify-content: flex-end;
}

.el-button {
  border-radius: 10px;
  /* 圆角边框 */
  border: 1px solid #478AF8;
  /* 设置边框颜色 */
}

/* 单独设置取消按钮的样式 */
.cancel-btn {
  background-color: transparent;
  /* 透明背景 */
  color: #000000;
  /* 黑色文字 */
}

/* 单独设置提交按钮的样式 */
.submit-btn {
  background-color: #478AF8;
  /* 设置背景颜色 */
  color: #FFFFFF;
  /* 白色文字 */
}
.tabs-container {
  display: flex;
  flex-direction: column;
  align-items: left;
  width:  90%;
}

.tabs {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
  width: 100%;
  gap: 20px; /* 使用 gap 来设置标签之间的间距 */
  
}

.tab {
  display: flex;
  align-items: center; /* 使图片和文字在同一水平线 */
  padding: 10px;
  cursor: pointer;
  border: 1px solid #ccc;
  border-radius: 5px;
  flex: 1; /* 每个标签平分可用空间 */
  box-sizing: border-box; /* 确保边框不会影响宽度 */
  transition: border-color 0.3s;
  justify-content: flex-start; /* 使图片和文字左对齐 */
  margin: 20px;
}

.tab.active {
  border-color: #409eff;
}

.tab-icon {
  margin-right: 8px; /* 图片和文字之间的间距 */
}

.tab strong {
  font-size: 14px;
}
</style>