<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 16:15:49
 * @FilePath: tableView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header">
      <div class="title-item">
        <span>批次设定</span>
        <p>已选择<span class="num">0</span>个商品</p>
      </div>
      <div class="title-middle">
        <div class="title-item">
          <span>折扣</span>
          <el-input v-model="tableForm.discount" style="width: 120px">
            <template #suffix>
              <span class="input-sunf" style="margin-right: 5px"></span>
              % 折扣
            </template>
          </el-input>
        </div>
        <div class="title-item">
          <span>促销库存</span>
          <el-select v-model="tableForm.inventory" style="width: 120px">
            <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </div>
        <div class="title-item">
          <span>购买限制</span>
          <el-select v-model="tableForm.buyEmption" style="width: 120px">
            <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </div>
      </div>
      <div class="action-btn">
        <el-button>更新全部</el-button>
        <el-button>删除</el-button>
      </div>
    </header>
    <el-table
      :data="tableData"
      :span-method="arraySpanMethod"
      class="table-father"
      default-expand-all
    >
      <el-table-column type="selection" width="55" />
      <el-table-column type="expand" width="1">
        <template #default="{ row }">
          <div m="4">
            <el-table :data="row.guige" class="table-child" :border="false">
              <el-table-column width="55" />

              <el-table-column prop="color" width="100" />
              <el-table-column prop="yuan" width="100" />
              <el-table-column prop="price" width="300">
                <template #default="{ row }">
                  <el-space>
                    <el-input v-model="row.price" placeholder="INPUT" size="large">
                      <template #prefix>
                        RM
                        <span class="input-sunf"></span>
                      </template>
                    </el-input>
                    <span>或</span>
                    <el-input v-model="row.discount" style="width: 120px">
                      <template #suffix>
                        <span class="input-sunf" style="margin-right: 5px"></span>
                        % 折扣
                      </template>
                    </el-input>
                  </el-space>
                </template>
              </el-table-column>

              <el-table-column prop="inventory" width="80" />
              <el-table-column prop="cunxiao" width="180">
                <template #default="scope">
                  <el-select v-model="scope.row.cunxiao" style="width: 120px">
                    <el-option
                      v-for="item in buyEmptionOption"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column width="150" />

              <el-table-column prop="flag">
                <template #default="scope">
                  <el-switch v-model="scope.row.flag" />
                </template>
              </el-table-column>
            </el-table>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="商品名称" prop="title" width="100" >
        <template #default="{ row }">
          <div class="goods-info">
            <imgPrivew :url="row.color" v-if="row.color"/>

            <div class="title">{{ row.goodName }}</div>
          </div>
        </template>
        </el-table-column>
      <el-table-column label="原价" width="100" />
      <el-table-column label="售价" width="150" />
      <el-table-column label="折扣" width="150" />
      <el-table-column label="库存" width="80" />
      <el-table-column label="促销库存" width="180" />
      <el-table-column label="购买限制" prop="buyEmption" width="150">
        <template #default="{ row }">
          <el-select v-model="row.buyEmption" style="width: 120px">
            <el-option
              v-for="item in buyEmptionOption"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="开启 / 关闭" />
      <el-table-column label="删除">
        <template #default>
          <el-button :icon="Delete" circle />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { Delete } from '@element-plus/icons-vue'
import imgPrivew from '../../components/imgPrivew.vue';

defineProps({
  data: {
    type: Array,
    default: () => []
  },
  readonly: {
    type: Boolean,
    default: false
  },
})
const tableData = ref([])
const options = [
  {
    label: '不更新',
    value: '1'
  },
  {
    label: '无限制',
    value: '2'
  },
  {
    label: '设定限制',
    value: '3'
  }
]
const buyEmptionOption = [
  {
    label: '无限制',
    value: '1'
  },
  {
    label: '设定限制',
    value: '2'
  }
]
const tableForm = reactive({
  discount: '',
  inventory: '1',
  buyEmption: '1'
})
const arraySpanMethod = ({ columnIndex }) => {
  if (columnIndex === 0) {
    return {
      rowspan: 1,
      colspan: 1
    }
  } else if (columnIndex === 2) {
    return {
      rowspan: 1,
      colspan: 7
    }
  } else if (columnIndex === 8) {
    return {
      rowspan: 1,
      colspan: 2
    }
  } else if (columnIndex === 10) {
    return {
      rowspan: 1,
      colspan: 1
    }
  } else {
    return {
      rowspan: 1,
      colspan: 0
    }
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

  .table-father {


    :deep(.el-table__header-wrapper) {
      &::after {
        display: block;
        width: 100%;
        height: 24px;
        content: '';
      }
    }

    :deep(.el-table__row) {
      background-color: #fafafa;
    }

    :deep(.el-table__body-wrapper){
      border: 1px solid #e5e5e5;
    }
  }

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

    .title-middle {
      display: flex;
      justify-content: space-between;

      .title-item {
        margin-right: 32px;
      }
    }

    .action-btn {
      display: flex;
      align-items: center;
    }
  }
}
</style>
