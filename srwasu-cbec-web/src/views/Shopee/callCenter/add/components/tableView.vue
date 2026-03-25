<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-22 16:04:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 16:12:10
 * @FilePath: tableView.vue
 * @Descripttion: 
-->
<template>
  <div class="table-view">
    <header class="table-header" v-if="!readonly && wayonly">
      <div class="title-item">
        <span>批次设置</span>
        <p>已选择<span class="num">{{multipleSelection.length}}</span>个商品</p>
      </div>
      <div class="title-middle">
        <div class="title-item">
          <span>加购折扣</span>
          <el-input v-model="tableFormCom.batchDiscount" style="width: 120px"  >
            <template #suffix>
              <span class="input-sunf" style="margin-right: 5px"></span>
              % 折扣
            </template>
          </el-input>
        </div>

        <div class="title-item">
          <span>购买限制</span>
          <el-input v-model="tableFormCom.batchBuy" placeholder="无限制" style="width: 120px" type="number" />
        </div>
      </div>
      <div class="action-btn">
        <el-button
          v-for="(item, index) in btnCom(0)"
          :disabled="multipleSelection.length <= 0 && item.disabled"
          :key="index"
          @click="handlerAction(item)"
          >{{ item.text }}</el-button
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
      <el-table-column type="selection" width="55" v-if="!readonly && wayonly" />
      <el-table-column type="expand" width="1">
        <template #default="{ row }">
          <div m="4">
            <el-table :data="row.specifications" class="table-child" :border="false">
              <el-table-column width="55" v-if="!readonly && wayonly" />

              <el-table-column prop="color" width="170" show-overflow-tooltip>
                <template #default="scope">{{ scope.row.color }}</template>
              </el-table-column>
              <el-table-column prop="actualPrice" width="100">
                <template #default="scope">RM{{ scope.row.actualPrice }}</template>
              </el-table-column>
              <el-table-column prop="price" width="300">
                <template #default="scope">
                  <el-space>
                    <el-input
                      v-model="scope.row.price"
                      placeholder="INPUT"
                      size="large"
                      v-if="!readonly && wayonly"
                    >
                      <template #prefix>
                        RM
                        <span class="input-sunf"></span>
                      </template>
                    </el-input>
                    <span class="price-w" v-else>RM{{ scope.row.price }}</span>
                    <span v-if="!readonly && wayonly">或</span>
                    <el-input
                      v-model="scope.row.rate"
                      style="width: 120px"
                      @change="handlerRate(scope.row)"
                      :disabled="scope.row.amount == 0"
                      v-if="!readonly && wayonly"
                      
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

              <el-table-column prop="amount" width="80" />
              <el-table-column prop="cunxiao" width="180" show-overflow-tooltip>
                <template #default>
                  Doorstep Delivery,Doorstep Delivery (Sea Shipping),Self Collection Point (SPX
                  Express),Instant Delivery by ShopeeFood
                </template>
              </el-table-column>
              <el-table-column width="150" prop="buyLimit">
                <template #default="scope">
                  <el-input
                    v-model="scope.row.buyLimit"
                    placeholder="无限制"
                    style="width: 80px"
                    v-if="!readonly && wayonly"
                    type="number"
                  />
                  <span v-else> {{ scope.row.buyLimit || '无限制' }}</span>
                </template>
              </el-table-column>

              <el-table-column prop="flag">
                <template #default="scope">
                  <el-switch
                    v-model="scope.row.flag"
                    v-if="!readonly && wayonly"
                    :active-value="0"
                    :inactive-value="1"
                  />
                  <span v-else> {{ scope.row.flag == 0 ? '已开启' : '已关闭' }}</span>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="规格" prop="title" width="170">
        <template #default="{ row }">
          <div class="goods-info">
            <imgPrivew :url="row.color" v-if="row.color"/>

            <div class="title">{{ row.goodName }}</div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="目前价格" width="100" />
      <el-table-column label="加购价格" width="150" />
      <el-table-column label="加购折扣" width="150" />
      <el-table-column label="库存" width="80">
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
      <el-table-column label="物流方式" width="180" />
      <el-table-column label="购买限制" width="150" />
      <el-table-column label="状态" />
      <el-table-column label="操作" v-if="!readonly && wayonly">
        <template #default="scope">
          <el-button :icon="Delete" circle @click="handlerDelete(scope)" />
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { Delete, QuestionFilled } from '@element-plus/icons-vue'
import imgPrivew from '../../components/imgPrivew.vue';
const emit = defineEmits(['update:data', 'update:value', 'delete'])
const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  readonly: {
    type: Boolean,
    default: false
  },
  value: {
    type: Object,
    default: () => {}
  },
  wayonly: {
    type: Boolean,
    default: false
  }
})
const tableDataCom = computed({
  set: (val) => { emit('update:data', val) },
  get: () => {
    return props.data.flat();
  }
  // set: (val) => {
  //   emit('update:data', val)
  // },
  // get: () => props.data
})
const tableFormCom = computed({
  set: (val) => {
    emit('update:value', val)
  },
  get: () => props.value
})
const multipleSelection = ref([])

// computed
const btnCom = computed(() => {
  return (record) => {
    const btnListA = [
      {
        type: 'delete',
        text: '删除',
        disabled: true
      },
      {
        type: 'open',
        text: '开启',
        disabled: true
      },
      {
        type: 'close',
        text: '关闭',
        disabled: true
      },
      {
        type: 'updateAll',
        text: '全部更新',
        disabled: false
      },
      {
        type: 'update',
        text: '更新已选',
        disabled: true
      }
    ]
    const btnlistB = [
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
      }
    ]
    return record * 1 == 1 ? btnlistB : btnListA
  }
})
// function
const handlerAction = (record) => {
  if (record.type == 'delete') {
    // 批量删除
    handlerDelete(multipleSelection.value)
  } else if (record.type == 'update') {
    handlerUpdate()
  } else if (record.type == 'updateAll') {
    handlerUpdateAll()
  } else if (record.type == 'close' || record.type == 'open') {
    handlerOpen(record.type)
  }
}
const handlerRate = (record) => {
  if (record.rate <= 100 && record.rate >= 0) {
    let rateNum = parseFloat((100 - record.rate) * 0.01).toFixed(2)
    record.price =
      rateNum == 0 ? record.actualPrice : parseFloat(record.actualPrice * rateNum).toFixed(2)
  }
}
const handlerUpdate = () => {
  multipleSelection.value.map((itc) => {
    let indexs = tableDataCom.value.findIndex((itv) => itv.index == itc.index)
    if (indexs != -1) {
      tableDataCom.value[indexs].specifications.map((itn) => {
        itn.rate = tableFormCom.value.batchDiscount
        handlerRate(itn)
        itn.buyLimit = tableFormCom.value.batchBuy
      })
    }
  })
}
const handlerUpdateAll = () => {
  tableDataCom.value.map((itc) => {
    itc.specifications.map((itn) => {
      itn.rate = tableFormCom.value.batchDiscount
      handlerRate(itn)
      itn.buyLimit = tableFormCom.value.batchBuy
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
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
const arraySpanMethod = ({ columnIndex }) => {
 
  console.log(props.readonly, !props.wayonly)
  if (props.readonly || !props.wayonly) {
    if (columnIndex === 0) {
      return {
        rowspan: 1,
        colspan: 0
      }
    } else if (columnIndex === 1) {
      return {
        rowspan: 1,
        colspan: 8
      }
    } else if (columnIndex === 8) {
      return {
        rowspan: 1,
        colspan: 2
      }
    } else if (columnIndex === 9) {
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
        colspan: 1
      }
    } else if (columnIndex === 9) {
      return {
        rowspan: 1,
        colspan: 1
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
  emit('delete', { type: 'tableData', record })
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
