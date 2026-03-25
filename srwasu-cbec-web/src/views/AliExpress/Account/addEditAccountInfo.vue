<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-21 15:14:02
 * @FilePath: addEditAccountInfo.vue
 * @Description: 添加修改银行账户
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="titleItem">
        <div class="title-cls">添加银行账户</div>
        <el-button type="danger" @click="goBack">返回</el-button>
      </div>
      <el-divider />
      <div class="main-content">
        <el-form
          ref="ruleFormRef"
          :model="ruleForm"
          status-icon
          :rules="rules"
          label-width="120px"
          class="demo-ruleForm"
        >
          <el-form-item label="Swift Code" prop="swiftCode">
            <el-input v-model="ruleForm.swiftCode" maxlength="11"/>
            <div class="SwiftPre"
              >Swift Code须填写11位，请确认您填写的Swift Code均为大写字母。若您填写的Swift
              Code是总行的，请在总行后面 添加三个XXX</div
            >
          </el-form-item>
          <el-form-item label="账户名" prop="accountName">
            <el-input v-model="ruleForm.accountName" maxlength="50" />
            <div class="SwiftPre">请填写账户名。</div>
          </el-form-item>
          <el-form-item label="银行账号" prop="bankAccount">
            <el-input v-model="ruleForm.bankAccount" maxlength="19"/>
          </el-form-item>
          <br />
          <el-form-item>
            <el-button type="danger" @click="submitForm(ruleFormRef)">绑卡</el-button>
          </el-form-item>
        </el-form>
      </div>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
const { query } = useRoute() // 查询参数
import * as AliExpressApi from '@/api/aliExpress/account'
const { push, go } = useRouter()

const goBack = () => {
  go(-1)
}

onMounted(async () => {
  if (query.id) {
    const data = await AliExpressApi.accountGet({ id: query.id })
    ruleForm.swiftCode = data.swiftCode
    ruleForm.accountName = data.accountName
    ruleForm.bankAccount = data.bankAccount
    ruleForm.accountType = data.accountType
  }
})

const ruleFormRef = ref<FormInstance>()
const ruleForm = reactive({
  id: '',
  swiftCode: '',
  accountName: '',
  bankAccount: '',
  accountType: query.type
})

const rules = reactive<FormRules<typeof ruleForm>>({
  swiftCode: [
    {required: true,pattern: '^[A-Z]{11}$', message: 'Swift Code须填写11位，请确认您填写的Swift Code均为大写字母'}
  ],
  accountName: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  bankAccount: [
    { required: true, pattern:'^[0-9]{16,19}$', message: '请输入正确的16-19位银行卡号' }
  ]
})

const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  const valid = await formEl.validate()
  if (!valid) return
  try {
    if (query.id) {
      ruleForm.id = query.id.toString();
      await AliExpressApi.accountUpdate(ruleForm)
      ElNotification({
        title: '成功',
        message: '修改成功',
        type: 'success'
      })
    } else {
      await AliExpressApi.accountCreated(ruleForm)
      ElNotification({
        title: '成功',
        message: '绑卡成功',
        type: 'success'
      })
    }
    push({
      path: '/smtAccountCreated',
      query: { toPageType: 1 }
    })
  } catch {}
}

const resetForm = (formEl: FormInstance | undefined) => {
  if (!formEl) return
  formEl.resetFields()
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
  align-items: flex-end;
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
  width: 180px;
  height: 120px;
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
  width: 160px;
  height: 80px;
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
.SwiftPre {
  font-size: 10px;
  color: #b3b3b3;
}
:deep(.el-input) {
  width: 40%;
}
:deep(.el-form-item__content) {
  display: block;
}
</style>
