<template>
  <div class="form-container">
    <el-form
      class="main-content"
      :rules="rules"
      :model="formData"
      ref="returningSettingsForm"
      label-width="0px"
    >
      <div class="returnHandling-content">
        <h2 class="m-b-5">退货至Ozon取货点</h2>
        <span class="sub-title-h2">买家将退货交给Ozon取货点，我们将其交给物流合作伙伴</span>

        <div class="interact-card-container p-v-20">
          <div
            class="interact-card"
            @click="selectedOption = 'destroy'"
            :class="{ 'active': selectedOption === 'destroy' }"
          >
            <div class="p-b-10" style="display: flex; align-items: center;">
              <span class="font-18 font-bold">销毁</span>
              <span class="free-tag">免费</span>
            </div>
            <span class="text">我们当场销毁商品——您将节省逆向物流费用</span>
          </div>
          <div
            class="interact-card"
            @click="selectedOption = 'return'"
            :class="{ 'active': selectedOption === 'return' }"
          >
            <div class="p-b-5"><span class="font-18 font-bold m-b-5">将其发回</span></div>
            <span class="text">Ozon合作伙伴将从取货点取货并将其运送到您的仓库</span>
          </div>
        </div>

        <el-form-item class="p-b-20" prop="returnLogistics" v-if="formData.returnHandling === 'return'">
          <OzonSelect
            id="returnLogistics"
            v-model="formData.returnLogistics"
            placeholder="请选择物流合作伙伴"
            width="100%"
            :options="returnLogisticsOptions"
          />
        </el-form-item>
      </div>

      <div class="return-content">
        <div>
          <h2 class="m-b-5">与买家协议退货</h2>
          <span class="sub-title-h2">买家会将商品发送至您的仓库，通过邮局或者第三方配送服务</span>
          <el-alert
            class="tip-card-info m-t-20"
            :closable="true"
            :style="{width:'100%'}"
          >
            <span class="text-16 p-v-20">当您批准退货申请时，我们将向买家展示下方带有地址和电话的说明</span>
          </el-alert>
        </div>

        <div>
          <h3 class="p-v-20">退货仓库地址</h3>
          <el-switch
            :model-value="formData.isSameAddress"
            @change="(value) => handleSwitchChange('isSameAddress', value)"
            :inline-prompt="false"
            :active-text="'与您的仓库地址一致'"
            class="p-b-20 user-select-none"
          />
          <el-form-item prop="warehouseName" v-if="formData.isSameAddress">
            <OzonSelect
              v-model="formData.warehouseId"
              placeholder="仓库名称"
              :label-field="'name'"
              :return-value-field="'id'"
              :options="warehouseOptions"
              @change="handleSelectChanged"
              :external-match-field="'id'"
            >
              <template #option="{ option }">
                <div style="display: flex; flex-direction: column; gap: 4px; padding: 4px 0;">
                  <span style="font-weight: bold; font-size: 14px; line-height: 16px;">{{ option?.name }}</span>
                  <span style="font-size: 12px; color: #666; line-height: 14px;">{{ formatAddress(option?.address) }}</span>
                </div>
              </template>
            </OzonSelect>
          </el-form-item>

          <div v-else>
            <AddressForm
              v-model:formData="formData.address"
              :has-apartment="true"
              ref="addressForm"
            />
          </div>
        </div>

        <div>
          <h3 class="p-v-20">用于接收退货的仓库的联系电话</h3>
          <el-switch
            :model-value="formData.isSamePhone"
            @change="(value) => handleSwitchChange('isSamePhone', value)"
            :inline-prompt="false"
            :active-text="'与仓库电话号码相符'"
            class="p-b-20 user-select-none"
          />
          <div class="phone-row">
            <el-form-item prop="returnPhoneCountryCode">
              <OzonSelect
                v-model="formData.returnPhoneCountryCode"
                width="110px"
                :options="options"
                :is-show-float-label="false"
                :style="{ fontSize: '15px', borderBottomRightRadius:'0',borderTopRightRadius:'0'}"
              />
            </el-form-item>

            <el-form-item prop="returnPhone">
              <OzonInput
                v-model="formData.returnPhone"
                type="text"
                placeholder="仓库电话"
                width="150px"
                :style="{ fontSize: '15px', borderBottomLeftRadius:'0',borderTopLeftRadius:'0'}"
                @input="handleReturnPhoneInput"
              />
            </el-form-item>
          </div>
        </div>

        <div>
          <h3 class="m-b-5 p-t-20">退货收件人</h3>
          <div class="sub-title-h3 p-b-20">公司名称或收件人姓名</div>
          <el-switch
            :model-value="formData.isSameCompany"
            @change="(value) => handleSwitchChange('isSameCompany', value)"
            :inline-prompt="false"
            :active-text="'与公司名称一致'"
            class="p-b-20 user-select-none"
          />
          <el-form-item prop="returnAddressee">
            <OzonInput
              v-model="formData.returnAddressee"
              placeholder="收件人"
              width="100%"
              @input="handleReturnAddresseeInput"
            />
          </el-form-item>
        </div>
      </div>
    </el-form>

    <div class="tips-content">
      <div class="tip-card-info font-12 font-bold m-b-5">
        <h2>Ozon取货点退货处理</h2>
        <ul class="p-l-20">
          <li class="sub-title-h2 font-normal m-b-5">
            请选择合作伙伴物流来接收退货——为此请在其网站上注册
          </li>
          <li class="sub-title-h2 font-normal">
            或者选择来自Ozon的销毁服务来节省逆向物流费用——我们将当场销毁商品
          </li>
        </ul>
        <p class="sub-title-h2 color-deep-blue">有关退货的更多信息</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import {defineProps, defineExpose, ref, watch, reactive, onMounted} from 'vue';
import { ElForm } from 'element-plus';
import {OzonInput,OzonSelect} from "@/views/Ozon/components";
import AddressForm from "@/views/Ozon/warehouseCreate/components/AddressForm.vue";
import {OzonAddressVO} from "@/api/ozon/warehouse";
import {object} from "vue-types";

const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
  warehouseInfo: {
    type: Object,
    default: () => ({
      name: '',
      phoneCountryCode: '',
      phone: '',
      address: {
        country: '',
        city: '',
        street: '',
        zipcode: '',
        floor: '',
        building: '',
        apartment: ''
      }
    })
  },
  warehouses:{
    type: Object,
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
  editWarehouseId:{
    type: object,
    required: false,
  },
});

const emit = defineEmits(['update:modelValue']);

const formData = reactive({ ...props.modelValue });

// 监听 props.modelValue 的变化，更新本地数据
watch(
  () => props.modelValue,
  (newValue) => {
    Object.assign(formData, newValue);
  },
  { deep: true, immediate: true }
);

// 监听 formData 的变化，触发 update:modelValue 事件
watch(
  formData,
  (newValue) => {
    emit('update:modelValue', newValue);
  },
  { deep: true }
);

const warehouseOptions = computed(() => getWarehouseChoices());

const getWarehouseChoices = () => {
  try {
    const filteredData = props.warehouses.filter((item) => item.id !== 'default');

    if (props.isEditMode) {
      const editWarehouseIndex = filteredData.findIndex(
        (item) => item.id === props.editWarehouseId
      );

      if (editWarehouseIndex !== -1) {
        const editWarehouse = filteredData.splice(editWarehouseIndex, 1)[0];
        filteredData.unshift(editWarehouse);
      }

      return filteredData;
    } else {
      const defaultOption = props.warehouseInfo;
      if (defaultOption) {
        defaultOption.id = 'default';
        filteredData.unshift(defaultOption);
      }
      return filteredData;
    }
  } catch (error) {
    console.error('Error fetching warehouse data:', error);
    return [];
  }
};

onMounted(async () => {
  if (!props.isEditMode){
    syncAddressFromSelectedWarehouse();
    syncPhoneFromSelectedWarehouse();
  }

})

const returningSettingsForm = ref<InstanceType<typeof ElForm>>();
const selectedOption = ref(formData.returnHandling);

// 监听 selectedOption 变化，同步到 formData
watch(selectedOption, (newValue) => {
  formData.returnHandling = newValue;
});

const handleSelectChanged = () => {
  if (formData.isSameAddress){
    syncAddressFromSelectedWarehouse();
  }
  if(formData.isSamePhone){
    syncPhoneFromSelectedWarehouse();
  }

};

const handleSwitchChange = (key: string, value: boolean) => {
  formData[key] = value;

  switch (key) {
    case 'isSameAddress':
      if (value) {
        syncAddressFromSelectedWarehouse();
      } else {
        formData.address = {
          country: 'China',
          city: '',
          street: '',
          zipcode: '',
          floor: '',
          building: '',
          apartment: '',
        };
        returningSettingsForm.value?.validateField('address');
      }
      break;

    case 'isSamePhone':
      if (value) {
        syncPhoneFromSelectedWarehouse();
      }
      break;

    case 'isSameCompany':
      if (value) {
        formData.returnAddressee = props.warehouseInfo.name;
        returningSettingsForm.value?.validateField('returnAddressee');
      }
      break;

    default:
      break;
  }


};

// 处理退货收件人输入事件
const handleReturnAddresseeInput = (value: string) => {
  console.log(value)
  // 获取当前选择的仓库信息
  const selectedWarehouse = warehouseOptions.value.find(
    (warehouse) => warehouse.id === formData.warehouseId
  );

  if (!selectedWarehouse) {
    // 如果没有找到对应的仓库，直接返回
    return;
  }

  // 处理非同步变化
  if (formData.isSameCompany && value !== selectedWarehouse.name) {
    formData.isSameCompany = false;
  }
};

// 处理仓库电话输入事件
const handleReturnPhoneInput = (value: string) => {

  // 获取当前选择的仓库信息
  const selectedWarehouse = warehouseOptions.value.find(
    (warehouse) => warehouse.id === formData.warehouseId
  );

  if (!selectedWarehouse) {
    // 如果没有找到对应的仓库，直接返回
    return;
  }

  // 处理非同步变化
  if (formData.isSamePhone && value !== selectedWarehouse.phone) {
    formData.isSamePhone = false;
  }
};

// 根据 selectedWarehouseId 获取对应的仓库，并同步地址
const syncAddressFromSelectedWarehouse = () => {
  // 查找选中的仓库
  const selectedWarehouse = warehouseOptions.value.find(
    (warehouse) => warehouse.id === formData.warehouseId
  );

  // 如果找到对应的仓库，同步地址
  if (selectedWarehouse) {
    formData.address = selectedWarehouse.address ;
  } else {
    formData.address = {
      country: '',
      city: '',
      street: '',
      zipcode: '',
      floor: '',
      building: '',
      apartment: '',
    };
  }

  returningSettingsForm.value?.validateField('address');
};

// 根据 selectedWarehouseId 获取对应的仓库，并同步电话号码
const syncPhoneFromSelectedWarehouse = () => {
  // 查找选中的仓库
  const selectedWarehouse = warehouseOptions.value.find(
    (warehouse) => warehouse.id === formData.warehouseId
  );


  // 如果找到对应的仓库，同步电话号码
  if (selectedWarehouse) {

    const phone = selectedWarehouse.phone.split(" ");
    if (phone.length==2) {
      formData.returnPhoneCountryCode = phone[0];
      formData.returnPhone = phone[1];
    } else {
      formData.returnPhoneCountryCode = selectedWarehouse.phoneCountryCode;
      formData.returnPhone = selectedWarehouse.phone;
    }
  } else {
    formData.returnPhoneCountryCode = '';
    formData.returnPhone = '';
  }

  returningSettingsForm.value?.validateField('returnPhone');
};

// 表单验证规则
const rules = {
  returnLogistics: [
    { required: true, message: '请选择物流合作伙伴', trigger: 'blur' }
  ],
  warehouseId: [
    { required: true, message: '请选择仓库名称', trigger: 'blur' }
  ],
  address: {
    country: [
      { required: true, message: '请选择国家', trigger: 'blur' },
    ],
    city: [
      { required: true, message: '请选择城市', trigger: 'blur' },
    ],
    street: [
      { required: true, message: '请填写街道', trigger: 'blur' },
      {
        message: '街道名称仅允许使用西里尔字母、拉丁字母、数字和标点符号',
        trigger: 'blur',
      },
    ],
    zipcode: [
      { required: true, message: '请填写邮编', trigger: 'blur' },
      {
        pattern: /^[0-9\-]+$/,
        message: '邮编仅允许使用数字和连字符',
        trigger: 'blur',
      },
    ],
    floor: [
      {
        message: '楼号仅允许使用西里尔字母、拉丁字母、数字和标点符号',
        trigger: 'blur',
      },
    ],
    building: [
      {
        message: '楼号仅允许使用西里尔字母、拉丁字母、数字和标点符号',
        trigger: 'blur',
      },
    ],
    apartment: [
      {
        message: '楼号仅允许使用西里尔字母、拉丁字母、数字和标点符号',
        trigger: 'blur',
      },
    ],
  },
  returnPhone: [
    { required: true, message: '请填写仓库电话', trigger: 'blur' },
    { pattern: /^\d+$/, message: '电话号码必须是数字', trigger: 'blur' }
  ],
  returnAddressee: [
    { required: true, message: '请输入收件人', trigger: 'blur' }
  ],
  returnPhone: [
    { required: true, message: '请填写电话号码', trigger: 'change' },
    { pattern: /^[0-9]{11}$/, message: '请填写有效的11位电话号码', trigger: 'change' }
  ],
}

// 物流合作伙伴选项
const returnLogisticsOptions = [
  { label: 'IML', value: 'IML' },
  { label: 'TFS', value: 'TFS' },
];

const options = ref(['+86', '+975']);

const formatAddress = (address: OzonAddressVO): string => {
  return  `${address?.zipcode}, ${address?.country}, ${address?.street}, ${address?.building}, ${address?.floor}`;
};

function getData() {
  return formData;
}

async function validate(): Promise<boolean> {
  try {
    await returningSettingsForm.value?.validate();
    return true;
  } catch (error) {
    throw new Error('退货设置信息填写不完整');
  }
}

// 将方法暴露给父组件
defineExpose({
  getData,
  validate
});
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.interact-card-container {
  display: flex;
  justify-content: space-between;
  gap: 10px;
}

.interact-card-container > * {
  flex: 1;
  padding: 30px 20px;
}

.free-tag {
  font-weight: bold;
  color: white;
  background-color: #007bff;
  padding: 4px 10px;
  border-radius: 20px;
  font-size: 12px;
  margin-left: 5px;
  display: inline-flex;
  align-items: center;
}

.phone-row {
  display: flex;
  gap: 4px;
  margin-bottom: 15px;
  width: 100%;
}

.main-content {
  min-width: 700px;
}
</style>
