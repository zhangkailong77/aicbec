<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-02-23 09:50:09
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-05 09:51:11
 * @FilePath: notice.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>通知公告</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <!-- <div class="box" :style="'height:' + viewportHeight + 'px'"> -->
    <div class="box">
      <div>
        <el-input v-model="queryParams.name" class="input" size="large" placeholder="请输入标题名称" />
        <el-date-picker v-model="queryParams.createTime" size="large" type="datetime" placeholder="请选择发布时间" format="YYYY-MM-DD HH:mm:ss" date-format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
        <el-button type="primary" size="large" @click="getList">查询</el-button>
        <el-button type="primary" size="large" class="elbutton" :icon="MessageBox" @click="releaseNotice">发布通知</el-button>
      </div>
      <el-table :data="list" class="el-table" :border="true" style="width: 100%">
        <el-table-column label="序号" type="index" :index="indexMethod" width="150" />
        <el-table-column prop="name" label="通知标题" style="flex: 1" />
        <el-table-column prop="createTime" label="发布时间" width="400" />
        <el-table-column label="操作" width="250">
          <template #default="scope">
            <div class="operate">
              <div class="div" @click="edit(scope.row)">编辑</div>
              <div class="div del" @click="deletes(scope.row)">删除</div>
            </div>
          </template>
        </el-table-column>
      </el-table>
      <div class="elPagination">
        <!-- 分页 -->
        <Pagination :total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize" layout="prev, pager, next, jumper, ->, total" @pagination="getList" />
      </div>
    </div>
    <!-- 发布通知 -->
    <el-dialog v-model="visible" title="发布通知" class="el-dialogs" width="35%" style="border-radius: 20px" top="5%" :z-index="3" :before-close="handleClose">
      <div class="eldialog-box">
        <div class="eldialog-box-line">
          <span class="span">标题：</span>
          <el-input v-model="title" placeholder="请输入标题" />
        </div>
        <div class="eldialog-box-line1">
          <span class="span">封面：&nbsp;&nbsp;&nbsp;</span>
          <!-- <el-input v-model="title" placeholder="请输入标题" /> -->
          <el-upload :show-file-list="false" :http-request="storeBannerUrlUpload">
            <template #tip>
              <!-- <div class="el-upload__tip">
                  图片大小支持4096KB，图片尺寸为740*250
                </div> -->
            </template>
            <img v-if="imgs" :src="imgs" class="avatar" style="width: 2
              00;height: 200px" />
            <br />
            <el-button type="primary">本地上传</el-button>
          </el-upload>
        </div>
        <div class="eldialog-box-line1">
          <span class="span">内容：</span>
          <div class="eldialog-box-div">
            <TinymceEditor :value="content" @update:value="updateContent" :toolbar="editorToolbar" ref="tinymceRef" />
          </div>
        </div>
        <div class="el-dialog-foter">
          <div @click="cancel">取消</div>
          <div @click="confirm">提交</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>
<script lang="ts" setup>
import { MessageBox, ArrowRight } from '@element-plus/icons-vue'
import TinymceEditor from "@/components/TinymceEditor/index.vue"
import { ElMessage, ElMessageBox, ElButton } from 'element-plus'
import * as BannerApi from '@/api/manage/notice'

// const viewportHeight = window.innerHeight - 150;
// const noticeName = ref(); //通知标题
// const releaseDate = ref(''); //发布时间
// const defaultTime = new Date(2000, 1, 1, 12, 0, 0)
// const currentPage3 = ref(1);
// const pageSize3 = ref(100);
// const small = ref(false);
// const background = ref(false);
// const disabled = ref(false);
const visible = ref(false)
const content = ref('');
const title = ref('');
const imgs = ref('');
const id = ref();

const indexMethod = (index: number) => {
  return index + 1
}

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: "",
  createTime: "",
})
/** 查询列表 */
const getList = async () => {
  console.log(queryParams.createTime)
  loading.value = true
  try {
    const data = await BannerApi.getNoticesPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

//查询
const handleClose = () => {
  cancel();
}

//发布通知
const releaseNotice = () => {
  visible.value = true
  id.value = null;
  imgs.value = ''
}

const editorToolbar = [
  'undo redo codesample bold italic underline strikethrough link alignleft aligncenter alignright alignjustify',
  'bullist numlist outdent indent removeformat forecolor backcolor |formatselect fontselect fontsizeselect image'
]

const updateContent = (v: string) => {
  content.value = v
}

// const tinymceRef = ref<any>(null)
// const insertContent = (content) => {
//   content = '<div style="padding: 8px 0; border-bottom: 1px solid #ddd;" data-mce-style="padding: 8px 0; border-bottom: 1px solid #ddd;" contenteditable="false"><span style="background-color: #ddd; pointer-events: none; color: #333; font-weight: bold; padding: 8px 10px; line-height: 12px;" data-mce-style="background-color: #ddd; pointer-events: none; color: #333; font-weight: bold; padding: 8px 10px; line-height: 12px;" contenteditable="false">' + content + '</span></div>'
//   tinymceRef.value.insert(content)
// }

//分页
// const handleSizeChange = (val: number) => {
//   console.log(`${val} items per page`)
// }
// const handleCurrentChange = (val: number) => {
//   console.log(`current page: ${val}`)
// }

//发布通知取消
const cancel = () => {
  visible.value = false
  title.value = "";
  content.value = "";
}

//发布通知提交
const confirm = async () => {
  if (!title.value) {
    ElMessage({
      message: '请输入标题',
      type: 'warning',
    })
    return;
  }
  if (!content.value) {
    ElMessage({
      message: '请输入内容',
      type: 'warning',
    })
    return;
  }
  if (!imgs.value) {
    ElMessage({
      message: '请选择封面',
      type: 'warning',
    })
    return;
  }
  console.log(title.value)
  console.log(content.value)
  console.log(id.value)

  if (id.value) {
    await BannerApi.updateNotices({
      id: id.value,
      name: title.value,
      content: content.value,
      imgs: imgs.value,
    });
    ElMessage.success('修改成功')
  }
  else {
    await BannerApi.createNotices({
      name: title.value,
      content: content.value,
      imgs: imgs.value,
    });
    ElMessage.success('发布成功')
  }
  cancel();
  getList();
}

//编辑
const edit = async (e) => {
  visible.value = true
  let data = await BannerApi.getNotices(e.id);
  console.log(data, data.name, data.content)
  title.value = data.name;
  content.value = data.content;
  id.value = data.id;
  imgs.value = data.imgs;
}

//删除
const deletes = (e) => {
  ElMessageBox.confirm('是否确认删除此数据', '删除', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    BannerApi.deleteNotices(e.id).then(() => {

      ElMessage.success('删除成功')
      getList();

    })
  }).catch(() => {
    console.log('取消删除')
  })
}


const storeBannerUrlUpload = async (file) => {
  let data = await BannerApi.uploadFiles({
    file: file.file,
    path: file.name
  })
  imgs.value = data.data.url
  // console.log(form)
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
  padding: 20px;
  margin-top: 6px;
  background: #fff;
  border-radius: 0 8px 8px;
  box-shadow: 4px 5px 16px 0 rgb(0 0 0 / 4%);
  box-sizing: border-box;
}

.box .input {
  width: 280px;
  margin-right: 10px;
}

.box ::v-deep .el-button--primary {
  color: #fff;
  background: #2742AC;
}

.box ::v-deep .elbutton {
  border-color: #2742AC;
}

.box ::v-deep .el-tooltip__trigger {
  margin-right: 10px;
}

.box .el-table {
  margin-top: 20px;
}

.box .el-table ::v-deep .operate {
  display: flex;
}

.box .el-table ::v-deep .operate .div {
  margin-right: 20px;
  color: #2742AC;
  cursor: pointer;
}

.box .el-table ::v-deep .operate .del {
  color: #E53838;
}

.elPagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.eldialog-box {
  padding: 0 100px;
}

.eldialog-box-line {
  display: flex;
  align-items: center;
}

.eldialog-box-line .span,
.eldialog-box-line1 .span {
  display: inline-block;
  width: 100px;
  text-align: right;
}

.eldialog-box-line .span::before,
.eldialog-box-line1 .span::before {
  color: red;
  content: '*';
}

.eldialog-box-line1 {
  display: flex;
  margin-top: 20px;
}

.eldialog-box-div {
  width: 100%;
}

.el-dialog-foter {
  display: flex;
  justify-content: center;
  margin-top: 40px;
}

.el-dialog-foter>div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  cursor: pointer;
}

.el-dialog-foter>div:first-child {
  margin-right: 20px;
  background: #FFF;
  border: 1px solid #DDD;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(159 178 233 / 10%), 0 1px 2px 0 rgb(159 178 233 / 10%), 1px 3px 3px 0 rgb(159 178 233 / 9%), 2px 7px 4px 0 rgb(159 178 233 / 5%), 3px 12px 5px 0 rgb(159 178 233 / 1%), 4px 19px 5px 0 rgb(159 178 233 / 0%);
}

.el-dialog-foter>div:last-child {
  color: #fff;
  background: #2742AC;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(60 108 254 / 10%), 0 1px 1px 0 rgb(60 108 254 / 10%), 0 2px 2px 0 rgb(60 108 254 / 9%), 0 5px 3px 0 rgb(60 108 254 / 5%), 0 8px 3px 0 rgb(60 108 254 / 1%), 0 13px 4px 0 rgb(60 108 254 / 0%);
}

:seep(.el-overlay) {
  z-index: auto;
}

:deep(.el-upload) {
  display: block;
}
</style>
