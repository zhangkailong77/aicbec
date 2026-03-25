<template>
  <div class="form-container">
    <el-form
      :model="formData"
      :rules="rules"
      ref="warehouseForm"
      label-width="0px"
      class="warehouse-form"
      label-position="left"
    >
      <h3>仓库信息</h3>

      <el-form-item prop="name" class="p-b-10">
        <OzonInput
          v-model="formData.name"
          type="text"
          placeholder="仓库名称"
        />
      </el-form-item>

      <div class="phone-row">
        <el-form-item prop="phoneCountryCode">
          <OzonSelect
            v-model="formData.phoneCountryCode"
            width="110px"
            :options="options"
            :is-show-float-label="false"
            :style="{ fontSize: '15px', borderBottomRightRadius:'0',borderTopRightRadius:'0'}"
          />
        </el-form-item>

        <el-form-item prop="phone">
          <OzonInput
            v-model="formData.phone"
            type="text"
            placeholder="仓库电话"
            width="150px"
            :style="{ fontSize: '15px', borderBottomLeftRadius:'0',borderTopLeftRadius:'0'}"
          />
        </el-form-item>
      </div>

      <h3>地址</h3>
      <AddressForm
        v-model:formData="formData.address"
        :rules="rules.address"
        :disabled="isEditMode && formData.status!=='draft'"
        ref="addressForm"
      />
    </el-form>

    <div class="tips-content"></div>
  </div>
</template>

<script setup lang="ts">
import { reactive, defineProps, defineExpose, ref, watch } from 'vue';
import { ElForm } from 'element-plus';
import { OzonInput, OzonSelect } from "@/views/Ozon/components";
import AddressForm from './AddressForm.vue';
import {object} from "vue-types";

const props = defineProps({
  modelValue: {
    type: Object,
    required: true,
    default: () => ({
      name: '',
      phoneCountryCode: '+86',
      phone: '',
      address: {
        country: '',
        city: '',
        street: '',
        zipcode: '',
        floor: '',
        building: '',
        apartment: '',
      }
    })
  },
  warehouses:{
    type: Object,
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: true,
  },
  editWarehouseId:{
    type: object,
    required: false,
  },
});

const emit = defineEmits(['update:modelValue']);

const formData = reactive({ ...props.modelValue });

watch(
  () => props.modelValue,
  (newValue) => {
    Object.assign(formData, newValue);
  },
  { immediate: true, deep: true }
);

watch(
  formData,
  (newValue) => {
    emit('update:modelValue', newValue);
  },
  { deep: true }
);

const options = ref([
  '+86',
]);


// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请填写仓库名称', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (!value) {
          callback(new Error('仓库名称不能为空'));
          return;
        }
        if (checkNameUnique(value, props.warehouses, props.editWarehouseId)) {
          callback();
        } else {
          callback(new Error('该名称已经被另一个仓库使用。请输入其他名称'));
        }
      },
      trigger: 'blur',
    },
  ],
  phone: [
    { required: true, message: '请填写电话号码', trigger: 'change' },
    { pattern: /^[0-9]{11}$/, message: '请填写有效的11位电话号码', trigger: 'change' }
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
  },
};

// 获取表单引用
const warehouseForm = ref<InstanceType<typeof ElForm>>();

// 表单验证方法
async function validate(): Promise<boolean> {
  try {
    await warehouseForm.value?.validate();
    return true;
  } catch (error) {
    throw new Error('仓库信息填写不完整');
  }
}

function checkNameUnique(
  name: string,
  warehouses: Array<{ id: string; name: string }>,
  excludeId?: string | number
): boolean {
  return !warehouses.some(
    (warehouse) => warehouse.name === name && warehouse.id !== excludeId
  );
}

// 表单提交方法
function getData() {
  return formData;
}

// 将方法暴露给父组件
defineExpose({
  getData,
  validate
});
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.form-container {
  display: flex;
  width: 100%;
  justify-content: space-between;
  min-width: 1000px;
}

.warehouse-form {
  flex: 1;
  padding-right: 30px;
}

.tips-content {
  width: 30%;
  background-color: transparent;
  padding-left: 20px;
}

.phone-row {
  display: flex;
  gap: 4px;
  margin-bottom: 15px;
  width: 100%;
}

</style>
