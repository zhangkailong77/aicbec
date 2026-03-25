<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 16:44:36
 * @FilePath: productDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogVisible" title="" width="1020px" >
    <div class="product-dialog" v-loading="loading">
      <div class="title">请选择产品</div>
      <div class="tips">
        <el-icon size="25">
          <Warning />
        </el-icon>
        <span style="padding-left: 5px">
          提示：待选商品为审核通过且上架状态下的质量分4分以上的商品；选择实力优品将更有优势。
        </span>
      </div>
      <div class="product-box">
        <div class="product-left">
          <el-tree
            :data="data"
            :icon="ArrowDown"
            :props="{
              children: 'children',
              label: 'name'
            }"
          />
        </div>
        <div class="product-right">
          <header class="header">
            <el-space :size="15" alignment="center">
              <el-select
                v-model="searchForm.productHeadName"
                placeholder="全部负责人"
                style="width: 150px"
              />
              <el-input
                style="width: 200px"
                v-model="searchForm.productName"
                placeholder="请输入产品名称或ID"
              />
              <el-checkbox disabled>新品</el-checkbox>
            </el-space>
            <el-tooltip class="box-item" effect="drak" placement="top">
              <template #content>
                <div>橱窗新品调整中，新品整体方案近期会公告，敬请关注</div>
              </template>
              <span style="padding-right: 15px">
                <el-icon size="20px"><QuestionFilled /></el-icon>
              </span>
            </el-tooltip>
            <el-button round style="width: 75px; height: 27px" @click="handlerSearch">搜索</el-button>
          </header>
          <div class="header-tip"> 最多可选1个， 已选{{listValue.length}}个 </div>
          <div class="list" >
            <el-checkbox-group v-model="listValue">
              <div class="list-box">
                <div class="list-item" v-for="(item,index) in list" :key="index">
                  <div class="imgs">
                    <el-image :src="item.productSpecificationsImg" />
                  </div>
                  <div class="title">
                    <el-checkbox  @change="handlerCheckbox(item,$event)" :label="item">{{ item.productName }}</el-checkbox>
                  </div>
                </div>
              
              </div>
            </el-checkbox-group>
          </div>
          <div class="pagination-box">
            <el-pagination
              v-model:current-page="searchForm.pageNo"
              :page-size="searchForm.pageSize"
              size="small"
              background
              next-text="下一页"
              prev-text="上一页"
              jumper-text="前往"
              layout="prev, pager, next,jumper,total"
              :pager-count="1"
              :total="total"
            />
          </div>
        </div>
      </div>
    </div>
    <template #footer>
      <span class="dialog-footer">
        <el-button
          type="primary"
          style="width: 75px; height: 27px"
          round
          @click="handlerOk"
          >确定</el-button
        >
        <el-button style="width: 75px; height: 27px" round @click="dialogVisible = false">
          取消
        </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import {page as groupPage} from '@/api/B2B/group/index'
import {page as baseinfoPage} from '@/api/B2B/baseinfo/index'

import { Warning, ArrowDown, QuestionFilled } from '@element-plus/icons-vue'

const emits = defineEmits(['update:visiable','submit'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const searchForm = reactive({
pageNo: 1,
pageSize: 8,
productName: '',
productHeadName: '',
productGroup:''
})
const loading = ref(false)
const total = ref(0)
const listValue = ref([])
const list = ref([])
const data = ref([])
const dialogVisible = computed({
  set: (val) => {
    emits('update:visiable', val)
  },
  get: () => props.visiable
})

const handlerOk = ()=>{
  emits('submit',listValue.value)
  dialogVisible.value = false
}
const handlerCheckbox = (val,event) => {
  listValue.value = event ? [val] : []
}
const handlerSearch = () => {
  loading.value = true
  listData()
}
const treeData = async () => {
const res = await groupPage({
  pageNo:1,
  pageSize:100
})
data.value = res
}
const listData = async () => {
  const res = await baseinfoPage(searchForm)
  list.value = res.list
  total.value = res.total
  loading.value = false
}

onMounted(async ()=>{
  loading.value = true

  await treeData()
  await listData()
})
</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}
.product-dialog {
  padding: 32px 40px 40px;
  .title {
    color: #333;
    font-size: 20px;
  }
  .tips {
    display: flex;
    align-items: flex-end;
    color: #999;
    font-size: 14px;
    margin-top: 10px;
  }
  .product-box {
    width: 100%;
    display: flex;
    height: 468px;
    margin-top: 15px;
    .product-left {
      width: 200px;
      flex: 1;
      border-right: 1px solid #979797;
      padding-left: 11px;
      :deep(.el-tree-node__expand-icon.expanded) {
        transform: rotate(180deg);
        position: absolute;
        right: 5px;
      }
    }
    .product-right {
      flex: 6;
      margin-left: 30px;
      .list {
        width: 100%;
        border-top: 1px solid #f1f1f1;
        height: 350px;
        overflow: auto;
        padding: 4px 0;
        margin-top: 15px;
        padding-top: 60px;
        text-align: center;
        .list-box {
          display: flex;
          flex-wrap: wrap;
          .list-item {
            width: 17%;
            margin-right: 30px;
            margin-bottom: 20px;
          }
          .imgs {
            width: 100%;
            height: 142px;
            img {
              width: 100%;
              height: 100%;
            }
          }
        }
        .pagination-box {
          width: 100%;
          padding-top: 5px;
          .el-pagination > .is-last {
            flex: 1;
            display: flex;
            justify-content: flex-end;
          }
        }
      }
      .pagination-box {
        width: 100%;
        padding-top: 5px;
        :deep(.el-pagination > .is-last) {
          flex: 1;
          display: flex;
          justify-content: flex-end;
        }
      }
      .header {
        display: flex;
        align-items: center;
      }
      .header-tip {
        margin: 15px 0;
        color: #666;
        font-size: 12px;
      }
    }
  }
}
.dialog-footer {
  padding-right: 20px;
}
</style>
