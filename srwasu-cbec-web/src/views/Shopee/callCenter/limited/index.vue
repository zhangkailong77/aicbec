<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:37:52
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-03 10:39:11
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div style="min-width: 1280px">
    <div class="call-limited-index">
      <section-header :data="limitedRecord.indicatorsList" title="我的商店限时优惠表现">
        <template #more>
          <el-link :underline="false" type="primary"
            >更多 <el-icon> <ArrowRight /> </el-icon
          ></el-link>
        </template>
      </section-header>
      <section-table title="促销列表" :tablist="tabsList" v-model:tab="activeName">
        <template #create>
          <el-button color="#ee4d2d" :icon="Plus" @click="handlerCreate">创建</el-button>
        </template>
        <template #more>
          <span>创建商店的限时选购, 提高销售！</span>
          <el-link :underline="false" type="primary">了解更多</el-link>
        </template>
        <template #search>
          <el-space :size="16">
            <span class="search-txt">时段</span>
            <el-date-picker
              v-model="time"
              value-format="YYYY-MM-DD HH:mm:ss"
              type="daterange"
              range-separator="至"
              start-placeholder="开始时间"
              end-placeholder="结束时间"
              @change="loadTableData"
            />
          </el-space>
        </template>
        <el-table :data="tableData" class="limit-table-index" v-loading="loading">
          <el-table-column prop="time" label="时段">
            <template #default="{ row }">
              <strong>{{ timeCom(row) }}</strong>
            </template>
          </el-table-column>
          <el-table-column prop="limitedOpen" label="商品" width="220">
            <template #default>
              <p class="table-tip-1"
                >为限时选购开启：<span>{{ 0 }}</span></p
              >
              <p class="table-tip-2"
                >剩余限额： <span>{{ Number(Math.random() * 10).toFixed(0) }}</span></p
              >
            </template>
          </el-table-column>
          <el-table-column prop="setNum" label="已设定提醒的数量：" width="200">
            <template #default="{ row }">
              {{ row?.setNum || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="clickNum" label="商品的点击数/浏览数" width="180">
            <template #default="{ row }">
              {{ row?.clickNum || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="180">
            <template #default="{ row }">
              <span :class="['active', activeTypeCom(row.status)?.status]">{{
                activeTypeCom(row.status)?.title
              }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="open" label="开启/关闭" width="180">
            <template #default="{ row }">
              <el-switch v-model="row.open" disabled :active-value="0" :inactive-value="1" />
            </template>
          </el-table-column>

          <el-table-column label="操作" width="180">
            <template #default="{ row }">
              <p :key="indes" v-for="(item, indes) in actionCom(row)">
                <el-link
                  :underline="false"
                  @click="handlerAction({ row, type: item.value })"
                  type="primary"
                  >{{ item?.label }}</el-link
                >
              </p>
            </template>
          </el-table-column>
        </el-table>
        <template #footer>
          <el-pagination
            v-model:current-page="formData.pageNo"
            v-model:page-size="formData.pageSize"
            layout=" prev, pager, next, jumper, ->"
            :total="total"
            @current-change="handleCurrentChange"
          />
        </template>
      </section-table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { activityPage, activityDelete } from '@/api/shopee/callCenter/discount'

import sectionTable from '../components/sectionTable.vue'
import { Plus, ArrowRight } from '@element-plus/icons-vue'

import sectionHeader from '../components/sectionHeader.vue'
import { limitedRecord, tabsList,tableState } from '../common'
const router = useRouter()
const activeName = ref('0')
const loading = ref(false)
const time = ref('')

const total = ref(0)
const formData = reactive({
  beginTime: '',
  endTime: '',
  type: 3,
  status: '0',
  pageNo: 1,
  pageSize: 10
})
const actionBtn = [
  {
    label: '详情',
    value: '0'
  },
  {
    label: '复制',
    value: '1'
  },
  {
    label: '数据',
    value: '2'
  },
  {
    label: '删除',
    value: '3'
  }
]
const tableData = ref([])
// computed
const actionCom = computed(() => {
  return (record) => {
    return actionBtn.filter((itv) => {
      if (itv.value == '3') {
       
        return true;
      } else {
        return true;
      }
    });
  };
});

const timeCom = computed(() => {
  return (record) => {
    let start = record.beginTime.split(' ')
    let end = record.endTime.split(' ')
    return `${start[0]} ${start[1]} - ${end[1]}`
  }
})
const activeTypeCom = computed(() => {
  return (type) => {
    return tableState.find((itc) => itc.type == type)
  }
})

// function
const handleCurrentChange = (val) => {
  loadTableData()
}
const handlerAction = ({ row, type }) => {
  if (type * 1 == 3) {
    ElMessageBox.confirm('确认删除该条信息', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
      .then(async () => {
        await activityDelete({ id: row.id })
        await ElMessage.success('删除成功')
        await loadTableData()
      })
      .catch(() => {})
  }else if(type * 1 == 0){
    router.push(`/shopee/callCenter/limited/limitedEditer?way=detail&id=${row.id}`)
  }
}
// 创建
const handlerCreate = () => {
  router.push('/shopee/callCenter/limited/limitedEditer?way=create')
}

const loadTableData = async () => {
  loading.value = true
  if (time.value) formData.beginTime = time.value ? time.value[0] : ''
  formData.endTime = time.value ? time.value[1] : ''
  const res = await activityPage(formData)
  loading.value = false

  tableData.value = res.list
  total.value = res.total
}

watch(
  activeName,
  (newVal,) => {
    formData.status = newVal
    loadTableData()
  },
  {
    deep: true,
    immediate: true
  }
)
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.call-limited-index {
  display: flex;
  width: 100%;
  max-width: 1640px;
  min-width: 1026px;
  min-height: calc(100vh - 75px - 72px);
  margin: 0 auto;
  // background-color: #fff;
  flex-direction: column;

  .shadow {
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);
  }

  .limit-table-index {
    font-size: 14px;
    color: #333;

    .table-tip-1 {
      span {
        color: #ee4d2d;
      }
    }

    .table-tip-2 {
      margin-top: 4px;
      color: #999;
    }

    .default {
      color: #666;
      background-color: #eee;
    }

    .success {
      color: #5c7;
      background-color: #eaf9ef;
    }

    .danger {
      color: #ee4d2d;
      background-color: #fff1f0;
    }
  }
}
</style>
