<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-03 12:02:05
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName">
      <span class="EngRight"><span>*</span>商品零售价：</span>
      
      <el-input v-model="from.retailPriceRef" placeholder="" type="number" style="width: 320px" :controls="false">
              <template #append>
                <span>$</span>
              </template>
            </el-input>
      <span class="tips">买家商品详情页看到的实际价格</span>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>库存：</span>
      <el-input-number v-model="from.inventoryRef" @update:model-value="updateStock" style="width: 320px" :controls="false" readonly />
      <span class="tips">根据规格数量累计</span>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>发货期：</span>
      <el-input-number v-model="from.deliveryDateRef" style="width: 320px" :controls="false" />
      <!-- <span class="tips">买家付款后卖家备货的时间（1~30之间）</span> -->
      <span class="tips">天（只需填写数字）</span>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

defineOptions({ name: 'ProductAddOneSubTwo' })
import { defineProps } from 'vue';
const props = defineProps({
  totalStock: {
    type: Number,
    default: 0
  }
});
const from:any = ref({
  retailPriceRef: null,
  inventoryRef: props.totalStock,
  deliveryDateRef: null
})


const emit = defineEmits(['update:totalStock']);

const updateStock = (value) => {
  emit('update:totalStock', value);
  
};
// 监听 totalStock 的变化并更新 inventoryRef
watch(() => props.totalStock, (newStock) => {
  from.value.inventoryRef = newStock;
  console.log('Synchronized inventoryRef with totalStock:', from.value.inventoryRef);
});
const verifyForm = () => {
  if (!from.value.retailPriceRef) {
    ElNotification({
      message: '商品零售价不能为空',
      type: 'warning'
    })
    return false
  }

  if (!from.value.inventoryRef) {
    ElNotification({
      message: '库存不能为空',
      type: 'warning'
    })
    return false
  }

  if (!from.value.deliveryDateRef) {
    ElNotification({
      message: '发货期不能为空',
      type: 'warning'
    })
    return false
  }
  return true
}
defineExpose({
  verifyForm,
  from
})
</script>

<style scoped lang="less">
.pro-content {
  padding: 20px;
  .EngName {
    display: flex;
    align-items: center;
    margin-bottom: 20px;
    font-size: 13px;
    .EngRight {
      font-size: 13px;
      width: 150px;
      min-width: 150px;
      text-align: right;
      > span {
        color: red;
      }
    }
    .tips {
      color: #000;
      opacity: 0.7;
      font-size: 12px;
      margin-left: 10px;
    }
    .msDescribe {
      width: 60%;
      padding-left: 10px;
      font-size: 12px;
    }
  }
}

:deep(.el-input-number .el-input__inner) {
  text-align: left;
}

.mg-l-20 {
  margin-left: 20px;
}
</style>
