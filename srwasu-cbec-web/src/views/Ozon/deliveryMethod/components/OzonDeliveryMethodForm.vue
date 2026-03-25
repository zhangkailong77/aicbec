<template>
  <div>
    <div v-if="isEditMode" class="address-container p-b-20">
      <div  class="tip-card-warn" :style="{ width: '100%', padding: '10px 0 ' }">
        <p class="m-l-10 text-15">您无法在此步骤中更改设置。对于其他更改，请转到另一个步骤</p>
      </div>

      <h3>您愿意在哪个地区发运</h3>
      <div class="row-average" :style="{ width: '65%' }">
        <OzonSelect
          :disabled="true"
          v-model="localData.country"
          placeholder="国家"
          :style="{ width: '100%' }"
          :options="[localData.country]"
        />

        <OzonSelect
          v-model="localData.city"
          :disabled="true"
          :allowCustomValue="true"
          placeholder="城市"
          :style="{ width: '100%' }"
          :options="[localData.city]"
        />
      </div>
    </div>

    <div class="header">
      <h3>谁来配送订单</h3>
      <a class="more-info-link" href="#"> 了解有关配送方法的详细信息 </a>
    </div>
    <div class="ozon-delivery-method-form">
      <div class="table-container">
        <div class="table-head">
          <div class="table-row">
            <div class="column column-name">名称</div>
            <div class="column column-carrier">承运商</div>
            <div class="column column-contract">合同</div>
            <div class="column column-file-flow">文件流转</div>
            <div class="column column-settlement">结算</div>
          </div>
        </div>

        <div class="table-body interact-card" :class="{ active: true }">
          <div class="table-row">
            <div class="column column-name">
              <div class="title-line">
                <span class="partner-name">Ozon合作伙伴</span>
                <span class="suggest-tag">我们建议</span>
              </div>
              <div class="desc"> 您与Ozon签订合同，而我们将追踪包裹并更新状态 </div>
            </div>
            <div class="column column-carrier">
              ZTO Economy Premium Big, 7D Standard Premium Small, 7D Standard Big, 7D Economy Small,
              7D Standard Small, GUOO Standard Premium Big 以及其他
            </div>
            <div class="column column-contract"> 通过Ozon </div>
            <div class="column column-file-flow"> 仅通过Ozon </div>
            <div class="column column-settlement"> 仅通过Ozon </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { OzonSelect } from '@/views/Ozon/components';
import { defineProps, ref } from 'vue';

// 定义 props
const props = defineProps({
  editWarehouse: {
    type: Object,
    default: () => ({ country: '', city: '' }),
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
});

const localData = ref({ ...props.editWarehouse });
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.ozon-delivery-method-form {
  font-family: Arial, sans-serif;
  color: #333;

  box-sizing: border-box;
  background-color: transparent;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.more-info-link {
  font-size: 14px;
  text-decoration: none;
  color: #1677ff;
}

.table-container {
  overflow: hidden;
  border-radius: 4px;
}

.table-head {
  background-color: transparent;
  font-weight: bold;
  padding: 0 20px;
  margin-bottom: 10px;
}

.table-row {
  display: grid;
  grid-template-columns: 328px 232px 170px 170px 170px;
  gap: 16px;
  align-items: stretch;
  padding: 10px;
}

.column {
  box-sizing: border-box;
  font-size: 15px;
}

.column-name .title-line {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}
.partner-name {
  font-size: 14px;
  font-weight: 600;
  margin-right: 8px;
}
.suggest-tag {
  font-size: 12px;
  color: #0a6f46;
  background: #d2f4e8;
  padding: 2px 6px;
  border-radius: 3px;
}
.desc {
  color: #666;
  line-height: 1.4;
  margin: 0;
}

.interact-card {
  height: auto;
  overflow-y: auto;
  border-radius: 12px;
  padding: 2px;
}
</style>
