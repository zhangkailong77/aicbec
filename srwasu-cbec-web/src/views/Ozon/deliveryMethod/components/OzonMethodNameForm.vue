<template>
  <div class="container">
    <el-form :model="formData" :rules="formRules" ref="formRef">
      <div class="dispatch-point-container">
        <h3 class="h3">请为配送方式命名</h3>
        <span class="sub-title-h2">它必须是独一无二的</span>
        <el-form-item prop="methodName" class="p-t-20">
          <OzonInput
            v-model="formData.methodName"
            placeholder="方式名称"
            :width="'830px'"
            @update:model-value="handleInputChange"
          />
        </el-form-item>
      </div>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { ElForm, ElFormItem } from 'element-plus';
import { OzonInput } from '@/views/Ozon/components/index';

// 定义 props
const props = defineProps({
  modelValue: {
    type: String,
    required: true,
  },
  checkNameUnique: {
    type: Function as () => (name: string) => Promise<boolean>,
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
  providerTemplate: {
    type: Object as () => any,
    required: false,
  },
  address: {
    type: Object as () => any,
    required: false,
  },
});

// 定义 emit
const emit = defineEmits<{
  (e: 'update:modelValue', value: string): void;
}>();

// 表单数据
const formData = ref({
  methodName: props.modelValue,
});

onMounted(() => {
  if (props.providerTemplate && !props.isEditMode) {
    formData.value.methodName = `${props.providerTemplate.provider_name || ''} ${props.providerTemplate.template_name || ''} ${props.address?.city || ''}`
      .trim()
      .replace(/\s+/g, ' ');
    emit('update:modelValue', formData.value.methodName);
  }
});

// 处理输入框变化
const handleInputChange = (value: string) => {
  formData.value.methodName = value;
  emit('update:modelValue', value);
};

// 表单验证规则
const formRules = ref({
  methodName: [
    { required: true, message: '必填字段', trigger: 'blur' },
    {
      validator: async (rule, value, callback) => {
        if (!value) {
          callback(new Error('仓库名称不能为空'));
          return;
        }
        try {
          const isUnique = await props?.checkNameUnique(value);
          if (isUnique) {
            callback();
          } else {
            callback(new Error('该名称已由另一个配送方式使用。请输入其他名称'));
          }
        } catch (error) {
          console.error(error.message);
          callback(new Error('验证名称时发生错误，请稍后重试'));
        }
      },
      trigger: 'submit',
    },
  ],
});


// 表单引用
const formRef = ref<InstanceType<typeof ElForm> | null>(null);

// 表单验证方法
const validate = async () => {
  try {
    await formRef.value?.validate();
    return true;
  } catch (error) {
    throw new Error('表单填写不正确');
  }
};

// 暴露 validate 方法
defineExpose({ validate });
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.container {
  font-family: sans-serif;
}

.h3 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 10px;
}

.sub-title-h2 {
  font-size: 14px;
  color: #666;
}

.p-t-20 {
  padding-top: 20px;
}
</style>
