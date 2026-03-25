<template>
  <div class="commodity-list-page">
    <div class="header">
      <div class="header-content">
        <h1 class="title">商品列表</h1>
        <div class="action-buttons">
          <el-dropdown trigger="click" class="add-dropdown">
            <el-button class="add-btn" type="primary" @click="handleAddProduct">
              添加商品
              <el-icon class="el-icon--right">
                <ArrowDown />
              </el-icon>
            </el-button>
          </el-dropdown>
          <el-dropdown trigger="click" class="download-dropdown">
            <el-button class="download-btn">
              下载
              <el-icon class="el-icon--right">
                <ArrowDown />
              </el-icon>
            </el-button>
          </el-dropdown>
        </div>
      </div>
    </div>

    <!-- 顶部操作栏 -->
    <div class="operation-bar">
      <div class="tab-list">
        <a
v-for="tab in tabs" :key="tab.key" href="#" class="tab-item" :class="{ active: activeTab === tab.key }"
          @click.prevent="handleTabClick(tab.key)">
          {{ tab.label }}
          <span class="count">{{ tab.count }}</span>
        </a>
      </div>
      <div class="tab-line"></div>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
v-model="params.query" placeholder="名称、货号、SKU、条形码" class="search-input"
        :class="{ 'has-value': params.query }" @keyup.enter="getProductList">
        <template #prefix>
          <el-icon>
            <Search />
          </el-icon>
        </template>
      </el-input>

      <el-select v-model="filterValue" placeholder="筛选器" class="filter-select" popper-class="filter-select-dropdown">

        <el-option label="类目" value="category" />
        <el-option label="品牌" value="brand" />
        <el-option label="照片" value="photo" />
        <el-option label="库存" value="stock" />
      </el-select>

      <el-select
v-model="sortValue" placeholder="创建日期" class="sort-select" popper-class="sort-select-dropdown"
        style="width: 240px;">
        <el-option label="创建日期（从新到旧）" value="createTime_desc" />
        <el-option label="创建日期（从旧到新）" value="createTime_asc" />
        <el-option label="商品名称（A-Z）" value="name_asc" />
        <el-option label="商品名称（Z-A）" value="name_desc" />
        <el-option label="价格（从低到高）" value="price_asc" />
        <el-option label="价格（从高到低）" value="price_desc" />
        <el-option label="评分（从高到低）" value="rating_desc" />
        <el-option label="评分（从低到高）" value="rating_asc" />
      </el-select>
    </div>

    <!-- 表格 -->
    <el-table :data="tableData" class="commodity-table" border>
      <el-table-column type="selection" width="50" fixed="left" align="center" />

      <!-- 照片列 -->
      <el-table-column fixed="left" label="照片" width="200" align="center">
        <template #default="scope">
          <div class="image-wrapper">
            <el-image :src="scope.row.imgF" :preview-src-list="scope.row.image" fit="contain" class="product-image">
              <template #error>
                <div class="image-error">
                  <el-icon>
                    <Picture />
                  </el-icon>
                </div>
              </template>
            </el-image>
          </div>
        </template>
      </el-table-column>

      <!-- 货号列 -->
      <el-table-column fixed="left" label="货号" width="200">
        <template #default="scope">
          <div class="product-id">
            <div class="id">{{ scope.row.code }}</div>
            <div class="sku">SKU {{ scope.row.sku }}</div>
          </div>
        </template>
      </el-table-column>

      <!-- 其他列的调整 -->
      <el-table-column prop="status" label="状态" width="100" align="center">
        <template #default="scope">
          <span class="status-tag" :style="getStatusStyle(scope.row.status)">
            {{ scope.row.status == '0' ? '销售中' : '归档' }}
          </span>
        </template>
      </el-table-column>

      <el-table-column prop="name" label="商品名称" min-width="300">
        <template #default="scope">
          <div class="product-name">
            <span class="name">{{ scope.row.name }}</span>
            <span class="translation">{{ scope.row.translation }}</span>
          </div>
        </template>
      </el-table-column>

      <!-- 其他列保持不变 -->
      <el-table-column prop="price" label="您的价格" width="120" />
      <el-table-column prop="num" label="在我的仓库里" width="120" />
      <el-table-column prop="barCode" label="条形码" width="200" />
      <el-table-column prop="eval" label="评价" width="100" />
      <el-table-column prop="rating" label="评级" width="100" />
      <el-table-column prop="contentRating" label="内容评级" width="120" />
      <el-table-column prop="frontVolume" label="体积" width="120" />
      <el-table-column prop="frontWeight" label="重量" width="120" />
      <el-table-column prop="createTime" label="创建日期" width="200" />

      <!-- 右侧固定列 -->
      <el-table-column fixed="right" label="操作" width="80">
        <template #default="scope">
          <el-dropdown trigger="click">
            <el-button link type="primary">
              <el-icon>
                <More />
              </el-icon>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleEditProduct(scope.row)">编辑商品</el-dropdown-item>
                <el-dropdown-item @click="handleEditMedia(scope.row)">编辑媒体内容</el-dropdown-item>
                <el-dropdown-item divided @click="handleStatusChange(scope.row)">
                  {{ scope.row.status === '1' ? '恢复' : '归档' }}
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加媒体编辑弹窗 -->
    <el-dialog v-model="mediaDialogVisible" title="编辑媒体内容" width="800px" class="media-dialog">
      <div class="media-tabs">
        <div
v-for="tab in mediaTabs" :key="tab.key" class="media-tab-item"
          :class="{ active: activeMediaTab === tab.key }" @click="activeMediaTab = tab.key">
          {{ tab.label }}
        </div>
      </div>

      <div class="media-content">
        <div class="media-header">
          上传{{ activeMediaTab === 'photo' ? '照片' : '颜色样本' }}
        </div>

        <!-- 通用上传区域 -->
        <div class="upload-area" @click="triggerUpload" @drop.prevent="handleDrop" @dragover.prevent>
          <input
ref="fileInput" type="file" multiple :accept="activeMediaTab === 'video' ? 'video/*' : 'image/*'"
            style="display: none" @change="handleFileChange" />
          <div class="upload-tip">
            <el-icon>
              <Upload />
            </el-icon>
            <div>请选择文件或将其拖文件到此区域</div>
            <div class="sub-tip">
              {{ activeMediaTab === 'video' ?
                '格式：MP4, MOV. 大小：不大于 100 MB' :
                '格式：JPEG, JPG, PNG, HEIC, WEBP. 大小：不大于 10 MB' }}
            </div>
          </div>
        </div>

        <!-- 预览区域 -->
        <div class="preview-area">
          <!-- 照片预览 -->
          <template v-if="activeMediaTab === 'photo'">
            <div class="tip-text">请挑选高质量的图片，从各个角度展示您的商品——这将有助于更便捷的商品与众不同。</div>
            <div class="image-grid">
              <div v-for="(image, index) in previewImages" :key="index" class="image-item">
                <img :src="image.url" alt="preview" />
                <div class="image-actions">
                  <el-icon class="delete-icon" @click="handleRemoveImage(index)">
                    <Delete />
                  </el-icon>
                </div>
              </div>
              <!-- 空白占位图 -->
              <div v-for="i in (30 - previewImages.length)" :key="`empty-${i}`" class="image-item empty">
                <div class="empty-placeholder"></div>
              </div>
            </div>
          </template>

          <!-- 颜色样本预览 -->
          <template v-else-if="activeMediaTab === 'colorSample'">
            <div class="tip-text">请上传商品的颜色样本图片，帮助买家更好地了解商品颜色。</div>
            <div class="image-grid">
              <div v-if="previewColorSample.length > 0" class="image-item">
                <img :src="previewColorSample[0].url" alt="color sample" />
                <div class="image-actions">
                  <el-icon class="delete-icon" @click="handleRemoveColorSample()">
                    <Delete />
                  </el-icon>
                </div>
              </div>
              <!-- 空白占位图 -->
              <div v-else class="image-item empty">
                <div class="empty-placeholder"></div>
              </div>
            </div>
          </template>
        </div>
      </div>

      <template #footer>
        <div class="dialog-footer">
          <el-button @click="mediaDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleMediaUpdate">确认</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 修改上传状态提示的模板 -->
    <div v-if="uploadStatus.show" class="upload-status">
      <div class="upload-status-content" :class="uploadStatus.type">
        <el-icon class="status-icon">
          <Loading v-if="uploadStatus.type === 'uploading'" />
          <CircleCheck v-else-if="uploadStatus.type === 'success'" />
          <CircleClose v-else-if="uploadStatus.type === 'error'" />
        </el-icon>
        <span class="status-text">{{ uploadStatus.message }}</span>
        <el-progress
v-if="uploadStatus.type === 'uploading'" :percentage="uploadStatus.progress" :show-text="false"
          :stroke-width="2" />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, reactive } from 'vue'
import { Search, More, Picture, ArrowDown, Delete, Upload, Loading, CircleCheck, CircleClose } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'

const router = useRouter()
import { getProductListApi, putProductApi, deleteProductApi, updateProductApi } from '@/api/ozon/warehouse'
const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
// 查询参数
const params = reactive({
  status: null,
  storeId: teamInfo.storeId,
  matchId: teamInfo.matchId,
  query: '',
})

// 定义商品数据类型
interface Product {
  image: string
  id: number
  detailId: number
  sku: string
  combinedCount: number
  status: string
  name: string
  price: string
  myWarehouse: number
  fbpWarehouse: number
  barcode: string
  rating: number
  grade: string
  contentRating: string
  visibility: string
  weight: string
  createTime: string
  imgUrl: string[]
  colorSample: string
}

// 当前选中的标签
const activeTab = ref('all')

// 处理标签点击
const handleTabClick = (key: string) => {
  activeTab.value = key
  // 这里可以添加其他处理逻辑，比如更新表格数据等
}

const filterValue = ref('')
const sortValue = ref('createTime_desc')

// 修改表格数据为响应式
const allProducts = ref<any[]>([])

// 计算不同状态的商品数量
const getStatusCounts = computed(() => {
  const counts = {
    all: 0,
    selling: 0,
    preparing: 0,
    error: 0,
    pending: 0,
    removed: 0,
    archive: 0
  }

  allProducts.value.forEach(product => {
    if (product.status === '1') {
      counts.archive++
    } else if (product.status === '0') {
      counts.selling++
      counts.all++
    }
  })

  return counts
})

// 保持所有状态标签的显示
const tabs = computed(() => [
  { key: 'all', label: '所有', count: getStatusCounts.value.all },
  { key: 'selling', label: '销售中', count: getStatusCounts.value.selling },
  { key: 'preparing', label: '准备销售', count: getStatusCounts.value.preparing },
  { key: 'error', label: '错误', count: getStatusCounts.value.error },
  { key: 'pending', label: '待修改', count: getStatusCounts.value.pending },
  { key: 'removed', label: '商品已下架', count: getStatusCounts.value.removed },
  { key: 'archive', label: '档案', count: getStatusCounts.value.archive }
])

// 表格数据过滤逻辑保持简单
const tableData = computed(() => {
  switch (activeTab.value) {
    case 'archive':
      return allProducts.value.filter(p => p.status === '1')
    case 'selling':
      return allProducts.value.filter(p => p.status === '0')
    case 'all':
    default:
      return allProducts.value.filter(p => p.status === '0')
  }
})



// 添加商品
const handleAddProduct = () => {
  router.push('/ozonProduct/commodityAdd')
}

// 编辑商品
const handleEditProduct = (row: any) => {
  // 将商品数据存储到 localStorage
  localStorage.setItem('editProduct', JSON.stringify(row))
  router.push(`/ozonProduct/CommodityUpdate`)
}

// 修改处理状态变更的方法
const handleStatusChange = async (row: any) => {
  const index = allProducts.value.findIndex(p => p.detailId === row.detailId)
  if (allProducts.value[index].status == '1') {
    await putProductApi(row.detailId)
  } else if (allProducts.value[index].status == '0') {
    await deleteProductApi(row.detailId)
  }
  // 重新获取商品列表
  await getProductList()
  ElMessage.success('更新成功')
}

// 获取状态标签的样式
const getStatusStyle = (status: string) => {
  const styleMap: Record<string, { background: string; color: string }> = {
    '0': {
      background: '#f0f9eb',
      color: '#67c23a'
    },
    '1': {
      background: '#ffebeb',
      color: '#ff4d4f'
    }
  }

  return styleMap[status] || { background: '#f4f4f5', color: '#909399' }
}

// 媒体编辑弹窗相关的状态
const mediaDialogVisible = ref(false)
const currentProduct = ref<Product | null>(null)

// 添加媒体编辑相关变量和常量
const activeMediaTab = ref('photo')
const fileInput = ref<HTMLInputElement | null>(null)

const mediaTabs = [
  { key: 'photo', label: '照片' },
  { key: 'colorSample', label: '颜色样本' }
]

// 文件上传相关函数
const triggerUpload = () => {
  fileInput.value?.click()
}

const handleDrop = (event: DragEvent) => {
  const files = event.dataTransfer?.files
  if (files) {
    handleFiles(Array.from(files))
  }
}

const handleFileChange = (event: Event) => {
  const files = (event.target as HTMLInputElement).files
  if (files) {
    handleFiles(Array.from(files))
  }
}

// 添加上传状态管理
const uploadStatus = reactive({
  show: false,
  type: 'uploading', // uploading, success, error
  message: '',
  progress: 0
})

// 修改 handleFiles 函数
const handleFiles = async (files: File[]) => {
  const totalFiles = files.length
  let uploadedFiles = 0

  uploadStatus.show = true
  uploadStatus.type = 'uploading'
  uploadStatus.message = '正在上传...'
  uploadStatus.progress = 0

  for (const file of files) {
    try {
      const formData = new FormData()
      formData.append('file', file)

      const response = await fetch(import.meta.env.VITE_UPLOAD_URL, {
        method: 'POST',
        body: formData
      })

      const result = await response.json()
      const url = result.data

      // 更新进度
      uploadedFiles++
      uploadStatus.progress = Math.round((uploadedFiles / totalFiles) * 100)
      uploadStatus.message = `正在上传 ${uploadedFiles}/${totalFiles}`

      // 根据当前标签页添加到对应的预览列表
      switch (activeMediaTab.value) {
        case 'photo':
          previewImages.value.push({ url })
          break
        case 'colorSample':
          previewColorSample.value = [{ url }]
          break
      }
    } catch (error) {
      console.error('Upload failed:', error)
      uploadStatus.type = 'error'
      uploadStatus.message = '上传失败，请重试'
      setTimeout(() => {
        uploadStatus.show = false
      }, 3000)
      return
    }
  }

  // 上传成功
  uploadStatus.type = 'success'
  uploadStatus.message = '上传成功'
  setTimeout(() => {
    uploadStatus.show = false
  }, 3000)
}

// 删除预览内容的处理函数
const handleRemoveImage = (index: number) => {
  previewImages.value.splice(index, 1)
}

const handleRemoveColorSample = () => {
  previewColorSample.value = []
}

// 处理编辑媒体内容
const handleEditMedia = (row: Product) => {
  currentProduct.value = row
  mediaDialogVisible.value = true

  // 加载当前商品的媒体内容到预览
  if (row.imgUrl && row.imgUrl.length > 0) {
    previewImages.value = row.imgUrl.map((url: string) => ({ url }))
  }

  if (row.colorSample) {
    previewColorSample.value = [{ url: row.colorSample }]
  }
}

// 处理媒体信息更新
const handleMediaUpdate = async () => {
  if (currentProduct.value) {
    const index = allProducts.value.findIndex(p => p.detailId === currentProduct.value?.detailId)
    if (index !== -1) {
      // 更新媒体相关字段
      allProducts.value[index] = {
        ...allProducts.value[index],
        imgUrl: previewImages.value.map(img => img.url),
        colorSample: previewColorSample.value[0]?.url || ''
      }
    }
    const data = JSON.parse(JSON.stringify(allProducts.value[index]))
    data.feature = JSON.stringify(data.feature)
    data.imgUrl = JSON.stringify(data.imgUrl)
    data.property = JSON.stringify(data.property)
    await updateProductApi(data)
    ElMessage.success('更新成功')
    // 重新获取商品列表
    await getProductList()
  }
  mediaDialogVisible.value = false
}

// 添加预览状态
const previewImages = ref<{ url: string }[]>([])
const previewColorSample = ref<{ url: string }[]>([])

// 获取商品列表
const getProductList = async () => {
  const res = await getProductListApi(params)
  allProducts.value = res.map((item: any) => {
    const imgF = JSON.parse(item.imgUrl)
    item.feature = JSON.parse(item.feature)
    item.imgUrl = JSON.parse(item.imgUrl)
    item.property = JSON.parse(item.property)
    if (imgF.length > 0) {
      item.imgF = imgF[0]
    } else {
      item.imgF = ''
    }
    return item
  })
}
onMounted(() => {
  getProductList()
})

// 添加相关脚本
</script>

<style scoped lang="less">
div {
  box-sizing: border-box;
}

.commodity-list-page {
  padding-top: 30px;
  width: 100%;
  background-color: #FFF;
  margin-bottom: 40px;
  min-height: 80vh;
  padding-right: 8px;

  .header {
    width: 100%;
    margin-bottom: 50px;

    .header-content {
      width: 1400px;
      margin: 0 auto;
      display: flex;
      justify-content: space-between;
      align-items: center;

      .title {
        font-size: 32px;
        font-weight: 700;
        color: #333;
        margin: 0;
      }

      .action-buttons {
        display: flex;
        gap: 12px;

        .add-dropdown {
          .add-btn {
            background: #eff2f6;
            border-color: #e4e7ed;
            color: #005bff;
            font-weight: 700;
            height: 40px;
            padding: 0 20px;
            font-size: 18px;
            display: flex;
            align-items: center;

            &:hover {
              background: #ecf5ff;
              border-color: #c6e2ff;
              color: #409eff;
            }

            .el-icon {
              margin-left: 20px;
              font-size: 18px;
              font-weight: bold;
            }
          }
        }

        .download-dropdown {
          .download-btn {
            background: #eff2f6;
            border-color: #e4e7ed;
            color: #005bff;
            font-weight: 700;
            height: 40px;
            padding: 0 20px;
            font-size: 18px;
            display: flex;
            align-items: center;

            &:hover {
              background: #ecf5ff;
              border-color: #c6e2ff;
              color: #409eff;
            }

            .el-icon {
              margin-left: 10px;
              font-size: 18px;
              font-weight: bold;
            }
          }
        }

        :deep(.el-dropdown) {
          .el-button {
            display: flex;
            align-items: center;
            justify-content: center;
          }
        }
      }
    }
  }

  .operation-bar {
    width: 1400px;
    margin: 0 auto;
    margin-bottom: 30px;

    .tab-list {
      display: flex;
      gap: 10px;
      width: 800px;

      .tab-item {
        position: relative;
        color: #333;
        text-decoration: none;
        font-size: 16px;
        padding: 0 4px 16px;
        font-weight: 500;
        cursor: pointer;
        transition: color 0.3s;

        &:hover {
          color: #005bff;
        }

        &.active {
          color: #005bff;

          &::after {
            content: '';
            position: absolute;
            bottom: -1px;
            left: 0;
            width: 100%;
            height: 2px;
            background-color: #005bff;
            transition: background-color 0.3s;
          }
        }

        .count {
          display: inline-flex;
          align-items: center;
          justify-content: center;
          min-width: 20px;
          height: 20px;
          padding: 0 6px;
          margin-left: 6px;
          background-color: #f0f2f5;
          border-radius: 10px;
          font-size: 13px;
          color: #666;
          font-weight: normal;
        }
      }
    }

    .tab-line {
      width: 800px;
      height: 3px;
      background-color: #e4e7ed;
    }
  }

  .search-bar {
    display: flex;
    gap: 12px;
    width: 1400px;
    margin: 0 auto;
    margin-bottom: 20px;

    .search-input {
      width: 431px;
      height: 48px;

      font-size: 18px;

      :deep(.el-input__wrapper) {
        background-color: #eff2f6;
        box-shadow: none;
        border: 1px solid transparent;
        height: 48px;
        padding: 0 20px;
        border-radius: 10px;

        &.is-focus,
        &:hover {
          border-color: #2f9bf9;
          box-shadow: 0 0 0 1px #2f9bf9;
          background-color: #FFF;
        }

        .el-input__prefix {
          color: #909399;
          font-size: 18px;
        }

        .el-input__inner {
          font-size: 18px;
          height: 48px;
        }
      }

      &.has-value {
        :deep(.el-input__wrapper) {
          border-color: #2f9bf9;
          box-shadow: 0 0 0 1px #2f9bf9;
          background-color: #FFF;
        }
      }
    }

    .filter-select,
    .sort-select {
      width: 160px;

      :deep(.el-input__wrapper) {
        background-color: #eff2f6;
        box-shadow: none;
        border: 1px solid transparent;
        height: 48px;
        padding: 0 20px;
        border-radius: 10px;

        &.is-focus,
        &:hover,
        &.is-selected {
          border-color: #2f9bf9;
          box-shadow: 0 0 0 1px #2f9bf9;
          background-color: #FFF;
        }

        .el-input__prefix {
          .el-icon {
            color: #909399;
            font-size: 18px;
            margin-right: 8px;
          }
        }

        .el-input__suffix {
          .el-icon {
            color: #909399;
            font-size: 18px;
          }
        }

        .el-input__inner {
          font-size: 18px;
          height: 48px;
          color: #333;
          font-weight: 400;

          &::placeholder {
            color: #909399;
            font-size: 18px;
          }
        }
      }

      &.is-selected {
        :deep(.el-input__wrapper) {
          border-color: #2f9bf9;
          box-shadow: 0 0 0 1px #2f9bf9;
          background-color: #FFF;
        }

        .el-input__inner {
          color: #333;
        }
      }
    }
  }

  .commodity-table {
    margin-right: 8px;
  }

  :deep(.el-table) {
    // 表格基础样式
    border: none;
    overflow-x: auto;

    // 表头样式
    .el-table__header {
      th {
        background-color: #f8f9fa;
        color: #606266;
        font-size: 14px;
        font-weight: 500;
        height: 48px;
        border-bottom: 1px solid #e4e7ed;
      }
    }

    // 表格行样式
    .el-table__row {
      td {
        padding: 12px 0;
        height: 92px;
        border-bottom: 1px solid #e4e7ed;
      }

      &:hover {
        background-color: #f5f7fa;
      }
    }

    // 图片单元格样式
    .image-wrapper {
      width: 72px;
      height: 72px;
      padding: 4px;
      border: 1px solid #e4e7ed;
      border-radius: 4px;
      margin: 0 auto;

      .product-image {
        width: 100%;
        height: 100%;
        object-fit: contain;
      }

      .image-error {
        width: 100%;
        height: 100%;
        display: flex;
        align-items: center;
        justify-content: center;
        background: #f5f7fa;
        color: #909399;
      }
    }

    // 货号列样式
    .product-id {
      .id {
        font-size: 14px;
        color: #333;
        margin-bottom: 4px;
      }

      .sku {
        font-size: 12px;
        color: #909399;
        margin-bottom: 2px;
      }

      .combined {
        font-size: 12px;
        color: #909399;
      }
    }

    // 状态标签样式
    .status-tag {
      display: inline-block;
      padding: 2px 8px;
      border-radius: 4px;
      font-size: 12px;
      transition: all 0.3s;
    }

    // 商品名称样式
    .product-name {
      display: flex;
      flex-direction: column;
      gap: 4px;

      .name {
        font-size: 14px;
        color: #333;
        line-height: 1.4;
      }

      .translation {
        font-size: 12px;
        color: #909399;
      }
    }

    // 价格列样式
    .price-column {
      font-size: 14px;
      color: #333;
      font-weight: 500;
    }

    // 数量列样式
    .quantity-column {
      font-size: 14px;
      color: #333;
      text-align: center;
    }
  }
}

// 下拉菜单样式
:deep(.filter-select-dropdown),
:deep(.sort-select-dropdown) {
  border-radius: 12px;
  margin-top: 8px;

  .el-select-dropdown__item {
    padding: 12px 20px;
    font-size: 18px;
    color: #333;
    height: 48px;
    line-height: 24px;

    &.selected {
      color: #2f9bf9;
      font-weight: 500;
      background-color: #FFF;
    }

    &:hover {
      background-color: #f5f7fa;
    }
  }

  .el-popper__arrow {
    display: none;
  }
}

// 修改选中状态的全局样式
:deep(.el-select) {

  .el-input__wrapper.is-focus,
  .el-input__wrapper:has(.el-select__input:not(:placeholder-shown)),
  .el-select__input:not(:placeholder-shown)~.el-input__wrapper {
    border-color: #2f9bf9;
    box-shadow: 0 0 0 1px #2f9bf9;
    background-color: #FFF;
  }

  &.is-selected {
    .el-input__wrapper {
      border-color: #2f9bf9;
      box-shadow: 0 0 0 1px #2f9bf9;
      background-color: #FFF;
    }
  }
}

// 添加下拉菜单样式
:deep(.el-dropdown-menu) {
  padding: 8px 0;
  border-radius: 8px;

  .el-dropdown-menu__item {
    padding: 8px 20px;
    font-size: 14px;
    line-height: 1.5;
    color: #333;

    &:hover {
      background-color: #f5f7fa;
      color: #2f9bf9;
    }

    &.is-disabled {
      color: #c0c4cc;
      cursor: not-allowed;
    }

    &.el-dropdown-menu__item--divided {
      border-top: 1px solid #ebeef5;
      margin: 6px 0;
      padding-top: 6px;
    }
  }
}

.media-dialog {
  :deep(.el-dialog__body) {
    padding: 0;
  }

  .media-tabs {
    display: flex;
    border-bottom: 1px solid #e4e7ed;
    padding: 0 20px;

    .media-tab-item {
      padding: 12px 16px;
      cursor: pointer;
      color: #666;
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
    }
  }

  .media-content {
    padding: 20px;

    .media-header {
      font-weight: 700;
      font-size: 24px;
      margin-bottom: 16px;
    }

    .tip-text {
      margin-bottom: 16px;
      color: #666;
      font-size: 14px;
    }

    .upload-area {
      border: 2px dashed #e4e7ed;
      border-radius: 8px;
      height: 200px;
      display: flex;
      align-items: center;
      justify-content: center;
      cursor: pointer;
      margin-bottom: 20px;

      &:hover {
        border-color: #005bff;
      }

      .upload-tip {
        text-align: center;
        color: #666;

        .el-icon {
          font-size: 32px;
          margin-bottom: 8px;
        }

        .sub-tip {
          font-size: 12px;
          margin-top: 8px;
          color: #999;
        }
      }
    }

    .preview-area {

      .image-grid,
      .video-grid {
        display: grid;
        grid-template-columns: repeat(6, 1fr);
        gap: 12px;
        padding: 16px;
        background: #f5f7fa;
        border-radius: 8px;

        .image-item,
        .video-item {
          aspect-ratio: 1;
          position: relative;
          border-radius: 4px;
          overflow: hidden;
          background-color: #e4e7ed;

          img,
          video {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }

          &.empty {
            background-color: #e4e7ed;
          }

          .image-actions {
            position: absolute;
            top: 0;
            right: 0;
            padding: 4px;
            display: none;

            .delete-icon {
              color: #fff;
              font-size: 16px;
              cursor: pointer;
              background: rgba(0, 0, 0, 0.5);
              padding: 4px;
              border-radius: 4px;

              &:hover {
                background: rgba(0, 0, 0, 0.7);
              }
            }
          }

          &:hover .image-actions {
            display: block;
          }
        }

        .video-item {
          aspect-ratio: 16/9;

          video {
            width: 100%;
            height: 100%;
            object-fit: contain;
          }
        }
      }
    }
  }
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 20px;
  border-top: 1px solid #e4e7ed;
}

// 修改上传状态提示的模板
.upload-status {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 9999;

  .upload-status-content {
    display: flex;
    align-items: center;
    padding: 12px 20px;
    border-radius: 4px;
    color: #fff;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    &.uploading {
      background: rgba(0, 0, 0, 0.75);

      .status-icon {
        animation: rotating 1s linear infinite;
      }
    }

    &.success {
      background: rgba(67, 160, 71, 0.9);
    }

    &.error {
      background: rgba(244, 67, 54, 0.9);
    }

    .status-icon {
      font-size: 20px;
      margin-right: 8px;
    }

    .status-text {
      font-size: 14px;
      margin-right: 12px;
      white-space: nowrap;
    }

    :deep(.el-progress) {
      width: 60px;
      margin-left: 8px;

      .el-progress-bar__inner {
        background-color: #fff;
      }
    }
  }
}

@keyframes rotating {
  from {
    transform: rotate(0deg);
  }

  to {
    transform: rotate(360deg);
  }
}
</style>