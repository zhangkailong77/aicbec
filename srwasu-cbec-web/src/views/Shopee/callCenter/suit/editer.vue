<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:38:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 20:27:37
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large">
    <div class="call-suit-editer">
      <main class="coupon-suit-main">
        <section class="base-detail detail-header">
          <header class="title">
            基本详情
            <span :class="['active', activeTypeCom(formDetail?.status)?.status]">
              {{ activeTypeCom(formDetail?.status)?.title }}
            </span>
          </header>
          <main class="content" v-if="!wayDisable()">
            <div class="content-item">
              <el-form-item label="套装名称" props="name">
                <el-input v-model="form.name" size="large" maxlength="25" show-word-limit />
                <p>套装优惠名称将不会展示给买家。</p>
              </el-form-item>
              <el-form-item label="套装优惠期间" props="beginTime">
                <el-space direction="vertical" alignment="normal">
                  <el-space>
                    <el-date-picker
                      v-model="form.beginTime"
                      type="datetime"
                      value-format="YYYY-MM-DD HH:mm:ss"
                      placeholder="Select date and time"
                    />
                    <span class="time-line"></span>
                    <el-date-picker
                      v-model="form.endTime"
                      type="datetime"
                      value-format="YYYY-MM-DD HH:mm:ss"
                      placeholder="Select date and time"
                    />
                  </el-space>
                  <p>促销期间必须少于180天</p>
                </el-space>
              </el-form-item>
              <el-form-item label="套装优惠类型" props="discountType">
                <el-radio-group v-model="form.discountType" size="large">
                  <el-radio v-for="(item, index) in rewardTypeArr" :key="index" :label="item.value">
                    <span>{{ item.label }}</span>
                  </el-radio>
                </el-radio-group>
                <el-table :data="tableReward" style="width: 100%" border>
                  <el-table-column type="index" label="阶层" width="80" />
                  <el-table-column prop="num">
                    <template #default="{ row }">
                      <div class="table-item">
                        <el-space>
                          <span>购买</span>
                          <el-input v-model="row.num" style="width: 120px" />
                          <span>个商品{{ tableText() }}</span>
                          <el-input v-model="row.price" style="width: 120px">
                            <template
                              v-if="form.discountType == 2 || form.discountType == 1"
                              #prefix
                            >
                              RM
                              <span class="input-sunf"></span>
                            </template>
                            <template v-if="form.discountType == 0" #suffix>
                              <span class="input-sunf" style="margin-right: 5px"></span>
                              %折扣
                            </template>
                          </el-input>
                          <span v-if="form.discountType == 2">元</span>
                        </el-space>
                      </div>
                    </template>
                  </el-table-column>

                  <el-table-column label="操作" width="80">
                    <template #default="{ $index }">
                      <el-button :icon="Delete" circle @click="handlerRewardDel($index)" />
                    </template>
                  </el-table-column>
                  <template #append>
                    <el-link
                      type="primary"
                      :icon="Plus"
                      v-if="tableReward?.length < 3"
                      @click="handlerAddtableReward"
                      >添加阶层</el-link
                    >
                  </template>
                </el-table>
              </el-form-item>
              <el-form-item label="购买限制" props="limited">
                <el-input v-model="form.limited" size="large" maxlength="8" type="number" />
                <p>买家可购买套装优惠的最大数量。</p>
              </el-form-item>
            </div>
            <div class="content-item">
              <div class="img">
                <img
                  src="https://deo.shopeemobile.com/shopee/shopee-seller-live-sg/mmf_portal_seller_root_dir/static/modules/bundle-deal/image/phone_bg.076ca95.png"
                />
              </div>
              <p></p>
            </div>
          </main>
          <main class="content-readonly" v-else>
            <el-row>
              <el-col :span="8">
                <label>套装名称 </label>
                <span>{{ form.name }}</span>
              </el-col>
              <el-col :span="8">
                <label>套装优惠期间 </label>
                <span>{{ form.beginTime }}~{{ form.endTime }}</span>
              </el-col>
              <el-col :span="8">
                <label>购买限制 </label>
                <span>{{ form.limited ? `每位买家${form.limited}个套装优惠` : '' }}</span>
              </el-col>
              <el-col :span="8">
                <label>套装优惠类型 </label>
                <p class="textOverflow">
                  <span v-for="(item, index) in tableReward" :key="index">{{
                    discountTypeText(form.discountType, item)
                  }}</span>
                </p>
              </el-col>
            </el-row>
          </main>
        </section>
      </main>
      <main class="coupon-suit-main">
        <section class="coupon-display-box detail-header">
          <header class="title">
            <span>套装优惠商品</span>
            <p class="tip" v-if="tableData.length == 0">请添加商品到套装优惠。</p>
            <p class="tip" v-else>套装优惠的商品必须有至少一个共同的物流方式。</p>
          </header>

          <header class="header">
            <div class="left" v-if="tableData.length > 0">
              <span>总共</span>

              <span class="num">{{tableData.length}}</span>
              <span>个商品</span>
            </div>
            <el-button
              plain
              color="#ee4d2d"
              v-if="!wayDisable()"
              :icon="Plus"
              size="large"
              @click="handlerAdd"
              >添加商品</el-button
            >
            <span v-else></span>
          </header>
          <main class="content-table">
            <table-view
              v-if="tableData.length > 0"
              v-model:data="tableData"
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
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload" />

      <addGoods v-model:visiable="visiable" v-if="visiable" @submit="suitSubmit" />
    </div>
  </el-form>
</template>

<script setup lang="ts">
import tableView from './components/tableView.vue'
import { QuestionFilled, Plus, Delete } from '@element-plus/icons-vue'
import { activityCreate, activityGoodsCreate, activityGet } from '@/api/shopee/callCenter/discount'
import dialogTips from '../components/dialogTips.vue'
import { tableState } from '../common'
import addGoods from '../components/addGoods.vue'
const router = useRouter()
const route = useRoute()
const selectData = ref([])
const activeId = ref()
const timeVisiable = ref(false)
const formDetail = ref()
const form = reactive({
  name: '',
  beginTime: '',
  endTime: '',
  type: 1,
  goodsIds: '',
  discountType: 0,
  discountValue: '',
  limited: null,
  promotionValue: '',
  batchDiscount: '',
  batchAmountFlag: '1',
  batchBuy: '1',
  batchBuyFlag: '',
  batchAmount: ''
})
const rewardTypeArr = [
  {
    label: '折扣巴仙率',
    value: 0
  },
  {
    label: '固定折扣金额',
    value: 1
  },
  {
    label: '套装价格',
    value: 2
  }
]
const visiable = ref(false)

const affix = ref(false)
const tableData = ref([])
const tableReward = ref([
  {
    num: '',
    price: ''
  },
  {
    num: '',
    price: ''
  }
])
// computed
const discountTypeText = computed(() => {
  return (type, record) => {
    if (record.num && record.price) {
      if (type == '0') {
        return `购买 ${record.num} 个商品享受${record.price}折扣巴仙率`
      } else if (type == '1') {
        return `购买 ${record.num} 个商品减RM${record.price}`
      } else if (type == '2') {
        return `购买 ${record.num} 个商品共RM${record.price}元`
      } else {
        return ''
      }
    } else {
      return ''
    }
  }
})
const activeTypeCom = computed(() => {
  return (type) => {
    return tableState.find((itc) => itc.type == type)
  }
})
const wayDisable = computed(() => {
  return () => {
    return route.query?.way == 'detail'
  }
})
const wayCom = computed(() => {
  return () => {
    return route.query?.way
  }
})
const tableText = computed(() => {
  return () => {
    let txt = form.discountType
    return txt == 0 ? '享受' : txt == 1 ? '减' : '共'
  }
})
// function
const changeAffix = (flag) => {
  affix.value = flag
}

const handlerRewardDel = (index) => {
  tableReward.value.splice(index, 1)
}
const handlerAdd = () => {
  visiable.value = true
}
const suitSubmit = (record) => {
  selectData.value = record
  let arr = record.map((itc,index) => {
    return {
      activityId: '',
      color: itc.productImg,
      goodName: itc.productName,
      actualPrice: itc.price,
      price: '',
      rate: '',
      amount: itc.commodityNum,
      promotionAmount: '',
      flag: 0,
      buyFlag: 0,
      buyLimit: 0,
      specifications: itc.specifications,
      rateMoney: '',
      index
    }
  })
  tableData.value.push(...arr)
}
const handlerAddtableReward = () => {
  tableReward.value.push({
    num: '',
    price: ''
  })
}
const handlerSubmit = async () => {
  form.discountValue = JSON.stringify(tableReward.value)
  let ids = selectData.value.map((itc) => {
    return itc.id
  })

  form.goodsIds = ids.join(',')
  const res = await activityCreate(form)
  activeId.value = res
  tableData.value.map((itc) => {
    delete itc.index
    itc.activityId = res
  })
  await activityGoodsCreate(tableData.value)
  timeVisiable.value = true
}
const tableDetele = (record) => {

  if(Array.isArray(record)){
    let indexArr = record.map(itc => {
      return itc.index
    })
    tableData.value = tableData.value.filter((itv) => !indexArr.includes(itv.index))
  }else{
    tableData.value.splice(record.$index, 1)
  }
}
// 初始化数据
const initData = (data) => {
  formDetail.value = data
  // 商品数据
  tableData.value = data?.goods.map((itv,index) => {
    return { ...itv ,index}
  })
  // 表单数据
  for (let key in form) {
    if (key == 'discountValue') {
      if (data[key]) {
        tableReward.value = JSON.parse(data[key])
      }
    } else {
      form[key] = data[key]
    }
  }
}
const reload = () => {
  router.replace(`/shopee/callCenter/suit/suitEditer?way=detail&id=${activeId.value}`)
}
onMounted(async () => {
  if (wayDisable.value()) {
    const res = await activityGet({ id: route.query.id })
    console.log(res, 'res--')
    initData(res)
  }
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.call-suit-editer {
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

  .coupon-suit-main {
    position: relative;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

    .detail-header {
      margin-bottom: 24px;
      font-size: 18px;
      font-weight: 500;
      line-height: 20px;
      color: #333;

      > .title {
        display: flex;
        align-items: center;
        font-size: 18px;
        font-weight: 500;
        line-height: 20px;
        color: #333;

        .active {
          position: relative;
          display: inline-block;
          height: 18px;
          padding: 0 4px;
          margin-left: 8px;
          font-size: 12px;
          font-weight: 500;
          line-height: 18px;
          vertical-align: middle;
          background-color: #fff;
          border: 1px solid transparent;
          border-right: 0;
          border-bottom-left-radius: 2px;
          border-top-left-radius: 2px;
          box-sizing: border-box;
        }

        .default {
          color: #666;
          background-color: #eee;
        }

        .danger {
          color: #ee4d2d;
          background-color: #fff1f0;
        }

        .success {
          color: #5c7;
          background-color: #eaf9ef;
        }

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
            flex: 1;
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

      .content-readonly {
        font-size: 14px;
        color: rgb(136 136 136);

        :deep(.el-col) {
          display: flex;
          margin-top: 24px;
        }

        label {
          &::after {
            content: ':';
          }
        }

        span {
          padding-left: 6px;
          font-weight: 500;
          color: rgb(51 51 51);
        }

        .textOverflow {
          width: calc(100% - 100px);
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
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
}
</style>
