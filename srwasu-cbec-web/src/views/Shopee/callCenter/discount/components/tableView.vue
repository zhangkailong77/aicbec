<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 10:46:51
 * @FilePath: tableView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header" v-if="!readonly">
      <div class="title-item">
        <span>批次设定</span>
        <p
          >已选择<span class="num">{{ multipleSelection.length }}</span
          >个商品</p
        >
      </div>
      <div class="title-middle">
        <div class="title-item">
          <span>折扣</span>
          <el-input v-model="tableFormCom.batchDiscount" style="width: 120px">
            <template #suffix>
              <span class="input-sunf" style="margin-right: 5px"></span>
              % 折扣
            </template>
          </el-input>
        </div>
        <div class="title-item">
          <span>促销库存</span>
          <el-space>
            <el-select v-model="tableFormCom.batchAmountFlag" style="width: 120px">
              <el-option
                v-for="item in options"
                :key="item.value"
                :label="item.label"
                :value="parseInt(item.value)"
              />
            </el-select>
            <el-input
              v-if="tableFormCom.batchAmountFlag == '2'"
              v-model="tableFormCom.batchAmount"
              style="width: 60px"
            />
          </el-space>
        </div>
        <div class="title-item">
          <span>购买限制</span>
          <el-space>
            <el-select v-model="tableFormCom.batchBuy" style="width: 120px">
              <el-option
                v-for="item in options"
                :key="item.value"
                :label="item.label"
                :value="parseInt(item.value)"
              />
            </el-select>
            <el-input
              v-if="tableFormCom.batchBuy == '2'"
              v-model="tableFormCom.batchBuyFlag"
              style="width: 60px"
            />
          </el-space>
        </div>
      </div>
      <div class="action-btn">
        <el-button @click="handlerUpdate" :disabled="multipleSelection.length <= 0"
          >更新全部</el-button
        >
        <el-button
          :disabled="multipleSelection.length <= 0"
          @click="handlerDelete(multipleSelection)"
          >删除</el-button
        >
      </div>
    </header>
    <el-table
      :data="tableDataCom"
      :span-method="arraySpanMethod"
      class="table-father"
      default-expand-all
      @selection-change="handleSelectionChange"
      ref="tableRef"
    >
      <el-table-column type="selection" width="55" v-if="!readonly" />
      <el-table-column type="expand" width="1">
        <template #default="{ row }">
          <div m="4">
            <el-table :data="row.specifications" ref="tableRef" class="table-child" :border="false">
              <el-table-column width="55" v-if="!readonly" />

              <el-table-column prop="color" width="170" />
              <el-table-column prop="actualPrice" width="100" />
              <el-table-column prop="price" width="300">
                <template #default="{ row }">
                  <el-space>
                    <el-input
                      v-model="row.price"
                      placeholder="INPUT"
                      :disabled="row.amount == 0"
                      size="large"
                      v-if="!readonly"
                    >
                      <template #prefix>
                        RM
                        <span class="input-sunf"></span>
                      </template>
                    </el-input>
                    <span class="price-w" v-else>RM{{ row.price }}</span>
                    <span v-if="!readonly">或</span>
                    <el-input
                      v-model="row.rate"
                      style="width: 120px"
                      @change="handlerRate(row)"
                      :disabled="row.amount == 0"
                      v-if="!readonly"
                    >
                      <template #suffix>
                        <span class="input-sunf" style="margin-right: 5px"></span>
                        % 折扣
                      </template>
                    </el-input>
                    <div style="width: 120px" v-else>
                      <span class="discount-tag"
                        ><strong>{{ row.rate }}</strong
                        >%折扣</span
                      >
                    </div>
                  </el-space>
                </template>
              </el-table-column>

              <el-table-column prop="amount" width="80" />
              <el-table-column prop="promotionAmount" width="200">
                <template #default="scope">
                  <el-space v-if="!readonly">
                    <el-select
                      :disabled="scope.row.amount == 0"
                      v-model="scope.row.promotionAmount"
                      style="width: 120px"
                  
                    >
                      <el-option
                        v-for="item in buyEmptionOption"
                        :key="item.value"
                        :label="item.label"
                        :value="item.value"
                      />
                    </el-select>
                    <el-input
                      :disabled="scope.row.amount == 0"
                      v-model="scope.row.promotionAmountLimit"
                      style="width: 50px"
                      v-if="scope.row.promotionAmount == 1"
                    />
                  </el-space>
                  <span v-else>{{
                    scope.row.promotionAmount != 0 ? scope.row.promotionAmountLimit : '无限制'
                  }}</span>
                </template>
              </el-table-column>
              <el-table-column />

              <el-table-column prop="flag" width="130" v-if="!readonly">
                <template #default="scope">
                  <el-switch
                    v-model="scope.row.flag"
                    :active-value="0"
                    :disabled="row.amount == 0"
                    :inactive-value="1"
                  />
                </template>
              </el-table-column>
            </el-table>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="商品名称" width="170" prop="goodName">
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
      <el-table-column label="促销库存" width="200" />
      <el-table-column label="购买限制" prop="buyFlag">
        <template #default="{ row }">
          <el-space v-if="!readonly">
            <el-select v-model="row.buyFlag" style="width: 120px">
              <el-option
                v-for="item in buyEmptionOption"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
            <el-input v-if="row.buyFlag == '1'" v-model="row.buyLimit" style="width: 50px" />
          </el-space>
          <span v-else>{{ row.buyFlag != 0 ? row.buyLimit : '无限制' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="开启 / 关闭" v-if="!readonly" width="130" />
      <el-table-column label="删除" v-if="!readonly">
        <template #default="scope">
          <el-button :icon="Delete" circle @click="handlerDelete(scope)" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { Delete } from '@element-plus/icons-vue'
import imgPrivew from '../../components/imgPrivew.vue';
const emit = defineEmits(['update:data', 'update:value', 'delete'])
const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  value: {
    type: Object,
    default: () => {}
  },
  readonly: {
    type: Boolean,
    default: false
  }
})
const promotionAmount = ref(0)
const tableDataCom = computed({
  set: (val) => {
    emit('update:data', val)
  },
  get: () => props.data
})
const tableFormCom = computed({
  set: (val) => {
    emit('update:value', val)
  },
  get: () => props.value
})
const tableRef = ref()
const multipleSelection = ref([])
const options = [
  {
    label: '不更新',
    value: 0
  },
  {
    label: '无限制',
    value: 1
  },
  {
    label: '设定限制',
    value: 2
  }
]
const buyEmptionOption = [
  {
    label: '无限制',
    value: 0
  },
  {
    label: '设定限制',
    value: 1
  }
]
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

const handlerRate = (record) => {
  if (record.rate <= 100 && record.rate >= 0) {
    let rateNum = parseFloat((100 - record.rate) * 0.01).toFixed(2)
    record.price =
      rateNum == 0 ? record.actualPrice : parseFloat(record.actualPrice * rateNum).toFixed(2)
  }
}

const handlerDelete = (record) => {
  emit('delete', record)
}
const handlerUpdate = () => {
  console.log(multipleSelection.value, '数据')
  multipleSelection.value.map((itc) => {
    let indexs = tableDataCom.value.findIndex((itv) => itv.index == itc.index)
    if (indexs != -1) {
      if (tableFormCom.value.batchBuy != '0') {
        tableDataCom.value[indexs].buyFlag = tableFormCom.value.batchBuy == '1' ? 0 : 1
        if (tableFormCom.value.batchBuy == '2') {
          tableDataCom.value[indexs].buyLimit = tableFormCom.value.batchBuyFlag
        } else {
          tableDataCom.value[indexs].buyLimit = 0
        }
      }

      tableDataCom.value[indexs].specifications.map((itn) => {
        itn.rate = tableFormCom.value.batchDiscount
        handlerRate(itn)
        if (tableFormCom.value.batchAmountFlag != '0') {
          itn.promotionAmount = tableFormCom.value.batchAmountFlag == '1' ? 0 : 1
          if (tableFormCom.value.batchAmountFlag == '2') {
            itn.promotionAmountLimit = tableFormCom.value.batchAmount
          } else {
            itn.promotionAmountLimt = 0
          }
        }
      })
    }
  })
  console.log()
  console.log(tableDataCom.value, '数据2')

  // multipleSelection.value.map(itc => {
  //   itc.specifications.map(itv => {
  //     itv.rate =tableFormCom.value.batchDiscoun
  //     itv.promotionAmount = tableFormCom.value.batchAmount || tableFormCom.value.batchAmountFlag

  //   })
  // })
}
const arraySpanMethod = ({ columnIndex }) => {
  if (props.readonly) {
    if (columnIndex === 0) {
      return {
        rowspan: 0,
        colspan: 0
      }
    } else if (columnIndex === 1) {
      return {
        rowspan: 1,
        colspan: 7
      }
    } else if (columnIndex === 7) {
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
  } else {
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

  .discount-tag {
    display: inline-flex;
    height: 18px;
    padding: 0 4px;
    padding-right: 4px;
    font-size: 12px;
    font-weight: 500;
    color: #ee4d2d;
    background-color: #fff;
    border: 1px solid #f6a696;
    border-radius: 2px;
    align-items: center;
  }

  .price-w {
    display: inline-block;
    width: 150px;
  }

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

    :deep(.el-table__body-wrapper) {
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
