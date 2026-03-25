<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-12 17:32:08
 * @FilePath: formEditer.vue
 * @Descripttion: 
-->

<template>
  <div class="box">
    <div class="line"></div>
    <div style="height: 15px"></div>
    <div class="form">
      <el-form
ref="ruleFormRef" :model="ruleForm" :rules="rules" label-width="260px" class="demo-ruleForm"
        :size="formSize" status-icon label-suffix=":">
        <section class="form-item">
          <header class="title">企业工商注册信息</header>
          <div class="form-box">
            <el-form-item label="公司中文名称" prop="enterpriseRegName">
              <el-col :span="12">
                <el-input v-model="ruleForm.enterpriseRegName" />
              </el-col>
            </el-form-item>
            <el-form-item label="公司类型" prop="companyType">
              <el-col :span="12"><el-input v-model="ruleForm.companyType" /></el-col>
            </el-form-item>
            <el-form-item label="法人姓名" prop="legalPerson">
              <el-col :span="12">
                <!-- <el-input v-model="ruleForm.legalPerson" /> -->
                <el-row :span="24">
                  <el-col :span="8">
                    <el-form-item label="姓" label-width="40px">
                      <el-input v-model="fullName.surname" @change="handlerName('legalPerson')" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label="名" label-width="40px">
                      <el-input v-model="fullName.name" @change="handlerName('legalPerson')" />
                    </el-form-item>
                  </el-col>
                </el-row>
              </el-col>
            </el-form-item>

            <el-form-item label="企业注册地址（中文）" prop="regCountry">
              <el-col :span="12">
                <el-space fill :size="0">
                  <el-input v-model="ruleForm.regCountry" />
                  <el-alert :closable="false">
                    <span>请填写营业执照上的注册地址，并确保中英文一致。</span>
                  </el-alert>
                </el-space>
              </el-col>
            </el-form-item>

            <el-form-item label="注册资本" prop="regCapitalMoney">
              <el-col :span="12">
                <el-input v-model="ruleForm.regCapitalMoney" type="number"/>
              </el-col>
            </el-form-item>
            <el-form-item label="执照起始时间" prop="licenseStartTime">
              <el-col :span="7">
                <el-date-picker v-model="ruleForm.licenseStartTime" format="YYYY-MM-DD" type="date" placeholder="选择日期" />
              </el-col>
            </el-form-item>
            <el-form-item label="执照截止时间" prop="licenseEnTime">
              <el-col :span="7" v-if="!isTime">
                <el-date-picker v-model="ruleForm.licenseEnTime" type="date" format="YYYY-MM-DD" placeholder="选择日期" />
              </el-col>
              <el-checkbox v-model="isTime" @change="handlerChecked">长期</el-checkbox>
            </el-form-item>
            <el-form-item label="企业营业执照" prop="businessLicenseImg">
              <el-col :span="12">
                <el-upload
v-model:file-list="fileList" class="upload-demo" :auto-upload="false"
                  :on-change="handleChange">
                  <el-button  :icon="Plus">上传营业执照</el-button>
                  <template #tip>
                    <div class="el-upload__tip">
                      您最多可以上传6个附件，上传的图片可以是原件或复印件或扫描件，附件清晰，大小不超过3MB，
                      支持Jpeg, Jpg, Gif, Png, Pdf格式，建议上传图片尺寸：600px*600px。
                    </div>
                  </template>
                </el-upload>
              </el-col>
            </el-form-item>
          </div>
        </section>
        <section class="form-item">
          <header class="title">企业经营信息</header>
          <div class="form-box">
            <el-form-item label="企业经营地址（中文）" prop="businessAddress">
              <el-col :span="12">
                <el-input v-model="ruleForm.businessAddress" />
              </el-col>
            </el-form-item>
          </div>
        </section>
        <section class="form-item">
          <header class="title">企业英文信息</header>
          <div class="form-box">
            <el-form-item label="公司名称（英文）" prop="enterpriseRegEnglishName">
              <el-col :span="12">
                <el-input v-model="ruleForm.enterpriseRegEnglishName" />
              </el-col>
            </el-form-item>
            <el-form-item label="公司注册地址（英文）" prop="addressEnglish">
              <el-col :span="12">
                <el-input v-model="ruleForm.addressEnglish" />
              </el-col>
            </el-form-item>
            <el-form-item label="公司经营地址（英文）" prop="businessAddressEnglish">
              <el-col :span="12">
                <el-input v-model="ruleForm.businessAddressEnglish" />
              </el-col>
            </el-form-item>
          </div>
        </section>
        <section class="form-item">
          <header class="title">认证人信息</header>
          <div class="form-box">
            <el-form-item label="认证人姓名（中文）" prop="certifierName">
              <el-col :span="12">
                <!-- <el-input v-model="ruleForm.certifierName" /> -->
                <el-row :span="24">
                  <el-col :span="8">
                    <el-form-item label="姓" label-width="40px">
                      <el-input v-model="certifierFullName.surname" @change="handlerName('certifierName')" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label="名" label-width="40px">
                      <el-input v-model="certifierFullName.name" @change="handlerName('certifierName')" />

                    </el-form-item>
                  </el-col>
                </el-row>
              </el-col>
            </el-form-item>
            <el-form-item label="认证人手机号码" prop="certifierPhone">
              <el-col :span="12"><el-input v-model="ruleForm.certifierPhone" /></el-col>
            </el-form-item>
            <el-form-item label="认证人邮箱" prop="certifierEmail">
              <el-col :span="12"> <el-input v-model="ruleForm.certifierEmail" /></el-col>
            </el-form-item>
            <el-row :span="24">
              <el-col :span="12">
                <el-form-item label="认证人职位（中文）" prop="certifierPosition">
                  <el-col :span="12">
                    <el-input v-model="ruleForm.certifierPosition" />
                  </el-col>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="证人所在部门（中文）" prop="department">
                  <el-col :span="12">
                    <el-input v-model="ruleForm.department" />
                  </el-col> </el-form-item></el-col>
            </el-row>
            <el-form-item label="">
              <div class="submitFooter">
                <el-button color="#ff6e01" @click="submitForm(ruleFormRef)"><span>提交</span></el-button>
              </div>
            </el-form-item>
          </div>
        </section>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts" setup name="formEditer">
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules, UploadProps, UploadUserFile } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { get, update, FormFace, uploadImgs, create } from '@/api/B2B/attestation/index'
import dayjs from 'dayjs'
const emits = defineEmits(['update:view'])
// data
const ruleFormRef = ref<FormInstance>()
const fullName = reactive({
  surname: '',
  name: ''
})
const fileList = ref<UploadUserFile[]>([])
const imgList = ref<UploadUserFile[]>([])
const certifierFullName = reactive({
  surname: '',
  name: ''
})
const isTime = ref<boolean>(false)

const formSize = 'small'
const rules = reactive<FormRules<FormFace>>({
  enterpriseRegName: [
    {
      required: true,
      message: '请填写公司中文名称',
      trigger: 'change'
    }
  ],
  companyType: [
    {
      required: true,
      message: '请填写公司类型',
      trigger: 'change'
    }
  ],
  legalPerson: [
    {
      required: true,
      message: '请填写法人姓名',
      trigger: 'change'
    }
  ],
  address: [
    {
      required: true,
      message: '请填写企业注册地址',
      trigger: 'change'
    }
  ],
  regCapitalMoney: [
    {
      required: true,
      message: '请填写注册资本',
      trigger: 'change'
    }
  ],
  licenseStartTime: [
    {
      required: true,
      message: '请填写执照起始时间',
      trigger: 'change'
    }
  ],
  licenseEnTime: [
    {
      required: true,
      message: '请填写执照截止时间',
      trigger: 'change'
    }
  ],
  businessLicenseImg: [
    {
      required: true,
      message: '请上传企业营业执照',
      trigger: 'change'
    }
  ],
  businessAddress: [
    {
      required: true,
      message: '请填写企业经营地址（中文）',
      trigger: 'change'
    }
  ],
  enterpriseRegEnglishName: [
    {
      required: true,
      message: '请填写公司名称（英文）',
      trigger: 'change'
    }
  ],
  addressEnglish: [
    {
      required: true,
      message: '请填写公司注册地址（英文）',
      trigger: 'change'
    }
  ],
  businessAddressEnglish: [
    {
      required: true,
      message: '请填写公司经营地址（英文）',
      trigger: 'change'
    }
  ],
  certifierName: [
    {
      required: true,
      message: '请填写认证人姓名（中文）',
      trigger: 'change'
    }
  ],
  certifierPhone: [
    {
      required: true,
      message: '请填写认证人手机号码',
      trigger: 'change'
    }
  ],
  certifierEmail: [
    {
      required: true,
      message: '请填写认证人邮箱',
      trigger: 'change'
    }
  ],
  certifierPosition: [
    {
      required: true,
      message: '请填写认证人职位（中文）',
      trigger: 'change'
    }
  ],
  department: [
    {
      required: true,
      message: '请填写认证人所在部门（中文）',
      trigger: 'change'
    }
  ]
})
const ruleForm = ref<FormFace>({
  email: '',
  comid: 0,
  enterpriseRegName: '',
  enterpriseRegEnglishName: '',
  regCountry: '',
  address: '',
  addressEnglish: '',
  regCapitalMoneyType: '',
  regCapitalMoney: 0,
  legalPerson: '',
  legalPersonEnglish: '',
  licenseStartTime: '',
  licenseEnTime: '',
  businessLicenseImg: '',
  businessCountry: '',
  businessAddress: '',
  businessAddressEnglish: '',
  uploadBusinessSiteCertificate: '',
  lessor: 0,
  tenantry: 0,
  leaseCertificate: '',
  certifierName: '',
  certifierNameEnglish: '',
  certifierSex: 0,
  cardType: '',
  cardNumber: '',
  certifierPhone: '',
  certifierTel: '',
  certifierEmail: '',
  certifierPosition: '',
  department: '',
  certifierPositionEnglish: '',
  departmentEnglish: '',
  companyType: ''
})
// function
const handlerChecked = () => {
  if(isTime.value){
    ruleForm.value.licenseEnTime = '2099-01-01'
  }else{
    ruleForm.value.licenseEnTime = dayjs().format('YYYY-MM-DD')
  }
 
}

const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  let businessLicenseImgs = imgList.value.map(item => item.url)
  ruleForm.value['businessLicenseImg'] = businessLicenseImgs.join(',')
  ruleForm.value['licenseEnTime'] = dayjs(ruleForm.value['licenseEnTime']).format('YYYY-MM-DD HH:mm:ss')
  ruleForm.value['licenseStartTime'] = dayjs(ruleForm.value['licenseStartTime']).format('YYYY-MM-DD HH:mm:ss')

  await formEl.validate(async (valid, fields) => {
    if (valid) {
      if (ruleForm.value?.id) {

        await update(ruleForm.value)
      } else {
        await create(ruleForm.value)
      }
      emits('update:view', 'forms')
      ElMessage({
      type: 'success',
      message: '操作成功！'
    })
    } else {
      console.log('error submit!', fields)
    }
    
  })
}
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  const res = await uploadImgs({ file: uploadFile.raw })
  if (res.data) {
    imgList.value.push({ name: res.data.split('/')[res.data.split('/').length - 1], url: res.data })
  }

}
const loadData = async () => {
  const res = await get()
  if (res) {
    console.log(res?.licenseEnTime,'res?.licenseEnTime')
    if(dayjs(res?.licenseEnTime).format('YYYY-MM-DD') == '2099-01-01'){
      isTime.value = true
    }
    ruleForm.value = res
    loadName()
  }

}
const handlerName = (full) => {
  let name: string[] = [];
  if (full == 'legalPerson') {
    name = [fullName.surname, fullName.name]
  } else if (full == 'certifierName') {
    name = [certifierFullName.surname, certifierFullName.name]
  }
  ruleForm.value[full] = name.join(',')
}
// 回填姓-名
const loadName = () => {
  let fullArr: string[] = ['legalPerson', 'certifierName']
  fullArr.map(itc => {
    if (ruleForm.value[itc]) {
      let [surname, name]: string[] = ruleForm.value[itc].split(',')
      if (itc == 'legalPerson') {
        fullName.surname = surname
        fullName.name = name
      } else if (itc == 'certifierName') {
        certifierFullName.surname = surname
        certifierFullName.name = name
      }
    }
  })

  if (ruleForm.value['businessLicenseImg']) {
    let imgs: any = ruleForm.value['businessLicenseImg'].split(',')
    let list: UploadUserFile[] = imgs.map(itc => {
      return {
        url: itc,
        name: itc.split('/')[itc.split('/').length - 1]
      }
    })
    fileList.value = list
    imgList.value = list
  }

}
onMounted(()=>{
  loadData()
})
// defineExpose({
//   loadData
// })
</script>

<style scoped lang="less">
.box {
  width: 85%;
  margin: 0 auto;
  background: #fff;

  .line {
    width: 100%;
    height: 2px;
    background: #1996e6;
  }

  .form {
    box-sizing: border-box;
    border: 1px solid #dae6f8;

    .form-item {
      .title {
        font-size: 12px;
        color: #333;
        width: 100%;
        height: 30px;
        background-color: #ebf3ff;
        box-sizing: border-box;
        padding-left: 10px;
        line-height: 30px;
      }

      .form-box {
        padding-top: 10px;
      }

      :deep(.el-alert) {
        padding: 0;
      }

      :deep(.el-alert--info.is-light) {
        background-color: #fff;
      }
    }

    .submitFooter {
      padding-top: 22px;
      width: 25%;
      height: 41px;
      display: flex;
      justify-content: center;

      span {
        color: #fff;
      }
    }
  }
}
</style>
