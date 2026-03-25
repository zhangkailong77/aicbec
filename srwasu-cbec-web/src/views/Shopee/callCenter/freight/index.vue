<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:37:52
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-03 17:56:04
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div style="min-width: 1280px">
    <div class="call-freight-index">
      <section-table title="促销列表" :tablist="tabsList" v-model:tab="activeName">
        <template #create>
          <el-space direction="vertical">
            <el-link :icon="Van" type="primary">Shopee促销</el-link>
            <el-button color="#ee4d2d" :icon="Plus" @click="handlerCreate">创建运费促销</el-button>
          </el-space>
        </template>
        <el-table :data="tableData" style="max-width: 100%" fit v-loading="loading">
          <el-table-column prop="name" label="运费促销名称" width="180" />
          <el-table-column prop="chanel" label="运送渠道" show-overflow-tooltip>
            <template #default="{ row }">
              <p class="avatar-item"
                ><span class="avatar">D</span
                ><span
                  style="
                    width: calc(100% - 30px);
                    overflow: hidden;
                    text-overflow: ellipsis;
                    white-space: nowrap;
                  "
                  >{{ row.chanel }}</span
                ></p
              >
            </template>
          </el-table-column>
          <el-table-column prop="freight" label="运费" width="260">
            <template #default="{ row }">
              {{ freightCom(row?.value) }}
            </template>
          </el-table-column>
          <el-table-column prop="budget" label="预算：" width="180">
            <template #default="{ row }">
              <p>总共: 无限：</p>
              <p>已用：{{ row.discountBudget == 1 ? row.discountValue : '0.00' }}</p>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="130">
            <template #default="{ row }">
              <span :class="['active', activeTypeCom(row.status)?.status]">{{
                activeTypeCom(row.status)?.title
              }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="during" label="活动期间" width="300">
            <template #default="{ row }">
              <span v-if="row.during == 1">{{ row.beginTime }}-{{ row.endTime }}</span>
              <span v-else>没有限时</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" fixed="right" width="80">
            <template #default="{ row }">
              <p :key="indes" v-for="(item, indes) in actionCom([1, 4, 7], row)">
                <el-link
                  @click="handlerAction({ row, type: item.type })"
                  :underline="false"
                  type="primary"
                  >{{ item?.text }}</el-link
                >
              </p>
            </template>
          </el-table-column>
        </el-table>
        <template #more>
          <span>设置运费促销将为您商店吸引更多买家！</span>
          <el-link :underline="false" type="primary">了解更多</el-link>
        </template>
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
import { tabsList, freightRecord, actionList } from '../common'
import { freightPage, freightDelete } from '@/api/shopee/callCenter/freight'

import sectionTable from '../components/sectionTable.vue'
import { Plus, Van } from '@element-plus/icons-vue'

const router = useRouter()
const activeName = ref(0)
const loading = ref(false)
const total = ref(0)
const formData = reactive<{ status: string; pageNo: number; pageSize: number }>({
  status: '',
  pageNo: 1,
  pageSize: 10
})
const tableData = ref([])
const activeTypeCom = computed(() => {
  return (type) => {
    return freightRecord.tableState.find((itc) => itc.type == type)
  }
})
// 创建
const handlerCreate = () => {
  router.push('/shopee/callCenter/freight/freightEditer?way=create')
}
const freightCom = computed(() => {
  return (record) => {
    let arr = JSON.parse(record)
    let obj = arr[0]
    let str = ''
    if (obj?.discountBudget == 1) {
      str = `购买 RM${obj?.minMoney}, 免运费`
    } else {
      str = `购买 RM${obj?.minMoney}, 运费减免RM${obj?.subsidy}`
    }
    return str
  }
})
const actionCom = computed(() => {
  return (arr: number[] = [], record) => {
    let arrs: { type: string | number; text: string }[] = []
    actionList.map((itc) => {
      if (arr.includes(Number(itc.type))) {
        arrs.push(itc)
      }
    })
    return arrs.filter((itv) => {
      return itv;
      // if (itv.type == 7) {
      //   if (record.status == 2) {
      //     return true
      //   } else {
      //     return false
      //   }
      // } else {
      //   return true
      // }
    })
  }
})
const handlerAction = ({ row, type }) => {
  switch (type * 1) {
    case 1:
      router.push(`/shopee/callCenter/freight/freightEditer?way=detail&id=${row.id}`)
      break
    case 2:
      break
    case 3:
      break
    case 4:
      // share.value = true
      break

    case 5:
      break
    case 6:
      break
    case 7:
      ElMessageBox.confirm('确认删除该条信息', '提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(async () => {
          await freightDelete({ id: row.id })
          await ElMessage.success('删除成功')
          await loadTableData()
        })
        .catch(() => {})
      break
    default:
      break
  }
}
const loadTableData = async () => {
  loading.value = true
  const res = await freightPage(formData)
  loading.value = false

  tableData.value = res.list
  total.value = res.total
}
const handleCurrentChange = (val) => {
  console.log(val)
}

watch(
  activeName,
  (newVal) => {
    formData.status = newVal + ''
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

.call-freight-index {
  display: flex;
  width: 100%;
  max-width: 1640px;
  min-width: 1026px;
  min-height: calc(100vh - 75px - 72px);
  margin: 0 auto;
  // background-color: #fff;
  flex-direction: column;

  .avatar-item {
    display: flex;
    overflow: hidden;
  }

  .avatar {
    display: flex;
    width: 20px;
    height: 20px;
    margin-right: 8px;
    overflow: hidden;
    font-size: 16px;
    font-weight: 700;
    line-height: 20px;
    color: #fff;
    text-align: center;
    vertical-align: middle;
    background-color: #ee4d2d;
    border-radius: 50%;
    justify-content: center;
    align-items: center;
  }

  .shadow {
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);
  }

  .default {
    color: #666;
    background-color: #eee;
  }

  .danger {
    color: #ee4d2d;
    background-color: #fff1f0;
  }

  .success {
    color: #5c7;
    background-color: #eaf9ef;
  }
}
</style>
