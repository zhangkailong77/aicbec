<template>
  <div class="promotion-ad">
    <h1 class="title">商品推广</h1>
    <!-- 控制栏 -->
    <PromotionAdControls @create-ad="showDrawer" />

    <!-- 抽屉 -->
    <el-drawer
      v-model="openDrawer"
      :before-close="handleBeforeClose"
      direction="ttb"
      :size="drawerSize"
      wrapper-class="custom-drawer-wrapper"
      class="custom-drawer"
      :style="{ width: '80%' }"
      append-to-body
      lock-scroll="false"
    >
      <template #title>
        <div class="title-container">
          <h3>启动《模版》广告活动</h3>
          <p class="subtitle">按点击次数收费</p>
        </div>
      </template>
      <PromotionAdDrawer @submit="onSubmit" @cancel="onCloseDrawer" v-model="drawerVisible"
                         @create-success="handleCreateSuccess"  />
    </el-drawer>

    <!-- 弹窗 -->
    <PromotionAdMessageBox
      ref="promotionAdMessageBoxRef"
      @confirm-close="handleConfirmClose"
      @cancel-close="handleCancelClose"
    />

    <!-- 表格 -->
    <PromotionAdTable :tableData="tableData" @view="handleView" @edit="handleEdit" />

    <!-- 无数据时的提示 -->
    <PromotionAdEmpty v-if="tableData.length = 0" @create-ad="showDrawer" />
  </div>
</template>

<script setup>
import { ref,onMounted  } from 'vue';
import PromotionAdControls from './components/PromotionAdControls.vue';
import PromotionAdDrawer from './components/PromotionAdDrawer.vue';
import PromotionAdEmpty from './components/PromotionAdEmpty.vue';
import PromotionAdMessageBox from './components/PromotionAdMessageBox.vue';
import { addOzonAdvert, addProductsToAdvert, getOzonAdverts } from '@/api/ozon/promotion';
import dayjs from 'dayjs';
import { ElMessage, ElMessageBox } from 'element-plus'
import router from "@/router";
import {defaultProps as filteredTableData} from "@/utils/tree";
const openDrawer = ref(false); // 控制抽屉开关
const pendingDone = ref(null); // 暂存关闭回调逻辑
const drawerSize = ref('760px'); // 抽屉大小
const promotionAdMessageBoxRef = ref(null); // 弹窗组件引用
const tableData = ref([]); // 模拟表格数据

// 打开抽屉
const showDrawer = () => {
  openDrawer.value = true;
};

// 关闭抽屉
const onCloseDrawer = () => {
  openDrawer.value = false;
};


// 广告活动创建成功后的处理
const handleCreateSuccess = () => {
  fetchData();        // 刷新广告列表
  openDrawer.value = false; // 关闭抽屉
};



// 在广告活动创建成功的逻辑中调用 fetchData 函数
const onSubmit = async (formData) => {
  try {
    // 触发表单验证
    await formRef.value.validate();

    // 1. 创建广告活动
    const response = await addOzonAdvert({
      name: formData.name,
      weekly_budget: Number(formData.weekly_budget),
      growth_rate: Number(formData.autoAddPercentage),
      status: formData.status ? 1 : 0,
      match_id: formData.match_id,
      store_id: formData.store_id,
      startDate: formData.startDate ? dayjs(formData.startDate).format('YYYY-MM-DD') : null,
      endDate: formData.endDate ? dayjs(formData.endDate).format('YYYY-MM-DD') : null,
      paymentMethod: formData.paymentMethod,
      autoAddBudget: formData.autoAddBudget,
    });
    console.log('新建广告活动 API Response:', response); // 调试输出

    // 2. 获取新建广告活动ID
    const newAdvertId = response.id;
    console.log('新建广告活动ID:', response.id); // 调试输出
    if (!newAdvertId) {
      throw new Error('未能获取新建广告活动ID');
    }

    // 3. 获取选择的商品ID列表
    const productIds = formData.product.split(',').map(id => parseInt(id));
    if (productIds.length === 0) {
      throw new Error('请选择至少一个商品');
    }

    // 4. 调用商品关联接口
    await addProductsToAdvert(newAdvertId, productIds);
    // 将新创建的广告活动数据加入到过滤的表格数据中
    const newAdvertData = {
      id: newAdvertId,
      name: formData.name,
      weeklyBudget: formData.weekly_budget,
      growthRate: formData.autoAddPercentage,
      status: formData.status,
      matchId: formData.match_id,
      storeId: formData.store_id,
      createTime: new Date().toISOString(),
    };

    // 优先展示新创建的广告活动
    filteredTableData.value.unshift(newAdvertData); // 将新广告活动插入到表格数据的开头

    handleCreateSuccess();
    // 显示成功提示
    ElMessage.success(`广告活动创建成功，已关联${productIds.length}个商品！`);

    // 调用 fetchData 函数更新表格数据
    await fetchData();

    // 关闭表单抽屉
    onCloseDrawer();
  } catch (error) {
    console.error('操作失败:', error);
    ElMessage.error(`操作失败: ${error.response?.data?.message || error.message}`);
  }
};

// 刷新广告列表
const fetchData = async () => {
  try {
    const response = await getOzonAdverts({
      // 添加必要的请求参数
      sortField: 'createdAt',
      sortOrder: 'descending'
    });
    tableData.value = response || [];
    console.log('获取广告活动成功:', response);
  } catch (error) {
    console.error('获取广告活动失败:', error);
    ElMessage.error('获取广告列表失败');
  }
};


// 查看操作
const handleView = (row) => {
  console.log('查看：', row);
};

// 编辑操作
const handleEdit = (row) => {
  console.log('编辑：', row);
};

// 点击关闭时触发弹窗
const handleBeforeClose = (done) => {
  pendingDone.value = done; // 保存关闭回调逻辑
  promotionAdMessageBoxRef.value.showConfirm(); // 显示弹窗
  return false; // 阻止抽屉默认关闭
};

// 确认关闭逻辑
const handleConfirmClose = () => {
  if (pendingDone.value) {
    pendingDone.value(); // 执行保存的关闭逻辑
    pendingDone.value = null; // 清理回调
  }
};

// 取消关闭逻辑
const handleCancelClose = () => {
  pendingDone.value = null; // 清理回调
};

// 页面加载时获取广告活动列表
onMounted(() => {
  fetchData();
});
</script>
<style scoped>
@import url('@/views/Ozon/ozon.scss');

.promotion-ad {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
  padding: 24px;
  text-align: left;
  background-color: #fff;
}

.title{
  margin-left: 10%;
  font-size: 32px;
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

.title-container p.subtitle {
  margin-top: 0;
  font-size: 14px;
  color: #666;
}

:deep(.el-drawer__title) {
  margin-top: 0;
}
</style>

<style>
/* 自定义抽屉样式 */
.custom-drawer-wrapper {
  display: flex;
  justify-content: center;
}

:deep(.custom-drawer) {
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

.el-drawer__body{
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
</style>
