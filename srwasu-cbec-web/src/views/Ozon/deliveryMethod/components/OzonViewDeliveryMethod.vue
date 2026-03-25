<template>
  <div class="header-row">
    <div class="header-title">
      <h2 class="font-bold m-b-5 font-30">{{ props.formData.name }}</h2>
    </div>
    <div class="header-buttons">
      <span
        class="button-blue"
        :class="{ 'button-completed': props.isEditMode }"
        :style="{ padding: '12px 56px' }"
        @click="handleFinishedButtonClick"
      >
        已完成
      </span>
    </div>
  </div>
  <div v-if="!props.isEditMode " class="sub-title-h2 p-b-20">
    配送方式已添加。它将很快可以使用，请稍等10分钟
  </div>
  <div class="info-container">
    <div class="main-info">
      <div class="info-block">
        <div class="info-title-wrapper">
          <h3 class="info-title">配送方式</h3>
        </div>
        <div class="info-item">
          <span class="label">配送方式</span>
          <span class="value">
            {{ props.formData.providerTemplate.provider_name }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">费率</span>
          <span class="value">
            {{ props.formData.providerTemplate.template_name }}
          </span>
        </div>
      </div>

      <div class="info-block">
        <div class="info-title-wrapper">
          <h3 class="info-title">发运点</h3>
        </div>
        <div class="info-item">
          <span class="label">地址</span>
          <span class="value">
            {{ props.formData.shippingInfo.address }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">订单转交时间</span>
          <span class="value">
            {{ props.formData.shippingInfo.time }}
          </span>
        </div>
      </div>

    </div>

    <div class="tips-content">
      <div class="tip-card-warn text-15 m-t-20" v-if="editWarehouse?.isError">
        <p>方法添加后，我们将再次检查带有错误的商品一如果服务正在运输这些商品，那么我们将很快更新其状态</p>
      </div>
      <div class="tip-card-info text-15 m-t-20">
        <p>我们根据Ozon收费标准计算您的商品配送给买家的价格。</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { defineProps } from "vue";
import router from "@/router";

const props = defineProps({
  formData: {
    type: Object,
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
  editWarehouse:{
    type: Object,
    required: true
  }
});

const handleFinishedButtonClick = () => {
  router.push('/ozonLogistics/warehouse');
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
  padding-top: 30px;
}

.header-title {
  flex: 1;
  min-width: 0;
}

.header-title h2 {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  margin: 0;
}

.header-buttons {
  flex-shrink: 0;
}

h2 {
  letter-spacing: 1px;
}

.sub-title-h2 {
  letter-spacing: 0.5px;
}

.info-container {
  padding-top: 20px;
  display: flex;
  justify-content: space-between;
}

.main-info {
  width: 800px;
}

.info-block {
  margin-bottom: 24px;
}

.info-block:last-child {
  margin-bottom: 0;
}

.info-title-wrapper {
  height: 80px;
  display: flex;
  align-items: center;
}

.info-title {
  letter-spacing: 0.5px;
  margin: 0;
  line-height: 0;
}

.info-item {
  display: flex;
  align-items: center;
  margin-bottom: 24px;
}

.info-item:last-child {
  margin-bottom: 0;
}

.info-item .label {
  width: 208px;
  letter-spacing: 0.4px;
}

.info-item .value {
  flex: 1;
  letter-spacing: 0.4px;
  margin-left: 24px;
}

</style>
