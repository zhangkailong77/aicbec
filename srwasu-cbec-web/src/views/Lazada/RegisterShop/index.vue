<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-04-26 15:11:00
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: index.vue
 * @Description: new js file
-->

<template>
 <div class="register-shop">
  <div class="content">
    <el-steps :active="active" finish-status="success" align-center>
      <el-step title="Seller information" />
      <el-step title="Shop information" />
      <el-step title="Shipping Channel" />
      <el-step title="Submit" />
    </el-steps>
    <div class="from-item" v-if="active == 0">
      <el-form
        ref="ruleFormRef0"
        :model="ruleForm"
        :rules="rules"
        :size="formSize"
        status-icon
        style="width: 600px"
      >
        <el-form-item label="Seller Type" prop="sellerType">
          <el-radio-group v-model="ruleForm.sellerType">
            <el-radio :label="0">Individual</el-radio>
            <el-radio :label="1">Registered Business</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Full Name" prop="fullName" v-if="ruleForm.sellerType == 0">
          <el-input v-model="ruleForm.fullName" />
        </el-form-item>
        <el-form-item
          label="IC Number/Passport Number"
          prop="icNumber"
          v-if="ruleForm.sellerType == 0"
        >
          <el-input v-model="ruleForm.icNumber" />
        </el-form-item>
        <el-form-item label="Company Name" prop="companyName" v-if="ruleForm.sellerType == 1">
          <el-input v-model="ruleForm.companyName" />
        </el-form-item>
        <el-form-item
          label="Business Registration Number"
          prop="brNumber"
          v-if="ruleForm.sellerType == 1"
        >
          <el-input v-model="ruleForm.brNumber" />
        </el-form-item>
      </el-form>
    </div>

    <div class="from-item" v-if="active == 1">
      <el-form
        ref="ruleFormRef2"
        :model="ruleForm"
        :rules="rules"
        class="demo-ruleForm"
        status-icon
        style="width: 600px"
      >
        <el-form-item label="Shop Name" prop="shopName">
          <el-input v-model="ruleForm.shopName" />
        </el-form-item>
        <!-- <el-form-item label="Pickup Address" prop="address">
          <el-input v-model="ruleForm.address" />
        </el-form-item> -->
        <el-form-item label="Pickup Address" prop="address">
          <!-- <el-input v-model="ruleForm.address" /> -->
          <div style="display: flex; flex-direction: column">
            <el-text v-if="ruleForm.address">姓名：{{ addName.name }} </el-text>
            <el-text v-if="ruleForm.address">发货地址：{{ addName.addr }} </el-text>
            <el-text v-if="ruleForm.address">手机号： {{ addName.phone }} </el-text>
            <el-text v-if="ruleForm.address">邮编： {{ addName.code }} </el-text>
          </div>
          <el-button v-if="!ruleForm.address" @click="dialogVisible = true">Add</el-button>
        </el-form-item>
        <el-form-item label="Email" prop="email">
          <el-input v-model="ruleForm.email" />
        </el-form-item>
        <el-form-item label="Phone Number" prop="phoneNumber">
          <el-input v-model="ruleForm.phoneNumber" />
        </el-form-item>
      </el-form>
    </div>

    <el-dialog v-model="dialogVisible" title="添加地址" width="500" :before-close="handleClose">
      <el-form
        ref="ruleFormRef1"
        style="max-width: 600px"
        :model="ruleForm1"
        :rules="rules1"
        label-width="auto"
        class="demo-ruleForm"
        status-icon
      >
        <el-form-item label="姓名" prop="name">
          <el-input v-model="ruleForm1.name" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="ruleForm1.phone" />
        </el-form-item>
        <el-form-item label="发货地址" prop="addr">
          <el-input v-model="ruleForm1.addr" />
        </el-form-item>
        <el-form-item label="邮编" prop="code">
          <el-input v-model="ruleForm1.code" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="danger" @click="submitForm1(ruleFormRef1)"> 添加 </el-button>
          <el-button @click="resetForm1(ruleFormRef1)">取消</el-button>
        </div>
      </template>
    </el-dialog>

    <div class="from-item" v-if="active == 2">
      <div class="content2">
        <h1>Shipping Channel</h1>
        <span>Enabie your deairsd chipping channel beiow</span>
        <el-divider />
        <div class="d1">
          <h1>Standard Delivery</h1>
          <el-button>Collapse</el-button>
        </div>
        <div class="d2">
          <h1>Standard Deilvery [COD enabied]</h1>
          <el-switch v-model="value[0]" size="large" />
        </div>

        <div class="d1">
          <h1>Bulky & Heavy Delivery</h1>
          <el-button>Collapse</el-button>
        </div>
        <div class="d2">
          <h1>Bulky & Heavy Delivery</h1>
          <el-switch v-model="value[1]" size="large" />
        </div>

        <div class="d1">
          <h1>Doorstep Delivery</h1>
          <el-button>Collapse</el-button>
        </div>
        <div class="d2">
          <h1>Doorstep Delivery</h1>
          <el-switch v-model="value[2]" size="large" />
        </div>

        <div class="d1">
          <h1>Self Collection</h1>
          <el-button>Collapse</el-button>
        </div>
        <div class="d2">
          <h1>Self Collection Point (SPX Express)</h1>
          <el-switch v-model="value[3]" size="large" />
        </div>
      </div>
    </div>

    <div class="from-item" v-if="active == 3">
      <el-result
        icon="success"
        title="Submitted Successfully"
        sub-title="Now you can proceed to add your first product!"
      >
        <template #extra>
          <el-button type="danger" @click="goto">Go to Add Product</el-button>
        </template>
      </el-result>
    </div>
    <el-divider />

    <div class="buttonList" v-if="active != 3">
      <div><el-button @click="back">Back</el-button></div>
      <div v-if="active < 2">
        <el-button>Save</el-button>
        <el-button v-if="active == 0" type="danger" @click="next(ruleFormRef0)">Next</el-button>
        <el-button v-if="active == 1" type="danger" @click="next(ruleFormRef2)">Next</el-button>
      </div>
      <div v-if="active == 2"><el-button type="danger" @click="submitForm">Submit</el-button></div>
    </div>
  </div>
 </div>
</template>

<script lang="ts" setup>
import { reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { sellerInfoCreate } from '@/api/lazada/login/index'
const { push, replace } = useRouter()
const message = useMessage()

const active = ref(0)

const value = ref([false, false, false, false])
// const value1 = ref(false)
// const value2 = ref(false)
// const value3 = ref(false)
// const value4 = ref(false)

interface RuleForm {
  brNumber: string
  fullName: string
  icNumber: string
  companyName: string
  sellerType: number
  name: string
  shopName: string
  address: string
  email: string
  phoneNumber: string
}
const formSize1 = ref('default')
const dialogVisible = ref(false)
const formSize = ref('large')
const ruleFormRef0 = ref<FormInstance>()
const ruleForm = reactive<RuleForm>({
  brNumber: '',
  fullName: '',
  icNumber: '',
  companyName: '',
  sellerType: 0,
  name: '',
  shopName: '',
  address: '',
  email: '',
  phoneNumber: ''
})

const ruleFormRef2 = ref<FormInstance>()
interface RuleForm1 {
  name: string
  phone: string
  addr: string
  code: string
}
const ruleFormRef1 = ref<FormInstance>()
const ruleForm1 = reactive<RuleForm1>({
  name: '',
  phone: '',
  addr: '',
  code: ''
})
const addName: any = ref()

const rules1 = reactive<FormRules<RuleForm1>>({
  name: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  phone: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  addr: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  code: [{ required: true, message: 'Please input value', trigger: 'blur' }]
})

const submitForm1 = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  let valid = await formEl.validate()
  if (valid) {
    addName.value = Object.assign({}, ruleForm1)
    ruleForm.address = JSON.stringify(ruleForm1)
    dialogVisible.value = false
    resetForm1(formEl)
  }
}

const resetForm1 = (formEl: FormInstance | undefined) => {
  if (!formEl) return
  formEl.resetFields()
  dialogVisible.value = false
}

const handleClose = (done: () => void) => {
  done()
}

const rules = reactive<FormRules<RuleForm>>({
  fullName: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  icNumber: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  companyName: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  brNumber: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  shopName: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  address: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  email: [
    { required: true, type: 'email', message: '请输入正确的邮箱地址', trigger: ['blur', 'change'] }
  ],
  phoneNumber: [
    { required: true, message: 'Please input value', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ]
})

const submitForm = async () => {
  console.log(ruleForm)
  let d = {
    sellerType: ruleForm.sellerType, // 卖家类型0:个人 1：企业
    fullName: ruleForm.fullName, // 全名
    cardNumber: ruleForm.icNumber, // 身份证号
    companyName: ruleForm.companyName, // 公司名称
    registration: ruleForm.brNumber, // 企业注册号
    shopName: ruleForm.shopName, // 店铺名称
    pickupAddress: ruleForm.address, // 收货地址
    email: ruleForm.email, // 电子邮箱
    shippingChannel: JSON.stringify(value.value), // 运输渠道
    phoneNumber: ruleForm.phoneNumber
  }
  let valid = await sellerInfoCreate(d)
  if (!valid) {
    message.warning('submit error')
  } else {
    message.success('submit success')
    active.value++
  }
  console.log(valid)
  // active.value++
}

// const resetForm = (formEl: FormInstance | undefined) => {
//   if (!formEl) return
//   formEl.resetFields()
// }

const next = async (formEl: FormInstance | undefined) => {
  console.log(ruleForm)
  let valid = await formEl.validate()
  if (valid) {
    if (active.value++ > 2) active.value = 0
  }
}

const back = () => {
  if (active.value-- < 1) active.value = 0
}

const goto = () => {
  replace('/lazada')
}
</script>

<style lang="scss" scoped>
.register-shop{
  display: flex;
  width: 1040px;
  padding: 40px 0;
  margin: auto;
  margin-top: 1%;
  background-color: #fff;
  flex-direction: column;
  align-items: center;
  border-radius: 20px;
}

.content {
 flex: 1;
 
}

:deep(.el-steps) {
  width: 100%;
}

.from-item {
  margin-top: 50px;
}

.buttonList {
  display: flex;
  width: 100%;
  justify-content: space-around;
}

.content2 {
  width: 640px;
  text-align: left;

  .d1 {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .d2 {
    display: flex;
    padding: 10px 30px;
    border: 1px solid #bebcbc;
    justify-content: space-between;
    align-items: center;
  }
}
</style>
