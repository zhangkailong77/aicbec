<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 11:35:07
 * @FilePath: keyWord.vue
 * @Descripttion: 
-->
<template>
  <div class="key-word">
    <div class="box">
      <header class="action-box">
        <span style="padding-left: 15px" class="btn-bottom">
          <el-form label-suffix=":" :inline="true" :model="searchForm" class="demo-form-inline">
            <el-form-item label="推广状态">
              <el-select v-model="searchForm.status" placeholder="推广状态" style="width: 96px; height: 30px" clearable>
                <el-option :label="item.label" :value="item.value" :key='index' v-for="(item, index) in statusList" />
              </el-select>
            </el-form-item>
            <el-form-item label="推广评分">
              <el-cascader
size="small" v-model="formInline.rate" :options="options" :props="{ multiple: true }"
                :show-all-levels="false" placeholder="请选择">
                <template #default="{ data }">
                  <div>
                    <el-rate v-model="data.value" disabled text-color="#ff9900" />
                  </div>
                </template>
              </el-cascader>
            </el-form-item>
            <el-form-item label="近1小时排名">
              <el-select v-model="formInline.rank" placeholder="推广状态" style="width: 96px; height: 30px" clearable>
                <el-option :label="item.label" :value="item.value" :key="index" v-for="(item, index) in rankList" />
              </el-select>
            </el-form-item>
            <el-form-item label="">
              <el-input v-model="searchForm.keyword" placeholder="" clearable style="width: 290px; height: 30px" />
            </el-form-item>
            <el-form-item>
              <el-button @click="handlerSearch" type="primary" plain round>查询</el-button>
              <span style="padding: 0 20px">
                <el-checkbox v-model="searchForm.flag" true-label="0" false-label="1">精准查询</el-checkbox>
              </span>
              <el-button type="text" @click="onClear">清除所有筛选</el-button>
            </el-form-item>
          </el-form>
        </span>
        <div class="btn-top">
          <span class="action-cread">
            <el-space direction="horizontal" alignment="start" :size="15">
              <el-button @click="handlerAddKeyWord" type="primary" plain round>
                添加关键词
              </el-button>
              <el-button plain round @click="handlerOffer"> 批量出价 </el-button>
              <el-button disabled plain round> 批量加入词管理 </el-button>
              <el-button-group class="ml-4">
                <el-button round @click="handlerAction('1')">启动</el-button>
                <el-button @click="handlerAction('0')">暂停</el-button>
                <el-button round @click="handlerAction('del')">删除</el-button>
              </el-button-group>
            </el-space>
          </span>
        </div>
      </header>
      <main class="table-box">
        <el-table
ref="multipleTableRef" @selection-change="selectionChange" v-loading="loading" :data="tableData"
          style="width: 100%; min-height: 500px" size="small">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="state" label="状态" width="150px" fixed>
            <template #default="scope">

              <span
v-if="scope.row.state == '1'"
                style="display: block; width: 10px; height: 10px; background-color: rgb(28 193 28); border-radius: 50%;"></span>
              <span v-else style="display: flex;">
                <span
                  style="display: block; width: 3px; height: 10px; margin-right: 3px; background-color: rgb(142 159 168);"></span>
                <span style="display: block; width: 3px; height: 10px; background-color: rgb(142 159 168);"></span>
              </span>
            </template>
          </el-table-column>
          <el-table-column width="300px" prop="keyword" label="关键词" fixed />

          <el-table-column prop="offer" label="出价" width="150px" fixed>
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">在同时命中您的自选关键词和溢价人群（或地
                      域）的情况下，溢价会在关键词出价基础上生
                      效，最终扣费可能超出您的计划出价乘以溢价</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <span>{{ `￥${(Math.random() * 100).toFixed(2)}` }}</span>
          </el-table-column>
          <el-table-column prop="sameaWay" label="同行平均出价" sortable width="240px">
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
            <span>{{ `￥${(Math.random() * 100).toFixed(2)}` }}</span>
          </el-table-column>
          <el-table-column prop="rank1Hours" label="近1小时最佳排名" width="180px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">近1小时最佳排名：过去一整个小时内，在 PC、无线、多语言等搜索列表获取到的最佳
                      排名，该排名仅表示您曾在搜索列表得到过该 名次，但不代表您一直是该名次。</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="{ $index }">
              <span>{{ $index + 1 }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="rank24Hours" label="24小时排名分布" width="180px">
            <template #default="{ $index }">
              <span>{{ $index + 1 }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="productNum" label="推广产品数" width="150px">
            <span>{{ `￥${(Math.random() * 100).toFixed(0)}` }}</span>

          </el-table-column>
          <el-table-column prop="score" label="推广评分" sortable width="200">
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
            <div class="system-box">
              <el-rate disabled text-color="#ff9900" />
            </div>
          </el-table-column>
          <el-table-column prop="buyRace" label="购买竞争度" sortable width="180px">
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
            <span>{{ (Math.random() * 100).toFixed(0) }}</span>
          </el-table-column>
          <el-table-column prop="buyRace" label="搜索热度" sortable width="180px">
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
            <span>{{ (Math.random() * 100).toFixed(0) }}</span>

          </el-table-column>
          <el-table-column prop="exposureNum" label="曝光量" sortable width="180px">
            <span>{{ (Math.random() * 100).toFixed(0) }}</span>
          </el-table-column>
          <el-table-column prop="clickNum" label="点击量" sortable width="150px">
            <span>{{ (Math.random() * 100).toFixed(0) }}</span>

          </el-table-column>
          <el-table-column prop="clickRate" label="点击率" sortable width="150px">
            {{ (Math.random() * 100).toFixed(2) }}%
          </el-table-column>
          <el-table-column prop="spend" label="花费" sortable width="150px">
            {{ (Math.random() * 100).toFixed(2) }}
          </el-table-column>
        </el-table>
        <div class="pagination-box">
          <el-pagination
v-model:current-page="currentPage" :page-size="10" background next-text="下一页" prev-text="上一页"
            jumper-text="前往" layout="prev, pager, next,jumper,total" :total="total" />
        </div>
      </main>
    </div>
  </div>
  <key-word-drawer v-model:drawer="visiableDrawer" v-if="visiableDrawer" @refsh="refsh" :data="tableData" />
  <offer-dialog v-model:visiable="visiable" />
</template>
<script lang="ts" setup>
import keyWordDrawer from './keyWordDrawer.vue'
import offerDialog from './offerDialog.vue'
import { QuestionFilled } from '@element-plus/icons-vue'
import { ElTable } from 'element-plus'
import { get as keyWordGet, del as keyWordDel, update as keyWordUpdate } from '@/api/B2B/campaign/keyword'

const route = useRoute()
const multipleTableRef = ref<InstanceType<typeof ElTable>>()
// const multipleSelection = ref<TableList[]>([])
const formInline = reactive({
  name: '',
  region: '',
  type: '',
  rank: '',
  rate: '',
  productName: '',
  precise: false
})
const searchForm = reactive({
  id: route.query.id,
  status: '',
  keyword: '',
  flag: ''
})
const tableData = ref([])
const total = ref(0)
const loading = ref(false)
const rankList = ref<Array<{ label: string; value: string }>>([
  {
    label: '全部',
    value: 'all'
  },
  {
    label: '第1名',
    value: '1'
  },
  {
    label: '第2名',
    value: '2'
  },
  {
    label: '第3名',
    value: '3'
  },
  {
    label: '第4名',
    value: '4'
  },
  {
    label: '第5名',
    value: '5'
  },
  {
    label: '其他',
    value: 'other'
  }
])
const tableSection = ref([])
const currentPage = ref<number>(1)

const visiableDrawer = ref<boolean>(false)
const visiable = ref<boolean>(false)
const selectionChange = (val) => {
  tableSection.value = val
}
// 删除数据 修改状态 
const handlerAction = async (type) => {
  if (type == 'del') {
    let ids = tableSection.value.map(itc => itc.id).join(',')
    await keyWordDel({ id: ids })
  } else {
    if (tableSection.value.length == 0) {
      return ElMessage({
        type: 'warning',
        message: '请至少选择一项'
      })
    }
    const obj = JSON.parse(JSON.stringify(tableSection.value))
    obj.map(itc => {
      itc.state = type
    })
    await keyWordUpdate(obj)
  }
  await initData()
  ElNotification({
    type: 'success',
    title: '操作成功'
  })
}
const handlerAddKeyWord = () => {
  visiableDrawer.value = true
}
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
const statusList = [
  {
    label: '全部',
    value: ''
  },
  {
    label: '开始',
    value: '1'
  },
  {
    label: '暂停',
    value: '0'
  }
]

const handlerOffer = () => {
  visiable.value = true
}
// 初始化关键词列表
const initData = async () => {
  loading.value = true

  const res = await keyWordGet(searchForm)
  loading.value = false

  tableData.value = res
  total.value = res.length
}
const refsh = (val) => {
  if (val) {
    initData()
  }
}
onMounted(() => {
  initData()
})
</script>
<style scoped lang="less">
.key-word {
  width: 100%;

  .box {
    width: 100%;

    .action-box {
      width: 100%;
      box-sizing: border-box;
      padding: 10px;
      margin-bottom: 10px;

      .btn-bottom {
        height: 50px;

        width: 100%;
        display: flex;

        :deep(.demo-form-inline .el-form-item__label) {
          font-size: 12px;
          color: #999;
        }

        :deep(.el-input),
        :deep(.el-select) {
          font-size: 12px;
        }
      }

      :deep(.el-button) {
        height: 28px;
      }
    }

    .table-box {
      .video-item {
        display: flex;
        align-items: center;
        font-size: 12px;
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

    .pagination-box {
      width: 100%;
      padding-top: 5px;

      :deep(.el-pagination__total) {
        flex: 1;
        display: flex;
        justify-content: flex-end;
      }
    }
  }
}
</style>
