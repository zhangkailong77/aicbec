<template>

    <div class="controls">
      <div class="box">
        <OzonSearch
          placeholder="按名称或ID搜索"
          prefix-icon="el-icon-search"
          v-model="input2"
          class="el-input"
          @search="handleSearch"
        />
        <el-select v-model="value1" multiple placeholder="状态" @change="handleFilterClick">
          <el-option
            v-for="item in options1"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
        <el-select v-model="value3" placeholder="付款" @change="handleFilterClick"/>

        <el-date-picker
          v-model="value2"
          type="daterange"
          align="right"
          unlink-panels
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :picker-options="pickerOptions"
          @change="handleFilterClick"
        />
      </div>
      <el-button class="create-ad-button" @click="$emit('create-ad')">创建广告活动</el-button>
    </div>
  <div class="custom-table-container">
    <div class="table-wrapper">
      <el-table
        ref="tableRef"
        :data="filteredTableData"
        border
        :row-class-name="tableRowClassName"
        @sort-change="handleSort"
      >
        <!-- 固定列：ID -->
        <el-table-column prop="id" label="ID" width="124" fixed="left" sortable>
          <template #default="{ row }">
            <span class="accent">{{ row.id }}</span>
          </template>
        </el-table-column>

        <!-- 固定列：名称 -->
        <el-table-column prop="name" label="名称" width="180" fixed="left" sortable>
          <template #default="{ row }">
            <el-link type="primary" class="accent ellipsis" @click="handleEdit(row)">
              {{ row.name }}
            </el-link>
          </template>
        </el-table-column>

        <!-- 动态列：状态 -->
        <el-table-column prop="status" label="状态" width="168" sortable>
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" effect="plain" size="small">
              {{ row.status === false ? '暂停/结束' : row.status === true ? '进行中' : '进行中' }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="weeklyBudget" label="每周预算金额" width="168" sortable>
          <template #default="{ row }">
            <span class="header-cell">{{ row.weeklyBudget }}</span>
          </template>
        </el-table-column>

        <el-table-column prop="growthRate" label="自动增长比例" width="168" sortable>
          <template #default="{ row }">
            <span>{{ row.growthRate }}%</span>
          </template>
        </el-table-column>

        <el-table-column prop="matchId" label="比赛ID" width="168" sortable />

        <el-table-column prop="storeId" label="店铺ID" width="168" sortable />

        <el-table-column prop="createTime" label="创建时间" width="200" sortable />

        <!-- 右侧固定操作列 -->
        <el-table-column fixed="right" width="135">
          <template #default="{ row }">
            <el-dropdown trigger="click">
              <el-button link type="primary">
                <el-icon :size="16">
                  <More />
                </el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="handleArchive(row)">归档</el-dropdown-item>
                  <el-dropdown-item divided @click="handleDelete(row.id)">删除</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, watch } from 'vue'
import {
  getOzonAdverts,
  deleteOzonAdvert,
  archiveOzonAdvert, OzonAdvertData, ProductData, ProductListVOData, getProductsByAdvertId,
} from '@/api/ozon/promotion'
import {
  ElTable,
  ElTableColumn,
  ElTag,
  ElLink,
  ElButton,
  ElIcon,
  ElDropdown,
  ElDropdownMenu,
  ElDropdownItem,
  ElMessageBox,
} from 'element-plus'
import { More } from '@element-plus/icons-vue'
import OzonSearch from '../../components/OzonSearch.vue';
import PromotionAdDrawer from './PromotionAdDrawer.vue'; // 引入 PromotionAdDrawer 组件
const originalTableData = ref<OzonAdvertData[]>([]);
const filteredTableData = ref<OzonAdvertData[]>([]);
interface TeamInfo {
  storeId: number;
  matchId: number;
}

const teamInfo = ref<TeamInfo>({ storeId: 0, matchId: 0 });

try {
  const rawTeamInfo = localStorage.getItem('TeamInfo');
  if (rawTeamInfo) {
    teamInfo.value = JSON.parse(rawTeamInfo);
    console.log('TeamInfo:', teamInfo.value);
  } else {
    console.error('TeamInfo not found in localStorage');
    ElMessageBox.alert('TeamInfo 信息未在 localStorage 中找到', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
} catch (error) {
  console.error('Error parsing TeamInfo from localStorage:', error);
  ElMessageBox.alert('解析 TeamInfo 信息失败', '错误', {
    confirmButtonText: '确定',
    type: 'error',
  });
}
const fetchData = async (params: any = {}) => {
  try {
    const response = await getOzonAdverts({
      search: params.search || '',
      status: params.status || [],
      payment_method: params.paymentMethod || [],
      start_date: params.dateRange ? params.dateRange[0].toISOString() : '',
      end_date: params.dateRange ? params.dateRange[1].toISOString() : '',
      sortField: 'createdAt', // 按照创建时间排序
      sortOrder: 'descending', // 倒序排列
    });
    if (response && response.list) {
      originalTableData.value = response.list.filter(item =>
        item.storeId === teamInfo.value.storeId && item.matchId === teamInfo.value.matchId
      );
      filteredTableData.value = originalTableData.value; // 同时更新 filteredTableData
    } else {
      originalTableData.value = [];
      filteredTableData.value = [];
    }
  } catch (error) {
    console.error('获取广告活动失败:', error);
    ElMessageBox.alert('获取广告活动失败', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
};

// 创建广告活动成功后的处理
const handleCreateSuccess = () => {
  fetchData(); // 刷新表格数据
};

const props = defineProps<{
  tableData: Array<OzonAdvertData>;
}>();
const handleSort = (column: any) => {
  console.log('排序列:', column.prop);
  console.log('排序顺序:', column.order);
  fetchData({
    sortField: column.prop,
    sortOrder: column.order,
  });
};

const tableRowClassName = ({ row }: { row: any }) => {
  if (row.status === 1) {
    return 'success-row';
  } else if (row.status === 2) {
    return 'warning-row';
  } else if (row.status === 0) {
    return 'danger-row';
  }
  return '';
};

const getStatusType = (status: boolean) => {
  if (status) {
    return 'success'; // 表示进行中的状态
  } else {
    return 'danger'; // 表示暂停/结束的状态
  }
};

const handleArchive = async (row: OzonAdvertData) => {
  try {
    // 切换状态值：如果当前状态为进行中（假设为1），则归档（状态为0），否则恢复为进行中
    const newStatus = row.status === 1 ? 0 : 1;
    await archiveOzonAdvert(row.id, newStatus); // 调用API进行归档或取消归档，并传递新的状态值

    ElMessageBox.alert(newStatus === 0 ? '广告活动已归档' : '广告活动已取消归档', '提示', {
      confirmButtonText: '确定',
      type: newStatus === 0 ? 'success' : 'info',
    });

    // 更新 tableData 中对应广告活动的状态
    const updatedRow = filteredTableData.value.find((item) => item.id === row.id);
    if (updatedRow) {
      updatedRow.status = newStatus; // 更新状态为新的状态值
      // 更新状态显示文本可以根据需求进行设定
      updatedRow.statusText = newStatus === 0 ? '暂停/结束' : '进行中'; // 根据状态更新状态文本显示
    }
  } catch (error) {
    console.error('归档/取消归档广告活动失败:', error);
    ElMessageBox.alert('归档/取消归档广告活动失败', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
};


const handleEdit = (row: OzonAdvertData) => {
  console.log('编辑广告:', row);
  form.value = {
    id: row.id ? row.id.toString() : '', // 确保 id 存在并转换为字符串
    name: row.name || '', // 确保 name 存在
    product: row.product || '', // 确保 product 存在
    weekly_budget: row.weekly_budget ? row.weekly_budget.toString() : '0', // 确保 weekly_budget 存在并转换为字符串
    growth_rate: row.growth_rate ? row.growth_rate.toString() : '0', // 确保 growth_rate 存在并转换为字符串
    status: Boolean(row.status), // 确保 status 存在并转换为布尔值
    match_id: row.match_id ? row.match_id.toString() : '', // 确保 match_id 存在并转换为字符串
    store_id: row.store_id ? row.store_id.toString() : '', // 确保 store_id 存在并转换为字符串
    paymentMethod: row.paymentMethod || '', // 确保 paymentMethod 存在
    startDate: row.startDate || null, // 确保 startDate 存在
    endDate: row.endDate || null, // 确保 endDate 存在
    autoAddPercentage: row.autoAddPercentage || '', // 确保 autoAddPercentage 存在
    autoAddBudget: row.autoAddBudget || '', // 确保 autoAddBudget 存在
  };
  fetchProductsByAdvertId(row.id);
  PromotionAdDrawer.drawerVisible.value = true;
};



const handleDelete = async (id: number) => {
  ElMessageBox.confirm('确定要删除该广告活动吗?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    try {
      await deleteOzonAdvert(id);
      ElMessageBox.alert('广告活动已删除', '提示', {
        confirmButtonText: '确定',
        type: 'success',
      });
      fetchData(); // 重新获取数据
    } catch (error) {
      console.error('删除广告活动失败:', error);
      ElMessageBox.alert('删除广告活动失败', '错误', {
        confirmButtonText: '确定',
        type: 'error',
      });
    }
  }).catch(() => {
    // 用户取消删除操作
    ElMessageBox.alert('已取消删除', '提示', {
      confirmButtonText: '确定',
      type: 'info',
    });
  });
};

const emit = defineEmits(['submit']);

const input2 = ref('');
const value1 = ref([]);
const value3 = ref('');
const value2 = ref([]);

const options1 = [
  { value: 'true', label: '已激活' },
  { value: 'false', label: '已被归档' },
];
const pickerOptions = {
  shortcuts: [
    {
      text: '今天',
      onClick(picker) {
        const end = new Date();
        const start = new Date();
        picker.$emit('pick', [start, end]);
      },
    },
  ],
};

const handleSearch = async (query: string) => {
  input2.value = query;
  handleFilterClick();
};

const handleFilterClick = () => {
  let filteredData = originalTableData.value;

  // 搜索过滤
  if (input2.value) {
    filteredData = filteredData.filter(item =>
      item.name.includes(input2.value) || item.id.toString().includes(input2.value)
    );
  }

  // 状态过滤
  if (value1.value.length > 0) {
    filteredData = filteredData.filter(item => value1.value.includes(item.status.toString()));
  }

  // 付款方式过滤
  if (value3.value) {
    filteredData = filteredData.filter(item => item.paymentMethod === value3.value);
  }

  // 日期范围过滤
  if (value2.value && value2.value.length === 2) {
    const [start, end] = value2.value;
    filteredData = filteredData.filter(item => {
      const createTime = new Date(item.createTime);
      return createTime >= start && createTime <= end;
    });
  }

  filteredTableData.value = filteredData;
};

// 页面加载时获取广告活动列表
onMounted(() => {
  fetchData();
});

// 监听过滤条件的变化
watch([input2, value1, value3, value2], handleFilterClick);

// 定义表单数据
const form = ref({
  id: '',
  name: '',
  product: '',
  weekly_budget: '',
  autoAddPercentage: '',
  autoAddBudget: '',
  growth_rate: '',
  status: false,
  match_id: '',
  store_id: '',
  paymentMethod: '',
  startDate: '',
  endDate: '',
});

const formRef = ref(null);

// 定义商品列表数据
const productList = ref<ProductListVOData[]>([]);
const selectedProducts = ref<ProductData[]>([]);
const selectedCount = ref(0);
const isShowingSelected = ref(false);

// 定义筛选器选项
const options = [
  { value: 'option1', label: '选项1' },
  { value: 'option2', label: '选项2' },
  { value: 'option3', label: '选项3' },
];

// 获取广告活动关联的商品列表
const fetchProductsByAdvertId = async (advertId: number) => {
  try {
    const response = await getProductsByAdvertId(advertId);
    selectedProducts.value = response.data;
    selectedCount.value = response.data;
    form.value.product = response.data;

  } catch (error) {
    console.error('获取广告关联商品列表失败:', error);
    await ElMessageBox.alert('获取广告关联商品列表失败', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
};

const drawerVisible = ref(false);

// 定义表单验证规则
const rules = {
  name: [{ required: true, message: '请输入广告活动名称' }],
  product: [{ required: true, message: '请输入广告活动中的商品' }],
  weekly_budget: [{ required: true, message: '请输入每周预算' }],
  growth_rate: [{ required: true, message: '请输入自动增长百分比' }],
};

// 获取商品列表
</script>

<style scoped>
/* 你的样式代码 */
.custom-table-container {
  position: relative;
  width: 1480px; /* 固定宽度 */
  overflow-x: auto; /* 父容器触发滚动 */
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgb(0 0 0 / 12%);
}

.controls {
  display: flex;
  width: 85%;
  height: 43px;
  margin-bottom: 1%;
  margin-left: 8%;
  justify-content: space-between;
  align-items: center;
}

.box {
  display: flex;
  width: 65%;
  height: 43px;
  flex-direction: row;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
}

.box .el-input {
  width: 30%;
}

::v-deep(.box .el-input .content) {
  width: 100% !important;
}

.box .el-select {
  width: 15%;
  height: 50px;
  border: none;
  border-radius: 10px;
}

::v-deep(.el-select .el-input) {
  height: 42px;
  background-color: #f0f2f5;
  border: none;
  border-radius: 10px;
}

::v-deep(.el-date-editor) {
  height: 44px;
  background-color: #f0f2f5;
  border: #f0f2f5 2px solid !important;
  border-radius: 10px;
  align-items: center;
}

::v-deep(.el-date-editor:hover) {
  background-color: white;
  border: #c0c0c0 1px solid !important;
}

::v-deep(.el-date-editor:checked) {
  background-color: white;
  border: #3f9fff 2px solid !important;
}

::v-deep(.el-input__wrapper) {
  height: 47px;
  background-color: #f0f2f5;
  border: #f0f2f5 1px solid !important;
  border-radius: 10px;
}

::v-deep(.el-input__selected) {
  border: #f0f2f5 1px solid !important;
}

::v-deep(.el-input__wrapper:hover) {
  background-color: white;
  border: #c0c0c0 1px solid !important;
}

::v-deep(.el-input__wrapper:checked) {
  background-color: white;
  border: #3f9fff 2px solid !important;
}

.box .el-date-editor {
  width: 25%;
  height: 43px;
  border-radius: 8px;
}

.create-ad-button {
  height: 43px;
  padding: 10px 20px;
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  cursor: pointer;
  background-color: #005bff;
  border: none;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.create-ad-button:hover {
  background-color: #0056b3;
}

.table-wrapper {
  width: 100%; /* 关键：让内容宽度由表格自身控制 */
  overflow-y: auto;
}

:deep(.el-table__body-wrapper) {
  overflow-y: auto; /* 允许表格内容上下滚动 */
  max-height: 500px; /* 设置最大高度 */
}

:deep(.el-table) {
  width: 1480px; /* 固定表格宽度与父容器一致 */
  table-layout: fixed;
}

/* 固定列样式修复 */
:deep(.el-table__fixed) {
  height: 100% !important; /* 确保固定列高度正确 */
  background-color: #fff; /* 背景色与表格一致 */
}

/* 表头样式 */
:deep(.el-table__header th) {
  font-weight: 500;
  color: #172133; /* --ui-color-black */
  text-align: center !important;
  background: #f5f7fa !important; /* --ui-color-gray-white */
}

/* 单元格样式 */
:deep(.el-table__body td) {
  color: #48556e; /* --ui-color-black-light */
  text-align: center !important;
  background: #fff; /* --ui-color-white */
}

/* 状态标签 */
:deep(.el-tag) {
  &--success {
    color: #268045; /* --ui-color-green-dark */
    background-color: #dffae8; /* --ui-color-green-bg */
    border-color: #93ddac; /* --ui-color-green-light */
  }
  &--warning {
    color: #e59900; /* --ui-color-yellow-dark */
    background-color: #fff7d1; /* --ui-color-yellow-bg */
    border-color: #ffed8a; /* --ui-color-yellow-light */
  }
  &--danger {
    color: #861313; /* --ui-color-red-dark */
    background-color: #fde5ec; /* --ui-color-red-bg */
    border-color: #f47b9f; /* --ui-color-red-light */
  }
}

/* 链接颜色 */
:deep(.el-link) {
  color: #337cff; /* --ui-color-blues */
  &:hover {
    color: #1849a9; /* --ui-color-blue-dark */
  }
}

/* 排序图标 */
:deep(.el-table .sort-caret) {
  &.ascending {
    border-bottom-color: #337cff; /* --ui-color-blues */
  }
  &.descending {
    border-top-color: #337cff; /* --ui-color-blues */
  }
}

/* 斑马纹效果 */
:deep(.el-table__row) {
  &.even-row {
    background: #fff; /* --ui-color-white */
    &:hover > td {
      background: #e6e9f0 !important; /* --ui-color-gray-light */
    }
  }
  &.odd-row {
    background: #f5f7fa; /* --ui-color-gray-white */
    &:hover > td {
      background: #d4d9e2 !important; /* --ui-color-gray */
    }
  }
}

/* 下拉菜单 */
:deep(.el-dropdown-menu) {
  border: 1px solid #d4d9e2; /* --ui-color-gray */
  .el-dropdown-menu__item {
    &:hover {
      color: #337cff; /* --ui-color-blues */
      background: #f5f7fa; /* --ui-color-gray-white */
    }
  }
}

/* 底部横条样式 */
.table-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 16px;
  background: #f5f7fa;
  border-top: 1px solid #d4d9e2;
  border-radius: 0 0 8px 8px;
}

.success-row {
  background: #dffae8 !important; /* --ui-color-green-bg */
}

.warning-row {
  background: #fff7d1 !important; /* --ui-color-yellow-bg */
}

.danger-row {
  background: #fde5ec !important; /* --ui-color-red-bg */
}
</style>
