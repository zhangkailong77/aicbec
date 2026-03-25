<template>
  <div class="warehouse-item-card">
    <div class="header">
      <div class="header-row">
        <h3>{{ warehouse.name }}</h3>
        <OzonThreeDotMenu
          :menuItems="warehouseMoreMenuItems"
          :showBackground="false"
          @action-triggered="handleWarehouseMoreClick"
        />
      </div>

      <p class="address">{{ formatAddress(warehouse.address)}}</p>
      <div class="status" :style="{ padding: '12px 0px' }">
        <ElTag :type="getTagType(warehouse.status)">
          {{ translateStatus(warehouse.status) }}
        </ElTag>
      </div>

      <div class="info" :style="{ fontSize: '14px', fontWeight: 'bold', color: 'rgba(0, 0, 0, 0.72)' }">
        <span>
          <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" class="warehouse-card-additional-info_itemIcon_1KglQ"><path fill="currentColor" d="M8 4a1 1 0 0 1 1 1v2.697l1.832 2.748a1 1 0 0 1-1.664 1.11l-2-3A1 1 0 0 1 7 8V5a1 1 0 0 1 1-1"/><path fill="currentColor" d="M8 2a6 6 0 1 0 0 12A6 6 0 0 0 8 2M0 8a8 8 0 1 1 16 0A8 8 0 0 1 0 8"/></svg>
          {{ warehouse.preparationTime }} 天备货
        </span>
        <span :style="{ paddingLeft: '20px'}">
          <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" class="warehouse-card-additional-info_itemIcon_1KglQ"><path fill="currentColor" fill-rule="evenodd" d="M6 1a1 1 0 0 1 1 1h2a1 1 0 0 1 2 0h2a2 2 0 0 1 2 2v9a2 2 0 0 1-2 2H3a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h2a1 1 0 0 1 1-1M5 4H3v3h10V4h-2a1 1 0 1 1-2 0H7a1 1 0 0 1-2 0m8 5H3v4h10z" clip-rule="evenodd"/></svg>
          全天
        </span>
      </div>
    </div>

    <div v-if="warehouse.status!=='archived'">
      <div class="on-draft-stock" v-if="warehouse.status==='draft'">
        <h1>暂无商品</h1>
        <span>要开始销售，请添加商品。但首先要指定配送方式。</span>
      </div>
      <div v-else class="bordered clicked-card" @click="handleStockClick">
        <div>
          <div class="stock stock-info" v-if="warehouse.ozonProductCount>0">
            <div class="top">
              <span>{{ warehouse.ozonProductCount }}</span>
              <span v-if="warehouse.isError">/{{ warehouse.errorStock }}
              <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" class="warehouse-card-invalid-stocks-info_dangerIcon_meXFM" color="red">
                <path fill="currentColor" d="M8 14.667c4.653 0 7.5 0 7.5-2.5C15.5 9.25 10.917.5 8 .5S.5 9.25.5 12.167c0 2.5 2.847 2.5 7.5 2.5m-.833-10a.833.833 0 1 1 1.666 0V8a.833.833 0 1 1-1.666 0zm1.666 6.666a.833.833 0 1 1-1.666 0 .833.833 0 0 1 1.666 0"/>
              </svg>
            </span>
            </div>

            <span class="bottom">{{ warehouse.isError ? '有现货的商品/有错误的商品' : '有现货的商品' }}</span>
          </div>
          <div v-else class="stock empty-stock">
            <h2 :style="{margin:'0'}">暂无商品</h2>
            <p :style="{margin:'0'}">请单击此处以将商品添加到该仓库</p>
          </div>
        </div>
      </div>

      <div>
        <div v-if="filteredDeliveryMethods.length === 0" class="no-methods-card" @click="handleAddMethod">
          <p :style="{color:'rgb(62,103,255)'}">添加配送方式</p>
          <p>这是开始从此仓库销售所必需的</p>
        </div>

        <div class="delivery-methods" v-else>
          <div class="delivery-methods-header">
            <h5 :style="{ margin: '0'}">该仓库的配送方式</h5>
            <span class="add-method-button" @click="handleAddMethod">添加</span>
          </div>
          <ul>
            <li
              v-for="(method, index) in filteredDeliveryMethods"
              :key="index"
              class="bordered clicked-card"
              :class="{
                'archived-status': method.status === 'archived',
              }"
              :style="method.status === 'archived' ? { backgroundColor: 'rgba(230,233,240,0.51)' } : {}"
              @click="method.status !== 'archived' ? handleDeliveryMethodClick(method) : null"
            >
              <div class="status">
                <ElTag :type="getTagType(method.status)">
                  {{ translateStatus(method.status) }}
                </ElTag>
              </div>
              <div class="method-info-container">
                <span class="method-name">{{ method.name }}</span>
                <span class="method-order" :style="{ fontSize: '14px', fontWeight: 'bold', color: 'rgba(0,0,0,0.47)' }">
                  {{ method.orderCount === 0 || method.orderCount === null  ? '暂无订单' : `已有 ${method.orderCount > 100 ? '99+' : method.orderCount} 个订单` }}
                  <OzonThreeDotMenu
                    v-if="method.status !== 'archived'"
                    :menuItems="methodMoreMenuItems"
                    :showBackground="false"
                    @action-triggered="(action) => handleMethodMoreClick(method, action)"
                  />
                </span>

              </div>

            </li>
          </ul>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { defineProps, ref, computed } from 'vue';
import { ElTag } from 'element-plus';
import { OzonThreeDotMenu } from '@/views/Ozon/components'
import {OzonAddressVO} from "@/api/ozon/warehouse";
import router from "@/router";
import * as OzonApi from '@/api/ozon/warehouse'
import {ElNotification} from "element-plus";
import { ElMessageBox } from 'element-plus';

defineOptions({ name: "OzonWarehouseItem" });

const isShowArchivedMethods = ref(false);

const props = defineProps({
  warehouse: {
    type: Object,
    required: true
  }
});

const formatAddress = (address: OzonAddressVO): string => {
  const addressParts = [];

  if (address.zipcode) addressParts.push(address.zipcode);
  if (address.country) addressParts.push(address.country);
  if (address.city) addressParts.push(address.city);
  if (address.street) addressParts.push(address.street);
  if (address.building) addressParts.push(address.building);
  if (address.floor) addressParts.push(address.floor);

  return addressParts.join(', ');
};


// 添加中文映射
const translateStatus = (status: string) => {
  const methodStatusMap = {
    active: "活跃",
    draft: "草稿",
    archived: "已归档",
  };
  return methodStatusMap[status] || "未知状态";
};

// 获取不同状态的 Tag 颜色
const getTagType = (status: string) => {
  const statusTypeMap = {
    active: "success",
    draft: "warning",
    archived: "info",
  };
  return statusTypeMap[status] || "default";
};

// 处理添加方法的路由跳转
function handleAddMethod() {
  router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/method/create`);
}

// 处理库存点击的路由跳转
function handleStockClick() {
  router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/stocks`);
}

function handleDeliveryMethodClick(method: any) {
  const query: any = {};
  query.warehouseId = props.warehouse.id;
  query.serviceId = method.deliveryServiceId;
  query.deliveryMethodId = method.id;
  const queryString = new URLSearchParams(query).toString();
  router.push(`/ozonLogistics/orders?${queryString}`);
}

// 定义所有的操作类型，action 名称与 label 相匹配
type WarehouseAction = 'editWarehouse' | 'editInventory' | 'addMethod' | 'showArchivedMethods' | 'archiveWarehouse' | 'activeWarehouse' | 'deleteWarehouse';
type MethodAction = 'goToOrder' | 'editMethod' | 'archiveMethod';

// 仓库菜单项
const warehouseMoreMenuItems = computed(() => {
  if (props.warehouse.status === 'archived') {
    return [
      { label: '从归档中恢复', action: 'activeWarehouse' as WarehouseAction }
    ];
  } else if (props.warehouse.status === 'draft') {
    return [
      { label: '编辑仓库', action: 'editWarehouse' as WarehouseAction },
      { label: '添加方式', action: 'addMethod' as WarehouseAction },
      { label: '删除仓库', action: 'deleteWarehouse' as WarehouseAction }
    ];
  } else {
    return [
      { label: '编辑仓库', action: 'editWarehouse' as WarehouseAction },
      { label: '库存管理', action: 'editInventory' as WarehouseAction },
      { label: '添加方式', action: 'addMethod' as WarehouseAction },
      {
        label: isShowArchivedMethods.value ? '隐藏已归档的方式' : '显示已归档的方式',
        action: 'showArchivedMethods' as WarehouseAction
      },
      { label: '归档', action: 'archiveWarehouse' as WarehouseAction }
    ];
  }
});



// 方法菜单项
const methodMoreMenuItems = [
  { label: '转到该方式的订单', action: 'goToOrder' as MethodAction },
  { label: '编辑方式', action: 'editMethod' as MethodAction },
  { label: '将方式移至归档', action: 'archiveMethod' as MethodAction },
];

// 仓库菜单项点击事件处理
const handleWarehouseMoreClick = async (action: WarehouseAction) => {
  switch (action) {
    case 'editWarehouse':
      await router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/edit`);
      break;
    case 'editInventory':
      await router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/stocks`);
      break;
    case 'addMethod':
      await router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/method/create`);
      break;
    case 'showArchivedMethods':
      isShowArchivedMethods.value = !isShowArchivedMethods.value;
      break;
    case 'archiveWarehouse':
      try {
        await ElMessageBox.confirm(
          '有活跃的配送方式，我们会把它们与仓库一起归档，并不再提供给买家。' +
          '有库存，我们将重置仓库库存。',
          '要将仓库归档吗？',
          {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
          }
        );
        await OzonApi.archiveWarehouse(props.warehouse.id);
        window.location.reload();
        ElNotification({
          title: '成功',
          message: '仓库已归档。',
          type: 'success',
        });
      } catch (error) {
        if (error !== 'cancel') {
          console.error(error.message);
          ElNotification({
            title: error.message || '仓库归档失败，请稍后重试。',
            type: 'error',
          });
        }
      }
      break;
    case 'activeWarehouse':
      try {
        await ElMessageBox.confirm('恢复仓库后，您需要上传库存并创建新的配送方式来激活仓库。', '要恢复仓库吗？', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
        });
        await OzonApi.activeWarehouse(props.warehouse.id);
        window.location.reload();
        ElNotification({
          title: '成功',
          message: '仓库已启用。',
          type: 'success',
        });
      } catch (error) {
        if (error !== 'cancel') {
          console.error(error.message);
          ElNotification({
            title: error.message || '启用仓库失败，请稍后重试。',
            type: 'error',
          });
        }
      }
      break;
    case 'deleteWarehouse':
      try {
        await ElMessageBox.confirm('删除仓库后，您将无法恢复它。', '要删除仓库吗？', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
        });
        await OzonApi.deleteWarehouse(props.warehouse.id);
        window.location.reload();
        ElNotification({
          title: '成功',
          message: '仓库已删除。',
          type: 'success',
        });
      } catch (error) {
        if (error !== 'cancel') {
          console.error(error.message);
          ElNotification({
            title: error.message || '删除仓库失败，请稍后重试。',
            type: 'error',
          });
        }
      }
      break;
    default:
      console.log('未定义的仓库操作');
  }
};


// 方法菜单项点击事件处理
const handleMethodMoreClick = async (method, action: MethodAction) => {
  switch (action) {
    case 'goToOrder':
      const query: any = {};
      query.warehouseId = props.warehouse.id;
      query.serviceId = method.deliveryServiceId;
      query.deliveryMethodId = method.id;
      const queryString = new URLSearchParams(query).toString();
      await router.push(`/ozonLogistics/orders?${queryString}`);
      break;
    case 'editMethod':
      await router.push(`/ozonLogistics/warehouse/${props.warehouse.id}/method/${method.id}/edit`);
      break;
    case 'archiveMethod':
      try {
        await ElMessageBox.confirm('您将不会收到这种配送方式的订单。您将无法从归档中将方式恢复——只能重新创建。', '将方式归档吗？', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
        });
        await OzonApi.archiveDeliveryMethod(method.id);
        window.location.reload();
        ElNotification({
          title: '成功',
          message: '配送方式已归档。',
          type: 'success',
        });
      } catch (error) {
        if (error !== 'cancel') {
          console.error(error.message);
          ElNotification({
            title: error.message || '配送方式归档失败，请稍后重试。',
            type: 'error',
          });
        }
      }
      break;
    default:
      console.log('未定义的方法操作');
  }
};



// 计算属性：根据 isShowArchivedMethods 的值过滤配送方式
const filteredDeliveryMethods = computed(() => {
  if (isShowArchivedMethods.value) {
    return props.warehouse.deliveryMethods || [];
  } else {
    return props.warehouse.deliveryMethods?.filter(method => method.status !== 'archived') || [];
  }
});
</script>

<style scoped>
.warehouse-item-card {
  padding: 0 16px;
  border: 1px solid rgba(156, 191, 191, 0.35);
  border-radius: 8px;
  background-color: #ffffff;
  box-shadow: 0 2px 8px rgba(232, 232, 232, 0.64);
  transition: all 0.3s ease;
  min-height: 100%;
}

.header {
  display: flex;
  flex-direction: column;
  margin-bottom: 16px;
}

.header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 10px;
}

.header-row h3 {
  margin: 3px;
  padding-top: 10px;
  font-size: 18px;
  font-weight: bold;
  text-align: left;
}

.address {
  margin: 4px 0;
  font-size: 14px;
  color: #555;
}

.info .el-icon {
  font-size: 18px;
  vertical-align: middle;
}

.info {
  display: flex;
  align-items: center;
  font-size: 14px;
  font-weight: bold;
  color: rgba(0, 0, 0, 0.72);
}

.info span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.on-draft-stock {
  background-color: #f5f7fa;
  color: rgb(169, 169, 169);
  height: 80px;
  justify-content: center;
  align-content: center;
  text-align: center;
}

.on-draft-stock h1 {
  font-size: 24px;
  margin: 5px;
  font-weight: bold;
  color: rgba(169, 169, 169, 0.8);
}

.on-draft-stock span {
  font-size: 14px;
  color: rgba(67, 62, 62, 0.6);
}

.stock {
  text-align: left;
  display: flex;
  justify-content: center;
  flex-direction: column;
  height: 80px;
}

.stock-info{
  padding-left: 20px;
}

.stock-info bottom {
  font-size: 14px;
  color: #555;
}

.top span {
  font-size: 28px;
  font-weight: bold;
}

.top span:nth-child(2) {
  font-size: 21px;
  font-weight: bold;
  color: #878787;
}

.no-methods-card {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 20px;
  margin: 20px 0;
  border: 2px dashed #0066ff;
  border-radius: 6px;
  background-color: transparent;
  cursor: pointer;
  transition: all 0.3s ease;
  text-align: center;
}

.no-methods-card:hover {
  background-color: rgba(0, 123, 255, 0.1);
}

.no-methods-card p {
  margin: 0;
  font-size: 14px;
  color: #555;
}

.no-methods-card p:first-child {
  font-weight: bold;
}


.delivery-methods-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 20px;
}

.add-method-button {
  font-size: 14px;
  color: #007BFF;
  cursor: pointer;
  font-weight: bold;
}


.delivery-methods {
  margin-bottom: 16px;
  text-align: center;
  align-items: center;
}

.delivery-methods ul {
  list-style-type: none;
  padding: 0;
}

.delivery-methods li {
  padding: 5px;
  font-size: 14px;
  display: flex;
  align-items: center;
  margin-bottom: 5px;
}


.delivery-methods li.archived-status {
  cursor: not-allowed;
}

.bordered {
  border: 1px solid #ccc;
}

.clicked-card {
  cursor: pointer;
  transition: all 0.3s ease;
}

.clicked-card:hover {
  background-color: #e6e9f0;
}

.delivery-methods .clicked-card{
  height: 40px;
}

.method-info-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding-left: 10px;
}

.method-name {
  font-weight: bold;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  max-width: 330px;
}

.empty-stock{
  color:white;
  background: #0a62f3;
  height: 80px;
  padding-left: 20px;
}

.empty-stock:hover{
  background: #1a4387;
}

</style>
