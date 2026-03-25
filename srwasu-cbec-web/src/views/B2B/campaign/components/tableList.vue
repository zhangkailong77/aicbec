<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 17:29:36
 * @FilePath: tableList.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-22 14:43:32
 * @FilePath: tableList.vue
 * @Descripttion: 
-->

<template>
  <el-card class="table-card-box">
    <div class="box">
      <header class="action-box">
        <span class="action-cread"> <el-button @click="handlerCreate" round>新建推广计划</el-button></span>
        <el-button-group class="ml-4">
          <el-button round @click="handlerState('1')">启动</el-button>
          <el-button @click="handlerState('0')">暂停</el-button>
          <el-button @click="handlerState('del')" round>删除</el-button>
        </el-button-group>
        <span style="padding-left: 15px">
          <el-form :inline="true" :model="formInline" class="demo-form-inline">
            <el-form-item label="推广状态">
              <el-select v-model="searchForm.state" placeholder="请选择推广状态" style="width: 196px" clearable>
                <el-option :label="item.title" :value="item.id" v-for="item in stateList" :key="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="">
              <el-input v-model="searchForm.appTilt" placeholder="请输入计划名称" clearable style="width: 290px" />
            </el-form-item>
            <el-form-item>
              <el-button @click="onSearch" color="#409eff" plain round>查询</el-button>
              <el-button type="text" @click="onClear">清除所有筛选</el-button>
            </el-form-item>
          </el-form>
        </span>
      </header>
      <main class="table-box">
        <el-table
v-loading="loading" ref="multipleTableRef" @selection-change="handleSelectionChange" :data="tableData"
          style="width: 100%;min-height: 500px" size="small">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="state" label="状态" width="150px" fixed>
            <template #default="scope">
              <el-dropdown @command="(val) => handlerUpdate('state', val, scope)">
                <span
v-if="scope.row.state == '0'"
                  style="display: flex; font-size: 12px; align-items: center; outline: none">
                  <el-icon :class="{ 'is-loading': stateLoading }">
                    <Loading v-if="stateLoading" />
                    <VideoPause v-else />
                  </el-icon>
                  <span style="padding-left: 10px">暂停</span>
                </span>
                <span style="display: flex; font-size: 12px; align-items: center; outline: none" v-else>
                  <el-icon color="#67C23A" :class="{ 'is-loading': stateLoading }">
                    <Loading v-if="stateLoading" />
                    <VideoPlay v-else />
                  </el-icon>
                  <span style="padding-left: 10px">开始</span>
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item command="1" v-if="scope.row.state == '0'">
                      <span style="display: flex; font-size: 12px; align-items: center; outline: none">
                        <el-icon color="#67C23A">
                          <VideoPlay />
                        </el-icon>
                        <span style="padding-left: 10px">开始</span>
                      </span>
                    </el-dropdown-item>
                    <el-dropdown-item command="0" v-else>
                      <span style="display: flex; font-size: 12px; align-items: center; outline: none">
                        <el-icon>
                          <VideoPause />
                        </el-icon>
                        <span style="padding-left: 10px">暂停</span>
                      </span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
          <el-table-column width="300px" prop="appTilt" label="计划名称" fixed>

            <template #default="{ row }">
              <el-link :underline="false" type="primary" style="font-size: 12px;" v-hover>
                <span @click="handlerDetail(row)">{{ row.appTilt }}</span>
                <input-form v-model:value="row.appTilt" :row="row" name="appTilt" @submit="handlerUpdate" />
              </el-link>
            </template>
          </el-table-column>
          <el-table-column prop="dayBudget" label="每日预算" width="150px" fixed>

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">计划每日的消耗上限，预算最低不得低于100
                      元。例如：计划日预算如果设置为200元，该 计划当日的消耗不会超过200元。</div>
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
              <el-link :underline="false" style="font-size: 12px;" v-hover>
                <span>￥{{ row.dayBudget }}</span>
                <input-form v-model:value="row.dayBudget" :row="row" name="dayBudget" @submit="handlerUpdate" />
              </el-link>
            </template>
          </el-table-column>
          <el-table-column prop="manualBidding" label="出价" width="150px" fixed>

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">系统提供行业智能出价和手动出价两种方式。
                      行业智能出价，将基于行业出价水平、您的预
                      算、流量质量等为您智能调价，并通过机器学
                      习为您获取更多转化效果；手动出价，点击价
                      格=总消耗/总点击量，系统将给出出价建议，
                      并基于您的出价为您智能调整出价。受限于价
                      格限定、流量竞争环境变化等因素，手动设置
                      出价，可能会错失部分高价值流量，优化能力 弱于行业智能出价。</div>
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
              <el-link :underline="false" style="font-size: 12px;" v-hover>
                <span>{{ row.manualBidding ? `￥${row.manualBidding}` : '行业智能出价' }}</span>
                <input-form
v-model:value="row.manualBidding" type="select" :row="row" name="manualBidding"
                  @submit="handlerUpdate" />
              </el-link>
            </template>

          </el-table-column>
          <el-table-column prop="consume" label="今日实时消耗" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">“今日已消耗”为当日美国时间0点到当前的总
                      消耗（含现金，红包，卡券）累计参考值，如
                      当前显示金额超出预算金额，请以单日结算后 呈现的数据报告为准。</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default> ￥0.00</template>
          </el-table-column>
          <el-table-column prop="dayBudgetSwitch" label="周预算" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">周预算功能能够让你动态智能的分配自己的预
                      算，在一周预算不变的情况下，获取更多的流
                      量。举例：例如一周内网站高流量的那几天，
                      如果你当天的预算不足，系统将自动帮你增加
                      日预算的20%，每日最多允许超额扣费20%，
                      但是每周结算金额不超过日预算*7。周预算的 默认周期为周六至下周五（美国时间）共7
                      天。周预算=日预算*7</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">
              <el-dropdown @command="(val) => handlerUpdate('dayBudgetSwitch', val, scope)">
                <span
v-if="scope.row.dayBudgetSwitch == '0'"
                  style="display: flex; font-size: 12px; align-items: center; outline: none">
                  <el-icon>
                    <VideoPause />
                  </el-icon>
                  <span style="padding-left: 10px">暂停</span>
                </span>
                <span style="display: flex; font-size: 12px; align-items: center; outline: none" v-else>
                  <el-icon color="#67C23A">
                    <VideoPlay />
                  </el-icon>
                  <span style="padding-left: 10px">开始</span>
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item command="1" v-if="scope.row.dayBudgetSwitch == '0'">
                      <span style="display: flex; font-size: 12px; align-items: center; outline: none">
                        <el-icon color="#67C23A">
                          <VideoPlay />
                        </el-icon>
                        <span style="padding-left: 10px">开始</span>
                      </span>
                    </el-dropdown-item>
                    <el-dropdown-item command="0" v-else>
                      <span style="display: flex; font-size: 12px; align-items: center; outline: none">
                        <el-icon>
                          <VideoPause />
                        </el-icon>
                        <span style="padding-left: 10px">暂停</span>
                      </span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
          <el-table-column prop="productNum" label="推广中产品数" width="180px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">推广评分大于0星的商品数</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.productNum }}</template>
          </el-table-column>
          <el-table-column prop="keywordsNum" label="推广中关键词数" width="180px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">曝光为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.keywordsNum }}</template>
          </el-table-column>
          <el-table-column prop="exposure" label="曝光量" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">点击为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.exposure }}</template>
          </el-table-column>
          <el-table-column prop="clickVolume" label="点击量" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">点击量/曝光量，为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.clickVolume }}</template>
          </el-table-column>
          <el-table-column prop="clickRate" label="点击率" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">花费为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.clickRate }}</template>
          </el-table-column>
          <el-table-column prop="spend" label="花费" width="150px">

            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">系统提供行业智能出价和手动出价两种方式。
                      行业智能出价，将基于行业出价水平、您的预
                      算、流量质量等为您智能调价，并通过机器学
                      习为您获取更多转化效果；手动出价，点击价
                      格=总消耗/总点击量，系统将给出出价建议，
                      并基于您的出价为您智能调整出价。受限于价
                      格限定、流量竞争环境变化等因素，手动设置
                      出价，可能会错失部分高价值流量，优化能力 弱于行业智能出价。</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>

            <template #default="scope">{{ scope.row.spend }}</template>
          </el-table-column>
        </el-table>
        <div class="pagination-box">
          <el-pagination
v-model:current-page="searchForm.pageNo" @current-change="onSearch"
            :page-size="searchForm.pageSize" background next-text="下一页" prev-text="上一页" jumper-text="前往"
            layout="prev, pager, next,jumper,total" :total="total" />
        </div>
      </main>
    </div>
  </el-card>
</template>

<script lang="ts" setup>
import { get as categoryGet } from '@/api/B2B/inquiry/category'
import { page, update, del } from '@/api/B2B/campaign/index'
import { VideoPause, VideoPlay, QuestionFilled, Loading } from '@element-plus/icons-vue'
import { ElTable, ElMessage, dayjs } from 'element-plus'
import inputForm from './inputForm.vue'
import { useB2bStore } from '@/store/modules/b2b'

const props = defineProps({
  time:{
    type:Array,
    default:()=>[]
  }
})
const emits = defineEmits(['updataTime'])
const store = useB2bStore()
const router = useRouter()
const route = useRoute()

const multipleTableRef = ref<InstanceType<typeof ElTable>>()
// const multipleSelection = ref<TableList[]>([])
const formInline = reactive({
  name: '',
  region: '',
  type: ''
})
const vHover = {
  mounted: (el, binding, vnode) => {
    let dom = el.lastElementChild.lastElementChild
    dom.style = 'display:none;'
    el.onmouseover = () => {
      dom.style = 'display:block;'
    }
    el.onmouseleave = () => {
      dom.style = 'display:none;'
    }
  }
}
const tableData = ref([])
const loading = ref(false)
const stateLoading = ref(false)
const total = ref<number>(0)
const stateList = [
  { id: '', title: '全部' },
  { id: '0', title: '暂停' },
  { id: '1', title: '启用' },
  { id: '2', title: '自动暂停' },
  { id: '3', title: '待投放' },
  { id: '4', title: '投放结束' },

]
const multipleSelection = ref([])
const searchForm = reactive({
  pageNo: 1,
  pageSize: 10,
  state: '',
  appTilt: '',
  beginTime: '',
  endTime: ''
})

// 搜索
const onSearch = async () => {
  await initData()
}
watch(props.time,(oldVal,newVal)=>{
  searchForm.beginTime = props.time[0]
  searchForm.endTime = props.time[1]
},{immediate:true,deep:true})
const initData = async (flag = true) => {
 
  try {
    if (flag) {
      loading.value = true
    }
    const res = await page(searchForm)
    tableData.value = res.list
    total.value = res.total
  } finally {
    loading.value = false

  }

}
// 批量选择
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
// 修改单个状态
const handlerUpdate = async (name, val, record) => {
  let obj = JSON.parse(JSON.stringify(record.row))
  obj[name] = val
  await update([obj])
  record.row[name] = val
  ElMessage({
    type: 'success',
    message: '保存成功'
  })
}
// 批量修改 删除
const handlerState = async (state) => {

  if (multipleSelection.value?.length > 0) {
    let ids = multipleSelection.value.map(itc => itc.id).join(',')
    if (state == 'del') {
      await del({ id: ids })
    } else {
      stateLoading.value = true
      let obj = JSON.parse(JSON.stringify(multipleSelection.value))
      obj.map(itc => {
        itc.state = state
      })

      await update(obj)

      stateLoading.value = false

      ElMessage({
        type: 'success',
        message: '保存成功'
      })
      emits('updataTime',dayjs().format('YYYY-MM-DD HH:mm:ss'))
    }
  } else {
    return ElMessage({
      type: 'warning',
      message: '请至少选择一项'
    })
  }



}
const handlerCreate = () => {
  console.log(route, 'route---')
  router.push('/b2b/createCampaign')
}

const onClear = async () => {
  searchForm.pageNo = 1
  searchForm.pageSize = 10
  searchForm.state = ''
  searchForm.appTilt = ''
  await initData()
}
const handlerDetail = (record) => {
  localStorage.setItem('createCampaign', JSON.stringify(record))
  router.push(`/b2b/campaignDetails?id=${record.id}`)

}
function sellCascaderData(data) {
  const result = [];
  const max = 10
  function traverse(node) {

    if (!node.children || node.children.length === 0) {
      result.push(JSON.parse(JSON.stringify(node)));
    } else {
      node.children.forEach((child) => {
        if (result.length < max) {
          traverse(child);
        }
      });
    }

  }
  data.forEach((node) => {
    if (result.length < max) {
      traverse(node);
    }

  });

  return result;
}
const loadData = (time) => {
  initData()
  categoryGet({
    keywords: '',
    level: 2
  }).then(res => {
    store.setAllIndustry(res)
    // console.log(sellCascaderData(res))
    store.setSellIndustry(sellCascaderData(res))
  })
}
const updataData = (times) => {
  searchForm.beginTime = times[0]
  searchForm.endTime = times[1]
  initData()
}
loadData()
defineExpose({updataData})
</script>

<style scoped lang="less">
.table-card-box {
  .box {
    width: 100%;

    .action-box {
      width: 100%;
      height: 50px;
      box-sizing: border-box;
      padding: 10px;
      margin-bottom: 10px;
      display: flex;

      .action-cread {
        :deep(.el-button) {
          border: 1px solid rgb(16, 71, 245);
          color: rgb(16, 71, 245);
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
