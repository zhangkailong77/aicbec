<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>评委管理</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="box" :style="'height:' + viewportHeight + 'px'">
      <div>
        <el-input v-model="searchForm.nickname" class="input" size="large" placeholder="请输入评委姓名" />
        <el-input v-model="searchForm.job" class="input" size="large" placeholder="请输入职位" />
        <el-input v-model="searchForm.company" class="input" size="large" placeholder="请输入单位" />
        <el-input v-model="searchForm.phone" class="input" size="large" placeholder="请输入联系方式" />
        <el-button size="large" @click="search">查询</el-button>
        <el-button size="large" :icon="Plus" @click="addJudges">添加评委</el-button>
      </div>

      <el-table :data="tableData" class="el-table" border style="width: 100%" v-loading="loadingTable">
        <el-table-column label="序号" type="index" :index="indexMethod" width="100" />
        <el-table-column prop="nickname" label="评委姓名" style="flex: 1" />
        <el-table-column prop="company" label="单位" style="flex: 1" />
        <el-table-column prop="job" label="职务" style="flex: 1" />
        <el-table-column prop="phone" label="联系方式" style="flex: 1" />
        <el-table-column prop="address" label="所在地" style="flex: 1" />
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
        <el-pagination v-model:current-page="searchForm.pageNo" :page-size="searchForm.pageSize" layout="prev, pager, next, jumper" :total="total" @current-change="handleCurrentChange" />
      </div>
    </div>
    <el-dialog v-model="visible" :title="status == '0' ? '添加评委' : '编辑'" class="el-dialogs" width="25%" style="border-radius: 20px" top="5%">
      <div class="el-dialog-box" v-loading="loading">
        <el-form ref="ruleFormRef" :model="formData" :rules="rules" label-width="95px" label-suffix="：">
          <el-form-item label="姓名" prop="nickname">
            <el-input v-model="formData.nickname" class="input" size="large" placeholder="请输入姓名" />
          </el-form-item>
          <el-form-item label="单位" prop="company">
            <el-input v-model="formData.company" class="input" size="large" placeholder="请输入单位" />
          </el-form-item>
          <el-form-item label="职务" prop="job">
            <el-input v-model="formData.job" class="input" size="large" placeholder="请输入职务" />
          </el-form-item>
          <el-form-item label="电话" prop="phone">
            <el-input :disabled="status == '1'" v-model="formData.phone" class="input" size="large" placeholder="请输入电话" />
            <div>
              <div class="el-dialog-box-line-tisp">电话号码将用于登录账号</div>
            </div>
          </el-form-item>
          <el-form-item label="地址" prop="address">
            <el-input v-model="formData.address" class="input" size="large" placeholder="请输入地址" />

          </el-form-item>
          <el-form-item label="登录密码" prop="password">
            <el-space>
              <span v-if="readonly && status == '1'">
                <span>******</span>
              </span>
              <el-input v-else v-model="formData.password" class="input" :type="passwordType ? 'text' : 'password'" size="large">

                <template #suffix>
                  <el-icon @click="passwordType = !passwordType" style="cursor: pointer;">
                    <View v-if="passwordType" />
                    <Hide v-else />
                  </el-icon>
                </template>
              </el-input>
              <el-icon @click="updatePaswword" v-if="status == '1'">
                <Edit v-if="readonly" />
                <Close v-else />
              </el-icon>
            </el-space>

          </el-form-item>
        </el-form>
        <div class="el-dialog-foter">
          <div @click="cancel">取消</div>
          <div @click="confirm">{{ status == '0' ? '提交' : '保存并提交' }}</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { Plus, View, Hide, Edit, Close, ArrowRight } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { juryPage, juryCreate, juryUpdate, juryDelete } from '@/api/race/jury/index'
const viewportHeight = window.innerHeight - 150;
const visible = ref(false) //添加赛事弹窗
const loading = ref(false)
const loadingTable = ref(false)
const ruleFormRef = ref()
const searchForm = reactive({
  pageNo: 1,
  pageSize: 10,
  company: '',
  job: '',
  phone: '',
  nickname: ''
})
const formData = reactive({
  id: "",
  uid: "",
  nickname: "",
  password: "",
  company: "",
  job: "",
  phone: "",
  address: "",
})
const readonly = ref(true)
const status = ref('0')
const passwordType = ref(false)
const rules = reactive({
  nickname: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
  company: [{ required: true, message: '单位不能为空', trigger: 'blur' }],
  password: [{ required: false, message: '密码不能为空', trigger: 'blur' }],

  job: [{ required: true, message: '职位不能为空', trigger: 'blur' }],
  address: [{ required: true, message: '地址不能为空', trigger: 'blur' }],
  phone: [
    { required: true, message: '手机号不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号不正确', trigger: 'blur' }
  ]
})
const total = ref(0)
const tableData = ref([])

const updatePaswword = () => {
  readonly.value = !readonly.value
  if (readonly.value) {
    formData.password = ''
  }
}
const indexMethod = (index: number) => {
  return index + 1
}

const handleCurrentChange = () => {
  loadData()
}

//查询
const search = () => {
  searchForm.pageNo = 1
  loadData()
}
const loadData = async () => {
  loadingTable.value = true
  const res = await juryPage(searchForm)
  tableData.value = res.list.filter(itc => itc)
  total.value = res.total
  loadingTable.value = false
}
//编辑
const edit = (record) => {
  status.value = '1'
  visible.value = true;
  rules.password[0].required = false
  for (let key in formData) {
    formData[key] = record[key]
  }
}

//删除
const deletes = (record) => {
  ElMessageBox.confirm('是否确认删除此评论', '删除', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    await juryDelete({ id: record.id })
    await ElMessage.success('删除成功')
    await search()
  }).catch(() => {
    console.log('取消删除')
  })
}

//添加评委
const addJudges = () => {
  status.value = '0'
  rules.password[0].required = true
  for (let key in formData) {
    if (key == 'password') {
      formData[key] = '123456'
    } else {
      formData[key] = ''

    }
  }
  visible.value = true;

}

//添加评委取消
const cancel = () => {
  visible.value = false
  for (let key in formData) {
    formData[key] = ''
  }
}

//添加评委提交
const confirm = async () => {

  const formEl = ruleFormRef.value
  if (!formEl) return

  await formEl.validate(async (valid, fields) => {
    if (valid) {
      try {
        // 创建
        let message = ''
        loading.value = true
        if (status.value == '0') {
          await juryCreate(formData)
          message = '提交成功'
        } else {
          // 修改
          let newData = JSON.parse(JSON.stringify(formData))
          if (!newData?.password) {
            delete newData.password
          }
          await juryUpdate(newData)
          message = '修改成功'
        }
        loading.value = false
        ElMessage({
          type: 'success',
          message
        })
        cancel()

      } catch {
        loading.value = false
      } finally {

        await search()
      }

    } else {
      console.log('error submit!', fields)
    }
  })

}

//编辑,保存并提交
const save = () => {
  console.log("编辑")
}
onMounted(async () => {
  await search()
})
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

.box :deep(.el-button) {
  color: #fff;
  background: #2742AC;
}

.box .el-table {
  margin-top: 20px;
}

.box .el-table :deep(.operate) {
  display: flex;
}

.box .el-table :deep(.operate .div) {
  margin-right: 20px;
  color: #2742AC;
  cursor: pointer;
}

.box .el-table :deep(.operate .del) {
  color: #E53838;
}

.elPagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.el-dialog-box {
  padding: 0 100px;
}

.el-dialog-box-line {
  position: relative;
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.el-dialog-box-line .span {
  display: inline-block;
  width: 100px;
  text-align: right;
}

.el-dialog-box-line-tisp {
  padding-left: 0;
  font-family: "PingFang SC";
  font-size: 12px;
  font-weight: 400;
  line-height: 20px;
  color: rgb(0 0 0 / 40%);
}

.el-dialog-box-line .span::before {
  color: red;
  content: '*';
}

.eye {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 18px;
  height: 20px;
  cursor: pointer;
}

.el-dialog-foter {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.el-dialog-foter>div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  cursor: pointer;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(159 178 233 / 10%), 0 1px 2px 0 rgb(159 178 233 / 10%), 1px 3px 3px 0 rgb(159 178 233 / 9%), 2px 7px 4px 0 rgb(159 178 233 / 5%), 3px 12px 5px 0 rgb(159 178 233 / 1%), 4px 19px 5px 0 rgb(159 178 233 / 0%);
}

.el-dialog-foter>div:first-child {
  margin-right: 20px;
  background: #FFF;
  border: 1px solid #DDD;
}

.el-dialog-foter>div:last-child {
  color: #fff;
  background: #2742AC;
  border: 1px solid #DDD;
}
</style>
