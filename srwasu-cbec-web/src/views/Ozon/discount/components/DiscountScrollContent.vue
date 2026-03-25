<template>
  <div class="main-scroll-content" ref="scrollContainer">
    <!-- 导航步骤 -->
    <div class="navigation-steps">
      <div
        v-for="(step, index) in steps"
        :key="index"
        :class="['step-item', { active: activeStep === index }]"
        @click="scrollToStep(index)"
      >
        {{ step }}
      </div>
    </div>

    <!-- 滚动页面容器 -->
    <div class="scroll-pages">
      <!-- 基本信息 -->
      <section
        class="scroll-page"
        ref="step0"
        @touchstart.passive="handleTouchStart"
        @touchend.passive="handleTouchEnd"
      >
        <el-form ref="formRef" :model="localFormData" :rules="formRules">
          <div class="form-section">
            <h3 class="step-title">基本信息</h3>

            <el-form-item label="名称" prop="name">
              <el-input v-model="localFormData.name" placeholder="请输入名称" clearable />
            </el-form-item>

            <div class="date-range">
              <!-- 开始时间 -->
              <el-form-item label="开始时间" prop="startDate">
                <el-date-picker
                  v-model="localFormData.startDate"
                  type="datetime"
                  placeholder="请选择开始时间"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  :disabled-date="disabledStartDate"
                  @change="handleStartDateChange"
                />
              </el-form-item>

              <!-- 结束时间 -->
              <el-form-item label="结束时间" prop="endDate">
                <el-date-picker
                  v-model="localFormData.endDate"
                  type="datetime"
                  placeholder="请选择结束时间"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  :disabled-date="disabledEndDate"
                  @change="handleEndDateChange"
                />
              </el-form-item>
            </div>

            <div class="type">
              <el-form-item label="促销机制" prop="type">
                <el-select
                  class="select-box"
                  v-model="localFormData.type"
                  placeholder="请选择促销机制"
                  clearable
                >
                  <el-option
                    v-for="item in promotionTypes"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>

              <div v-if="localFormData.type === 'discount'" class="form-group">
                <el-form-item label="最低折扣(%)" prop="discount">
                  <el-input-number
                    v-model="localFormData.discount"
                    placeholder="请输入最低折扣"
                    :min="1"
                    :max="100"
                    controls-position="right"
                  />
                </el-form-item>
              </div>

              <div v-if="localFormData.type === 'full-reduction'" class="form-group">
                <el-form-item label="折扣金额(%)" prop="discountAmount">
                  <el-input-number
                    v-model="localFormData.discountAmount"
                    placeholder="请输入折扣金额"
                    :min="1"
                    :max="100"
                    controls-position="right"
                  />
                </el-form-item>
                <el-form-item label="起始折扣金额" prop="startAmount">
                  <el-input-number
                    v-model="localFormData.startAmount"
                    placeholder="请输入起始折扣金额"
                    :min="0"
                    controls-position="right"
                  />
                </el-form-item>
              </div>

              <div v-if="localFormData.type === 'gift'" class="form-group" style="display:contents;">
                <div class="form-group">
                <el-form-item label="额外折扣金额" prop="discountAmount" class="inline-form-item">
                  <el-input-number
                    v-model="localFormData.discountAmount"
                    placeholder="请输入额外折扣金额"
                    :min="1"
                    :max="1000"
                    controls-position="right"
                  />
                </el-form-item>
                <el-form-item label="促销代码" prop="promotionCode" class="inline-form-item">
                  <div class="input-button-container">
                    <el-input
                      v-model="localFormData.promotionCode"
                      placeholder="活动促销代码"
                      maxlength="12"
                    />
                  </div>
                </el-form-item>
                  </div>
                <div class="form-group">
                <el-form-item label="使用次数" prop="usage" class="inline-form-item">
                  <el-radio-group v-model="localFormData.usage">
                    <el-radio label="unlimited">有限次</el-radio>
                    <el-radio label="oncePerOrder">每位卖家一个订单使用一次</el-radio>
                  </el-radio-group>
                </el-form-item>
                
                </div>
                <el-form-item
  label="促销码数量"
  prop="count"
  class="inline-form-item"
  label-position="left"  
>
  <div class="input-button-container">
    <el-input-number
      v-model="localFormData.count"
      :controls="false"
      placeholder="促销码数量"
      maxlength="5"
      style="width: 180px;"  
    />
  </div>
</el-form-item>
                <div class="form-group">
                  <el-form-item label="货币单位" prop="currency">
                    <el-select
                      class="select-box"
                      v-model="localFormData.currency"
                      placeholder="请选择货币单位"
                      clearable
                    >
                      <el-option value="rub">卢布 ₽</el-option>
                      <el-option value="cny">人民币 ¥</el-option>
                      <el-option value="gbp">英镑 £</el-option>
                      <el-option value="usd">美元 $</el-option>
                    </el-select>
                  </el-form-item>
                </div>
              </div>
            </div>
          </div>
        </el-form>
      </section>
      <!-- 受众设置 -->
      <section
        class="scroll-page"
        ref="step1"
        @touchstart.passive="handleTouchStart"
        @touchend.passive="handleTouchEnd"
      >
        <div class="form-section">
          <h3 class="step-title">受众群体设置</h3>
          <p class="desc"
            >默认情况下，所有Ozon买家都可以参加促销活动。如果您想将您的促销活动提供给特定类别的 Ozon
            买家，请选择受众并设置受众。</p
          >

          <el-form-item label="受众类型" prop="audienceType">
            <el-radio-group v-model="localFormData.audienceType">
              <el-radio label="all">所有用户</el-radio>
              <el-radio disabled label="custom">受众</el-radio>
            </el-radio-group>
          </el-form-item>
        </div>
      </section>

      <!-- 地理范围 -->
      <section
        class="scroll-page"
        ref="step2"
        @touchstart.passive="handleTouchStart"
        @touchend.passive="handleTouchEnd"
      >
        <div class="form-section">
          <h3 class="step-title">地理范围</h3>
          <p class="desc"
            >默认情况下，促销适用于所有城市的买家，并将应用于所有仓库中的商品。如果您想为从特定仓库交付的商品设置折扣，请填写“
            仓库 ”板块。如果您想使折扣仅对来自特定城市或地区的买家可见，请填写“城市
            ”板块。仓库和城市设置是独立的，可以单独配置。</p
          >
          <div class="location-section">
            <h4>仓库设置</h4>
            <el-form-item label="仓库类型" prop="warehouseType">
              <el-radio-group v-model="localFormData.warehouseType">
                <el-radio label="all">所有仓库</el-radio>
                <el-radio disabled label="custom">指定仓库</el-radio>
              </el-radio-group>
            </el-form-item>
          </div>

          <div class="location-section">
            <h4>城市设置</h4>
            <el-form-item label="城市类型" prop="cityType">
              <el-radio-group v-model="localFormData.cityType">
                <el-radio label="all">所有城市</el-radio>
                <el-radio disabled label="custom">指定城市</el-radio>
              </el-radio-group>
            </el-form-item>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, watch, defineExpose, onMounted } from 'vue'
import OzonCustomInput from '../../components/OzonCustomInput.vue'
import { ElMessage } from 'element-plus'
import { Refresh } from '@element-plus/icons-vue'
import { getPromotionList } from '@/api/ozon/discount' // 引用 discountApi
import { useRouter } from 'vue-router'
import dayjs from "dayjs";

const router = useRouter()
const formRef = ref(null)
const activeStep = ref(0)
const scrollContainer = ref(null)
const step0 = ref(null)
const step1 = ref(null)
const step2 = ref(null)
const touchStartY = ref(0)
const loading = ref(false) // 定义 loading 变量

// 定义 props
const props = defineProps({
  id: {
    type: String,
    required: true
  },
  steps: {
    type: Array,
    required: true
  },
  formData: {
    type: Object,
    required: true
  },
  promotionTypes: {
    type: Array,
    required: true
  },
  formRules: {
    type: Object,
    required: true
  }
})

// 定义 emits
const emit = defineEmits(['update:formData', 'submit'])

// 使用本地数据来管理表单状态
const localFormData = reactive({
  name: '',
  type: 'discount',
  startDate: '',
  endDate: '',
  audienceType: 'all',
  warehouseType: 'all',
  cityType: 'all',
  usage: 'unlimited', // 新增 usage 字段
  count:null
})

// 初始化 localFormData
watch(
  () => props.formData,
  (newValue) => {
    Object.assign(localFormData, newValue)
  },
  { immediate: true }
)

// 监听本地数据变化，同步到父组件
watch(
  localFormData,
  (newValue) => {
    emit('update:formData', newValue)
  },
  { deep: true }
)

// 提交表单
const submitForm = async () => {
  try {
    // 使用 Element Plus 的表单验证方法
    await formRef.value.validate()
    // 根据用户选择设置使用次数
    localFormData.usageCount = localFormData.usage === 'unlimited' ? 'unlimited' : '1';
    // 验证通过后提交数据
    emit('submit', localFormData)
    await router.push({ name: 'DiscountDetail', params: { id: localFormData.id } })
  } catch (error) {
    console.error('Failed to submit form:', error)
  }
}

// 触摸事件处理
const handleTouchStart = (e) => {
  touchStartY.value = e.touches[0].clientY
}

const handleTouchEnd = (e) => {
  const touchEndY = e.changedTouches[0].clientY
  const deltaY = touchEndY - touchStartY.value

  if (Math.abs(deltaY) > 50) {
    if (deltaY < 0 && activeStep.value < props.steps.length - 1) {
      scrollToStep(activeStep.value + 1)
    } else if (deltaY > 0 && activeStep.value > 0) {
      scrollToStep(activeStep.value - 1)
    }
  }
}

const scrollToStep = (index) => {
  activeStep.value = index
  const target = [step0, step1, step2][index].value
  target.scrollIntoView({
    behavior: 'smooth',
    block: 'start'
  })
  // 移除 fetchData([index]) 调用
}
// 处理开始时间变化
const handleStartDateChange = (startDate) => {
  if (localFormData.endDate && new Date(localFormData.endDate) < new Date(startDate)) {
    localFormData.endDate = '' // 清空结束时间
    ElMessage.warning('结束时间不能早于开始时间')
  }
}

// 处理结束时间变化
const handleEndDateChange = (endDate) => {
  if (localFormData.startDate && new Date(endDate) < new Date(localFormData.startDate)) {
    localFormData.startDate = '' // 清空开始时间
    ElMessage.warning('结束时间不能早于开始时间')
  }
}



// 添加一个条件判断来展示空内容页面
const highlights = ref([])
const showSidebar = ref(true)

async function fetchData() {
  try {
    loading.value = true
    const res = await getPromotionList() // 移除 tab 参数
    highlights.value = res
    console.log(res)
    console.log(highlights.value)
  } catch (error) {
    console.error('Failed to fetch promotions:', error)
    ElMessage.error('加载促销活动失败')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchData()
})

// 公开 submitForm 方法
defineExpose({
  submitForm
})
</script>

<style scoped>
.main-scroll-content {
  position: relative;
  display: flex;
  width: 90%;
  margin-left: 10%;
  overflow: hidden;
  background-color: white;
  flex: 1;
}

.navigation-steps {
  width: 240px;
  padding: 24px;
  background: #f8f9fa;
  background-color: white;
}

.step-item {
  display: flex;
  height: 10px;
  padding: 12px 24px;
  margin: 10px;
  color: rgb(0 17 34 / 66%);
  cursor: pointer;
  border-left: 3px solid transparent;
  align-items: center;
  justify-content: left;
  border-radius: 5px;

  &:hover {
    color: white;
    background-color: #005bff;
  }

  &.active {
    font-weight: 500;
    color: white;
    background-color: #005bff;
  }
}

.scroll-pages {
  display: flex;
  flex-direction: column;
  width: 100%;
  height: 100%;
  overflow-y: hidden !important;
  flex: 1;
  align-items: flex-start;
  scroll-snap-type: y mandatory;
  scroll-behavior: smooth;
}

.scroll-page {
  position: relative;
  display: flex;
  padding: 40px;
}

.form-section {
  max-width: 800px;
  margin: 0 auto;
}

.step-title {
  margin-bottom: 24px;
  font-size: 18px;
  color: rgb(0 17 34 / 95%);
}

.date-range {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  margin-bottom: 0 !important;
}

.location-section {
  margin-bottom: 32px;
}

.location-section h4 {
  margin-bottom: 16px;
  font-size: 16px;
  color: rgb(0 17 34 / 66%);
}

/* 调整 Element Plus 组件样式 */
::v-deep(.el-form-item__label) {
  font-weight: 500;
  color: rgb(0 17 34 / 95%);
}

:deep(.el-date-editor) {
  width: 100%;
}

:deep(.el-input__wrapper) {
  box-shadow: none;
}

:deep(.el-button--primary.is-disabled) {
  color: hsl(0deg 0% 100% / 95%);
  background-color: rgb(47 155 249 / 30%);
  border-color: rgb(47 155 249 / 30%);
}

/* 步骤标题优化 */
.step-title {
  padding-bottom: 16px;
  margin-bottom: 32px;
  font-size: 20px;
  font-weight: 600;
  color: #1a2d3d;
}

/* 表单项统一样式 */
:deep(.el-form-item) {
  margin-bottom: 50px;
}

/* 标签样式优化 */
:deep(.el-form-item__label) {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  font-weight: 600;
  color: #2d3a4b !important;
  transform: none !important;
}

/* 输入框下划线统一样式 */
:deep(.el-input__wrapper),
:deep(.el-select__wrapper) {
  padding: 8px 0;
  font-size: 16px !important;
  background: transparent !important;
  border-bottom: 1px solid #c0c4cc;
  border-radius: 0;
  box-shadow: none !important;
}

:deep(.el-input__wrapper) {
  width: 100%;
}

/* 输入框聚焦效果 */
:deep(.el-input__wrapper.is-focus),
:deep(.el-date-editor.is-active),
:deep(.el-select__wrapper.is-focused) {
  border-bottom: #005bff 2px solid;
  border-bottom-color: #005bff !important;
}

/* 下拉选择器宽度调整 */
:deep(.el-select) {
  width: 340px;
}

/* 数字输入框特殊处理 */
:deep(.el-input-number) {
  width: 340px;
  height: 31px;
}

:deep(.el-input-number .el-input__wrapper) {
  padding-right: 40px;
}

/* Placeholder 颜色调整 */
:deep(.el-input__inner::placeholder) {
  color: #a8abb2;
  opacity: 1;
}

/* 促销类型下拉菜单样式 */
:deep(.el-select__dropdown) {
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgb(0 0 0 / 10%);
}

/* 错误状态提示 */
:deep(.el-form-item.is-error .el-input__wrapper),
:deep(.el-form-item.is-error .el-date-editor),
:deep(.el-form-item.is-error .el-select__wrapper) {
  border-bottom-color: #f56c6c;
}

.type {
  display: flex;
  width: 100%;
  margin-top: 0;
  flex-direction: column; /* 竖向排列 */
  gap: 15px;
}

/* 自定义 el-input-number 的图标样式 */
:deep(.el-input-number__decrease),
:deep(.el-input-number__increase) {
  height: 3px;
  padding: 0;
  margin: 0;
  color: #000;
  background-color: inherit !important;
  border: none !important;
}

:deep(.el-input__inner) {
  font-size: 16px !important;
}

.select-box {
  font-size: 18px !important;
}

.desc {
  color: #7f8186;
}

/* 覆盖 Element Plus 的 el-radio 样式 */
:deep(.el-radio) {
  display: flex;
  height: 25px;
  padding: 8px 12px;
  margin-bottom: 8px;
  cursor: pointer;
  border: 1px solid #c0c4cc;
  border-radius: 10px;
  transition: all 0.3s ease;
  align-items: center;
}

/* 选中状态的样式 */
:deep(.el-radio__input.is-checked .el-radio__inner) {
  width: 100%;
  height: 100%;
  background: #005bff;
  border-color: #005bff;
}

:deep(.el-radio__inner) {
  width: 100% !important;
  height: 100% !important;
  border: 2px solid #c0c4cc91;
}

:deep(.el-radio__input) {
  width: 20px;
  height: 20px;
}

:deep(.el-radio.is-checked .el-radio__label) {
  color: #000 !important;
}

:deep(.el-radio__inner::after) {
  width: 8px;
  height: 8px;
}

:deep(.el-radio__label) {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #2d3a4b;
}

.form-group {
  display: flex;
  gap: 20px;
  width: 90%;
}

.inline-form-item {
  width: 100%;
  display: flex;
  align-items: center; /* 确保垂直居中对齐 */
}

.input-button-container {
  display: flex;
  width: 100%;
  height: 32px;
  align-items: center; /* 确保输入框和按钮垂直对齐 */
}

.el-input__wrapper {
  display: flex;
  margin-bottom: 0;
}

.el-input.el-input--default {
  height: 32px;
}

.icon-button {
  display: flex;
  margin-left: 10px;
  height: 100%; /* 确保按钮高度与输入框一致 */
  min-width: 40px; /* 防止按钮过小 */
  max-width: 40px; /* 防止按钮过大 */
  color: #2d3a4b;
  background: transparent;
  border: none;
  align-items: center;
  justify-content: center;
}

/* 选中时 label 的样式 */
:deep(.el-radio.is-checked .el-radio__label) {
  color: #005bff;
}

/* 调整 radio 组件的布局 */
:deep(.el-radio-group) {
  display: flex;
  gap: 8px;
}

.sidebar {
  position: relative;
  width: 300px;
  margin-left: 20px;
  background-color: white;
  border-radius: 10px;
  padding: 20px;
  top: 0;
}

.banner-image {
  margin-top: 20px; /* 调整图片的上边距 */
  width: 100%;
  height: auto;
}

.banner-title {
  font-size: 1.2rem;
  color: #2c3e50;
}

.description {
  line-height: 1.4;
  color: #666;
}

.action-container {
  width: 100%;
  margin-top: 20px;
  text-align: center;
}

.el-button {
  width: 100%;
  height: 45px;
  font-size: 15px;
  font-weight: bold;
  color: #255af6;
  background-color: #eff2f6;
  border: none;
  border-radius: 10px;
}

.el-button:hover {
  color: #255af6;
  background-color: #e5ebf0;
  border: none;
}

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 300px; /* 确保空内容页面高度与侧边栏高度一致 */
  margin-top: 50px;
  background-color: white;
  border-radius: 10px;
  padding: 20px;
  flex: 1; /* 使空内容页面占据剩余空间 */
}

.container {
  padding: 20px;
  display: flex;
  flex-direction: row;
  justify-content: space-between;
}

.main-content {
  flex: 1; /* 使主内容区占据剩余空间 */
  max-width: 800px; /* 调整主内容区的宽度以适应侧边栏 */
}
</style>
