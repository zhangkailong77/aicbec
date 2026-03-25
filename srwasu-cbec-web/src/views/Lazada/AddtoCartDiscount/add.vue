<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/AddtoCartDiscount/list' }">加购优惠</el-breadcrumb-item>
        <el-breadcrumb-item>创建加购优惠</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建加购优惠</h3>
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
            <p> <span class="required">*</span>优惠卷使用时间</p>
            <div class="block">
              <span class="demonstration">
                <el-date-picker
                  v-model="useDate"
                  type="datetimerange"
                  range-separator="-"
                  start-placeholder="开始时间"
                  end-placeholder="结束时间"
                />
                <div class="setTime">
                  <el-button type="primary" plain class="btn" @click="setWeek">设置一星期</el-button>
                  <el-button type="primary" plain class="btn" @click="setMonth">设置一个月</el-button>
                </div>
              </span>
            </div>
          </div>
        </section>

        <section class="card">
          <h2>添加主商品</h2>
          <el-button type="primary" plain class="btn" @click="dialogTableVisibleMain = true">选择 SKU</el-button>
          <el-table :data="[selectedProduct].filter(item => item)" style="width: 100%; margin-top: 20px;">
            <el-table-column prop="name" label="基础信息" width="380">
              <template #default="scope">
                <div class="flex">
                  <div>
                    <img :src="scope.row.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;" />
                  </div>
                  <div>
                    <p>{{ scope.row.productName }}</p>
                    <p>{{ scope.row.phoneType }}</p>
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="price" label="当前销售价格" />
            <el-table-column prop="currentStock" label="当前库存" />
            <el-table-column label="操作">
              <el-button type="text" @click="removeProduct" style="border: none; background: none;">
                <el-icon><DeleteFilled /></el-icon>
              </el-button>
            </el-table-column>
          </el-table>
        </section>

        <section class="card">
          <h2>Add-on商品</h2>
          <div class="flex">
            <el-button type="primary" plain class="btn" @click="dialogTableVisibleAddOn = true">选择 SKU (0/500)</el-button>
            <el-button type="text" :disabled="selectedAddOnProducts.length === 0" @click="removeAddOnProducts" style="border: none; background: none;">
              删除
            </el-button>
          </div>
          <div class="bulk-actions">
            <span>批量设置：</span>
            <span>优惠设置</span>
          </div>
          <div class="bulk-actions">
            <span>{{ selectedAddOnProducts.length }} 已选择，待应用</span>
            <el-input v-model="bulkDiscount" placeholder="%" :disabled="selectedAddOnProducts.length === 0" />
            <el-button :disabled="selectedAddOnProducts.length === 0" @click="applyBulkDiscount">全部应用</el-button>
          </div>
          <el-table :data="addOnProducts" style="width: 100%; margin-top: 20px;" @selection-change="handleSelectionChangeAddOn">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="基础信息" width="380">
              <template #default="scope">
                <div class="flex">
                  <div>
                    <img :src="scope.row.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;" />
                  </div>
                  <div>
                    <p>{{ scope.row.productName }}</p>
                    <p>{{ scope.row.phoneType }}</p>
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="price" label="当前销售价格" />
            <el-table-column prop="discountPrice" label="加购优惠享受的价格">
              <template #default="scope">
                <el-input v-model="scope.row.discountPrice" />
              </template>
            </el-table-column>
            <el-table-column prop="currentStock" label="当前库存" />
            <el-table-column label="操作">
              <template #default="scope">
                <el-button type="text" @click="removeAddOnProduct(scope.row)" style="border: none; background: none;">
                  <el-icon><DeleteFilled /></el-icon>
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </section>

        <section class="card">
          <span class="required">*</span><span>每购买单个主商品时Add-on商品的最大购买数量限制:</span>
          <el-input-number v-model="maxAddOnQuantity" :min="1" />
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

    <el-dialog v-model="dialogTableVisibleMain" title="选择SKU" width="1000">
      <el-table :data="availableProductsMain" style="width: 100%;" @selection-change="handleSelectionChangeMain">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="基本信息" width="380">
          <template #default="scope">
            <div class="flex">
              <div>
                <img :src="scope.row.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;" />
              </div>
              <div>
                <p>{{ scope.row.productName }}</p>
                <p>{{ scope.row.phoneType }}</p>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="零售价格" />
        <el-table-column prop="name" label="当前销售价格">
          <template #default>
            <p>฿12000</p>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="当前库存" />
        <el-table-column label="过去30天销售数量" />
        <el-table-column label="最近30天加入SFS次数" />
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogTableVisibleMain = false">取消</el-button>
          <el-button type="primary" @click="addSelectedProduct">确定</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog v-model="dialogTableVisibleAddOn" title="选择SKU" width="1000">
      <el-table :data="availableProductsAddOn" style="width: 100%;" @selection-change="handleSelectionChangeAddOn">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="基本信息" width="380">
          <template #default="scope">
            <div class="flex">
              <div>
                <img :src="scope.row.productImg" alt="" style="width: 48px; height: 48px; margin-right: 20px;" />
              </div>
              <div>
                <p>{{ scope.row.productName }}</p>
                <p>{{ scope.row.phoneType }}</p>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="零售价格" />
        <el-table-column prop="name" label="当前销售价格">
          <template #default>
            <p>฿12000</p>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="当前库存" />
        <el-table-column label="过去30天销售数量" />
        <el-table-column label="最近30天加入SFS次数" />
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogTableVisibleAddOn = false">取消</el-button>
          <el-button type="primary" @click="addSelectedAddOnProducts">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import toolsSvg from '@/assets/svgs/tiktok/tools.svg'
import { ref, onMounted, computed } from 'vue'
import { ArrowRight, DeleteFilled } from '@element-plus/icons-vue'
const { push } = useRouter()
const name = ref('')
const useDate = ref<Date[]>([])
const tableDataSechData = ref([])
const selectedProduct = ref(null)
const selectedAddOnProducts = ref([])
const addOnProducts = ref([])
const bulkDiscount = ref('')
const maxAddOnQuantity = ref(1)

const dialogTableVisibleMain = ref(false)
const dialogTableVisibleAddOn = ref(false)

const handleSelectionChangeMain = (val) => {
  selectedProduct.value = val[0]
}

const handleSelectionChangeAddOn = (val) => {
  selectedAddOnProducts.value = val
}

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
    selectedProductId: selectedProduct.value ? selectedProduct.value.id : null, // 只传递id
    addOnProductIds: addOnProducts.value.map(product => product.id), // 只传递id数组
    maxAddOnQuantity: maxAddOnQuantity.value
  }

  if (!formData.name) {
    ElMessage.error('活动名称不能为空')
    return
  }
  if (!formData.useBeginTime || !formData.useEndTime) {
    ElMessage.error('优惠券使用时间不能为空')
    return
  }
  try {
    console.log('提交数据:', formData);
    await AliExpressApi.lazadaAddToCartDiscountCreate(formData);
    console.log(formData)
    ElMessage.success('提交成功');
     setTimeout(() => {
      push('/lazada/marketing/marketingTools');
     }, 500);
  } catch (error) {
    console.error('提交失败:', error);
    ElMessage.error('提交失败');
  }
}


const addSelectedProduct = () => {
  dialogTableVisibleMain.value = false
}

const addSelectedAddOnProducts = () => {
  addOnProducts.value.push(...selectedAddOnProducts.value)
  selectedAddOnProducts.value = []
  dialogTableVisibleAddOn.value = false
}

const removeProduct = () => {
  selectedProduct.value = null
}

const removeAddOnProduct = (product) => {
  const index = addOnProducts.value.indexOf(product)
  if (index !== -1) {
    addOnProducts.value.splice(index, 1)
  }
}

const removeAddOnProducts = () => {
  selectedAddOnProducts.value.forEach((product) => {
    const index = addOnProducts.value.indexOf(product)
    if (index !== -1) {
      addOnProducts.value.splice(index, 1)
    }
  })
  selectedAddOnProducts.value = []
}

const applyBulkDiscount = () => {
  selectedAddOnProducts.value.forEach((product) => {
    product.discountPrice = `${bulkDiscount.value}%`
  })
}

onMounted(async () => {
  getList()
})

const getList = async () => {
  const data = await AliExpressApi.lazadapage()
  tableDataSechData.value = data.list
}

const availableProductsMain = computed(() =>
  tableDataSechData.value.filter((product) => !addOnProducts.value.includes(product))
)

const availableProductsAddOn = computed(() =>
  tableDataSechData.value.filter((product) => product !== selectedProduct.value)
)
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

.cancel-btn {
  background-color: transparent;
  color: #000000;
}

.submit-btn {
  background-color: #478AF8;
  color: #FFFFFF;
}

.el-table {
  border: 1px solid #ccc;
  border-radius: 4px;
}

.el-table th {
  background-color: rgb(245, 248, 253) !important;
}

.bulk-actions {
  display: flex;
  align-items: center;
  margin-top: 10px;
}

.bulk-actions span {
  margin-right: 10px;
}

.bulk-actions .el-input {
  width: 80px;
  margin-right: 10px;
}

.el-button[type="text"] {
  border: none;
  color: #000000;
}
</style>
