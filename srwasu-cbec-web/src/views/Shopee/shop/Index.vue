<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-22 17:26:37
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div>
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="基本资料" name="基本资料">

        <el-card>
          <template #header>
            <div class="card-header">
              <div>基本资料</div>
            </div>
            <div class="btnList" v-if="activeItme == 1">
              <el-button>查看我的商店</el-button>
              <el-button @click="activeItmechanged2()">编辑</el-button>
            </div>
          </template>

          <el-descriptions size="large" v-if="activeItme == 1">
            <el-descriptions-item label="商店名称">{{ ruleForm.name }}</el-descriptions-item>
            <el-descriptions-item label="Shop Logo">
              <img class="logo" :src="ruleForm.logo" />
            </el-descriptions-item>
            <el-descriptions-item label="商店介绍">{{ ruleForm.description }}</el-descriptions-item>
          </el-descriptions>

          <el-form ref="ruleFormRef" style="max-width: 600px" :model="ruleForm" :rules="rules" label-width="auto"
            class="demo-ruleForm" size="large" status-icon v-if="activeItme == 2">
            <el-form-item label="商店名称" prop="name">
              <el-input v-model="ruleForm.name" />
            </el-form-item>
            <el-form-item label="Shop Logo" prop="logo">
              <el-upload v-model:file-list="fileList" :limit="1" list-type="picture-card" action="#"
                :http-request="submitUpload" :before-upload="beforeAvatarUpload" :on-remove="handleRemove"
                :on-exceed="handleExceed" ref="upload">
                <!-- <img v-if="imageUrl" :src="imageUrl" class="avatar" /> -->
                <!-- <el-icon v-if="!imageUrl" class="avatar-uploader-icon"><Plus /></el-icon> -->
                <el-icon>
                  <Plus />
                </el-icon>
              </el-upload>
            </el-form-item>
            <el-form-item label="商店介绍" prop="description">
              <el-input v-model="ruleForm.description" type="textarea" />
            </el-form-item>
            <el-form-item>
              <el-button type="danger" @click="submitForm(ruleFormRef)">
                存储
              </el-button>
              <el-button @click="resetForm(ruleFormRef)">Reset</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-tab-pane>
      <el-tab-pane label="商业信息" name="商业信息">

        <el-card>
          <template #header>
            <div class="card-header">
              <div>商业信息</div>
            </div>
            <div class="btnList" v-if="activeItme == 1">
              <el-button @click="activeItmechanged1()">编辑</el-button>
            </div>
          </template>

          <el-descriptions size="large" v-if="activeItme == 1">
            <el-descriptions-item label="卖家类型">{{ ruleForm1.resource == "0" ? "个人" : "注册业务" }}</el-descriptions-item>
            <el-descriptions-item label="姓名" v-if="ruleForm1.resource == '0'">{{ ruleForm1.name
              }}</el-descriptions-item>
            <el-descriptions-item label="身份证号码/护照号码" v-if="ruleForm1.resource == '0'">{{ ruleForm1.number
              }}</el-descriptions-item>
            <el-descriptions-item label="公司名称" v-if="ruleForm1.resource == '1'">{{ ruleForm1.gsName
              }}</el-descriptions-item>
            <el-descriptions-item label="商业注册号码" v-if="ruleForm1.resource == '1'">{{ ruleForm1.gsNumber
              }}</el-descriptions-item>
          </el-descriptions>


          <el-form v-if="activeItme == 2" ref="ruleFormRef1" style="max-width: 600px" :model="ruleForm1" :rules="rules1"
            label-width="auto" class="demo-ruleForm" size="large" status-icon>
            <el-form-item label="Resources" prop="resource">
              <el-radio-group v-model="ruleForm1.resource">
                <el-radio :value="0" :label="0">个人</el-radio>
                <el-radio :value="1" :label="1">注册业务</el-radio>
              </el-radio-group>
            </el-form-item>

            <el-form-item label="姓名" prop="name" v-if="ruleForm1.resource == '0'">
              <el-input v-model="ruleForm1.name" />
            </el-form-item>
            <el-form-item label="身份证号码/护照号码" prop="number" v-if="ruleForm1.resource == '0'">
              <el-input v-model="ruleForm1.number" />
            </el-form-item>

            <el-form-item label="公司名称" prop="gsName" v-if="ruleForm1.resource == '1'">
              <el-input v-model="ruleForm1.gsName" />
            </el-form-item>
            <el-form-item label="商业注册号码" prop="gsNumber" v-if="ruleForm1.resource == '1'">
              <el-input v-model="ruleForm1.gsNumber" />
            </el-form-item>

            <el-form-item>
              <el-button type="danger" @click="submitForm(ruleFormRef1)">
                存储
              </el-button>
              <el-button @click="resetForm(ruleFormRef1)">Reset</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import type { TabsPaneContext } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/product'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage, ElLoading, genFileId } from 'element-plus'

import type { UploadProps, UploadRawFile, UploadInstance, UploadUserFile } from 'element-plus'

// import bannerImg from '@/assets/imgs/shopee/1710748510421.jpg'
import { storeGet, storeUpdate, storePage } from '@/api/shopee/login'


/** 初始化 **/
onMounted(async () => {
  await init();
})
const activeItmechanged1 = () => {
  activeItme.value=2;
  type.value=1;
}
const activeItmechanged2 = () => {
  activeItme.value=2;
  type.value=0;
}

const init = async () => {
  const res = await storePage({ pageNo: 1, pageSize: 1 })
  const data = res.list[0]
  console.log(res)
  if (data) {
    ruleFormData = data;
    ruleForm.name = data.name;
    ruleForm.logo = data.logo;
    ruleForm.description = data.description;
    ruleForm1.resource = data.type;

    if (ruleForm1.resource == "0") {
      ruleForm1.name = data.name;
      ruleForm1.number = data.card;
    }
    if (ruleForm1.resource == "1") {
      ruleForm1.gsName = data.name;
      ruleForm1.gsNumber = data.card;
    }
    if (data?.logo) {
      fileList.value[0] = {
        name: 'Logo',
        url: data.logo,
      }
    }

  }
}
const fileList = ref<UploadUserFile[]>([])
const upload = ref<UploadInstance>()
const activeName = ref('基本资料')
const type=ref(0)
const activeItme = ref(1)

const handleClick = (tab: TabsPaneContext, event: Event) => {
  console.log(tab, event)
  activeItme.value = 1;
}
interface RuleForm {
  name: string
  logo: string
  description: string
}
interface RuleForm1 {
  name: string
  number: string
  resource: string
  gsName: string
  gsNumber: string
}

const ruleFormRef = ref<FormInstance>()
let ruleFormData: any = {};
const ruleForm = reactive<RuleForm>({
  name: '',
  logo: '',
  description: '',
})
const rules = reactive<FormRules<RuleForm>>({
  name: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
  logo: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
  description: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
})


const ruleFormRef1 = ref<FormInstance>()
const ruleForm1 = reactive<RuleForm1>({
  name: '',
  number: '',
  gsName: '',
  gsNumber: '',
  resource: '0',
})
const rules1 = reactive<FormRules<RuleForm1>>({
  name: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
  number: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
  gsName: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
  gsNumber: [
    { required: true, message: 'Please input value', trigger: 'blur' },
  ],
})

const handleExceed: UploadProps['onExceed'] = (files) => {
  upload.value!.clearFiles()
  const file = files[0] as UploadRawFile
  file.uid = genFileId()
  upload.value!.handleStart(file)
  upload.value?.submit();
}


const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  const valid = await formEl.validate()
  console.log(activeItme.value)
  // alert(activeItme.value)
  if (type.value == 0) {
    if (valid) {
      activeItme.value = 1;
      ruleFormData.name = ruleForm.name;
      ruleFormData.logo = ruleForm.logo;
      ruleFormData.description = ruleForm.description;
      console.log(ruleFormData)
      await storeUpdate(ruleFormData);
      await ElMessage({
        message: '修改成功',
        type: 'success',
      })
      await init()
    }
    else {
      ElMessage({
        message: '请输入必填项',
        type: 'warning',
      })
      return
    }
  }
  else {
    if (valid) {
      activeItme.value = 1;

      if (ruleForm1.resource == "0") {
        ruleFormData.name = ruleForm1.name;
        ruleFormData.card = ruleForm1.number;
      }
      if (ruleForm1.resource == "1") {
        ruleFormData.name = ruleForm1.gsName;
        ruleFormData.card = ruleForm1.gsNumber;
      }
      console.log(ruleForm1.gsNumber)
      ruleFormData.type = ruleForm1.resource;
      console.log(ruleFormData)
      await storeUpdate(ruleFormData);
      ElMessage({
        message: '修改成功',
        type: 'success',
      })
    }
    else {
      ElMessage({
        message: '请输入必填项',
        type: 'warning',
      })
      return
    }
  }
}
const imageUrl = ref('')

const resetForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  formEl.resetFields()
  activeItme.value = 1;
  await init();
}

const beforeAvatarUpload: UploadProps['beforeUpload'] = (rawFile) => {
  if (rawFile.type !== 'image/jpeg') {
    ElMessage.error('Avatar picture must be JPG format!')
    return false
  } else if (rawFile.size / 1024 / 1024 > 2) {
    ElMessage.error('Avatar picture size can not exceed 2MB!')
    return false
  }
  return true
}

const handleRemove: UploadProps['onRemove'] = (uploadFile, uploadFiles) => {
  console.log(uploadFile, uploadFiles)
  ruleForm.logo = "";
  // fileList.value = [];
}

const submitUpload = async (file) => {
  console.log(file.data)
  const loading = ElLoading.service({
    lock: true,
    text: '上传中...',
    background: 'rgba(0, 0, 0, 0.7)',
  })

  let data = await AliExpressApi.uploadFile({
    file: file.file,
    path: file.name
  }, (progressEvent) => {
    // console.log(progressEvent)
    let p = Number((progressEvent.loaded / progressEvent.total * 100).toFixed(2));
    loading.setText("上传中" + p + "%");
    if (p == 100) {
      loading.close()
    }
  })

  let d: any = {
    url: data.data.url,
    fileId: data.data.id
  }
  // from.imgStr.push(d)
  console.log(d)
  imageUrl.value = d.url;
  ruleForm.logo = imageUrl.value;
}
</script>

<style scoped lang="less">
:deep(.el-tabs__nav-wrap::after) {
  background-color: aliceblue;
}

:deep(.el-tabs__item) {
  font-size: 20px;
  color: #ee4d2d;
}

:deep(.el-tabs__active-bar) {
  background-color: #ee4d2d;
}

:deep(.el-card__header) {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

:deep(tr) {
  display: flex;
  flex-direction: column;
  height: 400px;
  justify-content: space-evenly;
}

:deep(.el-descriptions) {
  width: 50%;
  margin: auto;
}

.logo {
  width: 150px;
}

:deep(.el-form) {
  margin: auto;
  height: 400px;
  display: flex;
  flex-direction: column;
  justify-content: space-around;
}

.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}

.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>
