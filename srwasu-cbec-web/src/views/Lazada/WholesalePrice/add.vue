<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/WholesalePrice/list' }">批发价</el-breadcrumb-item>
        <el-breadcrumb-item>创建批发价格</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建批发价格</h3>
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
            <h2>基本信息</h2>
            <p> <span class="required">*</span>批发促销名称</p>
            <div class="input-group">
              <el-input v-model="name" placeholder=" " />
            </div>
            <p> <span class="required">*</span>时长</p>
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
          <h2>批发价格层级</h2>
          <el-button v-if="!selectedProduct" type="primary" plain class="btn" @click="dialogTableVisible = true">选择商品</el-button>
          <div v-if="selectedProduct" class="selected-product">
            <div class="flex">
              <img :src="selectedProduct.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;" />
              <div>
                <p>{{selectedProduct.productName}}</p>
                <p>{{selectedProduct.phoneType}}</p>
              </div>
              <el-button @click="removeProduct" style="margin-left: auto;">
                <el-icon><DeleteFilled /></el-icon>
              </el-button>
            </div>
            <div class="price-tiers-container">
              <div v-for="(item, index) in priceTiers" :key="index" class="price-tier">
                <span>梯度 {{ index + 1 }}</span>
                <span>购买</span>
                <el-input v-model="item.minQuantity" placeholder="最小数量" style="width: 120px; margin-right: 8px;" />
                <span>或更多件，单价将为</span>
                <el-input v-model="item.price" placeholder="价格" style="width: 120px; margin-left: 8px;" />
                <el-button v-if="index !== 0" @click="removePriceTier(index)">
                  <el-icon><DeleteFilled /></el-icon>
                </el-button>
              </div>
              <el-button type="primary" plain class="btn" @click="addPriceTier">添加梯度</el-button>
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
      
      <el-dialog v-model="dialogTableVisible" title="选择SKU" width="1000">
        <el-table :data="tableDataSechData" style="width: 100%;" @selection-change="handleSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="name" label="基本信息" width="380" >
            <template #default="scope">
              <div class="flex">
                <div>
                  <img :src="scope.row.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;"/>
                </div>
                <div>
                  <p>{{scope.row.productName}}</p>
                  <p>{{scope.row.phoneType}}</p>
                </div>
              </div>
            </template>  
          </el-table-column>  
          <el-table-column prop="price" label="零售价格"/>
          <el-table-column prop="name" label="当前销售价格">
            <template #default>
              <p>฿12000</p>
            </template> 
          </el-table-column>     
          <el-table-column prop="name" label="当前库存"/>
          <el-table-column label="过去30天销售数量"/>
          <el-table-column label="最近30天加入SFS次数"/>
        </el-table>
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="dialogTableVisible = false">取消</el-button>
            <el-button type="primary" @click="tableDataSechDataButton()">
              确定
            </el-button>
          </div>
        </template>
      </el-dialog> 
    </div>
  </div>
</template>

<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import toolsSvg from '@/assets/svgs/tiktok/tools.svg'
import { ref } from 'vue'
import { ArrowRight, DeleteFilled } from '@element-plus/icons-vue'
const { push } = useRouter()
const name = ref('')
const useDate = ref<Date[]>([]);
const tableDataSechData = ref([])
const tableData = ref([])
const dialogTableVisible = ref(false)
const selectedProduct = ref(null)
const multipleSelection = ref([])
const priceTiers = ref([{ minQuantity: '', price: '' }])

const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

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
    useBeginTime: useDate.value.length === 2 ? formatDateTime(useDate.value[0]) : '',
    useEndTime: useDate.value.length === 2 ? formatDateTime(useDate.value[1]) : '',
    productId: selectedProduct.value ? selectedProduct.value.id : null, 
    priceTiers: priceTiers.value.map(tier => ({
      minQuantity: parseInt(tier.minQuantity),
      price: parseFloat(tier.price)
    }))
  };

  // 删除formData中的空值字段
  Object.keys(formData).forEach(key => {
    if (formData[key] === null || formData[key] === undefined || formData[key] === '') {
      delete formData[key];
    }
  });

  // 前端校验
  if (!formData.name) {
    ElMessage.error('活动名称不能为空');
    return;
  }
  if (!formData.useBeginTime || !formData.useEndTime) {
    ElMessage.error('时长不能为空');
    return;
  }
  if (priceTiers.value.some(tier => !tier.minQuantity || !tier.price)) {
    ElMessage.error('每个梯度的最小数量和价格不能为空');
    return;
  }

  try {
    console.log('提交数据:', formData);
    await AliExpressApi.lazadaWholesalePriceCreate(formData);
    console.log(formData)
    ElMessage.success('提交成功');
     setTimeout(() => {
      push('/lazada/marketing/marketingTools');
     }, 500);
    // 提交成功后处理
  } catch (error) {
    console.error('提交失败:', error);
    ElMessage.error('提交失败');
  }
};


const getList = async () => {
  const data = await AliExpressApi.lazadapage();
  console.log(data.list)
  tableDataSechData.value = data.list
}

const addPriceTier = () => {
  priceTiers.value.push({ minQuantity: '', price: '' })
}

const removePriceTier = (index) => {
  if (priceTiers.value.length > 1) {
    priceTiers.value.splice(index, 1)
  }
}

const removeProduct = () => {
  selectedProduct.value = null
  tableData.value = []
}

const tableDataSechDataButton = () => {
  selectedProduct.value = multipleSelection.value[0]
  dialogTableVisible.value = false
}

onMounted(async () => {
  getList()
})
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
  display: flex; /* 启用 Flexbox 布局 */
  align-items: center; /* 垂直居中对齐子元素 */
}

.setTime {
  display: flex; /* 同样应用 Flexbox 以便按钮也能并排显示 */
  margin-left: 20px; /* 在时间选择器和按钮组之间添加一些空间 */
}

.el-date-picker {
  flex-grow: 1; /* 让日期选择器占据可用空间，以填满与按钮之间的空隙 */
}

.btn {
  margin-left: 10px; /* 在按钮之间添加一些间隔 */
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
  justify-content: flex-start;
  width: 100%;
}

.input-group {
  display: flex;
  flex-direction: column;
  width: 25%;
  margin-right: 2%;
  margin-top: 2%;
}

.input-group:nth-child(2n) {
  margin-right: 0;
}

.input-group label {
  margin-bottom: 0px;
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
  border: 1px solid #478AF8;
}

/* 单独设置取消按钮的样式 */
.cancel-btn {
  background-color: transparent;
  color: #000000;
}

/* 单独设置提交按钮的样式 */
.submit-btn {
  background-color: #478AF8;
  color: #FFFFFF;
}

.price-tiers-container {
  background-color: #F9F9F9;
  border: 1px solid #ccc;
  border-radius: 8px;
  padding: 20px;
  margin-top: 20px;
}

.price-tier {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.price-tier span {
  margin-right: 10px;
}

.price-tier .el-input {
  width: 120px;
}

.price-tier .el-button {
  margin-left: 10px;
  background: none;
  border: none;
}
</style>
