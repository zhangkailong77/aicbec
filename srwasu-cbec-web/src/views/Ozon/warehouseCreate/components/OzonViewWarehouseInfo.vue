<template>
  <div class="header-row">
    <div class="header-title">
      <h2 class="font-bold m-b-5 font-30">{{ props.formData.warehouseInfo.name }}</h2>
      <div v-if="!props.isEditMode " class="sub-title-h2 p-b-20">
        仓库已创建。要开始销售，请添加配送方式
      </div>
    </div>
    <div class="header-buttons">
      <span
        class="button-white"
        :style="{ padding: '12px 16px' }"
        @click="handleEditButtonClick"
      >
        编辑仓库
      </span>
      <span
        class="button-blue"
        :class="{ 'button-completed': props.isEditMode }"
        :style="{ padding: '12px 56px' }"
        @click="handleFinishedButtonClick"
      >
        {{ props.isEditMode ? '已完成' : '添加配送方式' }}
      </span>
    </div>
  </div>

  <div class="info-container">
    <div class="main-info">
      <div class="info-block">
        <div class="info-title-wrapper">
          <h3 class="info-title">仓库信息</h3>
        </div>
        <div class="info-item">
          <span class="label">电话号码</span>
          <span class="value">
            {{ props.formData.warehouseInfo.phoneCountryCode }} {{ props.formData.warehouseInfo.phone }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">仓库地址</span>
          <span class="value">
            {{ props.formData.warehouseInfo.address.country }},
            {{ props.formData.warehouseInfo.address.city }},
            {{ props.formData.warehouseInfo.address.street }},
            Floor {{ props.formData.warehouseInfo.address.floor }},
            Building {{ props.formData.warehouseInfo.address.building }}
          </span>
        </div>
      </div>

      <div class="info-block">
        <div class="info-title-wrapper">
          <h3 class="info-title">仓库参数</h3>
        </div>
        <div class="info-item">
          <span class="label">备货时间</span>
          <span class="value">
            {{ props.formData.warehouseParams.preparationTime }} 天
          </span>
        </div>
        <div class="info-item">
          <span class="label">节假日和非工作日</span>
          <span class="value">
            {{ formattedWorkDays }}
          </span>
        </div>
      </div>

      <div class="info-block">
        <div class="info-title-wrapper">
          <h3 class="info-title">退货设置</h3>
        </div>
        <div class="info-item">
          <span class="label">退货仓库地址</span>
          <span class="value">
            {{ props.formData.returnSettings.address.country }},
            {{ props.formData.returnSettings.address.city }},
            {{ props.formData.returnSettings.address.street }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">退货仓库电话</span>
          <span class="value">
            {{ props.formData.returnSettings.returnPhoneCountryCode }} {{ props.formData.returnSettings.returnPhone }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">收件人</span>
          <span class="value">
            {{ props.formData.returnSettings.returnAddressee }}
          </span>
        </div>
        <div class="info-item">
          <span class="label">退货至 Ozon 取货点</span>
          <span class="value">
            {{
              props.formData.returnSettings.returnHandling === 'destroy'
                ? '销毁商品，不发回'
                : '通过'+props.formData.returnSettings.returnLogistics+'发回'
            }}
          </span>
        </div>
      </div>
    </div>

    <div class="tips-content"></div>
  </div>
</template>

<script setup>
import { defineProps } from "vue";
import router from "@/router";

const props = defineProps({
  formData: {
    type: Object,
    required: true,
    default: () => ({
      warehouseInfo: {
        name: '默认仓库',
        status:'',
        phoneCountryCode: '+86',
        phone: '13800138000',
        address: {
          country: 'China',
          city: 'beijing',
          street: '朝阳区',
          zipcode: '100000',
          floor: 1,
          building: 101,
          apartment: ''
        }
      },
      warehouseParams: {
        preparationTime: 1,
        workDays: [
          { month: 'Jan', date: '28' },
          { month: 'Jan', date: '29' }
        ]
      },
      returnSettings: {
        returnHandling: 'destroy',
        returnLogistics: '',
        address: {
          country: '',
          city: '',
          street: '',
          zipcode: '',
          floor: '',
          building: '',
          apartment: ''
        },
        returnPhoneCountryCode: '+86',
        returnPhone: '',
        returnAddressee: '',
        warehouseId: 'default',
        isSamePhone: true,
        isSameAddress: true,
        isSameCompany: false,
      }
    })
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
  warehouseId:{
    type:Number,
  },
});

const formattedWorkDays = computed(() => {
  return props.formData.warehouseParams.workDays
    .map(day => `${day.date} ${day.month}`)
    .join(', ');
});

const handleEditButtonClick = () => {
  if (props.isEditMode){
    window.location.reload();
  }else {
    router.push(`/ozonLogistics/warehouse/${props.warehouseId}/edit`);
  }

}

const handleFinishedButtonClick = () => {
  if (props.isEditMode){
    router.push('/ozonLogistics/warehouse');
  }else {
    router.push(`/ozonLogistics/warehouse/${props.warehouseId}/method/create`);
  }
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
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
  display: flex;
  gap: 8px;
}

h2 {
  letter-spacing: 1px;
}

.sub-title-h2 {
  letter-spacing: 0.5px;
}

.info-container {
  display: flex;
  justify-content: space-between;
  padding-top: 20px;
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

.button-white, .button-blue {
  letter-spacing: 0.5px;
}
</style>
