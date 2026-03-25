<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 11:29:49
 * @FilePath: sellTab.vue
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
                <span> 推广评分</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px"
                      >推广评分：指关键词和产品的相关程度以及产
                      品的信息质量，影响产品展现区域以及排名的 重要因素之一。
                      1、推广评分为5星、4星、3星的关键词，表
                      示您的推广信息有资格进入主搜索结果页面。
                      2、推广评分为2星、1星，表示您需要通过更
                      换关键词或者优化产品信息来提升推广评分星
                      级，使其有资格进入主搜索结果页面；推广评
                      分的5颗星星全灰，表示该推广信息无法参与 正常投放，您需要为这样的词发布相关的产
                      品，或者删除这些关键词。</div
                    >
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
                    <span>：</span>
                  </span>
                </el-tooltip>
                <el-cascader
                  size="small"
                  v-model="selectValue1"
                  :options="options"
                  :props="{ multiple: true }"
                  :show-all-levels="false"
                  placeholder="请选择"
                >
                  <template #default="{ data }">
                    <div>
                      <el-rate v-model="data.value" disabled text-color="#ff9900" />
                    </div>
                  </template>
                </el-cascader>
              </div>
            </div>
            <div class="cascader-item">
              <div style="display: flex; align-items: center">
                <span> 推荐理由</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 500px"
                      >综合推荐词包含了全网有一定买家搜索量，且跟您相关性较好的所有关键词。综合推荐默认按搜索热度排序，您可以通过自身
                      的业务策略筛选自己需要的关键词
                      网站热门词，是在与您有一定相关性的推词基础上，选取有一定网站买家搜索热度的关键词推荐
                      高转化词，是在与您有一定相关性的推词基础上，选取在网站上给卖家带来过较好点击转化的关键词
                      低成本词，是在与您有一定相关性的推词基础上，选取当前网站竞争度还不高的蓝海词
                      同行推词，是依据您的产品发布类目，推荐给与您产品相关的同行带来过曝光点击效果的关键词。这些关键词没有提前进行推
                      广评分计算，但您可以通过信息质量优化等形式利用这些关键词
                      我的效果词，是历史上自然搜索、类目搜索等所有渠道给您带来过效果的关键词。建议您通过加入推广来精准控制这些流量
                      新增商机是网站最近7天内出现的买家搜索词，代表最新的买家采购意图</div
                    >
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
                    <span>：</span>
                  </span>
                </el-tooltip>
                <el-select size="small" v-model="reason">
                  <el-option
                    v-for="item in options2"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </div>
            </div>
            <div class="cascader-item">
              <el-input v-model="titles" style="width: 198px" size="small" />
            </div>
            <el-button round size="small">查询</el-button>
            <span style="padding-left: 10px"></span>
            <el-checkbox>精准查询</el-checkbox>
          </div>
        </header>
        <header class="add-product">
          <el-button size="small" plain round @click="handlerAllAdd">本页全部添加</el-button>
          <span style="padding-left: 10px"
            >当您在购买或使用关键词之前，请确保选定的关键词中不含有任何违反法律、法规、平台规则和相关协议的内容。</span
          >
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px"
                >推广评分：指关键词和产品的相关程度以及产 品的信息质量，影响产品展现区域以及排名的
                重要因素之一。 1、推广评分为5星、4星、3星的关键词，表
                示您的推广信息有资格进入主搜索结果页面。 2、推广评分为2星、1星，表示您需要通过更
                换关键词或者优化产品信息来提升推广评分星 级，使其有资格进入主搜索结果页面；推广评
                分的5颗星星全灰，表示该推广信息无法参与 正常投放，您需要为这样的词发布相关的产
                品，或者删除这些关键词。</div
              >
            </template>
            <span style="display: flex; padding-left: 5px; align-items: center">
              <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
            </span>
          </el-tooltip>
        </header>
        <main class="list">
          <div class="sell-table">
            <el-table
              ref="tableRef"
              :data="tableData"
              style="width: 100%; min-height: 300px"
              size="small"
            >
              <el-table-column prop="keyword" label="关键词" width="280">
                <template #default="{ row }">
                  <div class="key-box">
                    <el-button type="text" :disabled="disabledValue(row.keyword)">{{ row.keyword }}</el-button>
                    <el-button type="text" @click="handlerAdd(row.keyword)" :disabled="disabledValue(row.keyword)">添加</el-button>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="reasons" label="推荐理由" width="150" />
              <el-table-column prop="searchHot" width="200" sortable label="搜索热度">
                <template #header="{ column }">
                  <div style="display: flex; align-items: center">
                    <span> {{ column.label }}</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px"
                          >近30天，该词及相关词在阿里巴巴网站被访客
                          搜索的热度。如mp3的搜索热度包含mp3，
                          mp3s的搜索热度总和。热度越高，表示搜索 次数越多。</div
                        >
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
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
              <el-table-column prop="purchaseCompetition" width="200" label="购买竞争度">
                <template #header="{ column }">
                  <div style="display: flex; align-items: center">
                    <span> {{ column.label }}</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px"
                          >指外贸直通车客户针对某关键词参与竞价的激
                          烈程度。蓝色条形图越长，代表同行对该词的
                          关注程度越高、竞争度越激烈。您可以结合关
                          键词竞争度与自己的产品预算情况，侧重选取
                          一些潜在商业价值较高、同行较关注的词作为 关键词参与竞价。</div
                        >
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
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
              <el-table-column prop="priceAvg" width="180" label="建议出价">
                <template #header="{ column }">
                  <div style="display: flex; align-items: center">
                    <span> {{ column.label }}</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px"
                          >建议出价，是网站根据关键词在网站产生转化
                          效果时的位置以及行业出价情况，给您推荐的
                          出价建议。即在此出价下，您可以获得效果的 机会较大。</div
                        >
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
                      </span>
                    </el-tooltip>
                  </div>
                </template>
                <template #default="{ row }">
                  <span>￥{{ row.priceAvg }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="priceAvg" width="180" label="同行平均出价">
                <template #header="{ column }">
                  <div style="display: flex; align-items: center">
                    <span> {{ column.label }}</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px"
                          >同行平均出价，是指同行对某个关键词竞价的
                          平均值。同行平均出价越高，表示同行对该词 的竞价越高</div
                        >
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399"><QuestionFilled /></el-icon>
                      </span>
                    </el-tooltip>
                  </div>
                </template>
                <template #default="{ row }">
                  <span>￥{{ row.priceAvg }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="reservePrice" label="市场底价" width="180">
                <template #default="{ row }">
                  <span>￥{{ row.reservePrice }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="product" label="最优绑定产品" width="180" />

              <el-table-column>
                <template #default>
                  <el-button type="text">
                    <el-icon><Close /> </el-icon>
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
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
        </main>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { QuestionFilled } from '@element-plus/icons-vue'
import type { TableInstance } from 'element-plus'
import {page} from '@/api/B2B/campaign/keyword'
const emits = defineEmits(['submit','submitAll'])
defineProps({
  title: {
    type: String,
    default: ''
  }
})
interface TableList {
  keyWord: string
  reason: string
  hotSearch: number
  buyRate: number
  msgPrice: string
  sameWayOffer: string
  basePrice: string
  product: string
}
const tableData = ref([])
const currentPage = ref<number>(1)
const tableRef = ref<TableInstance>()
  const searchForm = ref({
  pageNo: 1,
  pageSize: 10
})
const total = ref(0)
const reason = ref('')
const titles = ref('')
const selectValue1 = ref<string>()
const selectedArr = ref([])
const listValue = ref<string[]>()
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
const options2 = [
  {
    value: '',
    label: '全部'
  },
  {
    value: '0',
    label: '综合推荐词'
  },
  {
    value: '1',
    label: '网络热门词'
  },
  {
    value: '2',
    label: '高转化词'
  },
  {
    value: '3',
    label: '低成本词'
  },
  {
    value: '4',
    label: '同行推词'
  },
  {
    value: '5',
    label: '我的效果词'
  },
  {
    value: '6',
    label: '新增是上级'
  }
]
const disabledValue = computed(()=>{
  return itc => {
    return selectedArr.value.some(itv => itv == itc)
  }
})
const handlerAdd = (word) =>{
  emits('submit',word)
}
const handlerAllAdd = ()=>{
let strAll = tableData.value.map(itc => {
      return itc.keyword
  })
  emits('submitAll',strAll)
}
const loadData = async () =>{
  const res = await page(searchForm.value)
  tableData.value = res.list
  total.value = res.total
}
const setSelected = (data) => {
  selectedArr.value = data
}
onMounted(async()=>{
  await loadData()
})
defineExpose({
  setSelected
})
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
            padding-left: 10px;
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
              > span {
                padding-left: 3px;
              }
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
    }
  }
}
</style>
