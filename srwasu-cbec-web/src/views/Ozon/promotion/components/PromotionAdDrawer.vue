<template>
  <div class="OzonStepWizard">
    <el-row :gutter="16">
      <el-col :span="16">
        <el-form
          :model="form" :rules="rules" label-position="left" label-width="0px" ref="formRef"
          class="promotion-form">
          <el-form-item class="inline-item" prop="name">
            <OzonInput v-model="form.name" type="text" placeholder="广告活动名称" class="custom-input" width="97.5%" />
          </el-form-item>

          <el-row :gutter="16">
            <el-col :span="16">
              <el-form-item class="inline-item" prop="product">
                <!-- 外层容器，绑定点击事件 -->
                <div class="custom-form" @click="openDrawer">
                  <OzonInput
                    v-model="form.product" type="text" placeholder="广告活动中的商品" class="custom-input"
                    width="94%" readonly />
                </div>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item class="inline-item" prop="autoAddBudget">
                <!-- 添加商品按钮，绑定点击事件 -->
                <el-button class="add-btn" type="text" @click="openDrawer">添加商品</el-button>
              </el-form-item>
            </el-col>
          </el-row>

          <h3>每周预算</h3>
          <el-form-item class="inline-item" prop="weekly_budget">
            <OzonInput v-model="form.weekly_budget" type="text" placeholder="每周预算" class="custom-input" width="97.5%" />
          </el-form-item>


          <p class="subtitle">最低预算 —— 3 500 ₽ 起</p>

          <el-row :gutter="16">
            <el-col :span="12">
              <el-form-item class="inline-item" prop="autoAddPercentage">
                <OzonInput
                  v-model="form.autoAddPercentage" type="number" placeholder="自动增加, %" class="custom-input"
                  width="95%" @input="calculateAutoAddBudget" />
              </el-form-item>
              <p class="subtitle">从10% 到 50%。或设置为 0% 以禁用</p>
            </el-col>
            <el-col :span="12">
              <el-form-item class="inline-item" prop="autoAddBudget">
                <OzonInput
                  v-model="form.autoAddBudget" type="number" placeholder="自动增加后的预算" class="custom-input"
                  width="95%" readonly />
              </el-form-item>
            </el-col>
          </el-row>

          <el-space>
            <el-button class="submit-btn" type="primary" @click="submitForm">启用</el-button>
          </el-space>
        </el-form>
      </el-col>
      <el-col :span="8">
        <el-card class="right-card">
          <h4>模板如何运作</h4>
          <p>我们自动挑选商品展示位置：搜索结果页上、类目中、推荐货架上和促销选择页面上。您只需为转到您的商品卡片付费</p>
        </el-card>
      </el-col>
    </el-row>


    <!-- 抽屉 -->
    <el-drawer
      v-model="drawerVisible" :before-close="handleBeforeClose" direction="ttb" :size="drawerSize"
      wrapper-class="drawer-wrapper" class="drawer" :style="{ width: '80%' }" append-to-body>
      <!-- 标题 -->
      <template #title>
        <div class="title-container">
          <h3>添加商品</h3>
        </div>
      </template>

      <!-- 搜索框和功能按钮 -->
      <div class="controls">
        <OzonSearch
          class="search-box" v-model="searchValue" label="" placeholder="货号、Ozon ID、标题"
          inputId="product-search" @search="handleSearch" />
        <OzonCustomCascader
          :options="options" :placeholder="'筛选器'" @change="onCascaderChange" class="cascader"
          width="50%" :active-value="activeValue" default-expand-all />
        <el-button class="filter-btn" type="text" @click="handleFilterClick">展示所选内容</el-button>
      </div>

      <!-- 商品列表 -->
      <el-table
        :data="productList" style="height: 300px"
        @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="detailId" label="货号/Ozon ID" width="150" />
        <el-table-column prop="name" label="商品名称" />
        <el-table-column prop="price" label="价格" width="100" />
      </el-table>

      <!-- 空内容展示 -->
<!--      <PromotionAdNotfound v-else-if="shouldShowEmptySelected" />-->
<!--      <PromotionAdNotfound v-else />-->

      <!-- 底部计数器和确认按钮 -->
      <div class="footer">
        <el-card class="selected-card">
          <span class="selected-count">已选择：{{ selectedCount }}</span>
          <span class="min-budget">最低建议预算从 3500 ₽</span>
          <el-button type="primary" @click="confirmSelection" class="confirm-btn">添加商品</el-button>
        </el-card>
      </div>
    </el-drawer>

    <!-- 确认关闭弹窗 -->
    <PromotionAdMessageBox
      @confirm-close="handleConfirmClose" @cancel-close="handleCancelClose"
      ref="promotionAdMessageBoxRef" />
  </div>
</template>


<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { ElMessageBox } from 'element-plus';
import OzonInput from '../../components/OzonInput.vue';
import OzonSearch from '../../components/OzonSearch.vue';
import OzonCustomCascader from './PromotionCascader.vue';
import PromotionAdMessageBox from './PromotionAdMessageBox.vue';
import dayjs from 'dayjs'
import {
  getProductList,
  ProductDO, ProductData, ProductListVOData, addOzonAdvert, addProductsToAdvert
} from '@/api/ozon/promotion';
import router from "@/router";

const emit = defineEmits(['create-success']);
// 定义TeampInfo接口
interface TeamInfo {
  storeId: number;
  matchId: number;
}

const teamInfo = ref<TeamInfo>({ storeId: 0, matchId: 0 });

try {
  const rawTeamInfo = localStorage.getItem('TeamInfo');
  if (rawTeamInfo) {
    teamInfo.value = JSON.parse(rawTeamInfo);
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

// 定义响应式引用
const drawerVisible = ref(false);
const searchValue = ref('');
const drawerSize = ref('760px');
const activeValue = ref('');
const promotionAdMessageBoxRef = ref(null);
const pendingDone = ref(null);

// 定义表单数据
const form = ref({
  id: '',
  name: '',
  product: '',  // 初始化为一个空字符串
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
const originalProductList = ref<ProductListVOData[]>([]);
const productList = ref<ProductListVOData[]>([]);
const selectedProducts = ref<ProductData[]>([]);
const selectedCount = ref(0);
const isShowingSelected = ref(false);

// 定义表单验证规则
const rules = {
  name: [{ required: true, message: '请输入广告活动名称' }],
  product: [{ required: true, message: '请输入广告活动中的商品' }],
  weekly_budget: [
    { required: true, message: '请输入每周预算' },
    {
      validator: (rule, value, callback) => {
        if (value < 3500) {
          callback(new Error('每周预算不能低于3500 ₽'));
        } else {
          callback();
        }
      }
    }
  ],
  autoAddPercentage: [
    { required: true, message: '请输入自动增加百分比' },
    {
      validator: (rule, value, callback) => {
        if (value < 10 || value > 50) {
          callback(new Error('自动增加百分比必须在10%到50%之间'));
        } else {
          callback();
        }
      }
    }
  ]
};

// 处理搜索操作

const handleSearch = async (query: string) => {
  try {
    const response = await getProductList(query, teamInfo.value.storeId, teamInfo.value.matchId);
    console.log('搜索商品 API Response:', response); // 调试输出
    if (response && response.data && response.data.records) {
      productList.value = response.data.records;
      console.log('Product list updated:', productList.value); // 调试输出
    } else {
      productList.value = [];
      console.log('No products found or empty response:', response.data); // 调试输出
      ElMessageBox.alert('没有找到相关商品', '提示', {
        confirmButtonText: '确定',
        type: 'warning',
      });
    }
  } catch (error) {
    console.error('搜索商品失败:', error);
    ElMessageBox.alert('搜索商品失败', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
};


// 处理筛选器变化
const onCascaderChange = (value: string) => {
  activeValue.value = value;
  handleFilterClick();
};

// 处理选择变化
const handleSelectionChange = (selection: ProductData[]) => {
  selectedProducts.value = selection;
  selectedCount.value = selection.length;
  console.log('Selected products:', selectedProducts.value); // 调试输出
  console.log('Selected count:', selectedCount.value); // 调试输出
  console.log('选择的商品ID列表:', selection.map(p => p.id))
};

// 处理筛选点击
const handleFilterClick = () => {
  if (activeValue.value) {
    productList.value = originalProductList.value.filter(product => {
      return product.category_id === parseInt(activeValue.value);
    });
    console.log('Product list after filter:', productList.value); // 调试输出
  } else {
    productList.value = [...originalProductList.value];
    console.log('Product list reset to original:', productList.value); // 调试输出
  }
  isShowingSelected.value = false;
};

// 确认选择的商品
const confirmSelection = async () => {
  if (selectedProducts.value.length > 0) {
    const productIds = selectedProducts.value.map(product => product.detailId);
    // 将选择的商品 ID 列表赋值给表单中的 product 字段
    form.value.product = productIds.join(',');
    try {
      // 确保商品 ID

      if (!Array.isArray(productIds) || productIds.some( id => ! id)) {
        console.error('商品 ID 列表无效');
        ElMessageBox.alert('商品 ID 列表无效', '错误', {
          confirmButtonText: '确定',
          type: 'error',
        });
        return;
      }

      // 关闭抽屉并重置相关数据
      drawerVisible.value = false;
      isShowingSelected.value = false;
      console.log('Form product updated:', form.value.product); // 调试输出
    } catch (error) {
      console.error('选择商品失败:', error);
      ElMessageBox.alert('选择商品失败', '错误', {
        confirmButtonText: '确定',
        type: 'error',
      });
    }
  } else {
    ElMessageBox.alert('请选择商品', '提示', {
      confirmButtonText: '确定',
      type: 'warning',
    });
  }
};

// 打开抽屉
const openDrawer = () => {
  drawerVisible.value = true;
  pendingDone.value = null;
  searchValue.value = '';
  activeValue.value = '';
  selectedProducts.value = [];
  selectedCount.value = 0;
  isShowingSelected.value = false;
  fetchProducts();
};

// 获取商品列表
const fetchProducts = async () => {
  try {
    const response = await getProductList('', teamInfo.value.storeId, teamInfo.value.matchId);
    console.log('storeId:', teamInfo.value.storeId); // 调试输出
    console.log('matchId:', teamInfo.value.matchId); // 调试输出
    console.log('商品列表 API Response:', response); // 调试输出
    originalProductList.value = response;
    productList.value = response;
    console.log('商品列表:', originalProductList.value); // 调试输出
    console.log('Product list:', productList.value); // 调试输出
  } catch (error) {
    console.error('获取商品列表失败:', error);
    ElMessageBox.alert('获取商品列表失败', '错误', {
      confirmButtonText: '确定',
      type: 'error',
    });
  }
};

// 处理抽屉关闭前的操作
const handleBeforeClose = (done: () => void) => {
  if (selectedCount.value > 0) {
    pendingDone.value = done;
    promotionAdMessageBoxRef.value.showConfirm(); // 调用暴露的方法
    return false; // 阻止默认关闭
  }
  done();
};

// 处理确认关闭
const handleConfirmClose = () => {
  if (pendingDone.value) {
    pendingDone.value();
    pendingDone.value = null;
    resetDrawer();
    resetForm();
    console.log('Drawer confirmed close and reset:', productList.value); // 调试输出
  }
};

// 处理取消关闭
const handleCancelClose = () => {
  pendingDone.value = null;
  console.log('Drawer cancel close'); // 调试输出
};

// 计算自动增加后的预算
const calculateAutoAddBudget = () => {
  if (form.value.weekly_budget && form.value.autoAddPercentage) {
    const weeklyBudget = parseFloat(form.value.weekly_budget);
    const autoAddPercentage = parseFloat(form.value.autoAddPercentage);
    if (!isNaN(weeklyBudget) && !isNaN(autoAddPercentage)) {
      const autoAddBudget = weeklyBudget + (weeklyBudget * autoAddPercentage) / 100;
      form.value.autoAddBudget = autoAddBudget.toFixed(2);
      form.value.growth_rate = autoAddPercentage.toString(); // 设置 growthRate
      form.value.status = autoAddPercentage > 0; // 设置 status
    } else {
      form.value.autoAddBudget = '';
      form.value.growth_rate = '';
      form.value.status = false;
    }
  } else {
    form.value.autoAddBudget = '';
    form.value.growth_rate = '';
    form.value.status = false;
  }
};

// 提交表单
const submitForm = async () => {
  try {
    // 触发表单验证
    await formRef.value.validate();

    // 1. 创建广告活动
    const formData = {
      id: form.value.id,
      name: form.value.name,
      weekly_budget: Number(form.value.weekly_budget),
      growth_rate: Number(form.value.autoAddPercentage),
      status: form.value.status ? 1 : 0,
      match_id: teamInfo.value.matchId,
      store_id: teamInfo.value.storeId,
      startDate: form.value.startDate
        ? dayjs(form.value.startDate).format('YYYY-MM-DD')
        : null
    };

    const response = await addOzonAdvert(formData);
    console.log('新建广告活动 API Response:', response); // 调试输出
    // 2. 获取新建广告活动ID
    const newAdvertId = response.id;
    console.log('新建广告活动ID:', response.id); // 调试输出
    if (!newAdvertId) {
      throw new Error('未能获取新建广告活动ID');
    }

    // 3. 获取选择的商品ID列表
    const productIds = selectedProducts.value.map(p => p.detailId);
    if (productIds.length === 0) {
      throw new Error('请选择至少一个商品');
    }

    // 4. 调用商品关联接口
    await addProductsToAdvert(newAdvertId, productIds);
    await router.push('/ozonPromotion/ad');
    ElMessage.success(`广告活动创建成功，已关联${productIds.length}个商品！`);
    const confirmRefresh = window.confirm('提交成功！是否要刷新页面？');
    if (confirmRefresh) {
      // 刷新页面
      window.location.reload();
    }
    emit('create-success'); // 触发成功事件
    onCloseDrawer();
  } catch (error) {
    console.error('操作失败:', error);
    ElMessage.error(`操作失败: ${error.response?.data?.message || error.message}`);
  }
};



// 关闭抽屉
const onCloseDrawer = () => {
  drawerVisible.value = false;
  resetDrawer();
  resetForm();
};
// 重置抽屉
const resetDrawer = () => {
  searchValue.value = '';
  activeValue.value = '';
  selectedProducts.value = [];
  selectedCount.value = 0;
  isShowingSelected.value = false;
  productList.value = [...originalProductList.value];
};

// 重置表单
const resetForm = () => {
  formRef.value.resetFields();
  form.value = {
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
  };
};

// 页面加载时获取广告活动列表
onMounted(async () => {
  fetchProducts();
});
</script>

<style scoped>
.main-title {
  margin-top: 0;
  margin-bottom: 0;
  font-size: 24px;
  font-weight: bold;
  color: #000;
}

.subtitle {
  margin-bottom: 20px;
  font-size: 14px;
  color: #999;
}

.custom-input {
  width: 100%;
}

.right-card {
  height: 40%;
  border-radius: 15px;
  box-shadow: none;
}

.submit-btn {
  width: 80px;
  height: 55px;
  padding: 10px 20px;
  margin-top: 40px;
  font-size: 17px;
  font-weight: bold;
  color: #fff;
  cursor: pointer;
  background-color: #005bff;
  border: none;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.inline-item {
  flex: 1;
}

.subtitle {
  margin-top: 0;
  font-size: 14px;
  color: #999;
}

.add-btn {
  width: 60%;
  height: 56px;
  padding: 10px 20px;
  margin-top: 4px;
  font-size: 17px;
  font-weight: bold;
  color: #005bff;
  cursor: pointer;
  background-color: #e6e9f0;
  border: none;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.add-btn:hover {
  color: #005bff;
  background-color: #ced3d9;
}

.el-button--add {
  margin-left: 0%;
}

.custom-form {
  width: 100%;
}

/* 自定义抽屉样式 */
.drawer-wrapper {
  display: flex;
  justify-content: center;
}

:deep(.drawer) {
  left: 50% !important;
  width: 80% !important;
  transform: translateX(-50%) !important;
  will-change: transform;
}

.el-drawer.ttb {
  position: fixed !important;
  top: 0 !important;
  left: 50% !important;
  z-index: 1000 !important;
  width: 63% !important;
  padding: 20px !important;
  border-bottom-right-radius: 30px !important;
  border-bottom-left-radius: 30px !important;
  transform: translateX(-50%) !important;
}

.el-drawer__body {
  margin-top: -10px !important;
}

.el-drawer__header {
  height: 50px !important;
}

.custom-drawer-enter-active,
.custom-drawer-leave-active {
  transition: all 0.5s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

.custom-drawer-enter-from,
.custom-drawer-leave-to {
  transform: translateY(-100%) translateX(-50%) !important;
}

:deep(.el-drawer__shadow) {
  transition: opacity 0.5s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

.title-container {
  display: flex;
  flex-direction: column;
}

.title-container h3 {
  margin-top: 0 !important;
  font-size: 24px !important;
  font-weight: bold !important;
  color: #000 !important;
}

.controls {
  display: flex;
  align-items: center;
  width: 100%;
  gap: 10px;
  padding: 16px;
}

.search-box {
  flex-grow: 1;
  width: 50% !important;
}

.footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px;
  border-top: 1px solid #ebeef5;
}

.cascader {
  width: 60% !important;
}

.filter-btn {
  float: right;
  width: 18%;
  height: 56px;
  padding: 10px 20px;
  margin-top: 4px;
  font-size: 16px;
  color: #808081;
  cursor: pointer;
  background-color: #f0f2f5;
  border: #f0f2f5 2px solid;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.filter-btn:hover {
  color: #525e6b;
  background-color: white;
  border: #ced3d9 2px solid;
}

.filter-btn:checked {
  color: #525e6b;
  background-color: white;
  border: #005bff 2px solid;
}

.selected-card {
  position: relative;
  display: flex;
  width: 100%;
  height: 9%;
  margin-top: 100px;
  background-color: #203148;
  border-radius: 10px;
}

.confirm-btn {
  height: 35px;
  margin-left: 20px;
  font-size: 15px;
  font-weight: bold;
  background-color: #005bff;
  border: #005bff 2px solid;
  border-radius: 5px;
}

.min-budget {
  margin-left: 450px;
  font-size: 15px;
  color: white;
}

.selected-count {
  font-size: 15px;
  color: #f0f2f5;
}
</style>

