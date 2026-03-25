<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 11:31:54
 * @FilePath: groupTab.vue
 * @Descripttion: 
-->
<template>
  <div class="sell-card-box">
    <div class="table-list">
      <div class="table-all">
        <header class="action">
          <div class="left">
            <div class="cascader-item">
              <div style="display: flex; align-items: center">
                <el-select size="small" v-model="searchForm.parentId">
                  <el-option v-for="item in options2" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </div>
            </div>
            <div class="cascader-item">
              <el-input v-model="searchForm.name" style="width: 198px" size="small" />
            </div>
            <el-button round size="small">查询</el-button>
            <span style="padding-left: 10px"></span>
            <el-checkbox>精准查询</el-checkbox>
          </div>
        </header>
        <header class="add-product">
          <el-button size="small" round>本页全部添加</el-button>
          <span style="padding-left: 10px">当您在购买或使用关键词之前，请确保选定的关键词中不含有任何违反法律、法规、平台规则和相关协议的内容。</span>
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px">推广评分：指关键词和产品的相关程度以及产 品的信息质量，影响产品展现区域以及排名的
                重要因素之一。 1、推广评分为5星、4星、3星的关键词，表
                示您的推广信息有资格进入主搜索结果页面。 2、推广评分为2星、1星，表示您需要通过更
                换关键词或者优化产品信息来提升推广评分星 级，使其有资格进入主搜索结果页面；推广评
                分的5颗星星全灰，表示该推广信息无法参与 正常投放，您需要为这样的词发布相关的产
                品，或者删除这些关键词。</div>
            </template>
            <span style="display: flex; padding-left: 5px; align-items: center">
              <el-icon size="14px" color="#909399">
                <QuestionFilled />
              </el-icon>
            </span>
          </el-tooltip>
        </header>
        <main class="list">
          <div class="sell-table">
            <el-table ref="tableRef" :data="tableData" style="width: 100%; min-height: 300px" size="small">
              <el-table-column prop="keyWord" label="关键词" width="280">
                <template #default="{ row }">
                  <div class="key-box">
                    <el-button type="text">{{ row.keyWord }}</el-button>
                    <el-button type="text">添加</el-button>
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
                          的重要因素之一。其中，推广评分为5星、4
                          星、3星的关键词，表示推广信息有资格进入
                          主搜索结果页面，且4星、5星代表该关键词点
                          击率较好，而3星词则需要进一步提升点击
                          率；推广评分为2星、1星，表示您需要通过更
                          换关键词或者优化产品信息等方法，提升推广
                          评分星级，使其有资格进入主搜索结果页面；
                          推广评分的5颗星星全灰，表示该推广信息无
                          法参与正常投放，您需要为这样的词添加相 关的产品，或者删除这些关键词。</div>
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
              <el-table-column prop="hotSearch" width="200" sortable label="搜索热度">
                <template #header="{ column }">
                  <div style="display: flex; align-items: center">
                    <span> {{ column.label }}</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px">近30天，该词及相关词在阿里巴巴网站被访客
                          搜索的热度。如mp3的搜索热度包含mp3，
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
                    <el-progress :percentage="row.hotSearch" color="#e6a23c">
                      <span style="opacity: 0">1</span>
                    </el-progress>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="buyRate" width="200" label="购买竞争度">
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
                    <el-progress :percentage="row.buyRate" color="#409eff">
                      <span style="opacity: 0">1</span>
                    </el-progress>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="msgOffer" width="200" label="建议出价">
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
                  <div style="width: 100%">
                    <span>￥{{ row.msgOffer }}</span>
                  </div>
                </template>
              </el-table-column>

              <el-table-column prop="sameWayOffer" width="180" label="同行平均出价">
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
              </el-table-column>
              <el-table-column prop="basePrice" label="市场底价" width="180">
                <template #default="{ row }">
                  <span>￥{{ row.keyWord }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="basePrice" label="近7天曝光量" width="180">
                <template #default="{ row }">
                  <span>￥{{ row.exposureNum }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="clickNum" label="近7天点击量" width="180" />

              <el-table-column prop="averagePrice" label="近7天平均点击价格" width="180" />
              <el-table-column prop="clickRate" label="近7天点击率" width="180" />
            </el-table>
          </div>
          <div class="pagination-box">
            <el-pagination
v-model:current-page="searchForm.pageNo" :page-size="searchForm.pageSize" size="small"
              background next-text="下一页" prev-text="上一页" jumper-text="前往" layout="prev, pager, next,jumper,total"
              :pager-count="1" :total="total" />
          </div>
        </main>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { QuestionFilled } from '@element-plus/icons-vue'
import type { TableInstance } from 'element-plus'
import { page as groupPage } from '@/api/B2B/group/index'
defineProps({
  title: {
    type: String,
    default: ''
  }
})
interface TableList {
  keyWord: string
  hotSearch: number
  buyRate: number
  msgOffer: string
  sameWayOffer: string
  basePrice: string
  exposureNum: string
  clickNum: number
  averagePrice: string
  score: number
  clickRate: string
}
const tableData: TableList[] =[]

const tableRef = ref<TableInstance>()
const searchForm = reactive({
  parentId: '',
  name: '',
  pageNo: 1,
  pageSize: 100
})
const selectValue1 = ref<string>()
const listValue = ref<string[]>()
const total = ref(0)
const options = [
  {
    value: 5,
    label: '1'
  },
  {
    value: 4,
    label: '2'
  },
  {
    value: 3,
    label: '3'
  },
  {
    value: 2,
    label: '4'
  },
  {
    value: 1,
    label: '5'
  },
  {
    value: 0,
    label: '6'
  }
]
const options2 = ref([])
const formatter = computed(() => {
  let ars = []
  let index: number = 0;
  return arr => {
    arr.map(itc => {
      ars.push(itc)
      index++
      if (itc.children?.length > 0) {
        formatter.value(itc.children)
      }
    })
    return ars
  }
})
const groups = computed(() => {
  return (arr) => {
    return arr.map((itc, index) => {
      return { children: groups.value(itc.children, itc), name: itc.name, id: itc.id, sort: itc?.sort ? itc.sort : index, status: itc.status }
    })
  }
})
async function initData() {

  const res = await groupPage(searchForm)
  nextTick(() => {
    let newData = groups.value(res)
    options2.value = isJson(JSON.stringify(formatter.value(newData)))
  })

}
function isJson(val) {
  let str: any = []
  try {
    str = JSON.parse(val)
  } catch {
    str = []
  } finally {
    return str
  }
}
initData()
</script>

<style lang="less">
div {
  box-sizing: border-box;
}

.sell-card-box {
  width: 100%;
  pading: 40px;
  overflow: auto;

  .table-list {
    width: 100%;
    display: flex;

    .table-all {
      width: 100%;
      margin-right: 15px;
      display: inline-block;
      background: #fff;
      padding: 15px;

      .action {
        width: 100%;
        display: flex;
        align-items: center;
        padding-bottom: 10px;
        border-bottom: 1px solid rgb(238, 238, 238);

        .left {
          display: flex;
          align-items: center;

          flex-wrap: wrap;

          .cascader-item {
            width: auto;
            margin-right: 5px;
            padding-bottom: 6px;
            padding-left: 15px;
          }
        }

        .right {
          align-items: center;

          height: 32px;
          width: 100px;
        }
      }

      .add-product {
        height: 43px;
        padding: 5px 0;
        display: flex;
        align-items: center;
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
            background-color: #666;

            img {
              width: 100%;
              height: 100%;
            }
          }
        }

        .sell-table {
          width: 100%;

          .add-table {
            width: 100%;
            margin: 20px 0;
            max-height: 560px;
            overflow: auto;

            .system-box {
              display: flex;
              align-items: center;
            }

            :deep(.el-table .cell) {
              display: flex;
              align-items: center;
            }
          }

          .el-table .cell {
            display: flex;
            align-items: center;

            .key-box {
              width: 100%;
              font-size: 12px;
              display: flex;
              justify-content: space-between;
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
  }
}
</style>
