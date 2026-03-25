<template>
  <div class="ozon-wrap">
    <div class="ozon-page-container">
      <div>
        <h2 class="page-title">库存商品</h2>
      </div>

      <ElSkeleton v-if="isLoading" :rows="2" animated/>

      <div v-else>
        <div>
          <div>
            <OzonDropdownButton
              v-if="warehouseOptions"
              :label="'仓库'"
              :options="warehouseOptions"
              :display-field="'name'"
              :handle-change="handleChange"
              :model-value="selectedWarehouse"
              :can-clear="false"
              :style="{ height: '44px', maxWidth:'100%'}"
            />
          </div>
          <div class="tabs-container">
            <OzonTabsBar v-model:selectedTab="selectedTab1" @update:selected-tab="handleTab1Change" :tabs="tabs1" />
            <OzonTabsBar v-if="selectedTab1=='in-warehouse'"  v-model:selectedTab="selectedTab2" :tabs="tabs2" />
            <OzonSearch
              class="search-box"
              placeholder="货号或名称"
              :model-value="searchText"
              @update:model-value="updateSearchText"
              :style="{ width: '300px' }"
            />
          </div>
        </div>
        <div class="table-container">
          <OzonTable
            v-if="filteredTableData?.length>0"
            :fixed-headers="dynamicHeaders"
            :rows="filteredTableData"
            :showCellBorders="false"
            :showRowDividers="true"
            :row-height="82"
            :header-height="60"
          >
            <template #cell-photo="{ row }">
              <div class="photo-cell">
                <img
                  v-if="row.photo && JSON.parse(row.photo)?.length > 0"
                  :src="JSON.parse(row.photo)[0]"
                  alt="商品图片"
                  class="product-image"
                />
                <div v-else class="no-image">无图片</div>
              </div>
            </template>

            <template #cell-name="{ row }">
              <div class="name-cell">
                <div class="main-name">{{ row.name }}</div>
                <div class="sub-catalog">{{ row.catalogNumber }}</div>
              </div>
            </template>

            <template #cell-status="{ row }">
              <div class="status-cell">
                <div class="status-tag" :class="getStatusClass(row)">
                  {{ getStatusText(row) }}
                </div>
              </div>
            </template>

            <template #cell-sellingPrice="{ row }">
              <div class="price-cell">
                {{ formatPrice(row.sellingPrice) }}
              </div>
            </template>

            <template #cell-container-quantity="{ row }">
              <OzonTableDropdown class="quantity-cell" alignment="right">

                <template #text-container>
                  <div class="quantity-content">
                    <span class="quantity-text">
                      {{ row?.quantity != null && row?.quantity >= 0 ? row.quantity : '---' }}
                    </span>

                  </div>
                </template>

                <template #menu="{ toggleDropdown }">
                  <StockCard
                    :product="row"
                    :selectedWarehouse="selectedWarehouse"
                    :toggleDropdown="toggleDropdown"
                    :warehouse-options="warehouseOptions"
                  />
                </template>
              </OzonTableDropdown>
            </template>

            <template #cell-totalQuantity="{ row }">
              <div class="total-quantity-cell">
                {{ row.totalQuantity }}
              </div>
            </template>
          </OzonTable>
          <div v-else>
            <div>
              <NoDataCard
                :image="emptyImage"
                title="这个仓库暂无商品"
                description="请手动或通过XLS模板将其放置"
                image-width="150px"
                image-height="150px"
                :style="{
                  height: 'auto',
                  backgroundColor: 'transparent',
                  fontSize: '15px',
                  paddingTop: '50px'
                }"
                @button-click="resetFilters"
              />
            </div>
          </div>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import * as OzonApi from '@/api/ozon/warehouse';
import { OzonStockVO } from "@/api/ozon/warehouse";
import {StockCard} from "@/views/Ozon/stock/components";
import {OzonSearch, OzonTable,OzonTabsBar,OzonDropdownButton,OzonTableDropdown} from "@/views/Ozon/components";
import {ElNotification} from "element-plus";
import emptyImage from "@/assets/imgs/ozon/empty-box-bc.png";
import {NoDataCard} from "@/views/Ozon/warehouse/components";

const route = useRoute();
const router = useRouter();

const isLoading = ref(false);

const warehouseOptions = ref(null);

// 第一个 OzonTabsBar 的数据
const tabs1 = [
  { label: '在这个仓库中', value: 'in-warehouse' },
  { label: '所有商品', value: 'all-products' }
]
const selectedTab1 = ref('in-warehouse' )

const dynamicHeaders = computed(() => {
  const baseHeaders = [
    {
      key: 'photo',
      main: '照片',
      minWidth: 80,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        textAlign: 'left',
        padding: '0',
      },
    },
    {
      key: 'name',
      subKey: 'catalogNumber',
      main: '商品名称',
      sub: '货号',
      minWidth: 560,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        textAlign: 'left',
        padding: '0',
      },
    },
    {
      key: 'sellingPrice',
      main: '当前价格',
      minWidth: 120,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        textAlign: 'right',
        padding: '0',
      },
    },
    {
      key: 'quantity',
      main: '在仓库中，件',
      minWidth: 140,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        padding: '0',
        textAlign: 'right',
      },
    },
    {
      key: 'totalQuantity',
      main: '在我的仓库中的总数，件',
      minWidth: 135,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        textAlign: 'right',
        padding: '0',
      },
    },
  ]

  if (selectedTab1.value === 'in-warehouse') {
    const statusHeader = {
      key: 'status',
      main: '状态',
      minWidth: 160,
      style: {
        fontWeight: 'bold',
        verticalAlign: 'top',
        textAlign: 'left',
        padding: '0',
      },
    }

    baseHeaders.splice(2, 0, statusHeader)

    return baseHeaders
  } else {
    return baseHeaders
  }
})

const searchText = ref('')

const updateSearchText = (newValue: string) => {
  searchText.value = newValue;
};

const handleTab1Change = async (newTab: string) => {
  selectedTab2.value = 'all';
  await router.replace({
    query: {...route.query, tab: newTab},
  });
};

const productAllList = ref();


// 第二个 OzonTabsBar 的数据
const tabs2 = [
  { label: '所有', value: 'all' },
  { label: '有现货', value: 'in-stock' },
  { label: '已售罄', value: 'sold-out' }
]
const selectedTab2 = ref('all')

// 当前选中的仓库 ID
const selectedWarehouse = ref<{ name: string; id: number } | null>(null)

// 下拉框选择事件
const handleChange = (value: { name: string; id: number }) => {
  console.log('Selected value:', value);
  selectedWarehouse.value = value;

  router.push({
    path: `/ozonLogistics/warehouse/${value.id}/stocks`,
  });
};


// 获取所有商品库存数据
const fetchTableData = async () => {
  try {
    isLoading.value = true;

    warehouseOptions.value = await OzonApi.getWarehouseOptions();

    // 从路由参数中获取 warehouseId
    const warehouseId = Number(route.params.warehouseId);

    if (!isNaN(warehouseId)) {
      const warehouse = warehouseOptions.value.find((item) => item.id === warehouseId);
      if (warehouse) {
        selectedWarehouse.value = warehouse;
        tableData.value = await OzonApi.getWarehouseStocks(warehouseId);

      } else {
        await handleNotFound();
        selectedWarehouse.value = null;
      }
    } else {
      await handleNotFound();
      selectedWarehouse.value = null;
    }


    isLoading.value = false;

  } catch (error) {
    console.error('Failed to fetch table data:', error);
  }
}

// 获取所有商品列表
const fetchAllProducts = async () => {
  try {
    isLoading.value = true;
    productAllList.value = await OzonApi.getProductsStocks();
    isLoading.value = false;
  } catch (error) {
    console.error('Failed to fetch all products:', error);
  }
};


// 表格数据
const tableData = ref<OzonStockVO[]>([])

export interface OzonStockVO {
  productDetailId: number;
  photo: string; // 商品图片 URL
  name: string; // 商品名称
  catalogNumber: string; // 商品目录编号
  sellingPrice: number; // 商品售价
  ownerWarehouses: {
    stockId: number;
    warehouseId: number; // 所属仓库的 ID
    warehouseName: string; // 所属仓库的名称
    quantity: number; // 在仓库中的数量
    isError: boolean; // 是否存在错误
  }[];
  selectedWarehouse?: {
    stockId: number;
    status: string; // 商品状态（OnSale, Sellout）
    warehouseId: number; // 所属仓库的 ID
    warehouseName: string; // 所属仓库的名称
    quantity: number; // 在仓库中的数量
    isError: boolean; // 是否存在错误
  };
  totalQuantity?: number;
}

// 根据仓库和选项卡过滤数据
const filteredTableData = computed(() => {
  let data = [];

  if (selectedTab1.value === 'all-products') {
    data = productAllList.value?.map(product => {
      const matchingItem = tableData.value.find(item => item.productDetailId === product.productDetailId);

      if (matchingItem) {
        return {
          ...product,
          ...matchingItem,
        };
      }

      return product;
    });
  } else {
    data = tableData.value;
  }


  // 根据第二个选项卡过滤
  if (selectedTab2.value === 'in-stock') {
    data = data.filter(item => item.quantity! > 0);
  } else if (selectedTab2.value === 'sold-out') {
    data = data.filter(item => item.quantity! === 0);
  }

  return data;
});

// 根据状态值获取标签文本
const getStatusText = (row: OzonStockVO) => {
  if (row?.isError) {
    return '无法配送'
  }
  if (row?.quantity>0){
    return '销售中';
  }else {
    return '已售罄';
  }

}

// 根据状态值获取标签样式类
const getStatusClass = (row: OzonStockVO) => {
  if (row?.isError) {
    return 'status-error'
  }
  if (row?.quantity>0){
    return 'status-on-sale';
  }else {
    return 'status-sellout';
  }
}

// 格式化价格
const formatPrice = (price: number) => {
  if (price){
    return `${price?.toLocaleString('ru-RU', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} ¥`
  }
}

// 组件挂载时获取初始数据
onMounted(async () => {
  const newTab = route.query.tab;
  await fetchTableData();
  if (newTab === 'all-products') {
    selectedTab1.value = 'all-products';
    await fetchAllProducts();
  } else {
    selectedTab1.value = 'in-warehouse';
  }

})

async function handleNotFound() {
  await router.push('/404');
  ElNotification({
    title: '未找到匹配的仓库数据',
    type: 'error',
  });
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.tabs-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 20px;
  height: 44px;
  gap: 16px;
  margin-top: 16px;
  border-radius: 8px;
}

.search-box {
  margin-left: auto;
  height: 44px;
}

.table-container {
  padding-top: 30px;
}

.photo-cell {
  display: flex;
  align-items: flex-start;
  justify-content: flex-start;
}

.product-image {
  width: 48px;
  height: 48px;
  object-fit: cover;
  border-radius: 4px;
}

.no-image {
  font-size: 12px;
  color: #999;
}

.name-cell {
  display: flex;
  flex-direction: column;
  justify-content: center;
  height: 100%;
}

.main-name {
  font-size: 14px;
  color: #005bff;
  font-weight: 500;
  padding-right: 50px;
}

.sub-catalog {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
}

.status-tag {
  font-weight: bold;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 12px;
  display: inline-flex;
  align-items: center;
}


.status-on-sale {
  background-color: #e8f5e9;
  color: #4caf50;
}

.status-sellout {
  background-color: #fff3e0;
  color: #ff9800;
}

.status-error {
  background-color: #ffebee;
  color: #f44336;
}

.price-cell {
  text-align: right;
  font-size: 14px;
  color: #303133;
}

.quantity-cell{
  width: 100%;
  height: 100%;
  text-align: right;
  vertical-align: top;
}

.quantity-text {
  text-align: right;
  font-size: 14px;
  color: #005bff;
}


.total-quantity-cell {
  text-align: right;
  font-size: 14px;
  color: #303133;
}

</style>
