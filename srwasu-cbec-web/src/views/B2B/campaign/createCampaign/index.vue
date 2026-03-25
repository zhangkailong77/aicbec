<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-08 16:36:11
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\createCampaign\index.vue
 * @Descripttion: 
-->
<template>
  <div class="create-campaign-box">
    <div class="create-campaign-content">
      <div class="create-campaign-title">营销推广设置</div>
      <div class="sub-card">
        <sub-title active title="选择您想要的推广位置">
          <div class="sub-item active">
            <div class="content-title">
              <span>搜索</span>
              <span>结果优质展示位</span>
              <span>（搜索推广）</span>
            </div>
            <div class="content-content">
              <p>在买家通过APP、PC和web搜索时，提升您的产品展示位次，曝光免费，按照点击付费</p>
            </div>
            <div class="content-img">
              <img src="data:image/png;base64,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" />
            </div>
          </div>
          <div class="sub-item">
            <div class="content-title">
              <span>信息流</span>
              <span>推荐展示位</span>
              <span>（推荐推广）</span>
            </div>
            <div class="content-content">
              <p>在国际站猜你喜欢、跨店推荐、购物车等位置定向推广买家感兴趣的产品</p>
            </div>
            <div class="content-img">
              <img src="data:image/png;base64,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" alt="" />
            </div>
          </div>
        </sub-title>
      </div>
      <div class="sub-card">
        <sub-title title="选择营销目标">
          <div class="sub-item">
            <div class="marketing-title">
              <span>货品营销</span>
            </div>
            <div class="marketing-content">
              <el-radio-group value="" disabled class="ml-4">
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">新品成长</el-radio>
                  </div>
                  <div class="tip">
                    在算法策略上提供新品加速通道，推动新品快速积累数据。
                    仅限店铺内90天内新发商品或者平台新品才能推广的专属推广计划。
                  </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">测品测款</el-radio>
                  </div>
                  <div class="tip">
                    针对同类产品或新款产品测试市场喜好适用。
                    在算法策略上为计划内商品提供流量均匀分配，从而达到测品测款，找出市场潜力商品的目的。
                  </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">爆品助推</el-radio>
                  </div>
                  <div class="tip">
                    建议重点推广店铺中的优品，爆品效果更佳。
                    在算法策略上为计划内商品提供更多优质流量分配，从而达到打造爆款的目的。
                  </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">优品抢位</el-radio>
                  </div>
                  <div class="tip">
                    仅限店铺内实力优品和爆品才能推广的专属推广计划。
                    支持为计划内商品设置抢位目标，通过设置投放流量，进行实时精准抢位。
                  </div>
                </div>
              </el-radio-group>
            </div>
          </div>
          <div class="sub-item">
            <div class="marketing-title">
              <span>买家人群营销</span>
            </div>
            <div class="marketing-content">
              <el-radio-group value="" disabled class="ml-4">
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">趋势明星</el-radio>
                  </div>
                  <div class="tip">
                    按市场风向主题聚合流量来适配店铺中适合推广的产品。
                    由算法挖掘行业高增长趋势和高性价比流量主题，按市场风向主题聚合推广。并在广告资源位上新增趋势明星专属的趋势云主题。
                  </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">优选买家人群</el-radio>
                  </div>
                  <div class="tip">
                    按高质量买家人群、地域国家人群来适配店铺中适合推广的产品。
                    基于店铺或行业的访客数据，按二级行业抓取重点买家人群画像特征，提供专属人群/国家引流方案，提升定向引流能力。
                  </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" size="small">趋势明星</el-radio>
                  </div>
                  <div class="tip"> 针对注册国际站180天内的新买家，精准引流。 </div>
                </div>
              </el-radio-group>
            </div>
          </div>
          <div class="sub-item active">
            <div class="marketing-title">
              <span>常规营销</span>
            </div>
            <div class="marketing-content">
              <el-radio-group :value="check" disabled class="ml-4">
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="1" checked size="small">定向推广</el-radio>
                  </div>
                  <div class="tip"> 按自身诉求自定义创建智能推广计划，做个性化设置推广 </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="2" size="small">关键词推广</el-radio>
                  </div>
                  <div class="tip"> 按词找人，匹配相应搜索行为的买家 </div>
                </div>
                <div class="marketing-item">
                  <div class="check">
                    <el-radio label="3" size="small">快速引流</el-radio>
                  </div>
                  <div class="tip"> 全店托管，挖掘潜力商品（当前仅支持创建一个计划） </div>
                </div>
              </el-radio-group>
            </div>
          </div>
        </sub-title>
      </div>
      <main class="content-main">
        <div class="plan-name">
          <header-title title="填写计划名称">
            <div class="plan-content">
              <el-input v-model="formData.appTilt" size="large" style="width: 383px" />
              <span style="padding-left: 30px"></span>
              <el-icon color="#00ac54" size="20px">
                <SuccessFilled />
              </el-icon>
            </div>
          </header-title>
        </div>
        <div class="plan-name">
          <header-title title="填写投放设置">
            <div class="plan-content toufang-item">
              <span class="content-label">
                <span>计划日预算</span>
                <span>
                  <el-tooltip class="box-item" effect="light" placement="bottom">
                    <template #content>
                      <div style="max-width: 300px">计划每日的消耗上限。例如：计划日预算如果
                        设置为200元，该计划当日的消耗不会超过 200元。</div>
                    </template>
                    <span style="display: flex; align-items: center; padding: 0 2px">
                      <el-icon size="16px" color="rgb(204, 204, 204)">
                        <QuestionFilled />
                      </el-icon>
                    </span>
                  </el-tooltip>
                  ：
                </span>
              </span>
              <span class="content-value">
                <span>￥</span>
                <el-input v-model="formData.dayBudget" style="width: 204px" @input="inputChange" /></span>
              <span style="padding-left: 30px" class="tip-error">
                <span v-if="!dayBudgetShow">
                  <el-icon color="#f34" size="16px">
                    <Warning />
                  </el-icon>
                  <span class="message">请设置不少于￥50的消耗上限。</span>
                </span>
                <el-icon color="#00ac54" size="16px" v-else>
                  <SuccessFilled />
                </el-icon>

              </span>
            </div>
            <div class="plan-content toufang-item">
              <span class="content-label">
                <span>周预算</span>
                <span>
                  <el-tooltip class="box-item" effect="light" placement="bottom">
                    <template #content>
                      <div style="max-width: 300px">周预算功能能够让你动态智能的分配自己的预
                        算，在一周预算不变的情况下，获取更多的流
                        量。举例：例如一周内网站高流量的那几天，
                        如果你当天的预算不足，系统将自动帮你增加
                        日预算的20%，每日最多允许超额扣费20%，
                        但是每周结算金额不超过日预算*7。周预算的
                        默认周期为周六至下周五（美国时间）共7 天。周预算=日预算*7</div>
                    </template>
                    <span style="display: flex; align-items: center; padding: 0 2px">
                      <el-icon size="16px" color="rgb(204, 204, 204)">
                        <QuestionFilled />
                      </el-icon>
                    </span>
                  </el-tooltip>
                  ：
                </span>
              </span>
              <span class="content-value">
                <el-switch active-value="0" inactive-value="1" v-model="formData.dayBudgetSwitch" size="large" />
              </span>
            </div>
            <div class="plan-content toufang-item">
              <span class="content-label">
                <span>出价</span>
                <span> ： </span>
              </span>
              <span class="content-value">
                <el-radio-group v-model="formData.bidType">
                  <el-radio :label="1">
                    <div class="radio-content">
                      <span> 行业智能出价 </span>
                      <span>
                        <el-tooltip class="box-item" effect="light" placement="bottom">
                          <template #content>
                            <div style="max-width: 300px">系统提供行业智能出价和手动出价两种方式。
                              行业智能出价，将基于行业出价水平、您的预
                              算、流量质量等为您智能调价，并通过机器学
                              习为您获取更多转化效果；手动出价，点击价
                              格=总消耗/总点击量，系统将给出出价建议，
                              并基于您的出价为您智能调整出价。受限于价
                              格限定、流量竞争环境变化等因素，手动设置
                              出价，可能会错失部分高价值流量，优化能力 弱于行业智能出价。</div>
                          </template>
                          <span style="display: flex; align-items: center; padding: 0 2px">
                            <el-icon size="16px" color="rgb(204, 204, 204)">
                              <QuestionFilled />
                            </el-icon>
                          </span>
                        </el-tooltip>
                      </span>
                    </div>
                  </el-radio>
                  <el-radio :label="2">
                    <div class="radio-content">
                      <span> 手动出价 </span>
                      <span>
                        <el-tooltip class="box-item" effect="light" placement="bottom">
                          <template #content>
                            <div style="max-width: 300px">您当前设置的出价为您的计划最高出价，最低
                              出价默认3元，系统将在您投放时，根据您的 流量转化率智能出价；</div>
                          </template>
                          <span style="display: flex; align-items: center; padding: 0 2px">
                            <el-icon size="16px" color="rgb(204, 204, 204)">
                              <QuestionFilled />
                            </el-icon>
                          </span>
                        </el-tooltip>
                      </span>
                    </div>
                  </el-radio>
                  <span class="content-message" v-if="formData.bidType === 2">
                    <span class="content-value">
                      <span>不超过￥</span>
                      <el-input v-model="formData.manualBidding" style="width: 204px" @input="inputChange" /></span>
                    <span style="padding-left: 30px" class="tip-error">
                      <span v-if="!manualBiddingShow">
                        <el-icon color="#f34" size="16px">
                          <Warning />
                        </el-icon>
                        <span class="message">请设置不少于￥50的消耗上限。</span>
                      </span>
                      <el-icon color="#00ac54" size="16px" v-else>
                        <SuccessFilled />
                      </el-icon>

                    </span>
                  </span>
                </el-radio-group>
              </span>
            </div>
          </header-title>
        </div>
        <div class="select-product">
          <header-title title="选择您想要推广的产品">
            <select-product-list ref="productRef" :list="formData.productIds" />
          </header-title>
          <header-title>
            <template #title>
              <span>关键词偏好</span>
              <span style="font-size: 12px; color: rgb(153 153 153)">（非必填）</span>
            </template>
            <key-word-list ref="keywordRef" :list="formData.keywordsids" />
          </header-title>
        </div>
      </main>
      <footer class="submit-box">
        <span>
          <el-button type="primary" round plain @click="createData">完成创建</el-button>
        </span>
        <span>
          <el-button type="primary" @click="openSettingMarketing" round plain>提交并设置营销受众</el-button>
        </span>
        <!-- <span style="padding-left: 30px" class="tip-error">
          <el-icon color="#f34" size="16px">
            <Warning />
          </el-icon>
          <el-icon color="#00ac54" size="16px" v-if="false">
            <SuccessFilled />
          </el-icon>
          <span class="message">请设置不少于￥50的消耗上限。</span>
        </span> -->
      </footer>
    </div>
  </div>
</template>

<script setup lang="ts">
import { SuccessFilled, Warning, QuestionFilled } from '@element-plus/icons-vue'
import subTitle from './components/subTitle.vue'
import headerTitle from './components/headerTitle.vue'
import selectProductList from './components/selectProductList.vue'
import keyWordList from './components/keyWordList.vue'
import { FormFace, create as createCampaign } from '@/api/B2B/campaign/index'
import { create as createPro } from '@/api/B2B/campaign/product'
import { create as createKey } from '@/api/B2B/campaign/keyword'
import { forEach } from '../../../../utils/tree';
const router = useRouter()

const formData = ref<any>({
  appTilt: '',
  dayBudget: null,
  dayBudgetSwitch: 'false',
  bidType: 1,
  manualBidding: '',
  keywordsids: [],
  productIds: [],
})

const productRef = ref<any>(null)
const keywordRef = ref<any>(null)

const openSettingMarketing = () => {
  let msg1 = productRef.value.tableData
  let msg2 = keywordRef.value.tableData
  formData.value.productIds = msg1
  formData.value.keywordsids = msg2

  localStorage.setItem('createCampaign_formData', JSON.stringify(formData.value))
  router.push('/b2b/marketingAudience')
}

const getLocalData = () => {
  const data = localStorage.getItem('createCampaign_formData')
  if (data) {
    const res = JSON.parse(data)
    formData.value = res
    // 设置dayBudgetShow
    if (res.dayBudget > 50) {
      dayBudgetShow.value = true
    }
    // 设置manualBiddingShow
    if (res.manualBidding > 50) {
      manualBiddingShow.value = true
    }

    if (formData.value.appTilt.indexOf('定向推广') > -1) {
      setAppTilt();
    }
  }
}

// 输入框验证
const manualBiddingShow = ref<boolean>(false)
const dayBudgetShow = ref<boolean>(false)
const inputChange = () => {
  const dayBudget = Number(formData.value.dayBudget)
  if (dayBudget > 50) {
    dayBudgetShow.value = true
  } else {
    dayBudgetShow.value = false
  }
  const manualBidding = Number(formData.value.manualBidding)
  if (manualBidding > 50) {
    manualBiddingShow.value = true
  } else {
    manualBiddingShow.value = false
  }
}

const check = ref<string>('1')

onMounted(() => {
  setAppTilt();
  getLocalData()
})

const setAppTilt = () => {
  const date = new Date()
  const year = date.getFullYear()
  const month = date.getMonth() + 1
  const day = date.getDate()
  // 获取时间戳
  const time = date.getTime()
  formData.value.appTilt = `定向推广-${year}${month}${day}${time}`
}

// createData
const createData = () => {
  let msg1 = productRef.value.tableData
  let msg2 = keywordRef.value.tableData
  formData.value.productIds = msg1
  formData.value.keywordsids = msg2
  console.log('formData', formData.value)

  let keywordids: string = ''
  if (formData.value.keywordsids.length > 0) {
    formData.value.keywordsids.forEach((item: any) => {
      keywordids += item.id + ','
    })
  }
  const data: FormFace = {
    appTilt: formData.value.appTilt,
    dayBudget: formData.value.dayBudget,
    dayBudgetSwitch: formData.value.dayBudgetSwitch,
    bidType: formData.value.bidType,
    manualBidding: formData.value.manualBidding,
    promoteKeywordDos: keywordids,
  }

  createCampaign(data).then(async (res) => {
    console.log('res', res)


    // 取msg1中的id
    let proList = []
    msg1.forEach(item => {
      proList.push({
        promotionId: res,
        productId: item.id,
        status: 0
      })
    })
    await createPro(proList)

    let keywordList = []
    msg2.forEach(item => {
      keywordList.push({
        keyword: item.keyword,
        promoteId: res,
        status: 0
      })
    })
    await createKey(keywordList)

    localStorage.removeItem('createCampaign_formData')

    setTimeout(() => {
      router.push('/b2b/campaign')
    }, 200);
  })
}

</script>

<style lang="less">
div {
  box-sizing: border-box;
}

.create-campaign-box {
  width: 100%;
  padding: 20px 0 0 20px;

  .create-campaign-content {
    width: 100%;
    padding: 32px 45px;

    .create-campaign-title {
      font-size: 18px;
      font-weight: 700;
      margin-bottom: 30px;
    }

    .sub-card {
      display: flex;
      padding: 0 0 20px;

      .content-title {
        font-size: 18px;
        color: #666;

        span {
          &:nth-of-type(1) {
            color: #000;
            font-weight: 700;
            padding-right: 5px;
          }

          &:nth-of-type(3) {
            font-size: 12px;
          }
        }
      }

      .content-content {
        margin: 0;
        padding: 0;
        color: #666;
        font-size: 14px;
        margin: 0 0 15px;
      }

      .content-img {
        width: 141px;
        height: 132px;
        margin: 0 auto;

        img {
          width: 100%;
          height: 100%;
        }
      }

      .marketing-title {
        vertical-align: middle;
        display: inline-block;
        font-weight: 700;
        margin-left: 5px;
        margin-bottom: 2px;
        font-size: 18px;
        padding-bottom: 10px;
        padding-left: 20px;
      }

      .marketing-content {
        .marketing-item {
          padding: 10px 0 10px 0px;

          .check {
            padding: 0 0 10px;

            .el-radio__input.is-disabled+span.el-radio__label {
              color: #000;
            }

            :deep(.el-radio) {
              font-size: 12px;
              color: #000;
            }
          }

          .tip {
            color: #999;
            font-size: 12px;
          }
        }
      }
    }

    .content-main {
      box-sizing: border-box;
      max-width: 1320px;
      min-width: 1056px;

      .plan-name {
        width: 100%;

        .plan-content {
          width: 100%;
          // padding-top: 10px;
          // padding: 20px;
          // margin-bottom: 30px;
          background: #fff;
          border-radius: 6px;
          background-color: #fff;
          display: flex;
          align-items: center;
        }

        .toufang-item {
          margin-bottom: 0px;

          font-size: 12px;
          height: 42px;
          line-height: 42px;
          padding-bottom: 10px;
          display: flex;
          align-items: center;

          .content-label {
            width: 100px;
            display: flex;
            justify-content: flex-end;

            >span {
              &:nth-of-type(2) {
                display: flex;
                align-items: center;
                padding: 0 2px;
              }
            }
          }

          .content-value {
            margin-left: 5px;
            padding-left: 8px;

            >span {
              &:nth-of-type(1) {
                padding-right: 8px;
              }
            }

            .radio-content {
              display: flex;
              align-items: center;
            }

            .content-message {
              font-size: 12px;
              display: flex;
              align-items: center;
            }
          }

          .tip-error {
            display: flex;
            align-items: center;

            .message {
              padding-left: 5px;
            }
          }
        }
      }

      .select-product {}
    }

    .submit-box {
      display: flex;
      align-items: center;
      font-size: 12px;

      >span {
        padding-left: 20px;
      }

      .tip-error {
        display: flex;
        align-items: center;
      }
    }
  }
}
</style>
