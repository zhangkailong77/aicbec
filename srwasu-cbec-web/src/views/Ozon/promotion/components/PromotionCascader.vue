<template>
  <div class="filter-container">
    <!-- 筛选器按钮 -->
    <div class="filter-toggle" @click="toggleExpand">
      筛选器 {{ isExpanded ? '▴' : '▾' }}
    </div>

    <!-- 筛选器展开的卡片 -->
    <div v-if="isExpanded" class="filter-dropdown">
      <!-- 左侧分类 -->
      <div class="filter-sidebar">
        <ul class="filter-list">
          <li
            v-for="(filter, index) in filters"
            :key="index"
            :class="{ active: index === activeFilter }"
            class="filter-item"
            @click="selectFilter(index)"
          >
            {{ filter }}
          </li>
        </ul>
      </div>

      <!-- 右侧内容 -->
      <div class="filter-content">
        <div v-if="activeFilter === 0">
          <OzonSearch
            class="search-box"
            v-model="searchValue"
            label=""
            placeholder="类目名称、商品名称、类型"
            inputId="product-search"
            @search="handleSearch"
          />
          <el-tree
            :data="treeData"
            show-checkbox
            node-key="id"
            :default-expanded-keys="[2, 3]"
            :default-checked-keys="[5]"
            :props="treeProps"
            class="tree-control"
            @check-change="handleTreeCheckChange"
          />
        </div>
        <div v-else-if="activeFilter === 1">
          <OzonSearch
            class="search-box"
            v-model="searchValue"
            label=""
            placeholder="品牌名称"
            inputId="product-search"
            @search="handleSearch"
          />
        </div>
        <div v-else-if="activeFilter === 2">
          <h3>仓库</h3>
          <el-checkbox-group v-model="checkList" class="warehouse-checkbox-group">
            <el-checkbox label="FBO" />
            <el-checkbox label="FBS" />
          </el-checkbox-group>
        </div>
        <div v-else-if="activeFilter === 3">
          <h3>价格</h3>
          <div class="price-range">
            <OzonInput
              v-model="priceMin"
              type="number"
              placeholder="价格₽起"
              class="custom-input"
              width="85%"
              @input="calculateAutoAddBudget"
            />
            <OzonInput
              v-model="priceMax"
              type="number"
              placeholder="价格最高₽"
              class="custom-input"
              width="85%"
              @input="calculateAutoAddBudget"
            />
          </div>
        </div>
        <div v-else-if="activeFilter === 4">
          <h3>附加信息</h3>
          <el-checkbox label="在其他广告活动中没有" v-model="additionalInfo" />
        </div>
      </div>

      <!-- 操作按钮 -->
      <div class="filter-footer">
        <el-button class="filter-footer-apply" size="small" @click="applyFilters">
          应用
        </el-button>
        <el-button class="filter-footer-reset" size="small" @click="resetFilters">
          重置
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { ElButton, ElMessageBox } from 'element-plus';
import OzonSearch from '../../components/OzonSearch.vue';
import OzonInput from '../../components/OzonInput.vue';
import { getProductList, ProductListVOData } from '@/api/ozon/promotion' // 导入类型和 API 请求函数

const isExpanded = ref(false);
const activeFilter = ref(0); // 当前激活的分类索引

// 左侧筛选器选项
const filters = ['类别', '品牌', '仓库', '价格', '附加信息'];

// 右侧筛选器数据
const searchValue = ref('');
const priceMin = ref<number | null>(null);
const priceMax = ref<number | null>(null);
const additionalInfo = ref(false);
const checkList = ref<string[]>([]); // 仓库复选框列表
const selectedCategoryIds = ref<number[]>([]); // 选中的类别ID

const emit = defineEmits(['update:table-data']);

const treeData = ref([
  {
    id: 1,
    label: 'Детские товары',
    children: [
      {
        id: 4,
        label: 'Детская комната',
        children: [
          {
            id: 9,
            label: 'Детская мебель',
            children: [
              { id: 14, label: 'Кафы, комоды, тамбы детские' },
            ],
          },
        ],
      },
    ],
  },
  {
    id: 2,
    label: 'Мебель',
    children: [
      {
        id: 5,
        label: 'Мебель для хранения',
        children: [
          {
            id: 10,
            label: 'Комоды и тамбы',
            children: [
              { id: 15, label: 'Комоды' },
            ],
          },
        ],
      },
    ],
  },
]);

const treeProps = {
  children: 'children',
  label: 'label',
};

const originalProductList = ref<ProductListVOData>([]);
const productList = ref<ProductListVOData>([]);

const toggleExpand = () => {
  isExpanded.value = !isExpanded.value;
};

const selectFilter = (index: number) => {
  activeFilter.value = index;
};

const handleSearch = async (query: string) => {
  try {
    const response = await getProductList(query, 101, 1);
    if (response.data && response.data.length > 0) {
      productList.value = response.data;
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

const handleTreeCheckChange = (data: any, checked: boolean, indeterminate: boolean) => {
  if (checked) {
    selectedCategoryIds.value.push(data.id);
  } else {
    selectedCategoryIds.value = selectedCategoryIds.value.filter(id => id !== data.id);
  }
};

const applyFilters = async () => {
  let filteredData = originalProductList.value;

  // 搜索过滤
  if (searchValue.value) {
    filteredData = filteredData.filter(item =>
      item.name.includes(searchValue.value) || item.ozonId.toString().includes(searchValue.value)
    );
  }

  // 类别过滤
  if (selectedCategoryIds.value.length > 0) {
    filteredData = filteredData.filter(item =>
      selectedCategoryIds.value.includes(item.category_id)
    );
  }

  // 仓库过滤
  if (checkList.value.length > 0) {
    filteredData = filteredData.filter(item =>
      checkList.value.includes(item.warehouse_type)
    );
  }

  // 价格过滤
  if (priceMin.value !== null || priceMax.value !== null) {
    filteredData = filteredData.filter(item => {
      const price = parseFloat(item.price.toString());
      return (priceMin.value === null || price >= priceMin.value) &&
        (priceMax.value === null || price <= priceMax.value);
    });
  }

  // 附加信息过滤
  if (additionalInfo.value) {
    filteredData = filteredData.filter(item => !item.in_other_adverts);
  }

  productList.value = filteredData;
  isExpanded.value = false;
  emit('update:table-data', filteredData);
};

const resetFilters = () => {
  searchValue.value = '';
  selectedCategoryIds.value = [];
  checkList.value = [];
  priceMin.value = null;
  priceMax.value = null;
  additionalInfo.value = false;
  applyFilters();
};

const fetchProducts = async () => {
  try {
    const response = await getProductList('', 101, 1);

    if (response.code === 0 && Array.isArray(response.data)) {
      originalProductList.value = response.data;
      productList.value = response.data; // 确保 productList 初始化为所有商品
      console.log('Original product list fetched:', originalProductList.value); // 调试输出
    }
  } catch (error) {
    console.error('获取商品列表失败:', error);
  }
};

// 页面加载时获取商品列表
onMounted(fetchProducts);
</script>

<style scoped>
.filter-container {
  position: relative;
}

.filter-toggle {
  display: flex;
  width: 30%;
  height: 50px;
  font-size: 16px;
  color: #7a7a7b;
  cursor: pointer;
  background-color: #f0f2f5;
  border: 2px solid #f0f2f5;
  border-radius: 10px;
  justify-content: center;
  align-items: center;
}

.filter-toggle:hover {
  background-color: white;
  border-color: #bbc9d7;
}

.filter-dropdown {
  position: absolute;
  top: 100%;
  left: 0;
  z-index: 10;
  width: 160%;
  height: 350px;
  padding: 10px;
  margin-top: 10px;
  background: #fff;
  border: 1px solid #ebeef5;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgb(0 0 0 / 10%);
}

.filter-sidebar {
  float: left;
  width: 30%;
  border-right: 1px solid #ebeef5;
}

.filter-list {
  padding: 10px;
  margin-top: 5%;
  margin-left: 0;
  list-style: none;
}

.filter-item {
  padding: 8px;
  margin-bottom: 10px;
  font-size: 16px;
  color: #606266;
  cursor: pointer;
}

.filter-item.active {
  border-left: #005cff 5px solid;
}

.filter-content {
  width: 70%;
  padding: 16px;
  margin-left: 31%;
  font-size: 14px;
}

.filter-footer {
  position: absolute;
  bottom: 10px;
  left: 10px;
  display: flex;
  justify-content: flex-start;
  align-items: center;
  gap: 5px;
  width: calc(100% - 20px);
  padding: 0 10px;
}

.filter-footer .el-button {
  height: 40px;
  min-width: 60px;
  margin-top: 10px;
  margin-bottom: 5px !important;
  font-size: 15px;
  font-weight: bold;
  border-radius: 6px;
}

.filter-footer-apply {
  color: white;
  background-color: #005cff;
  border-color: #005cff;
}

.filter-footer-apply:hover {
  color: white;
  background-color: #0045bd;
  border-color: #0045bd;
}

.filter-footer-reset {
  color: #005cff;
  background-color: #f0f2f5;
  border-color: #f0f2f5;
}

.filter-footer-reset:hover {
  color: #005cff;
  background-color: #e6ebf1;
  border-color: #e6ebf1;
}

.search-box {
  flex-grow: 1;
  width: 90%;
}

.price-range {
  display: flex;
  gap: 1px;
}

.tree-control {
  width: 90%;
  max-height: 200px;
  padding: 10px;
  margin-top: 10px;
  overflow-y: auto;
  font-size: 16px;
  background-color: #f9f9f900;
  border: 1px solid #ebeef500;
  border-radius: 10px;
}

::v-deep(.el-tree-node__content) {
  display: flex;
  height: 32px !important;
  cursor: pointer;
  border-radius: 10px !important;
  align-items: center;
}

::v-deep(.el-checkbox) {
  --el-checkbox-checked-input-border-color: #005cff;
  --el-checkbox-checked-bg-color: #005cff;
  --el-checkbox-input-border-color-hover: #bbc9d7;
  --el-checkbox-input-border: #d6dfe7 1px solid;
  --el-checkbox-input-border-radius: 10px;
}

.warehouse-checkbox-group {
  display: flex;
  flex-direction: column;
}

.vertical-checkbox-group .el-checkbox {
  margin-bottom: 10px;
}
</style>
