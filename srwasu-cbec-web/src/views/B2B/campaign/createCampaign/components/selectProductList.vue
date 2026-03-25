<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-07 14:41:38
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\createCampaign\components\selectProductList.vue
 * @Descripttion: 
-->
<template>
  <div class="product-list-box" v-if="tableData?.length > 0">
    <header class="add-product">
      <el-button type="primary" plain round size="large" @click="openDrawer"> 添加产品</el-button>
      <main class="add-table">
        <el-table ref="tableRef" :data="tableData" style="width: 100%">
          <el-table-column prop="productName" label="产品名称" width="180">
            <template #default="{ row }">
              <div class="product-box">
                <div class="product-img">
                  <img :src="row.productSpecificationsImg" />
                </div>
                <span>{{ row.productName }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="systemMsg" label="系统建议" width="100">
            <template #default="{ row }">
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
                <el-tag :type="row.tag === 'Home' ? '' : 'success'" disable-transitions>新发品</el-tag>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="exposNum" label="近七日曝光量" width="180">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">七日曝光量指：该产品最近7日的广告曝光次数</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default>
              <div class="product-box">0</div>
            </template>
          </el-table-column>
          <el-table-column prop="clickNum" label="近七日点击量">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">七日点击量指：该产品最近7日的广告点击次数</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default>
              <div class="product-box">0</div>
            </template>
          </el-table-column>
          <el-table-column prop="clickRate" label="点击率">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">七日点击率指：该产品最近7日的广告点击次 数/该产品最近7日的广告曝光次数</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default>
              <div class="product-box">0</div>
            </template>
          </el-table-column>

          <el-table-column prop="offer" label="花费">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">七日花费指：该产品最近7日的财务消耗金额</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default>
              <div class="product-box">0</div>
            </template>
          </el-table-column>

          <el-table-column prop="group" label="产品分组" />
          <el-table-column>
            <template #default="{ row }">
              <el-button type="text" @click="delproduct(row)">
                <el-icon>
                  <Close />
                </el-icon>
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </main>
    </header>
  </div>
  <div class="product-list-kong" v-else>
    <p>未添加任何产品，添加产品后可获取更精准的流量</p>
    <el-button round size="large" type="primary" plain @click="openDrawer"> 添加产品</el-button>
  </div>
  <select-product-drawer v-model:drawer="visiable" @select="getProductList" :list="tableData" />
</template>
<script lang="ts" setup>
import selectProductDrawer from './selectProductDrawer.vue'
import type { TableColumnCtx, TableInstance } from 'element-plus'
import { Warning, QuestionFilled, Close } from '@element-plus/icons-vue'

const props = defineProps({
  list: {
    type: Array,
    default: () => [1]
  }
})


watch(() => props.list, (val) => {
  tableData.value = val
})

const tableRef = ref<TableInstance>()
const visiable = ref<boolean>(false)
const openDrawer = () => {
  visiable.value = true
}

const tableData = ref<any[]>([])
const getProductList = (val: any) => {
  console.log(val)
  tableData.value = val
}

const delproduct = (row: any) => {
  const index = tableData.value.findIndex((item) => item.id === row.id)
  tableData.value.splice(index, 1)
}

defineExpose({
  tableData
})
</script>
<style lang="less" scoped>
.product-list-box {
  width: 100%;
  background-color: #fff;

  .add-product {
    .el-button {
      width: 106px;
      height: 28px;
      padding: 0 24px;
    }
  }

  .add-table {
    width: 100%;
    margin: 20px 0;
    max-height: 560px;
    overflow: auto;

    .product-box {
      font-size: 12px;
      display: flex;
      align-items: center;

      .product-img {
        width: 38px;
        height: 38px;

        img {
          width: 100%;
          height: 100%;
        }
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

.product-list-kong {
  width: 100%;
  height: 325px;
  background-color: #fff;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;

  p {
    margin: 0;
    margin-bottom: 20px;
    font-size: 12px;
  }

  :deep(.el-button) {
    height: 28px;
  }
}
</style>
