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
      <el-breadcrumb-item :to="{ path: '/judges/competition' }">方案作品列表</el-breadcrumb-item>
      <el-breadcrumb-item>方案作品详情</el-breadcrumb-item>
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
        <el-col :span="16">
          <div class="page-item works">
            <div class="pdf-body">
              <PDF :url="worksUrl" v-if="worksUrl" />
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
    name: '产品介绍（满分10分）',
    text: ['详细性与全面性（6分）：评估是否详尽地介绍了产品的关键属性，包括但不限于产品定价、型号、属性、尺寸、颜色、材质、功能、使用场景等。', '信息准确性与表述清晰度（4分）：评估提供信息的准确性及其表述是否清晰、专业。'],
    num: 10,
    tips: '',
  },
  {
    name: '选品理由（满分10分）',
    text: ['市场需求对接（5分）：分析产品选择如何基于深入的市场需求调研。', '目标受众分析（5分）：评估对目标用户群体的理解及选品对这一群体吸引力的分析。'],
    num: 10,
    tips: '',
  },
  {
    name: '市场分析（30分）',
    text: ['竞品分析深度（10分）：详尽地分析竞品情况，包括市场表现、优劣势对比等。', '市场细分与选择合理性（10分）：细致分析产品适用的国家市场和电商平台，确保匹配度高。', '市场趋势与发展预测（10分）：深入分析市场趋势和对产品未来发展的预测。'],
    num: 30,
    tips: '',
  },
  {
    name: '运营策划（40分）',
    text: ['营销素材设计与创意（10分）：评估营销素材的创意性和设计质量，包含产品标题、主图、营销图、详情页等内容的展示。', '营销活动规划与创新性（15分）：评估营销计划的针对性、创新性及预期效果。', '运营推广策略的全面性与实施可能性（15分）：评估推广策略的完整性及其可行性。'],
    num: 40,
    tips: '',
  },
  {
    name: '方案美观度（10分）',
    num: 10,
    text: ['视觉呈现与专业性（5分）：评估方案的视觉效果和专业性。', '多语种应用与国际化（5分）：评估方案是否采用了多语种，尤其是针对目标市场的语言。'],
    tips: '',
  },
])

const worksUrl = ref('')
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
  console.log(router.currentRoute);
  const res = await getWorks({ id: Number(id) })
  console.log(res);
  if(!res) return;
  worksUrl.value = res.url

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
.embed-container embed {
  width: 100%;
  height: 100%;
  pointer-events: none; /* 禁用工具栏按钮 */
}
</style>