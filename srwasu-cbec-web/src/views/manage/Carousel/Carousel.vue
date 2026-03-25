<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>banner管理</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="box" :style="'min-height:' + viewportHeight + 'px'">
      <el-button type="primary" size="large" :icon="Plus" @click="addImg">添加图片</el-button>
      <div class="img-box">
        <div class="banner-div" v-if="bannerFlag">
          <el-upload
class="avatar-uploader" action="#" :http-request="submitUpload" accept=".jpg,.png"
            :show-file-list="false" :before-upload="beforeAvatarUpload">
            <img v-if="imageUrl" :src="imageUrl" class="avatar" />
            <el-icon class="avatar-uploader-icon">
              <Plus />
              <span>点击上传banner图片</span>
            </el-icon>
          </el-upload>
        </div>
        <div
class="div-img" v-for="(item, index) in imgList" :key="index" @mouseover="handleMouseOver(index)"
          @mouseout="handleMouseOut(index)">
          <img class="img" :src="item.url" />
          <div class="del-box" :class="showDeleteButton[index] ? 'show' : ''" @click="deleteImg(index, item.id)">
            <img class="del-img" src="@/assets/imgs/del.png" />
            <span>删除</span>
          </div>
        </div>
      </div>
    </div>
    <!-- <div class="foter">
      <div @click="release">发布</div>
    </div> -->

    <el-dialog class="eldialog" v-model="dialogVisible" width="500" :before-close="handleClose">
      <div class="eldialog-header">
        <img src="@/assets/imgs/success.png" />
        <div class="eldiv">
          <span class="span-tit">发布成功</span>
          <span class="span-txt">banner图片已发布</span>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>
<script lang="ts" setup>
import { ElMessage, ElMessageBox,ElLoading,UploadProps, Action } from 'element-plus'
import { Plus,ArrowRight } from '@element-plus/icons-vue'

import * as BannerApi from '@/api/manage/banner'

const viewportHeight = window.innerHeight - 300;
const imageUrl = ref('')
const bannerFlag = ref(false)

const imgList: any = ref([])

const showDeleteButton = ref(Array(imgList.value.length).fill(false));

//鼠标悬停显示删除按钮
const handleMouseOver = (index) => {
  showDeleteButton.value[index] = true;
}

//鼠标离开隐藏删除按钮
const handleMouseOut = (index) => {
  showDeleteButton.value[index] = false;
}

//删除banner
const deleteImg = async (index, id) => {
  // 在这里处理删除图片的逻辑
  // imgList.value.splice(index, 1);
  // showDeleteButton.value.splice(index, 1);
  // console.log(id)
  ElMessageBox.confirm('是否确定删除此图片？', '删除', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    if (!id) {
      imgList.value.splice(index, 1);
      showDeleteButton.value.splice(index, 1);
    }
    else {
      BannerApi.deleteBanner(id).then(() => {
        imgList.value.splice(index, 1);
        showDeleteButton.value.splice(index, 1);
        ElMessage.success('删除成功')
        // getList();
      })
    }
  }).catch(() => {
    console.log('取消删除')
  })
};

//添加图片
const addImg = () => {
  bannerFlag.value = true
}

const submitUpload = async (file) => {
  console.log(file)
  const loading = ElLoading.service({
    lock: true,
    text: '上传中...',
    background: 'rgba(0, 0, 0, 0.7)',
  })


  if (file.data) {
    // delImgFun(file.data)
  }
  let data = await BannerApi.uploadFile({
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
  // imageUrl.value = data.data.url;
  console.log(data.data.url)

  await BannerApi.createBanner({
    url: data.data.url
  })
  bannerFlag.value = false;
  ElMessage.success('发布成功')
  getList()

  // ElMessageBox.alert('banner图片已发布', '发布成功', {
  //   // if you want to disable its autofocus
  //   // autofocus: false,
  //   confirmButtonText: '关闭',
  //   callback: () => {
  //     getList()
  //   },
  // })
  // imgList.value.unshift({
  //   url: data.data.url
  // })
  // imageUrl.value = data.data.url;

  // imageUrls.value[file.data.id - 1] = data.data.url;

  // let d: any = {
  // id: file.data.id,
  // url: data.data.url,
  // fileId: data.data.id
  // }
  // ruleForm.imgList.push(imageUrls.value.join(','))
  // console.log(imgList.value)
  // onClickOutside1();
}

// const handleAvatarSuccess: UploadProps['onSuccess'] = (
//   response,
//   uploadFile
// ) => {
//   imageUrl.value = URL.createObjectURL(uploadFile.raw!)
// }

const beforeAvatarUpload: UploadProps['beforeUpload'] = (rawFile) => {
  if (rawFile.type !== 'image/jpg') {
    // ElMessage.error('Avatar picture must be JPG format!')
    // return false
  } else if (rawFile.size / 1024 / 1024 > 2) {
    ElMessage.error('Avatar picture size can not exceed 2MB!')
    return false
  }
  return true
}


const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
})
/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await BannerApi.getBannerPage(queryParams)
    list.value = data.list
    imgList.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const dialogVisible = ref(false)

//发布
const release = async () => {
  // if (!bannerFlag.value) {
  //   ElMessage.error('请上传需要发布的图片')
  // }
  if (imgList.value[0].id) return;
  await BannerApi.createBanner(imgList.value[0])

  ElMessageBox.alert('banner图片已发布', '发布成功', {
    // if you want to disable its autofocus
    // autofocus: false,
    confirmButtonText: '关闭',
    callback: () => {
      getList()
    },
  })
  // bannerFlag.value = false
  // dialogVisible.value = true
}
const handleClose = () => {
  dialogVisible.value = false;
}


</script>

<style scoped>
.wrap {
  padding: 10px 20px;
}

.header {
  display: flex;
  font-size: 14px;
  color: #909399;
}

.header .arrow {
  margin: 0 5px;
}

.header span:last-child {
  color: #131414;
}

.box {
  height: auto;
  padding: 20px;
  margin-top: 6px;
  background: #fff;
  border-radius: 0 8px 8px;
  box-shadow: 4px 5px 16px 0 rgb(0 0 0 / 4%);
  box-sizing: border-box;
}

.box ::v-deep .el-button--primary {
  color: #fff;
  background: #2742AC;
}

.img-box {
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
}

.div-img {
  position: relative;
  width: 49%;
  height: 220px;
  margin-top: 25px;
  overflow: hidden;
  cursor: pointer;
  border-radius: 8px;
}

.del-box {
  position: absolute;
  top: 0;
  right: -80px;
  display: flex;
  width: 80px;
  height: 100%;
  cursor: pointer;
  background: #D82323;
  border-radius: 8px;
  transition: .5s;
  user-select: none;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.show {
  right: 0;
  transition: .5s;
}

.del-img {
  width: 24px;
  height: 24px;
}

.del-box span {
  margin-top: 7px;
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 20px;
  color: #FFF;
}

.box .img {
  width: 100%;
  height: 100%;
}

.foter {
  display: flex;
  width: 100%;
  height: 111px;
  margin-top: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 4px 5px 16px 0 rgb(0 0 0 / 4%);
  align-items: center;
  justify-content: center;
}

.foter>div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  color: #fff;
  text-align: center;
  cursor: pointer;
  background: #2742AC;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(60 108 254 / 10%), 0 1px 1px 0 rgb(60 108 254 / 10%), 0 2px 2px 0 rgb(60 108 254 / 9%), 0 5px 3px 0 rgb(60 108 254 / 5%), 0 8px 3px 0 rgb(60 108 254 / 1%), 0 13px 4px 0 rgb(60 108 254 / 0%);
}

.banner-div {
  width: 49%;
  margin-top: 25px;
}

.banner-div ::v-deep .el-upload {
  width: 100% !important;
}

.banner-div ::v-deep .el-upload .el-icon {
  display: flex;
  font-style: normal;
  flex-direction: column;
}

.banner-div ::v-deep .el-upload .el-icon>span {
  font-family: "PingFang SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 20px;
  color: rgb(0 0 0 / 40%);
}

.avatar-uploader .el-upload {
  position: relative;
  overflow: hidden;
  cursor: pointer;
  border-radius: 6px;
}

.avatar-uploader .el-upload:hover {
  border-color: #b8b5b5;
}

.el-icon.avatar-uploader-icon {
  width: 100%;
  height: 220px;
  font-size: 28px;
  color: #8c939d;
  text-align: center;
  border: 1px dashed #b8b5b5;
}

.eldialog-header {
  display: flex;
  align-items: flex-start;
}

.eldialog-header .img {
  width: 21px;
  height: 21px;
}

.eldialog-header .eldiv {
  display: flex;
  flex-direction: column;
  margin: 5px 0 0 10px;
}

.eldialog-header .eldiv>.span-tit {
  font-family: "PingFang SC";
  font-size: 16px;
  font-weight: 600;
  line-height: 24px;
  color: rgb(0 0 0 / 90%);
}

.eldialog-header .eldiv>.span-txt {
  margin-top: 8px;
  font-family: "PingFang SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 22px;
  color: rgb(0 0 0 / 60%);
}
</style>
