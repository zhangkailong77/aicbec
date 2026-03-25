<template>
  <div class="page-container">
    <div class="brand-file-page">
      <!-- 标题区域 -->
      <div class="header">
        <h1 class="title">品牌文件</h1>
        <div class="header-buttons">
          <el-button type="primary" class="add-btn" @click="handleAdd">
            添加文件
          </el-button>
        </div>
      </div>

      <!-- 标签页 -->
      <div class="tabs">
        <div class="tab active">您的文件</div>
        <div class="tab ">需要文件</div>
      </div>

      <!-- 表格 -->
      <el-table :data="tableData" style="width: 100%" class="brand-file-table">
        <el-table-column prop="brand" label="品牌" min-width="200">
          <template #default="scope">
            <div class="brand-name">
              <a href="#" class="brand-link">{{ scope.row.name }}</a>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="fileType" label="文件状态" width="200">
          <template #default="scope">
            <el-tag class="status-tag" type="warning">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="rejectReason" label="拒绝原因" width="200" />
        <el-table-column prop="fileType" label="文件类型" width="200" />
        <el-table-column prop="expireDate" label="即将到期" width="200">
          <template #default="scope">
            <span class="expire-date">{{ scope.row.endTime }}</span>
          </template>
        </el-table-column>
        <el-table-column width="100" fixed="right">
          <template #default="scope">
            <el-dropdown trigger="click" @command="(command) => handleCommand(command, scope.row)">
              <el-button class="more-btn">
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
      <div class="pagination">
        <span class="page-text">1-1 из 1</span>
        <span class="page-text">在页面上：</span>
        <el-select v-model="pageSize" class="page-size-select">
          <el-option :value="10" label="10" />
          <el-option :value="20" label="20" />
          <el-option :value="50" label="50" />
        </el-select>
      </div>

      <!-- 删除确认弹窗 -->
      <el-dialog v-model="deleteDialogVisible" title="删除确认" width="400px" :show-close="false" class="delete-dialog">
        <div class="dialog-content">
          确定要删除该品牌文件吗？
        </div>
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="deleteDialogVisible = false">取消</el-button>
            <el-button type="primary" @click="confirmDelete">确定</el-button>
          </div>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { More } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { getBrandFileListApi, deleteProductBrandFileApi } from '@/api/ozon/warehouse/index'
const router = useRouter()
const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
// 表格数据
const tableData = ref([
])
// 获取品牌数据
const getProductBrandList = async () => {
  console.log(TeamInfo)
  const res = await getBrandFileListApi(TeamInfo)
  tableData.value = res
}

const pageSize = ref(10)

// 删除相关
const deleteDialogVisible = ref(false)
const currentRow = ref<any>(null)

// 处理添加按钮点击
const handleAdd = () => {
  router.push('/ozonProduct/mybrandsFile/add')
}

// 修改操作处理函数
const handleCommand = (command: string, row: any) => {
  currentRow.value = row  // 保存当前选中的行数据
  console.log(currentRow.value)
  switch (command) {
    case 'edit':
      // 处理编辑
      router.push({
        path: '/ozonProduct/mybrandsFile/add',
        query: { row: JSON.stringify(currentRow.value) }
      })
      break
    case 'delete':
      deleteDialogVisible.value = true
      break
  }
}

// 确认删除
const confirmDelete = async () => {
  try {
    if (currentRow.value?.id) {
      await deleteProductBrandFileApi(currentRow.value.id)
      ElMessage.success('删除成功')
      await getProductBrandList()
    }
    deleteDialogVisible.value = false
  } catch (error) {
    console.error(error)
    ElMessage.error('删除失败')
  }
}
onMounted(() => {
  getProductBrandList()
})
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  background-color: #fff;
  min-height: 100vh;
}

.brand-file-page {
  width: 80%;
  margin: 0 auto;
  padding: 24px;

  .header {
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

    .add-btn {
      height: 40px;
      padding: 0 16px;
      font-size: 14px;
      background-color: #005bff;
      border-color: #005bff;
      border-radius: 8px;

      &:hover {
        background-color: #004acc;
        border-color: #004acc;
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

  .brand-file-table {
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

    .expire-date {
      color: #f56c6c;
    }

    .more-btn {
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

  .pagination {
    display: flex;
    align-items: center;
    gap: 12px;
    margin-top: 16px;
    padding: 12px 0;

    .page-text {
      color: #666;
      font-size: 14px;
    }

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

// 删除确认弹窗样式
.delete-dialog {
  :deep(.el-dialog__header) {
    margin: 0;
    padding: 20px 24px;
    border-bottom: 1px solid #e4e7ed;
  }

  :deep(.el-dialog__body) {
    padding: 24px;
  }

  :deep(.el-dialog__footer) {
    padding: 16px 24px;
    border-top: 1px solid #e4e7ed;
  }

  .dialog-content {
    text-align: center;
    color: #333;
    font-size: 16px;
  }

  .dialog-footer {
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
</style>
