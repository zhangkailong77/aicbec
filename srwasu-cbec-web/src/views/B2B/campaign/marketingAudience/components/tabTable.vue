<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-08 16:28:24
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\marketingAudience\components\tabTable.vue
 * @Descripttion: 
-->

<template>
  <div class="tab-table-box">
    <header class="tabs" v-if="tabs.length">
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane :label="item.text" :name="item.id" :key="item.id" v-for="item in tabs" />
      </el-tabs>
    </header>
    <div class="table-box">
      <el-table border :data="tableData" :height="340" style="width: 100%;">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="名称">
          <template #default="{ row }">
            <div style="display: flex; align-items: center">
              <span> {{ row.name }}</span>
              <el-tooltip class="box-item" effect="light" placement="bottom">
                <template #content>
                  <div style="max-width: 250px">{{ row.name }}</div>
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
        <el-table-column prop="estimateNum" label="潜在数量预估" width="183">
          <template #header="{ column }">
            <div style="display: flex; align-items: center">
              <span> {{ column.label }}</span>
              <el-tooltip class="box-item" effect="light" placement="bottom">
                <template #content>
                  <div style="max-width: 250px">潜在数量预估指：近180天内，该人群标签对 应的买家数量</div>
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

        <el-table-column prop="inclination" label="倾斜度" width="183">
          <template #header="{ column }">
            <div style="display: flex; align-items: center">
              <span> {{ column.label }}</span>
              <el-tooltip class="box-item" effect="light" placement="bottom">
                <template #content>
                  <div style="max-width: 250px">倾斜度越高的人群，竞争优势越大。</div>
                </template>
                <span style="padding-top: 5px; padding-left: 5px">
                  <el-icon size="14px" color="#909399">
                    <QuestionFilled />
                  </el-icon>
                </span>
              </el-tooltip>
            </div>
          </template>
          <template #default="{ row }">
            <el-input v-model="row.inclination" placeholder="Please input">
              <template #append>%</template>
            </el-input>
          </template>
        </el-table-column>

        <el-table-column prop="inclinatMsg" label="倾斜建议" width="183">
          <template #header="{ column }">
            <div style="display: flex; align-items: center">
              <span> {{ column.label }}</span>
              <el-tooltip class="box-item" effect="light" placement="bottom">
                <template #content>
                  <div style="max-width: 250px">系统基于该标签投放价值、行业竞价情况等数 据综合为您计算</div>
                </template>
                <span style="padding-top: 5px; padding-left: 5px">
                  <el-icon size="14px" color="#909399">
                    <QuestionFilled />
                  </el-icon>
                </span>
              </el-tooltip>
            </div>
          </template>
          <template #default="{ row }">
            <span>{{ row.inclinatMsg }}%</span>
          </template>
        </el-table-column>
        <el-table-column prop="reason" label="推荐理由" width="183">
          <template #header="{ column }">
            <div style="display: flex; align-items: center">
              <span> {{ column.label }}</span>
              <el-tooltip class="box-item" effect="light" placement="bottom">
                <template #content>
                  <div style="max-width: 250px">系统基于同行竞价情况、标签效果等为您推荐 同行热门标签、系统精选标签等</div>
                </template>
                <span style="padding-top: 5px; padding-left: 5px">
                  <el-icon size="14px" color="#909399">
                    <QuestionFilled />
                  </el-icon>
                </span>
              </el-tooltip>
            </div>
          </template>
          <template #default="{ row }">
            <el-text type="warning">{{ row.reason }}</el-text>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>
<script setup lang="ts">
import { QuestionFilled } from '@element-plus/icons-vue'
interface TableList {
  name: string
  estimateNum: string
  inclination: number
  inclinatMsg: number
  reason: string
}
defineProps({
  tabs: {
    type: Array,
    default: () => []
  }
})
const activeName = ref<string | number>()
const tableData: TableList[] = [
  {
    name: '访问过本店铺产品的买家',
    estimateNum: '＜10000 人',
    inclination: 153,
    inclinatMsg: 153,
    reason: '系统精选'
  },
  {
    name: '本店问鼎曝光买家?',
    estimateNum: '＜10000 人',
    inclination: 166,
    inclinatMsg: 166,
    reason: '系统精选'
  },
  {
    name: '中高MOQ偏好买家',
    estimateNum: '> 1000000 人',
    inclination: 146,
    inclinatMsg: 146,
    reason: '行业热门'
  },
  {
    name: '高回复效率买家',
    estimateNum: '> 1000000 人',
    inclination: 144,
    inclinatMsg: 144,
    reason: '新增标签'
  },
  {
    name: '平台老客',
    estimateNum: '> 1000000 人',
    inclination: 150,
    inclinatMsg: 150,
    reason: '新增标签'
  },
  {
    name: '高回访买家',
    estimateNum: '> 1000000 人',
    inclination: 145,
    inclinatMsg: 145,
    reason: '新增标签'
  },
  {
    name: '潜在交易买家',
    estimateNum: '> 1000000 人',
    inclination: 145,
    inclinatMsg: 145,
    reason: '系统精选'
  },
  {
    name: '偏好RTS商品买家',
    estimateNum: '> 1000000 人',
    inclination: 145,
    inclinatMsg: 145,
    reason: '系统精选'
  },
]

</script>
<style lang="less" scoped>
.tab-table-box {
  width: 100%;

  .table-box {
    width: 100%;
  }

  :deep(.el-tabs__nav-wrap::after) {
    background: transparent;
  }
}
</style>
