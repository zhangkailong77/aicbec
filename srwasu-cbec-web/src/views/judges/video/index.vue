<!--
 * @Author: lijiangdong
 * @Date: 2024-02-21 16:08:55
 * @LastEditTime: 2024-03-19 17:35:47
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\judges\video\index.vue
 * @Description: 直播作品列表
-->

<template>
  <div class="page">

    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item :to="{ path: '/judges/index' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>视频列表</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-item title-time" v-if="!noSchedules">
      <div class="title-left flex">
        <img width="32" height="32" src="@/assets/imgs/contestant/ss_icon.png" />
        <div class="pl-10px">{{ sName }}</div>
      </div>
      <div class="title-right" v-if="!scheduleOver">
        <div class="title-right-text">竞赛截止倒计时</div>
        <div class="title-right-time">{{ endTimes }}</div>
      </div>
    </div>

    <div class="page-item mt-20px p-20px works-table">
      <el-table :data="worksList" stripe border style="width: 100%" max-height="700" :row-style="{ height: '60px', borderRight: 'none' }" :header-row-style="{ height: '60px' }">
        <el-table-column type="index" label="序号" width="80" />
        <el-table-column prop="teamId" label="团队编号" width="180" />
        <el-table-column prop="teamName" label="团队名称" />
        <el-table-column prop="name" label="作品名称" />
        <el-table-column prop="grade" label="分数" />
        <!-- <el-table-column prop="comments" label="评语" /> -->
        <el-table-column fixed="right" label="操作" width="180">
          <template #default="scope">
            <div v-if="!noSchedules">
              <el-button v-if="!scope.row.grade" class="table-btn" type="primary" color="#1EB1C8" size="small" @click="toDetails(scope.row.id)">查看作品</el-button>
              <el-button v-else class="table-btn" type="primary" color="#2742AC" size="small" @click="toDetails(scope.row.id)">查看作品</el-button>
              <!-- <el-button v-if="scope.row.grade === '3'" class="table-btn" type="primary" color="#EB9310" size="small" @click="toDetails(scope.row.id)">继续评分</el-button> -->
            </div>
          </template>
        </el-table-column>
      </el-table>
      <div class="mt-15px flex justify-end">
        <el-pagination layout="total, prev, pager, next, jumper, sizes" :total="total" @current-change="getListNo" @size-change="getListSize" v-model:current-page="page.pageNo" v-model:current-size="page.pageSize" />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getJuryInfo as getJuryInfoApi } from '@/api/race/jury/index'
import { page as pageWorks, PageFace, FormFace } from '@/api/race/worksGrade/index'

const router = useRouter()
const setIntervalCount = ref()

const endData = ref('')
const endTimes = ref('')
const countDown = () => {
  // 倒计时只有时分秒,多数来的天数转化为小时, 时分不是两位数时前面补0
  const now = new Date().getTime()
  const end = new Date(endData.value).getTime()
  const leftTime = end - now
  const hours = Math.floor(leftTime / 1000 / 60 / 60)
  const minutes = Math.floor(leftTime / 1000 / 60 % 60)
  const seconds = Math.floor(leftTime / 1000 % 60)
  endTimes.value = `${hours.toString().padStart(2, '0')}:${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}`

  // 如果时间归零,清除定时器
  if (leftTime <= 0) {
    clearInterval(setIntervalCount.value)
    scheduleOver.value = true
  }
}


const noSchedules = ref(true)
const scheduleOver = ref(false)
const total = ref(0)

const page = ref<PageFace>({
  pageNo: 1,
  pageSize: 10,
  juryId: 0,
  scheduleId: 0,
  type: 1
})

const worksList = ref<FormFace[]>([])

const sName = ref('')
async function getTeamInfo() {
  const res = await getJuryInfoApi()
  console.log(res)
  if (res.schedulesDO) {
    if (res.schedulesDO.type === 2) {
      ElMessageBox.confirm('社会赛道无视频作品需要评分', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      })
    }
    sName.value = res.schedulesDO.name
    noSchedules.value = false

    endData.value = res.schedulesDO.pendTime
    // 判断endTime是否小于当前时间
    const now = new Date().getTime()
    const end = new Date(endData.value).getTime()
    if (now > end) {
      scheduleOver.value = true
    }
    countDown();
    setIntervalCount.value = setInterval(countDown, 1000)

    page.value.scheduleId = res.schedulesDO.id
    page.value.juryId = res.id

    // const start = new Date(res.schedulesDO.pstartTime).getTime()
    // if (now > start) {
    //   getPageWorks()
    // }

    getPageWorks()

  } else {
    noSchedules.value = true
  }
}

const getPageWorks = async () => {
  const worksRes = await pageWorks(page.value)
  console.log(worksRes)
  if (worksRes) {
    worksList.value = worksRes.list
    total.value = worksRes.total
  }
}

const getListNo = (val) => {
  getPageWorks()
}

const getListSize = (val: number) => {
  page.value.pageSize = val
  getPageWorks()
}


onMounted(() => {
  getTeamInfo()
})

const toDetails = (id: number) => {
  router.push({ name: 'judgesVideoScore', query: { id: id } })
}

</script>

<style lang="scss" scoped>
.page {
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  background-color: #F4F5F7;
  box-sizing: border-box;
}

.page-item {
  overflow: hidden;
  background-color: #fff;
  border-radius: 12px;
}

.title-time {
  display: flex;
  height: 88px;
  padding: 0 20px;
  margin-top: 20px;
  align-items: center;
  justify-content: space-between;

  .title-left {
    font-size: 24px;
    font-weight: 500;
    color: #3D3D3D;
  }

  .title-right {
    display: flex;
    align-items: center;
    flex-direction: column;

    .title-right-text {
      font-size: 14px;
      font-weight: 400;
      color: #333;
    }

    .title-right-time {
      font-size: 28px;
      font-weight: 400;
      color: #2742AC;
    }
  }
}

.table-btn {
  color: #fff;
}
</style>

<style>
.works-table ::v-deep(.el-table__header) {
  background-color: #fafafa !important;
}

.works-table ::v-deep(.el-table--border .el-table__row) {
  border-right: none !important;
}
</style>