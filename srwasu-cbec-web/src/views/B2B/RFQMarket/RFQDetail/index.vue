<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 18:30:40
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <LayoutHeader>
    <div class="rfq-market" id="rfq-jurmp-0">
      <header class="market-header">
        <div class="market-search">
          <div class="market-dropdown">
            <el-dropdown placement="bottom-start" popper-class="popper-position" @command="handlerSelect">
              <el-button size="large">
                <span class="el-dropdown-link">
                  <el-icon class="el-icon--left">
                    <img
                      src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABQAAAANCAYAAACpUE5eAAAAy0lEQVQ4T2Osrq6+zsDAwMrIyDj39+/fm5iZmRuAbEOgGMng////XxmBBmYBdTL9+/fvPJC+BcT2TExMEiSbBtQANOM3Izka8ekZAgampaWxgrzw/v37f6tXr/7X0NDA/OzZM7JcLiUl9Z+xpqamBxg7zEAzDwBj+SwwlkOAkSJPTtgCzfkJiuUdQM0sQLwGmFz2/v37Nw9ooCY5BgL1fGcsKyuTYWVlZfz69evnb9++fRURERECGsxGjoFAH/4nK6zom2yonlOonZcB5uhdTPEp9NIAAAAASUVORK5CYII="
                      alt="" />
                  </el-icon>
                  Categories
                  <el-icon class="el-icon--right">
                    <ArrowDown />
                  </el-icon>
                </span>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <div style="display: flex; width: 900px; flex-wrap: wrap; min-height: 382px">
                    <el-dropdown-item :command="item" v-for="item in menuList" :key="item.id" style="width: 29%">{{
              item.title
            }}</el-dropdown-item>
                  </div>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
          <el-input v-model="search" placeholder="Please input" class="input-with-select" style="width: 662px">
            <template #append>
              <div class="search-btn-style"><el-button :icon="Search" size="large" @click="handlerSearch" />
                <span style="padding-left: 5px">搜索</span>
              </div>
            </template>
          </el-input>
          <div class="market-dropdown">
            <el-dropdown placement="bottom-end" @command="handlerMySelect">
              <el-button size="large">
                <span class="el-dropdown-link">
                  我定制的搜索({{ mySearchList.length }})
                  <el-icon class="el-icon--right">
                    <ArrowDown />
                  </el-icon>
                </span>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <div style="display: flex; width: 540px; flex-direction: column; min-height: 382px">
                    <el-dropdown-item
:command="item" v-for="(item, index) in mySearchList" :key="index"
                      style="width: 100%;" class="searchitem">
                      <div class="dropdown-box" style="display: flex;width: 100%;" v-hover>

                        <span
                          style="width: calc(100% - 80px);overflow: hidden;text-overflow: ellipsis; white-space: nowrap;">{{
              item.value }}</span>
                        <span
style="display: none; width: 80px;" class="btn-cll"
                          @click="handlerDel(item, index)">Delete</span>
                      </div>
                    </el-dropdown-item>
                  </div>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>
      </header>
      <main class="market-main">
        <list-card-header searrch="1" />
        <div class="market-main-box">
          <div class="market-main-left">
            <div class="offer-box box-line">
              <div class="topic">
                <div class="title">
                  <h1>
                    <!-- {{ formData?.productName }} -->
                    SAMSUNG Galaxy A14 4G LTE (128GB + 4GB) Unlocked Worldwide (Only T-Mobile/Mint/Metro USA Market)
                    6.6""
                    50MP Triple Camera + (15W Wall Charger)
                  </h1>
                  <div class="info">
                    <ul>
                      <li> 采购数量:<span class="color-b" style="padding-right: 5px">1222</span>{{ formData?.pieces }} </li>
                      <li>
                        发布地点:
                        <img :src="formData?.destinationCountryImg" />
                        中国
                      </li>
                      <li>发布时间:{{ formData?.createTime }}</li>
                    </ul>
                  </div>
                </div>
                <div class="title_fu">
                  <div class="round"><span>W</span></div>
                  <p>Wesley Newsom</p>
                </div>
                <div class="btn-email">
                  <el-space :size="20">
                    <el-button>Trade ActionsEmail</el-button>
                    <el-button>Email Confirmed</el-button>
                  </el-space>
                </div>
              </div>
              <div class="topic-bottom">
                <el-button
size="large" color="#ff6a00" @click="handlerOffer"
                  :disabled="formData?.surplusQuotationSeat * 1 <= 0">立即报价</el-button>
                <span class="text">
                  剩余报价席位
                  <span> {{ formData?.surplusQuotationSeat > 0 ? formData?.surplusQuotationSeat : 0 }} </span>
                </span>
                <span class="text">
                  剩余报价时间
                  <span> {{ getFormatTime(formData?.overTime) }}</span>
                </span>
              </div>
            </div>
            <div class="nav-box box-line">
              <span class="tab-item" :class="{ active: active == '0' }" @click="handlerActive('0')">
                <el-icon size="30px">
                  <Document />
                </el-icon>
                <span>RFQ详情</span>
              </span>
              <span class="tab-item" :class="{ active: active == '1' }" @click="handlerActive('1')">
                <el-icon size="30px">
                  <User />
                </el-icon>
                <span>买家信息 </span>
              </span>
              <span class="tab-item" :class="{ active: active == '2' }" @click="handlerActive('2')">
                <el-icon size="30px">
                  <ChatDotSquare />
                </el-icon>
                <span>报价记录(10) </span>
              </span>
            </div>
            <div class="base-info box-line">
              <div class="form-box">
                <header class="header-title">产品基本信息</header>

                <div class="form-box-item">
                  <span class="item-label">产品名称:</span>
                  <span class="item-value">
                    <!-- {{ formData?.productName }} -->
                    SAMSUNG Galaxy A14 4G LTE (128GB + 4GB) Unlocked Worldwide (Only T-Mobile/Mint/Metro USA Market)
                    6.6""
                    50MP Triple Camera + (15W Wall Charger)
                  </span>
                </div>

                <div class="form-box-item">
                  <span class="item-label">类目:</span>
                  <span class="item-value"> 消费电子,手机</span>
                </div>
                <div class="form-box-item">
                  <span class="item-label">数量:</span>
                  <span class="item-value">
                    1222, {{ formData?.pieces }}
                  </span>
                </div>
                <div class="form-box-item">
                  <span class="item-label">详细描述:</span>
                  <span class="item-value">
                    <!-- {{ formData?.details }} -->
                    [Shockproof Protection] Shockproof case specially designed for Samsung Galaxy A14 4G/5G (2023
                    released).Double layer structure made by premium flexible rubber and hard polycarbonate material can
                    provide additional shock absorption protection.Reinforced corner effectively absorb bumps from any
                    angle
                    when dropping.
                  </span>
                </div>
              </div>
            </div>
            <div class="tip-title">
              <div class="tip-text">
                <el-icon size="50px" color="#f9d051">
                  <Opportunity />
                </el-icon>
                <span class="txt"> PLEASE PROTECT BUYERS' PRIVACY! </span>
                <span class="up-down">
                  <el-icon size="50px" color="#adbacc" @click="upDown = !upDown">
                    <ArrowUp v-if="upDown" />
                    <ArrowDown v-else />
                  </el-icon>
                </span>
              </div>
              <div class="tip-son" v-if="upDown">
                Alibaba.com realizes the need to protect the personal information of our members. To
                do so, we prohibit suppliers from disclosing any information about inquiries,
                quotations and users that are obtained through AliSourcePro. Gold Suppliers found to
                be in violation of our rules will immediately be barred from submitting quotations
                for the next six months.
              </div>
            </div>
            <div class="goods-detail box-line" id="rfq-jurmp-1">
              <div class="top-goods">
                <div class="top-goods-left">
                  <p class="tt">BUYER PROFILE</p>
                  <el-space :size="20">
                    <span class="text">
                      <span>Wesley Newsom </span>
                      <span class="male">( Male )</span>
                    </span>
                    <el-button size="small">Trade Actions</el-button>
                    <el-button size="small">Email Confirmed</el-button>
                  </el-space>
                </div>
                <div class="top-goods-right">
                  <p>最近访问网站时间:</p>
                  <p>2021-06-24</p>
                </div>
              </div>
              <div class="zhuyi">
                <el-icon color="#ff6e01" :size="12">
                  <InfoFilled />
                </el-icon>
                <span>
                  Access to this buyer’s Business Card is restricted. Please contact the buyer
                  directly via Alibaba.com’s Message Center after your quotation has been approved.
                </span>
              </div>
              <div class="goods-item">
                <div class="goods-title"> 最近90天买家网站行为信息 </div>
                <div class="goods-list">
                  <div class="goods-day">
                    <span>登录天数</span>
                    <span class="day-box">
                      <strong class="day">42</strong>
                      天
                    </span>
                  </div>
                  <div class="goods-day-r">
                    <div class="day-r-item">37搜索次数</div>
                    <div class="day-r-item">25最近浏览产品</div>

                    <div class="day-r-item">16有效询盘数</div>

                    <div class="day-r-item">6有效RFQ数</div>

                    <div class="day-r-item">19RFQ收到报价数</div>

                    <div class="day-r-item">17查看报价数</div>
                  </div>
                </div>
              </div>
              <div class="goods-item">
                <div class="goods-title"> 最近90天买家搜索词 </div>
                <div class="goods-record90">
                  <p class="record90">在90天内暂无记录。</p>
                </div>
              </div>
              <div class="goods-item">
                <div class="goods-title"> 最近90天买家询盘产品 </div>
                <div class="goods-inquiry">
                  <div class="inquiry">
                    <div class="goods-card-item" v-for="item in 5" :key="item">
                      <div class="img"></div>
                      <div class="title">
                        Aquascaping Tools and Wave Scissors and Aquarium Tank Plants Cutting
                        Stainless Wave Curve Straight Scissors tools holder
                      </div>
                      <div class="tips">FOB: USD 1 -{{ item }}</div>
                    </div>
                  </div>
                </div>
              </div>
              <div class="goods-item">
                <div class="goods-title"> 采购信息 </div>
                <div class="goods-procure">
                  <div class="value-label-item">
                    <span class="label-item-goods">所在行业</span>
                    <span class="value-item-goods">--</span>
                  </div>
                  <div class="value-label-item">
                    <span class="label-item-goods">商业类型</span>
                    <span class="value-item-goods">Other</span>
                  </div>
                  <div class="value-label-item">
                    <span class="label-item-goods">主营产品</span>
                    <span class="value-item-goods">--</span>
                  </div>
                  <div class="value-label-item">
                    <span class="label-item-goods">供应商地区偏好</span>
                    <span class="value-item-goods">--</span>
                  </div>
                  <div class="value-label-item">
                    <span class="label-item-goods">偏好供应商类型</span>
                    <span class="value-item-goods">--</span>
                  </div>
                  <div class="value-label-item">
                    <span class="label-item-goods">最常采购类目</span>
                    <span class="value-item-goods">Aquariums & Accessories,Glass & Crystal Vases,Food Storage &
                      Container,Pet
                      Cages, Carriers & Houses,Water Bottles,Filter Bags,Temperature
                      Instruments,Office Desks,Bowls,Other Pet Products</span>
                  </div>
                </div>
              </div>
              <div class="goods-item">
                <div class="goods-title"> 公司信息 </div>
                <div class="compay-info">
                  <div class="value-label-item">
                    <span class="label-item-goods">公司名称</span>
                    <span class="value-item-goods">B*****************C</span>
                  </div>

                  <div class="value-label-item">
                    <span class="label-item-goods">平均采购频率</span>
                    <span class="value-item-goods">--</span>
                  </div>

                  <div class="value-label-item">
                    <span class="label-item-goods">年采购额</span>
                    <span class="value-item-goods">--</span>
                  </div>

                  <div class="value-label-item">
                    <span class="label-item-goods">官网</span>
                    <span class="value-item-goods">NONE</span>
                  </div>

                  <div class="value-label-item">
                    <span class="label-item-goods">邮编</span>
                    <span class="value-item-goods">--</span>
                  </div>

                  <div class="value-label-item">
                    <span class="label-item-goods">关于我们</span>
                    <span class="value-item-goods">--</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="offer-record box-line" id="rfq-jurmp-2">
              <h3 class="record-header">报价记录（10）</h3>
              <div class="record-main">
                <el-table :data="tableData" style="width: 100%">
                  <el-table-column prop="compay" label="公司">
                    <template #default="{ row }">
                      <div class="compay-box">
                        <img src="" /><span>
                          {{ row.compay }}
                        </span>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column prop="businessType" label="商业类型" width="180" />
                  <el-table-column prop="area" label="地区" />
                  <el-table-column prop="offerTime" label="报价时间(U.S.PST)" />
                </el-table>
              </div>
              <div class="record-footer">
                该买家已查看部分报价，请勿错失机会。<el-button
type="text" @click="handlerOffer"
                  :disabled="formData?.surplusQuotationSeat * 1 <= 0">立即报价</el-button>
              </div>
            </div>
            <div class="safe-box box-line">
              <h3 class="safe-header">安全贸易指南</h3>
              <div class="safe-main">
                <p>
                  Being smart is NOT enough to protect yourself against cunning scammers,view more
                  tips here.
                </p>
                <div class="link-btn">
                  <el-button type="text">Services & Products</el-button>
                  <el-button type="text">Safe Trading Class</el-button>
                  <el-button type="text">Policies & Rules</el-button>
                  <el-button type="text">View more</el-button>
                </div>
              </div>
            </div>
          </div>
          <div class="market-main-right">
            <div class="main-right-box">
              <h3 class="title-c">
                推荐RFQ
                <span>( U.S. PST )</span>
              </h3>
              <div class="rfe-item" v-for="item in 7" :key="item">
                <div class="link-text-rfe">
                  <el-link type="primary">Mens Ice Silk Trousers Solid Color Breathable Straight-Leg Casual Pants Thin
                    Quick-Drying Sports Pants
                  </el-link>
                </div>

                <div class="text-item">
                  <span class="color-b">采购量</span>
                  <span class="color-g">111</span>
                  <span class="color-h">1456</span>
                </div>
                <div class="img">
                  <img src="@/assets/imgs/b2b/china.png" />
                </div>
                <div class="text-item">
                  <span class="color-b">出发地点:</span>
                  <img src="@/assets/imgs/b2b/china.png" />
                  <span class="color-h">中国</span>
                </div>
                <div class="text-item">
                  <span class="color-b">2021-08-02 15:03:00发布</span>
                </div>
              </div>
            </div>
          </div>
        </div>
        <!-- <list-table-card /> -->
      </main>
    </div>
  </LayoutHeader>
</template>

<script lang="ts" setup>
import {
  ArrowDown,
  Search,
  Document,
  User,
  ChatDotSquare,
  Opportunity,
  ArrowUp,
  InfoFilled
} from '@element-plus/icons-vue'
import listCardHeader from './components/listCardHeader.vue'
import LayoutHeader from '../../components/LayoutHeader.vue'
import { page as wordPage, del as wordDel } from '@/api/B2B/rfq/wordSubscribe'
import { page } from '@/api/B2B/inquiry/category'
import { get as businessInfoGet } from '@/api/B2B/businessInfo/index'
import { useRouter } from 'vue-router'
import dayjs from 'dayjs'
interface TableList {
  compay: string
  businessType: string
  area: string
  offerTime: string
}
const router = useRouter()

const { currentRoute } = router
const active = ref<string>('0')
const upDown = ref<boolean>(false)
const search = ref<string | number>('')
const menuList = ref<Array<{ title: string; id: number; englishName: string }>>([])
const mySearchList = ref([])
const vHover = {
  mounted: (el, binding, vnode) => {
    el.onmouseover = () => {
      el.children[1].style = 'display:block;'
    }
    el.onmouseleave = () => {
      el.children[1].style = 'display:none;'
    }
  }
}
const tableData = ref<Array<TableList>>([
  {
    compay: '公*****************1',
    businessType: 'Trading Company',
    area: '省份,城市,国家/地区',
    offerTime: '2024-01-22 18:57:02'
  },
  {
    compay: '公*****************1',
    businessType: 'Trading Company',
    area: '省份,城市,国家/地区',
    offerTime: '2024-01-22 18:57:02'
  }
])
const formData = ref()
const menuData = async () => {
  const res = await page({
    pageNo: 1,
    pageSize: 30,
    level: 2
  })
  res.list.map(itc => {
    menuList.value.push({ title: itc.title, id: itc.id, englishName: itc.englishName })
  })

}
const getFormatTime = computed(() => {
  return (futureDateString) => {
    const futureDate = dayjs(futureDateString);
    // 获取当前日期  
    const now = dayjs();
    // 计算剩余的天数  
    const diffInDays = futureDate.diff(now, 'day');
    // 计算剩余的小时数（注意：这里直接计算小时可能不准确，因为一天可能有不同的小时数剩余）  
    // 更准确的方式是先计算完整的天数，然后计算剩余的小时数  
    const fullDays = Math.floor(diffInDays); // 完整的天数，没有小数部分  
    const remainingHours = futureDate.subtract(fullDays, 'day').diff(now, 'hour');
    return `${diffInDays}D ${remainingHours}H`
  }
})
// 我的定制 列表
const mySearch = async () => {
  const res = await wordPage({
    pageNo: 1,
    pageSize: 30,
    type: 0
  })
  mySearchList.value = res.list
}
// 我的定制删除
const handlerDel = async (record) => {
  await wordDel({ id: record.id })
  ElMessage({
    message: '操作成功',
    type: 'success'
  })
  await mySearch()
}

const handlerSearch = () => {
  console.log('搜索')
}
const handlerSelect = (val) => {
  router.push(`/b2b/RFQMarket?search=${val.englishName}`)

}
const handlerMySelect = (val) => {
  router.push(`/b2b/RFQMarket?search=${val.value}`)

}
const handlerActive = (str) => {
  active.value = str
  let dom = document.querySelector(`#rfq-jurmp-${str}`)
  nextTick(() => {
    if (dom) {
      dom.scrollIntoView({
        behavior: 'smooth',
        block: 'start',
        inline: 'start'
      })

    }
  })
}
const handlerOffer = () => {
  router.push(`/b2b/RFQform?id=${currentRoute.value.query.id}`)
}
const initData = async () => {
  console.log(currentRoute, '录音')
  const res = await businessInfoGet({ id: currentRoute.value.query.id })
  formData.value = res
  console.log(res, 'formData--')
}
onMounted(async () => {
  await initData()
  await menuData()
  await mySearch()

})
</script>

<style scoped lang="less">
div {
  box-sizing: border-box;
}

.rfq-market {
  width: 100%;
  min-height: 100%;
  background-color: #f5f7fa;

  .market-header {
    box-sizing: border-box;
    overflow: hidden;
    position: relative;
    width: 100%;
    height: 51px;
    height: auto;
    padding-bottom: 10px;
    background-color: #fff;
    box-shadow: 2px 2px 4px rgba(83, 100, 122, 0.35);

    .market-search {
      margin: 0 auto;
      height: 41px;
      width: 1026px;
      min-width: 1200px;
      display: flex;
      line-height: 41px;
      justify-content: space-between;

      :deep(.el-input) {
        --el-input-focus-border-color: #ff6a00;
        --el-input-border: #ff6a00;
      }

      .search-btn-style {
        width: 111px;
        height: 100%;
        background-color: #ff6a00;
        color: #fff;
        display: flex;
        justify-content: center;
        align-items: center;
      }

      :deep(.el-input-group__append) {
        padding: 0;
      }

      .market-dropdown {
        .menu-list-box {}
      }
    }
  }

  .market-main {
    width: 1026px;
    min-width: 1200px;
    margin: 0 auto;

    // background-color: #fff;
    .market-main-box {
      width: 100%;
      display: flex;
      justify-content: space-between;

      .box-line {
        border: 1px solid #dbe2ed;
      }

      .market-main-left {
        width: 80.6%;

        .offer-box {
          padding-top: 16px;
          background-color: #fff;

          .topic {
            padding: 0 40px;

            >.title {
              padding-bottom: 20px;

              h1 {
                font-size: 20px;
                color: #333;
                line-height: 28px;
                display: flex;
              }

              .info {
                display: flex;

                ul,
                li {
                  margin: 0;
                  padding: 0;
                  list-style: none;
                  display: flex;
                  align-items: center;
                }

                li {
                  font-size: 16px;
                  color: #666;
                  margin-right: 16px;
                  padding-right: 5px;

                  img {
                    width: 20px;
                    height: 11px;
                    margin: 0 5px;
                    max-height: 12px;
                  }

                  .color-b {
                    color: #333;
                    font-size: 19px;
                    font-weight: 700;
                  }
                }
              }
            }

            .title_fu {
              display: flex;
              align-items: center;
              margin-bottom: 16px;

              .round {
                width: 31px;
                height: 31px;
                margin-right: 10px;
                border-radius: 100%;
                background: #ebecf0;
                border: 1px solid #dcdee3;
                text-align: center;
                line-height: 31px;
                font-size: 18px;
              }

              >p {
                padding: 0;
                margin: 0;
                margin-top: 5px;
                font-size: 18px;
                color: #333;
                line-height: 14px;
                font-weight: 700;
                margin-left: 5px;
              }
            }

            .btn-email {
              padding-bottom: 30px;
            }
          }

          .topic-bottom {
            box-sizing: border-box;
            width: 100%;
            padding: 30px 40px;
            margin-top: 30px;
            border-top: 1px dotted #dbe2ed;
            background: #f7f8fa;
            overflow: hidden;
            display: flex;
            align-items: center;

            :deep(.el-button) {
              font-size: 24px;
              color: #fff;
              font-weight: 500;
              width: 135px;
              height: 50px;
            }

            .text {
              height: 31px;
              display: flex;
              align-items: flex-end;
              font-size: 16px;
              color: #999;

              &:nth-of-type(1) {
                padding-left: 14px;

                >span {
                  padding: 0 18px 0 5px;
                  font-size: 26px;
                  color: #f60;
                  font-weight: 700;
                }
              }

              &:nth-of-type(2) {
                display: flex;
                align-items: flex-end;

                >span {
                  padding-left: 5px;
                  font-size: 18px;
                  color: #666;
                }
              }
            }
          }
        }

        .nav-box {
          width: 100%;
          height: 70px;
          border: 1px solid #dbe2ed;
          border-bottom: 5px solid #dbe2ed;
          margin-top: 20px;
          background: #fff;
          padding: 10px 0;
          position: relative;
          display: flex;
          align-items: flex-end;

          .tab-item {
            display: flex;
            align-items: flex-end;
            background-color: transparent;
            color: #333;
            height: 44px;
            padding: 0 30px;
            // line-height: 44px;
            font-size: 16px;
            text-align: center;
            position: relative;
            cursor: pointer;

            &::before {
              content: '';
              position: absolute;
              left: 0;
              bottom: -15px;
              z-index: 11;
              height: 5px;
              width: 100%;
              background-color: transparent;
            }

            >span {
              padding-left: 5px;
            }
          }

          .active {
            color: #ff6a00;

            &::before {
              content: '';
              background-color: #ff6a00;
            }
          }
        }

        .base-info {
          width: 100%;
          padding: 40px;
          background: #fff;

          .header-title {
            font-size: 16px;
            color: #333;
            line-height: 16px;
            margin-bottom: 20px;
          }

          .form-box {
            width: 100%;

            // margin-right: 200px;
            .form-box-item {
              width: 100%;

              display: flex;

              .item-label {
                width: 150px;
                font-size: 12px;
                color: #666;
              }

              .item-value {
                flex: 1;
                font-size: 12px;
                color: #333;
                font-weight: 700;
                line-height: 24px;
                padding-right: 200px;
              }
            }
          }
        }

        .tip-title {
          padding: 15px;
          margin: 10px 0;
          box-sizing: border-box;
          border: 2px dashed #fff;
          border-radius: 24px 0 0 0;

          .tip-text {
            width: 100%;
            display: flex;
            align-items: center;

            .txt {
              font-size: 32px;
              font-weight: 700;
              color: #ccd9f0;
              text-align: left;
            }

            .up-down {
              flex: 1;
              display: flex;
              justify-content: flex-end;
            }
          }

          .tip-son {
            padding: 15px;
            margin: 10px 0;
            box-sizing: border-box;
            border: 2px dashed #fff;
            border-radius: 24px 0 0 0;
            font-size: 12px;
            color: #adbacc;
            line-height: 16px;
            text-align: justify;
          }
        }

        .goods-detail {
          width: 100%;

          .top-goods {
            padding: 30px 40px 0 30px;
            box-sizing: border-box;
            background: #fff;
            overflow: hidden;
            display: flex;

            .top-goods-left {
              width: 83%;
              border-right: 1px solid #dae2ed;

              >p {
                padding: 0;
                margin: 0;
              }

              .tt {
                font-size: 12px;
                color: #666;
              }

              .text {
                font-size: 20px;
                font-weight: 700;
                color: #333;
                line-height: 28px;

                .male {
                  font-size: 12px;
                  margin-left: 5px;
                  color: #666;
                }
              }
            }

            .top-goods-right {
              padding-left: 20px;

              >p {
                font-size: 12px;
                color: #666;
                padding: 0;
                margin: 0;

                &:last-of-type {
                  font-size: 16px;
                  font-weight: 700;
                  color: #333;
                  line-height: 28px;
                }
              }
            }
          }

          .zhuyi {
            padding: 0 40px 30px;
            padding-top: 20px;
            background: #fff;

            span {
              font-size: 12px;
              color: #666;
            }
          }

          .goods-item {
            width: 100%;

            .goods-title {
              padding: 6px 40px;
              font-size: 16px;
              color: #999;
              line-height: 20px;
              text-align: justify;
            }

            .goods-list {
              padding: 20px 70px 32px;
              background-color: #fff;
              display: flex;

              span,
              .day-r-item {
                box-sizing: border-box;
                font-size: 14px;
                color: #666;
              }

              .goods-day {
                width: 204px;
                height: 82px;
                border: 1px solid #dcdee3;

                display: flex;
                flex-direction: column;
                justify-content: center;
                align-items: center;

                .day {
                  font-size: 36px;
                  color: #333;
                }
              }

              .goods-day-r {
                flex: 1;
                display: flex;
                flex-wrap: wrap;

                .day-r-item {
                  width: 204px;
                  height: 41px;
                  display: flex;
                  justify-content: center;
                  align-items: center;
                  border-right: 1px solid #dcdee3;
                  border-bottom: 1px solid #dcdee3;

                  &:nth-of-type(1) {
                    border-top: 1px solid #dcdee3;
                  }

                  &:nth-of-type(2) {
                    border-top: 1px solid #dcdee3;
                  }

                  &:nth-of-type(3) {
                    border-top: 1px solid #dcdee3;
                  }
                }
              }
            }

            .goods-record90 {
              width: 100%;

              .record90 {
                padding: 20px 70px 32px;
                background-color: #fff;
                color: #333;
                font-size: 14px;
              }
            }

            .goods-inquiry {
              width: 100%;
              background-color: #fff;
              font-size: 14px;
              color: #333;
              line-height: 18px;
              padding-bottom: 17px;
              padding: 20px 39px 32px;

              .inquiry {
                width: 100%;
                display: flex;
                flex-wrap: wrap;

                .goods-card-item {
                  width: 200px;
                  margin-right: 20px;
                  margin-bottom: 15px;

                  >.img {
                    width: 100%;
                    height: 200px;
                    background-color: #666;
                  }

                  >.title {
                    display: -webkit-box;
                    -webkit-line-clamp: 2;
                    overflow: hidden;
                    line-height: 16px;
                    height: 32px;
                    font-size: 12px;
                  }

                  >.tips {
                    font-size: 12px;
                    color: #333;
                    margin-top: 10px;
                  }
                }
              }
            }

            .goods-procure,
            .compay-info {
              width: 100%;
              padding: 20px 70px 32px;
              background-color: #fff;
              overflow: hidden;

              .value-label-item {
                display: flex;
                margin-bottom: 14px;

                .label-item-goods {
                  padding: 6px 40px;
                  display: inline-block;
                  color: #666;
                  font-size: 14px;
                  width: 180px;
                  margin-right: 10px;
                  text-align: right;
                  vertical-align: top;
                  line-height: 18px;

                  &::after {
                    content: ':';
                  }
                }

                .value-item-goods {
                  display: inline-block;
                  font-size: 14px;
                  color: #333;
                  text-align: left;
                  width: 530px;
                  overflow: hidden;
                }
              }
            }
          }
        }

        .offer-record {
          margin-top: 20px;

          width: 100%;

          .record-header {
            width: 100%;
            margin: 0;
            color: #333;
            font-size: 16px;
            padding: 6px 15px;
            background-color: #f5f5f5;
          }

          .record-main {
            background-color: #fff;
            padding: 0 40px;

            .compay-box {
              display: flex;
              flex-wrap: wrap;
            }
          }

          .record-footer {
            font-size: 12px;
            color: #333;
            padding: 15px 20px;
            background-color: #f5f5f5;
          }
        }

        .safe-box {
          width: 100%;
          margin-top: 20px;

          .safe-header {
            width: 100%;
            margin: 0;
            color: #333;
            font-size: 16px;
            padding: 6px 15px;
            background-color: #f5f5f5;
          }

          .safe-main {
            width: 100%;
            padding: 20px 40px 32px;
            background-color: #fff;

            >p {
              margin: 0;
              padding: 0;
              margin-top: 20px;
              color: #333;
              font-size: 14px;
            }

            .link-btn {
              margin-top: 20px;
              color: #333;
              font-size: 14px;

              :deep(.el-button) {
                margin-right: 30px;
              }
            }
          }
        }
      }

      .market-main-right {
        width: 18.4%;

        .main-right-box {
          width: 100%;
          border: 1px solid #dbe2ed;

          >.title-c {
            box-sizing: border-box;
            width: 100%;
            padding: 14px;
            font-size: 16px;
            background: #f5f7fa;
            border-bottom: 1px solid #dbe2ed;

            span {
              font-size: 12px;
              color: #666;
              margin-left: 6px;
            }

            margin: 0;
          }

          .rfe-item {
            width: 100%;
            overflow-x: hidden;
            padding: 20px;
            background-color: #fff;
            border-bottom: 1px solid #dae2ed;

            .link-text-rfe {
              width: 100%;
              overflow: hidden;

              :deep(.el-link) {
                width: 100%;
                white-space: nowrap;
                display: block;
                font-size: 14px;
                font-weight: 400;

                &:hover {
                  color: #ff751a;
                  text-decoration: underline;
                  --el-link-text-color: #ff751a;
                }
              }
            }

            .text-item {
              color: #999;
              font-size: 12px;
              overflow: hidden;
              text-overflow: ellipsis;
              white-space: nowrap;
              display: flex;
              align-items: center;
              padding-bottom: 5px;

              .color-g {
                color: #1dc11d;
                font-weight: 700;
                font-size: 14px;
                margin: 0 5px;
              }

              .color-h {
                color: #333;
              }

              img {
                height: 12px;

                margin: 0 5px;
              }
            }

            .img {
              width: 100%;

              img {
                width: 100%;
              }
            }
          }
        }
      }
    }
  }
}
</style>
