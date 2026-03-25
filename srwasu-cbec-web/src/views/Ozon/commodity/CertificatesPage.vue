<template>
  <div class="page-container ">
    <div class="certificates-page">
      <div class="header">
        <h1 class="title">质量证书</h1>
        <div class="header-buttons">
          <el-button class="no-doc-btn" plain>无证书商品</el-button>
          <el-button class="add-doc-btn" type="primary" @click="handleAddDoc">添加证书</el-button>
        </div>
      </div>

      <!-- 状态标签栏 -->
      <div class="status-tabs-wrapper">
        <div class="status-tabs">
          <div
v-for="tab in statusTabs" :key="tab.value" class="tab-item"
            :class="{ active: currentStatus === tab.value }" @click="currentStatus = tab.value">
            {{ tab.label }}
          </div>
        </div>
      </div>

      <!-- 筛选栏 -->
      <div class="filter-bar">
        <el-select v-model="type" class="filter-select" popper-class="custom-select-dropdown">
          <el-option v-for="item in docTypeFileOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>

        <el-select v-model="fifterType" class="filter-select" popper-class="custom-select-dropdown">
          <el-option v-for="item in searchOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>

        <el-input v-model="query" placeholder="请输入" class="search-input" @keyup.enter="handleSearch">
          <template #prefix>
            <el-icon>
              <Search />
            </el-icon>
          </template>
        </el-input>
      </div>

      <!-- 表格 -->
      <el-table :data="tableData" style="width: 100%" :header-cell-style="{ background: '#f5f7fa', color: '#333' }">
        <el-table-column label="号码/名称" min-width="200">
          <template #default="scope">
            <div class="cert-info">
              <div class="cert-number">{{ scope.row.code }}</div>
              <div class="cert-name">{{ scope.row.name }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="type" label="证书类型" width="250" />
        <el-table-column prop="status" label="状态" width="150">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)" class="status-tag">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="startTime" label="发证日期" width="150" />
        <el-table-column prop="endTime" label="过期日期" width="120" />
        <el-table-column prop="productNum" label="已添加的商品数" width="150" align="center" />
        <el-table-column prop="productRefuseNum" label="已拒绝的商品数" width="150" align="center" />
        <el-table-column fixed="right" label="操作" width="80">
          <template #default="scope">
            <el-dropdown trigger="click" @command="(command) => handleCommand(command, scope.row)">
              <el-button link type="primary" class="more-btn">
                <el-icon>
                  <More />
                </el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="edit">编辑</el-dropdown-item>
                  <el-dropdown-item command="delete">删除</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-bar">
        <span class="total-info">{{ pageNo }}页，共{{ total }}个，在页面上：</span>
        <el-select v-model="pageSize" class="page-size-select">
          <el-option :value="10" label="10" />
          <el-option :value="20" label="20" />
          <el-option :value="50" label="50" />
        </el-select>
      </div>

      <!-- 删除确认对话框 -->
      <el-dialog v-model="deleteDialogVisible" title="是否删除证书?" width="400px" :show-close="false" class="delete-dialog">
        <div class="dialog-content">
          某些类目的商品必须附带证书才能出售。如果删除这些商品的证书，则会将其隐藏。
        </div>
        <template #footer>
          <div class="dialog-footer">
            <el-button class="delete-btn" type="primary" @click="confirmDelete">
              是，删除
            </el-button>
            <el-button class="cancel-btn" @click="deleteDialogVisible = false">
              否，保留
            </el-button>
          </div>
        </template>
      </el-dialog>

      <!-- 添加证书抽屉 -->
      <el-drawer
v-model="addDrawerVisible" title="添加证书" direction="rtl" size="600px" :show-close="true"
        class="add-cert-drawer" @close="handleDrawerClose">
        <div class="drawer-content">
          <h2 class="section-title">主要信息</h2>

          <!-- 文档类型 -->
          <div class="form-item">
            <OzonCustomDrop
v-model="certForm.typeId" label="文档类型" required :options="docTypeOptions"
              @update:model-value="handleDocTypeChange" />
          </div>
          <div class="form-item" v-if="standardTypeOptions.length > 0">
            <OzonCustomDrop v-model="certForm.typeChildrenId" label="符合要求的类型" :options="standardTypeOptions" />
          </div>

          <!-- 名称 -->
          <div class="form-item">
            <OzonCustomInput v-model="certForm.name" label="名称" />
          </div>

          <!-- 文件编号 -->
          <div class="form-item">
            <OzonCustomInput v-model="certForm.code" label="文件编号" />
          </div>

          <!-- 日期选择部分 -->
          <div class="form-item">
            <div class="date-row">
              <div class="date-item">
                <OzonCustomDatePicker
v-model="certForm.startTime" label="发出日期" value-format="YYYY-MM-DD HH:mm:ss"
                  format="YYYY-MM-DD" />
              </div>
              <div class="date-item">
                <OzonCustomDatePicker
v-model="certForm.endTime" label="过期日期" value-format="YYYY-MM-DD HH:mm:ss"
                  format="YYYY-MM-DD" :disabled="certForm.isMaxTime == 1" />
                <div class="no-limit-checkbox">
                  <el-checkbox
:model-value="certForm.isMaxTime === 1"
                    @update:model-value="(val) => certForm.isMaxTime = val ? 1 : 0">
                    无限期
                  </el-checkbox>
                </div>
              </div>
            </div>
          </div>

          <h2 class="section-title">证书扫描件</h2>
          <div class="upload-section">
            <el-upload
ref="uploadRef" class="upload-box" drag :action="uploadUrl" :show-file-list="false" :limit="1"
              :on-success="handleUploadSuccess" :on-error="handleUploadError" :before-upload="beforeUpload"
              accept=".pdf,.jpg,.jpeg,.png">
              <template v-if="!certForm.docUrl">
                <div class="upload-content">
                  <el-icon class="upload-icon">
                    <Document />
                  </el-icon>
                  <div class="upload-text">
                    请选择文件或将文件拖到此处
                  </div>
                  <div class="upload-tip">
                    文件格式为 PDF、JPG、PNG，文件不超过 10 MB
                  </div>
                </div>
              </template>
            </el-upload>

            <!-- 显示已上传文件 -->
            <div v-if="certForm.docUrl" class="file-list">
              <div class="file-item">
                <div class="file-info">
                  <el-icon class="file-icon">
                    <Document />
                  </el-icon>
                  <span class="file-name">{{ getFileName(certForm.docUrl) }}</span>
                </div>
                <el-icon class="delete-icon" @click="handleRemoveFile">
                  <Delete />
                </el-icon>
              </div>
            </div>
          </div>

          <!-- 商品区域 -->
          <div class="products-section">
            <div class="section-header">
              <h2 class="section-title">商品：{{ certProductList.length }}</h2>
              <div class="header-right">
                <el-button class="clear-btn" link @click="handleClearProducts" v-if="certProductList.length > 0">
                  清空
                </el-button>
              </div>
            </div>

            <div class="products-header">
              <div class="title">所有商品</div>
              <div class="add-buttons">
                <el-button type="primary" plain class="add-btn" @click="handleManualAdd">
                  从 XLS 添加
                </el-button>
                <el-button type="primary" plain class="add-btn" @click="handleManualAdd">
                  手动添加
                </el-button>
              </div>
            </div>

            <!-- 商品表格 -->
            <el-table :data="certProductList" style="width: 100%" class="product-table">
              <el-table-column label="照片" width="80">
                <template #default="scope">
                  <el-image :src="scope.row.imgF" class="product-image" fit="cover" />
                </template>
              </el-table-column>
              <el-table-column label="OZON SKU" prop="sku" width="150" />
              <el-table-column label="货号" prop="code" width="200" />
              <el-table-column label="商品名称" prop="name" min-width="300" />
            </el-table>

          </div>
        </div>

        <!-- 底部按钮 -->
        <template #footer>
          <div class="drawer-footer">
            <el-button class="cancel-btn" @click="handleDrawerClose">取消</el-button>
            <el-button type="primary" class="submit-btn" @click="handleSave">
              {{ isEditing ? '保存修改' : '保存' }}
            </el-button>
          </div>
        </template>
      </el-drawer>

      <!-- 手动添加商品抽屉 -->
      <el-drawer
v-model="addProductDrawerVisible" :title="`手动添加商品：${selectedCount}个`" direction="rtl" size="600px"
        :show-close="false" class="add-product-drawer">
        <!-- 返回按钮 -->
        <template #header>
          <div class="drawer-header">
            <el-button class="back-btn" link @click="handleBackToCert">
              <div class="back-content">
                <el-icon>
                  <ArrowLeft />
                </el-icon>
                <div class="back-text">
                  <span class="back-title">手动添加商品：{{ selectedCount }}个</span>
                </div>
              </div>
            </el-button>
          </div>
        </template>

        <div class="drawer-content">
          <!-- 搜索框 -->
          <el-input
v-model="searchProductText" placeholder="SKU、货号、条形码、名称 " class="search-input"
            @keyup.enter="handleProductSearch">
            <template #prefix>
              <el-icon class="search-icon">
                <Search />
              </el-icon>
            </template>
          </el-input>

          <!-- 商品表格 -->
          <el-table
:data="searchProductList" style="width: 100%" class="product-table"
            @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="50" />
            <el-table-column label="照片" width="80">
              <template #default="scope">
                <el-image :src="scope.row.imgF" class="product-image" />
              </template>
            </el-table-column>
            <el-table-column label="OZON SKU" prop="sku" width="120" />
            <el-table-column label="货号" prop="code" width="120" />
            <el-table-column label="商品名称" prop="name" min-width="200" />
          </el-table>
        </div>

        <!-- 底部按钮 -->
        <template #footer>
          <div class="drawer-footer">
            <el-button class="cancel-btn" @click="addProductDrawerVisible = false">
              取消选择
            </el-button>
            <el-button type="primary" class="confirm-btn" @click="handleConfirmAdd" :disabled="selectedCount === 0">
              确认
            </el-button>
          </div>
        </template>
      </el-drawer>

      <!-- 上传状态提示 -->
      <div v-if="uploadStatus.show" class="upload-status-tip">
        <div class="upload-status-content" :class="uploadStatus.type">
          <div class="status-icon">
            <el-icon v-if="uploadStatus.type === 'uploading'" class="loading">
              <Loading />
            </el-icon>
            <el-icon v-else-if="uploadStatus.type === 'success'" class="success">
              <CircleCheckFilled />
            </el-icon>
            <el-icon v-else-if="uploadStatus.type === 'error'" class="error">
              <CircleCloseFilled />
            </el-icon>
          </div>
          <span class="status-text">{{ uploadStatus.message }}</span>
          <el-progress 
            v-if="uploadStatus.type === 'uploading'"
            :percentage="uploadProgress" 
            :show-text="false"
            :stroke-width="2"
            class="upload-progress"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, watch } from 'vue'
import { Search, More, Upload, ArrowLeft, Document, Delete, Loading, CircleCheckFilled, CircleCloseFilled } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getCertificateCategoryApi, getProductListApi, updateProductCertificateApi, getProductCertificateApi, addProductCertificateApi, deleteProductCertificateApi, getProductCertificateProductApi, getProductCertificateByIdApi } from '@/api/ozon/warehouse'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import OzonCustomDrop from '@/views/Ozon/components/OzonCustomDrop.vue'
import OzonCustomDatePicker from '@/views/Ozon/components/OzonCustomDatePicker.vue'
const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
// 状态标签数据
const statusTabs = [
  { label: '所有', value: 'all' },
  { label: '等待审核', value: 'pending' },
  { label: '审查中', value: 'reviewing' },
  { label: '被拒绝', value: 'rejected' },
  { label: '已被批准', value: 'approved' }
]
const currentStatus = ref('all')
const type = ref('')
const fifterType = ref('')
const query = ref('')
const pageSize = ref(10)
const pageNo = ref(1)
const total = ref(0)

// 先定义 docTypeOptions
const docTypeOptions = ref<Array<{
  label: string;
  value: string | number;
  child: any[];
}>>([])


const searchOptions = [
  { label: '筛选器: 所有', value: '' },
  { label: '筛选器: 证书编号', value: 2 },
  { label: '筛选器: 货号', value: 1 }
]
const docTypeFileOptions = ref<Array<{
  label: string;
  value: string | number;
  child: any[];
}>>([])

// 修改表格数据
const tableData = ref([
])

// 获取证书列表
const getCertificateList = async () => {
  const res = await getProductCertificateApi({
    storeId: teamInfo.storeId,
    matchId: teamInfo.matchId,
    query: query.value,
    type: type.value,
    fifterType: fifterType.value,
    pageNo: pageNo.value,
    pageSize: pageSize.value
  })
  tableData.value = res.list
  total.value = res.total
}

// 修改状态标签的类型获取函数
const getStatusType = (status: string) => {
  switch (status) {
    case '被拒绝':
      return 'danger'
    case '等待审核':
      return 'warning'
    case '审查中':
      return 'warning'
    case '已被批准':
      return 'success'
    default:
      return 'info'
  }
}


// 添加抽屉相关
const addDrawerVisible = ref(false)
const certForm = reactive({
  typeId: '',//证书类型ID
  typeChildrenId: '',//证书标准ID
  name: '',//证书名称
  code: '',//文件编号
  startTime: '',//开始时间
  endTime: '',//过期时间
  isMaxTime: 0,  // 0: 未选中, 1: 选中
  docUrl: '',// 证书扫描件
  productIds: [],// 商品ID
  matchId: teamInfo.matchId,
  storeId: teamInfo.storeId,
})

// 修改添加证书按钮点击事件
const handleAddDoc = async () => {
  Object.assign(certForm, {
    typeId: '',//证书类型ID
    typeChildrenId: '',//证书标准ID
    name: '',//证书名称
    code: '',//文件编号
    startTime: '',//开始时间
    endTime: '',//过期时间
    isMaxTime: 0,  // 重置为未选中状态
    docUrl: '',// 证书扫描件
    productIds: [],// 商品ID
    matchId: teamInfo.matchId,
    storeId: teamInfo.storeId,
  })
  addDrawerVisible.value = true
  certProductList.value = []
  productList.value = []
  searchProductList.value = []
}

// 删除相关的响应式变量
const deleteDialogVisible = ref(false)
const currentRow = ref<any>(null)

// 添加编辑相关的状态
const isEditing = ref(false)

// 处理编辑按钮点击
const handleEdit = async (id: number) => {
  isEditing.value = true
  const res = await getProductCertificateByIdApi(id)
  await getProductList()
  Object.assign(certForm, res)
  certForm.id = id
  if (res.productList && res.productList.length > 0) {
    certProductList.value = res.productList.map((item: any) => {
      item.imgUrl = JSON.parse(item.imgUrl)
      if (item.imgUrl.length > 0) {
        item.imgF = item.imgUrl[0]
      } else {
        item.imgF = ''
      }
      item.detailId = item.id
      return item
    })
  }
  // 打开抽屉
  addDrawerVisible.value = true
}

// 修改下拉菜单命令处理
const handleCommand = (command: string, row: any) => {
  switch (command) {
    case 'edit':
      certProductList.value = []
      productList.value = []
      searchProductList.value = []
      handleEdit(row.id)
      break
    case 'delete':
      handleDelete(row)
      break
  }
}

// 处理删除按钮点击
const handleDelete = (row: any) => {
  currentRow.value = row
  deleteDialogVisible.value = true
}

// 确认删除
const confirmDelete = async () => {
  await deleteProductCertificateApi(currentRow.value.id)
  ElMessage({
    type: 'success',
    message: `${currentRow.value.name} 已成功删除`
  })
  await getCertificateList()
  deleteDialogVisible.value = false
}

// 标准类型选项
const standardTypeOptions = ref<Array<{
  label: string;
  value: string | number;
}>>([])

// 处理文档类型变化
const handleDocTypeChange = (value: string | number) => {
  console.log('handleDocTypeChange triggered:', value)
  certForm.typeChildrenId = '' // 清空子类型选择
  const selectedType = docTypeOptions.value.find(item => item.value === value)
  if (selectedType?.child && selectedType.child.length > 0) {
    standardTypeOptions.value = selectedType.child
  } else {
    standardTypeOptions.value = []
  }
}

// 商品列表数据
const productList = ref([])

// 删除商品
const handleRemove = (row: any) => {
  // 处理删除逻辑
}

// 手动添加商品相关
const addProductDrawerVisible = ref(false)
const searchProductText = ref('')
const searchProductList = ref([
])
// 获取商品列表
const getProductList = async () => {
  const res = await getProductListApi({
    storeId: teamInfo.storeId,
    matchId: teamInfo.matchId,
    status: 0,
  })
  console.log(certProductList)
  console.log(res)
  productList.value = res.filter((item: any) => {
    return certProductList.value.findIndex((certItem: any) => certItem.detailId === item.detailId) === -1 && item.certificateId == null
  }).map((item: any) => {
    item.imgUrl = JSON.parse(item.imgUrl)
    if (item.imgUrl.length > 0) {
      item.imgF = item.imgUrl[0]
    } else {
      item.imgF = ''
    }
    return item
  })
  console.log(productList.value)
  searchProductList.value = productList.value
}
// 处理手动添加按钮点击
const handleManualAdd = async () => {
  searchProductText.value = ''
  await getProductList()
  addProductDrawerVisible.value = true
}

// 搜索商品
const handleProductSearch = async () => {
  await getProductList()
}
// 选中的商品数量
const selectedCount = ref(0)

// 添加证书页面的商品列表
const certProductList = ref([])

// 手动添加页面的商品列表和选中项
const selectedProducts = ref([])

// 保留这一个 handleSelectionChange 函数
const handleSelectionChange = (selection: any[]) => {
  selectedCount.value = selection.length
  selectedProducts.value = selection
}

// 处理确认添加商品
const handleConfirmAdd = () => {
  console.log(selectedProducts.value)
  // 将选中的商品添加到证书页面的商品列表
  certProductList.value = certProductList.value.concat(selectedProducts.value)
  console.log(certProductList.value)
  // 关闭手动添加抽屉
  addProductDrawerVisible.value = false
  // 打开添加证书抽屉
  addDrawerVisible.value = true
}

// 处理清空商品列表
const handleClearProducts = () => {
  certProductList.value = []
}

// 修改返回证书页面的处理函数
const handleBackToCert = () => {
  // 如果有未确认的选择，清空选择
  selectedProducts.value = []
  selectedCount.value = 0
  addProductDrawerVisible.value = false
  addDrawerVisible.value = true
}

// 修改抽屉关闭处理
const handleDrawerClose = () => {
  // 重置编辑状态
  isEditing.value = false
  // 关闭抽屉
  addDrawerVisible.value = false
}

// 处理保存
const handleSave = async () => {
  const productIds = certProductList.value.map((item: any) => {
    return item.detailId
  })
  const data = JSON.parse(JSON.stringify(certForm))
  data.endTime = data.isMaxTime == 1 ? null : data.endTime
  data.productIds = productIds.join(',')
  if (isEditing.value) {
    await updateProductCertificateApi(data)
    // 编辑模式下更新现有数据
    ElMessage({
      type: 'success',
      message: '修改成功'
    })
    await getCertificateList()
  } else {

    await addProductCertificateApi(data)
    ElMessage({
      type: 'success',
      message: '添加成功'
    })
    await getCertificateList()
  }

  // 关闭抽屉并重置表单
  handleDrawerClose()
}
const getProductCategoryList = async () => {
  const res = await getCertificateCategoryApi()

  // 修改文件类型选项
  docTypeFileOptions.value = res.map(item => ({
    label: item.name,
    value: item.id,
  }))
  docTypeFileOptions.value.push({
    label: '所有',
    value: '',
    child: []
  })

  // 修改文档类型选项，确保正确映射子类型
  docTypeOptions.value = res.map(item => ({
    label: item.name,
    value: item.id,
    child: item.childrenList ? item.childrenList.map(child => ({
      label: child.name,
      value: child.id
    })) : []
  }))
}

// 监听筛选条件变化
watch([type], async () => {
  await getCertificateList()
}, { deep: true })

// 监听分页变化
watch([pageSize, pageNo], async () => {
  await getCertificateList()
}, { deep: true })

// 搜索处理
const handleSearch = async () => {
  pageNo.value = 1 // 重置页码
  await getCertificateList()
}

const uploadUrl = import.meta.env.VITE_UPLOAD_URL
const uploadRef = ref()

// 上传状态
const uploadStatus = ref({
  show: false,
  type: 'uploading' as 'uploading' | 'success' | 'error',
  message: ''
})

// 上传进度
const uploadProgress = ref(0)

// 显示上传状态提示
const showUploadStatus = (type: 'uploading' | 'success' | 'error', message: string) => {
  uploadStatus.value = {
    show: true,
    type,
    message
  }
  
  // 成功或失败状态3秒后自动隐藏
  if (type !== 'uploading') {
    uploadProgress.value = 100
    setTimeout(() => {
      uploadStatus.value.show = false
      uploadProgress.value = 0
    }, 3000)
  }
  // 上传中状态添加进度效果
  else {
    uploadProgress.value = 0
    const interval = setInterval(() => {
      if (uploadProgress.value < 90) {
        uploadProgress.value += 10
      } else {
        clearInterval(interval)
      }
    }, 500)
  }
}

// 修改文件上传相关函数
const beforeUpload = (file: File) => {
  const isValidType = ['application/pdf', 'image/jpeg', 'image/png'].includes(file.type)
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!isValidType) {
    ElMessage.error('只能上传 PDF、JPG 或 PNG 格式的文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('文件大小不能超过 10MB!')
    return false
  }
  showUploadStatus('uploading', '正在上传文件...')
  return true
}

// 从URL获取文件名
const getFileName = (url: string) => {
  if (!url) return ''
  const decodedUrl = decodeURIComponent(url)
  return decodedUrl.split('/').pop() || decodedUrl
}

// 文件上传成功回调
const handleUploadSuccess = (response: any) => {
  uploadStatus.value.show = false
  uploadProgress.value = 100
  certForm.docUrl = response.data
  // 更新文件名显示
  const fileName = getFileName(response.data)
  ElMessage.success(`文件 ${fileName} 上传成功`)
  showUploadStatus('success', '文件上传成功')
}

// 删除文件处理函数
const handleRemoveFile = () => {
  certForm.docUrl = ''  // 清除文件URL
  uploadRef.value?.clearFiles()  // 清除上传组件的文件列表
  uploadStatus.value.show = false  // 隐藏状态提示
  uploadProgress.value = 0  // 重置进度条
}

// 文件上传错误处理函数
const handleUploadError = () => {
  uploadStatus.value.show = false
  uploadProgress.value = 0
  showUploadStatus('error', '上传失败，请重试')
  certForm.docUrl = ''  // 清除可能存在的文件URL
  uploadRef.value?.clearFiles()  // 清除上传组件的文件列表
}

onMounted(async () => {
  await getCertificateList()
  await getProductCategoryList()
})
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  background-color: #fff;
  height: 80vh;
}

.certificates-page {
  width: 80%;

  margin: 0 auto;
  margin-bottom: 50px;

  .header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;
    margin-top: 24px;

    .title {
      font-size: 32px;
      font-weight: 600;
      color: #333;
      margin: 0;
    }

    .header-buttons {
      display: flex;
      gap: 12px;

      .no-doc-btn {
        height: 40px;
        padding: 0 20px;
        border-radius: 8px;
        font-size: 14px;
        border: 1px solid #dcdfe6;
        color: #333;
        background: #fff;

        &:hover {
          border-color: #005bff;
          color: #005bff;
        }
      }

      .add-doc-btn {
        height: 40px;
        padding: 0 20px;
        border-radius: 8px;
        font-size: 14px;
        border: none;
        background: #005bff;
        color: #fff;

        &:hover {
          background: #004acc; // 鼠标悬停时背景变暗
        }

        &:active {
          background: #0033a3; // 点击时背景更暗
        }
      }
    }
  }

  .status-tabs-wrapper {
    background-color: #f5f7fa;
    padding: 4px;
    border-radius: 24px;
    margin-bottom: 24px;
    width: 500px;
  }

  .status-tabs {

    display: flex;
    gap: 4px; // 减小间距

    .tab-item {
      width: 80px;
      padding: 8px 8px;
      color: #333;
      font-size: 18px;
      cursor: pointer;
      border-radius: 10px;
      border: 1px solid transparent;
      transition: all 0.3s ease;
      background-color: transparent; // 移除单独的背景色
      text-align: center;

      &:hover:not(.active) {
        border-color: #dcdfe6;
      }

      &.active {
        color: #005bff;
        font-weight: 500;
        border-color: #005bff;
        background-color: #fff;
      }
    }
  }

  .filter-bar {
    display: flex;
    gap: 12px;
    margin-bottom: 24px;

    .filter-select {
      width: 180px;

      :deep(.el-input__wrapper) {
        background-color: #fff;
        border: 1px solid #dcdfe6;
        border-radius: 10px;
        padding: 0 16px;
        height: 40px;
        box-shadow: none;

        &.is-focus {
          border-color: #005bff;
          box-shadow: 0 0 0 1px #005bff;
        }

        &:hover {
          border-color: #005bff;
        }

        .el-input__inner {
          color: #333;
          font-size: 14px;
        }
      }
    }

    .search-input {
      width: 300px;

      :deep(.el-input__wrapper) {
        background-color: #f5f7fa;
        border: 1px solid transparent;
        border-radius: 10px;
        padding: 0 16px;
        height: 40px;
        box-shadow: none;

        &.is-focus {
          background-color: #fff;
          border-color: #005bff;
          box-shadow: 0 0 0 1px #005bff;
        }

        &:hover {
          background-color: #fff;
          border-color: #dcdfe6;
        }

        .el-input__inner {
          color: #333;
          font-size: 14px;

          &::placeholder {
            color: #999;
          }
        }

        .el-input__prefix {
          color: #999;
          font-size: 16px;
          margin-right: 8px;
        }
      }
    }
  }

  .cert-info {
    .cert-number {
      color: #005bff; // 蓝色链接样式
      font-size: 14px;
      margin-bottom: 4px;
      cursor: pointer;

      &:hover {
        text-decoration: underline;
      }
    }

    .cert-name {
      color: #999;
      font-size: 12px;
    }
  }

  .pagination-bar {
    display: flex;
    align-items: center;
    justify-content: flex-end;
    margin-top: 20px;
    padding: 12px 0;

    .total-info {
      color: #666;
      font-size: 14px;
      margin-right: 12px;
    }

    .page-size-select {
      width: 100px;
    }
  }

  :deep(.el-table) {
    // 表格整体样式
    border: none;

    // 表头样式
    th.el-table__cell {
      font-size: 14px;
      font-weight: normal;
      height: 50px;
      padding: 8px 12px;
      border-bottom: 1px solid #e4e7ed;
    }

    // 表格内容样式
    td.el-table__cell {
      padding: 16px 12px;
      border-bottom: 1px solid #e4e7ed;
    }

    // 去除表格边框
    &::before {
      display: none;
    }
  }

  // 状态标签样式
  .status-tag {
    border-radius: 4px;
    padding: 2px 8px;
    font-size: 12px;
  }

  // 更多按钮样式
  .more-btn {
    padding: 4px;

    .el-icon {
      font-size: 16px;
      color: #666;
    }

    &:hover .el-icon {
      color: #005bff;
    }
  }

  // 删除确认对话框样式
  :deep(.delete-dialog) {
    .el-dialog__header {
      padding: 24px 24px 0;
      margin-right: 0;

      .el-dialog__title {
        font-size: 20px;
        font-weight: 500;
        color: #333;
      }
    }

    .el-dialog__body {
      padding: 16px 24px;

      .dialog-content {
        font-size: 14px;
        color: #666;
        line-height: 1.6;
      }
    }

    .el-dialog__footer {
      padding: 0 24px 24px;

      .dialog-footer {
        display: flex;
        justify-content: flex-start;
        gap: 12px;

        .delete-btn {
          background-color: #005bff;
          border-color: #005bff;

          &:hover {
            background-color: #004acc;
            border-color: #004acc;
          }
        }

        .cancel-btn {
          color: #333;
          border-color: #dcdfe6;

          &:hover {
            color: #005bff;
            border-color: #005bff;
            background-color: #fff;
          }
        }

        .el-button {
          height: 40px;
          padding: 0 20px;
          font-size: 14px;
          border-radius: 8px;
        }
      }
    }
  }

  // 下拉菜单样式
  :deep(.el-dropdown-menu) {
    padding: 4px 0;
    border-radius: 8px;
    border: none;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    .el-dropdown-menu__item {
      padding: 8px 16px;
      font-size: 14px;
      color: #333;
      line-height: 1.5;

      &:hover {
        background-color: #f5f7fa;
        color: #005bff;
      }

      &.danger {
        color: #f56c6c;

        &:hover {
          background-color: #fef0f0;
        }
      }
    }
  }

  :deep(.add-cert-drawer) {
    .el-drawer__header {
      margin-bottom: 0;
      padding: 20px 24px;
      border-bottom: 1px solid #e4e7ed;

      .el-drawer__title {
        font-size: 20px;
        font-weight: 500;
        color: #333;
      }
    }

    .el-drawer__body {
      padding: 0;
    }

    .drawer-content {
      padding: 5px 24px;
      height: calc(100% - 50px);
      overflow-y: auto;

      .section-title {
        font-size: 20px;
        font-weight: 500;
        color: #333;
        margin: 0 0 24px;
      }

      .form-item {
        margin-bottom: 24px;

        .date-row {
          display: flex;
          gap: 16px;
          min-height: 50px; // 增加高度以容纳日期选择器和无限期选项

          .date-item {
            flex: 1;
            position: relative;

            .no-limit-checkbox {
              position: absolute;
              right: 0;
              bottom: -24px;
            }

            :deep(.el-date-editor) {
              width: 100%;
            }
          }
        }
      }

      .upload-section {
        margin-top: 16px;

        .upload-box {
          width: 100%;
          border: 2px dashed #dcdfe6;
          border-radius: 8px;

          &:hover {
            border-color: #005bff;
          }
        }

        .upload-content {
          padding: 20px;
          text-align: center;
          color: #666;

          .upload-icon {
            font-size: 28px;
            color: #999;
            margin-bottom: 8px;
          }

          .upload-text {
            font-size: 14px;
            margin-bottom: 4px;
          }

          .upload-tip {
            font-size: 12px;
            color: #999;
          }
        }

        .file-list {
          margin-top: 16px;

          .file-item {
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 12px;
            background-color: #f5f7fa;
            border-radius: 8px;

            .file-info {
              display: flex;
              align-items: center;
              gap: 8px;

              .file-icon {
                font-size: 24px;
                color: #666;
              }

              .file-name {
                font-size: 14px;
                color: #333;
                word-break: break-all;
                max-width: 300px;
              }
            }

            .delete-icon {
              font-size: 20px;
              color: #999;
              cursor: pointer;

              &:hover {
                color: #f56c6c;
              }
            }
          }
        }
      }

      .products-section {
        .section-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-bottom: 24px;

          .section-title {
            font-size: 20px;
            font-weight: 500;
            color: #333;
            margin: 0;
          }

          .clear-btn {
            color: #999;
            font-size: 14px;
            padding: 0;

            &:hover {
              color: #005bff;
            }
          }
        }

        .products-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          padding-bottom: 12px;
          border-bottom: 1px solid #e4e7ed;
          margin-bottom: 16px;

          .title {
            font-size: 16px;
            font-weight: 500;
            color: #333;
          }

          .add-buttons {
            display: flex;
            gap: 12px;

            .add-btn {
              height: 32px;
              padding: 0 16px;
              border-radius: 8px;
              font-size: 14px;

              &:hover {
                color: #005bff;
                border-color: #005bff;
                background-color: #fff;
              }
            }
          }
        }

        .product-table {
          margin-top: 16px;

          :deep(.el-table__header) {
            th {
              background-color: #f5f7fa;
              color: #333;
              font-weight: normal;
              height: 44px;
              padding: 8px 12px;
            }
          }

          :deep(.el-table__body) {
            td {
              padding: 12px;
            }
          }
        }

        .empty-block {
          text-align: center;
          color: #999;
          font-size: 14px;
          padding: 32px 0;
          background-color: #f5f7fa;
          border-radius: 8px;
          margin-top: 16px;
        }
      }
    }

    .drawer-footer {
      position: absolute;
      bottom: 0;
      left: 0;
      right: 0;
      padding: 16px 24px;
      background: #fff;
      border-top: 1px solid #e4e7ed;
      display: flex;
      justify-content: flex-end;
      gap: 12px;

      .el-button {
        padding: 0 20px;
        height: 40px;
        font-size: 14px;
      }
    }
  }

  :deep(.add-product-drawer) {
    .drawer-header {
      padding: 20px 24px;
      border-bottom: 1px solid #e4e7ed;

      .el-drawer__title {
        display: none; // 隐藏原标题
      }

      .back-btn {
        padding: 0;
        height: auto;

        .back-content {
          display: flex;
          align-items: flex-start;
          gap: 12px;

          .el-icon {
            font-size: 16px;
            margin-top: 4px; // 微调图标位置以对齐文字
          }

          .back-text {
            display: flex;
            flex-direction: column;
            gap: 4px;

            .back-label {
              font-size: 14px;
              color: #666;
            }

            .back-title {
              font-size: 20px;
              font-weight: 500;
              color: #333;
            }
          }
        }

        &:hover {
          .back-content {

            .el-icon,
            .back-label {
              color: #005bff;
            }
          }
        }
      }
    }

    .drawer-content {
      padding: 24px;
      height: calc(100% - 120px);
      overflow-y: auto;

      .search-input {
        margin-bottom: 24px;

        :deep(.el-input__wrapper) {
          background-color: transparent; // 移除背景色
          border: none; // 移除所有边框
          border-bottom: 1px solid #dcdfe6; // 只保留底部边框
          border-radius: 0; // 移除圆角
          padding: 0; // 移除内边距
          height: 40px;
          box-shadow: none !important; // 移除阴影并防止其他状态出现阴影

          &.is-focus {
            border-bottom-color: #005bff; // 聚焦时底部边框变蓝
          }

          &:hover {
            border-bottom-color: #005bff; // 悬停时底部边框变蓝
          }

          .el-input__prefix {
            margin-right: 8px;

            .search-icon {
              color: #999;
              font-size: 16px;
            }
          }

          .el-input__inner {
            color: #333;
            font-size: 14px;
            padding: 0; // 移除输入框内边距

            &::placeholder {
              color: #999;
            }
          }
        }
      }

      .product-table {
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
            color: #333;
            font-size: 14px;
            border-bottom: 1px solid #e4e7ed;
          }
        }

        .product-image {
          width: 40px;
          height: 40px;
          border-radius: 4px;
        }

        // 选择框样式
        :deep(.el-checkbox) {
          .el-checkbox__inner {
            border-color: #dcdfe6;
            border-radius: 2px;

            &:hover {
              border-color: #005bff;
            }
          }

          &.is-checked {
            .el-checkbox__inner {
              background-color: #005bff;
              border-color: #005bff;
            }
          }
        }
      }

      .pagination-bar {
        display: flex;
        align-items: center;
        gap: 8px;
        margin-top: 16px;
        padding: 12px 0;
        color: #666;
        font-size: 14px;

        .page-size-select {
          width: 80px;

          :deep(.el-input__wrapper) {
            background-color: #fff;
            border: 1px solid #dcdfe6;
            border-radius: 4px;

            &:hover {
              border-color: #005bff;
            }
          }
        }
      }
    }

    .drawer-footer {
      position: absolute;
      bottom: 0;
      left: 0;
      right: 0;
      padding: 16px 24px;
      background: #fff;
      border-top: 1px solid #e4e7ed;
      display: flex;
      justify-content: flex-end;
      gap: 12px;

      .el-button {
        height: 40px;
        padding: 0 20px;
        font-size: 14px;
      }

      .cancel-btn {
        color: #333;
        border-color: #dcdfe6;

        &:hover {
          color: #005bff;
          border-color: #005bff;
          background-color: #fff;
        }
      }

      .confirm-btn {
        background-color: #005bff;
        border-color: #005bff;

        &:hover {
          background-color: #004acc;
          border-color: #004acc;
        }
      }
    }
  }

  .upload-status-tip {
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

        .loading {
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
      }

      .upload-progress {
        width: 60px;
        margin-left: 8px;
        
        :deep(.el-progress-bar__inner) {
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
}
</style>

<style lang="less">
// 下拉菜单样式
.custom-select-dropdown {
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

  .el-select-dropdown__item {
    height: 40px;
    line-height: 40px;
    padding: 0 16px;
    color: #333;
    font-size: 14px;

    &.selected {
      color: #005bff;
      font-weight: 500;
      background-color: #f0f7ff;
    }

    &:hover {
      background-color: #f5f7fa;
    }
  }
}

// 文档类型下拉菜单样式
.cert-select-dropdown {
  border-radius: 8px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  padding: 8px 0;

  .el-select-dropdown__item {
    height: auto;
    padding: 12px 16px;

    &.selected {
      background-color: #f0f7ff;
    }

    &:hover {
      background-color: #f5f7fa;
    }

    .doc-type-option {
      display: flex;
      flex-direction: column;
      gap: 4px;

      .option-label {
        color: #333;
        font-size: 14px;
        font-weight: normal;
      }

      .option-desc {
        color: #999;
        font-size: 12px;
      }
    }
  }
}
</style>
