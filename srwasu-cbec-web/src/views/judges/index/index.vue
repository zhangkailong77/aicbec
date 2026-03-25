<!--
 * @Author: lijiangdong
 * @Date: 2024-02-21 16:05:32
 * @LastEditTime: 2024-02-29 14:22:19
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\judges\index\index.vue
 * @Description: 评委端首页
-->
<template>
  <div class="page">
    <h2 class="mt-0px">尊敬的评委您好！欢迎进入CUBEC跨境电商赛道竞赛系统，祝您今天心情愉快！</h2>
    <div class="body">
      <el-row :gutter="20">
        <el-col :span="18">
          <div class="page-item title-bg" v-if="!noScheules">
            <div class="title-name">{{ schedules.name }}</div>
            <div class="flex items-center mt-20px">
              <div class="judges-t borra-4">{{ schedules.type === 0 ? '全国预选赛（省赛）' : '全国总决赛' }}</div>
              <div class="judges-time-body ml-10px">
                <span class="judges-t">竞赛时间</span>
                <span class="judges-time">{{ schedules.startTime }} — {{ schedules.endTime }}</span>
              </div>
            </div>
          </div>
          <div :class="`${noScheules ? 'page-item' : 'page-item mt-20px'}`">
            <el-row>
              <el-col :span="12">
                <el-carousel height="380px" :interval="5000">
                  <el-carousel-item v-for="item in noticesBanner" :key="item.id">
                    <!-- <img class="image-item" src="https://alipic.lanhuapp.com/MasterSlicePNG4c2254cfc5ad76039b55190435e035be.png" alt="" /> -->
                    <img class="image-item" :src="item.imgs" alt="" />
                    <!-- <div class="bottom-text">2023年第十六届全国大学生信息安全竞赛</div> -->
                    <div class="bottom-text">{{ item.name }}</div>
                  </el-carousel-item>
                </el-carousel>
              </el-col>
              <el-col :span="12">
                <div class="news">
                  <div class="flex-c">
                    <img width="32" height="32" src="@/assets/imgs/contestant/news_icon.png" />
                    <h3 style="padding-left: 10px;">新闻通知</h3>
                  </div>
                  <div class="hr"></div>
                  <div class="news-list">
                    <div class="news-item" v-for="(item, index) in noticesList" :key="index" @click="toNotices(item)">
                      <div class="news-flex">
                        <div class="circle"></div>
                        <div class="news-title">{{ item.name }}</div>
                        <div class="news-time">{{ item.createTime }}</div>
                      </div>
                    </div>
                  </div>
                </div>
              </el-col>
            </el-row>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="page-item">
            <div class="user">
              <img width="72" src="@/assets/imgs/contestant/u_icon.png" alt="" />
              <h3 class="team-name">{{ nickname }}</h3>
              <span class="school-name">{{ job }}</span>
              <!-- <div class="flex items-center mt-20px progress-body" v-if="!noScheules">
                <span class="progress-text pr-10px">评分进度: </span>
                <el-progress :text-inside="true" :stroke-width="20" :percentage="percentage" color="#183CC5" />
              </div> -->
            </div>
          </div>
          <div class="page-item mt-20px p-20px ">
            <div class="inlet">
              <div class="flex items-center justify-between">
                <div class="flex items-center">
                  <img width="32" height="32" src="@/assets/imgs/contestant/rk_icon.png" />
                  <h3 style="padding-left: 10px; margin: 0;">快捷入口</h3>
                </div>
                <!-- <div class="inlet-tips">备注：全国预选赛（省赛）只有方案作品评分，总决赛是方案作品、直播作品均有。</div> -->
              </div>
              <div class="flex items-center justify-between works" @click="toWorks">
                <div class="flex items-center">
                  <img width="32" height="32" src="@/assets/imgs/contestant/works_icon.png" />
                  <span style="padding-left: 10px;">作品评分</span>
                </div>
                <div class="flex items-center works-right">
                  <span>去评分</span>
                  <el-icon class="pl-10px">
                    <ArrowRight />
                  </el-icon>
                </div>
              </div>
              <div class="flex items-center justify-between video" @click="toVideo">
                <div class="flex items-center">
                  <img width="32" height="32" src="@/assets/imgs/contestant/video_icon.png" />
                  <span style="padding-left: 10px;">视频评分</span>
                </div>
                <div class="flex items-center video-right">
                  <span>去评分</span>
                  <el-icon class="pl-10px">
                    <ArrowRight />
                  </el-icon>
                </div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from '@element-plus/icons-vue'
import { page as noticesPage, PageFace as noticesPormFace } from '@/api/race/notices/index'
import { getJuryInfo as getJuryInfoApi } from '@/api/race/jury/index'

import { useRouter } from 'vue-router'
import { array } from 'vue-types';
const router = useRouter()

const schedules = ref<any>({})
const nickname = ref<string>('')
const job = ref<string>('')
const percentage = ref<number>(0)
const noScheules = ref<boolean>(true)
const juryId = ref("");
async function getTeamInfo() {
  const res = await getJuryInfoApi()
  juryId.value = String(res.id);
  console.log(res.id)
  console.log(res)
  if (res.schedulesDO) {
    schedules.value = res.schedulesDO
    noScheules.value = false
  } else {
    noScheules.value = true
  }
  nickname.value = res.nickname
  job.value = res.job
  if (res.gradingProgress && res.gradingProgress.length > 0) {
    res.gradingProgress.forEach(item => {
      if (item.nickname = res.nickname) {
        percentage.value = item.present
      }
    })
  }
  console.log(percentage.value)
}

const noticesList = ref<noticesPormFace[]>([])
const noticesBanner = ref<noticesPormFace[]>([])

const pageFace = reactive({
  pageNo: 1,
  pageSize: 99,
})

function toWorks() {
  router.push({ name: 'judgesWorks' })
}

function toVideo() {
  router.push({ name: 'judgesVideo' })
}

async function getNoticesList() {
  const res = await noticesPage(pageFace)
  noticesBanner.value = []
  res.list.forEach(item => {
    item.createTime = item.createTime.split(' ')[0]
    if (item.imgs && noticesBanner.value.length < 3) {
      noticesBanner.value.push(item)
    }
  })
  noticesList.value = res.list
}

function toNotices(item: noticesPormFace) {
  router.push({
    name: 'contestantNotices',
    query: {
      id: item.id
    }
  })
}

onMounted(() => {
  getNoticesList()
  getTeamInfo()
})
</script>

<style>
.progress-body ::v-deep(.el-progress-bar__outer) {
  background-color: #004394;
}
</style>

<style lang="scss" scoped>
.page {
  min-width: 1200px;
  padding: 20px;
  background-color: #F4F5F7;
}

.page-item {
  overflow: hidden;
  background-color: #fff;
  border-radius: 12px;
}

.image-item {
  width: 100%;
  height: 240px;
  object-fit: cover;
}

.title-bg {
  display: flex;
  width: 100%;
  height: 170px;
  padding: 30px;
  background: url("@/assets/imgs/contestant/judges_bg.png") no-repeat;
  background-size: 100%;
  justify-content: center;
  flex-direction: column;
  box-sizing: border-box;

  .title-name {
    font-size: 24px;
    font-weight: 500;
    color: #3D3D3D;
  }

  .judges-t {
    display: inline-block;
    width: 100px;
    height: 24px;
    font-size: 14px;
    font-weight: 400;
    line-height: 24px;
    color: #FFF;
    text-align: center;
    background-color: #2742AC;
  }

  .borra-4 {
    border: 1px solid #2742AC;
    border-radius: 4px;
  }

  .judges-time-body {
    height: 24px;
    border: 1px solid #2742AC;
    border-radius: 4px;


    .judges-time {
      display: inline-block;
      height: 100%;
      padding: 0 14px;
      font-size: 14px;
      font-weight: 400;
      color: #2742AC;
      border-left: none;
    }
  }
}



.inlet {
  height: 275px;

  .inlet-tips {
    width: 210px;
    font-size: 12px;
    font-weight: 400;
    color: #FA5151;
  }

  .works {
    width: 100%;
    height: 60px;
    padding: 0 25px;
    margin-top: 20px;
    cursor: pointer;
    background: #FFF7EE;
    border-radius: 4px;
    box-sizing: border-box;


    .works-right {
      font-size: 14px;
      color: #E70;
    }
  }

  .video {
    width: 100%;
    height: 60px;
    padding: 0 25px;
    margin-top: 20px;
    cursor: pointer;
    background: #F8EFFF;
    border-radius: 4px;
    box-sizing: border-box;


    .video-right {
      font-size: 14px;
      color: #AF5AF0;
    }
  }
}



.user {
  display: flex;
  height: 240px;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  text-align: center;
  background: url("@/assets/imgs/contestant/user_bg.png") no-repeat;
  background-size: 100% 100%;

  .team-name {
    font-size: 18px;
    font-weight: 500;
    line-height: 18px;
    color: #FFF;
  }

  .school-name {
    font-size: 14px;
    font-weight: 400;
    line-height: 14px;
    color: #FFF;
    opacity: 0.8;
  }

  .progress-text {
    font-size: 14px;
    font-weight: 500;
    color: #FFF;
  }

  .progress-body {
    .el-progress--line {
      width: 286px;
    }

    :deep(.el-progress path:first-child) {
      stroke: #004394;
    }
  }
}

.body {
  .image-item {
    width: 100%;
    height: 380px;
    object-fit: cover;
  }

  .bottom-text {
    position: absolute;
    bottom: 0;
    left: 0;
    width: 100%;
    padding: 10px;
    color: #FFF;
    background-color: rgb(0 0 0 / 10%);
  }

  :deep(.el-carousel__indicators) {
    right: 10px;
    bottom: 0;
    left: auto;
    transform: none;
  }

  :deep(.el-carousel__button) {
    width: 10px !important;
    height: 10px !important;
    border-radius: 50%;
  }

  .news {
    width: 100%;
    padding: 0 20px;
    padding-top: 13px;
    box-sizing: border-box;

    .hr {
      width: 100%;
      height: 1px;
      margin-top: 5px;
      background-color: #D8D8D8;
    }

    .news-list {
      max-height: 315px;
      padding: 10px 0;
      padding-right: 6px;
      overflow-y: auto;
      box-sizing: border-box;

      .news-item {
        display: flex;
        align-items: center;
        padding: 10px 0;
        cursor: pointer;

        .news-flex {
          position: relative;
          display: flex;
          width: 100%;
          padding-left: 20px;
          justify-content: space-between;
          box-sizing: border-box;

          .news-time {
            width: 90px;
            text-align: right;
          }

          .news-title {
            flex: 1;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
          }

          .circle {
            position: absolute;
            top: 50%;
            left: 0;
            width: 4px;
            height: 4px;
            margin-right: 10px;
            background-color: #2742AC;
            border-radius: 50%;
            transform: translateY(-50%);
          }
        }
      }
    }
  }
}

.flex-c {
  display: flex;
  align-items: center;
}
</style>