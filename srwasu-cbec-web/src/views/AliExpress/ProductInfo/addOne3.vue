<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-02-04 14:46:23
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName" style="align-items: flex-start">
      <span class="EngRight">产品视频：</span>
      <div class="msDescribe">
        <div class="Mswords">
          使用视频介绍产品功能或使用方法。建议视频大小不超过3MB，
          画面长宽比16：9，暂不支持wmv、H265格式。产品上架后展示，展示位置为详细描述顶部。
        </div>
      </div>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <!-- <el-button type="primary">本地视频上传</el-button> -->
      <!-- <el-button type="primary">本地上传</el-button> -->
      <el-upload
v-model:file-list="fileVideo" :before-upload="beforeUpload" :on-exceed="handleExceed" :data="{ id: 2 }"
        :limit="1" class="upload-demo" action="#" :http-request="submitUpload" list-type="picture" ref="upload"
        :show-file-list="false" accept=".mp4">
        <el-button type="primary">本地视频上传</el-button>
      </el-upload>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <!-- <el-button type="primary">视频封面图上传</el-button> -->
      <el-upload
v-model:file-list="fileImg" :before-upload="beforeUpload" :on-exceed="handleExceed1" :data="{ id: 1 }"
        :limit="1" class="upload-demo" action="#" :http-request="submitUpload" list-type="picture" ref="upload1"
        :show-file-list="false" accept=".jpg,.png">
        <el-button type="primary">视频封面图上传</el-button>
      </el-upload>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <img class="fileImgStr" :src="fileImgStr" v-show="fileImgStr" />
      <video class="fileVideoStr" :src="fileVideoStr" v-show="fileVideoStr" controls autoplay></video>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { ElMessage, genFileId } from 'element-plus'
import type { UploadInstance, UploadProps, UploadRawFile, UploadUserFile } from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/product'
import { ElLoading } from 'element-plus'

defineOptions({ name: 'ProductAddOneSubThree' })

const upload = ref<UploadInstance>()
const upload1 = ref<UploadInstance>()

const fileImg: any = ref<UploadUserFile[]>([]);
const fileVideo: any = ref<UploadUserFile[]>([]);

const fileImgStr: any = ref();
const fileVideoStr: any = ref();

const beforeUpload = async (file) => {
  const isLt2M = file.size / 1024 / 1024 < 3;
  if (!isLt2M) {
    ElMessage.error('上传文件大小大小不能超过 3MB!')
    return isLt2M;
  }
  return true;
}

const handleExceed: UploadProps['onExceed'] = (files) => {
  upload.value!.clearFiles()
  const file = files[0] as UploadRawFile
  file.uid = genFileId()
  upload.value!.handleStart(file)
  upload.value?.submit();
}

const handleExceed1: UploadProps['onExceed'] = (files) => {
  upload1.value!.clearFiles()
  const file = files[0] as UploadRawFile
  file.uid = genFileId()
  upload1.value!.handleStart(file)
  upload1.value?.submit();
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

  console.log(fileImg.value)
  let d: any = {
    url: data.data.url,
    fileId: data.data.id
  }
  // from.imgStr.push(d)
  console.log(d)
  if (file.data.id == 1) {
    fileImgStr.value = d.url;
  }
  if (file.data.id == 2) {
    fileVideoStr.value = d.url;
  }
}

defineExpose({
  fileImgStr,
  fileVideoStr
})
</script>

<style scoped lang="less">
.pro-content {
  padding: 20px;

  .EngName {
    display: flex;
    align-items: center;
    margin-bottom: 20px;
    font-size: 13px;

    .EngRight {
      font-size: 13px;
      width: 150px;
      min-width: 150px;
      text-align: right;

      >span {
        color: red;
      }
    }

    .tips {
      color: #000;
      opacity: 0.7;
      font-size: 12px;
      margin-left: 10px;
    }

    .msDescribe {
      width: 60%;
      padding-left: 10px;
      font-size: 12px;
    }
  }
}

.mg-l-20 {
  margin-left: 20px;
}

.fileImgStr {
  width: 100px;
  height: 100px;
  margin-right: 10px;
}

.fileVideoStr {
  max-width: 200px;
  max-height: 200px;
}
</style>
