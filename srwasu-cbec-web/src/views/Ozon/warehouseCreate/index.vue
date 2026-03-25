<template>
  <div class="ozon-wrap">
    <div class="ozon-page-container">
      <div v-if="!isFinished">
        <OzonStepWizard :steps="steps" :save-callback="save" :header="header">
          <template #default="{ step }">
            <div class="forms-container">
              <div v-if="step.label === '仓库信息'">
                <OzonWarehouseInfoForm
                  :warehouses="warehouses"
                  :is-edit-mode="isEditMode"
                  :edit-warehouse-id="editWarehouseId"
                  :edit
                  v-model:modelValue="formData.warehouseInfo"
                  class="form"
                  ref="warehouseInfoForm"
                />
              </div>
              <div v-show="step.label === '仓库参数'">
                <OzonWarehouseParamsForm
                  v-model:modelValue="formData.warehouseParams"
                  :is-edit-mode="isEditMode"
                  class="form"
                  ref="warehouseParamsForm"
                />
              </div>
              <div v-if="step.label === '退货设置'">
                <OzonWarehouseReturnSettingsForm
                  v-model:modelValue="formData.returnSettings"
                  :warehouse-info="formData.warehouseInfo"
                  :warehouses="warehouses"
                  :is-edit-mode="isEditMode"
                  :edit-warehouse-id="editWarehouseId"
                  class="form"
                  ref="returnSettingsForm"
                 />
              </div>
            </div>
          </template>
        </OzonStepWizard>
      </div>
      <div v-else>
        <OzonViewWarehouseInfo :formData="formData" :is-edit-mode="isEditMode" :warehouseId="createWarehouseId"/>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, computed } from 'vue'
import { useRoute } from 'vue-router'
import { OzonStepWizard } from '@/views/Ozon/components'
import {
  OzonViewWarehouseInfo,
  OzonWarehouseInfoForm,
  OzonWarehouseParamsForm,
  OzonWarehouseReturnSettingsForm
} from '@/views/Ozon/warehouseCreate/components'
import * as OzonApi from '@/api/ozon/warehouse'
import {OzonWarehouseVO} from "@/api/ozon/warehouse";
import {ElNotification} from "element-plus";
import router from "@/router";
import {isNaN} from "lodash-es";

const route = useRoute()
const warehouseInfoForm = ref<InstanceType<typeof OzonWarehouseInfoForm> | null>(null)
const warehouseParamsForm = ref<InstanceType<typeof OzonWarehouseParamsForm> | null>(null)
const returnSettingsForm = ref<InstanceType<typeof OzonWarehouseReturnSettingsForm> | null>(null)
const errorMessages = ref<string[]>([])
const isFinished = ref(false)
const editWarehouseId = ref(Number(route.params.id) as number | undefined)
const createWarehouseId = ref(undefined)
const warehouses = ref<any[]>([])

const isEditMode = computed(() => route.name === 'WarehouseEdit')
const header = computed(() => (isEditMode.value ? '仓库编辑' : '新仓库创建'))

const formData = ref({
  warehouseInfo: {
    name: '',
    status:'',
    phoneCountryCode: '+86',
    phone: '',
    address: {
      country: '中国',
      city: '',
      street: '',
      zipcode: '',
      floor: '',
      building: '',
      apartment: ''
    }
  },
  warehouseParams: {
    preparationTime: 0,
    workDays: []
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
  },
})
const steps = ref([
  {
    label: '仓库信息',
    nextStep: () => validateForm(warehouseInfoForm),
    content: '仓库信息内容'
  },
  {
    label: '仓库参数',
    nextStep: () => validateForm(warehouseParamsForm),
    content: '仓库参数内容'
  },
  {
    label: '退货设置',
    nextStep: () => validateForm(returnSettingsForm),
    content: '退货设置内容'
  }
])

const getWarehouses = async () => {
  try {
    return await OzonApi.getWarehouses()
  } catch (error) {
    console.error('服务器异常')
    return []
  }
}

const loadWarehouseData = (warehouse: any) => {
  const { phone, returnPhone, address, returnAddress, ...rest } = warehouse
  // TODO 获取公司名称，如果returnAddressee与公司名称一致，那么isSameCompany为True
  formData.value = {
    warehouseInfo: {
      name: warehouse.name,
      status: warehouse.status,
      phoneCountryCode: '+86',
      phone: phone,
      address: {
        country: address.country,
        city: address.city,
        street: address.street,
        zipcode: address.zipcode,
        floor: address.floor,
        building: address.building,
        apartment: address.apartment
      }
    },
    warehouseParams: {
      preparationTime: warehouse.preparationTime,
      workDays: warehouse.workDays
    },
    returnSettings: {
      returnHandling: warehouse.returnHandling,
      returnLogistics: warehouse.returnLogistics,
      address: {
        country: returnAddress.country,
        city: returnAddress.city,
        street: returnAddress.street,
        zipcode: returnAddress.zipcode,
        floor: returnAddress.floor,
        building: returnAddress.building,
        apartment: returnAddress.apartment
      },
      returnPhoneCountryCode: '+86',
      returnPhone: returnPhone,
      returnAddressee: warehouse.returnAddressee,
      warehouseId: editWarehouseId.value || 'default',
      isSamePhone: !isEditMode.value,
      isSameAddress: !isEditMode.value,
      isSameCompany: false,
    },

  }
}

onMounted(async () => {
  // 获取所有仓库信息
  warehouses.value = await getWarehouses();

  editWarehouseId.value = Number(route.params.id);

  // 检查是否为编辑模式
  if (isEditMode.value) {
    if (isNaN(editWarehouseId.value) || editWarehouseId.value <= 0) {
      await handleNotFound();
      return;
    }

    const warehouse = warehouses.value.find((w) => w.id === editWarehouseId.value);

    if (!warehouse) {
      await handleNotFound();
      return;
    }

    loadWarehouseData(warehouse);
  }
});

async function handleNotFound() {
  await router.push('/404');
  ElNotification({
    title: '未找到匹配的仓库数据',
    type: 'error',
  });
}


async function validateForm(formRef) {
  errorMessages.value = []
  try {
    if (formRef.value) {
      return await formRef.value.validate()
    }
    return false
  } catch (error) {
    errorMessages.value.push(error.message)
    ElNotification({
      title: error.message,
      type: 'error',
    })
    return false
  }
}

async function save() {
  errorMessages.value = [];

  // 验证所有表单
  await Promise.all([
    warehouseInfoForm.value?.validate(),
    warehouseParamsForm.value?.validate(),
    returnSettingsForm.value?.validate(),
  ]);

  try {
    if (isEditMode.value) {
      // 编辑模式，调用更新 API
      const warehouseData: OzonWarehouseVO = {
        name: formData.value.warehouseInfo.name,
        phone: formData.value.warehouseInfo.phone,
        address: formData.value.warehouseInfo.address,
        preparationTime: formData.value.warehouseParams.preparationTime,
        workDays: formData.value.warehouseParams.workDays,
        returnHandling: formData.value.returnSettings.returnHandling,
        returnLogistics: formData.value.returnSettings.returnLogistics,
        returnAddress: formData.value.returnSettings.address,
        returnPhone: formData.value.returnSettings.returnPhone,
        returnAddressee: formData.value.returnSettings.returnAddressee,
      };
      await OzonApi.updateWarehouse(editWarehouseId.value, warehouseData);
    } else {
      // 新建模式，调用创建 API
      const warehouseData: OzonWarehouseVO = {
        name: formData.value.warehouseInfo.name,
        phone: formData.value.warehouseInfo.phone,
        address: formData.value.warehouseInfo.address,
        preparationTime: formData.value.warehouseParams.preparationTime,
        workDays: formData.value.warehouseParams.workDays,
        returnHandling: formData.value.returnSettings.returnHandling,
        returnLogistics: formData.value.returnSettings.returnLogistics,
        returnAddress: formData.value.returnSettings.address,
        returnPhone: formData.value.returnSettings.returnPhone,
        returnAddressee: formData.value.returnSettings.returnAddressee,
        isSamePhone: formData.value.returnSettings.isSamePhone,
        isSameAddress: formData.value.returnSettings.isSameAddress,
        isSameCompany: formData.value.returnSettings.isSameCompany,
      };
      createWarehouseId.value = await OzonApi.createWarehouse(warehouseData);
    }

    isFinished.value = true;
    ElNotification({
      title: '成功',
      message: isEditMode.value ? '仓库编辑已保存' : '仓库创建已完成',
      type: 'success',
    })
  } catch (error) {
    console.error(error);
    ElNotification({
      title: isEditMode.value ? '仓库编辑失败' : '仓库创建失败',
      type: 'error',
    })
  }
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.form-container {
  display: flex;
  gap: 80px;
  min-width: 100%;
}

.form-container > :first-child {
  flex: 7;
}

.form-container > :last-child {
  flex: 3;
}
</style>
