<template>
  <div class="promotion-scroll-container">
    <!-- 头部 -->
    <div class="header">
      <h1 class="title">促销活动的创建</h1>
    </div>

    <!-- 主体内容 -->
    <PromotionScrollContent
      ref="scrollContent"
      :steps="steps"
      v-model:form-data="formData"
      :promotion-types="promotionTypes"
      :form-rules="formRules"
      @submit="handleSubmit"
      id="scrollContent"
    />

    <!-- 操作按钮 -->
    <div class="action-buttons">
      <el-button type="primary" @click="submitForm"> 保存 </el-button>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import PromotionScrollContent from './DiscountScrollContent.vue'
import { ElMessage } from 'element-plus'
import { createPromotion } from '@/api/ozon/discount'

const router = useRouter()

const steps = ['基本信息', '受众设置', '地理范围']
const promotionTypes = [
  { label: '折扣', value: 'discount' },
  { label: '基于订单总额的折扣', value: 'full-reduction' },
  { label: '促销码折扣优惠券', value: 'gift' }
]

const formData = reactive({
  id: '',
  name: '',
  type: '',
  startDate: '',
  endDate: '',
  discount: null,
  discountAmount: null,
  startAmount: null,
  promotionCode: '',
  audienceType: 'all',
  warehouseType: 'all',
  cityType: 'all'
})

const formRules = reactive({
  name: [{ required: true, message: '请输入促销名称', trigger: 'blur' }],
  startDate: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
  endDate: [{ required: true, message: '请选择结束时间', trigger: 'change' }],
  type: [{ required: true, message: '请选择促销类型', trigger: 'change' }],
  discount: [
    {
      required: true,
      validator: (rule, value, callback) => {
        if (!value && value !== 0) {
          callback(new Error('请输入折扣比例'))
        } else if (value < 1 || value > 100) {
          callback(new Error('折扣范围1-100%'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  discountAmount: [
    {
      required: true,
      validator: (rule, value, callback) => {
        if (formData.type === 'full-reduction' || formData.type === 'gift') {
          if (!value && value !== 0) {
            callback(new Error('请输入折扣金额'))
          } else if (value < 0) {
            callback(new Error('折扣金额不能为负'))
          } else {
            callback()
          }
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  startAmount: [
    {
      required: true,
      validator: (rule, value, callback) => {
        if (formData.type === 'full-reduction') {
          if (!value && value !== 0) {
            callback(new Error('请输入开始折扣的金额'))
          } else if (value < 0) {
            callback(new Error('开始折扣的金额不能为负'))
          } else {
            callback()
          }
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  audienceType: [{ required: true, message: '请选择受众类型', trigger: 'change' }],
  warehouseType: [{ required: true, message: '请选择仓库类型', trigger: 'change' }],
  cityType: [{ required: true, message: '请选择城市类型', trigger: 'change' }]
})

const scrollContent = ref(null)

// 提交表单
const submitForm = async () => {
  if (scrollContent.value && typeof scrollContent.value.submitForm === 'function') {
    await scrollContent.value.submitForm()
  } else {
    console.error('submitForm method not found on scrollContent')
  }
}

// 处理提交事件
const handleSubmit = async (formData) => {
  console.log('提交的表单数据:', formData)

  if (!formData.name || !formData.startDate || !formData.endDate || !formData.type) {
    ElMessage.error('请完善表单信息')
    return
  }

  // 计算持续天数
  const duration = calculateDuration(formData.startDate, formData.endDate)

  // 存储动态信息到 sessionStorage
  sessionStorage.setItem(
    'currentPromotion',
    JSON.stringify({
      ...formData,
      duration: duration
    })
  )

  try {
    const tempPromotionId = await createPromotion(formData)
    console.log('临时ID:', tempPromotionId)
    router.push({ path: `/ozonPricePromotion/detail/${tempPromotionId}` });
  } catch (e) {
    console.error(e)
  }
}

// 添加持续时间计算方法
const calculateDuration = (start, end) => {
  if (!start || !end) return 0
  const startDate = new Date(start)
  const endDate = new Date(end)
  return Math.ceil((endDate - startDate) / (1000 * 60 * 60 * 24)) + 1
}
</script>

<style scoped>
.promotion-scroll-container {
  display: flex;
  overflow: hidden;
  flex-direction: column;
  background-color: white;
}

.header {
  background: white;
  flex-shrink: 0;
}

.title {
  margin-left: 10%;
  font-size: 36px;
  font-weight: 500;
  color: #303133;
}

.action-buttons {
  position: relative;
  bottom: 24px;
  margin-left: 70%;
}

:deep(.el-button.el-button--primary) {
  height: 40px;
  font-size: 16px !important;
  font-weight: bold;
  color: #fff !important;
  background-color: #005bff !important;
  border-color: #005bff !important;
  border-radius: 4px !important;
}

:deep(.el-button.el-button--primary:hover) {
  background-color: #0045c6 !important;
  border-color: #0045c6 !important;
}

:deep(.el-backtop) {
  color: #005bff !important;
}
</style>
