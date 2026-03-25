<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 16:11:28
 * @FilePath: tableMainView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header" v-if="!readOnly && wayonly">
      <div class="title-item">
        <span>批次设置</span>
        <p>已选择<span class="num">0</span>个商品</p>
      </div>
     
      <div class="action-btn">
      
        <el-button v-for="item in btnList" :disabled="multipleSelection.length <= 0" :key="item.type" @click="handlerAction(item)">{{
          item.text
        }}</el-button>
      </div>
    </header>
    <el-table
      :data="tableDataCom"
      class="table-father"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" v-if="!readOnly&& wayonly" />
      <el-table-column label="商品" prop="goodName" show-overflow-tooltip>
        <template #default="{ row }">
          <div class="goods-info">
            <imgPrivew :url="row.color" v-if="row.color"/>

            <div class="title">{{ row.goodName }}</div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="目前价格" prop="price" width="180" >
        <template #default="{row}">
        RM{{row.price}}
        </template>
      </el-table-column>
   
      <el-table-column label="库存" prop="amount" width="80">
        <template #header="{ column }">
          <div style="display: flex; align-items: center">
            <span> {{ column.label }}</span>
            <el-tooltip class="box-item" effect="light" placement="top">
              <template #content>
                <div style="max-width: 250px">可用库存。</div>
              </template>
              <span style="padding-top: 5px; padding-left: 5px">
                <el-icon size="14px" color="#909399">
                  <QuestionFilled />
                </el-icon>
              </span>
            </el-tooltip>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="物流方式" prop="cunxiao" show-overflow-tooltip >
        <template #default>
          Doorstep Delivery,Doorstep Delivery (Sea Shipping),Self Collection Point (SPX Express),Instant Delivery by ShopeeFood

        </template>
        </el-table-column>
      <el-table-column prop="shippingDays" label="出货天数" width="120" />
      <el-table-column prop="flag" label="状态" width="100" >
        <template #default="scope">
          <el-switch v-model="scope.row.flag" v-if="!readOnly&& wayonly" :active-value="0" :inactive-value="1" />
          <span v-else>{{scope.row.flag == 0 && '已开启' || '已关闭'}}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="80" v-if="!readOnly&& wayonly">
        <template #default="scope">
          <el-button :icon="Delete" circle  @click="handlerDelete(scope)" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { Delete,QuestionFilled } from '@element-plus/icons-vue'
import imgPrivew from '../../components/imgPrivew.vue';
const emit = defineEmits(['update:data','update:value','delete'])
const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  value:{
    type:Object,
    default: () => {}
  },
  readOnly:{
    type:Boolean,
    default:false
  },
  wayonly:{
    type:Boolean,
    default:false
  },
})
const btnList = [
  {
    type: 'close',
    text: '关闭',
    disabled: true
  },
  {
    type: 'open',
    text: '开启',
    disabled: true
  },
  {
    type: 'delete',
    text: '删除',
    disabled: true
  },
 
]
const multipleSelection = ref([])
const tableDataCom = computed({
  set: (val) => { emit('update:data', val) },
  get: () => {
    return props.data.flat();
  }
});

const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
const handlerDelete =(record) => {
  emit('delete',{type:'main',record})
}
const handlerAction= (record) => {
  if(record.type == 'delete'){
    // 批量删除
    handlerDelete(multipleSelection.value)
  }
}
onMounted(async () => {
  console.log(tableDataCom)
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.table-view {
  width: 100%;

  .table-father {
    .goods-info {
      display: flex;

      .img {
        width: 32px;
        height: 32px;

        img {
          width: 100%;
          height: 100%;
        }
      }
    }

    .title {
      display: inline-block;
      width: 100%;
      padding-left: 8px;
      overflow: hidden;
      font-size: 14px;
      font-weight: 500;
      line-height: 24px;
      text-overflow: ellipsis;
      white-space: nowrap;
      cursor: pointer;
    }

   

   

    :deep(.el-table__body-wrapper) {
      border: 1px solid #e5e5e5;
    }
  }

  .table-child {
    :deep(.el-table__header) {
      display: none;
    }

   

    :deep(.el-table__body-wrapper) {
      border: none;
    }

    :deep(td.el-table__cell) {
      border: none;
    }
  }

  .input-sunf {
    display: inline-block;
    width: 1px;
    height: calc(100% - 14px);
    margin-left: 8px;
    vertical-align: middle;
    background: #eee;
  }

  .table-header {
    display: flex;
    padding: 16px;
    margin: 16px auto;
    background: #f6f6f6;
    border: 1px solid #e5e5e5;
    border-radius: 4px;
    justify-content: space-between;

    .title-item {
      display: flex;
      flex-direction: column;
      justify-content: space-around;

      > span {
        margin-bottom: 8px;
        font-size: 16px;
        font-weight: 500;
        line-height: 18px;
        color: rgb(0 0 0 / 85%);
      }
    }

    > .title-item {
      &:nth-of-type(1) {
        justify-content: center;

        > p {
          margin-top: 6px;
          font-size: 14px;
          line-height: 16px;
          color: #999;

          .num {
            font-style: normal;
            font-weight: 500;
            color: #333;
          }
        }
      }
    }

 

    .action-btn {
      display: flex;
      align-items: center;
    }
  }
}
</style>
