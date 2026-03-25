<!--
 * @Author: lijiangdong
 * @Date: 2024-02-19 17:58:37
 * @LastEditTime: 2024-05-09 09:19:42
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: index.vue
 * @Description: 正式竞赛
-->

<template>
  <div class="page">
    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item :to="{ path: '/contestant/index' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>正式竞赛</el-breadcrumb-item>
    </el-breadcrumb>
    <!-- <div class="bottom1" v-if="!scheduleOver">
      <span v-if="!submitted" class="bottom-btn" @click="submit">确认完赛</span>
      <span v-else class="bottom-btn btn-disabled">确认完赛</span>
      <span v-if="submitted" class="sub-tips">提示：已提交赛事，请耐心等待分数</span>
    </div> -->
    <div class="page-item title-time" v-if="!pageHide">
      <div class="bottom" v-if="!scheduleOver">
        <span v-if="!submitted" class="bottom-btn" @click="submit">确认完赛</span>
        <span v-else class="bottom-btn btn-disabled">确认完赛</span>
        <span v-if="submitted" class="sub-tips">提示：已提交赛事，请耐心等待分数</span>
      </div>
      <div class="title-left flex">
        <img width="32" height="32" src="@/assets/imgs/contestant/ss_icon.png" />
        <div class="pl-10px">{{ schedules.name }}</div>
        <el-button type="primary" link @click="downloadPracticeMaterial">
          <el-icon class="mr-5px">
            <Download />
          </el-icon>
          下载正式竞赛资料包
        </el-button>
      </div>
      <!-- <div>
        请在完成平台任务后，上传选品pdf，点击"确认完赛"按钮，提交本次竞赛作品，等待系统提示完赛成功。
        <div style="color: red">（若未点击确认完赛则没有分数）</div>
      </div> -->
      <div class="title-right" v-if="!scheduleOver">
        <div class="title-right-text">竞赛截止倒计时</div>
        <div class="title-right-time">{{ endTimes }}</div>
      </div>
      <div class="title-right" v-else>
        <div class="title-right-text"></div>
        <div class="title-right-time" style="font-size: 22px">竞赛结束</div>
      </div>
    </div>

    <div class="page-item competition-list" v-if="!pageHide">
      <div class="competition-list-item" v-for="(item, index) in competitionListShow" :key="index">
        <div class="item-left">
          <div class="item-img">
            <div v-show="item.tag === 'not'" class="tag tag-not">未答题</div>
            <div v-show="item.tag === 'complete'" class="tag tag-complete">已完成</div>
            <div v-show="item.tag === 'uploaded'" class="tag tag-uploaded">已上传</div>
            <img width="176" height="134" :src="item.img" />
          </div>
          <div class="m-l-10px">
            <div class="competition-name">{{ item.name }}</div>
            <div class="competition-time-body m-t-20px">
              <span class="competition-t">竞赛时间</span>
              <span class="competition-time">{{ schedules.startTime }} — {{ schedules.endTime }}</span>
            </div>
          </div>
        </div>
        <div class="item-right pr-55px" v-if="!scheduleOver">
          <div v-if="!submitted">
            <el-button
v-if="item.tag === 'not' && item.id < 5" type="success" :disabled="isButtonDisabled"
              @click="handleClick(item)">
              开始比赛
            </el-button>
            <el-upload
:show-file-list="false" :on-change="(file) => {
              handleChangeUpdate(file, item);
            }
              " :disabled="item.btnText === '修改操作' && item.disabled === '上传作品'" :auto-upload="false" multiple
              :accept="item.fileType" v-else-if="item.tag === 'not' && item.id >= 5">
              <div class="por">
                <el-button type="success">{{ item.btnText }}</el-button>
                <p class="poa">{{ item.fileName }}</p>
                <div class="progess" v-if="item.loading">
                  <el-progress :percentage="item.progress" :width="50" :color="colors" />
                </div>
              </div>
            </el-upload>
            <el-upload
:show-file-list="false" :on-change="(file) => {
              handleChangeUpdate(file, item);
            }
              " :disabled="item.btnText === '修改操作' && item.disabled === '上传作品'" :auto-upload="false" multiple
              :accept="item.fileType" v-else-if="item.tag !== 'not' && item.id >= 5">
              <div class="por">
                <el-button class="success-btn" color="#EEAD14" type="success">{{
                  item.btnText
                }}</el-button>
                <p class="poa">{{ item.fileName }}</p>
                <div class="progess" v-if="item.loading">
                  <el-progress :percentage="item.progress" :width="50" :color="colors" />
                </div>
              </div>
            </el-upload>
            <el-button
v-else class="success-btn" color="#EEAD14" type="success"
              @click="navToUpdate(item)">答案修改</el-button>
          </div>
          <div class="por" v-else>
            <span class="em-btn">答案修改</span>
            <p class="poa">{{ item.fileName }}</p>
          </div>
        </div>
      </div>
    </div>
  </div>

  <el-dialog class="submit-dialog" v-model="dialogVisible" width="400" top="40vh">
    <template #header="{ titleId }">
      <div>
        <div :id="titleId" class="dialog-title">
          <el-icon color="#2742AC">
            <InfoFilled />
          </el-icon>
          <span class="pl-10px">是否确定完赛？</span>
        </div>
      </div>
    </template>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false" text>取消</el-button>
        <el-button class="dialog-btn" text @click="completing"> 确认提交 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ArrowRight, InfoFilled } from "@element-plus/icons-vue";
import { getTeamInfo as getTeamInfoApi } from "@/api/race/teamMenbers/index";
import {
  page as pageWorks,
  update as uploadWorks,
  create as createWorks,
} from "@/api/race/works/index";
import { uploadImgs } from "@/api/B2B/attestation/index";
import { uploadSchoolAttachment, uploadSocialAttachment, uploadSocialVideo, getSocialAttachmentStatus, getSchoolAttachmentStatus } from "@/api/system/apply/index";
import {
  page as pagePlatformScore,
  PageFace as PlatformScorePageFace,
  FormFace as PlatformScoreFageFace,
  update as uploadPlatformScore,
  create as createPlatformScore,
  updateStatus,
} from "@/api/race/platformScore/index";
import { getUserProfile } from "@/api/system/user/profile";

import b2bImg from "@/assets/imgs/contestant/competition_img4.png";
import expressImg from "@/assets/imgs/contestant/competition_img3.png";
import amazonImg from "@/assets/imgs/contestant/competition_img1.png";
import tiktokImg from "@/assets/imgs/contestant/competition_img2.png";
// import pdfImg from "@/assets/imgs/contestant/competition_img5.png";
// import videokImg from "@/assets/imgs/contestant/competition_img6.png";
import ozonImg from '@/assets/imgs/contestant/test_img8.png'

// AI 竞赛图片
import ai_amazon from '@/assets/imgs/contestant/ai_amazon.png'
import ai_pdf from '@/assets/imgs/contestant/ai_pdf.png'
import ai_shopee from '@/assets/imgs/contestant/ai_shopee.png'
import ai_video from '@/assets/imgs/contestant/ai_video.png'
import ai_pdf_1 from '@/assets/imgs/contestant/ai_pdf_1.png'
import ai_video_1 from '@/assets/imgs/contestant/ai_video_1.png'


import { ref } from "vue";
import { ElMessage, UploadProps, ElLoading } from "element-plus";
import { sellerInfoGet } from "@/api/B2B/attestation/index";

const submitted = ref(false);
const scheduleOver = ref(true);

const pageHide = ref(true);

import { useRouter } from "vue-router";
const router = useRouter();

const dialogVisible = ref(false);
const competitionListShow = ref<any>([]);
const isButtonDisabled = ref(false);

// 下载竞赛练习资料包
const downloadPracticeMaterial = () => {
  const downloadUrl = 'https://cbec2025.oss-cn-beijing.aliyuncs.com/AI+跨境电商”创新应用大赛资料包.rar';
  if (downloadUrl) {
    window.open(downloadUrl, '_blank');
  } else {
    ElMessage.info('下载链接暂未配置，请联系管理员');
  }
};

const competitionList = ref([
  {
    id: 0,
    name: "Amazon亚马逊竞赛单元",
    img: amazonImg,
    tag: "not",
    url: "/amazon",
    totalScore: 24,
  },
  {
    id: 2,
    name: "Shopee竞赛单元",
    img: b2bImg,
    tag: "not",
    url: "/shopeeLogin",
    totalScore: 40,
  },
  {
    id: 1,
    name: "AliExpress速卖通竞赛单元",
    img: expressImg,
    tag: "not",
    url: "/smtAccount",
    totalScore: 37,
  },
  {
    id: 4,
    name: "Ozon竞赛单元",
    img: ozonImg,
    tag: "not",
    url: "/ozonLogin",
    totalScore: 37,
  },
]);

const competitionList2 = ref([
  {
    id: 3,
    name: "TikTok Shop竞赛单元",
    img: tiktokImg,
    url: "/tiktokLogin",
    tag: "not",
    totalScore: 100,
  },
]);
const competitionList_type2 = ref([
  {
    id: 5,
    name: "请上传商业计划书",
    img: ai_pdf_1,
    tag: "not",
    type: 0,
    fileType: ".pdf",
    btnText: "",
    color: "red",
    progress: 0,
    loading: false,
  },
  {
    id: 6,
    name: "请上传产品demo演示视频(可选)",
    img: ai_video_1,
    tag: "",
    type: 3,
    fileType: ".mp4",
    btnText: "",
    progress: 0,
    loading: false,
  },
  {
    id: 9,
    name: "团队承诺书",
    img: '',
    tag: "not",
    type: 2,
    fileType: ".pdf",
    btnText: "",
    progress: 0,
    loading: false,
  },
]);

const competitionList_type3 = ref([
  {
    id: 0,
    name: "Amazon亚马逊竞赛单元",
    img: ai_amazon,
    tag: "not",
    url: "/amazon",
    totalScore: 24,
  },
  {
    id: 2,
    name: "Shopee竞赛单元",
    img: ai_shopee,
    tag: "not",
    url: "/shopeeLogin",
    totalScore: 40,
  },
  {
    id: 5,
    name: "AI跨境视觉设计",
    img: ai_pdf,
    tag: "not",
    type: 0,
    fileType: ".pdf",
    btnText: "",
    color: "red",
    progress: 0,
    loading: false,
  },
  {
    id: 6,
    name: "AI跨境短视频合成",
    img: ai_video,
    tag: "not",
    type: 1,
    fileType: ".mp4",
    btnText: "",
    progress: 0,
    loading: false,
  },
  {
    id: 7,
    name: "团队形象照(可选)",
    img: '',
    tag: "",
    type: 2,
    fileType: ".png",
    btnText: "",
    progress: 0,
    loading: false,
  },
  {
    id: 8,
    name: "团队承诺书",
    img: '',
    tag: "not",
    type: 2,
    fileType: ".pdf",
    btnText: "",
    progress: 0,
    loading: false,
  },
]);



const endData = ref("");
const endTimes = ref("");
const colors = [
  {
    color: "#1989fa",
    percentage: 99,
  },
  {
    color: "#5cb87a",
    percentage: 100,
  },
];
const countDown = () => {
  // 倒计时只有时分秒,多数来的天数转化为小时, 时分不是两位数时前面补0
  const now = new Date().getTime();
  const end = new Date(endData.value).getTime();
  const leftTime = end - now;
  const hours = Math.floor(leftTime / 1000 / 60 / 60);
  const minutes = Math.floor((leftTime / 1000 / 60) % 60);
  const seconds = Math.floor((leftTime / 1000) % 60);
  endTimes.value = `${hours.toString().padStart(2, "0")}:${minutes
    .toString()
    .padStart(2, "0")}:${seconds.toString().padStart(2, "0")}`;
  // 如果时间归零,清除定时器
  if (leftTime <= 0) {
    clearInterval(setIntervalCount.value);
    scheduleOver.value = true;
  }
};

const submit = () => {
  let flag = true;
  competitionListShow.value.forEach((item) => {
    if (item.tag === "not") {
      flag = false;
    }
  });
  if (!flag) {
    ElMessage.error("请完成所有竞赛单元");
    return;
  }
  // 打开完赛弹窗
  dialogVisible.value = true;
};

// completing
const completing = async () => {
  const loadingInstance = ElLoading.service({
    lock: true,
    text: "正在提交完赛，请勿操作",
    background: "rgba(0, 0, 0, 0.7)",
  });

  const res = await updateStatus({
    teamId: Number(pageFace.teamId),
    scheduleId: Number(pageFace.scheduleId),
  });

  if (res) {
    submitted.value = true;
    ElMessage.success("完赛成功");
    dialogVisible.value = false;
    console.log(res);
    loadingInstance.close();
  } else {
    ElMessage.error("提交失败，请联系管理员");
    loadingInstance.close();
  }
};

interface Schedules {
  startTime: string;
  endTime: string;
  name: string;
  type: number;
}

const schedules = ref<Schedules>({
  startTime: "",
  endTime: "",
  name: "",
  type: 0,
});

const setIntervalCount = ref();

async function getTeamInfo() {
  const res = await getTeamInfoApi();
  console.log(res);
  if (res.schedules) {
    pageHide.value = false;
    schedules.value = res.schedules;
    // 总决赛
    if (schedules.value.type === 1) {
      competitionListShow.value = competitionList2.value;
    } else if (schedules.value.type === 0) {
      competitionListShow.value = competitionList.value;
    } else if (schedules.value.type === 2) {
      competitionListShow.value = competitionList_type2.value;
      const res = await getSocialAttachmentStatus({
        phone: leadPhone.value,
      });
      console.log(res);
      if (res.teamCommitmentUrl) {
        competitionListShow.value.forEach((item) => {
          if (item.id === 9) {
            item.tag = "uploaded";
            item.btnText = "修改作品";
          }
        });
      }

    } else if (schedules.value.type === 3) {
      competitionListShow.value = competitionList_type3.value;
      console.log(leadPhone.value);
      const res = await getSchoolAttachmentStatus({
        leaderPhone: leadPhone.value,
      });
      console.log(res);
      if (res.teamCommitmentUrl) {
        competitionListShow.value.forEach((item) => {
          if (item.id === 8) {
            item.tag = "uploaded";
            item.btnText = "修改作品";
          }
        });
      }
      if (res.teamPhotoUrl) {
        competitionListShow.value.forEach((item) => {
          if (item.id === 7) {
            item.tag = "uploaded";
            item.btnText = "修改作品";
          }
        });
      }
    }

    pageFace.teamId = res.teamsDO.id;
    pageFace.scheduleId = res.schedules.id;
    endData.value = res.schedules.endTime;
    // 判断endTime是否小于当前时间
    const now = new Date().getTime();
    const end = new Date(endData.value).getTime();
    if (now > end) {
      scheduleOver.value = true;
    } else {
      scheduleOver.value = false;
    }

    await getPlatformScore();
    await getWorks();
    await countDown();
    setIntervalCount.value = setInterval(countDown, 1000);
  } else {
    pageHide.value = true;
  }
}

const handleChange: UploadProps["onChange"] = async (uploadFile, item: any) => {
  item.progress = 0;
  const fileType = uploadFile.raw?.type;
  // if (fileType !== "video/mp4") {
  //   ElMessage.error("仅支持mp4格式的文件");
  //   return;
  // }


  if (item.loading) {
    ElMessage.info("正在上传,请稍后...");
    return;
  }

  let fName = uploadFile.name.split(".")[0];
  item.fileName = fName;

  // uploadTime(item)

  item.loading = true;
  try {
    const res = await uploadImgs(
      {
        file: uploadFile.raw,
      },
      (e) => {
        let progessNum = Math.floor((e.loaded / e.total) * 100) || 0;
        if (progessNum >= 98) {
          item.progress = 98;
        } else {
          item.progress = progessNum;
        }
      }
    );

    // const res = {
    //   data: "https://www.baidu.com"
    // }
    await createWorks({
      type: item.type,
      name: fName,
      teamId: Number(pageFace.teamId),
      scheduleId: Number(pageFace.scheduleId),
      url: res.data,
    });
    getTeamInfo();
    item.progress = 100;
    setTimeout(() => {
      item.loading = false;
    }, 800);
  } catch (error) {
    // 清除定时器
    if (item.type === 2) {
      item.btnText = "修改作品";
    } else {
      item.btnText = "上传作品";
    }
    item.loading = false;
  }
};

const handleChangeUpdate: UploadProps["onChange"] = async (uploadFile, item: any) => {
  item.progress = 0;
  // 限制文件大小50M
  if (uploadFile && uploadFile.raw && uploadFile.raw.size > 50 * 1024 * 1024) {
    ElMessage.error("文件大小不能超过50M");
    return;
  }
  // 限制文件格式为PDF
  const fileName = uploadFile.name || "";
  const fileExtension = fileName.substring(fileName.lastIndexOf('.')).toLowerCase();
  if (fileExtension !== item.fileType.toLowerCase()) {
    ElMessage.error("仅支持" + item.fileType + "格式的文件");
    return;
  }
  let fName = uploadFile.name.split(".")[0];
  item.fileName = fName;

  // uploadTime(item)
  item.loading = true;
  let fakeProgress = 0;
  const interval = setInterval(() => {
    if (fakeProgress < 95) {
      fakeProgress += Math.random() * 3; // 每次随机增加 0 到 3 的值
    } else if (fakeProgress < 99) {
      fakeProgress += Math.random() * 1; // 接近 99% 时缓慢增加
    }
    item.progress = parseFloat(fakeProgress.toFixed(2)); // 进度条不超过 99%
  }, 300); // 每300毫秒更新一次进度条

  try {
    const res = await uploadImgs(
      {
        file: uploadFile.raw,
      },
      (e) => {
        // 实际上传进度回调，这里用模拟进度条处理
      }
    );
    // 模拟上传
    // const res = {
    //   data: "https://www.baidu.com"
    // }
    clearInterval(interval); // 上传完成后清除定时器
    item.progress = 100;
    if (item.type === 2) {
      console.log(item.id);
      if (item.id === 7) {
        await uploadSchoolAttachment({
          leaderPhone: leadPhone.value,
          teamPhotoUrl: res.data,
        });
        item.tag = 'uploaded'
        item.btnText = "修改作品";
      } else if (item.id === 8) {
        await uploadSchoolAttachment({
          leaderPhone: leadPhone.value,
          teamCommitmentUrl: res.data,
        });
        item.tag = 'uploaded'
        item.btnText = "修改作品";
      } else if (item.id === 9) {
        // 替换接口
        await uploadSocialAttachment({
          phone: leadPhone.value,
          teamCommitmentUrl: res.data,
        });
        item.tag = 'uploaded'
        item.btnText = "修改作品";
      }
    } else if (item.type === 3) {
      await uploadSocialVideo({
        teamId: Number(pageFace.teamId),
        scheduleId: Number(pageFace.scheduleId),
        attachmentUrl: res.data,
      });
      item.tag = 'uploaded'
      item.btnText = "修改作品";
    } else {
      // 如果是上传作品
      if (item.btnText === "上传作品") {
        await createWorks({
          type: item.type,
          name: fName,
          teamId: Number(pageFace.teamId),
          scheduleId: Number(pageFace.scheduleId),
          url: res.data,
        });
      } else {
        // 如果是修改
        await uploadWorks({
          id: item.worksId,
          type: item.type,
          name: fName,
          teamId: Number(pageFace.teamId),
          scheduleId: Number(pageFace.scheduleId),
          url: res.data,
        });
      }
    }
    getTeamInfo();
    item.progress = 100;
    setTimeout(() => {
      item.loading = false;
    }, 800);

    item.btnText = "修改作品";
  } catch (error) {
    // 清除定时器
    item.btnText = "修改作品";
    item.loading = false;
  }
};

const pageFace = reactive<PlatformScorePageFace>({
  pageNo: 1,
  pageSize: 10,
  teamId: 0,
  scheduleId: 0,
});

const platformScoreList = ref<PlatformScoreFageFace[]>([]);

async function getPlatformScore() {
  const res = await pagePlatformScore(pageFace);
  platformScoreList.value = res.list;

  console.log(platformScoreList.value);
  platformScoreList.value.forEach((ps) => {
    competitionListShow.value.forEach((cl) => {
      if (ps.type === cl.id) {
        if (ps.grade || ps.grade === 0) {
          cl.tag = "complete";
        }
      }
    });
  });
  if (platformScoreList.value.length > 0 && platformScoreList.value.every(item => item.status === 1)) {
    submitted.value = true;
  }
}

async function getWorks() {
  const res = await pageWorks(pageFace);
  console.log(res);
  let flag = false;
  if (res.list.length > 0) {
    competitionListShow.value.forEach((cl) => {
      // 对于 type=2 的项目，如果已经设置为"修改作品"，则保持状态不变
      if (cl.type === 2 && cl.btnText === "修改作品") {
        // 保持现有状态，不重置
      } else {
        cl.btnText = "上传作品";
      }
      res.list.forEach((it) => {
        if (it.type === cl.type) {
          cl.tag = "uploaded";
          cl.worksId = it.id;
          cl.fileName = it.name;
          cl.btnText = "修改作品";
          if (it.attachmentUrl) {
            flag = true;
          }
        }
      });
      if (cl.type === 3) {
        if (flag) {
          cl.tag = "uploaded";
          cl.btnText = "修改作品";
        }
      }
    });
    if (res.list[0]?.status === 1) {
      submitted.value = true;
    }
  } else {
    competitionListShow.value.forEach((cl) => {
      // 对于 type=2 的项目，如果已经设置为"修改作品"，则保持状态不变
      if (cl.type === 2 && cl.btnText === "修改作品") {
        // 保持现有状态，不重置
      } else if (!cl.btnText) {
        cl.btnText = "上传作品";
      }
    });
  }
}

const navTo = async (item) => {
  localStorage.removeItem("orderList");
  localStorage.removeItem("orderList1");
  await createPlatformScore({
    type: item.id,
    teamId: Number(pageFace.teamId),
    scheduleId: Number(pageFace.scheduleId),
    grade: 0,
  });
  localStorage.setItem("gourl", "contestantCompetition");

  let data = await sellerInfoGet();
  if (data.list.length > 0 && item?.url == "/shopeeLogin") {
    return "/shopee"
  }
  return item?.url && router.push(item?.url);
  // return null;
};
const handleClick = async (item: Item): Promise<void> => {
  // 禁用按钮，防止重复点击
  isButtonDisabled.value = true;

  try {
    // 调用导航函数
    await navTo(item);
  } finally {
    // 操作完成后，恢复按钮的可点击状态
    isButtonDisabled.value = false;
  }
};
const navToUpdate = async (item) => {
  let id: any = 0;
  platformScoreList.value.forEach((i) => {
    if (item.id === i.type) {
      id = i.id;
    }
  });
  await uploadPlatformScore({
    id: id,
    type: item.id,
    teamId: Number(pageFace.teamId),
    scheduleId: Number(pageFace.scheduleId),
    grade: 0,
  });
  localStorage.setItem("gourl", "contestantCompetition");

  let data = await sellerInfoGet();
  if (data.list.length > 0 && item?.url == "/shopeeLogin") {
    return "/shopee"
  }
  return item?.url && router.push(item?.url);
};

// function randomNum(min: number, max: number) {
//   return Math.floor(Math.random() * (max - min + 1) + min)
// }
const leadPhone = ref('');
onMounted(async () => {
  const res = await getUserProfile();

  leadPhone.value = res.mobile;
  getTeamInfo();
 
});
</script>

<style lang="scss" scoped>
.page {
  position: relative;
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  padding-bottom: 90px;
  background-color: #f4f5f7;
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
  margin-top: 60px;
  align-items: center;
  justify-content: space-between;

  .title-left {
    font-size: 24px;
    font-weight: 500;
    color: #3d3d3d;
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
      color: #2742ac;
    }
  }
}

.competition-list {
  padding: 40px;
  margin-top: 20px;

  &-item {
    position: relative;
    display: flex;
    width: 100%;
    height: 156px;
    background-color: #f3f7ff;
    align-items: center;
    justify-content: space-between;

    &+.competition-list-item {
      margin-top: 20px;
    }

    &::after {
      position: absolute;
      top: 0;
      left: 0;
      width: 6px;
      height: 100%;
      background: #2a4ac7;
      content: "";
    }

    .item-left {
      display: flex;
      align-items: center;
    }

    .item-img {
      position: relative;
      width: 176px;
      height: 134px;
      margin-left: 20px;
      overflow: hidden;

      img {
        object-fit: cover;
        border-radius: 6px;
      }

      .tag {
        position: absolute;
        top: 9px;
        left: -30px;
        width: 106px;
        height: 24px;
        font-size: 14px;
        font-weight: 400;
        color: #fff;
        text-align: center;
        transform: rotate(-40deg);

        &.tag-not {
          background-color: #ce1515;
        }

        &.tag-complete {
          background-color: #00b578;
        }

        &.tag-uploaded {
          background-color: #eea614;
        }
      }
    }

    .competition-name {
      font-size: 18px;
      font-weight: 500;
      color: #3d3d3d;
    }

    .competition-time-body {
      height: 24px;
      max-width: 430px;
      border: 1px solid #2742ac;
      border-radius: 4px;

      .competition-t {
        display: inline-block;
        width: 100px;
        height: 100%;
        font-size: 14px;
        font-weight: 400;
        line-height: 24px;
        color: #fff;
        text-align: center;
        background-color: #2742ac;
      }

      .competition-time {
        display: inline-block;
        height: 100%;
        padding: 0 14px;
        font-size: 14px;
        font-weight: 400;
        color: #2742ac;
        border-left: none;
      }
    }

    .success-btn {
      color: #fff;
    }

    .em-btn {
      display: inline-block;
      width: 120px;
      height: 40px;
      font-size: 16px;
      font-weight: 500;
      line-height: 40px;
      color: #fff;
      text-align: center;
      cursor: not-allowed;
      background-color: #9ea2b0;
      border-radius: 10px;
    }
  }
}

.bottom {
  position: absolute;
  bottom: 0;
  left: 0;
  display: flex;
  width: 100%;
  height: 70px;
  background-color: #fff;
  align-items: center;
  justify-content: center;

  .bottom-btn {
    width: 147px;
    height: 40px;
    font-size: 16px;
    font-weight: 500;
    line-height: 40px;
    color: #fff;
    text-align: center;
    cursor: pointer;
    background-color: #2742ac;
    border-radius: 10px;

    &.btn-disabled {
      cursor: not-allowed;
      background-color: #9ea2b0;
    }
  }

  .sub-tips {
    position: absolute;
    top: 50%;
    left: calc(50% + 200px);
    font-size: 14px;
    color: #d54941;
    transform: translate(-50%, -50%);
  }
}

.bottom1 {
  position: absolute;
  top: 0;
  left: 0;
  display: flex;
  width: 100%;
  height: 70px;
  background-color: #fff;
  align-items: center;
  justify-content: center;

  .bottom-btn {
    width: 147px;
    height: 40px;
    font-size: 16px;
    font-weight: 500;
    line-height: 40px;
    color: #fff;
    text-align: center;
    cursor: pointer;
    background-color: #2742ac;
    border-radius: 10px;

    &.btn-disabled {
      cursor: not-allowed;
      background-color: #9ea2b0;
    }
  }

  .sub-tips {
    position: absolute;
    top: 50%;
    left: calc(50% + 200px);
    font-size: 14px;
    color: #d54941;
    transform: translate(-50%, -50%);
  }
}

.por {
  position: relative;

  .poa {
    position: absolute;
    right: 0;
    bottom: -55px;
    width: 300px;
    height: 100%;
    text-align: right;
  }

  .progess {
    position: absolute;
    right: 0;
    bottom: -66px;
    width: 300px;
    height: 100%;
    text-align: right;
  }
}
</style>

<style lang="scss">
.submit-dialog {
  overflow: hidden;
  border-radius: 6px;

  .dialog-btn {
    color: #2742ac;
  }

  .dialog-title {
    display: flex;
    align-items: center;
    font-size: 18px;
    font-weight: 600;
    color: #3d3d3d;
  }
}

.submit-dialog :deep(.el-dialog__body) {
  padding: 10px 0 !important;
}
</style>
