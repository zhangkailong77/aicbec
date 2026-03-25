<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:38:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 20:25:37
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large">
    <div class="callcenter-freight-detail">
      <main class="freight-detail-main">
        <section class="base-detail detail-header">
          <header class="title">基本详情</header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="运费促销名称" props="name">
                <el-input
                  v-model="form.name"
                  placeholder="请输入"
                  size="large"
                  maxlength="150"
                  show-word-limit
                  :disabled="wayDisable()"
                />
                <p>运费折扣名称将不会展示于买家。</p>
              </el-form-item>
              <el-form-item label="运费促销期" props="during">
                <el-radio-group v-model="form.during" size="large" :disabled="wayDisable()">
                  <el-space direction="vertical" alignment="normal">
                    <el-radio
                      v-for="(item, index) in rewardTypeArr"
                      :key="index"
                      :label="item.value"
                    >
                      <span>{{ item.label }}</span>
                    </el-radio>
                    <el-space v-if="form.during == 1">
                      <el-date-picker
                        v-model="form.beginTime"
                        :disabled="wayDisable()"
                        type="datetime"
                        value-format="YYYY-MM-DD HH:mm:ss"
                        placeholder="Select date and time"
                      />
                      <span class="time-line"></span>
                      <el-date-picker
                        v-model="form.endTime"
                        :disabled="wayDisable()"
                        type="datetime"
                        value-format="YYYY-MM-DD HH:mm:ss"
                        placeholder="Select date and time"
                      />
                    </el-space>
                  </el-space>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="折扣预算" props="during">
                <el-radio-group v-model="form.discountBudget" size="large" :disabled="wayDisable()">
                  <el-space direction="vertical" alignment="normal">
                    <el-radio
                      v-for="(item, index) in discountBudgetArr"
                      :key="index"
                      :value="item.value"
                      :label="item.value"
                    >
                      <span>{{ item.label }}</span>
                    </el-radio>
                    <div v-if="form.discountBudget == 1">
                      <el-input
                        v-model="form.discountValue"
                        placeholder="请输入数字"
                        size="large"
                        maxlength="150"
                        type="number"
                        :disabled="wayDisable()"
                      >
                        <template #prefix>
                          RM
                          <span class="input-sunf"></span>
                        </template>
                      </el-input>
                      <p>运费折扣名称将不会展示于买家。</p>
                    </div>
                  </el-space>
                </el-radio-group>
              </el-form-item>
            </div>
            <div class="content-item">
              <div class="img">
                <img
                  src="https://deo.shopeemobile.com/shopee/shopee-seller-live-sg/mmf_portal_seller_root_dir/static/modules/shipping-promotion/image/CH-S@2x.f2c40b1.png"
                />
              </div>
            </div>
          </main>
        </section>
      </main>
      <main class="freight-detail-main freight-display-box">
        <section class="base-detail detail-header">
          <header class="title">物流渠道&费用 </header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="运送渠道" props="chanel">
                <el-checkbox-group v-model="chanelVal" :disabled="wayDisable()">
                  <el-row>
                    <el-col :span="8" v-for="(item, index) in checkList" :key="index">
                      <el-space>
                        <el-checkbox
                          :value="item.txt"
                          :label="item.txt"
                        />
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 250px">{{ item?.tip }}</div>
                          </template>
                          <el-icon size="14px" color="#ff4742" v-if="item?.tip">
                            <Warning />
                          </el-icon>
                        </el-tooltip>
                      </el-space>
                    </el-col>
                  </el-row>
                </el-checkbox-group>
              </el-form-item>
              <el-form-item label="运费" props="freight">
                <ul class="p">
                  <li> 设置最多3层最低消费的运费折扣。</li>
                  <li>较高的最低消费将享有较高的运费折扣。</li>
                </ul>
                <el-table :data="tableData" class="table-freight" fit>
                  <el-table-column label="阶层" type="index" width="80" />
                  <el-table-column label="最低消费金额" prop="minMoney" width="180">
                    <template #default="{ row, $index }">
                      <el-input
                        v-model="row.minMoney"
                        placeholder="请输入数字"
                        size="large"
                        maxlength="150"
                        @change="handlerChange($index, 'minMoney')"
                        type="number"
                        :disabled="wayDisable()"
                      >
                        <template #prefix>
                          RM
                          <span class="input-sunf"></span>
                        </template>
                      </el-input>
                    </template>
                  </el-table-column>
                  <el-table-column label="运费" prop="subsidy">
                    <template #default="{ row, $index }">
                      <el-radio-group
                        v-model="row.discountBudget"
                        size="large"
                        :disabled="wayDisable()"
                      >
                        <el-space direction="vertical" alignment="normal">
                          <p></p>
                          <el-radio
                            v-for="(item, index) in discountList"
                            :key="index"
                            :label="item.value"
                            :value="item.value"
                            :disabled="radioDisabledCom(item,row)"
                          >
                            <el-space>
                              <span>{{ item.label }}</span>
                              <el-input
                                v-if="index == 0"
                                :disabled="row.discountBudget != 0 || wayDisable()"
                                v-model="row.subsidy"
                                placeholder="请输入数字"
                                type="number"
                                @change="handlerChange($index, 'minMoney')"
                                size="large"
                                maxlength="150"
                              >
                                <template #prefix>
                                  RM
                                  <span class="input-sunf"></span>
                                </template>
                              </el-input>
                            </el-space>
                          </el-radio>
                        </el-space>
                      </el-radio-group>
                    </template>
                  </el-table-column>
                  <el-table-column label="操作" width="80">
                    <template #default="{$index}">
                      <el-button :icon="Delete" circle @click="handlerDelete($index)" v-if="tableData.length >1" />
                    </template>
                  </el-table-column>
                  <template #append>
                    <el-link
                    v-if="tableData.length < 3"
                      type="primary"
                      :icon="Plus"
                      :disabled="addDisabled"
                      @click="handlerAddPrice"
                      >新增促销规则</el-link
                    >
                  </template>
                </el-table>
              </el-form-item>
            </div>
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
      <addGoods v-model:visiable="visiable" />
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload" />
    </div>
  </el-form>
</template>

<script setup lang="ts">
import { Warning, Plus, Delete } from '@element-plus/icons-vue'
import { freightCreate, freightGet } from '@/api/shopee/callCenter/freight'
import addGoods from '../components/addGoods.vue'
import dialogTips from '../components/dialogTips.vue'

const router = useRouter()
const route = useRoute()
const form = reactive({
  name: '',
  beginTime: '',
  endTime: '',
  during: 0,
  discountBudget: 0,
  discountValue: '',
  chanel: '',
  freight: '',
  value: ''
})
const timeVisiable = ref(false)
const chanelVal = ref([])
const checkList = ref([
  {
    txt: 'Instant Delivery by ShopeeFood',
    disabled: false,
    tip: ''
  },
  {
    txt: ' Doorstep Delivery (Sea Shipping) ',
    disabled: false,
    tip: ''
  },
  {
    txt: ' Economy Delivery (Mail Drop) ',
    disabled: false,
    tip: ''
  },
  {
    txt: ' Doorstep Delivery ',
    disabled: false,
    tip: ''
  },
  {
    txt: ' Self Collection Point (SPX Express) ',
    disabled: false,
    tip: ''
  },
  {
    txt: ' Bulky Delivery ',
    disabled: false,
    tip: ''
  }
])
const discountList = ref([
  {
    label: '补贴',
    value: 0
  },
  {
    label: '免运费',
    value: 1
  }
])
const rewardTypeArr = [
  {
    label: '没有限时',
    value: 0
  },
  {
    label: '所选促销期间',
    value: 1
  }
]
const discountBudgetArr = [
  {
    label: '无预算限制',
    value: 0
  },
  {
    label: '已选的预算限制',
    value: 1
  }
]
const visiable = ref(false)
const affix = ref(false)
const tableData = ref([
  {
    id: 1,
    minMoney: '',
    discountBudget: 0,
    subsidy: ''
  }
])
const addDisabled = ref(true)
const tableId = ref('')
const radioDisabledCom = computed(() => {
  return (item,record) => {
    const index = tableData.value.findIndex(itc => itc.discountBudget == 1)
    return item.value == '1' && index !=-1 && record.discountBudget!=item.value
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
const changeAffix = (flag) => {
  affix.value = flag
}
const handlerChange = (index, name) => {
  addDisabled.value = !tableData.value.every((itc) => itc.minMoney && (itc.subsidy || itc.discountBudget == 1))
}
const handlerDelete = (index)=>{
  tableData.value.splice(index,1)
}
const handlerSubmit = async () => {
  form.chanel = chanelVal.value.join(',')
  form.value = JSON.stringify(tableData.value)
  tableId.value = await freightCreate(form)
  timeVisiable.value = true
}
// 初始化数据
const initData = (data) => {
  for (let key in form) {
    if (key == 'chanel') {
      chanelVal.value = data[key].split(',')
    } else if (key == 'value') {
      if (data[key]) {
        tableData.value = JSON.parse(data[key])
      }
    } else {
      form[key] = data[key]
    }
  }
}
// 新增运费规则
const handlerAddPrice = () => {
  if (tableData.value.length < 3) {
    tableData.value.push({
      id: tableData.value.length,
      minMoney: '',
      discountBudget: 0,
      subsidy: ''
    })
    addDisabled.value = !tableData.value.every((itc) => itc.minMoney && itc.subsidy)
  }
}
const reload = () => {
  router.replace(`/shopee/callCenter/freight/freightEditer?way=detail&id=${tableId.value}`)
}
onMounted(async () => {
  if (wayDisable.value()) {
    const res = await freightGet({ id: route.query.id })
    console.log(res, '获取数据')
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

.callcenter-freight-detail {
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

  .freight-detail-main {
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
