<template>
  <div class="page-container">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/EarlyBirdPrice/list' }">早鸟价</el-breadcrumb-item>
        <el-breadcrumb-item>创建早鸟价</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>创建早鸟价</h3>
    <section class="yellow-section">
      <h4>商品门槛</h4>
      <ul>
        <li>仅有在过去60天内上传的新品可以加入早鸟价</li>
        <li>对于系统标识为高风险或重复上架的品，可能会限制参与早鸟价</li>
        <li>商品在参加前未开单</li>
        <li>商品以前从未参加过早鸟价</li>
      </ul>
      <h4>商品库存限制</h4>
      <ul>
        <li>一般情况下，早鸟价的分配库存在5到20个品之间</li>
        <li>对于Fashion Accessories 和 Electronics Accessories 的产品，库存应该在5到50个品之间。请确保库存数量符合指定要求</li>
      </ul>
      <h4>备注</h4>
      <p>早鸟价不会影响您的后续活动价格。也就是说，计算历史最低价格时，早鸟价不会被考虑进来。</p>
    </section>

    <div class="container">
      <div class="card-container">
        <section class="card">
          <h2>选择活动商品</h2>
          <div class="flex">
            <el-button type="primary" plain class="btn" @click="dialogTableVisibleMain = true">选择 SKU</el-button>
            <el-button type="text" @click="removeSelectedProducts" style="border: none; background: none;" :disabled="selectedProducts.length === 0">
              删除
            </el-button>
          </div>
          <el-table ref="mainTable" :data="selectedProducts" style="width: 100%; margin-top: 20px;" @selection-change="handleMainSelectionChange">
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
            <el-table-column prop="discountPrice" label="折扣价">
              <template #default="scope">
                <el-input v-model="scope.row.discountPrice" />
              </template>
            </el-table-column>
            <el-table-column prop="promoProduct" label="享受折扣促销的商品">
              <template #default="scope">
                <el-input v-model="scope.row.promoProduct" />
              </template>
            </el-table-column>
            <el-table-column prop="currentStock" label="当前库存" />
            <el-table-column label="操作">
              <template #default="scope">
                <el-button type="text" @click="removeProduct(scope.row)" style="border: none; background: none;">
                  <el-icon><DeleteFilled /></el-icon>
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </section>
        <section class="card upbtn">
          <div class="upbtn">
            <el-button class="cancel-btn">取消</el-button>
            <el-button class="submit-btn" @click="submitForm()">提交</el-button>
          </div>
        </section>
      </div>
    </div>

    <el-dialog v-model="dialogTableVisibleMain" title="选择SKU" width="1000">
      <el-table ref="dialogTable" :data="availableProductsMain" style="width: 100%;" @selection-change="handleSelectionChangeMain">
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
  </div>
</template>

<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import { ref, onMounted, computed } from 'vue'
import { ArrowRight, DeleteFilled } from '@element-plus/icons-vue'
const { push } = useRouter()
const tableDataSechData = ref([])
const selectedProducts = ref([])
const selectedRows = ref([])
const dialogTableVisibleMain = ref(false)

const handleSelectionChangeMain = (val) => {
  selectedRows.value = val
}

const handleMainSelectionChange = (val) => {
  selectedRows.value = val
}

const submitForm = async () => {
  const formData = {
    products: selectedProducts.value.map(product => ({
      id: product.id,
      discountPrice: product.discountPrice,
      promoProduct: product.promoProduct
    }))
  };

  try {
    console.log('提交数据:', formData);
    await AliExpressApi.lazadaEarlyBirdPriceCreate(formData);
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
  selectedProducts.value.push(...selectedRows.value)
  dialogTableVisibleMain.value = false
}

const removeProduct = (product) => {
  const index = selectedProducts.value.indexOf(product)
  if (index !== -1) {
    selectedProducts.value.splice(index, 1)
  }
}

const removeSelectedProducts = () => {
  selectedRows.value.forEach((product) => {
    const index = selectedProducts.value.indexOf(product)
    if (index !== -1) {
      selectedProducts.value.splice(index, 1)
    }
  })
  selectedRows.value = []
}

onMounted(async () => {
  getList()
})

const getList = async () => {
  const data = await AliExpressApi.lazadapage()
  tableDataSechData.value = data.list
}

const availableProductsMain = computed(() =>
  tableDataSechData.value.filter((product) => !selectedProducts.value.includes(product))
)
</script>

<style lang="scss" scoped>
.yellow-section {
  background-color: #fffbe6;
  padding: 20px;
  border-radius: 10px;
  margin-bottom: 20px;
  width: 100%;
}

.card {
  width: 100%;
  min-width: 100px;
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
  width: 100%; // 占据剩余宽度的大部分
}

.el-table {
  border: 1px solid #ccc;
  border-radius: 4px;
}

.el-table th {
  background-color: rgb(245, 248, 253) !important;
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

.flex {
  display: flex;
  align-items: center;
}

.el-button[type="text"] {
  border: none;
  color: #000000;
}
</style>
