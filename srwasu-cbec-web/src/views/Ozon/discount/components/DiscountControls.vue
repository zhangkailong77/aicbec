<template>
  <!-- 过滤条件 -->
  <div class="filter-bar">
    <el-button-group class="filter-chips">
      <el-button
        style=" margin-right: 2px; margin-left: 2px; justify-content: center; align-items: center;"
        :type="activeTab === 'ozon' ? 'primary' : ''"
        @click="activeTab = 'ozon'">
        来自Ozon
      </el-button>
      <el-button :type="activeTab === 'my' ? 'primary' : ''" @click="activeTab = 'my'">
        我的促销活动
      </el-button>
    </el-button-group>

    <el-button-group class="status-filter">
      <el-button
        style="margin: 2px;"
        :type="activeTab === 'useful' ? 'primary' : ''"
        @click="activeTab = 'useful'">
        可用的
        <el-badge :value="usefulCount" class="status-badge" />
      </el-button>
      <el-button :type="activeTab === 'completed' ? 'primary' : ''" @click="activeTab = 'completed'">
        已完成
      </el-button>
    </el-button-group>

    <el-select v-model="selectedType" placeholder="促销机制" clearable style="margin-right: 20px;">
      <el-option
        v-for="type in Object.keys(typeMap)"
        :key="type"
        :label="typeMap[type]"
        :value="type"
      />
    </el-select>

    <OzonSearch style="width: 50%;" placeholder="名称" prefix-icon="el-icon-search" v-model="searchText" class="search-input" @input="handleSearch" />

    <el-button type="primary" class="create-btn" @click="handleCreate">
      创建促销活动
      <el-icon class="plus-icon">
        <Plus />
      </el-icon>
    </el-button>

    <el-button class="analytics-btn" @click="goToAnalytics">
      <el-icon>
        <DataAnalysis />
      </el-icon>
    </el-button>
  </div>

  <div class="container">
    <!-- 主内容区和侧边栏 -->
    <el-row :gutter="20">
      <el-col :span="18">
        <div class="main-content">
          <!-- 列表布局 -->
          <el-row :gutter="20" class="list-container" v-if="filteredHighlights && filteredHighlights.length > 0">
            <!-- 列表项 -->
            <el-col :span="24" v-for="(highlight, index) in filteredHighlights" :key="index">
              <div class="highlight-item" @click="goToDetail(highlight.id)">
                <div class="header">
                  <span class="time">{{ formatDate(highlight.startDate) }} - {{ formatDate(highlight.endDate) }}</span>
                  <span class="separator">|</span>
                  <span class="type">{{ typeMap[highlight.type] }}</span>
                  <div class="action-points">
                    <span v-for="(point, index) in highlight.points" :key="index" class="action-point"></span>
                  </div>
                </div>
                <div class="highlight-content">
                  <p class="name">{{ highlight.name }}</p>
                </div>
              </div>
            </el-col>
          </el-row>
          <!-- 空内容页面 -->
          <EmptyContent class="empty-content" v-else @create-ad="$emit('create-ad')" />
        </div>
      </el-col>
      <el-col :span="6" v-if="showSidebar">
        <div class="sidebar">
          <div class="banner-container">
            <div class="banner-header">
              <img src="@/assets/imgs/ozon/bag-coupon.jpg" alt="Banner" class="banner-image"/>
              <h3 class="banner-title">使用优惠券提升销量</h3>
            </div>
            <div class="banner-content">
              <p class="description">为您的商品创建一个折扣券。您可以使其对所有人开放，或自行选择买家。</p>
            </div>
            <div class="action-container">
              <el-button type="primary" size="medium" @click="handleCreate">创建促销活动</el-button>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue';
import { useRouter } from 'vue-router'
import {
  Search,
  Plus,
  DataAnalysis
} from '@element-plus/icons-vue'
import OzonSearch from '../../components/OzonSearch.vue'
import { CommonResult, Discount, DiscountData, getPromotionList } from '@/api/ozon/discount'
import EmptyContent from './DiscountEmpty.vue';
import dayjs from 'dayjs'

const router = useRouter()
const activeTab = ref('my')
const selectedType = ref('');
const searchText = ref('');
const dateRange = ref<[string, string]>(['', '']);
const selectedMechanism = ref('');
const goToDetail = (id: number) => {
  router.push({ path: `/ozonPricePromotion/detail/${id}` });
};

const fetchData = async () => {
  try {
    const response = await getPromotionList();
    highlights.value = response || [];
    showSidebar.value = true;
  } catch (error) {
    console.error('Failed to fetch promotion list:', error);
    highlights.value = []; // 请求失败时也设置为空数组
    showSidebar.value = true;
  }
};

const usefulCount = computed(() => {
  return highlights.value.length;
});

const formatDate = (dateStr: string) => {
  return dayjs(dateStr).format('YYYY-MM-DD');
}

const typeMap = {
  discount: '折扣活动',
  'full-reduction': '满减活动',
  gift: '促销码'
}

const filteredHighlights = computed(() => {
  return highlights.value
    .filter((highlight) => {
      const matchesType = !selectedType.value || highlight.type === selectedType.value;
      const matchesMechanism = !selectedMechanism.value || highlight.mechanism === selectedMechanism.value;
      const matchesName = searchText.value ? highlight.name.includes(searchText.value) : true;
      const matchesDateRange = dateRange.value[0] && dateRange.value[1]
        ? dayjs(highlight.startDate).isAfter(dayjs(dateRange.value[0]).subtract(1, 'day')) && dayjs(highlight.endDate).isBefore(dayjs(dateRange.value[1]).add(1, 'day'))
        : true;

      return matchesType && matchesMechanism && matchesName && matchesDateRange;
    })
    .reverse(); // 添加这行代码以实现倒序展示
});


const handleSearch = () => {
  // 处理搜索逻辑
}

const handleCreate = () => {
  // 添加路由跳转
  router.push('/ozonPricePromotion/create')
}

const goToAnalytics = () => {
  // 跳转分析页面
}

const highlights = ref<Discount[]>([]); // 默认值为空数组
const showSidebar = ref(true);

onMounted(() => {
  fetchData();
});

defineEmits(['create-ad']);
</script>


<style scoped>
.container {
  padding: 20px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.main-content {
  flex: 1;
  max-width: 800px;
  flex-direction: row;
}

.filter-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-left: 3%;
  width: 90%;
  margin-bottom: 20px;
}

.filter-chips {
  display: flex;
  flex-direction: row;
  background-color: #f0f2f5 !important;
  border-radius: 10px;
  align-items: center;
}

.status-filter {
  display: flex;
  margin-right: 20px;
  height: 43px;
  background-color: #f0f2f5 !important;
  border-radius: 10px;
  flex-direction: row;
  align-items: center;
}

.search-input {
  width: 100%;
  height: 45px;
  margin-right: 0;
}

.create-btn {
  width: auto;
  margin-right: 20px;
  margin-left: 20px;
  height: 45px;
  font-weight: bold;
  background-color: #255af6;
  border: #255af6 2px solid;
  border-radius: 10px;
}

.create-btn:hover{
  background-color: #1a44b6;
  border: #1a44b6 2px solid;
}

.analytics-btn {
  width: 43px;
  height: 43px;
  margin-left: 0;
  background-color: #f0f2f5;
  border: #f0f2f5 2px solid;
  border-radius: 10px;
}

.el-button.el-button--primary.el-button--medium {
  height: 45px;
  font-weight: bold;
  background-color: #255af6;
  border: #255af6 2px solid;
  border-radius: 10px;
}

.el-button.el-button--primary.el-button--medium:hover {
  background-color: #1a44b6;
  border: #1a44b6 2px solid;
}

.el-button.el-button--medium {
  height: 45px;
  font-weight: bold;
  background-color: #f0f2f5;
  border: #f0f2f5 2px solid;
  border-radius: 10px;
}

.el-button.el-button--medium:hover {
  background-color: white;
  border: 2px solid #bec9d6;
}

/* 按钮组样式 */
::v-deep(.el-button-group) {
  margin-left: 20px;
}

::v-deep(.el-button-group .el-button) {
  height: 43px;
  font-size: 15px;
  color: rgb(0 17 34 / 66%);
  background-color: #f0f2f5;
  border-color: #f0f2f5;
  border-radius: 10px;
}

::v-deep(.el-button-group .el-button--primary){
  background: #f0f2f5;
  border: #5199f2 2px solid;
}

::v-deep(.el-button-group .el-button--primary:hover){
  background: #f0f2f5 !important;
  border: #5199f2 2px solid !important;
}

::v-deep(.el-button-group .el-button:hover){
  background-color: white;
  border: 2px solid #bec9d6;
}

/* 选择器样式 */
::v-deep(.el-input) {
  height: 42px;
  color: rgb(0 17 34 / 95%);
  background-color: #f0f2f5;
  border: none;
  border-radius: 10px;
}

::v-deep(.el-input__wrapper) {
  width: 50%;
  height: 100%;
  color: rgb(0 17 34 / 95%);
  background-color: #f0f2f5;
  border: none !important;
  border-color: #f0f2f500 !important;
  border-radius: 10px;
}

::v-deep(.el-input__wrapper:focus) {
  background-color: white;
  border: #5199f2 2px solid !important;
}

.list-container {
  width: 100%;
  margin-top: 10px;
  margin-bottom: 20px;
  margin-left: 12px;
}

.highlight-item {
  position: relative;
  height: 60px;
  padding: 15px;
  margin-left: 10%;
  background-color: #f5f7fa;
  border-radius: 20px;
  transition: transform 0.3s ease;
  margin-bottom: 20px;
  cursor: pointer; /* 添加鼠标指针样式以提示可点击 */
}

.highlight-item:hover {
  background-color: #f4faff;
}

.header {
  display: flex;
  align-items: center;
  margin-bottom: 4px;
}

.time,
.type {
  padding: 5px;
  font-size: 14px;
  color: #666;
}

.separator {
  color: #666;
}

.action-points {
  position: absolute;
  top: 8px;
  right: 10px;
}

.action-point {
  display: inline-block;
  width: 4px;
  height: 4px;
  margin-left: 2px;
  background-color: #666;
}

.highlight-content .name {
  margin-top: 0;
  margin-left: 5px;
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.sidebar {
  position: relative;
  width: 300px;
  background-color: white;
  border-radius: 10px;
  padding: 20px;
}

.banner-image {
  margin-bottom: 20px;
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

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 300px;
  margin-left: 20px;
  background-color: white;
  border-radius: 10px;
  padding: 20px;
}
</style>
