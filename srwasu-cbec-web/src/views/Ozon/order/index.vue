<template>
  <div class="order-wrap">
    <div class="filters-wrap">
      <div class="container">
        <div class="header">
          <div>
            <h2 class="page-title">来自我的仓库的订单</h2>
          </div>
        </div>



        <ElSkeleton v-if="isLoading" :rows="2" animated />

        <div v-else>
          <div class="tab-container">
            <OzonUnderlineTabsBar
              :tabs="statusTabs"
              v-model:selectedTab="selectedStatusTab"
              @update:selected-tab="handleChangeStatusTab"
              :useDropdown="false"
            />
          </div>

          <div class="filters-container">
            <OzonDropdownButton
              :label="'仓库'"
              :options="orderFilterOptionsData.warehouse"
              v-model="filterWarehouse"
              display-field="name"
              handle-change="handleChangeWarehouse"
              :style="{ height: '34px' }"
              class="ozon-dropdown-button"
            />
            <OzonDropdownButton
              :label="'服务'"
              :options="orderFilterOptionsData.service"
              v-model="filterService"
              display-field="name"
              external-match-field="name"
              :handle-change="handleChangeService"
              :style="{ height: '34px' }"
              class="ozon-dropdown-button"
            />
            <OzonDropdownButton
              :label="'方式'"
              :options="orderFilterOptionsData.deliveryMethod"
              v-model="filterDeliveryMethod"
              display-field="name"
              :handle-change="handleChangeDeliveryMethod"
              :style="{ height: '34px' }"
              minCardWidth="400px" class="ozon-dropdown-button"
            />
            <DateFilterTabs
              :style="{ height: '34px' }"
              class="date-filter-tabs"
              v-model="selectedDateTab"
              v-model:startDate="externalStartDate"
              v-model:endDate="externalEndDate"
              @update:model-value="handleChangeDate"
            />
            <button
              class="reset-button"
              @click="resetFilters"
              :style="{ height: '34px' }"
              v-if="activeFiltersCount > 0"
            >
              {{ activeFiltersCount == 0 ? null : `重置全部(${activeFiltersCount})个` }}
            </button>
          </div>
        </div>
      </div>
    </div>

    <el-skeleton v-if="isLoading" :rows="15" animated />


    <div v-else class="table-wrap">
      <div class="table-container">
        <OzonTable :fixed-headers="fixedHeaders" :rows="filterData" :showCellBorders="false" :showRowDividers="true"
          :row-height="82" :enable-action="true">
          <template #header-action-menu-shipmentId>
            <div :style="{ padding: '5px' }">
              <OzonSearch placeholder="请输入完整的号码" :style="{ width: '300px', height: '40px' }"
                :search="handleSearchShipmentId" v-model="filterShipmentId" />
            </div>
          </template>

          <template #header-action-menu-catalogNumber>
            <div :style="{ padding: '5px' }">
              <OzonTabsBar :tabs="attributeTabs" v-model:selectedTab="selectedAttributeTab"
                @update:selected-tab="handleChangeAttributeTab" :useDropdown="false" />
              <div v-if="selectedAttributeTab === 'CatalogNumber'">
                <OzonSearch placeholder="请输入完整的货号" :style="{ width: '550px', height: '40px' }"
                  :search="handleSearchCatalogNumber" v-model="filterCatalogNumber" />
              </div>
              <div v-else>
                <OzonSearch placeholder="请输入商品的全名" :style="{ width: '550px', height: '40px' }"
                  :search="handleSearchProductName" v-model="filterProductName" />
              </div>
            </div>
          </template>

          <template #empty-tip>
            <div>
              <NoDataCard :image="emptyImage" title="没有新订单" :button-text="activeFiltersCount == 0 ? null : `重置所有(${activeFiltersCount})个筛选器`
                " image-width="220px" image-height="220px" :style="{
                  height: 'auto',
                  backgroundColor: 'transparent',
                  fontSize: '22px',
                  paddingTop: '50px'
                }" @button-click="resetFilters" />
            </div>
          </template>

          <template #cell-shipmentId="{ row }">
            <div :style="{ color: '#3e67ff' }">{{ row.shipmentId }}</div>
          </template>

          <template #cell-status="{ row }">
            <div class="status-tag" :class="getStatusClass(row.status)">
              {{ getStatusText(row.status) }}
            </div>
          </template>

          <template #cell-catalogNumber="{ row }">
            <div class="p-b-10">
              <span :style="{ color: '#3e67ff', fontSize: '14px' }">{{ row.catalogNumber }}</span>
              <span>,{{ row.quantity }}件</span>
            </div>
            <div :style="{ color: '#777676', fontSize: '12px' }">
              {{ row.productName }}
            </div>
          </template>

          <template #cell-price="{ row }">
            <div>
              {{ formatPrice(row.price) }}
            </div>
          </template>

          <template #cell-shippingTime="{ row }">
            <div>
              {{ formatShippingTime(row.receivedDate) }}
            </div>
          </template>

          <template #cell-receivedDate="{ row }">
            <div>
              {{ formatReceivedDate(row.receivedDate) }}
            </div>
          </template>

          <template #cell-traceNumber="{ row }">
            <div :style="{ color: '#002aff', fontWeight: 'bold' }">
              {{ row.traceNumber }}
            </div>
          </template>

          <template #cell-warehouseName="{ row }">
            <div>
              {{ row.warehouseName }}
            </div>
          </template>

          <template #actions="{ row }">
            <div class="action-button-container">
              <button v-if="row.status === 'waiting_for_stock'" @click="handleStockUp(row)" class="button-white"
                :style="{ padding: '10px' }">
                备货
              </button>
            </div>
          </template>
        </OzonTable>
      </div>
    </div>

  </div>

  <TraceNumberModal
    :visible="isModalVisible"
    @confirm="handleTraceNumberConfirm"
    @cancel="handleTraceNumberCancel"
    :selected-order="selectedOrder"
  />
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { OzonDropdownButton, OzonSearch, OzonTable, OzonTabsBar } from '@/views/Ozon/components'
import DateFilterTabs from '@/views/Ozon/order/components/DateFilterTabs.vue'
import * as OzonApi from '@/api/ozon/warehouse'
import OzonUnderlineTabsBar from '@/views/Ozon/order/components/OzonUnderlineTabsBar.vue'
import emptyImage from '@/assets/imgs/ozon/empty-box-bc.png'
import { NoDataCard } from '@/views/Ozon/warehouse/components'
import TraceNumberModal from "@/views/Ozon/order/components/TraceNumberModal.vue";
import { ElNotification } from 'element-plus'
import UploadOrderDrawer from "@/views/Ozon/order/components/UploadOrderDrawer.vue";
import { OzonOrderVO } from "@/api/ozon/warehouse";


const router = useRouter()
const route = useRoute()

const fixedHeaders = [
  {
    key: 'shipmentId',
    main: '订单编号',
    minWidth: 200,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    },
    action: 'search',
    hideable: false,
    handleCloseHeaderDropdown: (header) => {
      handleSearchShipmentId()
      header.isApplyHeaderAction = !!filterShipmentId.value
    }
  },
  {
    key: 'status',
    main: '状态',
    minWidth: 150,
    style: {
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0',
      fontSize: '15px'
    },
    hideable: false
  },
  {
    key: 'shippingTime',
    subKey: 'recommend',
    main: '发运时间',
    sub: '推荐',
    minWidth: 130,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'catalogNumber',
    subKey: 'name',
    main: '货号、数量',
    sub: '名称',
    minWidth: 280,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    },
    action: 'search',
    hideable: false,
    handleCloseHeaderDropdown: (header) => {
      if (selectedAttributeTab.value === 'CatalogNumber') {
        handleSearchCatalogNumber()
        header.isApplyHeaderAction = !!filterCatalogNumber.value
      } else {
        handleSearchProductName()
        header.isApplyHeaderAction = !!filterProductName.value
      }
    }
  },
  {
    key: 'price',
    main: '价格',
    minWidth: 140,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'right',
      padding: '0'
    }
  },
  {
    key: 'traceNumber',
    main: '追踪号码',
    minWidth: 140,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'warehouseName',
    main: '仓库',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'right',
      padding: '0'
    }
  },
  {
    key: 'deliveryServiceProvider',
    subKey: 'deliveryMethodName',
    main: '配送服务',
    sub: '方式',
    minWidth: 210,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'receivedDate',
    main: '已接收',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    },
    hideable: false
  },
  {
    key: 'isDuringDelivery',
    main: '配送期间',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'transferredDate',
    main: '已转移配送',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'signedDate',
    main: '已签收',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'cancelDate',
    main: '取消日期',
    minWidth: 160,
    style: {
      fontSize: '15px',
      fontSize: '14px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'cancelReason',
    main: '取消原因',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  },
  {
    key: 'cancelFaultParty',
    main: '取消过失方',
    minWidth: 160,
    style: {
      fontSize: '15px',
      verticalAlign: 'top',
      textAlign: 'left',
      padding: '0'
    }
  }
]

// 表格数据
const tableData = ref<OzonOrderVO[]>([])

const filterData = ref<OzonOrderVO[]>([])

const activeFiltersCount = ref(0)

// 过滤条件：货件编号
const filterShipmentId = ref()
// 过滤条件：货号
const filterCatalogNumber = ref()
// 过滤条件：商品名称
const filterProductName = ref()
// 过滤条件：仓库
const filterWarehouse = ref()
// 过滤条件：服务
const filterService = ref()
// 过滤条件：方式
const filterDeliveryMethod = ref()
// 过滤条件：日期
const selectedDateTab = ref('allDays')
const externalStartDate = ref<Date | null>(null)
const externalEndDate = ref<Date | null>(null)
// 过滤条件：状态
const selectedStatusTab = ref('waiting_for_stock')
const statusTabs = ref([
  { label: '等待备货', value: 'waiting_for_stock', showCount: true, count: 0 },
  { label: '等待发运', value: 'waiting_for_shipment', showCount: true, count: 0 },
  { label: '运输中', value: 'in_transit', showCount: true, count: 0 },
  { label: '有争议的', value: 'disputed', showCount: true, count: 0 },
  { label: '已签收', value: 'delivered' },
  { label: '已取消', value: 'cancelled' },
  { label: '所有', value: 'all' }
])
// 过滤条件：状态
const selectedAttributeTab = ref('CatalogNumber')
const attributeTabs = ref([
  { label: '按货号搜索', value: 'CatalogNumber' },
  { label: '按名称搜索', value: 'ProductName' }
])

// 更新路由参数
const updateRoute = () => {
  const query: any = {}

  if (filterWarehouse.value) query.warehouseId = filterWarehouse.value.id
  if (filterService.value) query.serviceId = filterService.value.id
  if (filterDeliveryMethod.value) query.deliveryMethodId = filterDeliveryMethod.value.id
  if (selectedDateTab.value !== 'allDays') query.dateTab = selectedDateTab.value
  if (externalStartDate.value) query.startDate = externalStartDate.value.toISOString()
  if (externalEndDate.value) query.endDate = externalEndDate.value.toISOString()
  if (selectedStatusTab.value) query.statusTab = selectedStatusTab.value
  if (filterCatalogNumber.value) query.catalogNumber = filterCatalogNumber.value
  if (filterProductName.value) query.productName = filterProductName.value
  if (filterShipmentId.value) query.shipmentId = filterShipmentId.value

  router.push({ query })
}

// 从路由参数初始化过滤条件
const initializeFiltersFromRoute = async () => {
  isLoading.value = true;

  await fetchOrderFilterOptionsData();

  const { query } = route;

  if (query.warehouseId) {
    const warehouseId = Number(query.warehouseId);
    if (!isNaN(warehouseId)) {
      const warehouse = orderFilterOptionsData.value.warehouse?.find(
        (item) => item.id === warehouseId
      );
      filterWarehouse.value = warehouse || null;
    }
  }

  if (query.serviceId) {
    const serviceId = Number(query.serviceId);
    if (!isNaN(serviceId)) {
      const service = orderFilterOptionsData.value.service?.find(
        (item) => item.id === serviceId
      );
      filterService.value = service || null;
    }
  }

  if (query.deliveryMethodId) {
    const deliveryMethodId = Number(query.deliveryMethodId);
    if (!isNaN(deliveryMethodId)) {
      const deliveryMethod = orderFilterOptionsData.value.deliveryMethod?.find(
        (item) => item.id === deliveryMethodId
      );
      filterDeliveryMethod.value = deliveryMethod || null;
    }
  }


  if (query.statusTab) {
    const validStatusTabs = ['waiting_for_stock', 'waiting_for_shipment', 'in_transit', 'disputed', 'delivered', 'cancelled', 'all'];
    selectedStatusTab.value = validStatusTabs.includes(query.statusTab as string) ? query.statusTab as string : 'waiting_for_stock';
  }

  if (query.dateTab) {

    const startDate = new Date(query.startDate as string);
    const endDate = new Date(query.endDate as string);

    if ((isNaN(startDate) || isNaN(endDate)) && query.dateTab == 'customDate') {
      selectedDateTab.value = 'allDays';
    } else {
      const validDateTabs = ['allDays', 'today', 'tomorrow', 'customDate'];
      selectedDateTab.value = validDateTabs.includes(query.dateTab as string) ? query.dateTab as string : 'allDays';
    }

    if (selectedDateTab.value == 'today') {
      const today = new Date();
      externalStartDate.value = today;
      externalEndDate.value = today;
    }
    if (selectedDateTab.value == 'tomorrow') {
      const tomorrow = new Date();
      tomorrow.setDate(tomorrow.getDate() + 1);
      externalStartDate.value = tomorrow;
      externalEndDate.value = tomorrow;
    }
    if (selectedDateTab.value == 'customDate') {
      externalStartDate.value = startDate;
      externalEndDate.value = endDate;
    }

  }

  if (query.catalogNumber) {
    filterCatalogNumber.value = query.catalogNumber as string
    selectedAttributeTab.value = 'CatalogNumber'
    const catalogNumberHeader = fixedHeaders.find(header => header.key === 'catalogNumber');
    if (catalogNumberHeader) {
      catalogNumberHeader.isApplyHeaderAction = true;
    }
  }
  if (query.productName) {
    filterProductName.value = query.productName as string
    selectedAttributeTab.value = 'ProductName'
    const catalogNumberHeader = fixedHeaders.find(header => header.key === 'catalogNumber');
    if (catalogNumberHeader) {
      catalogNumberHeader.isApplyHeaderAction = true;
    }
  }
  if (query.shipmentId) {
    filterShipmentId.value = query.shipmentId as string
    const shipmentHeader = fixedHeaders.find(header => header.key === 'shipmentId');
    if (shipmentHeader) {
      shipmentHeader.isApplyHeaderAction = true;
    }
  }
  activeFiltersCount.value = countActiveFilters()

  await fetchTableData();

  isLoading.value = false;

}

// 下拉框选择事件
const handleChangeWarehouse = (option) => {
  updateRoute()
}

const handleChangeService = (option) => {
  updateRoute()
}

const handleChangeDeliveryMethod = (option) => {
  updateRoute()
}

// 日期选择事件
const handleChangeDate = () => {
  updateRoute()
}

// 状态标签切换事件
const handleChangeStatusTab = () => {
  updateRoute()
}

// 属性标签切换事件
const handleChangeAttributeTab = () => {
  filterCatalogNumber.value = ''
  filterProductName.value = ''
}

// 货件编号搜索事件
const handleSearchShipmentId = () => {
  const { query } = route;
  if (query?.shipmentId) {
    updateRoute();
  } else if (query.shipmentId !== filterShipmentId.value) {
    updateRoute();
  }
};

// 货号或商品名称搜索事件
const handleSearchCatalogNumber = () => {
  const { query } = route;
  if (query?.catalogNumber) {
    updateRoute();
  } else if (query.catalogNumber !== filterCatalogNumber.value) {
    updateRoute();
  }
};

// 商品名称搜索事件
const handleSearchProductName = () => {
  const { query } = route;
  if (query?.productName) {
    updateRoute();
  } else if (query.productName !== filterProductName.value) {
    updateRoute();
  }
};

const countActiveFilters = () => {
  let activeFilters = 0

  // 检查每个过滤器的值是否不为 null 或 空字符串
  if (filterWarehouse.value) activeFilters++
  if (filterService.value) activeFilters++
  if (filterDeliveryMethod.value) activeFilters++
  if (selectedDateTab.value !== 'allDays') activeFilters++
  if (filterShipmentId.value) activeFilters++
  if (filterCatalogNumber.value) activeFilters++
  if (filterProductName.value) activeFilters++
  return activeFilters
}

// 重置所有过滤条件
const resetFilters = () => {
  filterWarehouse.value = null
  filterService.value = null
  filterDeliveryMethod.value = null
  selectedDateTab.value = 'allDays'
  externalStartDate.value = null
  externalEndDate.value = null
  selectedAttributeTab.value = 'CatalogNumber'
  filterShipmentId.value = ''
  filterCatalogNumber.value = ''
  filterProductName.value = ''
  activeFiltersCount.value = 0

  fixedHeaders.forEach((header) => {
    header.isApplyHeaderAction = false
  })

  const query: any = {}
  if (selectedStatusTab.value) query.statusTab = selectedStatusTab.value

  router.push({ query })
}

// 过滤表格数据
const filterTableData = () => {
  statusTabs.value.forEach(tab => {
    tab.count = 0;
  });

  filterData.value = tableData.value.filter((order) => {

    const statusTab = statusTabs.value.find(tab => tab.value === order.status);
    if (statusTab) {
      statusTab.count += 1;
    }

    // 过滤条件：状态
    if (selectedStatusTab.value !== 'all' && order.status !== selectedStatusTab.value) {
      return false
    }

    // 过滤条件：仓库
    if (filterWarehouse.value && order.warehouseName !== filterWarehouse.value.name) {
      return false
    }

    // 过滤条件：服务
    if (filterService.value && order.deliveryServiceProvider !== filterService.value.name) {
      return false
    }

    // 过滤条件：配送方式
    if (filterDeliveryMethod.value && order.deliveryMethodName !== filterDeliveryMethod.value.name) {
      return false
    }

    // 过滤条件：日期范围
    if (externalStartDate.value && externalEndDate.value && selectedDateTab.value !== 'allDays') {
      // 将 receivedDate 转换为不包含时间的日期
      const orderDate = new Date(order.receivedDate)
      const startDate = new Date(externalStartDate.value)
      const endDate = new Date(externalEndDate.value)

      // 将时间部分清零，确保只比较日期
      startDate.setHours(0, 0, 0, 0)
      endDate.setHours(23, 59, 59, 999)
      orderDate.setHours(0, 0, 0, 0)

      // 比较日期
      if (orderDate < startDate || orderDate > endDate) {
        return false
      }
    }


    // 过滤条件：货件编号
    if (filterShipmentId.value && !order.shipmentId.includes(filterShipmentId.value)) {
      return false
    }

    // 过滤条件：货号或商品名称
    if (selectedAttributeTab.value === 'CatalogNumber' && filterCatalogNumber.value) {
      if (!order.catalogNumber.includes(filterCatalogNumber.value)) {
        return false
      }
    } else if (selectedAttributeTab.value === 'ProductName' && filterProductName.value) {
      if (!order.productName.includes(filterProductName.value)) {
        return false
      }
    }
    return true
  })
}

// 获取所有订单数据
const fetchTableData = async () => {
  try {
    tableData.value = await OzonApi.getOrders();
    filterTableData();
  } catch (error) {
    console.error('Failed to fetch table data:', error)
  }
}

const orderFilterOptionsData = ref({
  warehouse: [],
  service: [],
  deliveryMethod: []
})

const fetchOrderFilterOptionsData = async () => {
  try {
    orderFilterOptionsData.value = await OzonApi.getOrderFilterOptions()
  } catch (error) {
    console.error('Failed to fetch table data:', error)
  }
}

const isLoading = ref(true)
// 组件挂载时获取初始数据
onMounted(() => {
  initializeFiltersFromRoute()
})

const getStatusText = (status: string) => {
  switch (status) {
    case 'waiting_for_stock':
      return '等待备货'
    case 'waiting_for_shipment':
      return '等待发运'
    case 'in_transit':
      return '运输中'
    case 'disputed':
      return '有争议的'
    case 'delivered':
      return '已签收'
    case 'cancelled':
      return '已取消'
    case 'all':
      return '所有'
    default:
      return status
  }
}

const getStatusClass = (status: string) => {
  switch (status) {
    case 'waiting_for_stock':
      return 'status-waiting-for-stock'
    case 'waiting_for_shipment':
      return 'status-waiting-for-shipment'
    case 'in_transit':
      return 'status-in-transit'
    case 'disputed':
      return 'status-disputed'
    case 'delivered':
      return 'status-delivered'
    case 'cancelled':
      return 'status-cancelled'
    case 'all':
      return 'status-all'
    default:
      return ''
  }
}

const formatPrice = (price: number) => {
  return `${price.toLocaleString('ru-RU', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} ¥`
}

const formatShippingTime = (date: number): string => {
  const d = new Date(date);
  const day = d.getDate() + 2;
  const month = d.toLocaleString('en', { month: 'short' });
  return `${day} ${month}`;
};

const formatReceivedDate = (date: number): string => {
  const d = new Date(date);
  const day = d.getDate();
  const month = d.toLocaleString('en', { month: 'short' });
  return `${day} ${month}`;
};

const isModalVisible = ref(false)
const selectedOrder = ref<OzonOrderVO | null>(null)

const handleStockUp = (row: OzonOrderVO) => {
  selectedOrder.value = row;
  isModalVisible.value = true;
}

const handleTraceNumberConfirm = async (traceNumber: string) => {
  if (selectedOrder.value) {
    try {
      if (traceNumber) {
        await OzonApi.assignTraceNumber(selectedOrder.value.id, traceNumber);
        selectedOrder.value.traceNumber = traceNumber;
        selectedOrder.value.status = 'waiting_for_shipment';
        isModalVisible.value = false;
        filterTableData();
        ElNotification({
          title: '成功',
          message: '订单状态已切换为：等待发运',
          type: 'success',
        })
      } else {
        ElNotification({
          title: '错误',
          message: '请输入追踪号码！',
          type: 'error',
        })
      }

    } catch (error) {
      console.error('Failed to assign trace number:', error);
    }
  }
}

const handleTraceNumberCancel = () => {
  isModalVisible.value = false;
}


</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.order-wrap {
  height: 84vh;
  width: auto;
  background-color: #ffffff;
}

.tab-container {
  margin: 0 0 10px;
  overflow: auto;
}

.filters-wrap {
  background-color: #ffffff;
  height: auto;
  display: flex;
  justify-content: center;
  width: 100%;
  min-width: 1200px;
}

.filters-wrap .container {
  padding: 16px;
  background-color: #ffffff;
  width: 1200px;
  min-width: 1200px;
}

.table-wrap {
  width: auto;
  min-width: 100%;
  background: white;
}

.filters-container {
  display: flex;
  align-items: center;
  gap: 8px;
  width: 100%;
}

.reset-button,
.date-filter-tabs {
  flex-shrink: 0;
}

.ozon-dropdown-button {
  min-width: 0;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.reset-button {
  cursor: pointer;
  font-weight: bold;
  color: #0a62f3;
  height: 100%;
  border-radius: 8px;
  padding: 0 15px;
  font-size: 15px;
  border: transparent;
  background: transparent;
}

.reset-button:hover {
  background: rgba(193, 191, 191, 0.29);
}

.status-tag {
  font-weight: bold;
  padding: 8px 12px;
  border-radius: 14px;
  font-size: 12px;
  display: inline-flex;
  align-items: center;
}

.status-waiting-for-stock {
  background-color: rgba(248, 230, 161, 0.55);
  color: #81590f;
}

.status-waiting-for-shipment {
  background-color: #e3f2fd;
  color: #2196f3;
}

.status-in-transit {
  background-color: #f3e5f5;
  color: #9c27b0;
}

.status-disputed {
  background-color: #ffebee;
  color: #f44336;
}

.status-delivered {
  background-color: #e8f5e9;
  color: #4caf50;
}

.status-cancelled {
  background-color: #f5f5f5;
  color: #9e9e9e;
}

.status-all {
  background-color: #eceff1;
  color: #607d8b;
}

.action-button-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
}

.container .header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
