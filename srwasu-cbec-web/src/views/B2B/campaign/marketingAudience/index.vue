<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-08 16:34:26
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\marketingAudience\index.vue
 * @Descripttion: 
-->

<template>
  <div class="marketing-audience">
    <div class="marketing-audience-box">
      <header class="title">营销受众&创意设置</header>
      <main class="main">
        <header class="title">
          <span>（非必填）</span>
        </header>
        <section class="table-box">
          <div class="table-left">
            <div class="tabs">
              <el-tabs v-model="activeName" class="demo-tabs">
                <el-tab-pane label="定向锦囊" name="first">
                  <tab-table />
                </el-tab-pane>
                <el-tab-pane label="人群溢价设置" name="two">
                  <tab-table :tabs="twoList" />
                </el-tab-pane>
                <el-tab-pane label="地区溢价设置" name="three">
                  <tab-table :tabs="threeList" />
                </el-tab-pane>
              </el-tabs>
            </div>
          </div>
          <div class="table-right">
            <div class="right-title">计划信息</div>
            <div class="right-content">
              <div class="context-titles">
                <div class="right-label">计划名称</div>
                <div class="right-value">{{ appTilt }}</div>
              </div>
              <div class="context">
                <div class="value-card">
                  <span>每日预算</span>
                  <span>￥2</span>
                </div>
                <div class="value-card">
                  <span>出价</span>
                  <span>智能出价</span>
                </div>
                <div class="value-card">
                  <span>产品数</span>
                  <span>0</span>
                </div>
              </div>
            </div>
            <div class="right-footer">
              <div class="sub-title">重点推广人群数</div>
              <div class="right-footer-context">
                <div class="text">
                  根据人群分析，系统已为您勾选重点人群标签 1
                  个，您可以通过“调整人群&溢价”进行更多重点目标人群筛选
                </div>
                <div class="tags">
                  <div class="tag-item">
                    <span>人群标签数</span>
                    <span>0</span>
                  </div>
                  <div class="tag-item">
                    <span>人群标签数</span>
                    <span>1</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </section>
        <section class="setting-item">
          <header class="title">
            <span class="sub-title">智能创意设置设置后次日生效 </span>
            <span>（北京时间）</span>
          </header>
          <main class="layout">
            <div class="switch-item-box">
              <div class="switch-item">
                <span>智能标题</span>
                <span>
                  <el-switch size="small" v-model="isTitle" :active-text="isTitle ? '已开启' : '已关闭'" />
                </span>
              </div>
              <div class="switch-link">
                <span>根据相关商品的标题及属性信息，结合买家行为，智能生成个性化创意展示。 </span>
                <el-link type="primary" style="font-size: 12px">查看详情</el-link>
              </div>
            </div>
            <div class="switch-item-box">
              <div class="switch-item">
                <span>智能图片</span>
                <span>
                  <el-switch size="small" v-model="isImgs" :active-text="isImgs ? '已开启' : '已关闭'" />
                </span>
              </div>
              <div class="switch-link">
                <span>
                  系统会根据消费者兴趣特征，更改图片展示顺序，智能选出与消费者搜索诉求最相关的图片，有助于提升创意点击率。
                </span>
                <el-link type="primary" style="font-size: 12px">查看详情</el-link>
              </div>
            </div>
          </main>
        </section>
        <section class="setting-item">
          <header class="title">
            <span class="sub-title">高级设置 </span>
            <span>（非必填）</span>
          </header>
          <main class="layout">
            <div class="language-setting">国家、时段、多语言站点
              <el-button type="text" @click="openSettingDrawer">立即设置</el-button>
            </div>
          </main>
        </section>
        <section class="setting-item">
          <header class="title">
            <span class="sub-title">投放终端设置（非必填） </span>
            <span>该设置不与人群、地域叠加溢价，请放心设置</span>
          </header>
          <main class="layout">
            <div class="divice">
              <el-table border :data="tableData">
                <el-table-column type="selection" width="55" />
                <el-table-column prop="putIin" label="投放终端" />
                <el-table-column prop="inclination" label="倾斜度">
                  <template #default="{ row }">
                    <el-input v-model="row.inclination" placeholder="Please input">
                      <template #append>%</template>
                    </el-input>
                  </template>
                </el-table-column>

                <el-table-column prop="tiltSuggestion" label="倾斜建议">
                  <template #default="{ row }">
                    <span>{{ row.tiltSuggestion }}%</span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </main>
        </section>
      </main>
      <footer class="submit-btn">
        <span>
          <el-button type="primary" size="small" round plain @click="back">完成创建</el-button>
        </span>
        <span>
          <el-button type="primary" size="small" @click="back" round plain>返回推广设置</el-button>
        </span>
      </footer>
    </div>
  </div>
  <height-setting-drawer v-model:visiable="visiable" />
</template>
<script setup lang="ts">
import tabTable from './components/tabTable.vue'
import heightSettingDrawer from './components/heightSettingDrawer.vue'
import { useRouter } from "vue-router";
const router = useRouter();

const isTitle = ref<boolean>(false)
const isImgs = ref<boolean>(false)
const visiable = ref<boolean>(false)
const back = () => {
  router.back()
}
const activeName = ref<string>('first')
const twoList = ref<Array<{ id: string; text: string }>>([
  {
    id: '1',
    text: '店铺老客'
  },
  {
    id: '2',
    text: '优选人群'
  },
  {
    id: '3',
    text: '潜在访问偏好'
  },
  {
    id: '4',
    text: '潜在采购意向'
  }
])
const threeList = ref<Array<{ id: string; text: string }>>([
  {
    id: '1',
    text: '北美'
  },
  {
    id: '2',
    text: '欧洲'
  },
  {
    id: '3',
    text: '中南美'
  },
  {
    id: '4',
    text: '大洋洲'
  },
  {
    id: '5',
    text: '非洲'
  },
  {
    id: '6',
    text: '中东'
  },
  {
    id: '7',
    text: '亚洲'
  },
  {
    id: '8',
    text: '其他'
  }
])
const tableData: TableList[] = []
const openSettingDrawer = () => {
  visiable.value = true
}

const appTilt = ref<string>('')

const getLocalData = () => {
  const data = localStorage.getItem('createCampaign_formData')
  if (data) {
    const res = JSON.parse(data)
    if (res.appTilt) {
      appTilt.value = res.appTilt
    }
  }
}

onMounted(() => {
  getLocalData()
})
</script>
<style lang="less" scoped>
div {
  box-sizing: border-box;
}

.marketing-audience {
  width: 100%;
  padding: 20px 0 0 20px;

  .marketing-audience-box {
    width: 100%;
    padding: 32px 45px;

    .title {
      font-size: 18px;
      font-weight: 700;
      margin-bottom: 30px;
    }

    .main {
      font-size: 12px;

      .table-box {
        width: 100%;
        height: 478px;
        margin-top: 10px;
        display: flex;
        margin-bottom: 30px;

        .table-left {
          box-sizing: a;
          max-width: 1000px;
          min-width: 800px;
          width: 1000px;
          background-color: #fff;
          padding: 20px;

          :deep(.el-tabs__nav-wrap::after) {
            background: transparent;
          }
        }

        .table-right {
          color: #333;
          width: 220px;
          padding: 32px 0 0 32px;

          .right-title {
            margin-bottom: 20px;
          }

          .right-content {
            width: 100%;

            .context-titles {
              .right-label {
                color: #999;
              }

              margin-bottom: 20px;
            }

            .context {
              display: flex;
              flex-wrap: wrap;

              .value-card {
                padding: 0 30px 20px 0;
                display: flex;
                flex-direction: column;
                justify-content: center;

                span {
                  &:first-of-type {
                    color: #999;
                  }
                }
              }

              border-bottom: dashed 1px #999;
            }
          }

          .right-footer {
            .sub-title {
              font-size: 14px;
              padding-top: 20px;
              padding-bottom: 10px;
            }

            .right-footer-context {
              .text {
                color: #999;
              }

              .tags {
                margin-top: 5px;
                display: flex;

                .tag-item {
                  display: flex;
                  flex-direction: column;
                  justify-content: center;

                  span {
                    &:first-of-type {
                      color: #999;
                      padding-right: 5px;
                    }
                  }
                }
              }
            }
          }
        }
      }

      .title {
        font-size: 12px;

        color: #999;
        height: 20px;
        margin-bottom: 12px;
      }

      .setting-item {
        .sub-title {
          color: rgb(51, 51, 51);
          font-size: 14px;
        }

        .layout {
          box-sizing: border-box;
          max-width: 1000px;
          min-width: 800px;
          width: 1000px;
          background-color: #fff;
          padding: 20px;
          margin-top: 10px;
          margin-bottom: 30px;
        }

        .switch-item-box {
          margin-bottom: 20px;

          .switch-item {
            display: flex;
            margin-bottom: 12px;

            >span {
              display: flex;
              align-items: center;

              &:nth-of-type(2) {
                padding-left: 10px;
              }
            }
          }

          .switch-link {
            display: flex;
            align-items: center;
          }
        }

        .language-setting {
          display: flex;
          align-items: center;

          .el-button {
            font-size: 12px;
            margin-left: 20px;
          }
        }
      }
    }

    .submit-btn {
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
