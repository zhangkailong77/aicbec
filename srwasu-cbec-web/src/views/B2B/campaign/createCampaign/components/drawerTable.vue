<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-09 09:21:40
 * @FilePath: drawerTable.vue
 * @Descripttion: 
-->
<template>
  <div class="card-box">
    <div class="table-list">
      <div class="table-all">
        <header class="action">
          <div class="left">
            <div class="cascader-item">
              <el-tree-select :props="{ value: 'id', label: 'name' }" v-model="searchForm.productGroup" :data="treeData" check-strictly :render-after-expand="false" style="width: 240px" />
            </div>
            <div class="cascader-item">
              <el-select v-model="selectValue1" placeholder="请选择" style="width: 150px">
                <el-option label="所有账号" value="" />
              </el-select>
            </div>
            <div class="cascader-item">
              <el-input v-model="searchForm.productKeyword" placeholder="请输入产品关键字" style="width: 150px" />
            </div>
            <el-button round @click="loadTable">查询</el-button>
          </div>
          <div class="right">
            <el-button size="small" type="text" @click="clearSearch">清除所有筛选</el-button>
          </div>
        </header>
        <header class="add-product">
          <el-button type="primary" round plain @click="addAll">添加本页产品</el-button>
        </header>
        <main class="list">
          <el-checkbox-group v-model="listValue" @change="changeList">
            <div class="list-box">
              <div class="list-item" v-for="item in tableData" :key="item">
                <div class="imgs">
                  <img :src="item.productSpecificationsImg" alt="" />
                </div>
                <div class="title">
                  <el-checkbox :label="item">{{ item.productName }}</el-checkbox>
                </div>
              </div>
            </div>
          </el-checkbox-group>
          <div class="pagination-box">
            <el-pagination v-model:current-page="searchForm.pageNo" v-model:page-size="searchForm.pageSize" @current-change="loadTable" size="small" background next-text="下一页" prev-text="上一页" jumper-text="前往" layout="prev, pager, next,jumper,total"  :pager-count="1" :total="total" />
          </div>
        </main>
      </div>
      <div class="table-selected">
        <span class="selected-header">
          <span>已选中商品({{ listValue?.length }}/50)</span>
          <el-button type="text" size="small" @click="clearAll">全部移除</el-button>
        </span>
        <div class="selected-goods">
          <div class="goods-item" v-for="(item, index) in listValue" :key="index">
            <div class="goods-left">
              <div class="imgs">
                <img :src="item.productSpecificationsImg" alt="" />
              </div>
              <span class="close-position">
                <el-icon size="14px" color="">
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
</template>

<script setup lang="ts">
import { defineProps } from 'vue';
import { PageFace, FormFace, page as baseinfoPage } from '@/api/B2B/baseinfo/index'
import { page as groupPage } from '@/api/B2B/group/index'
import { Close } from '@element-plus/icons-vue'
const emit = defineEmits(['change'])

const props = defineProps({
  list: {
    type: Array,
    default: () => []
  }
})

watch(() => props.list, (val) => {
  listValue.value = val
})

const selectValue1 = ref<string>()
const listValue = ref<string[]>()

const addAll = () => {
  listValue.value = tableData.value
  emit('change', listValue.value)
}

const clearAll = () => {
  listValue.value = []
  emit('change', listValue.value)
}

const clearSearch = () => {
  searchForm.productGroup = ''
  searchForm.productKeyword = ''
  searchForm.model = ''
  searchForm.marketingStatus = 4
  searchForm.status = 5
  searchForm.pageNo = 1
  loadTable()
}

const treeData = ref<FormFace[]>([])
const searchForm = reactive<PageFace>({
  pageNo: 1,
  pageSize: 10,
  productGroup: '',
  productKeyword: '',
  model: '', // 型号
  marketingStatus: 4, // 营销信息状态
  status: 5, // 出口信息状态
})

const changeList = (val: string[]) => {
  emit('change', listValue.value)
}

const total = ref(0)
const tableData = ref<PageFace[]>([])
async function loadTable() {
  const res = await baseinfoPage(searchForm)

  for (const item of res.list) {
    if (item.productSpecificationsImg) {
      item.productSpecificationsImg = item.productSpecificationsImg.split(',')[0]
    }
  }

  tableData.value = res.list
  total.value = res?.total || 0
}
const pageGroup = ref({
  pageNo: 1,
  pageSize: 100
})
const getGroupData = async () => {
  const res = await groupPage(pageGroup.value)
  treeData.value = res
  console.log(res)
}
const handlerSearch = () => {
  searchForm.pageNo = 1
  loadTable()
}

onMounted(() => {
  // 初始化数据
  loadTable()
  getGroupData();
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
      width: 75%;
      margin-right: 15px;
      display: inline-block;
      background: #fff;
      padding: 15px;

      .action {
        width: 100%;
        display: flex;
        justify-content: space-between;

        .left {
          display: flex;
          align-items: center;

          flex-wrap: wrap;

          .cascader-item {
            width: 150px;
            margin-right: 5px;
            padding-bottom: 6px;
          }
        }

        .right {
          align-items: center;

          height: 32px;
          width: 100px;
        }
      }

      .add-product {
        padding: 5px 0;
      }

      .list {
        width: 100%;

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
              width: 50px;
              height: 50px;

              img {
                width: 100%;
                height: 100%;
              }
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
