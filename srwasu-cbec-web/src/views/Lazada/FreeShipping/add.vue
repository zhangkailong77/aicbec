<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/FreeShipping/list' }">包邮活动</el-breadcrumb-item>
        <el-breadcrumb-item>创建商家包邮活动</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建商家包邮活动</h3>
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
            <h2>活动设置</h2>
            <p> <span class="required">*</span>活动名称</p>
            <div class="input-group">
              <el-input v-model="name" placeholder=" " />
            </div>
            <p> <span class="required">*</span>活动时间</p>
            <div class="input-group">
              <el-radio-group v-model="validityType">
                <el-radio :label="1">长期有效</el-radio>
                <el-radio :label="2">特定时间有效</el-radio>
              </el-radio-group>
            </div>
            <div class="block" v-if="validityType === 2">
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
          <h2>包邮补贴设置</h2>
          <div class="card-container">
            <p> <span class="required">*</span>活动预算</p>
            
              <el-radio-group v-model="budgetType">
                <el-radio :label="1">无预算上限</el-radio>
                <el-radio :label="2">有限预算</el-radio>
              </el-radio-group>
           
            <div class="input-group" v-if="budgetType === 2">
              <label for="budget">预算金额</label>
              <el-input v-model="budgetAmount" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
          </div>
          <div class="card-container">
            <p> <span class="required">*</span>补贴类型</p>
            <el-radio-group v-model="subsidyType">
              <el-radio :label="1">全部包邮</el-radio>
              <el-radio :label="2">部分包邮</el-radio>
            </el-radio-group>
            <div class="input-group" v-if="subsidyType === 2">
              <label for="maxSubsidy">单笔订单最多补贴邮费金额</label>
              <el-input v-model="maxSubsidy" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
          </div>
          <div class="card-container">
            <p> <span class="required">*</span>优惠门槛</p>
            <el-radio-group v-model="thresholdType">
              <el-radio :label="1">满件</el-radio>
              <el-radio :label="2">订单金额达到门槛</el-radio>
              <el-radio :label="3">无门槛</el-radio>
            </el-radio-group>
            <div class="input-group" v-if="thresholdType === 1">
              <label for="minItems">购买数量大于等于</label>
              <el-input v-model="minItems" placeholder="" />
            </div>
            <div class="input-group" v-if="thresholdType === 2">
              <label for="minAmount">当订单金额大于等于</label>
              <el-input v-model="minAmount" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
          </div>
        </section>

        <section class="card">
          <h2>产品设置</h2>
          <p> <span class="required">*</span>适用范围</p>
          <div class="input-group">
            <el-radio-group v-model="applicableRange">
              <el-radio :label="1">全部商品</el-radio>
            </el-radio-group>
          </div>
          <p> <span class="required">*</span>配送方式</p>
          <div class="input-group">
            <el-radio-group v-model="deliveryMethod">
              <el-radio :label="1">Standard</el-radio>
              <el-radio :label="2">Economy</el-radio>
              <el-radio :label="3">Priority</el-radio>
              <el-radio :label="4">Delivered by Seller</el-radio>
            </el-radio-group>
          </div>
          <p> <span class="required">*</span>区域</p>
          <div class="input-group">
            <el-radio-group v-model="area">
              <el-radio :label="1">所有地区</el-radio>
            </el-radio-group>
          </div>
        </section>
        <section class="card upbtn">
          <div class="upbtn">
            <el-button class="cancel-btn">取消</el-button>
            <el-button class="submit-btn" @click="submitForm()">提交</el-button>
          </div>
        </section>
      </div>
      <section class="right">

        <img src="@/assets/imgs/Tips.png" alt="" />

      </section>
    </div>
  </div>
</template>
<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import toolsSvg from '@/assets/svgs/tiktok/tools.svg'
import { ref } from 'vue'

import {
  ArrowRight,

} from '@element-plus/icons-vue'
const { push } = useRouter()
const name = ref('')
const useDate = ref<Date[]>([]);
const validityType = ref(1);
const budgetType = ref(1); // 1 = 无预算上限, 2 = 有限预算
const budgetAmount = ref(''); // 预算金额

const subsidyType = ref(1); // 1 = 全部包邮, 2 = 部分包邮
const maxSubsidy = ref(''); // 单笔订单最多补贴邮费金额

const thresholdType = ref(3); // 1 = 满件, 2 = 订单金额达到门槛, 3 = 无门槛
const minItems = ref(''); // 购买数量大于等于
const minAmount = ref(''); // 当订单金额大于等于
const applicableRange = ref(1); // 1 = 全部商品, 2 = 部分商品
const deliveryMethod = ref(1); // 1 = Standard, 2 = Economy, 3 = Priority, 4 = Delivered by Seller
const area = ref(1); // 1 = 所有地区, 2 = 部分区域


const setWeek = () => {
  const now = new Date();
  const weekLater = new Date(now.getTime() + 7 * 24 * 60 * 60 * 1000); // 加7天
  useDate.value = [now, weekLater];
}

const setMonth = () => {
  const now = new Date();
  const monthLater = new Date(now.setMonth(now.getMonth() + 1)); // 加1个月
  useDate.value = [new Date(), monthLater]; 
}
function formatDateTime(date) {
  const year = date.getFullYear();
  const month = ('0' + (date.getMonth() + 1)).slice(-2);
  const day = ('0' + date.getDate()).slice(-2);
  const hours = ('0' + date.getHours()).slice(-2);
  const minutes = ('0' + date.getMinutes()).slice(-2);
  const seconds = ('0' + date.getSeconds()).slice(-2);

  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
}
const submitForm = async () => {
  const formData = {
    name: name.value,
    validityType: validityType.value,
    useBeginTime: validityType.value === 2 && useDate.value.length === 2 ? formatDateTime(useDate.value[0]) : '',
    useEndTime: validityType.value === 2 && useDate.value.length === 2 ? formatDateTime(useDate.value[1]) : '',
    budgetType: budgetType.value,
    budgetAmount: budgetType.value === 2 ? parseFloat(budgetAmount.value) : null,
    subsidyType: subsidyType.value,
    maxSubsidy: subsidyType.value === 2 ? parseFloat(maxSubsidy.value) : null,
    thresholdType: thresholdType.value,
    minItems: thresholdType.value === 1 ? parseInt(minItems.value) : null,
    minAmount: thresholdType.value === 2 ? parseFloat(minAmount.value) : null,
    applicableRange: applicableRange.value,
    deliveryMethod: deliveryMethod.value,
    area: area.value
  }

  // 删除formData中的空值字段
  Object.keys(formData).forEach(key => {
    if (formData[key] === null || formData[key] === undefined || formData[key] === '') {
      delete formData[key];
    }
  });

  console.log(formData)

  // 表单验证
  if (!formData.name) {
    ElMessage.error('活动名称不能为空');
    return;
  }
  if (validityType.value === 2 && (!formData.useBeginTime || !formData.useEndTime)) {
    ElMessage.error('特定时间有效时，活动时间不能为空');
    return;
  }
  if (budgetType.value === 2 && !formData.budgetAmount) {
    ElMessage.error('有限预算时，预算金额不能为空');
    return;
  }
  if (subsidyType.value === 2 && !formData.maxSubsidy) {
    ElMessage.error('部分包邮时，单笔订单最多补贴邮费金额不能为空');
    return;
  }
  if (thresholdType.value === 1 && !formData.minItems) {
    ElMessage.error('满件时，购买数量不能为空');
    return;
  }
  if (thresholdType.value === 2 && !formData.minAmount) {
    ElMessage.error('订单金额达到门槛时，订单金额不能为空');
    return;
  }

  // 提交表单
  try {
    console.log('提交的数据:', formData)
    await AliExpressApi.lazadaFreeShippingCreate(formData)
    ElMessage.success('提交成功');
     setTimeout(() => {
      push('/lazada/marketing/marketingTools');
     }, 500); // 延迟跳转以确保消息显示
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败');
  }
}



</script>
<style lang="scss" scoped>
$ct1: rgb(0, 0, 0, 0.65);
$ct2: #1a71ff;
$ct3: #4f5669;
.required {
    color: red; /* 设置星号颜色为红色 */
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
    display: flex;  /* 启用 Flexbox 布局 */
    align-items: center;  /* 垂直居中对齐子元素 */
}

.setTime {
    display: flex;  /* 同样应用 Flexbox 以便按钮也能并排显示 */
    margin-left: 20px;  /* 在时间选择器和按钮组之间添加一些空间 */
}

.el-date-picker {
    flex-grow: 1;  /* 让日期选择器占据可用空间，以填满与按钮之间的空隙 */
}

.btn {
    margin-left: 10px;  /* 在按钮之间添加一些间隔 */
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
</style>