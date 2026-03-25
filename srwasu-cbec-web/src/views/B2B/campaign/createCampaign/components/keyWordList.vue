<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-08 11:23:54
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\createCampaign\components\keyWordList.vue
 * @Descripttion: 
-->
<template>
  <div class="key-word-box" v-if="tableData?.length > 0">
    <header class="add-key">
      <!-- <el-button type="primary" plain round size="large" @click="openDrawer"> 添加产品</el-button> -->
      <main class="add-table">
        <el-table ref="tableRef" :data="tableData" style="width: 100%" size="small">
          <el-table-column prop="keyWord" label="关键词" width="180">
            <template #default="{ row }">
              <div class="key-box">
                <span>{{ row.keyword }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="score" label="推广评分" sortable width="150">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">推广评分是指关键词和产品的相关程度以及产
                      品的信息质量，是影响产品展现区域以及排名
                      的重要因素之一。其中，推广评分为5星、4 星、3星的关键词，表示推广信息有资格进入
                      主搜索结果页面，且4星、5星代表该关键词点 击率较好，而3星词则需要进一步提升点击
                      率；推广评分为2星、1星，表示您需要通过更
                      换关键词或者优化产品信息等方法，提升推广
                      评分星级，使其有资格进入主搜索结果页面；
                      推广评分的5颗星星全灰，表示该推广信息无 法参与正常投放，您需要为这样的词添加相
                      关的产品，或者删除这些关键词。</div>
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
              <div class="system-box">
                <el-rate v-model="row.score" disabled text-color="#ff9900" />
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="priceAvg" label="我的出价" width="180">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">完成计划创建后，您可以到计划详情页随时调 整关键词出价</div>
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
              <div class="key-box">
                <span>¥{{ row.priceAvg }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="hotSearch" sortable label="搜索热度">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">近30天，该词及相关词在阿里巴巴网站被访客 搜索的热度。如mp3的搜索热度包含mp3，
                      mp3s的搜索热度总和。热度越高，表示搜索 次数越多。</div>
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
              <div style="width: 100%">
                <el-progress :percentage="row.searchHot" color="#e6a23c">
                  <span style="opacity: 0">1</span>
                </el-progress>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="reservePrice" label="同行平均出价">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">同行平均出价，是指同行对某个关键词竞价的
                      平均值。同行平均出价越高，表示同行对该词 的竞价越高</div>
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
              <div class="key-box">
                <span>¥{{ row.reservePrice }}</span>
              </div>
            </template>
          </el-table-column>

          <el-table-column prop="buyRate" label="购买竞争度">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">指外贸直通车客户针对某关键词参与竞价的激
                      烈程度。蓝色条形图越长，代表同行对该词的
                      关注程度越高、竞争度越激烈。您可以结合关
                      键词竞争度与自己的产品预算情况，侧重选取
                      一些潜在商业价值较高、同行较关注的词作为 关键词参与竞价。</div>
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
              <div style="width: 100%">
                <el-progress :percentage="row.purchaseCompetition" color="#409eff">
                  <span style="opacity: 0">1</span>
                </el-progress>
              </div>
            </template>
          </el-table-column>

          <el-table-column prop="reservePrice" label="建议出价">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">建议出价，是网站根据关键词在网站产生转化
                      效果时的位置以及行业出价情况，给您推荐的
                      出价建议。即在此出价下，您可以获得效果的 机会较大。</div>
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
              <div class="key-box">
                <span>¥{{ row.reservePrice }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column>
            <template #default="{ row }">
              <el-button type="text" @click="delKeywords(row)">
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
  <div class="key-word-kong" v-else>
    <p>您可为特定关键词设置出价，更精准地获取目标流量</p>
    <el-button round type="primary" plain size="large" @click="openDrawer"> 添加关键词</el-button>
  </div>
  <key-word-drawer v-model:drawer="visiable" @select="getKeywordsList" :list="tableData" />
</template>
<script lang="ts" setup>
import keyWordDrawer from './keyWordDrawer.vue'
import type { TableInstance } from 'element-plus'
import { Warning, QuestionFilled, Close } from '@element-plus/icons-vue'

const props = defineProps({
  list: {
    type: Array,
    default: () => [1]
  }
})


watch(() => props.list, (val) => {
  console.log('keyword:', val)
  tableData.value = val
})

const tableRef = ref<TableInstance>()
const visiable = ref<boolean>(false)
const openDrawer = () => {
  visiable.value = true
}

const tableData = ref<any[]>([])
const getKeywordsList = (val: any) => {
  console.log(val)
  tableData.value = val
}

const delKeywords = (row: any) => {
  const index = tableData.value.findIndex((item) => item.id === row.id)
  tableData.value.splice(index, 1)
}

defineExpose({
  tableData
})
</script>
<style lang="less" scoped>
.key-word-box {
  width: 100%;
  background-color: #fff;

  .add-key {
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

    .key-box {
      font-size: 12px;
      display: flex;
      align-items: center;

      .product-img {
        width: 38px;
        height: 38px;
        background-color: #666;
      }

      >span {
        padding-left: 3px;
      }
    }

    .system-box {
      display: flex;
      align-items: center;
    }

    :deep(.el-table .cell) {
      display: flex;
      align-items: center;
    }
  }
}

.key-word-kong {
  width: 100%;
  height: 105px;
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
