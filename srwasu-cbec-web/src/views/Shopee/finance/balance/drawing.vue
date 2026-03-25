<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 16:16:09
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-15 10:03:42
 * @FilePath: drawing.vue
 * @Descripttion: 
-->
<template>
  <div class="finance-balance-drawing">
    <header class="nav-to">
      <el-space :size="16">
        <el-link :underline="false" type="primary" @click="router.go(-1)">
          <el-icon :size="18">
            <Back />
          </el-icon>
        </el-link>
        <span>返回</span>
      </el-space>
    </header>
    <main class="drawing-content">
      <header class="title">提款</header>
      <main class="form-submit">
        <el-form :model="form" label-width="630px" ref="formRef" hide-required-asterisk>
          <el-form-item label="提款至" prop="account" :rules="accountRules">
            <back-card v-model:value="form.account" :data="accountList" />
          </el-form-item>
          <el-form-item label="提款金额" prop="money" :rules="moneyRules">
            <div class="form-items">
              <el-input v-model="form.money" placeholder="INPUT" size="large" style="width: 220px">
                <template #prefix>
                  RM
                  <span class="input-sunf"></span>
                </template>
              </el-input>
            </div>
          </el-form-item>
          <el-form-item label="">
            <div class="form-items">
              <p>
                可提款余额:
                <el-statistic :value="accountData.money" :precision="2">
                  <template #prefix> RM</template>
                </el-statistic>
                <el-link
                  :underline="false"
                  style="font-size: 12px"
                  type="primary"
                  @click="form.money = accountData.money"
                  v-if="Number(form.money) < accountData.money"
                  >提款</el-link
                >
              </p>
              <p>
                每日提款限额
                <el-statistic :value="150000" :precision="2">
                  <template #prefix> RM</template>
                </el-statistic>
              </p>
            </div>
          </el-form-item>

          <el-form-item label="交易手续费">
            <div class="free">
              <span class="through" v-if="freeNum > 0"> RM 0.12 </span>
              <el-statistic :value="form.handlingFees" :precision="2">
                <template #prefix> RM</template>
              </el-statistic>
            </div>
          </el-form-item>
          <el-form-item label="转账金额到银行账户">
            <span class="handling-fees">
              <el-statistic :value="form.money - form.handlingFees" :precision="2">
                <template #prefix> RM</template>
              </el-statistic>
            </span>
          </el-form-item>
        </el-form>
      </main>
      <footer class="submit-btn">
        <p>
          <span>本周剩余免费提款：</span>
          <span class="num">{{ freeNum }}</span>
          <el-tooltip class="box-item" effect="light" placement="top">
            <template #content>
              <div style="max-width: 250px">
                一旦剩余的免费提款次数用完，系统将取决于您选择的银行账户和您提取的金额征收提款费用。本周的免费提款次数将在每周一重置。
              </div>
            </template>
            <el-icon color="rgb(204, 204, 204)">
              <QuestionFilled />
            </el-icon>
          </el-tooltip>
        </p>
        <el-button color="#ee4d2d" size="large" @click="handlerOk">确认</el-button>
      </footer>
    </main>
    <password-pin v-model:visiable="visiable" @submit="handlerMoney" v-if="visiable" />
    <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" />
  </div>
</template>

<script setup lang="ts">
import { accoutInfo, accoutUpdate } from '@/api/shopee/finance/balance'
import backCard from '../components/backCard.vue'
import passwordPin from '../components/passwordPin.vue'
import dialogTips from '../components/dialogTips.vue'
import { bankPage, bankUpdate } from '@/api/shopee/finance/bankAccount'

import { Back, QuestionFilled } from '@element-plus/icons-vue'
const router = useRouter()
const form = reactive({
  account: null,
  money: 0,
  handlingFees: 0
})
interface AccountFace {
  bankCount: string
  bankName: string
  bankNum: string
  createTime?: string
  flag: number
  id?: number
  money: string | number
  sid?: number
}
const formRef = ref()
const timeVisiable = ref(false)
const accountList = ref<AccountFace[]>([])
const accountData = ref({ money: 0 })
const visiable = ref(false)
const freeNum = ref(2)
const moneyRules = [
  {
    trigger: 'change',
    validator: (rule, value, callback) => {
      const reg = /^\+?[1-9]\d*$/
      if (!reg.test(value)) {
        callback(new Error(`请输入正确金额`))
      }
      if (value <= 0 || !value) {
        callback(new Error(`请填写介于0 到 RM11,178.91 之间的有效数字`))
      }
      if (value > accountData.value.money) {
        callback(new Error(`提款金额不能超过最大金额${accountData.value.money}`))
      } else {
        callback()
      }
    }
  }
]
const accountRules = [
  {
    trigger: 'change',
    required: true,
    message: '银行账户不能为空'
  }
]
// computed

const handlerOk = () => {
  if (!formRef.value) return
  formRef.value.validate(async (valid) => {
    return valid ? (visiable.value = true) : false
  })
}
// 提款成功
const handlerMoney = async () => {
  // 修改银行卡金额

  let currentCard: AccountFace = accountList.value.find((itc) => itc.id == form.account)
  currentCard.money = Number(currentCard.money) + Number(form.money) + ''
  // 修改账号金额
  let moneyObj = JSON.parse(JSON.stringify(accountData.value))
  moneyObj.money -= form.money
  await accoutUpdate(moneyObj)
  // 修改银行卡金额
  await bankUpdate(currentCard)
  timeVisiable.value = true
}
const loadData = async () => {
  const res = await bankPage({ pageNo: 1, pageSize: 100 })
  const res2 = await accoutInfo()
  accountList.value = res.list
  form.money = res2.money
  accountData.value = res2
  let accountIndex = accountList.value.findIndex((itc) => itc.flag == 1)
  if (accountIndex != -1) {
    form.account = accountList.value[accountIndex]?.id
  } else {
    form.account = accountList.value[0]?.id
  }
}

onMounted(() => {
  loadData()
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

.finance-balance-drawing {
  margin: 16px 24px;

  .free {
    display: flex;

    .through {
      margin-right: 3px;
      color: #bababa;
      text-decoration: line-through;
    }

    :deep(.el-statistic__content),
    :deep(.el-statistic__prefix) {
      font-size: 14px;
      font-weight: 500;
      line-height: 32px;
    }
  }

  .handling-fees {
    :deep(.el-statistic__content),
    :deep(.el-statistic__prefix) {
      font-size: 14px;
      font-weight: 500;
      line-height: 32px;
      color: #ee4d2d;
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

  .nav-to {
    padding: 8px 0;
    margin: 0;
    font-size: 18px;
    font-weight: 500;
    color: #666;
    text-transform: capitalize;
  }

  .drawing-content {
    padding: 24px;
    background-color: #fff;
    border-radius: 2px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);

    .form-items {
      > p {
        display: flex;
        height: 18px;
        padding-left: 1em;
        font-size: 12px;
        line-height: 18px;
        color: #666;

        :deep(.el-statistic__prefix) {
          margin-right: 2px;
          margin-left: 4px;
        }

        :deep(.el-statistic__content) {
          margin: 0;
          font-size: 12px;
          line-height: 18px;
          color: #666;
        }
      }
    }

    > .title {
      margin-bottom: 24px;
      font-size: 18px;
      font-weight: 500;
    }

    .submit-btn {
      display: flex;
      width: 100%;
      padding-top: 20px;
      border-top: 1px solid #e8e8e8;
      justify-content: space-between;

      > p {
        display: flex;
        font-size: 12px;
        color: #666;
        align-items: center;

        .num {
          margin-right: 4px;
          color: #ee4d2d;
        }
      }
    }
  }
}
</style>
