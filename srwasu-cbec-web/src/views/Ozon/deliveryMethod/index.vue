<template>
  <div class="ozon-wrap">
    <div class="ozon-page-container">
      <div v-if="!isFinished">
        <OzonStepWizard :steps="steps" :save-callback="save" :header="header">
          <template #default="{ step }">
            <div class="forms-container">
              <!-- 配送方法 -->
              <div v-show="step.label === '配送方法'">
                <OzonDeliveryMethodForm
                   v-if="editWarehouse"
                  :is-edit-mode="isEditMode"
                  :editWarehouse="editWarehouse?.address"
                  class="form"
                  ref="deliveryMethodForm"
                />
              </div>
              <!-- 配送服务 -->
              <div v-show="step.label === '配送服务'">
                <OzonDeliveryServiceForm
                  v-if="editWarehouse"
                  v-model:modelValue="formData.providerTemplate"
                  :is-edit-mode="isEditMode"
                  class="form"
                  ref="deliveryServiceForm"
                  :on-select="onTemplateSelect"
                  :on-select-category="onCategorySelect"
                />
              </div>
              <!-- 发运点 -->
              <div v-if="step.label === '发运点'">
                <OzonDispatchPointForm
                  v-if="editWarehouse"
                  v-model:modelValue="formData.shippingInfo"
                  :is-edit-mode="isEditMode"
                  class="form"
                  ref="dispatchPointForm"
                />
              </div>
              <!-- 方式名称 -->
              <div v-if="step.label === '方式名称'">
                <OzonMethodNameForm
                  v-if="editWarehouse"
                  v-model:modelValue="formData.name"
                  :is-edit-mode="isEditMode"
                  class="form"
                  ref="methodNameForm"
                  :check-name-unique="checkNameUnique"
                  :editWarehouse="editWarehouse"
                  :providerTemplate="formData.providerTemplate"
                  :address="editWarehouse?.address"
                />
              </div>
            </div>
          </template>
        </OzonStepWizard>
      </div>
      <div v-else>
        <OzonViewDeliveryMethod
          :formData="formData"
          :is-edit-mode="isEditMode"
          :editWarehouse="editWarehouse"
          ref="methodNameForm"
        />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, computed } from 'vue'
import { useRoute } from 'vue-router'
import { OzonStepWizard } from '@/views/Ozon/components'
import {
  OzonViewDeliveryMethod,
  OzonDeliveryMethodForm,
  OzonDeliveryServiceForm,
  OzonDispatchPointForm,
  OzonMethodNameForm
} from '@/views/Ozon/deliveryMethod/components'
import * as OzonApi from '@/api/ozon/warehouse'
import {OzonDeliveryMethodVO, OzonWarehouseVO} from "@/api/ozon/warehouse"
import {ElNotification} from "element-plus";
import router from "@/router";

const route = useRoute()
const deliveryMethodForm = ref<InstanceType<typeof OzonDeliveryMethodForm> | null>(null)
const deliveryServiceForm = ref<InstanceType<typeof OzonDeliveryServiceForm> | null>(null)
const dispatchPointForm = ref<InstanceType<typeof OzonDispatchPointForm> | null>(null)
const methodNameForm = ref<InstanceType<typeof OzonMethodNameForm> | null>(null)
const errorMessages = ref<string[]>([])
const isFinished = ref(false)
const editWarehouseId = ref(Number(route.params.warehouseId) as number)
const editMethodId = ref(Number(route.params.methodId) as number | undefined)
const editWarehouse = ref<OzonWarehouseVO>()

// 检查名称是否重复的函数
const checkNameUnique = async (name: string): Promise<boolean> => {
  if (!editWarehouse.value) return false;
  if (editWarehouse.value.deliveryMethods?.some(

    (method) => method.name === name && method.id !== editMethodId.value
  )){
    return false
  }
  return await OzonApi.checkMethodNameUnique(name,editMethodId.value);
};

// 判断是编辑模式还是新建模式
const isEditMode = computed(() => route.name === 'MethodEdit')

// 根据模式设置标题
const header = computed(() => (isEditMode.value ? '配送方式编辑' : '配送方式添加'))

const formData = ref({
  id: null as number | null,
  name: '',
  selectedCategoryName: {},
  providerTemplate: {},
  deliveryServiceId: null,
  shippingInfo: {
    id: null as number | null,
    name: '',
    address: '',
    time: ''
  }
})

function onTemplateSelect(value) {
  formData.value.providerTemplate = value;
  formData.value.shippingInfo = {
    id: null as number | null,
    name: '',
    address: '',
    time: '',
  }
}

function onCategorySelect(value) {
  console.log(value)
  formData.value.selectedCategoryName = value.category_name;
}

const steps = ref([
  {
    label: '配送方法',
    nextStep: () => {
      return true;
    },
    content: '配送方法',
  },
  {
    label: '配送服务',
    nextStep: () => {
      if(isEditMode.value || formData.value.providerTemplate && Object.keys(formData.value.providerTemplate).length > 0){
        return true;
      }else {
        ElNotification({
          title: '请选择承运商服务',
          type: 'error',
        })
      }

    },
    content: '配送服务',
  },
  {
    label: '发运点',
    nextStep: async () => {
      if (dispatchPointForm.value) {
        try {
          await dispatchPointForm.value.validate();
          return true;
        } catch (error) {
          ElNotification({
            title: error.message,
            type: 'error',
          })
          return false;
        }
      }
      return false;
    },
    content: '发运点',
  },
  {
    label: '方式名称',
    nextStep: async () => {
      if (methodNameForm.value) {
        try {
          await methodNameForm.value.validate();
          return true;
        } catch (error) {
          ElNotification({
            title: error.message,
            type: 'error',
          })
          return false;
        }
      }
      return false;
    },
    content: '方式名称',
  },
]);

onMounted(async () => {

  if (isNaN(editWarehouseId.value) || editWarehouseId.value<0){
    await handleNotFound('未找到匹配的仓库数据');
    return;
  }
  editWarehouse.value = await OzonApi.getWarehouseById(editWarehouseId.value);

  if(!editWarehouse.value){
    await handleNotFound('未找到匹配的仓库数据');
    return;
  }

  if (isEditMode.value ) {
    if(!isNaN(editMethodId.value) && editMethodId.value>0){
      const method = editWarehouse.value.deliveryMethods?.find(m => m.id === editMethodId.value && m.status === 'active');
      if (method) {
        formData.value = {
          id: method.id,
          name: method.name,
          providerTemplate: { template_id: method.deliveryServiceId },
          deliveryServiceId: method.deliveryServiceId,
          shippingInfo: {
            id: method.shippingPointId,
            name: method.shippingPointName,
            address: method.shippingPointAddress,
            time: method.shippingTime
          }
        }
      }else {
        await handleNotFound();
      }
    }else {
      await handleNotFound();
    }

  }
})

async function handleNotFound(message) {
  await router.push('/404');
  ElNotification({
    title: message || '未找到匹配的方式数据',
    type: 'error',
  });
}

async function save() {
  errorMessages.value = [];
  try {
    if (dispatchPointForm.value) {
      await dispatchPointForm.value.validate();
    }
    if (methodNameForm.value) {
      await methodNameForm.value.validate();
    }

    // 转换 formData 为 OzonDeliveryMethodVO
    const deliveryMethodData: OzonDeliveryMethodVO = {
      warehouseId: editWarehouseId.value,
      name: formData.value.name,
      status: 'active',
      deliveryServiceId: formData.value.providerTemplate.template_id || 0,
      deliveryServiceProvider: formData.value.providerTemplate.provider_name,
      shippingPointId: formData.value.shippingInfo.id,
      shippingPointName: formData.value.shippingInfo.name,
      shippingPointAddress: formData.value.shippingInfo.address,
      shippingTime: formData.value.shippingInfo.time,
      categoryName: formData.value.selectedCategoryName,
    };

    if (isEditMode.value) {
      // 编辑模式，调用更新 API
      await OzonApi.updateDeliveryMethod(editMethodId.value, deliveryMethodData);
    } else {
      // 新建模式，调用创建 API
      await OzonApi.createDeliveryMethod(deliveryMethodData);
    }

    isFinished.value = true;
    ElNotification({
      title: '成功',
      message: isEditMode.value ? '编辑配送方式已保存' : '添加配送方式已完成',
      type: 'success',
    })
  } catch (error) {
    console.error(error.message);
    ElNotification({
      title: isEditMode.value ? '编辑配送方式失败' : '添加配送方式失败',
      type: 'error',
    })
  }
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.forms-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
  width: 100%;
}

.form {
  min-width: 100%;
}


</style>
