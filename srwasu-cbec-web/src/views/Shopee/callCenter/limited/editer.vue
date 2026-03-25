<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:38:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 20:26:42
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large">
    <div class="callcenter-limited-detail">
      <main class="limited-detail-main">
        <section class="base-detail detail-header">
          <header class="title">基本详情</header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="状态" v-if="wayDisable()">
                {{ activeTypeCom(formDetail?.status)?.title }}
              </el-form-item>
              <el-form-item label="时段" props="couponCode">
                <span v-if="wayDisable()">{{ form.beginTime }}~{{ form.endTime }}</span>
                <time-picker v-model:visiable="dialogVisible" @submit="timeSubmit" v-else />
              </el-form-item>
              <el-form-item label="商品条件" props="rewardType">
                <section class="products-criteria-panel">
                  <el-button>全部</el-button>
                  <div class="box">
                    <header class="text">全部商品条件</header>
                    <main class="box-main">
                      <div class="box-main-item" v-for="(item, index) in listData" :key="index">{{
                        item
                      }}</div>
                    </main>
                  </div>
                </section>
              </el-form-item>
            </div>
            <div class="content-item"></div>
          </main>
        </section>
      </main>
      <main class="limited-detail-main">
        <section class="coupon-display-box detail-header">
          <header class="title">
            <span>店内限时选购的商品</span>
            <p class="tip" v-if="tableData.length == 0">请检查商品条件后再添加商品至您的促销。</p>
          </header>

          <header class="header">
            <div class="left" v-if="tableData.length > 0">
              您已为此限时选购时间段开启了<span class="num">10</span>中的
              <span class="num">0</span>个商品。
            </div>
            <el-popover
              v-if="!form.beginTime"
              placement="top"
              title=""
              trigger="hover"
              content="请选择一个时段。"
            >
              <template #reference>
                <el-button
                  plain
                  color="#ee4d2d"
                  :icon="Plus"
                  size="large"
                  @click="handlerAdd"
                  :disabled="!form.beginTime"
                  >添加商品</el-button
                >
              </template>
            </el-popover>
            <span v-else-if="wayDisable()"></span>
            <el-button plain color="#ee4d2d" :icon="Plus" size="large" @click="handlerAdd" v-else
              >添加商品</el-button
            >
          </header>
          <main class="content-table">
            <table-view
              v-if="tableData.length > 0"
              v-model:data="tableData"
              v-model:value="form"
              :readonly="wayDisable()"
              @delete="tableDetele"
            />
          </main>
        </section>
      </main>
      <el-affix position="bottom" :offset="0" @change="changeAffix">
        <footer :class="['submit-btn', affix ? 'sunmit-shadow' : '']">
          <el-button v-if="wayCom() == 'detail'" @click="router.go(-1)">返回列表页面</el-button>
          <span v-else>
            <el-button @click="router.go(-1)">取消</el-button>
            <el-button color="#ee4d2d" @click="handlerSubmit">确认</el-button>
          </span>
        </footer>
      </el-affix>
      <addGoods v-model:visiable="visiable" v-if="visiable" @submit="limitedSubmit" />
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload" />
    </div>
  </el-form>
</template>

<script setup lang="ts">
import tableView from './components/tableView.vue'
import {tableDataComApi}  from '../componentApi'

import { activityCreate, activityGoodsCreate, activityGet } from '@/api/shopee/callCenter/discount'
import dialogTips from '../components/dialogTips.vue'
import { tableState } from '../common'

import { Warning, Plus, Delete } from '@element-plus/icons-vue'
import timePicker from './components/timePicker.vue'
import addGoods from '../components/addGoods.vue'
const router = useRouter()
const route = useRoute()

const timeVisiable = ref(false)
const form = reactive({
  name: '',
  beginTime: '',
  endTime: '',
  type: 3,
  goodsIds: '',
  promotionValue: '',
  batchDiscount: '',
  batchAmountFlag: '1',
  batchBuy: '1',
  batchBuyFlag: '',
  batchAmount: '',
  activityAmount: null
})
const formDetail = ref({})
const listData = [
  '促销商品: 1 ~ 1000',
  '折扣上限: 10% ~ 99%',
  '促销价格: 价格比最近7天内的最低价更低（仅考虑原价和卖家折扣',
  '商品评价(0.0-5.0): 无限制',
  '赞数: 无限制',
  '预购: 无法预购',
  '最近30天内的订单: 无限制',
  '出货天数: <= 5',
  '重复控制: 无限制'
]
const dialogVisible = ref(false)
const activeId = ref()
const visiable = ref(false)
const affix = ref(false)
const tableData = ref([])
const selectData = ref([])

const activeTypeCom = computed(() => {
  return (type) => {
    return tableState.find((itc) => itc.type == type)
  }
})
const wayCom = computed(() => {
  return () => {
    return route.query?.way
  }
})
const wayDisable = computed(() => {
  return () => {
    return route.query?.way == 'detail'
  }
})
const limitedSubmit = (record) => {
  selectData.value = record
  
  let arr = record.map((itc,index) => {
    const datas = tableDataComApi.value(itc.specifications)
    let obj = 
     {
      activityId: '',
      color: itc.productImg,
      goodName: itc.productName,
      actualPrice: itc.price,
      price: itc.price,
      rate: 0,
      amount: itc.commodityNum,
      promotionAmount: '',
      flag: 0,
      buyFlag: 0,
      buyLimit: 0,
      specifications: datas,
      rateMoney: '',
      index
    }
    
    return obj
  })
  tableData.value.push(...arr)
}
const changeAffix = (flag) => {
  affix.value = flag
}

const handlerAdd = () => {
  visiable.value = true
}
const timeSubmit = (record) => {
  form.beginTime = record.beginTime
  form.endTime = record.endTime
}
const handlerSubmit = async () => {
  let ids = selectData.value.map((itc) => {
    return itc.id
  })

  form.goodsIds = ids.join(',')
  const res = await activityCreate(form)
  activeId.value = res
  let arrs = []
  tableData.value.map((itc) => {
    itc.activityId = res
    delete itc.index
    arrs.push({ ...itc, specifications: JSON.stringify(itc.specifications) })
  })
  await activityGoodsCreate(arrs)
  timeVisiable.value = true
}
const tableDetele = (record) => {
  if(Array.isArray(record)){
    let indexArr = record.map(itc => {
      return itc.index
    })
    tableData.value = tableData.value.filter((itv) => !indexArr.includes(itv.index))
  }else{
    tableData.value.splice(record.$index,1)
  }

}
const reload = () => {
  router.replace(`/shopee/callCenter/limited/limitedEditer?way=detail&id=${activeId.value}`)
}
// 初始化数据
const initData = (data) => {
  formDetail.value = data
  // 商品数据
  tableData.value = data?.goods.map((itv,index) => {
    return { ...itv, specifications: itv.specifications ? JSON.parse(itv.specifications) : [] ,index}
  })
  // 表单数据
  for (let key in form) {
    form[key] = data[key]
  }
}
onMounted(async () => {
  if (wayDisable.value()) {
    const res = await activityGet({ id: route.query.id })
    initData(res)
  }
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p,
ul,
li {
  padding: 0;
  margin: 0;
}

.callcenter-limited-detail {
  display: flex;
  width: 1264px;
  min-height: calc((100vh - 75px) - 72px);
  margin: 0 auto;
  flex-direction: column;

  .submit-btn {
    display: flex;
    justify-content: flex-end;
    padding: 16px 0;
    align-items: center;
  }

  .sunmit-shadow {
    background-color: #fff;
    box-shadow:
      0 0 16px 0 rgb(0 0 0 / 10%),
      0 2px 4px 0 rgb(0 0 0 / 10%);
  }

  .limited-detail-main {
    position: relative;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

    .products-criteria-panel {
      padding: 16px;
      border: 1px solid #e8e8e8;
      border-radius: 4px;

      .box {
        .text {
          display: flex;
          margin-top: 8px;
          margin-bottom: 16px;
          font-size: 14px;
          font-weight: 500;
          color: #333;
        }

        .box-main {
          display: flex;
          flex-wrap: wrap;

          .box-main-item {
            position: relative;
            display: flex;
            padding-left: 14px;
            margin-bottom: 12px;
            font-size: 14px;
            line-height: 20px;
            color: #666;
            flex: 50%;

            &::before {
              position: absolute;
              top: 6px;
              left: 0;
              display: block;
              width: 5px;
              height: 5px;
              background-color: #ee4d2d;
              border-radius: 50%;
              content: '';
            }
          }
        }
      }
    }

    .detail-header {
      margin-bottom: 24px;
      font-size: 18px;
      font-weight: 500;
      line-height: 20px;
      color: #333;

      > .title {
        font-size: 18px;
        font-weight: 500;
        line-height: 20px;
        color: #333;

        .tip {
          margin-top: 8px;
          font-size: 14px;
          line-height: 16px;
          color: #999;
        }
      }
    }

    .base-detail {
      .content {
        display: flex;

        .content-item {
          flex: 1;

          &:nth-of-type(1) {
            flex: 2;

            .coupon-item {
              position: relative;
              display: flex;
              width: auto;
              height: 64px;
              padding: 12px 28px 12px 12px;
              margin: 0 16px 16px 0;
              overflow: hidden;
              cursor: pointer;
              border: 1px solid #e5e5e5;
              border: none;
              border-radius: 4px;
              box-shadow: 0 0 17px 0 #e2e2e2;
              align-items: center;

              .img {
                width: 24px;
                height: 24px;
                margin: 8px 16px 8px 8px;
                fill: #ee4d2d;
              }

              .dui {
                position: absolute;
                top: 0;
                right: 0;
                width: 28px;
                height: 28px;
                background-color: #ee4d2d;
                border-top-right-radius: 4px;

                .dui-icon {
                  position: absolute;
                  top: 40%;
                  right: -20%;
                  transform: translate(-50%, -50%);
                }

                .dui-l {
                  position: absolute;
                  width: 0;
                  height: 0;
                  border-top: 28px solid transparent;
                  border-left: 28px solid #fff;
                }
              }
            }

            p {
              padding-top: 4px;
              font-size: 12px;
              line-height: 16px;
              color: #666;
            }

            .time-line {
              position: relative;
              display: inline-block;
              width: 20px;
              height: 32px;

              &::before {
                position: absolute;
                top: 50%;
                left: 50%;
                width: 16px;
                height: 1px;
                background-color: #bababa;
                content: '';
                transform: translate(-50%, -50%);
              }
            }

            .input-sunf {
              display: inline-block;
              width: 1px;
              height: calc(100% - 14px);
              margin-left: 8px;
              vertical-align: middle;
              background: #eee;
            }

            .tips {
              margin-top: 4px;
              font-size: 12px;
              color: #666;

              p {
                padding-top: 0;
              }
            }
          }

          &:nth-of-type(2) {
            display: flex;
            flex-direction: column;
            align-items: center;

            .img {
              width: 300px;
              height: 304px;

              img {
                width: 100%;
              }
            }

            p {
              margin-top: 16px;
              font-size: 12px;
              line-height: 1.6;
              color: #666;
            }
          }
        }
      }
    }

    .coupon-display-box {
      width: 100%;

      .all-text {
        font-size: 14px;
        color: #333;
      }

      .all-desc {
        font-size: 12px;
        line-height: 14px;
        color: #c19416;
      }

      .header {
        display: flex;
        margin-top: 24px;
        font-size: 14px;
        align-items: flex-end;
        justify-content: space-between;

        .left {
          color: #999;

          .num {
            font-weight: 500;
            color: #3f3f3f;
          }
        }
      }

      .content-table {
        margin-top: 16px;
        vertical-align: middle;

        :deep(.el-table th.el-table__cell) {
          font-size: 14px;
          font-weight: 400;
          background-color: #f5f5f5;
        }

        .system-box {
          display: flex;

          .system-item {
            width: 32px;
            height: 32px;

            img {
              width: 100%;
            }
          }

          .system-title {
            width: 250px;
            margin-left: 8px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
          }
        }
      }
    }
  }

  .freight-display-box {
    .p {
      width: 100%;
      padding-top: 20px;
      padding-left: 20px;
      margin-bottom: 8px;
      font-size: 12px;
      line-height: 14px;
      color: #999;

      li {
        display: list-item;
        border: 0;
      }
    }

    :deep(.table-freight) {
      width: 70%;
      border: 1px solid #e5e5e5;
      border-bottom: none;
    }

    :deep(.table-freight th.el-table__cell) {
      font-size: 14px;
      font-weight: 400;
      background-color: #f5f5f5;
    }
  }
}
</style>
