<template>
  <div class="wrap">
    <div class="title">
      <span class="tit" @click="back">广告列表</span>
      <span class="span">></span>
      <span>创建广告活动</span>
    </div>
    <div class="content">
      <div class="header">创建广告活动</div>
      <div class="content-box">
        <div class="content-box-header">设置</div>
        <div class="content-box-footer">
          <div class="box">
            <div class="div">
              <span>广告活动名称</span>
              <el-input v-model="adsActivityName" class="input" size="large" placeholder="示例: 618狂欢节" />
            </div>
            <div class="date-box">
              <div class="div">
                开始
                <el-date-picker
v-model="startDate" @change="handlerTime('start')" type="datetime" placeholder="选择日期"
                  :disabled-date="disabledDate" size="large" class="input" value-format="YYYY-MM-DD HH:mm:ss" />
              </div>
              <div class="div">
                结束
                <el-date-picker
v-model="endDate" @change="handlerTime('end')" type="datetime" placeholder="选择日期"
                  :disabled-date="disabledDate" size="large" class="input" value-format="YYYY-MM-DD HH:mm:ss" />
              </div>
            </div>
            <div class="div">
              <span>每日预算</span>
              <el-input
v-model="budget" class="input" :formatter="(value) => `$ ${value.replace(/\D/g, '')}`.replace(/\B(?=(\d{3})+(?!\d))/g, '')
        " :parser="(value) => value.replace(/\$\s?|(,*)/g, '')" placeholder="请输入每日预算" size="large" />
            </div>
            <div class="div">
              <span>定位</span>
              <el-radio-group v-model="radio1">
                <el-radio label="1" size="large">
                  自动投放<br />
                  亚马逊会根据您的商品信息将您的广告定向到所有相关的买家搜索。
                </el-radio>
              </el-radio-group>
            </div>
          </div>
          <div class="box">
            <div class="div">
              <p>选择无结束日可确保广告始终处于活跃状态，这样您就不会错过曝光或点击机会。</p>
              <p>预算超过$30.00的大多数广告活动将全天开展。</p>
              <p>使用搜索词报告来查看哪些关键词触发了您的广告。这有助于未来做出明智的广告决策。</p>
              <p>如果您知道哪些关键词能为业务带来最大价值，请使用次策略。</p>
            </div>
          </div>
        </div>
      </div>

      <div class="header">创建广告组</div>
      <div class="content-box">
        <div class="content-box-header">设置</div>
        <div class="content-box-footer">
          <div class="box">
            <div class="div">
              <span>广告组名称</span>
              <el-input v-model="dasGroupName" class="input" size="large" placeholder="示例: 618狂欢节" />
            </div>
          </div>
        </div>
      </div>

      <div class="content-box">
        <div class="content-box-header">商品</div>
        <div class="shop-box-footer">
          <div class="box-div">
            <div class="box-div-search">
              <el-input v-model="shopName" class="input" size="large" placeholder="输入商品名称进行搜索" />
              <div class="sousuo" @click="search">搜索</div>
            </div>
            <div class="box-div-sort">
              <span>按添加日期排序</span>
              <div class="sort" @click="sort">{{ sort_type }}</div>
            </div>
            <div class="box-div-content">
              <el-scrollbar ref="scrollbarRef" height="400px" always @scroll="scroll">
                <div ref="innerRef">
                  <div class="line-box-div" v-for="(item, index) in shopIng" :key="index">
                    <div class="divs">
                      <img class="img" :src="item.spuImgsList?.[0]?.imgUrl" />
                      <div class="cont-div">
                        <div>
                          <p>{{ item.title }}</p>
                          <div>
                            <span class="price">${{ item.price }}</span>
                            <span>库存：{{ item.stock }}</span>
                          </div>
                        </div>
                        <div class="increase" @click="add(item)">添加</div>
                      </div>
                    </div>
                  </div>
                </div>
              </el-scrollbar>
            </div>
          </div>
          <div class="box-div">
            <div class="box-add">已添加{{ added.length }}件商品</div>
            <div class="line-box-div" v-for="(item, index) in added" :key="index">
              <div class="divs">
                <img class="img" :src="item.spuImgsList?.[0]?.imgUrl" />
                <div class="cont-div">
                  <div>
                    <p>{{ item.title }}</p>
                    <div>
                      <span class="price">${{ item.price }}</span>
                      <span>库存：{{ item.stock }}</span>
                    </div>
                  </div>
                  <div class="increase" @click="delAdded(index)">删除</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="content-box">
        <div class="content-box-header">竞价</div>
        <div class="content-box-footer">
          <div class="box">
            <div class="div">
              <el-radio-group v-model="biddingType">
                <el-radio label="0">自动竞价</el-radio>
                <el-radio label="1">
                  <el-space>
                    <span>手动竞价</span>
                    <el-input
v-if="biddingType == 1" v-model="bidding" placeholder="请输入价格" class="input" size="large"
                      @blur="handlerBidding">
                      <template #prefix>
                        <span style="color: #606266">￥</span>
                      </template>
                    </el-input>
                  </el-space>


                </el-radio>
              </el-radio-group>

            </div>
          </div>
        </div>
      </div>

      <div class="content-box">
        <div class="content-box-header">可选: 否定关键词</div>
        <div class="content-box-footer">
          <div class="box">
            <div class="div">
              <span>匹配类型</span>
              <el-select v-model="matchType" placeholder="Select" size="large">
                <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </div>
            <div class="div keyword-div">
              <el-input v-model="keyword" size="large" placeholder="请输入关键词" />
              <div class="fot">
                <div @click="addKeyword">添加关键词</div>
              </div>
            </div>

            <div class="div">
              <span>已添加 {{ tableData.length }} 个关键词</span>
              <div class="table">
                <div class="table-header">
                  <div>关键词</div>
                  <div>匹配类型</div>
                  <div>删除全部</div>
                </div>
                <div class="table-content" v-for="(item, index) in tableData" :key="index">
                  <div>{{ item.keyword }}</div>
                  <div>{{ item.czNamePass }}</div>
                  <div class="del">
                    <div class="del-div" @click="delKeyWord(index)">删除</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="content-box foter-div">
        <div class="div" @click="back">取消</div>
        <div class="div" @click="submit">启动广告活动</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElNotification, ElScrollbar } from 'element-plus'
import { activityPage, createActivity, goodsPage, getSellerId } from '@/api/amazon/index.ts'
import dayjs from 'dayjs'
const router = useRouter()

const adsActivityName = ref() //广告活动名称
const startDate = ref()
const endDate = ref()
const budget = ref()
const radio1 = ref('1')
const biddingType = ref('0')
const dasGroupName = ref()
const shopName = ref()
const bidding = ref('')
const matchType = ref('')
const keyword = ref()
const pageNo = ref(1)
const pageSize = ref(10)
const keywordList = ref([])
const goodsList = ref([])


const disabledDate = (time: Date) => {
  return false;
}
const disabledAdd = computed(() => {
  return record => {
    return added.value.some(itc => itc.id == record.id)
  }
})
const aa = ref(1)

const formatTooltip = (value: number) => {
  return `${value} px`
}

const shopIng = ref([])

const added = ref([]) //已添加

const keywords = ref([]) //关键词
const handlerBidding = () => {
  if (bidding.value) {
    let reg = /^\d+(\.\d{1,2})?$/
    if (!reg.test(bidding.value)) {
      bidding.value = ''

      return ElNotification.error({ title: '请输入正确价格' })
    }
  } else {
    return ElNotification.error({ title: '竞价不能为空' })

  }
}
//添加
const add = (e) => {
  if (disabledAdd.value(e)) {
    return ElMessage({
      type: 'warning',
      message: '商品不能重复添加'
    })
  } else {
    added.value.push(e);
  }
}
const type = ref(0)
const sort_type = ref("降序")
//排序
const sort = async () => {
  const result = await goodsPage({ sellerId: getSellerId() });
  if (type.value == 0) {
    // 降序
    const descendingOrder = result.list.sort((a, b) => new Date(b.createTime) - new Date(a.createTime));
    shopIng.value = descendingOrder;
    type.value = 1
    sort_type.value = "升序"
    console.log("降序")
  } else {
    // 升序
    const ascendingOrder = result.list.sort((a, b) => new Date(a.createTime) - new Date(b.createTime));
    shopIng.value = ascendingOrder;
    type.value = 0
    sort_type.value = "降序"
    console.log("升序")
  }



}

const options = [{ value: 'Option1', label: '否定词组' }]
matchType.value = options[0].value

const tableData = ref([])

const value = ref(0)
//获取库存商品分页
async function init(val) {
  try {
    const result = goodsPage({
      pageNo: 1,
      pageSize: 100,
      title: val || '',
      sellerId: getSellerId()
    })
    const data = await result
    console.log(data)
    shopIng.value = data.list
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  init()
})

//商品搜索
const search = () => {
  init(shopName.value)
}
const handlerTime = (tims) => {
  let end = dayjs(endDate.value).valueOf()
  let start = dayjs(startDate.value).valueOf()

  if (tims == 'start') {
    if (endDate.value && startDate.value) {
      if (start >= end) {
        startDate.value = ''
        return ElMessage({
          type: 'warning',
          message: '开始时间不能大于结束时间'
        })
      }
    }
  } else {
    if (endDate.value && startDate.value) {
      if (end <= start) {
        endDate.value = ''
        return ElMessage({
          type: 'warning',
          message: '结束时间不能小于开始时间'
        })
      }
    }

  }
}
const scroll = async (e) => {
  if (e.scrollTop + e.clientHeight >= e.scrollHeight) {
    // if (state.loading) {
    console.log(11)
    const resule = await activityPage({
      pageNo: pageNo.value + 1,
      pageSize: 5
    })
    shopIng.value = resule.list
    // }
  }
}

const back = () => {
  router.go(-1)
}

//删除已添加商品
const delAdded = (idx) => {
  added.value.splice(idx, 1)
}

//添加关键词
const addKeyword = () => {
  if (!keyword.value) {
    ElNotification.error({ title: '请输入关键词' })
    return
  } else {
    keywordList.value = {
      keyword: keyword.value,
      type: 0,
      czNamePass: '否定词组'
    }
    console.log(keywordList.value)
    tableData.value.push(keywordList.value)
    keyword.value = ''
  }
}

//删除已添加的关键词
const delKeyWord = (idx) => {
  tableData.value.splice(idx, 1)
}

const submit = async () => {
  
  if (!adsActivityName.value) {
    ElNotification.error({ title: '广告活动名称不能为空' })
    return
  }
  if (!startDate.value) {
    ElNotification.error({ title: '广告开始时间不能为空' })
    return
  }
  if (!endDate.value) {
    ElNotification.error({ title: '广告结束时间不能为空' })
    return
  }
  if (!budget.value) {
    ElNotification.error({ title: '预算不能为空' })
    return
  }
  if (!dasGroupName.value) {
    ElNotification.error({ title: '广告组广告活动名称不能为空' })
    return
  }
  if (biddingType.value == '1') {
    handlerBidding()
  }
  if (!added.value.length) {
    ElNotification.error({ title: '请至少添加一条商品' })
    return
  } if (!tableData.value.length) {
    ElNotification.error({ title: '请至少添加一个关键词' })
    return
  }
  added.value.forEach((item, index) => {
    console.log(item, index)
    goodsList.value[index] = {
      goodsTitle: item.title,
      goodsPrice: item.price,
      goodsImg: item.spuImgsList[0].imgUrl,
      goodsStock: item.stock
    }
  })

  const resule = await createActivity({
    dailyBudget: budget.value,
    startTime: startDate.value,
    endTime: endDate.value,
    goodsList: goodsList.value,
    groupName: dasGroupName.value,
    keywordList: tableData.value,
    price: biddingType.value == '0' ? 0 : bidding.value,
    title: adsActivityName.value,
    position: 0,
    keyword: tableData.value[0].keyword,
    sellerId: getSellerId()
  })

  console.log(ElNotification)
  if (resule) {
    ElNotification.success({ title: '创建成功' })
    setTimeout(() => {
      router.go(-1)
    }, 1000)
  }

}
</script>

<style scoped>
.wrap {
  width: 100%;
  height: 100vh;
  padding: 30px;
  overflow-y: scroll;
  background: #fff;
  box-sizing: border-box;
}

.title {
  font-size: 15px;
}

.title .span {
  margin: 0 5px;
}

.title .tit {
  cursor: pointer;
}

.content {
  padding: 20px 30px;
  box-sizing: border-box;
}

.header {
  font-size: 20px;
}

.content-box {
  margin: 30px 120px 40px;
  border: 1px solid #d1d1d1;
  box-sizing: border-box;
}

.content-box-header {
  padding: 30px;
  font-size: 20px;
  border-bottom: 1px solid #d1d1d1;
}

.content-box-footer {
  display: flex;
  padding: 0 100px 40px;
  box-sizing: border-box;
  flex-direction: row;
}

.content-box-footer .box,
.content-box-footer .box-div {
  flex: 1;
}

.content-box-footer .box .date-box {
  display: flex;
}

.content-box-footer .box .date-box .div:last-child {
  margin-left: 50px;
}

.content-box-footer .box .div {
  display: flex;
  flex-direction: column;
  margin-top: 40px;
}

::v-deep .input {
  width: 300px;
  margin-top: 10px;
}

::v-deep .el-radio-group {
  margin-top: 10px;
}

.box .div p {
  padding: 50px;
  border-left: 1px solid #d1d1d1;
  box-sizing: border-box;
}

.shop-box-footer {
  display: flex;
}

.shop-box-footer .box-div {
  flex: 1;
  box-sizing: border-box;
}

.shop-box-footer .box-div:first-child {
  border-right: 1px solid #d1d1d1;
}

.box-div-search {
  display: flex;
  height: 100px;
  border-bottom: 1px solid #d1d1d1;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.box-div-search .input {
  height: 40px;
  margin-top: 0;
}

.box-div-search .sousuo {
  width: 80px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
}

.box-div-sort {
  display: flex;
  padding: 30px;
  align-items: center;
  border-bottom: 1px solid #d1d1d1;
}

.box-div-sort .sort {
  width: 100px;
  height: 40px;
  margin-left: 10px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.line-box-div {
  padding: 30px;
  border-bottom: 1px solid #d1d1d1;
}

.line-box-div .divs {
  display: flex;
  width: 100%;
}

.line-box-div .img {
  width: 150px;
  margin-right: 30px;
}

.cont-div {
  flex: 1;
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: space-between;
}

.cont-div .price {
  margin-right: 20px;
  color: red;
}

.increase {
  width: 120px;
  height: 45px;
  line-height: 45px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
  border-radius: 5px;
}

.box-add {
  padding: 30px;
}

::v-deep .el-select {
  width: 300px;
  margin-top: 30px;
}

.keyword-div .fot {
  display: flex;
  justify-content: flex-end;
}

.keyword-div .fot div {
  padding: 10px 20px;
  margin-top: 10px;
  cursor: pointer;
  background: #f7c24e;
  border-radius: 5px;
}

::v-deep .table {
  margin-top: 30px;
  border: 1px solid #d1d1d1;
}

::v-deep .table .table-content:last-child {
  border-bottom: none;
}

.table-header {
  display: flex;
  background: #f3f3f5;
}

.table-content {
  display: flex;
  flex-direction: row;
  border-bottom: 1px solid #d1d1d1;
}

.table-header div,
.table-content div {
  height: 60;
  line-height: 60px;
  text-align: center;
  flex: 1;
}

.foter-div {
  display: flex;
  margin-top: 0;
  border: none;
  flex-direction: row;
  justify-content: flex-end;
}

.foter-div .div {
  width: 130px;
  height: 40px;
  font-size: 16px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  border-radius: 5px;
}

.foter-div .div:first-child {
  background: #d1d1d1;
}

.foter-div .div:last-child {
  margin-left: 20px;
  background: #f7c24e;
}

.table-content .del {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.table-content .del .del-div {
  width: 120px !important;
  height: 40px;
  line-height: 40px;
  cursor: pointer;
  background: #e0e0e0;
  border-radius: 5px;
  flex: none;
}
</style>
