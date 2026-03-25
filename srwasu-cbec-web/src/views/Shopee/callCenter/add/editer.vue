<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:38:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 15:31:01
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large">
    <div class="callcenter-add-detail">
      <el-steps direction="vertical" :active="stepsActive" finish-status="success">
        <el-step>
          <template #description>
            <main class="add-detail-main">
              <section class="base-detail detail-header">
                <header class="title">
                  <div class="left">
                    <span class="text">基本详情</span>
                    <span class="status">接下来的活动</span>
                  </div>
                  <div class="right">
                    <el-link type="primary" :underline="false" :icon="EditPen" :disabled="disabledCom()"
                      v-if="readonlyArr[0] && !wayDisable()" @click="handlerEditer(0)">编辑</el-link>
                  </div>
                </header>
                <main class="content" v-if="!readonlyArr[0] && !wayDisable()">
                  <div class="content-item">
                    <el-form-item label="促销类型" props="promotion">
                      <div :class="['coupon-item', { 'active-check': form.promotion == item.value }]"
                        v-for="(item, index) in addRecord.sellTypeList" :key="index" @click="handlerCheck(item)">
                        <span class="img">
                          <img :src="item.url" />
                        </span>
                        <span class="text">{{ item?.label }}</span>
                        <div class="dui">
                          <div class="dui-l"></div>
                          <span class="dui-icon">
                            <el-icon color="#fff">
                              <Check />
                            </el-icon>
                          </span>
                        </div>
                      </div>
                      <div class="mask" v-if="disabled"></div>
                    </el-form-item>

                    <el-form-item props="name">
                      <template #label>
                        <span v-if="form.promotion == 0">加购优惠名称</span>
                        <span v-else>最低消费赠品名称</span>
                      </template>
                      <el-input v-model="form.name" size="large" placeholder="请输入" />
                      <p>{{
    form.promotion == 0
      ? '加购优惠名称将不会展示于买家。'
      : '最低消费赠品名称将不会展示于买家。'
  }}</p>
                    </el-form-item>
                    <el-form-item label="加购优惠期" props="beginTime">
                      <el-space direction="vertical" alignment="normal">
                        <el-space>
                          <el-date-picker v-model="form.beginTime" value-format="YYYY-MM-DD HH:mm:ss" type="datetime"
                            placeholder="Select date and time" />
                          <span class="time-line"></span>
                          <el-date-picker v-model="form.endTime" value-format="YYYY-MM-DD HH:mm:ss" type="datetime"
                            placeholder="Select date and time" />
                        </el-space>
                        <p>结束时间必须比开始时间晚至少一小时。</p>
                        <p>一旦促销储存成功，活动时间只能缩短。</p>
                      </el-space>
                    </el-form-item>
                    <el-form-item props="limited">
                      <template #label>
                        <span v-if="form.promotion == 0">加购商品购买限制</span>
                        <span v-else>赠品规则</span>
                      </template>
                      <el-input v-if="form.promotion == 0" v-model="form.limited" size="large" max="100"
                        placeholder="上限为100个" type="number"/>
                      <p v-else>
                        <el-space>
                          <span>消费</span>
                          <el-input v-model="price" style="width: 120px">
                            <template #prefix>
                              RM
                              <span class="input-sunf"></span>
                            </template>
                          </el-input>
                          <span>以获得</span>
                          <el-input v-model="num" placeholder="数量少于50" style="width: 150px" />
                          <span>赠品</span>
                        </el-space>
                      </p>

                      <p v-if="form.promotion == 0">每购买一个主商品可购买加购商品的最大数量</p>
                    </el-form-item>
                    <el-form-item>
                      <el-button color="#ee4d2d" @click="handlerStorage(0)">存储</el-button>
                    </el-form-item>
                  </div>

                  <div class="content-item">
                    <div class="img">
                      <img
                        src="https://deo.shopeemobile.com/shopee/shopee-seller-live-sg/mmf_portal_seller_root_dir/static/modules/bundle-deal/image/phone_bg.076ca95.png" />
                    </div>
                    <p> {{ imgCom() }}</p>
                  </div>
                </main>
                <main class="content-readonly" v-else>
                  <el-row>
                    <el-col :span="8">
                      <label>促销类型 </label>
                      <span>{{ promotionCom(form.promotion) }}</span>
                    </el-col>
                    <el-col :span="8">
                      <label>
                        促销名称
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 250px">加购优惠名称将不会展示于买家。</div>
                          </template>
                          <span style="padding-top: 5px; padding-left: 5px">
                            <el-icon size="14px" color="#909399">
                              <QuestionFilled />
                            </el-icon>
                          </span>
                        </el-tooltip>
                      </label>
                      <span>{{ form.name }}</span>
                    </el-col>
                    <el-col :span="8">
                      <label> 促销时期 </label>
                      <span>{{ form.beginTime }} - {{ form.endTime }}</span>
                    </el-col>
                    <el-col :span="8" v-if="form.promotion == 0">
                      <label>
                        加购商品购买限制
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 250px">每购买一个主商品可购买加购商品的最大数量</div>
                          </template>
                          <span style="padding-top: 5px; padding-left: 5px">
                            <el-icon size="14px" color="#909399">
                              <QuestionFilled />
                            </el-icon>
                          </span>
                        </el-tooltip>
                      </label>
                      <span>{{ form.limited }}</span>
                    </el-col>
                    <el-col :span="8" v-if="form.promotion == 1">
                      <label> 赠品规则 </label>
                      <span>消费 <strong>RM{{ price }}</strong> 以获得
                        <strong>{{ num }} 赠品</strong></span>
                    </el-col>
                  </el-row>
                </main>
              </section>
            </main>
          </template>
        </el-step>
        <el-step>
          <template #description>
            <main class="add-detail-main">
              <section class="coupon-display-box detail-header">
                <header class="title">
                  <div class="left">
                    <span>主要商品</span>
                    <p class="tip">买家可在同一个加购优惠中购买最多100个主要商品</p>
                  </div>
                  <div class="right">
                    <el-link type="primary" :underline="false" v-if="readonlyArr[1] && !wayDisable()" :icon="EditPen"
                      :disabled="disabledCom()" @click="handlerEditer(1)">编辑主要商品</el-link>
                  </div>
                </header>
                <header class="header" v-if="tableMainData.length > 0">
                  <el-input v-model="formMainData.search" style="width: 448px" placeholder="input"
                    class="input-with-select">
                    <template #prepend>
                      <el-select v-model="formMainData.searchType" style="width: 115px">
                        <el-option label="商品名称" value="1" />
                        <el-option label="商品编号" value="2" />
                      </el-select>
                    </template>
                    <template #suffix>
                      <span style="cursor: pointer">
                        <el-icon>
                          <Search />
                        </el-icon>
                      </span>
                    </template>
                  </el-input>
                </header>
                <header class="header">
                  <div class="left" v-if="tableMainData.length > 0">
                    <span>已开启</span>
                    <span class="num">1</span>
                    <span>个商品</span>，
                    <span>总共</span>
                    <span class="num">2</span>
                    <span>个商品</span>，
                  </div>
                  <el-button plain color="#ee4d2d" v-if="!readonlyArr[1] && !wayDisable()" :icon="Plus" size="large"
                    @click="handlerAdd('main')">添加主要商品</el-button>
                </header>
                <main class="content-table">
                  <table-main-view v-if="tableMainData.length > 0" v-model:data="tableMainData"
                    :read-only="readonlyArr[1]" :wayonly="!wayDisable()" @delete="handlerDelete" />
                </main>
                <footer :class="['submit-btn']" v-if="!readonlyArr[1] && tableMainData.length > 0 && !wayDisable()">
                  <el-button color="#ee4d2d" @click="handlerStorage(1)">存储</el-button>
                </footer>
              </section>
            </main>
          </template>
        </el-step>
        <el-step>
          <template #description>
            <main class="add-detail-main">
              <section class="coupon-display-box detail-header">
                <header class="title">
                  <div class="left">
                    <span>{{ form.promotion == 0 ? '加购商品' : '赠品' }}</span>
                    <p class="tip" v-if="form.promotion == 0">买家可在购买任何主商品时，以折扣价格购买加购商品。</p>
                    <p class="tip" v-else>买家只能在每个订单领取一次赠品。 </p>
                  </div>
                  <div class="right">
                    <el-link type="primary" :underline="false" :icon="EditPen" :disabled="disabledCom()"
                      v-if="readonlyArr[2] && !wayDisable()" @click="handlerEditer(2)">编辑{{ form.promotion == 0 ? '加购商品'
    : '赠品' }}</el-link>
                  </div>
                </header>
                <header class="header" v-if="tableData.length > 0">
                  <el-input v-model="formData.search" style="width: 448px" placeholder="input"
                    class="input-with-select">
                    <template #prepend>
                      <el-select v-model="formData.searchType" style="width: 115px">
                        <el-option label="商品名称" value="1" />
                        <el-option label="商品编号" value="2" />
                      </el-select>
                    </template>
                    <template #suffix>
                      <span style="cursor: pointer">
                        <el-icon>
                          <Search />
                        </el-icon>
                      </span>
                    </template>
                  </el-input>
                </header>
                <header class="header">
                  <div class="left" v-if="tableData.length > 0">
                    <span>已开启</span>
                    <span class="num">1</span>
                    <span>个商品</span>，
                    <template v-if="form.promotion == 0">
                      <span>总共</span>
                      <span class="num">2</span>
                      <span>个商品</span>，
                    </template>
                  </div>
                  <el-button plain color="#ee4d2d" :icon="Plus" size="large" v-if="!readonlyArr[2] && !wayDisable()"
                    @click="handlerAdd(form.promotion + '')">
                    添加{{ form.promotion == 0 ? '加购商品' : '赠品' }}</el-button>
                </header>
                <main class="content-table">
                  <table-view v-if="tableData.length > 0 && form.promotion == 0" v-model:data="tableData"
                    v-model:value="form" :readonly="readonlyArr[2]" :wayonly="!wayDisable()" @delete="handlerDelete" />
                  <table-gifts-view v-if="tableGiftsData.length > 0 && form.promotion == 1"
                    v-model:data="tableGiftsData" v-model:value="form" :readonly="readonlyArr[2]"
                    :wayonly="!wayDisable()" @delete="handlerDelete" />
                </main>
                <footer :class="['submit-btn']" v-if="!readonlyArr[2] && tableData.length > 0 && !wayDisable()">
                  <el-button color="#ee4d2d" @click="handlerStorage(2)">存储</el-button>
                </footer>
              </section>
            </main>
          </template>
        </el-step>
      </el-steps>

      <el-affix position="bottom" :offset="0" @change="changeAffix">
        <footer :class="['submit-btn', affix ? 'sunmit-shadow' : '']">
          <el-button v-if="wayCom() == 'detail'" @click="router.go(-1)">返回列表页面</el-button>
          <span v-else>
            <el-button @click="router.go(-1)">取消</el-button>
            <el-button color="#ee4d2d" @click="handlerSubmit">确认</el-button>
          </span>
        </footer>
      </el-affix>
      <addGoods v-model:visiable="visiable" v-if="visiable" @submit="addSubmit" :limit="1" />
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload" />
    </div>
  </el-form>
</template>

<script setup lang="ts">
import tableView from './components/tableView.vue'
import { tableDataComApi } from '../componentApi'

import tableMainView from './components/tableMainView.vue'
import tableGiftsView from './components/tableGiftsView.vue'
import {
  activityCreate,
  activityGoodsCreate,
  activityGet,
  activityUpdate,
  activityGoodsUpdate,
  activityGoodsDelete
} from '@/api/shopee/callCenter/discount'
import { addRecord } from '../common'
import { QuestionFilled, Plus, EditPen, Check, Search } from '@element-plus/icons-vue'
import dialogTips from '../components/dialogTips.vue'

import addGoods from '../components/addGoods.vue'
const router = useRouter()
const route = useRoute()
const timeVisiable = ref(false)

const form = reactive({
  type: 2,
  id: '',
  promotion: 0,
  name: '',
  beginTime: '',
  endTime: '',
  limited: '',
  mainProduct: '',
  promotionValue: '',
  goodsIds: '',
  batchDiscount: '',
  batchAmountFlag: null,
  batchBuy: null,
  batchAmount: null,
  batchBuyFlag: null
})
const stepsActive = ref(0)
const activeId = ref()
const formData = reactive({
  search: '',
  searchType: '1'
})
const formMainData = reactive({
  search: '',
  searchType: '1'
})
const selectData = ref([])
const formDetail = ref()
const tableDatas = ref([])
const mainData = ref([])
const price = ref()
const num = ref()
const disabled = ref(false)
const tableType = ref('')
const readonlyArr = reactive([false, false, false])
const visiable = ref(false)
const affix = ref(false)
const tableData = ref([])
const tableGiftsData = ref([])
const tableMainData = ref([])
//computed
const promotionCom = computed(() => {
  return (type) => {
    return addRecord.sellTypeList.find((itc) => itc.value == type)?.label || ''
  }
})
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
const imgCom = computed(() => {
  return () => {
    let str = ''
    let val = form.promotion
    if (val == 0) {
      str = '买家会在主要商品页面及购物车看到加购商品'
    } else if (val == 1) {
      str = '购买任何商品以达到最低消费并获得赠品'
    }
    return str
  }
})
const disabledCom = computed(() => {
  return () => {
    return false
  }
})
const addSubmit = (record) => {
  if (tableType.value == 'main') {
    mainData.value = record
    let arr = record.map((itc, index) => {
      return {
        productId: itc.id,
        activityId: '',
        color: itc.productImg,
        goodName: itc.productName,
        actualPrice: itc.price,
        price: itc.price,
        rate: '',
        amount: itc.commodityNum,
        promotionAmount: '',
        shippingDays: itc.shippingDays,
        flag: 0,
        buyFlag: 0,
        buyLimit: 0,
        specifications: tableDataComApi.value(itc.specifications),
        rateMoney: '',
        index
      }
    })
    console.log("arr:", arr)
    tableMainData.value.push(...arr);
    console.log("tableMainData.value:", tableMainData.value)
  } else if (tableType.value == '0') {
    selectData.value = record;
  
  let arr = record.map((itc, index) => {
    return {
      productId: '',
      activityId: '',
      color: itc.productImg,
      goodName: itc.productName,
      actualPrice: itc.price,
      price: itc.price,
      rate: '',
      amount: itc.commodityNum,
      promotionAmount: '',
      shippingDays: itc.shippingDays,
      flag: 0,
      buyFlag: 0,
      buyLimit: 0,
      specifications: tableDataComApi.value(itc.specifications),
      rateMoney: '',
      index
    }
  });

  console.log(tableData.value);
  
  // 使用扩展运算符将 arr 中的每个商品对象推送到 tableData.value 中
  tableData.value.push(...arr);
  } else if (tableType.value == '1') {
    selectData.value = record
    let arr = record.map((itc, index) => {
      return {
        activityId: '',
        color: itc.productImg,
        goodName: itc.productName,
        actualPrice: itc.price,
        price: itc.price,
        rate: '',
        amount: itc.commodityNum,
        promotionAmount: '',
        shippingDays: itc.shippingDays,
        flag: 0,
        buyFlag: 0,
        buyLimit: 0,
        specifications: tableDataComApi.value(itc.specifications),
        rateMoney: '',
        index
      }
    })
    tableData.value.push(...arr);
  }
}
// function
const changeAffix = (flag) => {
  affix.value = flag
}

const handlerCheck = (record) => {
  form.promotion = record.value
}

const handlerAdd = (record) => {
  tableType.value = record
  visiable.value = true
}
// 存储
const handlerStorage = (val) => {
  if (val == 0) {
    readonlyArr[0] = true

    stepsActive.value = 1
    disabled.value = true
  }
  if (val == 1) {
    readonlyArr[1] = true
    stepsActive.value = 2
  }
  if (val == 2) {
    readonlyArr[2] = true
  }
}
const handlerEditer = (val) => {
  readonlyArr[val] = false
  stepsActive.value = val
}
const handlerSubmit = async () => {
  if (form.promotion == 0) {
    form.promotionValue = ''
  } else if (form.promotion == 1) {
    let promotionValue = price.value && num.value ? [price.value, num.value] : []
    form.promotionValue = promotionValue.join(',')
    form.limited = ''
  }
  //创建or复制
  if (wayDisable.value('create') || wayDisable.value('copay')) {
    let ids = selectData.value.map(itc => itc.id).filter(id => id !== undefined && id !== null);
    let minIds = mainData.value.map(itv => itv.id).filter(id => id !== undefined && id !== null);

    if (ids.length > 0) {
      form.goodsIds = ids.join(',');  // 确保正确赋值
    }
    if (minIds.length > 0) {
      form.mainProduct = minIds.join(',');  // 确保正确赋值
    }

    delete form.id;

    const res = await activityCreate(form);
    activeId.value = res;
    tableDatas.value = [];

    if (form.promotion == 0) {
      tableDatas.value = [...tableMainData.value, ...tableData.value];
    } else if (form.promotion == 1) {
      tableDatas.value = [...tableGiftsData.value, ...tableMainData.value];
    }

    let arrvs = [];
    console.log("tableDatas.value:", tableDatas.value);

    tableDatas.value.forEach((nestedArray) => {
      // 解包嵌套的数组
      let item = Array.isArray(nestedArray) ? nestedArray[0] : nestedArray;

      // 确保 item 是对象
      if (typeof item === 'object' && item !== null) {
        item.activityId = res;  // 使用 res 作为 activityId
        delete item.index;

        // 检查 specifications 是否是字符串，并解析为对象
        let specifications = item.specifications;
        if (typeof specifications === 'string') {
          try {
            specifications = JSON.parse(specifications);
          } catch (e) {
            console.error("Failed to parse specifications:", specifications);
          }
        }

        // 确保 specifications 被正确转换为 JSON 字符串
        const newItem = {
          ...item,
          specifications: JSON.stringify(specifications) // 将解析后的对象重新转换为字符串
        };

        console.log("新条目：", newItem);
        arrvs.push(newItem);
      } else {
        console.error("Unexpected data structure:", item);
      }
    });

    console.log("最终的 arrvs 数组:", arrvs);
    await activityGoodsCreate(arrvs);
  }


  // 编辑
  if (wayDisable.value('editer')) {
    await activityUpdate([form])
    tableDatas.value = []
    if (form.promotion == 0) {
      tableDatas.value = [...tableMainData.value, ...tableData.value]
    } else if (form.promotion == 1) {
      tableDatas.value = [...tableGiftsData.value, ...tableMainData.value]
    }
    console.log("tableDatas:", tableDatas.value);

    let arrvs = []
    tableDatas.value.forEach((item) => {
      // 检查 item 是否是一个数组，如果是，解包第一个元素
      if (Array.isArray(item)) {
        item = item[0];
      }

      // 确保 item 是对象
      if (typeof item === 'object' && !Array.isArray(item)) {
        item.activityId = form.id;
        delete item.index;
        const newItem = {
          ...item,
          specifications: JSON.stringify(item.specifications),
        };

        console.log("新条目：", newItem);
        arrvs.push(newItem);
      } else {
        console.error("Unexpected data structure:", item);
      }
    });
    let idv = []

    tableDatas.value.map((itb) => {
      if (itb?.id) {
        idv.push(itb.id)
      }
    })
    if (idv?.length > 0) {
      await activityGoodsDelete({ id: idv.join(',') })
    }
    arrvs.map(itc => {
      if (itc.id) {
        delete itc.id
      }
    })
    console.log("修改：", JSON.stringify(arrvs, null, 2));
    await activityGoodsCreate(arrvs)
    activeId.value = form.id
  }
  timeVisiable.value = true
}
const handlerDelete = async ({ type, record }) => {
  if (Array.isArray(record)) {
    let indexArr = record.map((itc) => {
      return itc.index
    })

    if (type == 'main') {
      let goodsArr = form.mainProduct.split(',')
      let minIds = []
      indexArr.map((itc) => {
        if (tableMainData.value[itc]?.id) {
          minIds.push(tableMainData.value[itc].id)
        }
      })
      await activityGoodsDelete({ id: minIds.join(',') })
      let newGoods = goodsArr.filter((itc) => !minIds.includes(itc))
      form.mainProduct = newGoods.join(',')
      tableMainData.value = tableMainData.value.filter((itv) => !indexArr.includes(itv.index))
      // form.goodsIds = ids.join(',')
    } else if (type == 'gift') {
      let goodsArr = form.goodsIds.split(',')
      let goodsIds = []
      indexArr.map((itc) => {
        if (tableGiftsData.value[itc]?.id) {
          goodsIds.push(tableGiftsData.value[itc].id)
        }
      })
      await activityGoodsDelete({ id: goodsIds.join(',') })
      let newGoods = goodsArr.filter((itc) => !goodsIds.includes(itc))
      form.goodsIds = newGoods.join(',')

      tableGiftsData.value = tableGiftsData.value.filter((itv) => !indexArr.includes(itv.index))
    } else if (type == 'tableData') {
      let goodsArr = form.goodsIds.split(',')
      let goodsIds = []
      indexArr.map((itc) => {
        if (tableData.value[itc]?.id) {
          goodsIds.push(tableData.value[itc].id)
        }
      })
      await activityGoodsDelete({ id: goodsIds.join(',') })
      let newGoods = goodsArr.filter((itc) => !goodsIds.includes(itc))
      form.goodsIds = newGoods.join(',')
      tableData.value = tableData.value.filter((itv) => !indexArr.includes(itv.index))
    }
  } else {
    if (type == 'main') {
      debugger
      let goodsArr = form.mainProduct.split(',')
      if (tableMainData.value[record.$index]?.id) {
        await activityGoodsDelete({ id: tableMainData.value[record.$index]?.id })
        let newGoods = goodsArr.filter((itc) => itc != tableMainData.value[record.$index]?.id)
        form.goodsIds = newGoods.join(',')
      }
      tableMainData.value.splice(record.$index, 1)
    } else if (type == 'gift') {
      let goodsArr = form.goodsIds.split(',')
      if (tableGiftsData.value[record.$index]?.id) {
        await activityGoodsDelete({ id: tableGiftsData.value[record.$index]?.id })
        let newGoods = goodsArr.filter((itc) => itc != tableGiftsData.value[record.$index]?.id)
        form.goodsIds = newGoods.join(',')
      }

      tableGiftsData.value.splice(record.$index, 1)
    } else if (type == 'tableData') {
      let goodsArr = form.goodsIds.split(',')
      if (tableData.value[record.$index]?.id) {
        await activityGoodsDelete({ id: tableData.value[record.$index]?.id })
        let newGoods = goodsArr.filter((itc) => itc != tableData.value[record.$index]?.id)
        form.goodsIds = newGoods.join(',')
      }

      tableData.value.splice(record.$index, 1)
    }
  }
}
// 初始化数据
const initData = (data) => {
  formDetail.value = data
  // 商品数据
  if (data.promotion == 0) {
    let newData = data?.goods ? data?.goods.filter((itc) => !itc.productId) : []
    tableData.value = newData.map((itv, index) => {
      return {
        ...itv,
        specifications: itv.specifications ? JSON.parse(itv.specifications) : [],
        index
      }
    })
  } else if (data.promotion == 1) {
    let newData = data?.goods ? data?.goods.filter((itc) => !itc.productId) : []
    tableGiftsData.value = newData.map((itv, index) => {
      return {
        ...itv,
        specifications: itv.specifications ? JSON.parse(itv.specifications) : [],
        index
      }
    })
  }
  let newData = data?.goods ? data?.goods.filter((itc) => itc.productId) : []
  let ids = []
  tableMainData.value = newData.map((itv, index) => {
    ids.push(itv.id)
    return {
      ...itv,
      specifications: itv.specifications ? JSON.parse(itv.specifications) : [],
      index
    }
  })

  // 表单数据
  for (let key in form) {
    if (key == 'promotionValue') {
      if (form.promotion == 1) {
        price.value = data[key].split(',')[0]
        num.value = data[key].split(',')[1]
      }

    }

    form[key] = data[key]
  }
  form.mainProduct = ids.join(',')

}
const reload = () => {
  router.replace(`/shopee/callCenter/add/addEditer?way=detail&id=${activeId.value}`)
}
onMounted(async () => {
  if (wayDisable.value() || wayDisable.value('editer') || wayDisable.value('copay')) {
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

.callcenter-add-detail {
  display: flex;
  width: 1264px;
  min-height: calc((100vh - 75px) - 72px);
  margin: 0 auto;
  flex-direction: column;

  :deep(.el-affix) {
    position: relative;
    left: 33px;
  }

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

  .add-detail-main {
    position: relative;
    width: 1264px;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

    .content-readonly {
      font-size: 14px;
      color: rgb(136 136 136);

      :deep(.el-col) {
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
    }

    .detail-header {
      margin-bottom: 24px;
      font-size: 18px;
      font-weight: 500;
      line-height: 20px;
      color: #333;

      >.title {
        display: flex;
        justify-content: space-between;
        align-items: center;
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
      .status {
        height: 18px;
        padding: 0 4px;
        margin-left: 8px;
        font-size: 12px;
        font-weight: 500;
        line-height: 18px;
        color: rgb(238 77 45);
        background-color: rgb(255 241 240);
        border-right: 0;
        border-color: transparent;
        border-image: initial;
        border-style: none;
        border-width: 1px 0 1px 1px;
        border-radius: 2px;
        box-sizing: border-box;
      }

      .content {
        display: flex;

        .content-item {
          flex: 1;
          position: relative;

          .mask {
            position: absolute;
            inset: 0;
            z-index: 999;
            background-color: rgb(255 255 245 / 50%);
          }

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
              border-radius: 4px;
              align-items: center;

              .img {
                width: 40px;
                height: 40px;
                margin: 8px 16px 8px 8px;
                fill: #ee4d2d;

                img {
                  width: 100%;
                  height: 100%;
                }
              }

              .dui {
                position: absolute;
                top: 0;
                right: 0;
                width: 28px;
                height: 28px;
                background-color: rgb(0 0 0 / 50%);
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

          .active-check {
            border: none;
            box-shadow: 0 0 17px 0 #e2e2e2;

            .dui {
              background-color: #ee4d2d !important;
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
}
</style>
