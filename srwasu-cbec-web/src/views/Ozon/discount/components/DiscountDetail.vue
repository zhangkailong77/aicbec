<template>
  <div class="container" v-loading="loading">
    <!-- 原有页面结构 -->
    <div class="contain">
      <el-row class="header" justify="space-between" align="middle">
        <el-col :span="12">
          <div class="header-left">
            <h1 class="title">{{ promotionData.name || '未命名促销' }}</h1>
            <el-switch v-model="promotionActive" active-text="可用促销活动" class="switch" />
          </div>
          <el-tag type="info" effect="dark" style="font-weight: bold; background-color: #a57bf3">
            {{ typeLabels[promotionData.type] || '未知类型' }}
          </el-tag>

          <!-- 日期信息 -->
          <div class="date-range">
            <el-text type="info">
              {{ formatDateTime(promotionData.startDate) }} —
              {{ formatDateTime(promotionData.endDate) }}
              ({{ promotionData.duration || 0 }} 天)
            </el-text>
          </div>

          <!-- 折扣信息 -->
          <el-row class="discount-info">
            <el-col :span="8">
              <div>
                <el-text type="info" size="small">促销机制:</el-text>
                <div>{{ typeLabels[promotionData.type] }}</div>
              </div>
            </el-col>

            <!-- 折扣类型专属信息 -->
            <template v-if="promotionData.type === 'discount'">
              <el-col :span="8">
                <div>
                  <el-text type="info" size="small">最低折扣:</el-text>
                  <div>{{ promotionData.discount || 0 }}%</div>
                </div>
              </el-col>
            </template>

            <!-- 满减类型专属信息 -->
            <template v-else-if="promotionData.type === 'full-reduction'">
              <el-col :span="8">
                <div>
                  <el-text type="info" size="small">起始金额:</el-text>
                  <div>{{ promotionData.startAmount || 0 }} ₽</div>
                </div>
              </el-col>
              <el-col :span="8">
                <div>
                  <el-text type="info" size="small">减免金额:</el-text>
                  <div>{{ promotionData.discountAmount || 0 }} ₽</div>
                </div>
              </el-col>
            </template>

            <!-- 促销码类型专属信息 -->
            <template v-else-if="promotionData.type === 'gift'">
              <el-col :span="8">
                <div>
                  <el-text type="info" size="small">促销代码:</el-text>
                  <el-input v-model="promotionData.promotionCode" placeholder="请输入促销代码" class="promo-code"/>
                </div>
              </el-col>
              <el-col :span="8">
                <div>
                  <el-text type="info" size="small">优惠金额:</el-text>
                  <div>{{ promotionData.discountAmount || 0 }} ₽</div>
                </div>
              </el-col>
            </template>
          </el-row>
        </el-col>

        <!-- 操作按钮 -->
        <el-col :span="12" class="action-buttons">
          <el-button type="primary" @click="handleDelete">删除促销</el-button>
          <el-dropdown>
            <el-button type="primary">
              更多<el-icon class="el-icon--right"><arrow-down /></el-icon>
            </el-button>
            <template #dropdown>
            </template>
          </el-dropdown>
        </el-col>
      </el-row>

      <!-- 促销说明商品信息 -->
      <div class="product-info" style="margin-top: 20px; margin-left: 80px">
        <div v-if="promotionData.productIds && promotionData.productIds.length > 0">
          <el-text type="info">已选商品:</el-text>
          <el-table
            :data="promotionData.productIds.map(id => ({
        name: getProductNameById(id),
        url: getProductUrlById(id)
      }))"
            style="width: 100%"
            class="product-table"
          >
            <el-table-column prop="name" label="商品名称" />
            <el-table-column label="商品图片" width="100">
              <template #default="scope">
                <el-image
                  :src="scope.row.url"
                  fit="contain"
                  style="width: 50px; height: 50px"
                />
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div v-else>
          <el-text type="info">没有选中的商品</el-text>
        </div>
        <div class="product-actions" style="float: right; margin-top: 10px">
          <el-button type="primary" @click="drawerVisible = true">从列表中添加</el-button>
          <el-button type="primary" @click="handleClearProducts">清空商品</el-button>
        </div>
      </div>

    </div>

    <!-- 抽屉组件 -->
    <el-drawer v-model="drawerVisible" :with-header="true" size="90%" class="custom-drawer">
      <div class="side-page-module">
        <div class="side-page-content">
          <div class="busy-box">
            <div class="busy-box-content">
              <!-- 头部区域 -->
              <div class="header-row">
                <div class="header-col">
                  <h1 class="header-title">商品添加</h1>
                  <p class="header-info">
                    如果您添加的商品已参与其他类型的促销活动，则两个折扣都将应用于该商品。第二次促销的
                    <br />商品价格将按照第一次促销中销售商品的价格计算。
                  </p>
                  <div class="import-btn">
                    <el-button type="primary">在 XLS 文件中导入</el-button>
                  </div>
                </div>
              </div>

              <!-- 表格区域 -->
              <div class="table-header">
                <div class="search-col">
                  <el-input placeholder="按Ozon ID、货号或名称搜索" prefix-icon="Search"/>
                </div>
              </div>
              <div class="table-container">
                <!-- 表格主体 -->
                <el-table
                  :data="tableData"
                  style="width: 100%"
                  class="product-table"
                  @row-click="handleRowClick"
                  @selection-change="handleSelectionChange"
                  :reserve-selection="true"
                  row-key="id"
                  ref="productTable"
                >
                  <el-table-column
                    type="selection"
                    width="60"
                    align="center"
                    :selectable="() => true"
                  >
                  <template #header>
                    <el-checkbox :disabled="true"/> <!-- 禁用全选框 -->
                  </template>
                  </el-table-column>
                  <el-table-column label="照片" width="100" align="center">
                    <template #default="scope">
                      <el-image
                        style="width: 50px; height: 50px"
                        :src="
                  scope.row.img ||
                  'https://ir-2.ozonstatic.cn/s3/multimedia-1-l/7240855629.jpg'
                "
                      />
                    </template>
                  </el-table-column>
                  <el-table-column label="货号、Ozon ID" width="150" prop="offerId">
                    <template #default="scope">
                      <span>{{ scope.row.offerId }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="名称、类别" width="300" prop="productName">
                    <template #default="scope">
                      <span>{{ scope.row.productName }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="折扣前价格、当前价格、最低价格" width="160" align="right">
                    <template #default="scope">
                      <div class="price-column">
                        <span class="old-price">{{ scope.row.oldPrice || '-' }}</span>
                        <span class="current-price">{{
                            scope.row.currentPrice || '-'
                          }}</span>
                        <span class="min-price">{{ scope.row.minPrice || '-' }}</span>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column label="促销价格" width="160" align="right">
                    <template #default="scope">
                      <span class="discount-price">{{
                          scope.row.discountPrice || '-'
                        }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="应用促销后的折扣" width="160" align="right">
                    <template #default="scope">
                      <span>{{ scope.row.afterDiscount || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="适用于其他促销活动" width="160" align="center">
                    <template #default="scope">
                      <span>{{ scope.row.applicableForOthers || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="在Ozon仓库/卖家" width="175" align="right">
                    <template #default="scope">
                      <span>{{ scope.row.warehouseSeller || '-' }}</span>
                    </template>
                  </el-table-column>
                </el-table>

                <!-- 表格底部 -->
                <div class="table-footer">
                  <div class="pagination">
                    <span>行数：</span>
                    <el-select v-model="pageSize" size="small" style="width: 100px">
                      <el-option label="20" value="20"/>
                    </el-select>
                  </div>
                  <el-button type="primary" @click="addSelectedProducts">确认选择并添加商品</el-button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import dayjs from 'dayjs'
import {
  ElRow,
  ElCol,
  ElSwitch,
  ElTag,
  ElText,
  ElButton,
  ElDropdown,
  ElDropdownMenu,
  ElDropdownItem,
  ElEmpty,
  ElIcon,
  ElDrawer,
  ElTable,
  ElTableColumn,
  ElCheckbox,
  ElImage,
  ElInput,
  ElSelect,
  ElOption,
  ElMessage,
  ElLoading,
  ElMessageBox // 新增导入 ElMessageBox
} from 'element-plus'
import { ArrowDown } from '@element-plus/icons-vue'
import { useRoute, useRouter } from 'vue-router'
import {
  addProductsToPromotion, deleteProductsFromPromotion,
  deletePromotion, getPromotionDetail,
} from '@/api/ozon/discount'
import { getProductList} from '@/api/ozon/promotion'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const productTable = ref(null); // 添加 ref 以便访问表格实例
// 定义 promotionData 的类型
const promotionData = ref({
  id: null,
  name: '',
  type: 'discount',
  startDate: '',
  endDate: '',
  duration: 0,
  discount: 0,
  discountAmount: 0,
  startAmount: 0,
  promotionCode: '',
  audienceType: 'all',
  warehouseType: 'all',
  cityType: 'all',
  status: 1,
  productIds: [],
  storeId: null,
  matchId: null,
  deleted: 0,
  usageCount: 0,
})

const getProductNameById = (id) => {
  const productId = Number(id);
  const product = tableData.value.find(item => item.id === productId);
  return product ? product.productName : '';
};

const getProductUrlById = (id) => {
  const productId = Number(id);
  const product = tableData.value.find(item => item.id === productId);
  return product ? product.img : '';
};

// 获取促销活动详细信息
// const handleRowClick = async (row) => {
//   try {
//     productTable.value.toggleRowSelection(row);
//     loading.value = true;
//     // 使用活动的 ID 调用 fetchPromotionData
//     await fetchPromotionData(row.id);
//     loading.value = false;
//   } catch (error) {
//     console.error('获取促销详细信息失败:', error);
//   }
// };
const handleRowClick = (row) => {
  // 确保 productTable 已正确初始化
  if (productTable.value) {
    // 切换当前行的选中状态
    productTable.value.toggleRowSelection(row);
  } else {
    console.error('productTable 未正确初始化');
  }
};

const handleClearProducts = () => {
  // 显示确认对话框
  ElMessageBox.confirm('确定要清空所有商品吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      // 获取当前促销活动 ID
      const promotionId = promotionData.value.id;
      if (!promotionId) {
        console.error('促销活动 ID 无效');
        return;
      }

      // 调用接口清除商品
      const response = await deleteProductsFromPromotion(promotionId, promotionData.value.productIds);

      // 更新前端状态
      promotionData.value.productIds = [];
      selectedProducts.value = [];
      sessionStorage.setItem('selectedProducts', JSON.stringify(selectedProducts.value));

      ElMessage.success('清空成功');
    } catch (e) {
      console.error('清空失败:', e);
      ElMessage.error('清空失败: ' + (e.message || '未知错误'));
    }
  }).catch(() => {
    ElMessage.info('已取消清空');
  });
};

const fetchPromotionData = async (id) => {
  try {
    loading.value = true;
    const response = await getPromotionDetail(id);
    if (response) {
      // 将 productIds 字符串转换为数组
      const productIds = response.productIds ? response.productIds.split(',') : [];

      promotionData.value = {
        id: response.id,
        name: response.name,
        type: response.type,
        startDate: response.startDate,
        endDate: response.endDate,
        duration: calculateDuration(response.startDate, response.endDate),
        discount: response.discount,
        discountAmount: response.discountAmount,
        startAmount: response.startAmount,
        promotionCode: response.promotionCode,
        audienceType: response.audienceType,
        warehouseType: response.warehouseType,
        cityType: response.cityType,
        status: response.status,
        productIds: productIds, // 使用转换后的数组
        storeId: response.storeId,
        matchId: response.matchId,
        deleted: response.deleted,
        usageCount: response.usageCount || 'unlimited'
      };

      loading.value = false;
    }
  } catch (error) {
    console.error('获取促销详情 API失败:', error);
    loading.value = false;
  }
};

const showProductInfo = ref(false)
const drawerVisible = ref(false)
const tableData = ref([])
const promotionActive = ref(true)
const pageSize = ref('20')
const isSelectionDisabled = ref(false);
const selectedProducts = ref([])

const promotionIdStr = route.params.id;
const promotionId = parseInt(promotionIdStr, 10);

onMounted(() => {
  const savedData = sessionStorage.getItem('currentPromotion');
  if (savedData) {
    const parsedData = JSON.parse(savedData);
    // 确保 id 和 storeId, matchId 是有效数字，否则设为 null
    const id = parsedData.id ? parseInt(parsedData.id, 10) : null;
    const storeId = parsedData.storeId ? parseInt(parsedData.storeId, 10) : null;
    const matchId = parsedData.matchId ? parseInt(parsedData.matchId, 10) : null;
    if (isNaN(id) || isNaN(storeId) || isNaN(matchId)) {
      console.error('Invalid promotion ID, storeId, or matchId in sessionStorage:', parsedData);
      promotionData.value.id = null;
      promotionData.value.storeId = null;
      promotionData.value.matchId = null;
      return;
    }
    promotionData.value = {
      ...parsedData,
      id: id,
      storeId: storeId,
      matchId: matchId,
      duration: calculateDuration(parsedData.startDate, parsedData.endDate)
    };
  }
  fetchProducts();

  // 直接获取促销详情
  fetchPromotionData(promotionId);
});

// 获取商品列表
const fetchProducts = async () => {
  try {
    loading.value = true;
    const rawTeamInfo = localStorage.getItem('TeamInfo');
    if (!rawTeamInfo) {
      console.error('TeamInfo 未在 localStorage 中找到');
      ElMessage.error('TeamInfo 信息未在 localStorage 中找到');
      return;
    }

    const teamInfo = JSON.parse(rawTeamInfo);

    const response = await getProductList('', teamInfo.storeId, teamInfo.matchId);
    tableData.value = response.map(item => {
      return {
        id: item.id,
        offerId: item.code, // 使用代码作为货号
        productName: item.name,
        price: item.price,
        originalPrice: item.originalPrice,
        img: JSON.parse(item.imgUrl)[0], // 获取图片数组中的第一个
        discountPrice: item.price, // 如果有折扣，可以在此基础上进行计算
        // 根据需要添加更多字段
      };
    });
    loading.value = false;
  } catch (error) {
    console.error('获取商品列表失败:', error);
    loading.value = false;
  }
};

// 处理表格选中
const handleSelectionChange = (val) => {
  selectedProducts.value = val;
  sessionStorage.setItem('selectedProducts', JSON.stringify(selectedProducts.value));
  if (selectedProducts.value.length > 0) {
    showProductInfo.value = true; // 用户选择了商品后才显示商品列表
  } else {
    showProductInfo.value = false; // 用户没有选择商品时显示空状态
  }
}

const addSelectedProducts = async () => {
  try {
    // 检查是否有已添加的商品被再次选中
    const alreadyAddedProducts = selectedProducts.value.filter(product =>
      promotionData.value.productIds.includes(product.id)
    );

    if (alreadyAddedProducts.length > 0) {
      ElMessage.error('以下商品已添加，不可重复添加：' + alreadyAddedProducts.map(p => p.productName).join('、'));
      return;
    }

    const productIds = selectedProducts.value.map((p) => p.id);
    if (!productIds.length) {
      ElMessage.error('请选择商品');
      return;
    }

    // 添加团队信息获取
    const rawTeamInfo = localStorage.getItem('TeamInfo');
    if (!rawTeamInfo) {
      ElMessage.error('缺少团队信息');
      return;
    }
    const teamInfo = JSON.parse(rawTeamInfo);

    // 调用API时传递正确的参数结构
    const response = await addProductsToPromotion(
      promotionData.value.id as number,
      productIds as number[]
    );

    // 更新 promotionData 中的商品 ID 列表
    promotionData.value.productIds = [...promotionData.value.productIds, ...productIds];

    // 清空选中的商品
    selectedProducts.value = [];
    sessionStorage.setItem('selectedProducts', JSON.stringify(selectedProducts.value));

    ElMessage.success('添加成功');
  } catch (e: any) {
    console.error('添加失败:', e);
    ElMessage.error(`添加失败：${e.response?.data?.message || e.message}`);
  } finally {
    // 关闭抽屉
    drawerVisible.value = false;
  }
};

// 类型映射
const typeLabels = {
  discount: '折扣',
  'full-reduction': '满减',
  gift: '促销码'
}

// 日期格式化
const formatDateTime = (dateStr) => {
  return dateStr ? dayjs(dateStr).format('DD.MM.YYYY, HH:mm') : '';
}

// 计算持续时间
const calculateDuration = (start, end) => {
  if (!start || !end) return 0;
  const startDate = new Date(start);
  const endDate = new Date(end);
  return Math.ceil((endDate - startDate) / (1000 * 60 * 60 * 24)) + 1;
}

// 删除促销活动
const handleDelete = async () => {
  // 显示确认对话框
  ElMessageBox.confirm('确定要删除此促销活动吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      if (!promotionData.value.id) {
        console.error('促销活动ID为空或未定义');
        ElMessage.error('促销活动ID无效，请检查后重试。');
        return;
      }
      await deletePromotion(promotionData.value.id, promotionData.value.storeId, promotionData.value.matchId);

      promotionData.value.deleted = 1;
      console.log('促销活动已标记为删除:', promotionData.value);

      router.push('/ozonPricePromotion');
      ElMessage.success('删除成功');
    } catch (e) {
      console.error('删除失败:', e);
      if (e instanceof Error && e.message.includes('Promotion not found')) {
        ElMessage.error('促销活动未找到，请检查促销活动ID。');
      } else {
        ElMessage.error(`删除失败：${e.message}`);
      }
    }
  }).catch(() => {
    ElMessage.info('已取消删除');
  });
};

</script>

<style scoped>
/* 添加响应式布局 */
@media (width <= 1200px) {
  .discount-info .el-col {
    width: 100%;
    margin-bottom: 16px;
  }

  .header {
    flex-direction: column;
    align-items: flex-start;
  }

  .action-buttons {
    margin-top: 20px;
    justify-content: flex-start;
  }
}

.container {
  display: contents;
  width: 100%;
  height: 100%;
  padding: 20px;
  margin-left: 10%;
  overflow: hidden;
  background-color: white !important;
}

.contain {
  background-color: white;
}

.header {
  display: flex;
  width: 80%;
  padding: 20px;
  margin-top: 20px;
  margin-left: 10%;
  background: white;
  border-radius: 8px;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
}

.title {
  margin: 0;
  font-size: 24px;
}

.switch {
  margin-top: 15px;
}

:deep(.el-switch.is-checked .el-switch__core) {
  background-color: #005bff;
  border-color: #005bff;
}

:deep(.el-switch__label) {
  margin-left: 20px !important;
  color: slategrey;
}

.date-range {
  margin: 20px 0;
  font-size: 18px;
}

.discount-info {
  margin-top: 15px;
}

.action-buttons {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

:deep(.el-button--primary) {
  height: 40px;
  font-size: 16px;
  font-weight: bold;
  color: white;
  background-color: #005bff;
  border-color: #005bff;
}

:deep(.el-button--primary:hover) {
  background-color: #0047b3;
  border-color: #0047b3;
}

.empty-state {
  margin-right: 150px;
  text-align: center;
  background: white;
  border-radius: 8px;
}

.empty-actions {
  display: flex;
  margin-top: 20px;
  justify-content: center;
  gap: 15px;
}

.img-container {
  width: 150px;
  height: 120px;
}

.custom-empty :deep(.el-empty__image) {
  width: auto;
}

/* 自定义抽屉样式 */
:deep(.custom-drawer) {
  --el-drawer-padding-primary: 20px;
}

/* 头部样式 */
.header-title {
  margin-bottom: 8px;
  font-size: 20px;
}

.header-info {
  font-size: 14px;
  color: #666;
}

.help-btn {
  padding: 0;
  font-size: 12px;
}

/* 表格容器样式 */
.table-container {
  margin-top: 20px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}

/* 价格列样式 */
.price-column {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.old-price {
  font-size: 12px;
  color: #999;
  text-decoration: line-through;
}

.current-price {
  font-weight: 500;
  color: #333;
}

.min-price {
  font-size: 12px;
  color: #f56c6c;
}

/* 表格底部样式 */
.table-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px;
  border-top: 1px solid #ebeef5;
}

.pagination {
  display: flex;
  align-items: center;
  gap: 8px;
}

/* 调整 Element Plus 组件样式 */
:deep(.el-table th) {
  font-weight: 500;
  background-color: #f8f9fc;
}

:deep(.el-table td) {
  padding: 8px 0;
}

:deep(.el-input__inner) {
  border-radius: 4px;
}

:deep(.el-button.is-disabled) {
  opacity: 0.6;
}

.header-title {
  margin-top: -23px;
  font-size: 28px;
}

.import-btn {
  display: flex;
  margin-left: 80%;
}

.search-col {
  width: 50%;
}

:deep(.el-input__wrapper) {
  border-bottom: #ebeef5 1px solid;
  border-radius: 0;
  box-shadow: none;
}

:deep(.el-input__wrapper:focus) {
  border-bottom: #005bff 2px solid;
}

.product-table {
  width: 100%;
  margin-left: 10px;
}

/* 添加促销代码特殊样式 */
.promo-code {
  font-family: monospace;
  font-weight: bold;
  letter-spacing: 2px;
  color: #005bff;
}
</style>
