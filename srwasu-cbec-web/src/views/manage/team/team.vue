<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>参赛团队管理</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <!-- <div class="box" :style="'height:' + viewportHeight + 'px'"> -->
    <div class="box">
      <div>
        <el-input
          v-model="queryParams.name"
          class="input"
          size="large"
          placeholder="请输入团队名称"
        />
        <el-select
          v-model="queryParams.province"
          class="m-2 input"
          placeholder="请选择省份"
          size="large"
          style="width: 240px"
        >
          <el-option
            v-for="item in provinces"
            :key="item.label"
            :label="item.label"
            :value="item.label"
          />
        </el-select>
        <el-button type="primary" size="large" @click="getList">查询</el-button>
        <el-button type="primary" size="large" :icon="Plus" @click="addTeam">添加团队</el-button>
        <el-button size="large" class="elbutton" :icon="DocumentAdd" @click="batchAddTeam"
          >批量添加团队</el-button
        >
      </div>
      <el-table :data="list" class="el-table" :border="true" style="width: 100%">
        <el-table-column type="selection" width="55" />
        <el-table-column label="序号" type="index" :index="indexMethod" width="100" />
        <el-table-column prop="name" label="团队名称" style="flex: 1" />
        <el-table-column prop="school" label="学校" style="flex: 1" />
        <el-table-column prop="province" label="所属省份" style="flex: 1" />
        <el-table-column prop="tel" label="指导教师" style="flex: 1">
          <template #default="scope">
            <div class="operate" v-for="item in scope.row.teachers" :key="item.id">
              {{ item.name }}
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="location" label="参赛队员" style="flex: 1">
          <template #default="scope">
            <div class="operate" v-for="item in scope.row.teamMenbers" :key="item.id">
              {{ item.nickname }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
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
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total"
          @pagination="getList"
        />
      </div>
    </div>
    <!-- 添加团队, 编辑团队弹窗 -->
    <el-dialog
      v-model="visible"
      :title="eldialogTitlt"
      class="el-dialogs"
      width="40%"
      style="border-radius: 20px"
      top="5%"
      :before-close="handleClose"
    >
      <div class="el-dialog-box">
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">团队名称：</span>
            <el-input v-model="form.name" class="input" size="large" placeholder="请输入团队名称" />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span">学校：</span>
            <el-input v-model="form.school" class="input" size="large" placeholder="请输入学校" />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">所属省份：</span>
            <el-select
              v-model="form.province"
              class="m-2 input"
              placeholder="请选择省份"
              size="large"
            >
              <el-option
                v-for="item in provinces"
                :key="item.label"
                :label="item.label"
                :value="item.label"
              />
            </el-select>
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span">团队学历：</span>
            <el-select
              v-model="form.degree"
              class="m-2 input"
              placeholder="请选择学历"
              size="large"
            >
              <el-option
                v-for="(item, index) in degrees"
                :key="index"
                :label="item"
                :value="item"
              />
            </el-select>
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span span1">指导老师一：</span>
            <el-input
              v-model="form.teachers[0].name"
              class="input"
              size="large"
              placeholder="请输入姓名"
            />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span span1">职务：</span>
            <el-input
              v-model="form.teachers[0].job"
              class="input"
              size="large"
              placeholder="请输入指导老师职务"
            />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span span1">联系方式：</span>
            <el-input
              v-model="form.teachers[0].phone"
              class="input"
              size="large"
              placeholder="请输入联系方式"
            />
          </div>
          <div class="el-dialog-box-line-div"> </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span span1">指导老师二：</span>
            <el-input
              v-model="form.teachers[1].name"
              class="input"
              size="large"
              placeholder="请输入姓名"
            />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span span1">职务：</span>
            <el-input
              v-model="form.teachers[1].job"
              class="input"
              size="large"
              placeholder="请输入指导老师职务"
            />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span span1">联系方式：</span>
            <el-input
              v-model="form.teachers[1].phone"
              class="input"
              size="large"
              placeholder="请输入联系方式"
            />
          </div>
          <div class="el-dialog-box-line-div"> </div>
        </div>
        <div class="el-dialog-box-line1">
          <div class="el-dialog-box-line-div">
            <span class="span">队员信息：</span>
            <el-table :data="form.teamMenbers" :border="true">
              <el-table-column prop="type" label="队长">
                <template #default="scope">
                  <div class="operate">
                    <el-switch
                      v-model="scope.row.type"
                      class="ml-2"
                      inline-prompt
                      :active-value="1"
                      :inactive-value="0"
                      :before-change="beforeChange"
                      style="

--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                      active-text="Y"
                      inactive-text="N"
                    />
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="name" label="姓名">
                <template #default="scope">
                  <div class="operate">
                    <el-input
                      :autosize="true"
                      v-model="scope.row.nickname"
                      placeholder="请输入姓名"
                    />
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="grade" label="班级">
                <template #default="scope">
                  <div class="operate">
                    <el-input
                      :autosize="true"
                      v-model="scope.row.classes"
                      placeholder="请输入班级"
                    />
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="tel" label="联系方式">
                <template #default="scope">
                  <div class="operate">
                    <el-input
                      :autosize="true"
                      v-model="scope.row.phone"
                      placeholder="请输入联系方式"
                    />
                  </div>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
        <div class="el-dialog-foter">
          <div @click="cancel">取消</div>
          <!-- <div @click="confirm" v-if="confirmFlag">提交</div> -->
          <div @click="confirm">提交</div>
        </div>
      </div>
    </el-dialog>
    <!-- 批量添加团队弹窗 -->
    <el-dialog
      v-model="batchVisible"
      title="批量添加团队"
      class="el-dialogs"
      width="30%"
      style="border-radius: 20px"
      top="5%"
      :before-close="batchCancel"
    >
      <div class="elUpload">
        <p><el-link type="primary" @click="downloadTeams">上传模板下载</el-link></p>
        <div v-if="uploadFlag">
          <el-upload
            class="upload-demo"
            drag
            action="#"
            :limit="1"
            :http-request="submitUpload"
            accept=".xlsx,.xls"
          >
            <el-icon class="el-icon--upload"><upload-filled /></el-icon>
            <div class="el-upload__text"> <em>点击上传</em> / 拖拽到此区域 </div>
            <template #tip>
              <div class="el-upload__tip"> 上传Excel文件可直接批量添加团队信息 </div>
            </template>
          </el-upload>
        </div>
        <div v-if="!uploadFlag">
          <div class="elUpload-div">
            <div>
              <div class="fileName">
                {{ fileObj.name }}
                <img class="imgs" src="@/assets/imgs/success.png" />
              </div>
              <div class="fileSize">文件大小: {{ fileObj.size }}k</div>
              <div class="fileDate">上传日期: {{ formatDate(fileObj.lastModifiedDate) }}</div>
            </div>
            <div class="elUpload-foter">
              <el-upload class="upload-demo" action="#" :http-request="submitUpload">
                <div>重新上传</div>
              </el-upload>
              <div class="fileDel" @click="delefile">删除</div>
            </div>
          </div>
          上传ECEL文件可直接批量添加团队信息
        </div>
        <div class="el-dialog-foter">
          <div @click="batchCancel">取消</div>
          <div @click="batchConfirm">提交</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>
<script lang="ts" setup>
import { Plus, DocumentAdd, UploadFilled, ArrowRight } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, ElButton, ElLoading } from 'element-plus'
import * as BannerApi from '@/api/manage/team'
import download from '@/utils/download'
import { formatDate } from '@/utils/formatTime'
import provinces from '../province'

// const viewportHeight = window.innerHeight - 150;

// const teamName = ref(); //团队名称
// const province = ref(); //省份
// const currentPage3 = ref(1);
// const pageSize3 = ref(100);
// const small = ref(false);
// const background = ref(false);
// const disabled = ref(false);
// const hrefStr = ref("");

const visible = ref(false) //添加团队,编辑团队弹窗
const eldialogTitlt = ref('')
const confirmFlag = ref(false)
// 学历
const degrees = ['本科', '高职', '中职', '留学生']
const downloadTeams = async () => {
  let data = await BannerApi.downloadTeams()
  download.excel(data, '团队模板.xlsx')
}

let form = reactive({
  id: '',
  name: '',
  school: '',
  province: '',
  degree: '',
  teachers: [
    {
      name: '',
      phone: '',
      job: ''
    },
    {
      name: '',
      phone: '',
      job: ''
    }
  ],
  teamMenbers: [
    {
      nickname: '',
      phone: '',
      classes: '',
      type: 0
    },
    {
      nickname: '',
      phone: '',
      classes: '',
      type: 0
    },
    {
      nickname: '',
      phone: '',
      classes: '',
      type: 0
    },
    {
      nickname: '',
      phone: '',
      classes: '',
      type: 0
    },
    {
      nickname: '',
      phone: '',
      classes: '',
      type: 0
    }
  ]
})

// const teamMingc = ref(); //添加团队团队名称
// const school = ref(); //添加团队学校
// const instructor1 = ref(); //添加团队指导老师1
// const duties1 = ref(); //添加团队指导老师1职务
// const tel1 = ref(); //添加团队指导老师1联系方式
// const instructor2 = ref(); //添加团队指导老师2
// const duties2 = ref(); //添加团队指导老师2职务
// const tel2 = ref(); //添加团队指导老师2联系方式
const batchVisible = ref(false) //批量添加团队弹窗
const fileObj: any = ref({})
const uploadFlag = ref(true)

const indexMethod = (index: number) => {
  return index + 1
}

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: '',
  province: ''
})
/** 查询列表 */
const getList = async () => {
  // console.log(queryParams.createTime)
  loading.value = true
  try {
    const data = await BannerApi.getTeamsPage(queryParams)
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

// const tableData1 = [{
//   name: '', //姓名
//   grade: '', //班级
//   tel: '', //联系方式
// }, {
//   name: '',
//   grade: '',
//   tel: '',
// }, {
//   name: '',
//   grade: '',
//   tel: '',
// }]

const handleClose = () => {
  cancel()
}

//添加团队
const addTeam = () => {
  visible.value = true
  eldialogTitlt.value = '添加团队'
  confirmFlag.value = true
}

//批量添加团队
const batchAddTeam = () => {
  batchVisible.value = true
}

const submitUpload = async (data) => {
  // console.log(data)
  fileObj.value = data.file
  console.log(fileObj.value)
  uploadFlag.value = false
}

//编辑团队
const edit = async (e) => {
  visible.value = true
  eldialogTitlt.value = '编辑团队'
  confirmFlag.value = false

  let data = await BannerApi.getTeams(e.id)
  console.log(data, data.name, data.content)

  form.id = data.id
  form.name = data.name
  form.province = data.province
  form.school = data.school
  form.degree = data.degree
  if (data.teachers.length > 0) {
    form.teachers[0].name = data.teachers[0].name
    form.teachers[0].phone = data.teachers[0].phone
    form.teachers[0].job = data.teachers[0].job
  }
  if (data.teachers.length > 1) {
    form.teachers[1].name = data.teachers[1].name
    form.teachers[1].phone = data.teachers[1].phone
    form.teachers[1].job = data.teachers[1].job
  }

  for (let i = 0; i < data.teamMenbers.length; i++) {
    form.teamMenbers[i].nickname = data.teamMenbers[i].nickname
    form.teamMenbers[i].phone = data.teamMenbers[i].phone
    form.teamMenbers[i].classes = data.teamMenbers[i].classes
    form.teamMenbers[i].type = data.teamMenbers[i].type
  }
}

//删除
const deletes = (e) => {
  ElMessageBox.confirm('是否确认删除此数据', '删除', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      BannerApi.deleteTeams(e.id).then(() => {
        ElMessage.success('删除成功')
        getList()
      })
    })
    .catch(() => {
      console.log('取消删除')
    })
}

//取消
const cancel = () => {
  visible.value = false

  setTimeout(() => {
    form = reactive({
      id: '',
      name: '',
      school: '',
      province: '',
      teachers: [
        {
          name: '',
          phone: '',
          job: ''
        },
        {
          name: '',
          phone: '',
          job: ''
        }
      ],
      teamMenbers: [
        {
          nickname: '',
          phone: '',
          classes: '',
          type: 0
        },
        {
          nickname: '',
          phone: '',
          classes: '',
          type: 0
        },
        {
          nickname: '',
          phone: '',
          classes: '',
          type: 0
        },
        {
          nickname: '',
          phone: '',
          classes: '',
          type: 0
        },
        {
          nickname: '',
          phone: '',
          classes: '',
          type: 0
        }
      ]
    })
  }, 100)
}

//添加团队提交
const confirm = async () => {
  console.log('添加团队提交')
  console.log(form)
  let bool = false
  let num = 0
  var reg = /^[1][3,4,5,6,7,8,9][0-9]{9}$/

  if (!form.name || !form.school || !form.province || !form.province) {
    return ElMessage({
      message: '请输入团队信息',
      type: 'warning'
    })
    
  }
  if (!form.degree) {
    return ElMessage({
      message: '团队学历不能为空',
      type: 'warning'
    })
  }


  form.teamMenbers.forEach(function (element1) {
    for (var p in element1) {
      if (p == 'type' && element1[p] == 1) {
        num++
        return
      }
    }
  })

  let element1 = form.teamMenbers[0]
  // if (element["nickname"] && element["phone"] && element["classes"]) {

  for (var p in element1) {
    if (p == 'nickname' || p == 'phone' || p == 'classes' || p == 'type') {
      // console.log(element1, p, element1[p])
      if (p != 'type' && !element1[p]) {
        ElMessage({
          message: '请输入队员信息',
          type: 'warning'
        })
        bool = true
        return
      }

      if (p == 'phone' && !reg.test(element1[p])) {
        ElMessage({
          message: '队员联系方式不正确',
          type: 'warning'
        })
        bool = true
        return
      }

      // if (p == "type" && element1[p] == 1) {
      //   num++;
      //   // return;
      // }
    }
  }
  // }
  // })
  console.log(bool)
  if (bool) return
  if (num == 0) {
    ElMessage({
      message: '必须选一个队员为队长',
      type: 'warning'
    })
    return
  }
  // if (num > 1) {
  //   ElMessage({
  //     message: '队员中只能选一个队长',
  //     type: 'warning',
  //   })
  //   return;
  // }

  let data: any = {
    id: form.id,
    degree:form.degree,
    name: form.name,
    school: form.school,
    province: form.province,
    teachers: [],
    teamMenbers: []
  }
  data.teachers = form.teachers.filter((word) => word['name'] && word['phone'] && word['job'])
  // console.log(title.value)
  data.teamMenbers = form.teamMenbers.filter(
    (word) => word['nickname'] && word['phone'] && word['classes']
  )
  // console.log(content.value)
  // console.log(id.value)

  if (data.id) {
    await BannerApi.updateTeams(data)
    ElMessage.success('修改成功')
  } else {
    await BannerApi.createTeams(data)
    ElMessage.success('发布成功')
  }
  cancel()
  getList()
  visible.value = false
}

const beforeChange = () => {
  form.teamMenbers.forEach(function (element) {
    for (var p in element) {
      if (p == 'type') {
        element[p] = 0
      }
    }
  })
  return true
}

const delefile = () => {
  uploadFlag.value = true
}

//批量添加团队取消
const batchCancel = () => {
  batchVisible.value = false
  fileObj.value = null
  uploadFlag.value = true
}
//批量添加团队提交
const batchConfirm = async () => {
  const loading = ElLoading.service({
    lock: true,
    text: '上传中...',
    background: 'rgba(0, 0, 0, 0.7)'
  })

  await BannerApi.importTeams(
    {
      file: fileObj.value
    },
    (progressEvent) => {
      // console.log(progressEvent)
      let p = Number(((progressEvent.loaded / progressEvent.total) * 100).toFixed(2))
      loading.setText('上传中' + p + '%')
      if (p == 100) {
        loading.close()
      }
    }
  )
  ElMessage.success('提交成功')
  getList()
  batchCancel()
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
  background: #2742ac;
}

.box ::v-deep .elbutton {
  border-color: #2742ac;
}

.box ::v-deep .elbutton .el-icon,
.box ::v-deep .elbutton span {
  color: #2742ac !important;
}

.box .el-table {
  margin-top: 20px;
}

.box .el-table ::v-deep .operate {
  display: flex;
}

.box .el-table ::v-deep .operate .div {
  margin-right: 20px;
  color: #2742ac;
  cursor: pointer;
}

.box .el-table ::v-deep .operate .del {
  color: #e53838;
}

.elPagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.el-dialog-box {
  padding: 0 100px;
}

.el-dialog-box-line,
.el-dialog-box-line-div {
  position: relative;
  display: flex;
  width: 100%;
  margin-bottom: 15px;
  align-items: center;
}

.el-dialog-box-line-div .span {
  display: inline-block;
  width: 140px;
  text-align: right;
}

.el-dialog-box-line-div .input {
  width: 100%;
}

.el-dialog-box-line-tisp {
  padding-left: 80px;
  font-family: 'PingFang SC';
  font-size: 12px;
  font-weight: 400;
  line-height: 20px;
  color: rgb(0 0 0 / 40%);
}

.el-dialog-box-line1 .el-dialog-box-line-div {
  align-items: flex-start;
}

.el-dialog-box-line .span::before,
.el-dialog-box-line1 .span::before {
  color: red;
  content: '*';
}

.el-dialog-box-line .span1::before,
.el-dialog-box-line1 .span1::before {
  color: red;
  content: '';
}

.el-dialog-foter {
  display: flex;
  justify-content: center;
  margin-top: 40px;
}

.el-dialog-foter > div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  cursor: pointer;
}

.el-dialog-foter > div:first-child {
  margin-right: 20px;
  background: #fff;
  border: 1px solid #ddd;
  border-radius: 10px;
  opacity: 1;
  box-shadow:
    0 0 0 0 rgb(159 178 233 / 10%),
    0 1px 2px 0 rgb(159 178 233 / 10%),
    1px 3px 3px 0 rgb(159 178 233 / 9%),
    2px 7px 4px 0 rgb(159 178 233 / 5%),
    3px 12px 5px 0 rgb(159 178 233 / 1%),
    4px 19px 5px 0 rgb(159 178 233 / 0%);
}

.el-dialog-foter > div:last-child {
  color: #fff;
  background: #2742ac;
  border-radius: 10px;
  opacity: 1;
  box-shadow:
    0 0 0 0 rgb(60 108 254 / 10%),
    0 1px 1px 0 rgb(60 108 254 / 10%),
    0 2px 2px 0 rgb(60 108 254 / 9%),
    0 5px 3px 0 rgb(60 108 254 / 5%),
    0 8px 3px 0 rgb(60 108 254 / 1%),
    0 13px 4px 0 rgb(60 108 254 / 0%);
}

.elUpload {
  padding: 0 100px;
}

.elUpload-div {
  width: 100%;
  padding: 20px 40px;
  padding: 20 40px;
  border: 1px dashed #ddd;
  border-radius: 5px;
  box-sizing: border-box;
}

.elUpload-div .fileName {
  display: flex;
  align-items: center;
}

.elUpload-div .fileName .imgs {
  width: 16px;
  height: 16px;
  margin-left: 8px;
}

.elUpload-div .fileSize,
.fileDate {
  font-family: 'PingFang SC';
  font-size: 12px;
  font-weight: 400;
  line-height: 20px;
  color: rgb(0 0 0 / 40%);
}

.elUpload-div .fileSize {
  margin-top: 10px;
}

.elUpload-foter {
  display: flex;
  margin-top: 20px;
  color: #0052d9;
}

.elUpload-foter .fileDel {
  margin-left: 30px;
  cursor: pointer;
}
</style>
