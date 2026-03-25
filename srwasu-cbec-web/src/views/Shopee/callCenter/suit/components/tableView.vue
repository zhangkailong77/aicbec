<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 16:18:17
 * @FilePath: tableView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header" v-if="!readonly">
      <div class="title-item">
        <span>批次设置</span>
        <p>已选择<span class="num">{{multipleSelection.length }}</span>个商品</p>
      </div>

      <div class="action-btn">
        <el-button v-for="item in btnList" :disabled="multipleSelection.length <= 0" :key="item.type" @click="handlerAction(item)">{{
          item.text
        }}</el-button>

      </div>
    </header>
    <el-table :data="tableDataCom" class="table-father"  @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55"  v-if="!readonly" />
      <el-table-column label="商品" prop="goodName"  show-overflow-tooltip>
        <template #default="{ row }">
          <div class="item-box">
            <imgPrivew :url="row.color" v-if="row.color"/>

            <div class="right-text">
              <p class="name">{{ row.goodName }}</p>
              <p class="code">编号:{{ row.code }}</p>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="税后价" prop="actualPrice" sortable>
        <template #default="{ row }">
          <el-space direction="vertical">
            <span>RM{{ row.actualPrice }}</span>
            <el-popover placement="bottom" :width="410" trigger="click" @show="row.show = true"  @hide="handlerHide(row)">
              <div class="popover-title">
                <section class="popover-item" style="margin-bottom: 20px;" :key="index" v-for="(item,index) in activeList">
                  <div class="popover-it" style="display: flex;">
                    <dd style="width: 110px; margin-right: 3px; margin-left: 0; color: #999;">促销</dd>
                    <dt style="display: flex;">
                      <b>{{item.name}}</b>
                      <div style="padding-left: 5px;">
                          <span style="display: inline-block;height: 18px;padding: 0 4px;font-weight: 500;color: #5c7;background-color: #eaf9ef;">{{item.status}}</span>
                      </div>
                    </dt>
                  </div>
                  <div class="popover-time" style="display: flex;">
                    <dd style="width: 110px; margin-right: 3px; margin-left: 0;color: #999;">期间</dd>
                    <dt>
                      {{ item.time }}
                    </dt>
                  </div>
                </section>
              </div>
              <template #reference>
                <span class="tag-select">
                  <span>5</span>
                  <span class="tag-txt"> 促销</span>
                  <el-icon color="#ee4d2d">
                    <CaretTop v-if="row?.show" />
                    <CaretBottom v-else />
                    
                  </el-icon>
                </span>
              </template>
            </el-popover>
  
          </el-space>
         
        </template>
      </el-table-column>
      <el-table-column label="库存" width="150" prop="amount">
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
      <el-table-column label="运送资料" width="280" prop="transport" show-overflow-tooltip >
        <template #default>
          Doorstep Delivery,Doorstep Delivery (Sea Shipping),Self Collection Point (SPX Express),Instant Delivery by ShopeeFood
        </template>
      </el-table-column>
      <el-table-column label="开启 / 关闭" prop="flag" width="120" v-if="!readonly">
        <template #default="{ row }">
          <el-switch v-model="row.flag" :active-value="0" :inactive-value="1" />
        </template>
      </el-table-column>
      <el-table-column label="操作" width="80" v-if="!readonly">
        <template #default="scope">
          <el-button :icon="Delete" circle @click="handlerDelete(scope)" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import imgPrivew from '../../components/imgPrivew.vue';
import { Delete, QuestionFilled, CaretBottom, CaretTop } from '@element-plus/icons-vue'
const emit = defineEmits(['update:data','update:value','delete'])

const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  readonly:{
    type:Boolean,
    default:false
  }

  
})
const multipleSelection = ref([])
const btnList = [
  {
    type: 'close',
    text: '批量关闭',
    disabled: true
  },
  {
    type: 'open',
    text: '批量开启',
    disabled: true
  },
  {
    type: 'delete',
    text: '批量删除',
    disabled: true
  },
 
]
const tableDataCom = computed({
  set:(val) => {emit("update:data",val)},
  get:() => props.data
})

const activeList = [
      {
        name: '活动',
        status: '进行中的活动',
        time: '2024-03-25 00:00 - 2024-03-27 23:59'
      },
      {
        name: '我的折扣活动',
        status: '进行中的活动',
        time: '2024-03-25 00:00 - 2024-03-27 23:59'
      },
      {
        name: '我的折扣活动',
        status: '进行中的活动',
        time: '2024-03-25 00:00 - 2024-03-27 23:59'
      }
    ]

const handlerHide =  (row) => {
  if(row?.show) delete row.show
  
}
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
const handlerDelete =(record) => {
  emit('delete',record)
}
const handlerAction= (record) => {
  if(record.type == 'delete'){
    // 批量删除
    handlerDelete(multipleSelection.value)
  }
}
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

  :deep(td.el-table__cell) {
    color: #333;
  }

  .table-father {


    .item-box {
      display: flex;

      .img {
        width: 56px;
        height: 56px;
        margin-right: 8px;

        img {
          width: 100%;
          height: 100%;
        }
      }

      .right-text {
        width: 200px;
        font-weight: 500;
        text-align: left;

        .name {
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: pre;
        }

        .code {
          font-size: 12px;
          font-weight: 400;
          color: #999;
        }
      }
    }

    .tag-select {
      width: min-content;
      padding: 4px 6px;
      margin-top: 5px;
      line-height: 16px;
      color: #ee4d2d;
      white-space: nowrap;
      cursor: pointer;
      background-color: #fef5f3;
      border-radius: 5px 20px 20px 5px;

      .tag-txt {
        padding: 0 3px;
      }

    }
  }

  /* 
.table-child {
    :deep(.el-table__header) {
      display: none;
    }

    :deep(.el-table__row) {
      background-color: #fff;
    }

    :deep(.el-table__body-wrapper){
      border: none;
    }

    :deep(td.el-table__cell){
      border: none;

    }
   
  }
*/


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

      >span {
        margin-bottom: 8px;
        font-size: 16px;
        font-weight: 500;
        line-height: 18px;
        color: rgb(0 0 0 / 85%);
      }
    }

    >.title-item {
      &:nth-of-type(1) {
        justify-content: center;

        >p {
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
