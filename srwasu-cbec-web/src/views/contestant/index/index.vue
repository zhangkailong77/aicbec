<!--
 * @Author: lijiangdong
 * @Date: 2024-02-19 14:55:36
 * @LastEditTime: 2024-03-03 09:45:15
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\contestant\index\index.vue
 * @Description: 参赛选手首页
-->

<template>
  <div class="page">
    <div class="title">
      <el-row :gutter="20">
        <el-col :span="14">
          <div class="page-item">
            <el-carousel height="240px" :interval="5000" indicator-position="none">
              <el-carousel-item v-for="item in bannerList" :key="item.id">
                <!-- <img class="image-item" src="https://alipic.lanhuapp.com/MasterSlicePNG7bba3602eee6c0c9c1ed1889f6519e22.png" alt="" /> -->
                <img class="image-item" :src="item.url" alt="" />
              </el-carousel-item>
            </el-carousel>
          </div>
        </el-col>
        <el-col :span="4">
          <button @click="downloadFile" class="download-btn" ></button>
        </el-col>
        <el-col :span="6">
          <div class="page-item">
            <div class="user">
              <img width="72" src="@/assets/imgs/contestant/team_icon.png" alt="" />
              <h3 class="team-name">{{ teamName }}</h3>
              <span class="school-name">{{ schoolName }}</span>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
    <div class="body">
      <el-row :gutter="20">
        <el-col :span="18">
          <div class="page-item">
            <el-row>
              <el-col :span="12">
                <el-carousel height="470px" :interval="5000">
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
            <div class="team">
              <div class="flex-c">
                <img width="32" height="32" src="@/assets/imgs/contestant/user_icon.png" />
                <h3 style="padding-left: 10px;">团队人员信息</h3>
              </div>
              <el-tabs :stretch="true" v-model="activeName" class="tabs">
                <el-tab-pane label="队长信息" name="1">
                  <div class="team-list">
                    <div class="team-item" v-for="(item, index) in filteredTeamUserList" :key="index" >
                      
                      <div class="flex-c" >
                        <img width="32" height="32" v-if="item.avatar" :src="item.avatar" />
                        <img width="32" height="32" v-else src="@/assets/imgs/contestant/user_icon.png" />
                        <div style="padding-left: 10px;">
                          <p class="team-item-name">{{ item.nickname }}</p>
                          <p class="team-item-school">{{ schoolName }}</p>
                        </div>
                      </div>
                      <div >
                        {{ item.phone }}
                      </div>
                     
                    </div>
                  </div>
                </el-tab-pane>
                <el-tab-pane label="指导老师" name="2">
                  <div class="team-list">
                    <div class="team-item" v-for="(item, index) in teamTeacherList" :key="index">
                      <div class="flex-c">
                        <img width="32" height="32" v-if="item.avatar" :src="item.avatar" />
                        <img width="32" height="32" v-else src="@/assets/imgs/contestant/user_icon.png" />
                        <div style="padding-left: 10px;">
                          <p class="team-item-name">{{ item.name }}</p>
                          <p class="team-item-school">{{ schoolName }}</p>
                        </div>
                      </div>
                      <div>
                        {{ item.phone }}
                      </div>
                    </div>
                  </div>
                </el-tab-pane>
              </el-tabs>
            </div>

          </div>
        </el-col>
      </el-row>
    </div>
  
  </div>
</template>

<script lang="ts" setup>
import { ref } from "vue"
import { page as bannerPage, PageFace as bannerPageFace, FormFace as bannerFormFace } from '@/api/race/banner/index'
import { page as noticesPage, PageFace as noticesPormFace } from '@/api/race/notices/index'
import { getTeamInfo as getTeamInfoApi } from '@/api/race/teamMenbers/index'

import { useRouter } from 'vue-router'
const router = useRouter()

const activeName = ref('1')

const message = useMessage()
const pageFace = reactive<bannerPageFace>({
  pageNo: 1,
  pageSize: 99,
})

const bannerList = ref<bannerFormFace[]>([])
const noticesList = ref<noticesPormFace[]>([])
const noticesBanner = ref<noticesPormFace[]>([])

async function getBannerList() {
  const res = await bannerPage(pageFace)
  bannerList.value = res.list
  console.log(res)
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

const downloadFile = () => {

  //message.warning('2024年9月28日上午九点开放下载')
  // message.success('正在跳转')
  // const link = document.createElement('a')
  // link.href = 'https://www.123865.com/s/sqPGTd-gSnkv'
  // link.target = '_blank'; // 在新窗口中打开
  // link.click();

  const now = new Date();
  const downloadTime = new Date(2024, 9, 26, 8, 0, 0); 

  if (now >= downloadTime) {
    message.success('正在跳转');
    const link = document.createElement('a');
    link.href = 'https://www.123865.com/s/sqPGTd-DZnkv';
    link.click();
  } else {
    message.warning('2024年10月26日上午八点开放下载');
  }
  
}

interface TeamUser {
  nickname: string;
  name: string;
  avatar: string;
  school: string;
  phone: string;
}

const teamUserList = ref<TeamUser[]>([])
const teamTeacherList = ref<TeamUser[]>([])
const teamName = ref('')
const schoolName = ref('')
const filteredTeamUserList = computed(() => {
  return teamUserList.value.filter(item => item.type === 1);
});
async function getTeamInfo() {
  const res = await getTeamInfoApi()
  console.log(res.teamMenbers)
  if (res.teamMenbers) {
    teamUserList.value = res.teamMenbers
  }
  if (res.teachers) {
    teamTeacherList.value = res.teachers
  }
  if (res.teamsDO) {
    teamName.value = res.teamsDO.name
    schoolName.value = res.teamsDO.school
  }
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
  getBannerList()
  getNoticesList()
  getTeamInfo()
})


</script>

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

.title {
  width: 100%;

  .image-item {
    width: 100%;
   height: 100%;
   object-fit: cover ;
   display: block;
  }

  .user {
    display: flex;
    height: 240px;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    text-align: center;
    background: url("@/assets/imgs/contestant/user_bg.png") no-repeat;
    background-size: 100%;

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
  }
}

.download-btn {
  width: 265px;
  height: 240px;
  background-color: rgb(51, 83, 208);
  /* 背景颜色改为蓝色 */
  color: white;
  /* 文字颜色改为白色 */
  border: none;
  /* 去掉边框 */
  cursor: pointer;
  /* 鼠标悬停时变为指针 */
  font-size: 16px;
  /* 设置文字大小 */
  border-radius: 12px;
  /* 圆角边框 */
  text-align: center;
  /* 居中对齐 */
  line-height: 240px;
  /* 让文字垂直居中 */
  background-image: url('@/assets/imgs/contestant/download-btn.png');
}

.download-btn:hover {
  background-color: rgb(42, 74, 199);
  /* 悬停时变为深蓝色 */
}

.body {
  margin-top: 20px;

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
    color: #000000;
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
    box-sizing: border-box;
    min-height: 470px;

    .hr {
      width: 100%;
      height: 1px;
      margin-top: 5px;
      background-color: #D8D8D8;
    }

    .news-list {
      max-height: 420px;
      padding: 10px 0;
      padding-right: 6px;
      overflow-y: auto;
      box-sizing: border-box;
      margin-bottom: 20px;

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

  .team {
    min-height: 470px;
    padding: 0 20px;
    padding-bottom: 20px;
    box-sizing: border-box;

    .team-list {
      min-height: 370px;
      padding: 10px 0;
      padding-right: 6px;
      overflow-y: auto;
      box-sizing: border-box;

      .team-item {
        display: flex;
        width: 100%;
        height: 62px;
        padding: 0 13px;
        cursor: pointer;
        background: #F5F7FA;
        border-radius: 4px;
        box-sizing: border-box;
        justify-content: space-between;
        align-items: center;


        &+.team-item {
          margin-top: 10px;
        }

        p {
          margin: 0;
        }

        .team-item-name {
          font-weight: 500;
          color: #202020;
        }

        .team-item-school {
          padding-top: 4px;
          font-weight: 400;
          color: #202020;
          opacity: 0.6;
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