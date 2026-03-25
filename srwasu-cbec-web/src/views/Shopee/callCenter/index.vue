<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-18 10:54:46
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-25 09:45:46
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="call-center-box-index">
    <div class="carousel">
      <el-carousel trigger="click" height="66px" width="100%">
        <el-carousel-item v-for="(item, index) in imgList" :key="index">
          <img :src="item" style="width: 100%;" />
        </el-carousel-item>
      </el-carousel>
    </div>
    <div class="notice default">
      <header class="title-box">
        <span class="title">行销公告</span>
        <el-link :underline="false" type="primary">更多
          <el-icon class="el-icon--right">
            <ArrowRight />
          </el-icon>
        </el-link>
      </header>
    <section class="notice-box">
      <main class="item-box">
        <p class="item-title">Stream More Win More</p>
        <p class="item-content">🏆🏆🏆The Stream More Win More Contest rewards 200 WINNERS WEEKLY with a prize pool of
          RM 80,000! Just stream on Shopee Live and complete easy missions to earn points and win!</p>
        <p class="item-footer">
          <span class="new">新</span>
          <span> · 今天00：00</span>

        </p>

      </main>
      <main class="item-box">
        <p class="item-title">Stream More Win More</p>
        <p class="item-content">🏆🏆🏆The Stream More Win More Contest rewards 200 WINNERS WEEKLY with a prize pool of
          RM 80,000! Just stream on Shopee Live and complete easy missions to earn points and win!</p>
        <p class="item-footer">
          <span class="new">新</span>
          <span> · 今天00：00</span>

        </p>

      </main>
      <main class="item-box">
        <p class="item-title">Stream More Win More</p>
        <p class="item-content">🏆🏆🏆The Stream More Win More Contest rewards 200 WINNERS WEEKLY with a prize pool of
          RM 80,000! Just stream on Shopee Live and complete easy missions to earn points and win!</p>
        <p class="item-footer">
          <span class="new">新</span>
          <span> · 今天00：00</span>

        </p>

      </main>
    </section>
    </div>
    <div class="activity default">
      <header class="title-box">
        <span class="title">Shopee活动</span>
      </header>
      <section class="new-active">
        <el-carousel :autoplay="false" ref="carouselActiveRef">
          <el-carousel-item v-for="(items, index) in carouselCom(activeList)" :key="index">
            <div class="new-active-box">
              <div class="active-item" v-for="(item, indes) in items" :key="indes">
                <div class="active-img">
                  <img :src="item.url" />
                  <span class="tips">{{ item.type }}</span>
                </div>
                <div class="active-title">{{ item.title }}</div>

              </div>
            </div>
          </el-carousel-item>
        </el-carousel>
        <nav class="active-pagination">
          <span class="new-title">新活动</span>
          <span>
            <el-space :size="16">
              <el-link :underline="false" :icon="ArrowLeft" :disabled="current == 1" @click="handlerPagination(-1)" />
              <span>{{ current }}</span>

              /
              <span>{{ carouselCom(activeList)?.length }}</span>
              <el-link
:underline="false" :disabled="current == carouselCom(activeList)?.length"
                @click="handlerPagination(1)">
                <el-icon class="el-icon--right">
                  <ArrowRight />
                </el-icon>
              </el-link>
            </el-space>


          </span>

        </nav>
      </section>
      <section class="join-active">
        <nav class="join-nav">
          <span class="join-title">参与Shopee官方活动</span>
        </nav>
        <div class="join-content">
          <section class="join-item" v-for="(item, index) in joinList" :key="index">
            <div class="join-item-img">
              <img :src="item.url" />
            </div>
            <div class="join-title-box">
              <p class="name">{{ item.title }}</p>
              <p class="desc">{{ item.desc }}</p>
            </div>
          </section>

        </div>
      </section>
    </div>
    <main class="main default">
      <section class="marketing">
        <header class="title-box">
          <span class="title">行销工具</span>
          <el-space>
            <el-link :underline="false" :icon="Search" type="primary" />
            <el-link :underline="false" type="primary">
              View My Promotions
            </el-link>
          </el-space>

        </header>
        <div class="marketing-box">
          <header class="marketing-title">
            <div class="icon-img">
              <img src="@/assets/imgs/shopee/zan.png" />
            </div>
            <div class="icon-title">
              <p class="title">为您推荐的营销工具！</p>
              <p class="content">你的商店转化率表现可以更好，试试这 3 个营销工具以 提高转化率。</p>
            </div>

          </header>
          <section class="marketing-content">
            <div class="card" v-for="item in 3" :key="item">
              <p class="card-title">商店的限时选购</p>
              <p class="desc-text">
                平均提高
                <span class="color-text">转化率</span>
                <span class="rate">+36%</span>
                <img
data-v-c0f8fdc0=""
                  src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAASCAYAAABB7B6eAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAJzSURBVHgB7ZTfStVBEMdndtbT72haWtoprFTEq4KiLr2QtD8+gK/Qc3TfGwQ9QXdSEVoJXneRJIUFQVIQRRFpnfydndm+uz8NUTh5um5gd3+7P/b7mZmdXaL/ttsezg7Tg+mJ3Uue/tWWpgoKflTMxlXdMMV42lmrl4zfGtHrzgHLs4NdTT1jkRuRdNRKOuY0SiQWougdUxoVfWP3Nm4rujpXo08bNyTqUIzcnYTI4BRHl0eCXAQgmqdIAs/FRfJW1G/T9P0PScK1BZy7V6Jfg0iTmLGf1BwFzPHtNM2RGjN2AU2rdVK/tTW+I9EekOzKozUtinmj+BK7g0uigBgjHUhJAjpAHL7zP7Qg1jg4INnk/AZNLzwl5SfwGJ46y2LiK68TMM09onOs6Mc6A+xYzTXIuRwB5ZTA8ySeIMKaIUyIhPtylXUEWJo7DMEhhoCl1OTGAX8UEM1pYq7SJgA1ZawzgGxeEo715LlwFg0p76gozefBgJlpOvxq3UbStr/fg2c3u+jnu4tk8dR25TAgRKYYkRZULGaMyL5H5oEcQcwrJ9oDknDz/aj8WB+HZF1z1XCqS5YIbUEeFMcBZfi9QtcXlmlx5jx2TsKZAaRs0GjvRVuaArD7eK0o+8uy6yQ0Din0JAaseyhidOlikeR1QLWlz+nq4xd/NBZnjlQQukAh3K0AK9eGak3XKNX3+JRC8T60gqQIcYu3BcULClFxBMKiyvaG+vtebV/G/VZFs14BVucG6NdmP+q77kvuDZK8xLMQQ34KJANci3z4SnroIxWNz3T5TosOYPvfoltI01mczcjRgga/BepBzX+Z0IMK7rXfjsgzHgmarOUAAAAASUVORK5CYII=" />
              </p>
              <el-button color="#ee4d2d" style="margin-top: 8px;" size="large">立即创建</el-button>
            </div>
          </section>
        </div>
      </section>
      <section class="promotions">
        <header class="promotions-title">
          <span>使用促销提高销售</span>
        </header>
        <div class="promotions-box">
          <section class="promotions-item" v-for="(item, index) in marketing" :key="index" @click="handlerNav(item)">
            <div class="img-icon">
              <img :src="item.url" />
            </div>
            <div class="title-box">
              <p class="title">{{ item.title }}</p>
              <p class="desc">
                {{ item.desc }}
              </p>
            </div>

          </section>
        </div>
      </section>
      <section class="promotions">
        <header class="promotions-title">
          <span>与买家互动</span>
        </header>
        <div class="promotions-box">
          <section class="promotions-item" v-for="(item, index) in promotionsA" :key="index">
            <div class="img-icon">
              <img :src="item.url" />
            </div>
            <div class="title-box">
              <p class="title">{{ item.title }}</p>
              <p class="desc">
                {{ item.desc }}
              </p>
            </div>

          </section>
        </div>
      </section>
      <section class="promotions">
        <header class="promotions-title">
          <span>提高您的商店流量</span>
        </header>
        <div class="promotions-box">
          <section class="promotions-item" v-for="(item, index) in promotionsB" :key="index">
            <div class="img-icon">
              <img :src="item.url" />
            </div>
            <div class="title-box">
              <p class="title">{{ item.title }}</p>
              <p class="desc">
                {{ item.desc }}
              </p>
            </div>

          </section>
        </div>
      </section>
    </main>

  </div>
</template>

<script setup lang='ts'>
import {
  imgList,
  activeList,
  joinList,
  marketing,
  promotionsA,
  promotionsB
} from './common'
import { ArrowRight, ArrowLeft, Search } from '@element-plus/icons-vue'

const router = useRouter()
const current = ref(1)
const carouselActiveRef = ref()
const carouselCom = computed(() => {
  return (arr) => {
    let arrList: { title: string, type: string, url: string }[][] = []
    arr.map((itc: { title: string, type: string, url: string }, index) => {
      if (index % 3 == 0) {
        arrList.push([itc])
      } else {
        arrList[arrList.length - 1].push(itc)
      }
    })
    return arrList
  }
})
// 上一页下一页
const handlerPagination = (val) => {
  current.value += val
  carouselActiveRef.value.setActiveItem(current.value)
}
// 前往指定模块
const handlerNav = (record) => {
  if(record?.to){
  router.push({ path: record.to })
  }
}
</script>


<style lang='scss' scoped>
p {
  padding: 0;
  margin: 0;
}

*{
  box-sizing: revert;
}

.call-center-box-index {
  width: 1104px;
  padding-top: 16px;
  margin: 0 auto;

  .default {
    width: 100%;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;
    box-shadow: 0 1px 40px 0 rgb(0 0 0 / 10%);
    box-sizing: border-box;

  }

  .carousel {
    width: 100%;
    height: 66px;
    padding-bottom: 16px;
  }

  .notice {
    height: 166px;

    .title-box {
      display: flex;
      justify-content: space-between;
      margin-bottom: 16px;

      .title {
        font-size: 18px;
        font-weight: 500;
      }
    }

.notice-box{
  display: flex;

  .item-box {
    .item-title {
      margin-bottom: 5px;
      overflow: hidden;
      font-size: 14px;
      font-weight: 500;
      text-overflow: ellipsis;
      white-space: nowrap;

    }

    .item-content {
      display: -webkit-box;
      margin-bottom: 4px;
      overflow: hidden;
      color: #666;
      -webkit-box-orient: vertical;
      -webkit-line-clamp: 2;
    }

    .item-footer {
      font-size: 12px;
      color: #999;

      .new {
        color: #ee4d2d;
      }
    }
  }
}
   
  }

  .activity {
    height: 305px;

    .title-box {
      margin-bottom: 16px;

      .title {
        font-size: 18px;
        font-weight: 500;
      }
    }

    .new-active {
      position: relative;
      height: 76px;
      padding-top: 24px;
      // margin-bottom: 24px;
      overflow: hidden;

      .new-active-box {
        display: flex;
        align-items: center;

        .active-item {
          display: flex;
          margin-right: 8px;
          box-sizing: border-box;
          flex: 1;

          &:nth-last-of-type(1) {
            margin-right: 0;

          }

          .active-img {
            position: relative;
            height: 52px;
            //  margin-bottom: 10px;
            cursor: pointer;
            border-radius: 2px;

            img {
              width: 178px;
              height: 52px;
            }

            .tips {
              position: absolute;
              right: 0;
              bottom: -2px;
              z-index: 2;
              padding: 4px 8px;
              font-size: 15px;
              line-height: 15px;
              color: #fff;
              transform-origin: right;
              background-color: rgb(0 0 0 / 70%);
              border-bottom-right-radius: 2px;
              border-top-left-radius: 8px;
              transform: scale(.8333);
            }


          }


          .active-title {
            display: -webkit-box;
            width: 168px;
            height: 52px;
            padding: 8px 8px 0;
            overflow: hidden;
            font-size: 14px;
            line-height: 18px;
            color: #333;
            text-overflow: ellipsis;
            word-break: break-all;
            cursor: pointer;
            background: #f5f5f5;
            -webkit-box-orient: vertical;
            box-sizing: border-box;
            -webkit-line-clamp: 2;
          }
        }
      }

      .active-pagination {
        position: absolute;
        top: 0;
        right: 0;
        left: 0;
        display: flex;
        justify-content: space-between;

        .new-title {
          font-size: 16px;
          font-weight: 500;
        }

      }
    }

    .join-active {
      .join-nav {
        .join-title {
          font-size: 16px;
          font-weight: 500;
        }
      }

      .join-content {
        display: flex;

        .join-item {
          display: flex;
          width: 346px;
          height: 88px;
          padding: 13px 16px;
          margin-top: 8px;
          margin-right: 8px;
          cursor: pointer;
          background-color: #fafafa;
          border-radius: 4px;
          box-sizing: border-box;
          align-items: center;

          &:hover {
            box-shadow: 1px 1px 5px 1px hsl(0deg 0% 43% / 13%);
          }

          .join-item-img {
            width: 56px;
            height: 56px;
            ;
            background-color: #ee4d2d;
            border-radius: 28px
          }

          .join-title-box {
            display: flex;
            width: calc(100% - 56px);
            height: 16px;
            padding-left: 20px;
            margin-bottom: 4px;
            flex-direction: column;
            justify-content: center;

            .name {
              margin-right: 8px;
              font-size: 14px;
              line-height: 16px;
            }

            .desc {
              font-size: 12px;
              color: #999;
            }
          }
        }
      }
    }
  }



  .main {

    .marketing {
      .title-box {
        display: flex;
        justify-content: space-between;
        margin-bottom: 16px;

        .title {
          font-size: 18px;
          font-weight: 500;
        }
      }

      .marketing-box {
        padding: 16px;
        margin-top: 16px;
        margin-bottom: 16px;
        background-color: #fffaea;
        background-image: url("https://deo.shopeemobile.com/shopee/shopee-seller-live-sg/mmf_portal_seller_root_dir/static/modules/marketing/image/bg.ec7bf44.png");

        .marketing-title {
          display: flex;
          align-items: center;

          .icon-img {
            display: flex;
            align-items: center;
            justify-content: center;
            width: 48px;
            height: 48px;
          }

          .icon-title {
            display: flex;
            width: calc(100% - 48px);
            font-weight: 500;
            flex-direction: column;
            justify-content: center;

            .title {
              font-size: 16px;
              color: #333;
            }

            .content {
              color: #666;
            }
          }
        }

        .marketing-content {
          display: flex;
          margin-top: 18px;

          .card {
            width: 340px;
            height: 115px;
            padding: 16px;
            margin-right: 8px;
            background-color: #FFFFFFe6;
            border-radius: 4px;

            .card-title {
              display: inline-block;
              font-size: 14px;
              font-weight: 500;
              line-height: 16px;
            }

            .desc-text {
              margin-top: 4px;
              font-size: 12px;
              font-weight: 400;
              color: #999;

              .color-text {
                font-weight: 500;
                color: #1e9d4d;
              }

              .rate {
                margin-top: 4px;
                margin-left: 3px;
                font-size: 18px;
                font-weight: 500;
                color: #1e9d4d;
              }

            }
          }
        }
      }
    }

    .promotions {
      margin-top: 24px;

      .promotions-title {
        font-size: 16px;
        font-weight: 500;
      }

      .promotions-box {
        display: flex;
        flex-wrap: wrap;
        align-items: center;

        .promotions-item {
          display: flex;
          width: calc(33% - 2px);
          height: 88px;
          min-width: calc(33% - 2px);
          padding: 13px 16px;
          margin-top: 8px;
          margin-right: 8px;
          cursor: pointer;
          background-color: #fafafa;
          border-radius: 4px;
          box-sizing: border-box;
          align-items: center;

          &:hover {
            box-shadow: 1px 1px 5px 1px hsl(0deg 0% 43% / 13%);


          }

          &:nth-of-type(3n) {
            margin-right: 0;
          }

          .img-icon {
            width: 56px;
            height: 56px;
            background-color: #ee4d2d;
            border-radius: 100%;
          }

          .title-box {
            display: flex;
            width: calc(100% - 56px);
            padding-left: 20px;
            box-sizing: border-box;
            flex-direction: column;
            justify-content: center;

            .title {
              margin-bottom: 4px;
              font-size: 14px;
              color: #333;
            }

            .desc {
              font-size: 12px;
              color: #999;
            }
          }
        }
      }

    }
  }
}
</style>