<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-26 15:44:38
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Account\addAccount.vue
 * @Description: 提现账户
-->
<template>
  <div>
    <el-card class="box-card" v-show="query.toPageType == 1">
      <div class="titleItem">
        <div class="title-cls">提现账户管理</div>
        <el-button type="danger" @click="goBack">返回</el-button>
      </div>
      <el-divider />
      <div class="title-cls">CNY 人民币账户</div>
      <div class="main-content">
        <div class="accountListCs" v-for="(item, index) in data1" :key="index">
          <div>Swift Code: {{ item.swiftCode }}</div>
          <div>账户名：{{ item.accountName }}</div>
          <div>银行账户：{{ item.bankAccount }}</div>
          <div class="mask">
            <Edit class="editElm optElm" @click="addEditFun(1, item.id)" />
            <Delete class="deleteElm optElm" @click="deleteFun(item.id)" />
          </div>
        </div>
        <div class="establish" @click="addEditFun(1, null)">
          <img
            src="data:image/png;base64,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"
            alt=""
          />
          <div class="estabTj">添加账户</div>
        </div>
      </div>
      <div class="title-cls">美元账户</div>
      <div class="main-content">
        <div class="accountListCs" v-for="(item, index) in data2" :key="index">
          <div>Swift Code: {{ item.swiftCode }}</div>
          <div>账户名：{{ item.accountName }}</div>
          <div>银行账户：{{ item.bankAccount }}</div>
          <div class="mask">
            <Edit class="editElm optElm" @click="addEditFun(2, item.id)" />
            <Delete class="deleteElm optElm" @click="deleteFun(item.id)" />
          </div>
        </div>
        <div class="establish" @click="addEditFun(2, null)">
          <img
            src="data:image/png;base64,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"
            alt=""
          />
          <div class="estabTj">添加账户</div>
        </div>
      </div>
    </el-card>
    <el-card class="box-card" v-show="query.toPageType == 2">
      <div class="titleItem">
        <div class="title-cls">提现账户</div>
        <el-button type="danger" @click="goBack">返回</el-button>
      </div>
      <el-divider />
      <div class="main-content">
        <el-radio-group v-model="radio" class="ml-4">
          <el-radio :label="item.id" size="large" v-for="(item, index) in data3" :key="index">
            <div class="accountListCs">
              <div>Swift Code: {{ item.swiftCode }}</div>
              <div>账户名：{{ item.accountName }}</div>
              <div>银行账户：{{ item.bankAccount }}</div>
            </div>
          </el-radio>
        </el-radio-group>
      </div>
      <div>输入提现金额</div>

      <div class="inputMany">
        <div class="title">输入提现金额</div>
        <span>￥&nbsp;&nbsp;</span>
        <el-input-number
          v-model="amount"
          :min="1"
          :controls="false"
          style="width: 200px; margin-right: 20px"
        />
        <el-button type="danger" @click="cashFun">提现</el-button>
      </div>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { Delete, Edit } from '@element-plus/icons-vue'
import * as AliExpressApi from '@/api/aliExpress/account'
const { push, go } = useRouter()
const { query } = useRoute() // 查询参数

const amount = ref()
const radio = ref()
const data1: any = ref([]) // 人民币账户
const data2: any = ref([]) // 美元账户
const data3: any = ref([]) // 美元账户

const goBack = () => {
  go(-1)
}

/** 查询账户信息 */
const getAccount = async () => {
  data1.value = await AliExpressApi.getAccountList(1)
  data2.value = await AliExpressApi.getAccountList(2)
}

const accountDelete = async (id) => {
  await AliExpressApi.accountDelete(id)

  getAccount()
}

/** 初始化 **/
onMounted(async () => {
  if (query.toPageType == 2) {
    data3.value = await AliExpressApi.getAccountList(query.type)
  } else {
    await getAccount()
  }
})

const cashFun = async () => {
  console.log(radio.value, amount.value)
  if (!radio.value) {
    ElMessage({
      message: '请选择银行卡，如未绑卡请绑卡后再进行提现',
      type: 'warning'
    })
    return
  }
  if (!amount.value) {
    ElMessage({
      message: '请输入提现金额',
      type: 'warning'
    })
    return
  }
  await AliExpressApi.accountWithdraw(radio.value, amount.value)
  ElNotification({
    title: '成功',
    message: '提现成功',
    type: 'success'
  })

  push({
    path: '/smtAccountMoney/accountSail'
  })
}

const addEditFun = (type, id) => {
  push({
    path: '/smtAccountCreatedUpd/addEditAccountInfo',
    query: { type: type, id: id }
  })
}

const deleteFun = (id) => {
  ElMessageBox.confirm('是否删除改银行卡?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      accountDelete(id)
      ElMessage({
        type: 'success',
        message: '删除成功'
      })
    })
    .catch(() => {})
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
.main-content {
  // padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;
  display: flex;
  align-items: flex-end;
  flex-wrap: wrap;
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
  margin-bottom: 20px;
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
.establish {
  width: 260px;
  height: 130px;
  position: relative;
  margin-top: 15px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.establish img {
  width: 100%;
  height: 100%;
}
.estabTj {
  text-align: center;
  display: flex;
  position: absolute;
  bottom: 20px;
}
.accountListCs {
  width: 220px;
  height: 90px;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  font-size: 11px;
  margin-right: 20px;
  justify-content: space-around;
  position: relative;
}

.mask:hover {
  opacity: 1;
}

.mask {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.4);
  color: #fff;
  opacity: 0;
  display: -ms-flexbox;
  display: flex;
  -ms-flex-align: center;
  align-items: center;
  -ms-flex-pack: distribute;
  justify-content: space-around;
  font-size: 13px;
  transition: transform 0.5s ease;
  cursor: pointer;
}

.editElm {
  width: 30px;
  height: 30px;
}
.deleteElm {
  width: 30px;
  height: 30px;
}
.optElm:hover {
  color: #0b75a7;
}
.el-radio.el-radio--large {
  height: 140px;
}
.inputMany {
  margin-top: 30px;
}
.title {
  font-size: 12px;
  margin-bottom: 10px;
}
</style>
