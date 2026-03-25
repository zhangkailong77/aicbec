<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:38:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 14:27:56
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large">
    <div class="callcenter-coupon-detail">
      <main class="coupon-detail-main">
        <section class="base-detail detail-header">
          <header class="title"
            >基本详情
            <span :class="['active', activeTypeCom(formDetail?.status)?.status]">
              {{ activeTypeCom(formDetail?.status)?.title }}
            </span>
          </header>
          <main class="content" v-if="!wayDisable()">
            <div class="content-item">
              <el-form-item label="折扣促销名称" props="name">
                <el-input v-model="form.name" size="large" maxlength="150" show-word-limit />
                <p>折扣促销名称将不会展示给买家。</p>
              </el-form-item>
              <el-form-item label="折扣促销期间" props="beginTime">
                <el-space direction="vertical" alignment="normal">
                  <el-space>
                    <el-date-picker
                      v-model="form.beginTime"
                      value-format="YYYY-MM-DD HH:mm:ss"
                      type="datetime"
                      placeholder="Select date and time"
                    />
                    <span class="time-line"></span>
                    <el-date-picker
                      v-model="form.endTime"
                      value-format="YYYY-MM-DD HH:mm:ss"
                      type="datetime"
                      placeholder="Select date and time"
                    />
                  </el-space>
                  <p>促销期间必须少于180天</p>
                </el-space>
              </el-form-item>
            </div>
            <div class="content-item"> </div>
          </main>
          <main class="content-readonly" v-else>
            <el-row>
              <el-col :span="8">
                <label>促销类型 </label>
                <span>折扣</span>
              </el-col>
              <el-col :span="8">
                <label>折扣促销名称 </label>
                <span>{{ form.name }}</span>
              </el-col>
              <el-col :span="8">
                <label>折扣促销期间 </label>
                <span>{{ form.beginTime }}~{{ form.endTime }}</span>
              </el-col>
            </el-row>
          </main>
        </section>
      </main>
      <main class="coupon-detail-main">
        <section class="coupon-display-box detail-header">
          <header class="title">
            <span>折扣促销商品</span>
            <p class="tip" v-if="tableData.length == 0">添加商品到折扣促销并设定折扣价格。</p>
          </header>

          <header class="header">
            <div class="left" v-if="tableData.length > 0">
              <span>{{ tableData.length }}</span>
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
          </header>
          <main class="content-table">
            <table-view
              v-if="tableData.length > 0"
              :readonly="wayDisable()"
              v-model:data="tableData"
              v-model:value="form"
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
      <addGoods v-model:visiable="visiable" v-if="visiable" @submit="discountSubmit" />
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload" />
    </div>
  </el-form>
</template>

<script setup lang="ts">
import {
  activityCreate,
  activityGoodsCreate,
  activityGet,
  activityUpdate,
  activityGoodsDelete
} from '@/api/shopee/callCenter/discount'
import { tableDataComApi } from '../componentApi'
import tableView from './components/tableView.vue'
import { Plus } from '@element-plus/icons-vue'
import dialogTips from '../components/dialogTips.vue'
import { tableState } from '../common'
import addGoods from '../components/addGoods.vue'
const router = useRouter()
const route = useRoute()
const timeVisiable = ref(false)

const form = reactive({
  id: '',
  name: '',
  beginTime: '',
  endTime: '',
  type: 0,
  goodsIds: '',
  promotionValue: '',
  batchDiscount: '',
  batchAmountFlag: '1',
  batchBuy: '1',
  batchBuyFlag: '',
  batchAmount: ''
})
const activeId = ref()
const visiable = ref(false)
const formDetail = ref()
const affix = ref(false)
const tableData = ref([])
const selectData = ref([])
const activeTypeCom = computed(() => {
  return (type) => {
    return tableState.find((itc) => itc.type == type)
  }
})

const wayDisable = computed(() => {
  return (type = 'detail') => {
    return route.query?.way == type
  }
})
const wayCom = computed(() => {
  return () => {
    return route.query?.way
  }
})
const changeAffix = (flag) => {
  affix.value = flag
}
const handlerAdd = () => {
  visiable.value = true
}
const discountSubmit = (record) => {
  selectData.value = record
  let arr = record.map((itc, index) => {
    return {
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
      specifications: tableDataComApi.value(itc.specifications),
      rateMoney: '',
      index
    }
  })
  tableData.value.push(...arr)
}
const handlerSubmit = async () => {
  // 创建或者 复制的时候
  if (wayDisable.value('create') || wayDisable.value('copay')) {
    let ids = selectData.value.map((itc) => {
      return itc.id
    })
      
    if(ids?.length > 0){
      form.goodsIds += ids.join(',')

    }
    delete form.id
    const res = await activityCreate(form)
    activeId.value = res
    let arrs = []
    tableData.value.map((itc) => {
      itc.activityId = res
      delete itc.index
      if(itc?.id){
        delete itc.id
      }
      
      arrs.push({ ...itc, specifications: JSON.stringify(itc.specifications) })
    })

    await activityGoodsCreate(arrs)
  }
  // 编辑
  if (wayDisable.value('editer')) {
    
    await activityUpdate([form])
  
    let arrs = []
    tableData.value.map((itc) => {
      itc.activityId = form.id
      delete itc.index
      arrs.push({ ...itc, specifications: JSON.stringify(itc.specifications) })
    })
    let idv = []
     tableData.value.map(itb => {
      if(itb?.id){
        idv.push(itb.id)
      }
     })
     if(idv?.length > 0){
      await activityGoodsDelete({id:idv.join(',')})
     }
    arrs.map(itc => {
      if(itc.id){
        delete itc.id

      }
    })
    await activityGoodsCreate(arrs)
    activeId.value = form.id
  }
  timeVisiable.value = true
}
const tableDetele =async (record) => {
  let goodsArr = form.goodsIds.split(',')
  if (Array.isArray(record)) {
    let ids = []
    let indexArr = record.map((itc) => {
      if(tableData.value[itc.index]?.id){
        ids.push(tableData.value[itc.index].id)
      }
      
      return itc.index
    })
    if(ids.length > 0){
      await activityGoodsDelete({id:ids.join(',')})
      let newGoods = goodsArr.filter(itc => !ids.includes(itc))
      form.goodsIds = newGoods.join(',')
    }
    tableData.value = tableData.value.filter((itv) => !indexArr.includes(itv.index))
 
  } else {
    if(tableData.value[record.$index]?.id){
      await activityGoodsDelete({id:tableData.value[record.$index]?.id})
      let newGoods = goodsArr.filter(itc => itc!=tableData.value[record.$index]?.id)
      form.goodsIds = newGoods.join(',')

    }
    tableData.value.splice(record.$index, 1)
  }
  
}
const reload = () => {
  router.replace(`/shopee/callCenter/discount/discountEditer?way=detail&id=${activeId.value}`)
}
// 初始化数据
const initData = (data) => {
  formDetail.value = data
  // 商品数据
  tableData.value = data?.goods.map((itv, index) => {
    return {
      ...itv,
      specifications: itv.specifications ? JSON.parse(itv.specifications) : [],
      index
    }
  })
  // 表单数据
  for (let key in form) {
    form[key] = data[key]
  }
}
onMounted(async () => {
  if (wayDisable.value() || wayDisable.value('editer') || wayDisable.value('copay')) {
    const res = await activityGet({ id: route.query.id })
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

.callcenter-coupon-detail {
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

  .coupon-detail-main {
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
          flex: 1;

          &:nth-of-type(1) {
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

          span {
            &:nth-of-type(1) {
              font-weight: 500;
              color: #3f3f3f;
            }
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
