<!--
 * @Author: lijiangdong
 * @Date: 2024-02-21 16:24:20
 * @LastEditTime: 2024-03-05 10:00:32
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\judges\works\score.vue
 * @Description: 作品方案评分
-->

<template>
  <div class="page">
    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item :to="{ path: '/judges/index' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/judges/competition' }">作品列表</el-breadcrumb-item>
      <el-breadcrumb-item>作品详情</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-item title-time">
      <div class="title-left flex items-center">
        <img width="32" height="32" src="@/assets/imgs/contestant/w_icon.png" />
        <div class="pl-10px">
          <div>{{ works.teamId }} {{ works.teamName }}</div>
          <div class="title-small">{{ works.name }}</div>
        </div>
      </div>
      <div class="title-right flex items-center">
        <div class="title-right-f">
          <div class="title-right-text">总得分</div>
          <div class="title-right-num">{{ grade }}</div>
        </div>
        <div class="title-right-b">
          <span class="right-btn-re" @click="returnPage">返回</span>
          <span class="right-btn-sub" @click="submitScore">提交分数</span>
        </div>
      </div>
    </div>

    <div class="body">
      <el-row :gutter="20">
        <el-col :span="workVideosUrl ? 8 : 16">
          <div class="page-item works">
            <div class="pdf-body">
              <PDF :url="worksUrl" v-if="worksUrl" />
            </div>
          </div>
        </el-col>
        <el-col :span="8" v-if="workVideosUrl">
          <div class="page-item works">
            <div class="video-body">
              <video
                class="works-video"
                :src="workVideosUrl"
                width="100%"
                height="100%"
                controls
                @contextmenu.prevent="true"
                controlsList="nodownload"
              ></video>
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="page-item">
            <div class="form-item" v-for="(item, index) in gradeInput" :key="index">
              <div class="flex items-center">
                <img width="18" height="18" src="@/assets/imgs/contestant/point_icon.png" />
                <div style="padding-left: 4px;">{{ item.name }}</div>
              </div>
              <div class="form-item-tips mt-10px">
                <div v-for="(text, index) in item.text" :key="index">{{ Number(index + 1) }}. {{ text }}</div>
              </div>
              <el-input class="mt-8px" @input="onChange(item, index)" v-model="item.tips" placeholder="请输入内容" type="textarea" />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from '@element-plus/icons-vue'
import PDF from '@/components/pdf/index.vue'
import { update as updateWorks, get as getWorks } from '@/api/race/worksGrade/index'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
const router = useRouter()

const grade = ref(0)
const gradeInput = ref([
  {
    name: '图像质量（6分）',
    text: ['细节呈现（2分）：图像是否清晰、细腻，能否展示产品质感与细节。', '创意表现（2分）：构图、配色、视角是否新颖，是否具吸引力。', '视觉优化（2分）：是否经过裁剪、修图、调色、文字排版等处理以提升视觉效果。'],
    num: 6,
    tips: '',
  },
  {
    name: '契合任务要求（10分）',
    text: ['卖点展示（5分）：图像是否准确呈现产品特点、核心卖点与使用场景。', '风格匹配（5分）：是否符合特定东盟国家的文化审美、色彩习惯、视觉偏好。'],
    num: 10,
    tips: '',
  },
  {
    name: 'AI工具应用（4分）',
    text: ['AI使用合理性（2分）：是否使用AI进行图像生成/优化，并合理控制prompt、布局、风格等。', 'AI工具熟练度与创意融合（2分）：是否展现对AI功能（如图像增强、遮挡修复、风格迁移等）的熟练运用，作品是否展现技术与美感的融合。',],
    num: 4,
    tips: '',
  },
])
const gradeInput_1 = ref([
  {
    name: '技术创新性（25分）',
    text: ['AI技术创新性（9分）：是否具备原创算法、模型或架构，体现一定研发深度或突破性。', '系统复杂性与闭环能力（6分）：是否完成数据处理、AI输出、结果反馈的闭环，技术链条是否完整，是否具备一定的技术壁垒。', '技术赋能效果（10分）：AI是否显著提升效率、精度、智能化程度，助力业务升级。'],
    num: 25,
    tips: '',
  },
  {
    name: '场景契合度（30分）',
    text: ['跨境业务适配度（10分）：是否精准聚焦跨境核心环节（如选品、客服、营销、物流等）。', '应用实效与问题解决（10分）：是否识别明确的业务痛点，有清晰落地路径并产出实际成果。', '用户体验与交互优化（10分）：是否从用户行为出发设计交互，提升使用便利性与体验流畅性。'],
    num: 30,
    tips: '',
  },
  {
    name: '商业可行性（30分）',
    text: ['盈利模式与市场路径（10分）：是否有清晰客户定位、变现逻辑、商业价值闭环与发展方向。', '数据验证与支撑材料（10分）：是否提供有效的试点、验证数据或合作案例作为支撑依据。','复制能力与拓展潜力（10分）：是否具备横向平台迁移能力、地区复制能力及持续发展潜力。'],
    num: 30,
    tips: '',
  },
  {
    name: '协同价值度（15分））',
    text: ['中国—东盟跨境市场潜力（5分）：项目是否基于真实中国—东盟跨境市场，分析中国—东盟国家的核心需求与消费趋势，具备明显的市场契合度和发展潜力。', '本地化适应与合规考量（5分）：是否针对多语言、文化差异、法规制度设计本地化解决路径。','落地中国—东盟跨境市场路径与资源保障（5分）：项目是否具备清晰的中国—东盟跨境市场落地路径，是否有对接必要的本地资源，具备实际可行性与可持续推进能力。'],
    num: 15,
    tips: '',
  },
])

const worksUrl = ref('')
const workVideosUrl = ref('')
const works = ref({
  teamId: '',
  teamName: '',
  name: '',
  url: '',
  grade: 0,
  gradePoint: '',
  workId: ''
})

const getWorksDetail = async () => {
  const id = router.currentRoute.value.query.id
  const type = router.currentRoute.value.query.type
  if (String(type) === '2') {
    gradeInput.value = gradeInput_1.value
  }
  console.log(router.currentRoute);
  const res = await getWorks({ id: Number(id) })
  console.log(res);
  if(!res) return;
  worksUrl.value = res.url
  workVideosUrl.value = res.attachmentUrl
  grade.value = res.grade
  if (res && res.gradePoint) {
    gradeInput.value.forEach((item, index) => {
      item.tips = res.gradePoint.split(',')[index]
    })
  }

  works.value = res
}

const submitScore = async () => {
  let flag = true
  gradeInput.value.forEach((item) => {
    if (item.tips === '') {
      flag = false
    }
  })
  if (flag) {
    let gradePoint = ''
    gradeInput.value.forEach((item, index) => {
      gradePoint += `${item.tips}`
      if (index !== gradeInput.value.length - 1) {
        gradePoint += ','
      }
    })

    await updateWorks({
      id: Number(router.currentRoute.value.query.id),
      grade: grade.value,
      gradePoint: gradePoint,
      teamId: Number(works.value.teamId),
      workId: Number(works.value.workId),
    })
    returnPage()
  } else {
    ElMessage.error('请填写完整分数')
  }
}

const returnPage = () => {
  router.go(-1)
}

const onChange = (item: any, index: number) => {
  let val = item.tips
  if (val === '') {
    grade.value = 0
  } else {
    const reg = /^[0-9]+(.[0-9]{0,1})?$/
    if (reg.test(val) && parseFloat(val) <= item.num && parseFloat(val) >= 0) {
      sumGrade()
    } else {
      // 如果值大于20,设置为20
      if (parseFloat(val) > item.num) {
        gradeInput.value[index].tips = item.num
        sumGrade()
      } else {
        gradeInput.value[index].tips = ''
        sumGrade()
      }
      ElMessage.error(`请输入0-${item.num}的分数`)
    }
  }
}


function sumGrade() {
  let sum = 0
  gradeInput.value.forEach((item) => {
    if (item.tips !== '') {
      sum += parseFloat(item.tips)
    }
  })
  grade.value = sum
}

onMounted(() => {
  getWorksDetail()
})



</script>

<style lang="scss" scoped>
.page {
  position: relative;
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  background-color: #F4F5F7;
  box-sizing: border-box;
}

.page-item {
  padding: 20px;
  margin-top: 20px;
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
    font-size: 18px;
    font-weight: 600;
    color: #3D3D3D;
  }

  .title-small {
    font-size: 16px;
    font-weight: 400;
    color: #666;
  }

  .title-right {

    .title-right-f {
      padding-right: 30px;
      text-align: center;
      border-right: 1px solid #D8D8D8;

      .title-right-text {
        font-size: 14px;
        font-weight: 400;
      }

      .title-right-num {
        font-size: 28px;
        font-weight: 400;
        color: #E94E45;
      }
    }

    .title-right-b {
      padding-left: 30px;

      .right-btn-re {
        display: inline-block;
        width: 88px;
        height: 36px;
        margin-right: 15px;
        font-size: 14px;
        font-weight: 400;
        line-height: 36px;
        color: #2742AC;
        text-align: center;
        cursor: pointer;
        border: 1px solid #2742AC;
        border-radius: 4px;
        box-sizing: border-box;
      }

      .right-btn-sub {
        display: inline-block;
        width: 88px;
        height: 36px;
        font-size: 14px;
        font-weight: 400;
        line-height: 36px;
        color: #fff;
        text-align: center;
        cursor: pointer;
        background: #2742AC;
        border-radius: 4px;
      }
    }
  }
}

.body {

  .works {
    height: 780px;
    padding: 35px 20px;

  }

  .form-item {

    &+.form-item {
      margin-top: 20px;
    }

    .form-item-tips {
      font-size: 14px;
      font-weight: 400;
      color: #666;
    }
  }
}

.pdf-body {
  height: 790px;
}

.video-body {
  height: 790px;
  overflow: auto;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  padding: 10px;
}

.works-video {
  width: 100%;
  height: 100%;
  object-fit: contain;
  border-radius: 4px;
}

/* 自定义滚动条样式 */
.video-body::-webkit-scrollbar {
  width: 8px;
}

.video-body::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

.video-body::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 4px;
}

.video-body::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

.embed-container embed {
  width: 100%;
  height: 100%;
  pointer-events: none; /* 禁用工具栏按钮 */
}
</style>