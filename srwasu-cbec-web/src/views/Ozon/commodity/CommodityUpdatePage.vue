<template>
  <div class="page-container">
    <div class="commodity-update-page">
      <div class="header">
        <div class="left">
          <router-link to="/ozonProduct/commoditylist" class="breadcrumb"> 商品列表 </router-link>
          <div class="title-row">
            <h1 class="title">编辑商品</h1>
          </div>
        </div>
      </div>

      <div class="steps">
        <div
v-for="step in steps" :key="step.number" class="step" :class="{ active: currentStep === step.number }"
          @click="handleStepClick(step.number)">
          <span class="step-number">{{ step.number }}</span>
          {{ step.label }}
        </div>
      </div>

      <div class="content">
        <!-- 步骤1：基本信息 -->
        <div v-if="currentStep === 1" class="main-section">
          <div class="form-section">
            <h2 class="section-title">商品信息</h2>

            <div class="form-item">
              <OzonCustomInput v-model="products.name" label="名称" />
            </div>
            <div class="form-item">
              <OzonCustomCascader
v-model="products.categoryId" label="请选择分类" :options="categoryList" required disabled
                error-message="请选择分类" />
            </div>
            <div class="form-item">
              <OzonCustomDrop
v-model="products.brandId" label="品牌" required error-message="请选择品牌"
                :options="brandList" />
            </div>
            <div class="form-item">
              <OzonCustomInput v-model="products.origin" label="原产地" />
            </div>
            <div class="form-item">
              <OzonCustomInput v-model="products.info" label="简介" />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.code" label="货号" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.barCode" label="条形码" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.price" label="价格" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.originalPrice" label="折扣前价格" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.volume" label="包装尺寸" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.frontVolume" label="商品尺寸" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.frontWeight" label="毛重" required />
            </div>

            <div class="form-item">
              <OzonCustomInput v-model="products.weight" label="包装后重量" required />
            </div>

            <div class="features-section">
              <h2 class="section-title">特征</h2>
              <div class="form-item" v-for="item in propertyList" :key="item">
                <OzonCustomInput v-model="products.property[item]" :label="item" required />
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 步骤2：变体特征 -->
      <div v-if="currentStep === 2" class="main-section">
        <!-- 变体特征表单将在这里添加 -->
        <div class="form-section">
          <h2 class="section-title">变体特征</h2>
          <div class="features-section">
            <h2 class="section-title">特征</h2>
            <div class="form-wrapper">
              <div class="form-item" v-for="(item, index) in products.description.variantProperty" :key="index">
                <!-- <OzonCustomDrop
v-model="products.feature[index]" :label="item" required
                  :options="products.description.variantPropertyList[item]" /> -->、
                <OzonCustomInput
v-model="products.feature[index]" :label="item" required
                  :error-message="`请输入${item}`" />
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 步骤3：媒体信息 -->
      <div v-if="currentStep === 3" class="main-section">
        <div class="form-section">
          <h2 class="section-title">媒体信息</h2>

          <!-- 照片区域 -->
          <div class="media-section">
            <h3 class="media-title">照片</h3>
            <div class="media-grid">
              <div v-for="(url, index) in products.imgUrl" :key="index" class="media-item">
                <img :src="url" alt="商品照片" />
                <div class="media-actions">
                  <el-icon class="delete-icon" @click="handleDeleteImage(index)">
                    <Delete />
                  </el-icon>
                </div>
              </div>
              <!-- 上传按钮 -->
              <div
class="media-item upload-item" v-if="products.imgUrl.length < 30" @click="handleUploadClick('photo')"
                :class="{ uploading: isUploadingType('photo') }">
                <template v-if="isUploadingType('photo')">
                  <el-icon class="loading">
                    <Loading />
                  </el-icon>
                  <span>上传中 {{ getUploadProgress('photo') }}%</span>
                </template>
                <template v-else>
                  <el-icon>
                    <Plus />
                  </el-icon>
                  <span>上传照片</span>
                </template>
              </div>
            </div>
          </div>

          <!-- 颜色样本 -->
          <div class="media-section">
            <h3 class="media-title">颜色样本</h3>
            <div class="media-grid">
              <div v-if="products.colorSample" class="media-item">
                <img :src="products.colorSample" alt="颜色样本" />
                <div class="media-actions">
                  <el-icon class="delete-icon" @click="handleDeleteColorSample">
                    <Delete />
                  </el-icon>
                </div>
              </div>
              <div
class="media-item upload-item" v-if="!products.colorSample" @click="handleUploadClick('colorSample')"
                :class="{ uploading: isUploadingType('colorSample') }">
                <template v-if="isUploadingType('colorSample')">
                  <el-icon class="loading">
                    <Loading />
                  </el-icon>
                  <span>上传中 {{ getUploadProgress('colorSample') }}%</span>
                </template>
                <template v-else>
                  <el-icon>
                    <Plus />
                  </el-icon>
                  <span>上传颜色样本</span>
                </template>
              </div>
            </div>
          </div>
        </div>

        <!-- 隐藏的文件上传input -->
        <input
type="file" ref="fileInput" style="display: none" accept="image/*"
          :multiple="currentUploadType === 'photo'" @change="handleFileChange" />
      </div>

      <!-- 步骤4：预览 -->
      <div v-if="currentStep === 4" class="main-section">
        <div class="preview-section">
          <!-- 基本信息预览 -->
          <div class="preview-block">
            <h2 class="preview-title">基本信息</h2>
            <div class="preview-content">
              <div class="preview-item">
                <span class="label">名称：</span>
                <span class="value">{{ products.name }}</span>
              </div>
              <div class="preview-item">
                <span class="label">分类：</span>
                <span class="value">{{ getCategoryPath(products.categoryId) }}</span>
              </div>
              <div class="preview-item">
                <span class="label">品牌：</span>
                <span class="value">{{ getBrandName(products.brandId) }}</span>
              </div>
              <div class="preview-item">
                <span class="label">简介：</span>
                <span class="value">{{ products.info }}</span>
              </div>
              <div class="preview-item">
                <span class="label">货号：</span>
                <span class="value">{{ products.code }}</span>
              </div>
              <div class="preview-item">
                <span class="label">条形码：</span>
                <span class="value">{{ products.barcode }}</span>
              </div>
              <div class="preview-item">
                <span class="label">价格：</span>
                <span class="value">{{ products.price }}</span>
              </div>
              <div class="preview-item">
                <span class="label">折扣前价格：</span>
                <span class="value">{{ products.originalPrice }}</span>
              </div>
              <div class="preview-item">
                <span class="label">包装尺寸：</span>
                <span class="value">{{ products.volume }}</span>
              </div>
              <div class="preview-item">
                <span class="label">商品尺寸：</span>
                <span class="value">{{ products.frontVolume }}</span>
              </div>
              <div class="preview-item">
                <span class="label">毛重：</span>
                <span class="value">{{ products.frontWeight }}</span>
              </div>
              <div class="preview-item">
                <span class="label">包装后重量：</span>
                <span class="value">{{ products.weight }}</span>
              </div>
            </div>
          </div>

          <!-- 特征预览 -->
          <div class="preview-block">
            <h2 class="preview-title">特征</h2>
            <div class="preview-content">
              <div class="preview-item" v-for="(value, key) in products.property" :key="key">
                <span class="label">{{ key }}：</span>
                <span class="value">{{ value }}</span>
              </div>
            </div>
          </div>

          <!-- 变体特征预览 -->
          <div class="preview-block">
            <h2 class="preview-title">变体特征</h2>
            <div class="preview-content">
              <div class="preview-item" v-for="(item, index) in products.description.variantProperty" :key="index">
                <span class="label">{{ item }}：</span>
                <span class="value">{{ products.feature[index] }}</span>
              </div>
            </div>
          </div>

          <!-- 媒体信息预览 -->
          <div class="preview-block">
            <h2 class="preview-title">媒体信息</h2>
            <div class="preview-content">
              <!-- 照片预览 -->
              <div class="media-preview" v-if="products.imgUrl?.length">
                <h3 class="media-title">照片</h3>
                <div class="media-grid">
                  <div v-for="(url, index) in products.imgUrl" :key="index" class="media-item">
                    <img :src="url" alt="商品照片" />
                  </div>
                </div>
              </div>

              <!-- 颜色样本预览 -->
              <div class="media-preview" v-if="products.colorSample">
                <h3 class="media-title">颜色样本</h3>
                <div class="media-grid">
                  <div class="media-item">
                    <img :src="products.colorSample" alt="颜色样本" />
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 底部按钮 -->
      <div class="footer-buttons">
        <div class="left-buttons">
          <el-button class="cancel-btn" @click="handleBack">返回</el-button>
        </div>
        <el-button type="primary" class="next-btn" @click="handleNext">
          {{ currentStep === 4 ? '保存' : '下一步' }}
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import {
  getProductBrandListApi,
  getproductCategoryListApi,
  updateProductApi
} from '@/api/ozon/warehouse'
import { ElMessage } from 'element-plus'
import axios from 'axios'
import OzonCustomInput from '../components/OzonCustomInput.vue'
import OzonCustomDrop from '../components/OzonCustomDrop.vue'
import OzonCustomCascader from '../components/OzonCustomCascader.vue'
import { Delete, Plus, Loading } from '@element-plus/icons-vue'

const router = useRouter()

// 从 localStorage 获取商品数据
const products = ref(JSON.parse(localStorage.getItem('editProduct') || '{}'))
products.value.description = JSON.parse(products.value.description)
console.log(products.value)
const TeamInfo = ref(JSON.parse(localStorage.getItem('TeamInfo') as string))

let propertyList = ref<string[]>([])
onMounted(async () => {
  if (!products.value.detailId) {
    // 如果没有商品数据，返回列表页
    router.push('/ozonProduct/commoditylist')
  }
  // 获取对象中所有属性名
  propertyList.value = Object.keys(products.value.property)
  // 获取分类信息
  await getProductCategoryList()
  // 获取品牌列表
  await getBrandList()
})
// 分类信息
interface categoryVO {
  label: string
  value: number
  children: categoryVO[] | undefined
  property: string[] | undefined //属性
  variantProperty: string[] | undefined //变体属性
}
// 转换函数
const convertToOptions = (items: any[]) => {
  return items.map((item) => ({
    value: item.id,
    label: item.name,
    children: item.childrenCategorys ? convertToOptions(item.childrenCategorys) : undefined,
    property: item.property,
    variantProperty: item.variantProperty
  }))
}
const categoryList = ref<categoryVO[]>([])
const getProductCategoryList = async () => {
  const res = await getproductCategoryListApi()
  // 转换数据结构
  categoryList.value = convertToOptions(res)
}
// 获取品牌列表
interface BrandOption {
  label: string;
  value: number;
}

const brandList = ref<BrandOption[]>([])
const getBrandList = async () => {
  const res = await getProductBrandListApi({
    storeId: TeamInfo.value.storeId,
    matchId: TeamInfo.value.matchId
  })
  brandList.value = res.map((item) => ({
    label: item.name,
    value: item.id
  }))
}

// 步骤配置
const steps = [
  { number: 1, label: '基本信息' },
  { number: 2, label: '变体特征' },
  { number: 3, label: '媒体信息' },
  { number: 4, label: '预览' }
]

const currentStep = ref(1)

// 处理步骤点击
const handleStepClick = (step: number) => {
  currentStep.value = step
}

// 处理返回按钮
const handleBack = () => {
  if (currentStep.value > 1) {
    currentStep.value--
  } else {
    router.push('/ozonProduct/commoditylist')
  }
}

// 处理下一步按钮
const handleNext = () => {
  if (currentStep.value < 4) {
    currentStep.value++
  } else {
    // 处理保存逻辑
    handleSave()
  }
}

// 处理保存
const handleSave = async () => {
  console.log('提交的数据：', products.value)
  let data = JSON.parse(JSON.stringify(products.value))
  data.description = JSON.stringify(data.description)
  data.property = JSON.stringify(data.property)
  data.feature = JSON.stringify(data.feature)
  data.imgUrl = JSON.stringify(data.imgUrl)
  await updateProductApi(data)
  ElMessage.success('商品修改成功')
  router.push('/ozonProduct/commoditylist')
}

// 文件上传相关
const fileInput = ref<HTMLInputElement | null>(null)
const currentUploadType = ref('')

// 上传URL
const uploadUrl = import.meta.env.VITE_UPLOAD_URL

// 上传状态管理
const uploadingFiles = ref<{ [key: string]: boolean }>({})
const uploadProgress = ref<{ [key: string]: number }>({})

// 计算是否有文件正在上传
const isUploading = computed(() => Object.values(uploadingFiles.value).some((status) => status))

// 检查特定类型是否正在上传
const isUploadingType = (type: string) => {
  return Object.keys(uploadingFiles.value).some((key) => key.startsWith(type))
}

// 获取特定类型的上传进度
const getUploadProgress = (type: string) => {
  const uploadId = Object.keys(uploadProgress.value).find((key) => key.startsWith(type))
  return uploadId ? uploadProgress.value[uploadId] : 0
}

// 处理上传点击
const handleUploadClick = (type: string) => {
  if (isUploading.value) {
    ElMessage.warning('请等待当前文件上传完成')
    return
  }
  currentUploadType.value = type
  fileInput.value?.click()
}

// 处理文件选择
const handleFileChange = async (event: Event) => {
  const files = (event.target as HTMLInputElement).files
  if (!files?.length) return

  // 处理文件上传
  for (const file of Array.from(files)) {
    const formData = new FormData()
    formData.append('file', file)

    const uploadId = `${currentUploadType.value}-${Date.now()}`
    uploadingFiles.value[uploadId] = true
    uploadProgress.value[uploadId] = 0

    try {
      const response = await axios.post(uploadUrl, formData, {
        headers: {
          'Content-Type': 'multipart/form-data'
        },
        onUploadProgress: (progressEvent) => {
          if (progressEvent.total) {
            uploadProgress.value[uploadId] = Math.round(
              (progressEvent.loaded * 100) / progressEvent.total
            )
          }
        }
      })
      // console.log(response)
      const url = response.data.data //

      switch (currentUploadType.value) {
        case 'photo':
          if (products.value.imgUrl.length < 30) {
            products.value.imgUrl.push(url)
            ElMessage.success('照片上传成功')
          }
          break
        case 'colorSample':
          products.value.colorSample = url
          ElMessage.success('颜色样本上传成功')
          break
      }
    } catch (error) {
      ElMessage.error('上传失败，请重试')
      console.error('Upload error:', error)
    } finally {
      delete uploadingFiles.value[uploadId]
      delete uploadProgress.value[uploadId]
    }
  }

  // 清空input
  if (fileInput.value) {
    fileInput.value.value = ''
  }
}

// 删除处理函数
const handleDeleteImage = (index: number) => {
  products.value.imgUrl.splice(index, 1)
}

const handleDeleteColorSample = () => {
  products.value.colorSample = ''
}

// 获取分类完整路径
const getCategoryPath = (categoryId: number) => {
  const findPath = (categories: categoryVO[], targetId: number): string[] => {
    for (const category of categories) {
      if (category.value === targetId) {
        return [category.label]
      }
      if (category.children) {
        const path = findPath(category.children, targetId)
        if (path.length) {
          return [category.label, ...path]
        }
      }
    }
    return []
  }

  const path = findPath(categoryList.value, categoryId)
  return path.join(' > ')
}

// 获取品牌名称
const getBrandName = (brandId: number) => {
  const brand = brandList.value.find((item) => item.value === brandId)
  return brand ? brand.label : ''
}
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  min-height: 80vh;
  background-color: #fff;
}

.commodity-update-page {
  width: 80%;
  margin: 0 auto;
  margin-bottom: 50px;

  .header {
    margin-bottom: 24px;

    .left {
      .breadcrumb {
        color: #666;
        text-decoration: none;
        margin-bottom: 12px;
        display: inline-block;

        &:hover {
          color: #409eff;
        }
      }

      .title-row {
        display: flex;
        align-items: center;
        gap: 16px;

        .title {
          font-size: 24px;
          font-weight: 600;
          margin: 0;
        }
      }
    }
  }

  .steps {
    display: flex;
    gap: 24px;
    margin-bottom: 24px;

    .step {
      display: flex;
      align-items: center;
      gap: 8px;
      cursor: pointer;
      color: #666;

      .step-number {
        width: 24px;
        height: 24px;
        border-radius: 50%;
        background: #e4e7ed;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 14px;
      }

      &.active {
        color: #409eff;

        .step-number {
          background: #409eff;
          color: #fff;
        }
      }
    }
  }

  .content {
    display: flex;
    gap: 24px;

    .main-section {
      flex: 2;

      &.full-width {
        flex: 1;
      }
    }

    .form-section {
      .section-title {
        font-size: 24px;
        font-weight: 600;
        color: #333;
        margin: 0 0 24px;
      }

      .form-item {
        width: 746px;
        height: 56px;
        margin-bottom: 20px;

        .floating-input {
          box-sizing: border-box;
          width: 100%;
          height: 100%;
          position: relative;
          background-color: #eff2f6;
          border-radius: 8px;
          cursor: text;
          padding: 0 12px;
          border: 2px solid transparent;
          transition: all 0.3s ease;

          &:hover {
            background-color: #fff;
            border-color: #bbcad7;
          }

          &:focus-within,
          &.has-value {
            background-color: #fff;
            border-color: #2f9bf9;
          }

          .floating-label {
            position: absolute;
            left: 12px;
            top: 50%;
            transform: translateY(-50%);
            font-size: 16px;
            color: #999;
            transition: all 0.3s ease;
            pointer-events: none;
            z-index: 100;
            font-size: 16px;

            &.is-focused {
              top: 8px;
              transform: scale(0.85);
              transform-origin: left top;
            }

            .required {
              color: #f56c6c;
              margin-left: 4px;
            }
          }

          .error-message {
            position: absolute;
            left: 12px;
            bottom: -20px;
            font-size: 12px;
            color: #f56c6c;
          }

          &:focus-within,
          &.has-value {
            &.error {
              border-color: #f56c6c;
            }
          }

          :deep(.custom-input) {
            border: none;

            .el-input__wrapper {
              box-shadow: none;
              background-color: transparent;
              padding: 20px 0 0;
            }

            .el-input__inner {
              border: none;
              outline: none;
              background-color: transparent;
              height: 24px;
              line-height: 24px;
              padding: 0;
              font-size: 16px;
              color: #333;

              &:focus {
                outline: none;
              }
            }
          }
        }

        .label {
          display: none;
        }

        .category-select {
          .selected-category {
            background: #eff2f6;
            border: 1px solid #dcdfe6;

            &:hover {
              background: #fff;
              border-color: #005bff;
            }
          }
        }
      }

      .variants-section {
        width: 746px;
        display: flex;
        gap: 20px;
        margin-top: 32px;

        .variant-card {
          flex: 1;
          background: #f5f7fa;
          border: 2px solid transparent;
          border-radius: 12px;
          cursor: pointer;
          transition: all 0.3s ease;

          &.active {
            border-color: #005bff;
            background-color: #f0f7ff;
          }

          .variant-content {
            padding: 20px;

            h3 {
              font-size: 18px;
              font-weight: 500;
              color: #333;
              margin: 0 0 12px;
            }

            p {
              font-size: 14px;
              color: #666;
              line-height: 1.5;
              margin: 0;
            }
          }
        }
      }

      .features-section {
        margin-top: 40px;

        .form-wrapper {
          width: 746px;
        }

        .form-item {
          margin-bottom: 24px;
        }
      }

      .tip-text {
        font-size: 14px;
        color: #666;
        margin-bottom: 10px;
        line-height: 1.5;
      }

      .features-content {
        margin-bottom: 24px;
      }

      .feature-item {
        margin-bottom: 32px;
        padding: 24px;
        background: #fff;
        border-radius: 8px;

        .feature-header {
          margin-bottom: 16px;

          .feature-title {
            font-size: 16px;
            font-weight: 500;
            color: #333;
            display: flex;
            align-items: center;
            gap: 4px;

            .info-icon {
              color: #999;
              font-size: 14px;
              cursor: help;
            }
          }
        }

        .feature-variants {
          width: 768px;
          display: flex;
          flex-direction: column;
          gap: 12px;
        }

        .feature-variant {
          display: flex;
          align-items: center;
          gap: 12px;

          .delete-btn {
            flex-shrink: 0;
            padding: 8px;
            height: 32px;
            color: #999;
            border: none;
            background: transparent;

            &:hover {
              color: #f56c6c;
            }

            .el-icon {
              font-size: 16px;
            }
          }
        }

        .add-feature {
          margin-top: 16px;

          .add-btn {
            height: 32px;
            padding: 0 16px;
            font-size: 14px;
            border-radius: 4px;
            color: #005bff;
            border-color: #005bff;
            background-color: #f5f7fa;

            &:hover {
              color: #fff;
              background-color: #005bff;
            }
          }
        }
      }

      .info-icon {
        margin-left: 4px;
        font-size: 14px;
        color: #999;
        cursor: help;
      }
    }

    .info-section {
      width: 300px;
      flex: none;
      background: #fff;
      border: 1px solid #e4e7ed;
      border-radius: 12px;
      padding: 16px;
      height: fit-content;

      .info-header {
        display: flex;
        align-items: center;
        justify-content: space-between;
        margin-bottom: 12px;

        h2 {
          font-size: 16px;
          font-weight: 500;
          color: #333;
          margin: 0;
        }

        .info-icon {
          color: #999;
          font-size: 16px;
          cursor: help;
        }
      }

      .info-content {
        .info-item {
          display: flex;
          align-items: center;
          justify-content: space-between;
          padding: 12px;
          border-radius: 8px;
          cursor: pointer;
          transition: all 0.3s ease;

          &:hover {
            background-color: #f5f7fa;
          }

          .info-title {
            font-size: 14px;
            color: #333;
          }

          .expand-icon {
            color: #999;
            font-size: 16px;
          }

          &:not(:last-child) {
            margin-bottom: 4px;
          }
        }
      }
    }
  }

  .footer-buttons {
    display: flex;
    justify-content: space-between;
    padding: 24px 0;
    border-top: 1px solid #e4e7ed;
    margin-top: 24px;

    .left-buttons {
      display: flex;
      gap: 12px;
    }
  }
}

.media-section {
  margin-bottom: 32px;

  .media-title {
    font-size: 16px;
    font-weight: 500;
    margin-bottom: 16px;
  }

  .media-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(160px, 1fr));
    gap: 16px;
  }

  .media-item {
    position: relative;
    aspect-ratio: 1;
    border-radius: 8px;
    overflow: hidden;
    border: 1px solid #dcdfe6;

    img,
    video {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    &.upload-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      background-color: #f5f7fa;
      cursor: pointer;
      gap: 8px;

      &:hover {
        background-color: #e4e7ed;
      }

      .el-icon {
        font-size: 24px;
        color: #909399;
      }

      span {
        font-size: 14px;
        color: #909399;
      }

      &.uploading {
        cursor: not-allowed;
        background-color: #f5f7fa;

        .loading {
          animation: rotate 1s linear infinite;
        }

        @keyframes rotate {
          from {
            transform: rotate(0deg);
          }

          to {
            transform: rotate(360deg);
          }
        }
      }
    }

    .media-actions {
      position: absolute;
      top: 8px;
      right: 8px;
      display: flex;
      gap: 8px;

      .delete-icon {
        padding: 4px;
        border-radius: 4px;
        background-color: rgba(0, 0, 0, 0.5);
        color: #fff;
        cursor: pointer;
        font-size: 16px;

        &:hover {
          background-color: rgba(0, 0, 0, 0.7);
        }
      }
    }
  }
}

.preview-section {
  .preview-block {
    margin-bottom: 40px;

    .preview-title {
      font-size: 24px;
      font-weight: 600;
      color: #333;
      margin: 0 0 24px;
    }

    .preview-content {
      .preview-item {
        display: flex;
        margin-bottom: 16px;

        .label {
          width: 120px;
          color: #666;
          flex-shrink: 0;
        }

        .value {
          color: #333;
          flex: 1;
        }
      }
    }

    .media-preview {
      margin-bottom: 32px;

      .media-title {
        font-size: 16px;
        font-weight: 500;
        margin-bottom: 16px;
      }

      .media-grid {
        display: grid;
        grid-template-columns: repeat(auto-fill, minmax(160px, 1fr));
        gap: 16px;

        .media-item {
          position: relative;
          aspect-ratio: 1;
          border-radius: 8px;
          overflow: hidden;
          border: 1px solid #dcdfe6;

          img,
          video {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }
        }
      }
    }
  }
}
</style>
