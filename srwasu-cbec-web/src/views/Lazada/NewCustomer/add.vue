<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        
        <el-breadcrumb-item :to="{ path: '/lazada/NewCustomer/list' }">新客优惠卷</el-breadcrumb-item>
        <el-breadcrumb-item>创建新客优惠卷</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建新客优惠卷</h3>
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
            <p> <span class="required">*</span>活动名称</p>
            <div class="input-group">
              <el-input v-model="name" placeholder=" " />
            </div>

            <p> <span class="required">*</span>优惠使用类型</p>
            <div class="input-group">
              <el-radio-group v-model="usageType">
                <el-radio :label="1">固定时间</el-radio>
                <el-radio :label="2">领取后限时使用</el-radio>
              </el-radio-group>
            </div>

            <p v-if="usageType === 1"> <span class="required">*</span>优惠卷使用时间</p>
            <div class="block" v-if="usageType === 1">
              <span class="demonstration">
                <el-date-picker v-model="useDate" type="datetimerange" range-separator="-" start-placeholder="开始时间"
                  end-placeholder="结束时间" />
                <div class="setTime">
                  <el-button type="primary" plain class="btn" @click="setWeek">设置一星期</el-button>
                  <el-button type="primary" plain class="btn" @click="setMonth">设置一个月</el-button>
                </div>
              </span>
            </div>

            <p v-if="usageType === 2"> <span class="required">*</span>优惠卷收集时间</p>
            <div class="block" v-if="usageType === 2">
              <el-date-picker v-model="beginDate" type="date" placeholder="选择时间" />
            </div>

            <p v-if="usageType === 2"> <span class="required">*</span>消费者一旦收集到，需要在该时间点前使用</p>
            <div class="block flex items-center" v-if="usageType === 2">
              <el-input v-model="days" placeholder="days" style="width: 60px; margin-right: 8px;" />
              <span>Days</span>
              <el-input v-model="hours" placeholder="hours" style="width: 60px; margin-left: 16px; margin-right: 8px;" />
              <span>Hours</span>
              <el-input v-model="minutes" placeholder="minutes" style="width: 60px; margin-left: 16px; margin-right: 8px;" />
              <span>Minutes</span>
            </div>

            <p> <span class="required">*</span>优惠卷适用于</p>
            <div class="mb-2 flex items-center text-sm">
              <el-radio-group v-model="apply" class="ml-4">
                <el-radio label="1" size="large">全店商品</el-radio>
              </el-radio-group>
            </div>
          </div>
        </section>
        <section class="card">
          <p>优惠设置</p>
          <div class="form-container">
            <div class="input-group">
              <el-radio-group v-model="discountType">
                <el-radio :label="1">减钱</el-radio>
                <el-radio :label="2">折扣</el-radio>
              </el-radio-group>
            </div>
            <div class="input-group group1">
              <label for="input1"> <span class="required">*</span>当订单金额大于等于</label>
              <el-input v-model="minamount" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
            <div class="input-group group1">
              <label for="input2"> <span class="required">*</span>优惠为</label>
              <el-input v-model="reduce" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
            <div class="input-group group1" v-if="discountType === 2">
              <label for="input3">单笔订单优惠上限</label>
              <el-input v-model="maxDiscount" placeholder="">
                <template #prepend>＄</template>
              </el-input>
            </div>
          </div>
          <div class="form-container">
            <div class="input-group">
              <label for="input3"> <span class="required">*</span>优惠券发放总张数</label>
              <el-input v-model="count" placeholder="" />
            </div>
            <div class="input-group">
              <label for="input4"> <span class="required">*</span>单个买家领取张数限制</label>
              <el-input v-model="limit" placeholder="" readonly />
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
import { ArrowRight } from '@element-plus/icons-vue'
const router = useRouter();
const name = ref('')
const useDate = ref<Date[]>([]);
const beginDate = ref();
const apply = ref();
const minamount = ref('');
const reduce = ref('');
const count = ref('');
const limit = ref(1);
const discountType = ref(1); // 1 = 减钱, 2 = 折扣
const maxDiscount = ref(''); // 单笔订单优惠上限
const usageType = ref(1); // 1 = 固定时间, 2 = 领取后限时使用
const days = ref('');
const hours = ref('');
const minutes = ref('');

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
    useBeginTime: usageType.value === 1 && useDate.value.length === 2 ? formatDateTime(useDate.value[0]) : null,
    useEndTime: usageType.value === 1 && useDate.value.length === 2 ? formatDateTime(useDate.value[1]) : null,
    beginDate: usageType.value === 2 ? formatDateTime(beginDate.value) : null,
    apply: apply.value,
    limitMin: parseFloat(minamount.value),
    limitMax: parseFloat(reduce.value),
    maxDiscount: discountType.value === 2 ? parseFloat(maxDiscount.value) : null,
    count: parseInt(count.value),
    quota: parseInt(limit.value),
    days: usageType.value === 2 ? parseInt(days.value) : null,
    hours: usageType.value === 2 ? parseInt(hours.value) : null,
    minutes: usageType.value === 2 ? parseInt(minutes.value) : null,
    usageType: usageType.value, 
  }

  // 删除formData中的空值字段
  Object.keys(formData).forEach(key => {
    if (formData[key] === null || formData[key] === undefined || formData[key] === '') {
      delete formData[key];
    }
  });

  console.log(apply)
  if (!formData.name) {
    ElMessage.error('活动名称不能为空');
    return;
  }
  if (formData.apply === null || formData.apply === undefined) {
    ElMessage.error('优惠券适用范围不能为空');
    return;
  }
  if (!formData.limitMin) {
    ElMessage.error('最低消费金额不能为空');
    return;
  }
  if (!formData.limitMax) {
    ElMessage.error('优惠金额不能为空');
    return;
  }
  if (!formData.count) {
    ElMessage.error('优惠券发放总张数不能为空');
    return;
  }
  if (isNaN(formData.quota) || formData.count <= 0) {
    ElMessage.error('单个买家领取张数限制不能为空且必须大于0');
    return;
  }
  if (formData.quota > formData.count) {
    ElMessage.error('单个买家领取张数限制不能大于优惠券发放总张数');
    return;
  }
  if (formData.limitMax > formData.limitMin) {
    ElMessage.error('优惠金额不能大于最低消费金额');
    return;
  }
  if (discountType.value === 2 && (!formData.maxDiscount || formData.maxDiscount <= 0)) {
    ElMessage.error('折扣类型的单笔订单优惠上限不能为空且必须大于0');
    return;
  }
  try {
    console.log(formData)
    await AliExpressApi.lazadanewcustomerCreate(formData)

    ElMessage.success('提交成功');
     setTimeout(() => {
       router.push('/lazada/marketing/marketingTools');
     }, 500); // 延迟跳转以确保消息显示
  } catch (error) {
    console.error('提交失败:', error)
    // 处理错误响应，例如显示错误消息
  }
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
  flex-direction: column;
  /* 纵向排列元素 */
  flex-wrap: nowrap;
  width: 100%;
  /* 容器宽度 */
}

.input-group {
  display: flex;
  flex-direction: column;
  width: 40%;
  /* 宽度设置为100%，使其占满一行 */
  margin-bottom: 16px;
}

.input-group label {
  margin-bottom: 8px;
  /* 标签与输入框之间的间距 */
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
