<template>
  <!-- 情况一：没有比赛信息 -->
<div v-if="pageHide">
  <p class="text-center text-gray-500 py-10">暂无比赛信息</p>
</div>

<!-- 情况二：有比赛，但还没提交作品（未完赛） -->
<div v-else-if="!submitted">
  <p class="text-center text-orange-500 py-10">您尚未完成比赛</p>
</div>

<!-- 情况三：已提交作品，但未进行 AI 评分 -->
<div v-else-if="showAIEvaluationBtn" class="flex flex-col items-center justify-center py-10">
  <p class="text-gray-700 mb-4">您已提交作品，但尚未进行 AI 评分</p>
  <button
    :disabled="evaluating"
    @click="runAIEvaluation"
    class="px-4 py-2 bg-blue-600 text-white rounded hover:bg-blue-700 flex items-center space-x-2"
  >
    <i class="fas fa-robot"></i>
    <span>{{ evaluating ? "评分中..." : "进行评分" }}</span>
  </button>
</div>

<!-- 情况四：已提交作品且已完成 AI 评分，显示完整报告 -->
<div v-else-if="showEvaluation">
  <div ref="pdfTarget" class="w-[900px] mx-auto bg-white pdf-clean">
    <!-- 顶部总分 -->
    <div class="grid grid-cols-12 gap-6 mb-8">
      <div
        class="col-span-9 bg-white rounded-lg shadow-lg p-6 flex items-center justify-between"
      >
        <div>
          <h1 class="text-3xl font-bold mb-2">能力评估报告</h1>
          <p class="text-gray-600 mb-4">综合评估结果</p>
          <div class="text-gray-600">对您的跨平台运营能力进行全方位评估分析</div>
        </div>
        <div>
          <div class="text-7xl font-bold text-blue-600">{{ grade }}</div>
          <div class="text-gray-500 mt-2 text-center">平均分</div>
        </div>
      </div>
      <div
        class="col-span-3 bg-white rounded-lg shadow-lg p-6 flex flex-col items-center justify-center"
      >
        <img src="@/assets/imgs/qrcode.jpg" alt="公司二维码" class="w-32 h-32 mb-4" />
        <p class="text-gray-600 text-center">扫码了解更多详情</p>
      </div>
    </div>

    <!-- 雷达图 -->
    <div class="grid grid-cols-12 gap-6 mb-8">
      <div
        class="col-span-5 bg-white rounded-lg shadow-lg p-6 flex flex-col justify-center"
      >
        <h2 class="text-xl font-bold mb-4">总体能力维度分析</h2>
        <div class="w-full h-[300px]" ref="overallRadarChart"></div>
      </div>
      <!-- 平台能力维度分析 -->
      <div class="col-span-7 grid grid-cols-2 gap-8">
        <div class="bg-white rounded-lg p-3 shadow-md text-sm">
          <h2 class="text-xl font-bold mb-4">亚马逊能力维度</h2>
          <div class="w-full h-[300px]" ref="YmxRadarChart"></div>
        </div>
        <div class="bg-white rounded-lg p-3 shadow-md text-sm">
          <h2 class="text-xl font-bold mb-4">速卖通能力维度</h2>
          <div class="w-full h-[300px]" ref="smtRadarChart"></div>
        </div>
        <div class="bg-white rounded-lg p-3 shadow-md text-sm">
          <h2 class="text-xl font-bold mb-4">Shopee能力维度</h2>
          <div class="w-full h-[300px]" ref="spRadarChart"></div>
        </div>
        <div class="bg-white rounded-lg p-3 shadow-md text-sm">
          <h2 class="text-xl font-bold mb-4">Ozon能力维度</h2>
          <div class="w-full h-[300px]" ref="OzonRadarChart"></div>
        </div>
      </div>
    </div>

    <!-- 平台表现分析 -->
    <div class="grid grid-cols-2 gap-6 mb-8">
      <div class="bg-white rounded-lg shadow-lg p-4">
        <h3 class="text-lg font-bold text-green-600 mb-3">
          <i class="fas fa-arrow-trend-up mr-2"></i>最擅长平台
        </h3>
        <div v-for="item in bestPlatformList" :key="item.type" class="mb-2">
          <div class="flex items-center justify-between">
            <span class="text-base font-bold">{{ platformMap[item.type].name }}</span>
            <span class="text-xl font-bold text-green-600">{{ item.average }}</span>
          </div>
        </div>
      </div>
      <div class="bg-white rounded-lg shadow-lg p-4">
        <h3 class="text-lg font-bold text-orange-600 mb-3">
          <i class="fas fa-arrow-trend-down mr-2"></i>待提升平台
        </h3>
        <div v-for="item in worstPlatformList" :key="item.type" class="mb-2">
          <div class="flex items-center justify-between">
            <span class="text-base font-bold">{{ platformMap[item.type].name }}</span>
            <span class="text-xl font-bold text-orange-600">{{ item.average }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 能力评分 -->
    <div class="bg-white rounded-lg shadow-lg p-4 mb-8">
      <h2 class="text-xl font-bold mb-4">核心能力评分</h2>
      <div class="space-y-4">
        <div v-for="(skill, index) in skills" :key="index">
          <div class="flex items-center justify-between mb-1">
            <span class="text-sm font-medium">{{ skill.name }}</span>
            <span class="font-bold">{{ skill.score }}分</span>
          </div>
          <div class="w-full bg-gray-200 rounded-full h-2">
            <div
              class="h-2 rounded-full"
              :style="{ width: `${skill.score}%`, backgroundColor: skill.color }"
            ></div>
          </div>
        </div>
      </div>
    </div>

    <!-- 综合评语 -->
    <div class="bg-white rounded-lg shadow-lg p-4 mb-8">
      <h2 class="text-xl font-bold mb-4">综合评语</h2>
      <p class="text-gray-700 text-sm leading-relaxed">
        您的整体表现非常出色，特别是在产品展示和内容运营方面展现出极强的专业能力。图片制作精良，构图合理，色彩搭配专业。商品标题准确传达卖点，详情页面结构清晰。建议在跨平台运营方面进一步提升，适应不同平台的运营特点，实现更好的销售转化。
      </p>
    </div>

    <!-- 平台得分 -->
    <div class="bg-white rounded-lg shadow-lg p-6 mb-8">
      <h2 class="text-xl font-bold mb-6 border-b pb-2">平台得分明细</h2>
      <div class="grid grid-cols-2 gap-6">
        <div
          v-for="(platform, index) in platformDetails"
          :key="index"
          class="rounded-xl border border-gray-200 p-5 from-white via-gray-50 to-gray-100 shadow-md"
        >
          <!-- 平台头部 -->
          <div class="flex items-center space-x-4 mb-5">
            <i :class="platform.icon + ' text-2xl ' + platform.iconColor"></i>
            <div>
              <div class="text-lg font-semibold text-gray-800">{{ platform.name }}</div>
              <div class="text-xl font-bold" :class="platform.scoreColor">
                {{ platform.score }} 分
              </div>
            </div>
          </div>

          <!-- 模块打分 -->
          <div class="space-y-4">
            <div
              v-for="(module, mIndex) in platform.modules"
              :key="mIndex"
              class="space-y-1"
            >
              <div class="flex justify-between items-center text-sm text-gray-600">
                <span>{{ module.name }}</span>
              </div>
              <div class="w-full bg-gray-200 rounded-full h-2 overflow-hidden">
                <div
                  class="h-2 rounded-full transition-all duration-300"
                  :style="{
                    width: `${((module.score / module.max) * 100).toFixed(2)}%`,
                    backgroundColor: platform.moduleColor,
                  }"
                ></div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="flex justify-end mt-4 export-btn">
      <button
        @click="downloadPDF"
        class="px-4 py-2 bg-blue-600 text-white rounded hover:bg-blue-700 flex items-center space-x-2"
      >
        <i class="fas fa-file-pdf"></i>
        <span>导出成绩</span>
      </button>
    </div>
  </div>
</div>
<div v-else>
  <p class="text-center text-gray-400">加载中...</p>
</div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import html2pdf from "html2pdf.js";
import * as echarts from "echarts";
import { getTeamInfo as getTeamInfoApi } from "@/api/race/teamMenbers/index";
import { get } from "@/api/race/score/index";
import { ElLoading } from "element-plus";
import {
  page as pagePlatformScore, // ✅ 正确导入函数
  PageFace as PlatformScorePageFace,
  evaluateAI
} from "@/api/race/platformScore/index";

import { teamPage } from "@/api/race/worksGrade/index";


const grade = ref(0);
const pageHide = ref(true);
const submitted = ref(false);
const showEvaluation = ref(false);
const showAIEvaluationBtn = ref(false);
const schedules = ref({
  name: "",
  startTime: "",
  endTime: "",
  score: 0,
  mediaScore: 0,
  totalScore: 0,
  ranking: 0,
  prize: "",
});
const teamInfo = ref({
  name: "",
  degree: "",
  province: "",
  school: 0,
});
const platformScoreInfo = ref();
const teacher = ref({});
const teamMenbers = ref({});
const bestPlatformList = ref([]);
const worstPlatformList = ref([]);
const platformMap = {
  0: { name: "亚马逊", tips: "产品描述细致入微，图片展示专业，标题优化出色" },
  1: { name: "速卖通", tips: "产品描述细致入微，图片展示专业，标题优化出色" },
  2: { name: "Shopee", tips: "产品描述细致入微，图片展示专业，标题优化出色" },
  4: { name: "Ozon", tips: "产品描述细致入微，图片展示专业，标题优化出色" },
};
const pdfTarget = ref(null);
const pageFace = ref<PlatformScorePageFace>({
  pageNo: 1,
  pageSize: 10,
  teamId: undefined,
  scheduleId: undefined,
});
async function getWorks() {
  const res = await pagePlatformScore(pageFace.value);
  console.log(res);

  submitted.value = false;
  showEvaluation.value = false;
  showAIEvaluationBtn.value = false;

  if (res.list.length > 0) {
    const allSubmitted = res.list.every(item => item.status === 1);
    submitted.value = allSubmitted;

    if (allSubmitted) {
      const hasEvaluated = res.list.every(item => item.evaluated === 1);
      if (hasEvaluated) {
        showEvaluation.value = true;
      } else {
        showAIEvaluationBtn.value = true;
      }
    }
  }
}
function downloadPDF() {
  if (!pdfTarget.value) return;

  const element = pdfTarget.value;
  const btnWrapper = document.querySelector(".export-btn"); // ✅ 找到按钮

  if (btnWrapper) btnWrapper.style.display = "none"; // ✅ 导出前隐藏

  html2pdf()
    .set({
      margin: 0, // 我们自己已经处理好了留白
      filename: "能力评估报告.pdf",
      image: { type: "jpeg", quality: 0.98 },
      html2canvas: {
        scale: 2,
        scrollY: 0,
        width: 900, // ⚠️ 关键，锁定 canvas 渲染宽度
      },
      jsPDF: {
        unit: "px",
        format: [800, element.scrollHeight], // ⚠️ 自动高度，防止裁剪
        orientation: "portrait",
      },
    })
    .from(element)
    .save()
    .then(() => {
      if (btnWrapper) btnWrapper.style.display = "flex"; // 恢复显示
    });
}
function getPlatformGradeStats(dataList) {
  const platformGrades = {}; // { type: [grades] }

  dataList.forEach((item) => {
    if (!platformGrades[item.type]) {
      platformGrades[item.type] = [];
    }
    platformGrades[item.type].push(item.grade);
  });

  const platformAverages = Object.entries(platformGrades).map(([type, grades]) => {
    const avg = grades.reduce((a, b) => a + b, 0) / grades.length;
    return { type: Number(type), average: parseFloat(avg.toFixed(2)) };
  });

  const maxScore = Math.max(...platformAverages.map((p) => p.average));
  const minScore = Math.min(...platformAverages.map((p) => p.average));

  const bestPlatforms = platformAverages.filter((p) => p.average === maxScore);
  const worstPlatforms = platformAverages.filter((p) => p.average === minScore);

  return { bestPlatforms, worstPlatforms };
}


const evaluating = ref(false);
let interval;
let loadingInstance = null;


async function runAIEvaluation() {
  try {
    evaluating.value = true;

    // 显示加载动画（全屏或区域）
    loadingInstance = ElLoading.service({
      lock: true,
      text: "AI评分中，请稍候...",
      background: "rgba(0, 0, 0, 0.3)",
    });

    const res = await evaluateAI({
      teamId: pageFace.value.teamId,
      scheduleId: pageFace.value.scheduleId,
    });

    if (res) {
      ElMessage.success("AI评分已提交，正在等待完成...");
      interval = setInterval(checkEvaluatedStatus, 3000);
    } else {
      ElMessage.error("评分提交失败");
      evaluating.value = false;
      if (loadingInstance) loadingInstance.close();
    }
  } catch (e) {
    console.error("AI评分失败", e);
    ElMessage.error("服务器异常");
    evaluating.value = false;
    if (loadingInstance) loadingInstance.close();
  }
}
async function checkEvaluatedStatus() {
 const res = await pagePlatformScore(pageFace.value);
  console.log("实时查询:"+res);
  if (res.list?.some(w => w.evaluated)) {
    ElMessage.success("AI评分完成！");
    clearInterval(interval);
    evaluating.value = false;
    if (loadingInstance) loadingInstance.close();

    showEvaluation.value = true;
    showAIEvaluationBtn.value = false;
    location.href = location.href;
  }
}
async function getTeamInfo() {
  const res = await getTeamInfoApi();
  if (res && res.schedules) {
    pageFace.value.teamId = res.teamsDO.id;
    pageFace.value.scheduleId = res.schedules.id;
    teamInfo.value = res.teamsDO;
  teacher.value = res.teachers;
  teamMenbers.value = res.teamMenbers;
    schedules.value = res.schedules;
    const resData = await get({
      teamId: Number(res.teamsDO.id),
      scheduleId: Number(res.schedules.id),
    });
    const platformScore = await pagePlatformScore({
      teamId: Number(res.teamsDO.id),
      scheduleId: Number(res.schedules.id),
      pageNo: 1,
      pageSize: 4,
    });
    const teamWorksGrade = await teamPage({
      teamId: Number(res.teamsDO.id),
      scheduleId: Number(res.schedules.id),
      pageNo: 1,
      pageSize: 4,
    });
    if (teamWorksGrade) {
      teamworks.value = teamWorksGrade.list;
    }
    console.log(platformScore);

    const grades = platformScore.list.map((item) => item.grade);
    const total = grades.reduce((sum, val) => sum + val, 0);
    const avg = total / grades.length;

    grade.value = parseFloat(avg.toFixed(2)); // 保留两位小数
    platformScoreInfo.value = platformScore.list;
    console.log(resData)
    if (resData) {
      schedules.value.score = resData.score;
      schedules.value.mediaScore = resData.mediaScore;
      schedules.value.totalScore = resData.totalScore;
      schedules.value.ranking = resData.ranking;
      schedules.value.prize = resData.prize;
      pageHide.value = false;
      await getWorks();
    } else {
      pageHide.value = true;
    }
  } else {
    pageHide.value = true;
  }
}


const skills = ref([
  { name: "美工能力", score: 0, color: "#4F46E5" },
  { name: "标题能力", score: 0, color: "#7C3AED" },
  { name: "详情能力", score: 0, color: "#EC4899" },
]);
const platformModulesMap = {
  0: [
    // 亚马逊
    { name: "店铺信息", max: 19 },
    { name: "退货处理", max: 8 },
    { name: "税务信息", max: 4 },
    { name: "运费模板", max: 11 },
    { name: "营销中心", max: 14 },
    { name: "商品信息", max: 125 },
  ],
  1: [
    // 速卖通
    { name: "店铺信息", max: 25 },
    { name: "运费模板", max: 6 },
    { name: "商品上架", max: 100 },
    { name: "订单处理", max: 7 },
    { name: "营销活动", max: 54 },
    { name: "收款处理", max: 4 },
  ],
  2: [
    // Shopee
    { name: "店铺信息", max: 15 },
    { name: "商品编辑", max: 155 },
    { name: "订单处理", max: 13 },
    { name: "营销活动", max: 73 },
    { name: "客户评价", max: 7 },
    { name: "数据监控", max: 6 },
  ],
  4: [
    // Ozon
    { name: "店铺信息", max: 50 },
    { name: "商品上架", max: 120 },
    { name: "订单处理", max: 20 },
    { name: "营销活动", max: 16 },
    { name: "订单履约", max: 6 },
    { name: "服务评分", max: 35 },
  ],
};

function buildPlatformDetails(dataList) {
  const grouped = {};
  dataList.forEach((item) => {
    if (!grouped[item.type]) grouped[item.type] = [];
    grouped[item.type].push(item);
  });

  const platformDetails = [];

  for (const type in grouped) {
    const items = grouped[type];
    const meta = platformMeta[type];
    const moduleDefs = platformModulesMap[type] || [];

    const avgGrade = items.reduce((sum, cur) => sum + cur.grade, 0) / items.length;

    const moduleSums = Array(moduleDefs.length).fill(0);
    let validCount = 0;

    items.forEach((item) => {
      const details = item.gradeDetail.split(",").map(Number);
      if (details.length >= moduleDefs.length) {
        for (let i = 0; i < moduleDefs.length; i++) {
          moduleSums[i] += details[i];
        }
        validCount++;
      }
    });

    const modules = moduleDefs.map((mod, idx) => ({
      name: mod.name,
      max: mod.max,
      score: validCount ? parseFloat((moduleSums[idx] / validCount).toFixed(2)) : 0,
    }));

    platformDetails.push({
      name: meta.name,
      score: parseFloat(avgGrade.toFixed(2)),
      icon: meta.icon,
      iconColor: meta.iconColor,
      scoreColor: meta.scoreColor,
      moduleColor: meta.moduleColor,
      modules,
    });
  }

  return platformDetails;
}

const platformRadarDefs = {
  0: [
    // 亚马逊
    { name: "主图评分", source: "imgGrade", max: 100 },
    { name: "标题能力", source: "titleGrade", max: 100 },
    { name: "详情描述", source: "detailGrade", max: 100 },
    { name: "店铺信息", source: "gradeDetail[0]", max: 100 },
    { name: "商品上架", source: "gradeDetail[1]", max: 100 },
    { name: "营销活动", source: "gradeDetail[2]", max: 100 },
  ],
  1: [
    // 亚马逊
    { name: "主图评分", source: "imgGrade", max: 100 },
    { name: "标题能力", source: "titleGrade", max: 100 },
    { name: "详情描述", source: "detailGrade", max: 100 },
    { name: "店铺信息", source: "gradeDetail[0]", max: 100 },
    { name: "商品上架", source: "gradeDetail[1]", max: 100 },
    { name: "营销活动", source: "gradeDetail[2]", max: 100 },
  ],
  2: [
    // Shopee
    { name: "主图评分", source: "imgGrade", max: 100 },
    { name: "标题能力", source: "titleGrade", max: 100 },
    { name: "详情描述", source: "detailGrade", max: 100 },
    { name: "店铺信息", source: "gradeDetail[0]", max: 30 }, // Shopee 店铺运营 30分
    { name: "商品上架", source: "gradeDetail[1]", max: 100 },
    { name: "营销活动", source: "gradeDetail[2]", max: 25 },
  ],
  4: [
    // Ozon
    { name: "主图评分", source: "imgGrade", max: 100 },
    { name: "标题能力", source: "titleGrade", max: 100 },
    { name: "详情描述", source: "detailGrade", max: 100 },
    { name: "店铺信息", source: "gradeDetail[0]", max: 50 }, // Ozon 店铺运营 50分
    { name: "商品上架", source: "gradeDetail[1]", max: 120 },
    { name: "营销活动", source: "gradeDetail[2]", max: 20 },
  ],
  // 可继续添加 type: 1 速卖通等
};

// 定义 DOM 引用
const overallRadarChart = ref(null);
const YmxRadarChart = ref(null);
const smtRadarChart = ref(null);
const spRadarChart = ref(null);
const OzonRadarChart = ref(null);
function getSkillsAverage(dataList) {
  let totalImg = 0,
    totalTitle = 0,
    totalDetail = 0;
  let count = 0;

  dataList.forEach((item) => {
    totalImg += parseFloat(item.imgGrade);
    totalTitle += parseFloat(item.titleGrade);
    totalDetail += parseFloat(item.detailGrade);
    count++;
  });

  return {
    img: count ? parseFloat((totalImg / count).toFixed(2)) : 0,
    title: count ? parseFloat((totalTitle / count).toFixed(2)) : 0,
    detail: count ? parseFloat((totalDetail / count).toFixed(2)) : 0,
  };
}
const platformDetails = ref([]);
const platformMeta = {
  0: {
    name: "亚马逊",
    icon: "fas fa-shopping-bag",
    iconColor: "text-orange-500",
    scoreColor: "text-orange-500",
    moduleColor: "#f97316",
  },
  1: {
    name: "速卖通",
    icon: "fas fa-shopping-cart",
    iconColor: "text-red-500",
    scoreColor: "text-red-500",
    moduleColor: "#ef4444",
  },
  2: {
    name: "Shopee",
    icon: "fas fa-store",
    iconColor: "text-pink-500",
    scoreColor: "text-pink-500",
    moduleColor: "#ec4899",
  },
  4: {
    name: "Ozon",
    icon: "fas fa-music",
    iconColor: "text-blue-500",
    scoreColor: "text-blue-500",
    moduleColor: "#3b82f6",
  },
};
onMounted(async () => {

  await getTeamInfo(); // 等数据拿到再绘图
  const data = platformScoreInfo.value;
  const { bestPlatforms, worstPlatforms } = getPlatformGradeStats(data);

  bestPlatformList.value = bestPlatforms;
  worstPlatformList.value = worstPlatforms;
  console.log(bestPlatformList.value);
  platformDetails.value = buildPlatformDetails(platformScoreInfo.value);

  const skillAvg = getSkillsAverage(platformScoreInfo.value);

  skills.value = [
    { name: "美工能力", score: skillAvg.img, color: "#4F46E5" },
    { name: "标题能力", score: skillAvg.title, color: "#7C3AED" },
    { name: "详情能力", score: skillAvg.detail, color: "#EC4899" },
  ];

  const allData = platformScoreInfo.value; // 所有评分数据
  const amazon = allData.filter((item) => item.type === 0);
  const aliexpress = allData.filter((item) => item.type === 1);
  const shopee = allData.filter((item) => item.type === 2);
  const ozon = allData.filter((item) => item.type === 4);

  // 总体评分（可以用默认 indicator）
  const overallDefs = [
    { name: "主图评分", source: "imgGrade", max: 100 },
    { name: "标题能力", source: "titleGrade", max: 100 },
    { name: "详情描述", source: "detailGrade", max: 100 },
    { name: "店铺信息", source: "gradeDetail[0]", max: 100 },
    { name: "商品上架", source: "gradeDetail[1]", max: 100 },
    { name: "店铺运营", source: "gradeDetail[2]", max: 100 },
  ];

  const overallIndicators = overallDefs.map((i) => ({ name: i.name, max: 100 }));
  const overallRadar = getRadarAverageValue(allData, overallDefs);
  renderRadarChart(
    overallRadarChart,
    "总体评分",
    {
      area: "rgba(79, 70, 229, 0.4)",
      line: "#4F46E5",
    },
    overallRadar,
    overallIndicators
  );

  // 亚马逊
  const amazonDefs = platformRadarDefs[0];
  renderRadarChart(
    YmxRadarChart,
    "亚马逊",
    {
      area: "rgba(249, 115, 22, 0.4)",
      line: "#f97316",
    },
    getRadarAverageValue(amazon, amazonDefs),
    amazonDefs.map((i) => ({ name: i.name, max: 100 }))
  );

  // 速卖通（如果定义了）
  const aliDefs = platformRadarDefs[1];
  if (aliDefs) {
    renderRadarChart(
      smtRadarChart,
      "速卖通",
      {
        area: "rgba(239, 68, 68, 0.4)",
        line: "#ef4444",
      },
      getRadarAverageValue(aliexpress, aliDefs),
      aliDefs.map((i) => ({ name: i.name, max: 100 }))
    );
  }

  // Shopee
  const shopeeDefs = platformRadarDefs[2];
  renderRadarChart(
    spRadarChart,
    "Shopee",
    {
      area: "rgba(236, 72, 153, 0.4)",
      line: "#ec4899",
    },
    getRadarAverageValue(shopee, shopeeDefs),
    shopeeDefs.map((i) => ({ name: i.name, max: 100 }))
  );

  // Ozon
  const ozonDefs = platformRadarDefs[4];
  renderRadarChart(
    OzonRadarChart,
    "Ozon",
    {
      area: "rgba(59, 130, 246, 0.4)",
      line: "#3b82f6",
    },
    getRadarAverageValue(ozon, ozonDefs),
    ozonDefs.map((i) => ({ name: i.name, max: 100 }))
  );
});

function getRadarAverageValue(dataList, defs) {
  const sums = Array(defs.length).fill(0);
  let count = 0;

  dataList.forEach((item) => {
    defs.forEach((def, idx) => {
      let raw = 0;
      if (def.source.startsWith("gradeDetail[")) {
        const match = def.source.match(/gradeDetail\[(\d+)\]/);
        if (match) {
          const i = parseInt(match[1]);
          const grades = item.gradeDetail.split(",").map(Number);
          raw = grades[i] ?? 0;
        }
      } else {
        raw = parseFloat(item[def.source]) ?? 0;
      }
      sums[idx] += (raw / def.max) * 100; // 转成“标准百分制”
    });
    count++;
  });

  if (count === 0) return Array(defs.length).fill(0);

  return sums.map((val) => parseFloat((val / count).toFixed(2)));
}

function renderRadarChart(domRef, name, color, value, indicators) {
  if (!domRef.value) return;

  const chart = echarts.init(domRef.value);
  const option = {
    animation: false,
    tooltip: { trigger: "item" },
    radar: {
      indicator: indicators, // 使用传入的
      radius: "50%",
    },
    series: [
      {
        type: "radar",
        data: [
          {
            value,
            name,
            areaStyle: { color: color.area },
            lineStyle: { color: color.line },
          },
        ],
      },
    ],
  };
  chart.setOption(option);
}
</script>

<style scoped>
.min-h-screen {
  min-height: 1024px;
}

@media print {
  .export-btn {
    display: none !important;
  }
}
</style>
