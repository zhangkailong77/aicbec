<template>
  <div>
    <!-- 按钮触发抽屉显示 -->
    <span @click="openDrawer">
      <button class="button-blue">上传订单</button>
    </span>

    <!-- 抽屉遮罩层 -->
    <transition name="fade">
      <div v-if="drawerVisible" class="overlay" @click="closeDrawer"></div>
    </transition>

    <!-- 抽屉本身 -->
    <transition name="slide-down">
      <div v-if="drawerVisible" class="custom-drawer">
        <div class="drawer-content">
          <div class="drawer-header">
            <h3>上传订单</h3>
            <button @click="closeDrawer" class="close-btn">X</button>
          </div>
          <div class="drawer-body">
            <div>
              <h2 class="h3">物流信息</h2>
              <div class="sub-title-h2 p-b-20">填写完物流信息后才会显示商品信息</div>
              <OzonInput
                v-model="orderInfo.shipmentId"
                type="text"
                placeholder="货件编号"
                width="350px"
                class="info-item"
              />
              <OzonSelect
                placeholder="仓库"
                :options="warehouseOptions"
                :disabled="warehouseOptions.length==null || warehouseOptions.length<=0"
                v-model="orderInfo.warehouseId"
                @change="handleWarehouseChange"
                label-field="name"
                return-value-field="id"
                class="info-item"
              />
              <OzonSelect
                placeholder="配送方式"
                :options="deliveryMethodOptions"
                :disabled="deliveryMethodOptions.length==null || deliveryMethodOptions.length<=0"
                v-model="orderInfo.deliveryMethodId"
                label-field="name"
                return-value-field="id"
                class="info-item"
              />
            </div>

            <div class="product-content">
              <h2 class="h3">商品信息</h2>
              <div class="sub-title-h2">一个订单中只能包含一类商品</div>
              <el-table
                v-if="showTable"
                class="p-t-20"
                :data="displayedProductList"
                style="height: 300px"
                @selection-change="handleSelectionChange">
                <el-table-column prop="catalogNumber" label="货号/Ozon ID" width="150" />
                <el-table-column prop="name" label="商品名称" />
                <el-table-column prop="sellingPrice" label="价格" width="100" />
                <el-table-column prop="quantity" label="库存" width="100" />
                <el-table-column label="数量" width="100">
                  <template #default="{ row }">
                    <el-input
                      v-model="row.purchasedQuantity"
                      type="number"
                      @blur="onProductQuantityChange(row)"
                      size="small"
                      min="1"
                      max="10000"
                    />
                  </template>
                </el-table-column>
              </el-table>

              <div v-if="tempSelectedProduct?.purchasedQuantity > 0" class="product-table-container">
                <div class="product-detail-header">

                  <el-button
                    type="text"
                    @click="handleBack"
                    class="back-button font-bold"
                    :style="{color:'rgb(0,42,255)'}"
                  >
                    <i class="el-icon-arrow-left"></i>
                    返回<el-icon><RefreshLeft /></el-icon>
                  </el-button>
                </div>

                <el-descriptions
                  :column="1"
                  border
                  class="product-descriptions"
                >
                  <el-descriptions-item label="货号/Ozon ID">{{ tempSelectedProduct.id }}</el-descriptions-item>
                  <el-descriptions-item label="商品名称">{{ tempSelectedProduct.name }}</el-descriptions-item>
                  <el-descriptions-item label="数量">{{ tempSelectedProduct.purchasedQuantity }}</el-descriptions-item>
                  <el-descriptions-item label="价格">{{ tempSelectedProduct.sellingPrice }}</el-descriptions-item>
                  <el-descriptions-item label="总金额">{{ tempSelectedProduct.sellingPrice * tempSelectedProduct.purchasedQuantity }}</el-descriptions-item>
                </el-descriptions>
              </div>
            </div>

            <div class="modal-actions">
              <button @click="handleCancel" class="button-white" :style="{ padding: '12px 50px' ,fontSize:'18px' }">取消</button>
              <button @click="handleConfirm" class="button-blue" :style="{ padding: '12px 50px' ,fontSize:'18px'}">确定</button>
            </div>
          </div>
        </div>
      </div>
    </transition>
  </div>
</template>

<script setup lang="ts">
import { defineProps, ref } from 'vue';
import { OzonSelect, OzonInput } from "@/views/Ozon/components";
import { RefreshLeft } from "@element-plus/icons-vue";
import * as OzonApi from '@/api/ozon/warehouse'
import {ElNotification} from "element-plus";

// 定义类型接口
interface OrderInfo {
  shipmentId: string;
  warehouseId: number | null;
  deliveryMethodId: number | null;
  quantity: number;
  productDetailId: number | null;
  price: number;
}

interface Product {
  id: number;
  name: string;
  sellingPrice: number;
  quantity: number;
  catalogNumber: string;
  productDetailId: number;
  purchasedQuantity: number;
}

interface WarehouseOption {
  id: number;
  name: string;
}

interface DeliveryMethodOption {
  id: number;
  name: string;
}

const props = defineProps({
  warehouseOptions: {
    type: Array as () => WarehouseOption[],
    required: true,
  },

});

const deliveryMethodOptions = ref<DeliveryMethodOption[]>([]);

const orderInfo = ref<OrderInfo>({
  shipmentId: '',
  warehouseId: null,
  deliveryMethodId: null,
  quantity: 0,
  productDetailId: null,
  price: 0,
});

const drawerVisible = ref<boolean>(false);

const showTable = ref<boolean>(true);

const displayedProductList = ref<Product[]>([]);

const tempSelectedProduct = ref<Product>({
  id: null,
  name: '',
  sellingPrice: 0,
  quantity: 0,
  catalogNumber: '',
  productDetailId: null,
  purchasedQuantity: 0,
});

const openDrawer = async () => {
  drawerVisible.value = true;
};

const closeDrawer = () => {
  drawerVisible.value = false;
  orderInfo.value = {
    shipmentId: '',
    warehouseId: null,
    deliveryMethodId: null,
    quantity: 0,
    productDetailId: null,
    price: 0,
  };
  showTable.value = true;
  resetTempSelectedProduct();
  displayedProductList.value = [];
};

const resetTempSelectedProduct = () => {
  displayedProductList.value = displayedProductList.value.map((product) => {
    if (product.id === tempSelectedProduct.value.id) {
      return { ...product, purchasedQuantity: 0 };
    }
    return product;
  });

  tempSelectedProduct.value = {
    id: null,
    name: '',
    sellingPrice: 0,
    quantity: 0,
    catalogNumber: '',
    productDetailId: null,
    purchasedQuantity: 0,
  };
};

const onProductQuantityChange = (row: Product) => {
  if (row.purchasedQuantity > 0) {
    tempSelectedProduct.value = {
      id: row.id,
      name: row.name,
      sellingPrice: row.sellingPrice,
      quantity: row.quantity,
      catalogNumber: row.catalogNumber,
      productDetailId: row.productDetailId,
      purchasedQuantity: row.purchasedQuantity,
    };
    showTable.value = false;
  }
};

const handleBack = () => {
  showTable.value = true;
  resetTempSelectedProduct();
};

const handleCancel = () => {
  closeDrawer();
};

const handleWarehouseChange = async (warehouseId) => {
  displayedProductList.value = await OzonApi.getWarehouseStocks(warehouseId);
  deliveryMethodOptions.value = await OzonApi.getWarehouseDeliveryMethods(warehouseId);
  orderInfo.value.deliveryMethodId = null;
  resetTempSelectedProduct();
  showTable.value = true;
};

const validateForm = () => {
  if (!orderInfo.value.shipmentId) {
    return '请先填写货件编号。';
  }
  if (!orderInfo.value.warehouseId) {
    return '请先选择仓库。';
  }
  if (!orderInfo.value.deliveryMethodId) {
    return '请先选择配送方式。';
  }
  if (!tempSelectedProduct.value.purchasedQuantity || tempSelectedProduct.value.purchasedQuantity <= 0) {
    return '请填写有效的数量。';
  }
  if (!tempSelectedProduct.value.productDetailId) {
    return '请先选择商品。';
  }
  if (orderInfo.value.sellingPrice <= 0) {
    return '价格无效。';
  }
  return '';
};

const handleConfirm = async () => {
  // 验证表单
  const validationMessage = validateForm();
  if (validationMessage) {
    ElNotification({
      title: validationMessage,
      type: 'error',
    });
    return;
  }

  try {
    // 填充订单信息
    orderInfo.value.quantity = tempSelectedProduct.value.purchasedQuantity;
    orderInfo.value.productDetailId = tempSelectedProduct.value.productDetailId;
    orderInfo.value.price = tempSelectedProduct.value.sellingPrice * tempSelectedProduct.value.purchasedQuantity;
    orderInfo.value.matchId = 0;
    orderInfo.value.storeId = 1;

    // 调用 API 创建订单
    await OzonApi.createOrder(orderInfo.value);

    // 关闭抽屉并刷新页面
    closeDrawer();
    window.location.reload();

    // 显示成功通知
    ElNotification({
      title: '上传订单完成',
      type: 'success',
    });
  } catch (error) {
    // 错误处理
    console.error('订单提交失败:', error);
  }
};

</script>

<style scoped lang="scss">
@import url('@/views/Ozon/ozon.scss');

.button-blue {
  padding: 12px 26px;
}

.fade-enter-active, .fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from, .fade-leave-to {
  opacity: 0;
}

.overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  z-index: 999;
}

.custom-drawer {
  padding: 20px;
  position: fixed;
  top: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 55vw;
  height: auto;
  background-color: white;
  z-index: 1000;
  will-change: transform;
  border-radius: 0 0 24px 24px;
}

.custom-drawer .drawer-content {
  display: flex;
  flex-direction: column;
  height: 100%;
  padding: 20px;
  overflow: hidden;
}

.drawer-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.drawer-header h3 {
  margin: 0;
  font-size: 32px;
  font-weight: bold;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
}

.slide-down-enter-active, .slide-down-leave-active {
  transition: transform 0.3s ease-in-out;
}

.slide-down-enter-from, .slide-down-leave-to {
  transform: translateX(-50%) translateY(-100%);
}

.drawer-body {
  margin-top: 20px;
  font-size: 16px;
  color: #555;
}

.ozon-dropdown-button {
  min-width: 0;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.modal-actions button {
  margin-left: 10px;
}

.info-item {
  margin-bottom: 5px;
  height: 55px;
}

.back-button {
  margin-bottom: 5px;
  font-size: 14px;
  color: #606266;
  cursor: pointer;
}

.back-button:hover {
  color: #409eff;
}

.product-detail-header{
  display: flex;
  justify-content: right;
  align-content: center;
  width: 100%;
  height: auto;
}

.product-content{
  height: 350px;
}
</style>
