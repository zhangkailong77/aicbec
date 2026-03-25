<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-03-21 17:47:04
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Account\addAccount.vue
 * @Description: 账户管理
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="titleItem">
        <div class="title-cls">速卖通账户</div>
        <el-button type="danger" @click="handleCreated">账户管理</el-button>
      </div>
      <el-divider />
      <div class="title-cls">CNY 人民币账户</div>
      <div class="main-content">
        <div class="redioItem">
          <div class="text1">总额</div>
          <div class="text2">最高：{{ total1 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">可用</div>
          <div class="text2">最高：{{ usable1 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">冻结</div>
          <div class="text3">CNY {{ freeze1 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">提现账户</div>
          <div class="text4">{{ count1 }}个银行账户</div>
        </div>
      </div>
      <el-button type="danger" class="btnItem" @click="cashFun(1)">提现</el-button>
      <el-divider />
      <div class="title-cls">美元账户</div>
      <div class="main-content">
        <div class="redioItem">
          <div class="text1">总额</div>
          <div class="text2">最高：{{ total2 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">可用</div>
          <div class="text2">最高：{{ usable2 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">冻结</div>
          <div class="text3">USD {{ freeze2 }}</div>
        </div>
        <div class="redioItem">
          <div class="text1">提现账户</div>
          <div class="text4">{{ count2 }}个银行账户</div>
        </div>
      </div>
      <el-button type="danger" class="btnItem" @click="cashFun(2)">提现</el-button>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/account'

const { push } = useRouter()

const total1 = ref(0) // 总额
const freeze1 = ref(0) // 冻结额度
const usable1 = ref(0) // 可用额度
// const type1 = ref(0); // 账户类型
const count1 = ref(0) //提现账户个数

const total2 = ref(0) // 总额
const freeze2 = ref(0) // 冻结额度
const usable2 = ref(0) // 可用额度
// const type2 = ref(0); // 账户类型
const count2 = ref(0) //提现账户个数

/** 查询账户信息 */
const getAccount = async () => {
  const data = await AliExpressApi.getAccount()
  console.log(data)
  total1.value = data[0].total
  freeze1.value = data[0].freeze
  usable1.value = data[0].usable
  count1.value = data[0].count

  total2.value = data[1].total
  freeze2.value = data[1].freeze
  usable2.value = data[1].usable
  count2.value = data[1].count
}

/** 初始化 **/
onMounted(async () => {
  await getAccount()
})

const handleCreated = () => {
  push({
    path: '/smtAccountCreated',
    query: { toPageType: 1 }
  })
}

const cashFun = (type) => {
  push({
    path: '/smtAccountCreated',
    query: { toPageType: 2, type: type }
  })
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
.main-content {
  padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;
  display: flex;
  .main-content-line {
    margin-bottom: 20px;
    font-weight: 700;
    font-size: 14px;
    display: flex;
    > div:nth-child(1) {
      width: 120px;
      text-align: right;
      min-width: 96px;
    }
  }
}
.title-cls {
  color: #000;
  font-weight: bold;
  padding: 20px 10px;
}
.main-content2 {
  display: flex;
  align-items: center;
  justify-content: center;
}
.text-box {
  margin-left: 15px;
  font-size: 22px;
  font-weight: 700;
  color: #333;
}
.do-cls {
  color: #4297b2;
  font-size: 28px;
}
.titleItem {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.redioItem {
  width: 30%;
}
.text1 {
  font-size: 20px;
  color: #000;
  font-weight: 700;
}
.text2 {
  color: #f90;
  font-size: 20px;
  font-weight: 700;
}
.text3 {
  color: #bfbfbf;
  font-size: 20px;
  font-weight: 700;
}
.text4 {
  color: #06c;
  font-size: 20px;
  font-weight: 700;
}
.btnItem {
  margin-left: 15px;
}
</style>
