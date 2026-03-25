<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-21 17:55:26
 * @FilePath: tableDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogTableVisible" width="1300" :close-on-click-modal="false" title="选择推广产品">
    <div class="card-box">
      <div class="table-list">
        <div class="table-all">
          <header class="action">
            <div class="left">
              <div class="cascader-item">
                <el-cascader
:props="{
                  label: 'name',
                  value: 'id'
                }" v-model="cascaderValue" :options="options" :show-all-levels="false" placeholder="请选择"
                  style="width: 217px" />
              </div>
              <div class="cascader-item">
                <el-input
v-model="searchForm.productName" :show-all-levels="false" placeholder="请输入产品名称或ID"
                  style="width: 202px" />
              </div>
              <el-button
type="primary" size="small" style="width: 78px; height: 28px" plain round
                @click="searchData">查询</el-button>
            </div>
            <div class="right">
              <el-button size="small" type="text" @click="clearData">清除所有筛选</el-button>
            </div>
          </header>
          <header class="add-product">
            <span class="btn-left">
              <el-button type="primary" size="small" round plain @click="handlerSelectAll">添加本页产品</el-button>
            </span>
            <span class="btn-right">
              <el-space direction="horizontal" alignment="start" :size="0">
                <div class="img-item" @click="active = true" :class="{ active: active }">
                  <img
                    src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABoAAAAaCAYAAACpSkzOAAAA5klEQVRIie2UvQrCQBCEv0jIA6RSsLbRR9JGkJRW2tlYamUZ0Mo3srCyT2XsbSIJG1k0Z2LiH5KBJVx22Nlb9oZPwUp1fN93gCXQB9wM/ROwBSbAuWh/nucl34b6twA6QE8auI2u5OdlhqCFBsAQCAzcQPIjOUcFI4GtCrkPRLRYOlYrh2u80VthVygeFeCQ3ryK0G+OTguFQCuH3xQez26dFoof41qKZaENbISD4a1lxZ3QFDgAe0NnO8nPyoxOL0NsK2OJl+MryxCb6go4GkYXSt6pKlSbam2qpVGb6hX/YaqfAXABySplDDzzLjQAAAAASUVORK5CYII=" />
                </div>
                <div class="img-item" @click="active = false" :class="{ active: !active }">
                  <img
                    src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABoAAAAaCAYAAACpSkzOAAAA10lEQVRIie2UMQrCQBBFn0FygFQK1jZ6JG0ESWmlnY2lVpYBrbyRhZV9KmOfRlmYhUUSk4maxv0wzfx5+2FIhrbUMTlJkoTADpgAUUH2HTgBSyCXXm0mjuM8kOYWGAJjCX+tkfgb5yEVY4OmwAxISzaZij93eirGBkVvABd0V6RigorBr8kHfRyUAf2K2Z7MWakYG2R+rIMYRRoAR5mhCWODVsAVuACPgjqLv3YeUjFdgcxZWUjVlYpp/WMwB3IP3ErWkIkfOqyK8UfVH9U/CPJHtSnzYwFPH05y7t6y5JwAAAAASUVORK5CYII=" />
                </div>
              </el-space>
            </span>
          </header>
          <main class="list-table">
            <div class="table-active" v-show="active">
              <el-table
ref="tableRef" v-loading="loading" :data="tableData" style="width: 100%"
                @selection-change="handlerSelection">
                <el-table-column type="selection" :selectable="selectable" width="55" fixed />
                <el-table-column prop="productName" label="产品名称" width="180">
                  <template #default="{ row }">
                    <div class="product-box">
                      <div class="product-img">
                        <el-image :src="row.productSpecificationsImg" />
                      </div>
                      <span>{{ row.productName }}</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="systemMsg" label="系统建议" width="100">
                  <template #default="{ row }" v-if="false">
                    <div class="system-box">
                      <el-tooltip class="box-item" effect="light" placement="bottom">
                        <template #content>
                          <div style="max-width: 250px">说明：系统已经支持一个商品在多个计划同时
                            推广。已在其他计划中推广的商品您可以同时
                            选入到本计划推广，选入后，商品将在这些计 划中同时推广。</div>
                        </template>
                        <el-icon color="rgb(204, 204, 204)">
                          <Warning />
                        </el-icon>
                      </el-tooltip>
                      <span style="padding-left: 5px"></span>
                      <el-tag :type="row.tag === 'Home' ? '' : 'success'" disable-transitions>{{
                        row.systemMsg
                      }}</el-tag>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="exposureNum" label="近七日曝光量" width="180">
                  0
                </el-table-column>
                <el-table-column prop="clickNum" label="近七日点击量" width="180">
                  0
                </el-table-column>
                <el-table-column prop="clickRate" label="近七日点击率" width="180">
                  0%
                </el-table-column>

                <el-table-column prop="offer" label="近七日花费" width="180">0</el-table-column>
                <el-table-column prop="averageOffer" label="平均点击花费" width="180">
                  0
                </el-table-column>
                <el-table-column prop="productGroup" label="产品分组" />
              </el-table>
            </div>
            <div class="list" v-show="!active">
              <el-checkbox-group v-model="listValue">
                <div class="list-box">
                  <div class="list-item" v-for="item in tableData" :key="item">
                    <div class="imgs">
                      <el-image :src="item.productSpecificationsImg" />
                    </div>
                    <div class="title">
                      <el-checkbox @change="handlerSelectChecked(item, $event)" :disabled="!selectable(item,0)" :label="item">{{ item.productName
                      }}</el-checkbox>
                    </div>
                  </div>
                </div>
              </el-checkbox-group>
            </div>

            <div class="pagination-box">
              <el-pagination
v-model:current-page="searchForm.pageNo" :page-size="searchForm.pageSize"
                @current-change="searchData" size="small" background next-text="下一页" prev-text="上一页" jumper-text="前往"
                layout="prev, pager, next,jumper,total" :pager-count="1" :total="total" />
            </div>
          </main>
        </div>
        <div class="table-selected">
          <span class="selected-header">
            <span>已选中商品({{ `${listValue.length}/${total}` }})</span>
            <el-button type="text" size="small" @click="handlerRemove('all')">全部移除</el-button>
          </span>
          <div class="selected-goods">
            <div class="goods-item" v-for="(item, index) in listValue" :key="index">
              <div class="goods-left">
                <div class="imgs"><el-image :src="item.productSpecificationsImg" /></div>
                <span class="close-position">
                  <el-icon size="14px" color="" @click="handlerRemove(index)">
                    <Close />
                  </el-icon>
                </span>
              </div>
              <div class="goods-right">{{ item.productName }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogTableVisible = false">取消</el-button>
        <el-button type="primary" @click="handlerSubmit">
          确定
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { page } from '@/api/B2B/baseinfo/index'
import { Close } from '@element-plus/icons-vue'
import { page as groupPage } from '@/api/B2B/group/index'
const emits = defineEmits(['update:visiable', 'submit'])
const props = defineProps({
  title: {
    type: String,
    default: ''
  },
  visiable: {
    type: Boolean,
    default: false
  }
})
const loading = ref(false)
const active = ref<boolean>(true)
const cascaderValue = ref([])
const currentPage = ref<number>(1)
const tableRef = ref()
const listValue = ref([])
const disableTable = ref([])
const searchForm = reactive({
  pageNo: 1,
  pageSize: 10,
  productGroup: '',
  productName: ''
})
const tableData = ref([])

const options = ref([])
const total = ref(0)
const dialogTableVisible = computed({
  set: (val) => {
    emits('update:visiable', val)
  },
  get: () => props.visiable
})
const handlerSelection = (val) => {
  listValue.value = val
}
// 移除选中项
const handlerRemove = (index) => {
  if (index != 'all') {
    tableRef.value!.toggleRowSelection(listValue.value[index], undefined)
  } else {
    tableRef.value!.clearSelection()
  }
}
// 选中全部
const handlerSelectAll = () => {
  if (tableData.value.length != listValue.value.length) {
    tableRef.value!.toggleAllSelection()
  }
}
const handlerSelectChecked = (item, val) => {
  console.log(item, val)
  tableRef.value!.toggleRowSelection(item, val)
}
const pageList = async () => {
  const res = await groupPage({ pageNo: 1, pageSize: 100 })
  options.value = res
}
const searchData = () => {
  if (cascaderValue.value?.length > 0) {
    searchForm.productGroup = cascaderValue.value[cascaderValue.value.length - 1] + ''

  }
  loadList()
}
const clearData = () => {
  searchForm.pageNo = 1
  searchForm.pageSize = 10
  searchForm.productGroup = ''
  searchForm.productName = ''
  cascaderValue.value = []

}
const loadList = async () => {
  loading.value = true
  const res = await page(searchForm)
  loading.value = false

  tableData.value = res.list
  total.value = res.total
}
const handlerSubmit = () => {
  dialogTableVisible.value = false
  emits('submit', listValue.value)
}
const disableTables = (data) => {
  disableTable.value = data
  console.log(data, 'data')
}
const selectable = (row, index) => {
  return !disableTable.value.some(item => item.productId == row.id)
}
onMounted(async () => {
  await pageList()
  await loadList()
})
defineExpose({
  disableTables
})
</script>

<style lang="less">
div {
  box-sizing: border-box;
}

.card-box {
  pading: 40px;
  overflow: auto;

  .table-list {
    width: 100%;
    display: flex;

    .table-all {
      width: 70%;
      max-width: 70%;
      margin-right: 15px;
      display: inline-block;
      background: #fff;
      padding: 15px;

      .action {
        width: 100%;
        display: flex;

        .left {
          display: flex;
          align-items: center;

          flex-wrap: wrap;

          .cascader-item {
            // width: 150px;
            margin-right: 20px;
            padding-bottom: 6px;
          }
        }

        .right {
          display: flex;
          align-items: center;

          height: 32px;
          width: 100px;
        }
      }

      .add-product {
        width: 100%;
        padding: 5px 0;
        box-sizing: border-box;
        display: flex;
        justify-content: space-between;

        .btn-right {
          .img-item {
            cursor: pointer;
            display: inline-flex;
            padding: 2px 5px;
            border: 1px solid #eee;
            border-radius: 2px;
          }

          .active {
            background-color: #409eff;
          }
        }
      }

      .list-table {
        width: 100%;

        .list {
          padding-top: 20px;
          width: 100%;
          margin-bottom: 20px;
          min-height: 560px;
          max-height: 560px;
          overflow: auto;

          .list-box {
            display: flex;
            flex-wrap: wrap;

            .list-item {
              width: 110px;
              margin-left: 10px;
            }

            .imgs {
              width: 110px;
              height: 110px;
              // background-color: #666;

              img {
                width: 100%;
                height: 100%;
              }
            }
          }

          .pagination-box {
            width: 100%;
            padding-top: 5px;

            .el-pagination>.is-last {
              flex: 1;
              display: flex;
              justify-content: flex-end;
            }
          }
        }

        .table-active {
          width: 100%;
          margin-bottom: 20px;
          min-height: 560px;
          max-height: 560px;
          overflow: auto;

          .product-box {
            font-size: 12px;
            display: flex;
            align-items: center;

            .product-img {
              width: 38px;
              height: 38px;
              // background-color: #666;
            }

            >span {
              padding-left: 3px;
            }
          }

          .system-box {
            display: flex;
            align-items: center;
          }
        }
      }
    }

    .table-selected {
      width: 25%;
      background: #fff;
      display: inline-block;
      padding: 15px;
      overflow-y: scroll;

      .selected-header {
        display: flex;
        align-items: center;
        font-size: 12px;
        white-space: nowrap;

        >span {
          padding-right: 5px;
        }

        .el-button {
          font-size: 12px;
        }
      }

      .selected-goods {
        display: flex;
        flex-wrap: wrap;
        font-size: 12px;

        .goods-item {
          position: relative;
          display: flex;

          width: 100%;
          padding: 15px 0;

          .close-position {
            position: absolute;
            top: 15px;
            right: 0;
            display: none;

            &:hover {
              transform: scale(1.2);
            }
          }

          &:hover {
            .close-position {
              display: block;
              color: #409eff;
              cursor: pointer;
            }
          }

          .goods-left {
            .imgs {
              display: flex;
              justify-content: center;
              align-items: center;
              width: 50px;
              height: 50px;
              // background-color: #666;
            }
          }

          .goods-right {
            width: calc(100% - 50px);
            padding: 5px;
            margin-left: 10px;
            overflow: hidden;
          }
        }
      }
    }
  }
}
</style>
