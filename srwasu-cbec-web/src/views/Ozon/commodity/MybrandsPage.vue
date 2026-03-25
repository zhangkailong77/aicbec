<template>
  <div class="page-container">
    <div class="brand-page">
      <!-- 标题区域 -->
      <div class="header">
        <h1 class="title">品牌</h1>
        <div class="header-buttons">
          <el-button class="info-btn" plain>
            阅读该板块信息
          </el-button>
          <el-dropdown trigger="click" @command="handleAddCommand">
            <el-button type="primary" class="add-btn">
              添加
              <el-icon class="el-icon--right">
                <ArrowDown />
              </el-icon>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="brand">品牌</el-dropdown-item>
                <el-dropdown-item command="brandFile">品牌文件</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>

      <!-- 标签页 -->
      <div class="tabs">
        <div class="tab">品牌推广</div>
        <div class="tab active">品牌申请</div>
      </div>

      <!-- 表格 -->
      <el-table :data="tableData" style="width: 100%" class="brand-table">
        <el-table-column prop="name" label="品牌" min-width="400">
          <template #default="scope">
            <div class="brand-name">
              <a href="#" class="brand-link">{{ scope.row.name }}</a>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="申请日期" width="400" />
        <el-table-column prop="status" label="状态" width="200">
          <template #default="scope">
            <el-tag type="success" class="status-tag">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column width="120" fixed="right">
          <template #default="scope">
            <div class="action-buttons">
              <el-button class="edit-btn" @click="handleEditBrand(scope.row)">
                <el-icon>
                  <Edit />
                </el-icon>
              </el-button>
              <el-button class="delete-btn" @click="handleDeleteBrand(scope.row.id)">
                <el-icon>
                  <Delete />
                </el-icon>
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 添加品牌弹窗 -->
      <el-dialog
        v-model="addBrandDialogVisible"
        :title="isEdit ? '编辑品牌' : '添加品牌'"
        width="600px"
        :close-on-click-modal="false"
        class="add-brand-dialog"
      >
        <!-- 提示信息 -->
        <div class="tip-box">
          填写时请注意！其他买家可以使用创造的品牌名称和标志
        </div>

        <!-- 表单内容 -->
        <div class="form-content">
          <div class="form-item">
            <OzonCustomInput v-model="brandForm.name" label="品牌名称" required />
          </div>

          <div class="form-item">
            <OzonCustomCascader
              v-model="brandForm.categoryId" label="请选择类目" :options="categoryList" required
              error-message="请选择类目" />
          </div>

          <!-- 品牌商标 -->
          <div class="form-item">
            <div class="label">品牌商标</div>
            <div class="upload-tip">
              如果您没有商标照片，则可以通过此学习程序后通过技术支持添加商标。请研究
              <el-link type="primary">如何上传商标</el-link>
            </div>
            <div class="upload-container">
              <el-upload
                ref="logoUploadRef"
                class="upload-area"
                :action="uploadUrl"
                :show-file-list="false"
                :limit="1"
                :on-success="handleLogoSuccess"
                :on-error="(err) => handleUploadError(err, 'logo')"
                :on-progress="(event) => handleProgress(event, 'logo')"
                :before-upload="beforeUpload"
                accept=".jpg,.jpeg,.png"
              >
                <template v-if="uploadStatus.logo.uploading">
                  <div class="upload-progress">
                    <el-progress type="circle" :percentage="uploadStatus.logo.progress" :width="36" />
                    <span class="progress-text">上传中...</span>
                  </div>
                </template>
                <template v-else>
                  <el-button type="primary" plain>上传</el-button>
                  <div class="upload-hint">格式 — JPG 和 PNG，大小一不超过 5 MB。</div>
                </template>
              </el-upload>
              <div v-if="brandForm.logoUrl" class="preview-image">
                <img :src="brandForm.logoUrl" alt="商标预览" />
                <el-icon class="delete-icon" @click="handleRemoveLogo">
                  <Delete />
                </el-icon>
              </div>
            </div>
          </div>

          <!-- 品牌商品 -->
          <div class="form-item">
            <div class="label">品牌商品</div>
            <div class="upload-tip">商品照片上要看得到商标和品牌名称，这将用于确认品牌是真实存在的</div>
            <div class="upload-container">
              <el-upload
                ref="productUploadRef"
                class="upload-area"
                :action="uploadUrl"
                :show-file-list="false"
                :limit="1"
                :on-success="handleProductSuccess"
                :on-error="(err) => handleUploadError(err, 'product')"
                :on-progress="(event) => handleProgress(event, 'product')"
                :before-upload="beforeUpload"
                accept=".jpg,.jpeg,.png"
              >
                <template v-if="uploadStatus.product.uploading">
                  <div class="upload-progress">
                    <el-progress type="circle" :percentage="uploadStatus.product.progress" :width="36" />
                    <span class="progress-text">上传中...</span>
                  </div>
                </template>
                <template v-else>
                  <el-button type="primary" plain>上传</el-button>
                  <div class="upload-hint">格式 — JPG 和 PNG，大小一不超过 5 MB。</div>
                </template>
              </el-upload>
              <div v-if="brandForm.productUrl" class="preview-image">
                <img :src="brandForm.productUrl" alt="商品预览" />
                <el-icon class="delete-icon" @click="handleRemoveProduct">
                  <Delete />
                </el-icon>
              </div>
            </div>
          </div>

          <!-- 审核注释 -->
          <div class="form-item">
            <OzonCustomInput
              v-model="brandForm.remark" label="审核注释" type="textarea" :rows="4"
              placeholder="请在这里写下对审核而言重要的信息" />
          </div>
        </div>

        <!-- 底部按钮 -->
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="addBrandDialogVisible = false">取消</el-button>
            <el-button type="primary" @click="handleSubmitBrand">发送</el-button>
          </div>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { Delete, ArrowDown, Edit } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import OzonCustomCascader from '@/views/Ozon/components/OzonCustomCascader.vue'
import { getProductBrandListApi, addProductBrandApi, deleteProductBrandApi, getproductCategoryListApi,updateProductBrandApi } from '@/api/ozon/warehouse/index'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { UploadProps } from 'element-plus'

const router = useRouter()
const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
interface categoryVO {
  label: string,
  value: number
}
// 分类信息
const categoryList = ref<categoryVO[]>([])
// 表格数据
const tableData = ref([
])

// 修改 brandForm 的类型定义
interface BrandForm {
  name: string
  categoryId: string | number
  logoUrl: string
  productUrl: string
  remark: string
  storeId?: number | string  // 添加 storeId
  matchId?: number | string  // 添加 matchId
}

// 添加品牌相关
const addBrandDialogVisible = ref(false)
const brandForm = ref<BrandForm>({
  name: "",
  categoryId: "", // 初始化为空数组
  logoUrl: "",
  productUrl: "",
  remark: "",
})

const uploadUrl = import.meta.env.VITE_UPLOAD_URL

// 获取品牌数据
const getProductBrandList = async () => {
  console.log(TeamInfo)
  const res = await getProductBrandListApi(TeamInfo)
  tableData.value = res
}
// 转换函数
const convertToOptions = (items: any[]) => {
  return items.map(item => ({
    value: item.id,
    label: item.name,
    children: item.childrenCategorys ? convertToOptions(item.childrenCategorys) : undefined
  }))
}
const handleDeleteBrand = async (id: number) => {
  try {
    await ElMessageBox.confirm(
      '确定要删除这个品牌吗？此操作不可恢复',
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    const res = await deleteProductBrandApi(id)

    if (res == true) {
      ElMessage.success('删除成功')
      // 刷新列表
      getProductBrandList()
    } else {
      ElMessage.error(res.msg || '删除失败')
    }
  } catch (error) {
    // 用户取消删除，不需要处理
    console.log('用户取消删除')
  }
}
// 获取品牌列表
const getProductCategoryList = async () => {
  const res = await getproductCategoryListApi()
  // 转换数据结构
  categoryList.value = convertToOptions(res)
}

// 添加编辑状态标记
const isEdit = ref(false)

// 添加编辑处理函数
const handleEditBrand = async (row: any) => {
  isEdit.value = true
  await getProductCategoryList()
  brandForm.value = {
    ...row,
    categoryId: row.categoryId
  }
  // 重置上传状态
  uploadStatus.value = {
    logo: {
      uploading: false,
      progress: 0
    },
    product: {
      uploading: false,
      progress: 0
    }
  }
  addBrandDialogVisible.value = true
}

// 修改添加品牌处理函数
const handleAddCommand = async (command: string) => {
  switch (command) {
    case 'brand':
      isEdit.value = false
      await getProductCategoryList()
      // 重置表单和上传状态
      brandForm.value = {
        name: "",
        categoryId: "",
        logoUrl: "",
        productUrl: "",
        remark: "",
      }
      // 重置上传状态
      uploadStatus.value = {
        logo: {
          uploading: false,
          progress: 0
        },
        product: {
          uploading: false,
          progress: 0
        }
      }
      // 重置上传组件
      logoUploadRef.value?.clearFiles()
      productUploadRef.value?.clearFiles()
      addBrandDialogVisible.value = true
      break
    case 'brandFile':
      router.push('/ozonProduct/mybrandsFile')
      break
  }
}

// 修改提交处理函数
const handleSubmitBrand = async () => {
  let data: any = brandForm.value
  data.storeId = TeamInfo.storeId
  data.matchId = TeamInfo.matchId
  
  if (isEdit.value) {
    await updateProductBrandApi(data)
    ElMessage.success('修改品牌成功')
  } else {
    await addProductBrandApi(data)
    ElMessage.success('添加品牌成功')
  }
  
  addBrandDialogVisible.value = false
  await getProductBrandList()
}

// 上传前验证
const beforeUpload: UploadProps['beforeUpload'] = (file) => {
  const isJPGOrPNG = file.type === 'image/jpeg' || file.type === 'image/png'
  const isLt5M = file.size / 1024 / 1024 < 5

  if (!isJPGOrPNG) {
    ElMessage.error('只能上传 JPG 或 PNG 格式的图片!')
    return false
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB!')
    return false
  }
  return true
}

// 添加上传状态管理
const uploadStatus = ref({
  logo: {
    uploading: false,
    progress: 0
  },
  product: {
    uploading: false,
    progress: 0
  }
})

// 处理上传进度
const handleProgress = (event: any, type: 'logo' | 'product') => {
  uploadStatus.value[type].uploading = true
  uploadStatus.value[type].progress = Math.round(event.percent)
}

// 修改上传成功处理函数
const handleLogoSuccess = (response: any) => {
  uploadStatus.value.logo.uploading = false
  uploadStatus.value.logo.progress = 0
  brandForm.value.logoUrl = response.data
  ElMessage.success('商标上传成功')
}

// 商品图片上传成功
const handleProductSuccess = (response: any) => {
  uploadStatus.value.product.uploading = false
  uploadStatus.value.product.progress = 0
  brandForm.value.productUrl = response.data
  ElMessage.success('商品图片上传成功')
}

// 修改上传失败处理函数
const handleUploadError = (error: any, type: 'logo' | 'product') => {
  uploadStatus.value[type].uploading = false
  uploadStatus.value[type].progress = 0
  ElMessage.error('上传失败，请重试')
}

// 添加上传组件的引用
const logoUploadRef = ref()
const productUploadRef = ref()

// 移除商标图片
const handleRemoveLogo = () => {
  brandForm.value.logoUrl = ''
  // 重置上传组件状态
  logoUploadRef.value?.clearFiles()
}

// 移除商品图片
const handleRemoveProduct = () => {
  brandForm.value.productUrl = ''
  // 重置上传组件状态
  productUploadRef.value?.clearFiles()
}

onMounted(() => {
  getProductBrandList()
})
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  background-color: #fff;
  height: 80vh;
}

.brand-page {
  width: 80%;

  margin: 0 auto;
  margin-bottom: 50px;

  .header {
    margin-top: 24px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    .title {
      font-size: 32px;
      font-weight: 600;
      color: #333;
      margin: 0;
    }

    .header-buttons {
      display: flex;
      gap: 12px;
      align-items: center;

      .info-btn {
        height: 40px;
        padding: 8px 16px;
        font-size: 14px;
        color: #333;
        background-color: #f5f7fa;
        border-color: transparent;
        border-radius: 8px;

        &:hover {
          color: #005bff;
          background-color: #f0f7ff;
        }
      }

      .add-btn {
        background-color: #005bff;
        border-color: #005bff;
        padding: 8px 16px;
        font-size: 14px;
        height: 40px;
        border-radius: 8px;

        &:hover {
          background-color: #004acc;
          border-color: #004acc;
        }

        .el-icon {
          margin-left: 4px;
          font-size: 12px;
        }
      }
    }
  }

  .tabs {
    display: flex;
    border-bottom: 1px solid #e4e7ed;
    margin-bottom: 24px;

    .tab {
      padding: 12px 24px;
      font-size: 14px;
      color: #666;
      cursor: pointer;
      position: relative;

      &.active {
        color: #005bff;
        font-weight: 500;

        &::after {
          content: '';
          position: absolute;
          bottom: -1px;
          left: 0;
          width: 100%;
          height: 2px;
          background-color: #005bff;
        }
      }

      &:hover:not(.active) {
        color: #333;
      }
    }
  }

  .brand-table {
    :deep(.el-table__header) {
      th {
        background-color: #f5f7fa;
        color: #666;
        font-weight: normal;
        height: 44px;
        padding: 8px 16px;
        border-bottom: 1px solid #e4e7ed;
      }
    }

    :deep(.el-table__body) {
      td {
        padding: 12px 16px;
      }
    }

    .brand-name {
      .brand-link {
        color: #005bff;
        text-decoration: none;

        &:hover {
          text-decoration: underline;
        }
      }
    }

    .status-tag {
      background-color: #d6e7d0;
      color: #38c426;
      border: none;
      border-radius: 4px;
      padding: 4px 8px;
    }

    .action-buttons {
      display: flex;
      gap: 8px;
      justify-content: center;

      .edit-btn,
      .delete-btn {
        padding: 8px;
        color: #666;
        border: none;
        background: transparent;

        &:hover {
          color: #005bff;
        }

        .el-icon {
          font-size: 16px;
        }
      }
    }
  }
}

:deep(.el-dropdown-menu) {
  padding: 4px 0;
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

  .el-dropdown-menu__item {
    padding: 8px 16px;
    font-size: 14px;
    color: #333;
    line-height: 24px;

    &:hover {
      background-color: #f5f7fa;
      color: #005bff;
    }

    &:focus {
      color: #005bff;
      background-color: #f0f7ff;
    }
  }
}

.add-brand-dialog {
  :deep(.el-dialog) {
    margin-top: 8vh !important;
    height: 85vh;
    display: flex;
    flex-direction: column;
  }

  :deep(.el-dialog__header) {
    margin: 0;
    padding: 20px 24px;
    border-bottom: 1px solid #e4e7ed;
  }

  :deep(.el-dialog__title) {
    display: inline-block;
    font-size: 36px !important;
    font-weight: 700 !important;
    line-height: 1.5;
    color: #333;
  }

  :deep(.el-dialog__body) {
    padding: 24px;
    flex: 1;
    overflow-y: auto;

    &::-webkit-scrollbar {
      width: 6px;
    }

    &::-webkit-scrollbar-thumb {
      background: #dcdfe6;
      border-radius: 3px;
    }

    &::-webkit-scrollbar-track {
      background: #f5f7fa;
    }
  }

  :deep(.el-dialog__footer) {
    padding: 16px 24px;
    border-top: 1px solid #e4e7ed;
    margin-top: auto;
  }

  .tip-box {
    padding: 12px 16px;
    background-color: #f0f7ff;
    color: #333;
    font-size: 16px;
    font-weight: 600;
    border-radius: 8px;
    margin-bottom: 24px;
  }

  .form-content {
    .form-item {
      margin-bottom: 24px;

      .label {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin-bottom: 12px;
      }

      .upload-tip {
        color: #666;
        font-size: 14px;
        margin-bottom: 12px;
      }

      .upload-container {
        display: flex;
        align-items: flex-start;
        gap: 20px;
      }

      .upload-area {
        flex: 1;
      }

      .upload-hint {
        margin-top: 8px;
        color: #999;
        font-size: 12px;
      }
    }
  }
}

.preview-image {
  position: relative;
  width: 120px;
  height: 120px;
  border-radius: 8px;
  overflow: hidden;
  border: 1px solid #e4e7ed;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }

  .delete-icon {
    position: absolute;
    top: 8px;
    right: 8px;
    padding: 4px;
    background-color: rgba(0, 0, 0, 0.5);
    border-radius: 50%;
    color: white;
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      background-color: rgba(0, 0, 0, 0.7);
    }
  }
}

.upload-area {
  width: 120px;
  height: 120px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border: 1px dashed #d9d9d9;
  border-radius: 8px;
  cursor: pointer;
  transition: border-color 0.3s;
  padding: 8px;

  &:hover {
    border-color: #409eff;
  }

  .el-button {
    margin-bottom: 8px;
  }

  .upload-hint {
    font-size: 12px;
    color: #999;
    text-align: center;
    line-height: 1.4;
  }
}

.upload-progress {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 4px;
  width: 100%;
  height: 100%;
  justify-content: center;

  .progress-text {
    font-size: 12px;
    color: #666;
  }
}

:deep(.el-progress__text) {
  font-size: 12px !important;
}
</style>
