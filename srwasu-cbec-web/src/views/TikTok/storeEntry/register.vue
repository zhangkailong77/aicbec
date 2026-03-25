<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-17 16:51:06
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-07 14:26:25
 * @FilePath: register.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-17 16:51:06
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 11:05:31
 * @FilePath: register.vue
 * @Descripttion: 
-->
<template>
  <div class="storeEntry-register-box">
    <el-form
      label-position="top"
      label-width="auto"
      hide-required-asterisk
      :model="form"
      :rules="rules"
      ref="formRef"
    >
      <div class="storeEntry-register-content">
        <header class="storeEntry-register-header">
          <span>Upload Documents</span>
        </header>

        <section class="section-item section-card">
          <div class="imgs">
            <img width="100" height="100" :src="preferenceImg" />
          </div>
          <div class="right">
            <p class="title">Your shop preference</p>
            <p class="desc">Let's get started to create your shop.</p>
          </div>
        </section>
        <section class="section-card select-item">
          <el-form-item label="Business type">
            <el-radio-group v-model="formData.sellerType" fill="#009995">
              <div class="radio-box">
                <section
                  class="radio-item"
                  :class="{ radioActive: formData.sellerType == item.value }"
                  v-for="item in businessTypeList"
                  :key="item.value"
                  @click="handlerClick(item)"
                >
                  <header class="title">
                    <span class="text">{{ item.title }}</span>
                    <el-radio :label="item.value" size="large">&nbsp;</el-radio>
                  </header>
                  <p class="desc">
                    {{ item.desc }}
                  </p>
                </section>
              </div>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="Shop name" prop="shopName">
            <section class="form-item-item">
              <p class="desc"
                >You can just draft a name now and change it later! Please don't use 'Flagship' or
                'Official' as part of the shop name. Please don't use only numbers or special
                characters or any foreign characters other than English characters.</p
              >
              <el-input
                v-model="formData.shopName"
                placeholder="Plsase enter ashop name"
                size="large"
                show-word-limit
                maxlength="120"
              />
            </section>
          </el-form-item>
          <el-form-item
            label="Select product category you sell"
            v-if="formData.sellerType == 0"
            prop="account"
          >
            <section class="form-item-item">
              <p class="desc"
                >Please select the product category you plan to sell. The category information
                filled in here will not affect product uploading.</p
              >
              <el-cascader
                style="width: 100%"
                v-model="form.account"
                size="large"
                placeholder="Select a product category"
                :options="optionsList"
              />
            </section>
          </el-form-item>
        </section>

        <section class="section-item section-card">
          <div class="imgs">
            <img width="100" height="100" :src="shopOwner" />
          </div>
          <div class="right" v-if="formData.sellerType == 0">
            <p class="title">Who’s the primary shop owner?</p>
            <p class="desc"
              >For compliance purposes, we may verify the primary shop owner. This information won't
              ever be shared outside of our secure service.</p
            >
          </div>
          <div class="right" v-else>
            <p class="title">Tell us a bit about your company</p>
            <p class="desc"
              >For compliance purposes, we may verify your company information. This information
              will never be displayed publicly on TikTok Shop.</p
            >
          </div>
        </section>
        <section class="section-card select-item" v-if="formData.sellerType == 0">
          <el-form-item label="Type of Identification" prop="cardUrl">
            <div class="identification">
              <el-radio-group v-model="form.Identification" fill="#009995">
                <el-radio label="0" value="0" size="large">Identity card</el-radio>
              </el-radio-group>
              <p class="desc"
                >1. The uploaded file must be a color scan, smaller than 10 MB, and in JPG or PNG
                format.</p
              >
              <p class="desc"
                >2. Make sure that the file you upload is clear and shows all relevant information,
                including your signature, and the characters on the document are not deformed or
                flared. <span class="view-saple" @click="handlerOpen">View Sample</span></p
              >
            </div>
            <div class="upload-imgs">
              <upload-view v-model:value="form.fileList[0]" />
              <upload-view v-model:value="form.fileList[1]" />
            </div>
          </el-form-item>
          <el-form-item label="" v-if="form.fileList[0].length > 0 || form.fileList[1].length > 0">
            <section class="form-item-item alert-box">
              <el-alert
                type="info"
                title="Please make sure the information you enter below is exactly the same as the information on the identification document you upload."
                show-icon
              />
            </section>
          </el-form-item>
          <el-form-item label="Identity card number (numbers or letters only)" prop="cardNumber">
            <section class="form-item-item">
              <el-input
                v-model="formData.cardNumber"
                placeholder="Enter the identity card number"
                size="large"
                show-word-limit
                maxlength="100"
              />
            </section>
          </el-form-item>
          <el-form-item label="Business Owner Name" prop="businessOwnerName">
            <section class="form-item-item">
              <p class="desc"
                >You will need to provide a valid payment account later in order to get paid. The
                name you enter here needs to be the same as the name on your payment account.</p
              >
              <el-input
                v-model="formData.businessOwnerName"
                placeholder="Enter the business owner's name"
                size="large"
              />
            </section>
          </el-form-item>
          <el-form-item label="Owner's Date of Birth" prop="birth">
            <section class="form-item-item">
              <el-row>
                <el-space>
                  <el-col :span="8" v-for="(itc, index) in birth" :key="index">
                    <el-select
                      v-model="birth[index]"
                      :placeholder="index == 0 ? 'Month' : index == 1 ? 'Day' : 'Year'"
                      size="large"
                      style="width: 240px"
                    >
                      <el-option
                        v-for="item in datelist[index]"
                        :key="item.value"
                        :label="item.label"
                        :value="item.value"
                      />
                    </el-select>
                  </el-col>
                </el-space>
              </el-row>
            </section>
          </el-form-item>
          <el-form-item label="Residential address" prop="address">
            <section class="form-item-item">
              <p class="desc"
                >Please provide the residential address shown on your identity card.</p
              >
              <el-input
                style="width: 100%"
                v-model="formData.address"
                placeholder="Enter the detailed residential address"
                size="large"
                show-word-limit
                maxlength="200"
              />
            </section>
          </el-form-item>
        </section>
        <section class="section-card select-item" v-else>
          <el-form-item label="Upload company registration document" prop="licenseUrl">
            <div>
              <div class="identification">
                <p class="desc"
                  >1. Please upload your company's Certificate of Incorporation/Trading License.</p
                >
                <p class="desc"
                  >2. Please ensure that the characters on the documentation are not deformed or
                  flared.</p
                >
                <p class="desc"
                  >3. The uploaded file must be less than 10 MB and in JPG, PNG, JPEG or PDF format.
                  <span class="view-saple" @click="handlerOpen">View Sample</span></p
                >
              </div>
              <div class="upload-imgs">
                <upload-view v-model:value="form.fileData" :limit="3">
                  <el-space direction="vertical" alignment="normal">
                    <el-icon><Plus /></el-icon>
                    <span>{{ form.fileData.length }}/3</span>
                  </el-space>
                </upload-view>
              </div>
            </div>
          </el-form-item>
          <el-form-item label="" v-if="form.fileList[0].length > 0 || form.fileList[1].length > 0">
            <section class="form-item-item alert-box">
              <el-alert
                type="info"
                title="Please make sure the information you enter below is exactly the same as the information on the business registration document you upload, including spaces, spelling, and uppercase or lowercase letters."
                show-icon
              />
            </section>
          </el-form-item>
          <el-form-item label="Company name" prop="companyName">
            <p class="desc"
              >You will need to provide a valid payment account later in order to get paid, the name
              you enter here needs to be the same as the name on your payment account.</p
            >
            <section class="form-item-item">
              <el-input
                v-model="formData.companyName"
                placeholder="Enter the company name"
                size="large"
                show-word-limit
                maxlength="100"
              />
            </section>
          </el-form-item>
          <el-form-item label="Company registration number" prop="cardNumber">
            <section class="form-item-item">
              <el-input
                v-model="formData.cardNumber"
                placeholder="Enter the company registration number"
                size="large"
                show-word-limit
                maxlength="100"
              />
            </section>
          </el-form-item>
        </section>
        <section class="select-item section-card footer-item">
          <div class="right right-footer">
            <p class="title">Additional contact information</p>
            <p class="desc"
              >Additional contact information will be used as a back-up contact method. It cannot be
              used to log in. TikTok works hard to protect your data privacy.</p
            >
          </div>
          <el-form-item :prop="accountType == 'email' ? 'additionalPhone' : 'additionalEmail'">
            <template #label>
              {{ accountType == 'email' ? 'Phone number' : 'Email address' }}
            </template>
            <section class="form-item-item">
              <el-input
                v-model="formData.additionalPhone"
                placeholder="Enter phone number"
                size="large"
                v-if="accountType == 'email'"
              >
                <template #prefix>
                  <span class="c-#000000a6">MY +60</span>
                </template>
              </el-input>
              <el-input
                v-model="formData.additionalEmail"
                placeholder="Enter email address"
                size="large"
                v-else
              />
            </section>
          </el-form-item>
          <el-form-item label="" :prop="accountType == 'email' ? 'phoneCode1' : 'emailCode1'">
            <section class="form-item-item">
              <el-input
                v-model="formData.phoneCode1"
                placeholder="Enter verification code"
                size="large"
                v-if="accountType == 'email'"
              >
                <template #suffix>
                  <span :class="{ activeCode: formData.additionalPhone }"> Send code </span>
                </template>
              </el-input>
              <el-input
                v-model="formData.emailCode1"
                placeholder="Enter verification code"
                size="large"
                v-else
              >
                <template #suffix>
                  <span :class="{ activeCode: formData.additionalEmail }"> Send code </span>
                </template>
              </el-input>
            </section>
          </el-form-item>

          <el-form-item>
            <template #label>
              {{ accountType == 'email' ? 'Email Address' : 'Phone Number' }}
            </template>
            <section class="form-item-item identification">
              <el-radio-group v-model="useAccount" fill="#009995">
                <el-radio
                  :label="item.value"
                  :value="item.value"
                  size="large"
                  v-for="(item, index) in emailList"
                  :key="index"
                  >{{ item.label }}</el-radio
                >
              </el-radio-group>
            </section>
          </el-form-item>
          <section class="current-emial" v-if="useAccount == '0'">
            <el-space :size="8">
              <el-icon>
                <Message v-if="accountType == 'email'" />
                <Iphone v-else />
              </el-icon>
              <span class="email-label">{{
                accountType == 'email' ? 'Email Address' : 'Phone Number'
              }}</span>
              <span class="email-value">{{ eyesCom() }}</span>
              <el-icon @click="eyes = !eyes">
                <Hide v-if="eyes" />
                <View v-else />
              </el-icon>
            </el-space>
          </section>

          <section class="email-box" v-else>
            <el-form-item label="" :prop="accountType == 'email' ? 'shopEmail' : 'shopPhone'">
              <section class="form-item-item">
                <el-input
                  v-model="formData.shopEmail"
                  placeholder="Enter email"
                  size="large"
                  v-if="accountType == 'email'"
                />
                <el-input
                  v-model="formData.shopPhone"
                  placeholder="Enter phone"
                  size="large"
                  v-else
                />
              </section>
            </el-form-item>
            <el-form-item label="" :prop="accountType == 'email' ? 'emailCode2' : 'phoneCode2'">
              <section class="form-item-item">
                <el-input
                  v-if="accountType == 'email'"
                  v-model="formData.emailCode2"
                  placeholder="Enter verification code"
                  size="large"
                >
                  <template #suffix>
                    <span :class="{ activeCode: formData.shopEmail }"> Send code </span>
                  </template>
                </el-input>
                <el-input
                  v-else
                  v-model="formData.phoneCode2"
                  placeholder="Enter verification code"
                  size="large"
                >
                  <template #suffix>
                    <span :class="{ activeCode: formData.shopPhone }"> Send code </span>
                  </template>
                </el-input>
              </section>
            </el-form-item>
          </section>
        </section>
        <el-form-item label="">
          <section class="form-item-item">
            <el-checkbox v-model="form.protocol">
              Get trends, news, promotions, recommendations and account updates from TikTok Shop.
            </el-checkbox>
          </section>
        </el-form-item>
      </div>
      <el-affix position="bottom" :offset="0" @change="changeAffix">
        <div class="affix-box" :class="{ 'affix-shadow': affix }">
          <div class="affix-content">
            <div class="warning">
              <el-icon color="#E6A23C" size="16px">
                <WarnTriangleFilled />
              </el-icon>
              <span class="text">Information cannot be changed once submitted.</span>
            </div>
            <el-form-item label="" prop="businessServices">
              <div class="footer">
                <div class="left" @click="handlerBusinessServices">
                  <el-checkbox
                    :true-value="1"
                    :false-value="0"
                    :true-label="1"
                    :false-label="0"
                    v-model="formData.businessServices"
                  />
                  <div class="protocol">
                    I agree to the <span class="link">TikTok Advertising Terms</span> and
                    <span class="link">TikTok Payment Terms</span> and acknowledge that a Business
                    Center account as well as an advertising account will be automatically created
                    for me to use advertising related services.
                  </div>
                </div>
                <div class="right">
                  <el-button>Save</el-button>
                  <el-button color="#009995" @click="handlerSubmit">Submit</el-button>
                </div>
              </div>
            </el-form-item>
          </div>
        </div>
      </el-affix>
    </el-form>
    <MessageView v-model:visiable="visiable" @submit="handlerConfirm" align-center />
    <el-dialog v-model="dialogVisible" width="576" class="dialog-box" :show-close="false">
      <div style="position: relative; display: flex; justify-content: center">
        <div class="close-dialog">
          <el-icon size="16px">
            <CircleClose />
          </el-icon>
        </div>
        <el-image
          style="width: 576px; max-height: 1284px; object-fit: contain"
          :src="imgA"
          alt="Preview Image"
        />
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { sellersUpdate } from '@/api/tiktok/sellers/index'
import imgA from '@/assets/imgs/tiktok/my_id_card_sample.f95a4230.png'
import uploadView from './components/uploadView.vue'
import MessageView from './components/MessageView.vue'
import { Message, View, Hide, Plus, CircleClose } from '@element-plus/icons-vue'
import {
  preferenceImg,
  businessTypeList,
  optionsList,
  shopOwner,
  emailList,
  formJson,
  formDataJson
} from './common'
import dayjs from 'dayjs'
import { useTiktokStore } from '@/store/modules/tiktok'
const router = useRouter()
const store = useTiktokStore()

const form = reactive(formJson)
const formRef = ref()
const formData = reactive(formDataJson)
const accountType = ref(store.getUserinfo?.accountType || '')
const icCardA = ref([])
const icCardB = ref([])
const dialogVisible = ref(false)
const visiable = ref(false)
const selectValue = ref()
const eyes = ref(true)
const affix = ref(true)
const useAccount = ref('0')
const birth = reactive(['', '', ''])
const datelist = reactive<{ label: string; value: string }[][]>([[], [], []])
const validateFunc = (rule: any, value: any, callback: any) => {
  if (formData[rule.field]) {
    callback()
  } else {
    callback(new Error('This field is required'))
  }
}
const rulesA = {
  shopName: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  businessOwnerName: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  birth: [
    {
      validator: (rule: any, value: any, callback: any) => {
        let flag = birth.every((itc) => itc)
        if (flag) {
          callback()
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  address: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  additionalEmail: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  additionalPhone: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  cardNumber: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  cardUrl: [
    {
      validator: (rule: any, value: any, callback: any) => {
        let flag = form.fileList[0].length > 0 && form.fileList[1].length > 0
        if (flag) {
          callback()
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  account: [
    {
      validator: (rule: any, value: any, callback: any) => {
        let flag = form.account.length > 0
        if (flag) {
          callback()
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  businessServices: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.businessServices == 1) {
          callback()
        } else {
          callback(new Error('Please agree to all the terms and conditions before continuing.'))
        }
      },
      trigger: 'change'
    }
  ],
  shopEmail: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  shopPhone: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  emailCode1: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  emailCode2: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  phoneCode1: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  phoneCode2: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  licenseUrl: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (form.fileData.length == 3) {
          callback()
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  companyName: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ],
  cardNumber: [
    {
      validator: validateFunc,
      trigger: 'change'
    }
  ]
}
const rules = ref()
const rulesCom = computed(() => {
  return () => {
    let rulesArr = {}
    let ruleName = []
    if (formData.sellerType == 0) {
      if (accountType.value == 'email') {
        ruleName = [
          'shopName',
          'birth',
          'businessOwnerName',
          'account',
          'cardUrl',
          'cardNumber',
          'address',
          'additionalPhone',
          'phoneCode1',
          'businessServices'
        ]
        if (useAccount.value == 1) {
          ruleName.push(...['shopEmail', 'emailCode2'])
        }
      } else {
        ruleName = [
          'shopName',
          'birth',
          'businessOwnerName',
          'account',
          'cardUrl',
          'cardNumber',
          'address',
          'additionalEmail',
          'emailCode1',
          'businessServices'
        ]
        if (useAccount.value == 1) {
          ruleName.push(...['shopPhone', 'phoneCode2'])
        }
      }
    } else {
      if (accountType.value == 'email') {
        ruleName = [
          'shopName',
          'licenseUrl',
          'companyName',
          'number',
          'additionalPhone',
          'phoneCode1',
          'businessServices'
        ]
        if (useAccount.value == 1) {
          ruleName.push(...['shopEmail', 'emailCode2'])
        }
      } else {
        ruleName = [
          'shopName',
          'licenseUrl',
          'companyName',
          'number',
          'additionalEmail',
          'emailCode1',
          'businessServices'
        ]
        if (useAccount.value == 1) {
          ruleName.push(...['shopPhone', 'phoneCode2'])
        }
      }
    }

    ruleName.map((itc) => {
      rulesArr[itc] = rulesA[itc]
    })
    return rulesArr
  }
})
// computed
const eyesCom = computed(() => {
  return () => {
    if (accountType.value == 'email') {
      let str = store.getUserinfo?.email || ''
      let index = str.indexOf('@')
      return eyes.value ? `${str.substring(0, 1)}***${str.substring(index - 1, str.length)}` : str
    } else {
      let str = store.getUserinfo?.phone || ''
      return eyes.value
        ? `${str.substring(0, 3)}***${str.substring(str.length - 2, str.length)}`
        : str
    }
  }
})
// function

const handlerClick = (record: { value: string }) => {
  if (record.value != formData.sellerType) {
    visiable.value = true
    selectValue.value = record.value
  }
}
const handlerUpload = (type, record) => {
  console.log(type, record)
}
const handlerConfirm = () => {
  formData.sellerType = selectValue.value
  for (let key in form) {
    form[key] = formJson[key]
  }
  for (let key in formData) {
    formData[key] = formDataJson[key]
  }
  form['fileList'][0] = []
  form['fileList'][1] = []
  form['fileData'] = []

  visiable.value = false
}
const handlerBusinessServices = () => {
  form.businessServices = !form.businessServices
}
const handlerOpen = () => {
  dialogVisible.value = true
}
const initDate = () => {
  const year = parseInt(dayjs().format('YYYY'))
  const month = [
    'January',
    'February',
    'March',
    'April',
    'May',
    'June',
    'July',
    'August',
    'September',
    'October',
    'November',
    'December'
  ]
  // 年
  for (let i = year; i >= 1900; i--) {
    datelist[2].push({ label: i + '', value: i + '' })
  }
  // 月
  for (let j = 0; j <= 11; j++) {
    datelist[0].push({ label: month[j], value: j + 1 + '' })
  }
  // 日
  for (let l = 1; l <= 31; l++) {
    datelist[1].push({ label: l + '', value: l + '' })
  }
}
const changeAffix = (flag) => {
  affix.value = flag
}

const handlerSubmit = async () => {
  rules.value = rulesCom.value()
  formRef.value.validate(async (valid) => {
    if (valid) {
      if (formData.sellerType == 0) {
        console.log('form.fileList[0]', form.fileList[0], birth)
        // 身份证图片
        let cardNumberArr = [form.fileList[0][0].data, form.fileList[1][0].data]
        formData.cardUrl = cardNumberArr.join(',')

        //  出生日期
        let str = `${birth[2]}-${birth[0]}-${birth[1]}`
        formData.account = form.account.join(',')
        formData.birth = dayjs(str).format('YYYY-MM-DD HH:mm:ss')
      } else {
        // 营业执照
        let licenseUrlArr = []
        form.fileData.map((itc) => {
          licenseUrlArr.push(itc.data)
        })
        formData.licenseUrl = licenseUrlArr.join(',')
      }
      if (useAccount.value == '0') {
        if (accountType.value == 'email') {
          formData.shopEmail = store.getUserinfo.email
        } else {
          formData.shopPhone = store.getUserinfo.phone
        }
      }
      let newData = JSON.parse(JSON.stringify(formData))
      delete newData.emailCode1
      delete newData.emailCode2
      delete newData.phoneCode1
      delete newData.phoneCode2
      delete newData.businessServices
      for (let key in newData) {
        if (!newData[key]) {
          if (key != 'sellerType') {
            delete newData[key]
          }
        }
      }
      await sellersUpdate(newData)
      await ElMessage.success('店铺创建成功')
      router.replace('/products/index')
    } else {
      console.log('error submit!')
      return false
    }
  })
}
initDate()
// 生命周期
</script>

<style lang="scss" scoped>
$color-text-1: #000000eb;
$color-text-2: #000000a6;
$color-text-3: #0000008c;
$bg-color-1: #009995;
$border-color-1: #00000024;

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.confirm-btn {
  background-color: $bg-color-1;
}

.storeEntry-register-box {
  width: 100%;

  :deep(.dialog-box) {
    background-color: transparent;

    .close-dialog {
      position: absolute;
      top: 20px;
      right: 50px;
    }
  }

  .alert-box {
    :deep(.el-alert--info) {
      max-height: 300px;
      margin-right: 10px;
      overflow: auto;
      font-size: 14px;
      font-weight: 400;
      line-height: 24px;
      color: $color-text-2;
      align-items: baseline;
      background-color: #fff;
      box-shadow: 0 4px 12px rgb(0 0 0 / 12%);

      &::before {
        position: absolute;
        top: 0;
        left: 0;
        display: block;
        width: 4px;
        height: 100%;
        background: #595959;
        border-radius: 10px 0 0 10px;
        content: '';
      }
    }
  }

  .affix-shadow {
    background-color: #fff;
    box-shadow: 0 -2px 8px 0 rgb(0 0 0 / 6%);
  }

  .affix-box {
    z-index: 1002;
    padding: 12px 24px;

    .affix-content {
      width: 826px;
      max-width: 826px;
      margin: 0 auto;

      .warning {
        display: flex;
        align-items: center;
        font-size: 12px;
        color: $color-text-3;

        .text {
          padding-left: 8px;
        }
      }

      .footer {
        display: flex;
        margin-top: 14px;
        justify-content: space-between;

        .left {
          display: flex;
          align-items: flex-start;
          cursor: pointer;

          .protocol {
            margin-left: 8px;
            font-size: 14px;
            font-weight: 400;
            line-height: 18px;
            color: rgb(0 0 0 / 92%);
            opacity: 0.9;

            .link {
              color: #009995;
              cursor: pointer;
            }
          }
        }

        .right {
          display: flex;
          width: fit-content;
          margin-right: 14px;
        }
      }
    }
  }

  :deep(.el-radio__input.is-checked .el-radio__inner),
  :deep(.el-checkbox__input.is-checked .el-checkbox__inner) {
    background: $bg-color-1;
    background-color: $bg-color-1;
    border-color: $bg-color-1;
  }

  :deep(.el-checkbox__label) {
    font-size: 12px;
    line-height: 18px;
    color: $color-text-3;
  }

  :deep(.el-input__wrapper:hover),
  :deep(.el-input__wrapper.is-focus) {
    box-shadow: 0 0 0 1px $bg-color-1 inset !important;
  }

  .email-box {
    width: 100%;
  }

  .current-emial {
    padding: 11px 8px;
    border: 1px solid rgb(255 255 255);
    border-radius: 4px;
    box-shadow: rgb(33 37 51 / 6%) 0 2px 8px;

    .email-label {
      min-width: 92px;
      padding-left: 10px;
      font-size: 14px;
      font-weight: 400;
      line-height: 20px;
      color: $color-text-3;
    }

    .email-value {
      font-size: 14px;
      font-weight: 400;
      line-height: 20px;
      color: $color-text-1;
    }
  }

  .storeEntry-register-content {
    max-width: 826px;
    margin: 0 auto;

    .storeEntry-register-header {
      font-size: 20px;
      font-weight: 700;
      line-height: 30px;
      color: $color-text-1;
    }

    .section-card {
      padding: 16px;
      margin-top: 16px;
      background-color: #fff;
      border-radius: 4px;
    }

    .footer-item {
      .right-footer {
        margin-left: 0;

        > .title {
          font-size: 18px;
          font-weight: 500;
          line-height: 28px;
          color: $color-text-1;
        }

        > .desc {
          margin-top: 4px;
          font-size: 14px;
          line-height: 20px;
          color: $color-text-2;
        }
      }
    }

    .section-item {
      display: flex;
      align-items: center;

      .right {
        margin-left: 32px;

        > .title {
          font-size: 18px;
          font-weight: 500;
          line-height: 28px;
          color: $color-text-1;
        }

        > .desc {
          margin-top: 4px;
          font-size: 14px;
          line-height: 20px;
          color: $color-text-2;
        }
      }
    }

    .select-item {
      .upload-imgs {
        display: flex;
        gap: 10px;

        .upload-add {
        }
      }

      :deep(.el-form-item__label) {
        font-size: 14px;
        font-weight: 500;
        line-height: 20px;
        color: $color-text-2;
      }

      .view-saple {
        color: $bg-color-1;
        cursor: pointer;
      }

      .identification {
        :deep(.el-radio.el-radio--large .el-radio__label) {
          color: $color-text-1;
        }
      }

      .radio-box {
        display: flex;
        width: 100%;
        gap: 16px 8px;

        .radio-item {
          padding: 8px 12px;
          cursor: pointer;
          border: 1px solid $border-color-1;
          border-radius: 4px;
          flex: calc(50% - 32px);

          .title {
            display: flex;
            justify-content: space-between;
            align-items: center;

            > .text {
              font-size: 14px;
              line-height: 20px;
              color: $color-text-1;
            }
          }

          .desc {
            margin-top: 4px;
            font-size: 12px;
            line-height: 18px;
            color: $color-text-3;
          }
        }

        .radioActive {
          border: 1px solid $bg-color-1;
        }
      }

      .form-item-item {
        width: 100%;

        .activeCode {
          color: #009995;
          cursor: pointer;
        }

        .desc {
          padding: 8px 0;
          margin-top: 4px;
          font-size: 14px;
          line-height: 20px;
          color: $color-text-3;
        }
      }
    }
  }
}
</style>
