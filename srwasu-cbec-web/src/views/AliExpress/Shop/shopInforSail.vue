<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-18 15:31:16
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-20 16:59:57
 * @FilePath: shopInforSail.vue
 * @Description: 店铺管理
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls"> 店铺管理</div>
      <div>基本信息</div>
      <el-divider />
      <el-row>
        <el-col :span="14">
          <el-form :model="form" ref="ruleFormRef" label-width="120px">
            <el-form-item label="店铺英文名称">
              <el-input v-model="form.storeEngName" />
            </el-form-item>
            <el-form-item label="店铺标志">
              <!--              <el-upload-->
              <!--                  v-model:file-list="form.fileList"-->
              <!--                  class="upload-demo"-->
              <!--                  action="#"-->
              <!--                  :http-request="submitUpload"-->
              <!--                  list-type="picture"-->
              <!--                  multiple-->
              <!--                  accept=".jpg,.png"-->
              <!--              >-->
              <!--                <el-button type="primary">本地上传</el-button>-->
              <!--                <template #tip>-->
              <!--                  <div class="el-upload__tip"> jpg/png files with a size less than 4096KB </div>-->
              <!--                </template>-->
              <!--              </el-upload>-->
              <span v-if="form.storeLogoUrl" class="close-img">
                <img :src="form.storeLogoUrl" class="avatar" style="width: 100px;height: 100px" />
                <span class="close" @click="form.storeLogoUrl = ''">
                  <el-icon>
                    <Close />
                  </el-icon>
                </span>
              </span>
              <el-upload class="avatar-uploader" v-else :show-file-list="false" :http-request="submitUpload">

                <el-icon class="avatar-uploader-icon">
                  <Plus />
                </el-icon>
              </el-upload>
            </el-form-item>
            <el-form-item label="店铺推广语">
              <el-input v-model="form.storeAd" type="textarea" placeholder="请输入店铺推广语" :maxlength="100" show-word-limit/>
              <div class="el-upload__tip">
                请用英文简单描述您的店铺主营信息或特色，对您的店铺在搜索引擎中有所帮助，最多输入55个字符；
                可在店铺推广语中展示主营产品或热卖产品； 模板推荐：主营产品/热卖产品+商家类型等；
                制造商：Manufacturer； 供应商：Supplier 店铺：store/seller 例：Prodessional Baby
                Garment，Suits&shoes supplier
              </div>
            </el-form-item>
            <el-form-item label="店铺介绍">
              <el-input v-model="form.storeIntroduce" type="textarea" placeholder="请输入店铺介绍" :maxlength="200" show-word-limit/>
              <div class="el-upload__tip">
                英文介绍公司产品、公司实力、业务范围，重点突出店铺主营/热销产品（可帮助买家快速定位商家）
                、特色卖点/优惠/折扣等； 适当添加主营类目名称和关键词，文字通顺有吸引的店铺介绍，有助于提示该店铺在搜索引擎中的点击，提升店铺的曝光率。
              </div>
            </el-form-item>

            <div>经营信息</div>
            <el-divider class="line2" />

            <el-form-item label="公司名称">
              <el-input v-model="form.companyEngName" />
            </el-form-item>
            <el-form-item label="商业类型">
              <el-input v-model="form.companyBusinessType" />
            </el-form-item>
            <el-form-item label="创建时间">
              <el-date-picker v-model="form.companyCreateTime" type="date" placeholder="选择时间"
                value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="注册地址">
              <el-input v-model="form.companyCnhAddress" />
            </el-form-item>
            <el-form-item label="公司规模">
              <el-input v-model="form.companyScale" />
            </el-form-item>
            <el-form-item label="产品关键词">
              <el-tag v-for="tag in form.storeBuyKeywords" :key="tag" class="mx-1" closable :disable-transitions="false"
                @close="handleClose1(tag)">
                {{ tag }}
              </el-tag>
              <el-input v-if="inputVisible1" ref="InputRef1" v-model="inputValue1" class="ml-1 w-20" size="small" :maxlength="20" show-word-limit
                @keyup.enter="handleInputConfirm1" @blur="handleInputConfirm1" />
              <el-button v-else class="button-new-tag ml-1" size="small" @click="showInput1">
                添加更多关键词+
              </el-button>
              <div class="el-upload__tip">关键词必须和店铺内的产品相关，可使买家快速在店铺找到产品进行购买；推荐填写12-15个关键词，越多关键词越有助于提升店铺的收录量和搜索流量。</div>
            </el-form-item>
            <el-form-item label="店铺关键词">
              <el-tag v-for="tag in form.storeSellKeywords" :key="tag" class="mx-1" closable
                :disable-transitions="false" @close="handleClose2(tag)">
                {{ tag }}
              </el-tag>
              <el-input v-if="inputVisible2" ref="InputRef2" v-model="inputValue2" class="ml-1 w-20" size="small" :maxlength="20" show-word-limit
                @keyup.enter="handleInputConfirm2" @blur="handleInputConfirm2" />
              <el-button v-else class="button-new-tag ml-1" size="small" @click="showInput2">
                添加更多关键词+
              </el-button>
              <div class="el-upload__tip">
                填写所销售的产品或提供的服务，最多可添加10项； 详细的产品/服务信息可提升店铺专业度；
                推荐填写8-10项产品/服务信息，帮助卖家快速定位商家。
              </div>
            </el-form-item>
            <el-form-item label="店铺横幅">
              <span>链接打开方式</span>&nbsp;&nbsp;&nbsp;&nbsp;
              <el-radio-group v-model="form.storeBannerOpenType">
                <el-radio :label="true">新窗口打开</el-radio>
                <el-radio :label="false">当前窗口打开</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item style="display: block">
              <el-row>
                <el-col :span="24">
                  <el-upload class="avatar-uploader" :show-file-list="false" :http-request="storeBannerUrlUpload">
                    <template #tip>
                      <div class="el-upload__tip">
                        图片大小支持4096KB，图片尺寸为740*250
                      </div>

                    </template>
                    <el-button type="primary">本地上传</el-button>

                  </el-upload>
                </el-col>
                <el-col :span="24" v-if="form.storeBannerUrl">
                  <p class="close-img" style="width: 100px;height: 100px">
                    <img :src="form.storeBannerUrl" class="avatar" style="width: 100px;height: 100px" />
                    <span class="close" @click="form.storeBannerUrl = ''">
                      <el-icon>
                        <Close />
                      </el-icon>
                    </span>
                  </p>
                </el-col>


              </el-row>

            </el-form-item>
            <el-form-item>
              <el-input v-model="form.storeBannerUrl" v-show="false" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitForm()"> 保存 </el-button>
            </el-form-item>
          </el-form>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { ElInput } from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/shop'
import { ElNotification } from 'element-plus'
import { Plus, Close } from '@element-plus/icons-vue'

// defineOptions({ name: 'AccountInfo' })

// do not use same name with ref
const form: any = ref({
  companyEngName: '',
  storeAd: '',
  storeIntroduce: '',
  companyCnhName: '',
  companyBusinessType: '',
  companyCreateTime: '',
  companyCnhAddress: '',
  companyScale: '',
  storeBuyKeywords: [],
  storeSellKeywords: [],
  storeBannerOpenType: 0
})

/** 初始化 **/
onMounted(async () => {
  let data = await AliExpressApi.getStoreInfo();
  // console.log(data)
  if (data) {
    form.value = data;
  }
  // form.value = await AliExpressApi.getStoreInfo()
  // console.log(form.value.storeBuyKeyword)
  // console.log(form.value.storeBuyKeywords, form.value.storeBuyKeywords.length, form.value.storeBuyKeywords[0])
  if (form.value.storeBuyKeywords.length == 1 && !form.value.storeBuyKeywords[0]) {
    form.value.storeBuyKeywords = [];
  }
  if (form.value.storeSellKeywords.length == 1 && !form.value.storeSellKeywords[0]) {
    form.value.storeSellKeywords = [];
  }
  // form.value.storeBuyKeyword = form.value.storeBuyKeyword.split(',')
  // form.value.storeBuyKeywords = form.value.storeBuyKeywords.split(",");
  // console.log(form.value)
})

// const handleChange = () => {}

const submitForm = async () => {
  console.log('submit!')
  const date = form.value.companyCreateTime;
  // 检查日期是否已经包含时间部分
if (!date.includes(' ')) {
  // 如果不包含时间部分，才添加 " 00:00:00"
  form.value.companyCreateTime = `${date} 00:00:00`;
}
// const date = form.value.companyCreateTime;
// form.value.companyCreateTime = `${date} 00:00:00`;
  await AliExpressApi.sellerCreate(form.value)
  ElNotification({
    title: '成功',
    message: '店铺信息保存成功',
    type: 'success'
  })
}

const inputValue1 = ref('')
const inputValue2 = ref('')
const inputVisible1 = ref(false)
const inputVisible2 = ref(false)
const InputRef1 = ref<InstanceType<typeof ElInput>>()
const InputRef2 = ref<InstanceType<typeof ElInput>>()

const handleClose1 = (tag: string) => {
  form.value.storeBuyKeywords.splice(form.value.storeBuyKeywords.indexOf(tag), 1)
}
const handleClose2 = (tag: string) => {
  form.value.storeSellKeywords.splice(form.value.storeSellKeywords.indexOf(tag), 1)
}

const showInput1 = () => {
  inputVisible1.value = true
  nextTick(() => {
    InputRef1.value!.input!.focus()
  })
}

const showInput2 = () => {
  inputVisible2.value = true
  nextTick(() => {
    InputRef2.value!.input!.focus()
  })
}

const handleInputConfirm1 = () => {
  if (inputValue1.value) {
    form.value.storeBuyKeywords.push(inputValue1.value)
  }
  inputVisible1.value = false
  inputValue1.value = ''
}
const handleInputConfirm2 = () => {
  if (inputValue2.value) {
    form.value.storeSellKeywords.push(inputValue2.value)
  }
  inputVisible2.value = false
  inputValue2.value = ''
}
const submitUpload = async (file) => {
  let data = await AliExpressApi.uploadFile({
    file: file.file,
    path: file.name
  })
  form.value.storeLogoUrl = data.data.url
  // console.log(form)
}
const storeBannerUrlUpload = async (file) => {
  let data = await AliExpressApi.uploadFile({
    file: file.file,
    path: file.name
  })
  form.value.storeBannerUrl = data.data.url
  // console.log(form)
}

</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}

.close-img {
  position: relative;

  .close {
    z-index: 9999;
    width: 20px;
    height: 20px;
    position: absolute;
    top: 0;
    right: 0;
    text-align: center;
    line-height: 20px;
  }

}

.main-content {
  padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;

  .main-content-line {
    margin-bottom: 20px;
    font-weight: 700;
    font-size: 14px;
    display: flex;

    >div:nth-child(1) {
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

.line2 {
  // width: 75vw;
}
</style>
