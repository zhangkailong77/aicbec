<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:37:52
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 09:39:49
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div style="min-width: 1280px">
    <div class="call-discount-index">
      <section-table title="促销列表" :tablist="tabsList" v-model:tab="activeName">
        <template #create>
          <el-button color="#ee4d2d" :icon="Plus" @click="handlerCreate"
            >创建我的折扣活动</el-button
          >
        </template>
        <template #search>
          <el-space :size="16">
            <span class="search-txt">搜索</span>
            <el-input
              v-model="formData[searchType]"
              style="width: 448px"
              placeholder="input"
              class="input-with-select"
            >
              <template #prepend>
                <el-select
                  v-model="searchType"
                  placeholder="请选择搜索类型"
                  style="width: 115px"
                  @change="handlerChange"
                >
                  <el-option
                    :label="item.label"
                    :value="item.value"
                    v-for="(item, index) in searchTypeList"
                    :key="index"
                  />
                </el-select>
              </template>
            </el-input>
            <span class="search-txt">折扣活动期間</span>

            <el-date-picker
              value-format="YYYY-MM-DD HH:mm:ss"
              v-model="time"
              type="daterange"
              range-separator="至"
              start-placeholder="开始时间"
              end-placeholder="结束时间"
            />
            <el-button color="#ee4d2d" @click="handlerSearch">搜索</el-button>
            <el-button class="reset" @click="handlerSearch('reset')">重置</el-button>
          </el-space>
        </template>
        <el-table :data="tableData" style="max-width: 100%" v-loading="loading" fit>
          <el-table-column prop="title" label="活动" fixed>
            <template #default="{ row }">
              <div class="table-title">
                <div class="title">
                  <p>
                    <span :class="['active', activeTypeCom(row.status)?.status]">{{
                      activeTypeCom(row.status)?.title
                    }}</span>
                  </p>
                  <p>
                    <span class="text">{{ row.name }}</span>
                  </p>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="type" label="促销类型" width="180">
            <template #default="{ row }">
              {{ couponCom(row.type)?.title }}
            </template>
          </el-table-column>

          <el-table-column prop="goods" label="商品" width="380">
            <template #default="{ row }">
              <p v-if="row.goods.length > 0">
                <imgPrivew
                  :url="item.color"
                  v-for="(item, index) in row.goods"
                  :key="index"
                />
              </p>
              <p v-else>还没有商品</p>
            </template>
          </el-table-column>

          <el-table-column prop="beginTime" label="活动期间" width="340">
            <template #default="{ row }">
              <span>{{ row.beginTime }} - {{ row.endTime }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" fixed="right" width="80">
            <template #default="{ row }">
              <p :key="indes" v-for="(item, indes) in actionCom([5,3, 7], row)">
                <el-link
                  :underline="false"
                  type="primary"
                  @click="handlerAction({ row, type: item.type })"
                  >{{ item.text }}</el-link
                >
              </p>
            </template>
          </el-table-column>
        </el-table>
        <template #more>
          <span>为您的商店创建折扣以促进销售并提高转换率！</span>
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
    <shareCoupon v-model:visiable="share" />
  </div>
</template>

<script setup lang="ts">
import { activityPage, activityDelete } from '@/api/shopee/callCenter/discount'
import sectionTable from '../components/sectionTable.vue'
import shareCoupon from '../components/shareCoupon.vue'
import imgPrivew from '../components/imgPrivew.vue'
import { Plus } from '@element-plus/icons-vue'
import { tabsList, discountRecord, goodsList, actionList } from '../common'
const router = useRouter()
const formData = reactive({
  beginTime: '',
  endTime: '',
  type: 0,
  pageNo: 1,
  pageSize: 10,
  status: '0',
  name: '',
  productName: '',
  productCode: ''
})
const searchType = ref('name')
const loading = ref(true)
const total = ref(0)
const share = ref(false)
const activeName = ref('0')
const time = ref('')
const tableData = ref([
  {
    id: 1,
    title: '太阳能33',
    activeType: '3',
    promotion: 1,
    goods: goodsList,
    time: '2024/03/03 00:00 - 2024/03/03 23:59'
  },
  {
    id: 2,
    title: '太阳能33',
    activeType: '1',
    promotion: 1,
    goods: [],
    time: '2024/03/03 00:00 - 2024/03/03 23:59'
  }
])
const searchTypeList = [
  {
    label: '促销名称',
    value: 'name'
  },
  {
    label: '商品名称',
    value: 'productName'
  },
  {
    label: '商品编号',
    value: 'productCode'
  }
]
// computed

const couponCom = computed(() => {
  return (type) => {
    const newArr = discountRecord.promotionType
    let obj = newArr.find((itc) => itc.type == type)

    return obj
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
      return itv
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
const activeTypeCom = computed(() => {
  return (type) => {
    return discountRecord.tableState.find((itc) => itc.type == type)
  }
})
const handlerChange = () => {
  for (let item of searchTypeList) {
    formData[item.value] = ''
  }
}
// 操作
const handlerAction = ({ row, type }) => {
  switch (type * 1) {
    case 1:
      router.push(`/shopee/callCenter/discount/discountEditer?way=detail&id=${row.id}`)
      break
    case 2:
      break
    case 3:
      // 复制
      router.push(`/shopee/callCenter/discount/discountEditer?way=copay&id=${row.id}`)
      break
    case 4:
      share.value = true
      break

    case 5:
      // 编辑
      router.push(`/shopee/callCenter/discount/discountEditer?way=editer&id=${row.id}`)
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
          await activityDelete({ id: row.id })
          await ElMessage.success('删除成功')
          await loadTableData()
        })
        .catch(() => {})
      break
    default:
      break
  }
}
// 创建
const handlerCreate = () => {
  router.push('/shopee/callCenter/discount/discountEditer?way=create')
}
const handleCurrentChange = () => {
  loadTableData()
}
const loadTableData = async () => {
  loading.value = true
  const res = await activityPage(formData)
  loading.value = false

  tableData.value = res.list
  total.value = res.total
}
const handlerSearch = (record) => {
  console.log(record)
  if (record == 'reset') {
    time.value = []
    handlerChange()
  }
  formData.pageNo = 1
  formData.beginTime = time.value[0]
  formData.endTime = time.value[1]
  loadTableData()
}
watch(
  activeName,
  (newVal) => {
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

.call-discount-index {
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
