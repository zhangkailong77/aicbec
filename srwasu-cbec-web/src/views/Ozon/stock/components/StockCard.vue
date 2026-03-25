<template>
  <div class="custom-card">
    <div class="content">
      <h3 class="title">在我的仓库中</h3>
      <ElSkeleton v-if="isLoading" :rows="2" animated/>
      <div v-else>
        <OzonSelect
          v-if="productOwnersInfos"
          v-model="selectionValue"
          :options="productOwnersInfos"
          :is-show-float-label="false"
          placeholder="请选择"
          label-field="warehouseName"
          external-match-field="warehouseId"
          @change="handleChange"
          :is-return-option="true"
          :style="{ height: '50px', maxWidth:'100%'}"
        />
        <div class="input-row">
          <OzonInput
            v-model="inputValue"
            placeholder="可售数量"
            :style="{ height: '50px', flex: 1 }"
            type="number"
            :min="0"
          />
          <OzonInput
            v-model="orderValue"
            placeholder="预定"
            :style="{ height: '50px', flex: 1 }"
            :disabled="true"
            type="number"
            :min="0"
          />
        </div>

        <div class="button-container">
          <div
            class="save-button-wrapper"
            :class="{'disabled': lastSaveValue === inputValue }"
          >
          <span class="button-blue" @click.stop="handleSave" >
             保存
          </span>

          </div>
          <div @click="handleCancel" class="button-white">
            取消
          </div>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { OzonSelect, OzonInput } from "@/views/Ozon/components";
import {ElNotification} from "element-plus";
import * as OzonApi from '@/api/ozon/warehouse';

const props = defineProps({
  toggleDropdown: {
    type: Function,
    required: true,
  },
  product:{
    type: Object,
    required: true,
  },
  selectedWarehouse:{
    type: Object,
    required: true,
  },
  warehouseOptions:{
    type: Object,
    required: true,
  }
});
const productOwnersInfos = ref([]);
const isLoading = ref(false);

const selectionValue = ref({warehouseName:props.selectedWarehouse.name,warehouseId:props.selectedWarehouse.id});
console.log(props.warehouseOptions)
// 绑定输入框的值
const inputValue = ref(props.product.quantity || 0);
const lastSaveValue = ref(props.product.quantity || 0)
const orderValue = ref(0);
const loading = ref(false);

// 处理下拉框选择变化
const handleChange = (selectedOption: any) => {
  inputValue.value = selectedOption.quantity;
  lastSaveValue.value = selectedOption.quantity;
};

// 处理保存按钮点击
const handleSave = async () => {
  try {
    // 检查输入值是否发生变化
    if (lastSaveValue.value !== inputValue.value) {
      // 确保 productQuantity 为整数
      const productQuantity = parseInt(inputValue.value, 10);

      if (isNaN(productQuantity)) {
        throw new Error('输入的数量不是有效的整数');
      }

      // 构造参数对象
      const params = {
        warehouseId: selectionValue.value.warehouseId,
        productDetailId: props.product.productDetailId,
        stockQuantity: productQuantity,
        matchId: 0,
        storeId: 1,
      };

      // 开始加载
      loading.value = true;

      // 调用接口更新数据
      await OzonApi.updateStock(params);

      // 更新 lastSaveValue
      lastSaveValue.value = inputValue.value;

      window.location.reload();

      ElNotification({
        title: '更新商品库存完成',
        type: 'success',
      });

    } else {
      ElNotification({
        title: '库存数量未发生变化，无需更新',
        type: 'warning',
      });
    }
  } catch (error) {
    console.error('保存失败:', error);
  } finally {
    // 无论成功或失败，都停止加载
    loading.value = false;
  }
};

// 处理取消按钮点击
const handleCancel = () => {
  props.toggleDropdown();
};

// 获取指定商品库存数据
const fetchProductData = async () => {
  try {
    isLoading.value = true;

    const productDetailId = props.product.productDetailId;

    if (productDetailId) {
      // 获取库存数据
      const data = await OzonApi.getProductStocks(productDetailId);

      // 根据 productDetailId 和 warehouseOptions 进行合并
      const mergedData = props.warehouseOptions.map((warehouse: any) => {
        // 查找是否有对应仓库的库存数据
        const stock = data.find((stock: any) => stock.warehouseId === warehouse.id);

        // 如果找到对应的库存数据，合并库存信息
        if (stock) {
          return {
            ...stock,
            warehouseName: warehouse.name,
          };
        } else {
          // 如果没有找到库存数据，设置默认值
          return {
            warehouseName: warehouse.name,
            warehouseId: warehouse.id,
            quantity: 0,
          };
        }
      });

      productOwnersInfos.value = mergedData;
      console.log(mergedData);
    }
  } catch (error) {
    handleCancel();
    console.error('获取商品库存数据失败:', error);
  } finally {
    isLoading.value = false;
  }
};




// 组件挂载时获取初始数据
onMounted(async () => {
  await fetchProductData();
})

</script>

<style scoped>
.title{
  padding-bottom: 10px;
  margin: 0;
}

.custom-card {
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  border-radius: 8px;
}

.content{
  width: 300px;
  height: 220px;
  padding: 20px;
}

.input-row {
  display: flex;
  align-items: center;
  gap: 10px;
}

.button-container {
  display: flex;
  justify-content: space-between;
  margin-top: 20px;
  gap: 10px;
}

.button-blue,
.button-white {
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  font-weight: bold;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
  user-select: none;
  padding: 10px;
  flex: 1;
}

.button-blue {
  background-color: #007bff;
  color: #ffffff;
}


.button-blue:hover {
  background-color: #0056b3;
}

.button-blue:active {
  background-color: #004080;
  transform: scale(0.95);
}

.save-button-wrapper{
  flex: 1;
}

.save-button-wrapper.disabled{
  cursor: not-allowed;
  opacity: 0.5;
  .button-blue{
    pointer-events: none;
    background-color: #e6e9f0;
    color: #232323;
  }
}


.button-white {
  background-color: #e6e9f0;
  color: #007bff;
}

.button-white:hover {
  background-color: #c4c8d3;
}

.button-white:active {
  background-color: #a8acb8;
  transform: scale(0.95);
}
</style>
