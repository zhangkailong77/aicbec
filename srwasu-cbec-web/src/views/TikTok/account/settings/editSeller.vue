<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-24 09:14:31
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goPage('/account/settings/qualification?type=Seller')">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Seller qualification</span>
    </div>
    <div class="color-b font-b m-b-20" style="font-size: 28px">Edit</div>

    <el-card shadow="never" class="m-b-30">
      <div class="font-20 color-b font-b m-b-30">Company information</div>
      <div class="font-14 color-b font-b m-b-10">Company registration documents</div>
      <div class="bg-box-c m-b-20">
        <div class="font-14 color-c font-b-500">1. Upload a scanned copy or photos of your company's certificate.</div>
        <div class="font-14 color-c font-b-500">2. Make sure the document is clear and readable.</div>
        <div class="font-14 color-c font-b-500 m-b-10">3. File must not exceed 10 MB and be in JPG, PNG, JPEG, or PDF
          format.</div>
        <div class="flex-box">
          <!-- <div class="pdf-file">
            <img src="@/assets/imgs/tiktok/pdf-warning.png" />
            <div class="flex-box pdf-icon">
              <el-icon color="#fff" class="hover-pointer">
                <View />
              </el-icon>
              <el-icon color="#fff" class="hover-pointer">
                <Delete />
              </el-icon>
            </div>
          </div>

          <div class="flex-box flex-jc-c upload-box">
            <el-icon color="#0000008c" class="m-b-10">
              <Picture />
            </el-icon>
            <div class="font-12 color-b font-b-500">Upload files</div>
            <div class="font-12 color-b font-b-500">(1/3)</div>
          </div> -->

          <el-upload
v-model:file-list="fileList" multiple :limit="3" 
            accept=".JPG, .PNG, .JPEG, .PDF" action="http://192.168.10.166:48080/admin-api/infra/file/upload"
            list-type="picture-card"  :on-preview="lookImg">
            <div class="flex-box flex-jc-c" style="flex-direction: column;">
              <el-icon color="#0000008c" class="m-b-10">
                <Picture />
              </el-icon>
              <div class="font-12 color-b font-b-500">Upload files</div>
              <div class="font-12 color-b font-b-500">({{fileList.length}}/3)</div>
            </div>
          </el-upload>
          <el-dialog v-model="dialogVisible">
            <img w-full :src="dialogImageUrl" alt="Preview Image" style="width: 100%" />
          </el-dialog>
        </div>
      </div>
      <div class="bg-box-b m-b-20 flex-box flex-al-s">
        <el-icon class="m-l-10 m-r-10" color="#3b87f6">
          <WarningFilled />
        </el-icon>
        <div class="font-12 color-b font-b-500">
          Information entered should be exactly the same as the information on the business registration document
          uploaded, including spaces, spelling, uppercase and lowercase letters.
        </div>
      </div>
      <div class="font-14 color-b font-b m-b-10">Company name</div>
      <div class="font-12 color-c font-b m-b-10">Enter company name in full as it appears on the business registration
        document. Example: ABC Company LTD.</div>
      <el-input class="m-b-20" v-model="companyName" maxlength="100" show-word-limit />
      <div class="flex-box">
        <div class="" style="width: 50%">
          <div class="font-14 color-b font-b m-b-10">Expiration date</div>
          <div class="flex-box">
            <el-date-picker
style="flex: 1" v-model="timePicker" type="date" placeholder="Select date" :editable="false"
              clearable :disabled="alwaysValid" :disabled-date="disabledDate" format="DD/MM/YYYY"
              value-format="YYYY-MM-DD hh:mm:ss" />

            <el-checkbox class="m-l-10" v-model="alwaysValid" label="Always valid" />
          </div>
        </div>
        <div class="m-l-20" style="flex: 1">
          <div class="font-14 color-b font-b m-b-10">Business type</div>
          <el-select disabled placeholder="Corporate" style="width: 100%">
            <el-option label="Corporate" value="Corporate" />
          </el-select>
        </div>
      </div>
    </el-card>

    <div class="flex-box flex-jc-e">
      <el-button color="#eee" @click="goPage('/account/settings/qualification?type=Seller')">Cancel</el-button>
      <el-button color="#009995" :disabled="!(fileList.length && companyName && timePicker)" @click="submit">Submit</el-button>
    </div>

  </div>
</template>

<script lang="ts" setup>
import { addSeller, reqSellerPage, updateSeller } from '@/api/tiktok/account'
import { url } from 'inspector';
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()

onMounted(() => {
  getSeller()
})

let companyId = ref('')
const getSeller = async () => {
  const data = {
    pageNo: 1,
    pageSize: 10,
  }
  const res = await reqSellerPage(data)
  if(res.list && res.list.length) {
    const info = res.list[0]
    companyId.value = info.id
    companyName.value = info.companyName
    timePicker.value = info.endTime
    const imglist = info.imgs.split(',')
    fileList.value = imglist.map(item => { return { url: item } })
  }
}

const fileList = ref([])
const dialogImageUrl = ref('')
const dialogVisible = ref(false)

const lookImg = (file) => {
  dialogImageUrl.value = file.url!
  dialogVisible.value = true
}

let companyName = ref('')

let timePicker = ref('')
//时间选择器禁用
const disabledDate = (datetime) => {
  const date = +new Date(datetime)
  const newDate = +new Date()
  if (date < newDate) {
    return true
  } else {
    return false
  }
}

let alwaysValid = ref(false)

const submit = async () => {
  const imgs = fileList.value.map((item :any) => {
    return item.response ? item.response.data : item.url
  })
  const data:any = {
    companyName: companyName.value,
    endTime: timePicker.value,
    imgs: imgs.join(','),
    number: '公司注册号码',
  }
  if(companyId.value) {
    data.id = companyId.value
    await updateSeller(data)
  }else {
    await addSeller(data)
  }
  goPage('/account/settings/qualification?type=Seller')
}

const goPage = (path) => {
  $router.push(path)
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.bg-box-c {
  padding: 10px;
  background-color: #f5f5f5;
  border-radius: 5px;
}

.bg-box-b {
  padding: 10px;
  background-color: #e1ecfe;
  border-radius: 5px;
}

.pdf-file {
  position: relative;
  display: flex;
  width: 130px;
  height: 130px;
  margin-right: 20px;
  overflow: hidden;
  background-color: #fff;
  border: 1px solid #ccc;
  border-radius: 5px;
  align-items: center;
  justify-content: center;

  &:hover {
    &::after {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background-color: #1f223190;
      content: '';
    }
  }

  .pdf-icon {
    position: absolute;
    top: 50%;
    left: 50%;
    z-index: 2;
    display: flex;
    width: 100%;
    transform: translate(-50%, -50%);
    justify-content: space-around;
  }

  img {
    width: 38px;
    height: 50px;
  }
}

.upload-box {
  width: 130px;
  height: 130px;
  margin-right: 20px;
  cursor: pointer;
  background-color: #fff;
  border: 1px dashed #f5f5f5;
  border-radius: 5px;
  flex-direction: column;

  &:hover {
    border-color: #009995;
  }
}
</style>
