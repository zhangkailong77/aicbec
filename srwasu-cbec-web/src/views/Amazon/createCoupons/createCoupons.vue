<template>
  <div class="wrap">
    <div class="title">
      <span class="tit" @click="back">广告列表</span>
      <span class="span">></span>
      <span>创建优惠券活动</span>
    </div>
    <div class="content">
      <div class="title">创建优惠券</div>
      <div class="content-header">
        <div></div>
        <div class="step-div">
          <el-steps :active="active" align-center finish-status="success">
            <el-step title="添加商品" />
            <el-step title="折扣类型" />
            <el-step title="折扣时段" />
            <el-step title="折扣详情" />
          </el-steps>
        </div>
        <div class="xiayibu" v-if="active == 0" @click="nextTick0">下一步</div>
        <div class="xiayibu" v-if="active == 1" @click="nextTick1">下一步</div>
        <div class="xiayibu" v-if="active == 2" @click="nextTick2">下一步</div>
        <div class="xiayibu" v-if="active == 3" @click="nextTick3">创建优惠券</div>
      </div>
      <div class="content-box">
        <div class="contant-box-info" v-if="active == 0">
          <div class="header">
            <p>产品</p>
            <p>搜索添加商品，为商品创建优惠券</p>
          </div>
          <div class="search-div">
            <el-input v-model="tradeName" class="input" size="large" placeholder="输入商品名称进行搜索" />
            <div class="sousuo" @click="search">搜索</div>
          </div>
          <div class="contant-box-info-box">
            <div class="contant-box-info-list">
              <div class="content-box-line" v-for="(item, index) in tableData" :key="index">
                <img class="img" :src="item.spuImgsList?.[0]?.imgUrl" />
                <div class="right-div">
                  <div>
                    <p>{{ item.title }}</p>
                    <div class="div">
                      <span class="div-price">${{ item.price }}</span>
                      <span>库存：{{ item.stock }}</span>
                    </div>
                  </div>
                  <div class="btn" @click="addCoupon(item)">为商品添加优惠券</div>
                </div>
              </div>
            </div>
            <div class="contant-box-info-right" v-if="list.length">
              <div class="contant-box-title">已添加{{ list.length }}件商品</div>
              <div class="contant-box-div">
                <div class="content-box-line" v-for="(item, index) in list" :key="index">
                  <img class="img" :src="item.spuImgsList?.[0]?.imgUrl" />
                  <div class="right-div">
                    <div>
                      <p>{{ item.title }}</p>
                      <div class="div">
                        <span class="div-price">${{ item.price }}</span>
                        <span>库存：{{ item.stock }}</span>
                      </div>
                    </div>
                    <div class="del-btn" @click="delList(index)">删除</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="contant-box-info" v-if="active == 1">
          <div class="contant-box-discount">
            <div class="div">
              <p class="tit">优惠券名称</p>
              <el-input v-model="couponName" class="input" placeholder="请设置优惠券名称" />
            </div>
            <div class="div">
              <p class="tit">设置折扣</p>
              <p>可设置现金折扣或者百分比折扣,现金折扣可直接抵扣,百分比折扣按商品原价打折</p>
              <el-radio-group v-model="setDiscounts" class="ml-4">
                <el-radio label="1" size="large">现金折扣</el-radio>
                <el-radio label="0" size="large">百分比折扣</el-radio>
              </el-radio-group>
              <!-- 百分比折扣输入框 -->
              <template v-if="setDiscounts == '0'">
                <el-input
v-model="percentage" placeholder="请输入百分比折扣" class="input" size="large"
                  :formatter="formatPercentage" :parser="parsePercentage">
                  <template #suffix>
                    <span style="color: #606266;">%</span>
                  </template>
                </el-input>
              </template>
              <!-- 现金折扣输入框 -->

              <template v-else>
                <el-input
v-model="cash" placeholder="请输入现金折扣金额" class="input" size="large" :formatter="(value) => `${value.replace(/\D/g, '')}`.replace(/\B(?=(\d{3})+(?!\d))/g, '')
        " :parser="(value) => value.replace(/\￥\s?|(,*)/g, '')">
                  <template #suffix>
                    <span style="color: #606266;">$</span>
                  </template>
                </el-input>
              </template>
            </div>
          </div>
          <div class="contant-box-discount">
            <div class="div">
              <div class="div">
                <p class="tit">设置预算</p>
                <el-input
v-model="budget" placeholder="请输入预算" class="input" size="large" :formatter="(value) => `${value.replace(/\D/g, '')}`.replace(/\B(?=(\d{3})+(?!\d))/g, '')
        " :parser="(value) => value.replace(/\￥\s?|(,*)/g, '')">

                  <template #suffix>
                    <span style="color: #606266;">$</span>
                  </template>
                </el-input>
                <p>提供的同等折扣金额*兑换次数+兑换费*兑换次数</p>
              </div>
            </div>
            <div class="div">
              <div class="div">
                <p class="tit">选择优惠券条件</p>
                <el-radio-group v-model="couponConditions" class="ml-4">
                  <el-radio label="0" size="large">一个优惠券只能使用一次</el-radio>
                  <el-radio label="1" size="large">一个优惠券可以使用多次</el-radio>
                </el-radio-group>
              </div>
            </div>
          </div>
        </div>
        <div class="contant-box-info" v-if="active == 2">
          <div class="contant-box-discount">
            <!-- <div class="div">
              <p class="tit">设置主要关键词</p>
              <p>设置的关键词买家可见</p>
              <el-input v-model="keyword" class="input" placeholder="请输入关键词" />
            </div> -->
            <div class="div">
              <p class="tit">设置日期</p>
              <p>日期设置可选90天之内</p>
              <div class="date-div">
                <span>开始日期</span>
                <el-date-picker
v-model="startDate" type="date" placeholder="选择日期" :disabled-date="disabledDate"
                  size="large" class="input" format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
              </div>
              <div class="date-div">
                <span>结束日期</span>
                <el-date-picker
v-model="endDate" type="date" placeholder="选择日期" :disabled-date="disabledDate"
                  size="large" class="input" format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
              </div>
            </div>
          </div>
          <div class="contant-box-discount">
            <div class="div">
              <div class="div">
                <p class="tit">选择优惠券领取群体</p>
                <el-radio-group v-model="couponGroup" class="ml-4">
                  <el-radio label="0" size="large">所有卖家</el-radio>
                  <el-radio label="1" size="large">所有买家</el-radio>
                  <el-radio label="2" size="large">学生群体</el-radio>
                  <el-radio label="3" size="large">家庭用户</el-radio>
                </el-radio-group>
              </div>
            </div>
          </div>
        </div>
        <div class="contant-box-info" v-if="active == 3">
          <div class="contant-box-discount">
            <div class="div-box" style="border: none">
              <p class="tit">折扣详情</p>
              <div>
                <div class="divs">
                  <div>折扣类型</div>
                  <div>
                    <span v-if="detail.setDiscounts == '0'">百分比折扣</span>
                    <span v-if="detail.setDiscounts == '1'">现金折扣</span>
                  </div>
                </div>
                <div class="divs">
                  <div>折扣开始时间</div>
                  <div>{{ detail.startDate }}</div>
                </div>
                <div class="divs">
                  <div>折扣结束时间</div>
                  <div>{{ detail.endDate }}</div>
                </div>
                <div class="divs">
                  <div>折扣金额</div>
                  <div>
                    <span v-if="detail.setDiscounts == '0'">%{{ detail.percentage }}</span>
                    <span v-if="detail.setDiscounts == '1'">${{ detail.cash }}</span>
                  </div>
                </div>
                <div class="divs">
                  <div>可领取群体</div>
                  <div>
                    <span v-if="detail.couponGroup == '0'">所有卖家</span>
                    <span v-if="detail.couponGroup == '1'">所有买家</span>
                    <span v-if="detail.couponGroup == '2'">学生群体</span>
                    <span v-if="detail.couponGroup == '3'">家庭用户</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="div-box" style="border: none">
              <p class="tit">商品优惠券</p>
              <div class="div-box-content">
                <div class="line-div" v-for="(item, index) in detail.list" :key="index">
                  <img class="img" :src="item.spuImgsList?.[0]?.imgUrl" />
                  <div>
                    <p>{{ item.title }}</p>
                    <div>
                      <span class="price">${{ item.price }}</span>
                      <span class="inventory">库存：{{ item.stock }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElNotification } from 'element-plus'
import { createCoupons, goodsPage, getSellerId } from '@/api/amazon/index.ts'

const router = useRouter()
const tradeName = ref()

const active = ref(0)

const tableData = ref([])

const list = ref([])

const couponName = ref() //优惠券名称
const setDiscounts = ref('1')
const cash = ref('') //现金折扣
const percentage = ref() //百分比折扣
const budget = ref() //预算
const couponConditions = ref('0') //优惠券条件
const keyword = ref() //关键词
const couponGroup = ref('0') //优惠券全体
const startDate = ref() //折扣时段开始日期
const endDate = ref() //折扣时段结束日期
const detail = ref()
const goodsList = ref([])
const uniqueArray = ref([])
// const percentage = ref(''); // 双向绑定输入的百分比折扣
// const percentage = ref(''); // 双向绑定输入的百分比折扣
const cc = ref()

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
    tableData.value = data.list
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  init()
})

// 格式化百分比折扣
const formatPercentage = (value) => {
  // 使用正则表达式确保输入为百分比格式，并保留两位小数
  let formattedValue = value.replace(/\D/g, ''); // 去除非数字的字符
  if (formattedValue.length >= 3) {
    formattedValue = formattedValue.slice(0, 3); // 限制最多三位数
  }
  formattedValue = `${formattedValue}`;
  return formattedValue;
};

// 解析百分比折扣
const parsePercentage = (value) => {
  // 去除百分号和空格，并将格式化后的值转换为数值
  return value.replace(/\%\s?|(,*)/g, '');
};

const search = () => {
  init(tradeName.value)
}

const back = () => {
  router.go(-1)
}

//添加商品, 为商品添加优惠券
const addCoupon = (e) => {
  uniqueArray.value.push(e)
  list.value = [...new Set(uniqueArray.value)];
}

const delList = (idx) => {
  list.value.splice(idx, 1)
}

const disabledDate = () => {
  return false
}

const nextTick0 = () => {
  if (!list.value.length) {
    ElNotification.error({ title: '请至少选择一个商品' })
    return
  }
  active.value++
}
const nextTick1 = () => {
  if (!couponName.value) {
    ElNotification.error({ title: '优惠券名称不能为空' })
    return
  } else if (setDiscounts.value) {
    if (setDiscounts.value == '1') {
      if (!cash.value) {
        ElNotification.error({ title: '现金折扣不能为空' })
        return
      }
    } else {
      if (!percentage.value) {
        ElNotification.error({ title: '百分比折扣不能为空' })
        return
      }
    }
  }

  if (!budget.value) {
    ElNotification.error({ title: '预算不能为空' })
    return
  }

  active.value++
}
const nextTick2 = () => {
  // if (!keyword.value) {
  //   ElNotification.error({ title: '主要关键词不能为空' })
  //   return
  // } else 
  if (!startDate.value) {
    ElNotification.error({ title: '请选择开始时间' })
    return
  } else if (!endDate.value) {
    ElNotification.error({ title: '请选择结束时间' })
    return
  } else if (startDate.value > endDate.value) {
    ElNotification.error({ title: '开始时间不能大于结束时间' })
    return
  }

  list.value.forEach((item, index) => {
    console.log(item)
    goodsList.value[index] = {
      goodsTitle: item.title,
      goodsPrice: item.price,
      goodsImg: item.spuImgsList[0].imgUrl,
      goodsStock: item.stock
    }
  })
  console.log('@@@', goodsList.value)

  detail.value = {
    list: list.value,
    couponName: couponName.value,
    setDiscounts: setDiscounts.value,
    cash: cash.value,
    percentage: percentage.value ? percentage.value.slice(0, 2) : '',
    budget: budget.value,
    couponConditions: couponConditions.value,
    // keyword: keyword.value,
    startDate: startDate.value,
    endDate: endDate.value,
    couponGroup: couponGroup.value,
    sellerId: getSellerId()
  }

  console.log(cash.value)
  // return
  active.value++
}
const nextTick3 = async () => {
  const result = createCoupons({
    goodsList: goodsList.value,
    name: couponName.value,
    discountType: setDiscounts.value,
    cashDiscount: cash.value, //折扣面额
    percentDiscount: percentage.value ? percentage.value.slice(0, 2) : '', //百分比折扣
    budget: budget.value,
    discountCondition: couponConditions.value,
    // keyword: keyword.value,
    startTime: startDate.value,
    endTime: endDate.value,
    couponGroup: couponGroup.value,
    sellerId: getSellerId()
  })
  if (result) {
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
  padding: 30px 50px;
}

.content .title {
  font-size: 19px;
  font-weight: 500;
}

.content-header {
  display: flex;
  padding: 0 200px;
  flex-direction: row;
  justify-content: space-between;
  margin-top: 30px;
  align-items: center;
}

.step-div {
  width: 60%;
}

.step-div ::v-deep .el-step__icon {
  width: 60px;
  height: 60px;
}

::v-deep .el-step.is-horizontal .el-step__line {
  top: 30px;
}

::v-deep .is-process .el-step__icon {
  color: #fff;
  background: #50aa50 !important;
  border-color: #50aa50 !important;
}

.xiayibu {
  width: 140px;
  height: 50px;
  line-height: 50px;
  text-align: center;
  cursor: pointer;
  background: #f7c24e;
  border-radius: 5px;
}

.contant-box-info {
  padding: 0 200px;
  margin-top: 50px;
}

.header {
  font-size: 18px;
}

.search-div {
  display: flex;
}

.search-div .input {
  width: 500px;
}

.search-div .sousuo {
  width: 80px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
}

.contant-box-info-box {
  display: flex;
  flex-direction: row;
  margin-top: 30px;
}

.contant-box-info-list {
  border: 1px solid #d1d1d1;
}

.contant-box-info-list,
.contant-box-info-right {
  width: 50%;
  height: auto;
  margin-right: 30px;
}

.contant-box-title {
  margin: 10px 0;
  font-size: 20px;
}

.contant-box-div {
  width: 100%;
  border: 1px solid #d1d1d1;
}

.contant-box-info-list .content-box-line:last-child,
.contant-box-div .content-box-line:last-child {
  border-bottom: none;
}

.content-box-line {
  display: flex;
  padding: 30px;
  border-bottom: 1px solid #d1d1d1;
  box-sizing: border-box;
}

.content-box-line .img {
  width: 150px;
  margin-right: 20px;
}

.right-div {
  flex: 1;
}

.right-div {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.right-div .div .div-price {
  margin-right: 20px;
  color: red;
}

.right-div .btn {
  width: 200px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #f7c24e;
  border-radius: 5px;
}

.right-div .del-btn {
  width: 100px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
  border-radius: 5px;
}

.contant-box-discount {
  display: flex;
}

.contant-box-discount .div {
  flex: 1;
}

.contant-box-discount .div .date-div {
  display: flex;
  flex-direction: column;
}

.contant-box-discount .div .date-div span {
  margin: 10px 0;
}

.contant-box-discount .div:first-child {
  margin-right: 100px;
}

.contant-box-info .contant-box-discount:first-child .div {
  padding-bottom: 30px;
  border-bottom: 1px solid #d1d1d1;
}

.contant-box-info .contant-box-discount:last-child {
  margin-top: 40px;
}

.tit {
  font-size: 18px;
  font-weight: 600;
}

.contant-box-discount .div .input {
  width: 300px;
}

.contant-box-discount .div ::v-deep .ml-4 {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
  margin-left: 0;
}

.discountDetails {
  display: flex;
  flex-direction: row;
}

.contant-box-discount .div-box {
  flex: 1;
}

.contant-box-discount .div-box:first-child {
  margin-right: 80px;
}

.contant-box-discount .div-box .divs {
  display: flex;
  margin-bottom: 10px;
  font-size: 18px;
  justify-content: space-between;
}

.div-box-content {
  border: 1px solid #d1d1d1;
}

.line-div {
  padding: 30px;
  border-bottom: 1px solid #d1d1d1;
  box-sizing: border-box;
}

.div-box-content .line-div:last-child {
  border-bottom: none;
}

.div-box-content .line-div {
  display: flex;
  flex-direction: row;
  align-items: center;
}

.div-box-content .line-div img {
  width: 150px;
  margin-right: 10px;
}

.line-div .price {
  margin-right: 15px;
  color: red;
}
</style>
