<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-18 12:22:37
 * @FilePath: tableView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header" v-if="!readonly">
      <div class="title-item">
        <span>批量编辑</span>
        <p
          >已选择<span class="num">{{ multipleSelection.length }}</span
          >规格</p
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
          <span>活动库存</span>
          <el-input v-model="tableFormCom.activityAmount" style="width: 120px" />
        </div>
        <div class="title-item">
          <span>购买限制</span>
          <el-input placeholder="无限制" v-model="tableFormCom.batchBuyFlag" style="width: 120px" />
        </div>
      </div>
      <div class="action-btn">
        <el-button
          v-for="item in btnList"
          :disabled="multipleSelection.length <= 0 && item.disabled"
          :key="item.type"
          @click="handlerAction(item)"
          >{{ item.title }}</el-button
        >
      </div>
    </header>
    <el-table
      :data="tableDataCom"
      :span-method="arraySpanMethod"
      class="table-father"
      default-expand-all
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" v-if="!readonly" />
      <el-table-column type="expand" width="1">
        <template #default="{ row }">
          <div m="4">
            <el-table :data="row.specifications" class="table-child" :border="false">
              <el-table-column type="selection" width="55" v-if="!readonly" />

              <el-table-column prop="color" width="170" />
              <el-table-column prop="actualPrice" width="100" />
              <el-table-column prop="price" width="300">
                <template #default="scope">
                  <el-space>
                    <el-input
                      v-model="scope.row.price"
                      placeholder="INPUT"
                      size="large"
                      v-if="!readonly"
                    >
                      <template #prefix>
                        RM
                        <span class="input-sunf"></span>
                      </template>
                    </el-input>
                    <span class="price-w" v-else>RM{{ scope.row.price }}</span>
                    <span v-if="!readonly">或</span>
                    <el-input
                      v-model="scope.row.rate"
                      style="width: 120px"
                      @change="handlerRate(scope.row)"
                      :disabled="scope.row.amount == 0"
                      v-if="!readonly"
                    >
                      <template #suffix>
                        <span class="input-sunf" style="margin-right: 5px"></span>
                        % 折扣
                      </template>
                    </el-input>
                    <div style="width: 120px" v-else>
                      <span class="discount-tag"
                        ><strong>{{ scope.row.rate }}</strong
                        >%折扣</span
                      >
                    </div>
                  </el-space>
                </template>
              </el-table-column>
              <el-table-column prop="promotionAmount" width="150">
                <template #default="{ row }">
                  <el-input
                    v-model="row.promotionAmount"
                    placeholder="INPUT"
                    size="large"
                    v-if="!readonly"
                  />
                  <span v-else>{{ row.promotionAmount }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="amount" width="80" />

              <el-table-column width="150" />

              <el-table-column prop="flag">
                <template #default="scope">
                  <el-switch
                    v-model="scope.row.flag"
                    :active-value="0"
                    :inactive-value="1"
                    v-if="!readonly"
                  />
                  <span v-else>{{ scope.row.flag == 1 ? '已关闭' : '已开启' }}</span>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="规格" width="170" prop="title">
        <template #default="{ row }">
          <div class="title-box">
            <imgPrivew :url="row.color" v-if="row.color" />

            <div class="txt">{{ row.goodName }}</div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="原价" width="100" />
      <el-table-column label="折扣金额" width="150" />
      <el-table-column label="折扣" width="150" />
      <el-table-column label="活动库存" width="150">
        <template #header="{ column }">
          <div style="display: flex; align-items: center">
            <span> {{ column.label }}</span>
            <el-tooltip class="box-item" effect="light" placement="top">
              <template #content>
                <div style="max-width: 250px"
                  >这是为限时选购保留的库存数量。为了确保限时选购有足够的库存，该数量将从商品的总库存中扣除，直到限时选购结束。</div
                >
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

      <el-table-column label="库存" width="80">
        <template #header="{ column }">
          <div style="display: flex; align-items: center">
            <span> {{ column.label }}</span>
            <el-tooltip class="box-item" effect="light" placement="top">
              <template #content>
                <div style="max-width: 250px">活跃库存。</div>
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
      <el-table-column label="购买限制" prop="buyLimit" width="150">
        <template #header="{ column }">
          <div style="display: flex; align-items: center">
            <span> {{ column.label }}</span>
            <el-tooltip class="box-item" effect="light" placement="top">
              <template #content>
                <div style="max-width: 250px">买家在限时选购期间，每件商品可购买的最多次数。</div>
              </template>
              <span style="padding-top: 5px; padding-left: 5px">
                <el-icon size="14px" color="#909399">
                  <QuestionFilled />
                </el-icon>
              </span>
            </el-tooltip>
          </div>
        </template>
        <template #default="scope">
          <el-input
            v-model="scope.row.buyLimit"
            placeholder="无限制"
            style="width: 80px"
            v-if="!readonly"
          />
          <span v-else> {{ scope.row.buyLimit || '无限制' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="开启 / 关闭" />
      <el-table-column label="操作" v-if="!readonly">
        <template #default="scope">
          <el-button :icon="Delete" circle @click="handlerDelete(scope)" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { Delete, QuestionFilled } from '@element-plus/icons-vue'
import imgPrivew from '../../components/imgPrivew.vue'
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
const multipleSelection = ref([])
const btnList = [
  {
    type: 'update',
    title: '更新全部',
    disabled: false
  },
  {
    type: 'open',
    title: '开启',
    disabled: true
  },
  {
    type: 'close',
    title: '关闭',
    disabled: true
  },
  {
    type: 'delete',
    title: '删除',
    disabled: true
  }
]
const handlerAction = (record) => {
  if (record.type == 'delete') {
    // 批量删除
    handlerDelete(multipleSelection.value)
  } else if (record.type == 'update') {
    handlerUpdate()
  } else if (record.type == 'close' || record.type == 'open') {
    handlerOpen(record.type)
  }
}
const handlerUpdate = () => {
  tableDataCom.value.map((itc) => {
    itc.buyLimit = tableFormCom.value.batchBuyFlag

    itc.specifications.map((itn) => {
      itn.rate = tableFormCom.value.batchDiscount
      handlerRate(itn)
      itn.rate = tableFormCom.value.batchDiscount
      itn.promotionAmount = tableFormCom.value.activityAmount
    })
  })
}
const handlerOpen = (type) => {
  multipleSelection.value.map((itc) => {
    let indexs = tableDataCom.value.findIndex((itv) => itv.index == itc.index)
    if (indexs != -1) {
      tableDataCom.value[indexs].specifications.map((itn) => {
        itn.flag = type == 'close' ? 1 : 0
      })
    }
  })
}
const handlerRate = (record) => {
  if (record.rate <= 100 && record.rate >= 0) {
    let rateNum = parseFloat((100 - record.rate) * 0.01).toFixed(2)
    record.price =
      rateNum == 0 ? record.actualPrice : parseFloat(record.actualPrice * rateNum).toFixed(2)
  }
}
const handleSelectionChange = (val) => {
  multipleSelection.value = val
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
const handlerDelete = (record) => {
  emit('delete', record)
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
    .title-box {
      display: flex;

      .img {
        width: 32px;
        height: 32px;

        img {
          width: 100%;
          height: 100%;
        }
      }

      .txt {
        max-width: 210px;
        margin-left: 12px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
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
