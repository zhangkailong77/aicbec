<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-02-29 11:02:49
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>管理图片银行</span>
    </div>

    <div
      class="box-card table-cls"
      style="min-height: 300px; margin-top: 20px"
      v-show="!dialogPageVisible"
    >
      <div class="ctl-btns">
        <span>图片银行</span>
        <div>
          <span @click="uploadImgFun">上传图片</span>
          <span @click="showInput">创建分组</span>
        </div>
      </div>
      <div class="list-cls">
        <div
          v-for="(item, index) in list"
          :key="index"
          class="list-box"
          @click="toPage(item.id)"
          @mouseover="mouseoverFun(index)"
          @mouseleave="mouseleaveFun()"
        >
          <img :src="folderImg" alt="文件组" />
          <div class="title-cls"> {{ item.groupName }} </div>
          <el-icon
            :class="isAcitive === index ? 'delIcon delIconIsAcitive' : 'delIcon'"
            @click.stop="deleteFun(item.id)"
          >
            <CircleCloseFilled />
          </el-icon>
        </div>
        <div class="list-box">
          <img v-if="inputVisible" :src="folderImg" alt="文件组" />
          <div class="title-cls">
            <el-input
              v-if="inputVisible"
              ref="InputRef"
              v-model="inputValue"
              class="ml-1 w-20"
              size="small"
              @keyup.enter="handleInputConfirm"
              @blur="handleInputConfirm"
            />
          </div>
        </div>
      </div>
      <!-- 列表 -->
      <div class="f-cls">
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

    <div
      class="box-card table-cls"
      style="min-height: 300px; margin-top: 20px"
      v-show="dialogPageVisible"
    >
      <div class="ctl-btns">
        <span>图片银行</span>
        <div>
          <span @click="uploadImgFun">上传图片</span>
          <span @click="getList">&nbsp;&nbsp;返回相册列表&nbsp;&nbsp;</span>
        </div>
      </div>
      <div class="ctl-btns">
        <span>图片银行</span>
        <div style="display: flex; align-items: center">
          <el-checkbox
            v-model="checkAll"
            :indeterminate="isIndeterminate"
            @change="handleCheckAllChange"
            >全选</el-checkbox
          >
          <el-button type="danger" text @click="deleteBatch">批量删除</el-button>
        </div>
      </div>
      <el-checkbox-group v-model="checkedCities" @change="handleCheckedCitiesChange">
        <div class="list-cls">
          <div
            v-for="(item, index) in list"
            :key="index"
            class="list-box"
            @click="dialogPageVisible = true"
            @mouseover="mouseoverFun(index)"
            @mouseleave="mouseleaveFun()"
          >
            <img :src="item.url" />
            <div class="title-cls">
              <el-checkbox :label="item.id">{{ item.name }}</el-checkbox></div
            >
          </div>
        </div>
      </el-checkbox-group>
      <!-- 列表 -->
      <div class="f-cls">
        <!-- 分页 -->
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total"
          @pagination="toPage"
        />
      </div>
    </div>
  </div>

  <el-dialog v-model="dialogFormVisible" title="选择图片" center>
    <el-form :model="form" ref="formRef" :rules="rules">
      <el-form-item label="选择照片" :label-width="formLabelWidth" prop="fileList">
        <el-upload
          v-model:file-list="form.fileList"
          class="upload-demo"
          action="#"
          :http-request="submitUpload"
          list-type="picture"
          multiple
          accept=".jpg,.png"
        >
          <el-button type="primary">本地上传</el-button>
          <template #tip>
            <div class="el-upload__tip"> jpg/png files with a size less than 4096KB </div>
          </template>
        </el-upload>
      </el-form-item>
      <el-form-item label="选择分组" :label-width="formLabelWidth" prop="groupId" v-if="selectIsShow">
        <el-select v-model="form.groupId" placeholder="请选择">
          <el-option
            v-for="(item, index) in listAll"
            :key="index"
            :label="item.groupName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogFormVisible = false">关闭</el-button>
        <el-button type="primary" @click="submitForm(formRef)"> 保存 </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'
import { CircleCloseFilled } from '@element-plus/icons-vue'
import { ElInput } from 'element-plus'
import { ElMessage, ElMessageBox, FormInstance, FormRules } from 'element-plus'

import folderImg from '@/assets/imgs/aliExpress/folder.png'
import { uploadImgs } from '@/api/B2B/attestation'

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list: any = ref([]) // 列表的数据
const listAll: any = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  id: '',
  groupId: '',
})
// 选择分组下拉框是否显示
const selectIsShow = ref(true)

const formRef = ref<FormInstance>()

const checkAge = (rule: any, value: any, callback: any) => {
  if (value.length < 1) {
    return callback(new Error('请上传图片'))
  } else {
    callback()
  }
}

const rules = reactive<FormRules>({
  groupId: [{ required: true, message: '请选择分组', trigger: 'blur' }],
  fileList: [{ validator: checkAge, required: true, trigger: 'blur' }]
})

const dataArr: any = ref([])
const inputValue = ref('')
const inputVisible = ref(false)
const isAcitive: any = ref(false)
const InputRef = ref<InstanceType<typeof ElInput>>()
const mouseoverFun = (index) => {
  isAcitive.value = index
}
const mouseleaveFun = () => {
  isAcitive.value = false
}

const deleteFun = async (id) => {
  ElMessageBox.confirm('你确定删除吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      AliExpressApi.imageBankGroupDelete(id)
      ElMessage({
        type: 'success',
        message: '删除成功'
      })
      setTimeout(() => {
        getList()
      }, 1000)
    })
    .catch(() => {})
}

const uploadImgFun = async () => {
  dialogFormVisible.value = true;
  dataArr.value = [];
}

const deleteBatch = async () => {
  if(checkedCities.value.length < 1) {
      ElMessage({
        type: 'warning',
        message: '请选择图片'
      })
    return;
  }
  ElMessageBox.confirm('你确定删除吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      deleteBatchMethod();
    })
    .catch(() => {})
}

const deleteBatchMethod = async () => {
  await AliExpressApi.imageBankGroupDeleteBatch(checkedCities.value)
  ElMessage({
    type: 'success',
    message: '删除成功'
  })
  setTimeout(() => {
    toPage(queryParams.groupId)
  }, 1000)
}

const submitUpload = async (file) => {
  console.log(file)
  let data = await AliExpressApi.uploadFile({
    file: file.file,
    path: file.name
  })
  dataArr.value.push(data.data)
  // console.log(form)
}

const showInput = () => {
  inputVisible.value = true
  nextTick(() => {
    InputRef.value!.input!.focus()
  })
}
const handleInputConfirm = async () => {
  if (inputValue.value) {
    // list.value.push(inputValue.value)
    await AliExpressApi.imageBankGroupCreate({ groupName: inputValue.value })
    ElMessage({
      type: 'success',
      message: '创建成功'
    })
    getList()
  }
  inputVisible.value = false
  inputValue.value = ''
}

/** 查询列表 */
const getList = async () => {
  loading.value = true
  dialogPageVisible.value = false
  selectIsShow.value = true
  form.groupId = ''
  try {
    listAll.value = await AliExpressApi.getImageBankGroupAll()
    const data = await AliExpressApi.getImageBankGroupPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const checkedCities = ref([])
const checkAll = ref(false)
const isIndeterminate = ref(true)
const dialogPageVisible = ref(false)
const formLabelWidth = '140px'
const dialogFormVisible = ref(false)
const form = reactive({
  groupId: '',
  fileList: []
})

const handleCheckedCitiesChange = (value: string[]) => {
  const checkedCount = value.length
  console.log(value)
  checkAll.value = checkedCount === list.value.length
  isIndeterminate.value = checkedCount > 0 && checkedCount < list.value.length
}
const handleCheckAllChange = (val: boolean) => {
  let data = []
  list.value.forEach((item: any) => {
    data.push(item.id)
  })
  checkedCities.value = val ? data : []
  isIndeterminate.value = false
  console.log(val, checkedCities.value)
}

const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  const valid = await formEl.validate()
  if (!valid) return
  console.log('submint', form)
  console.log('submint', dataArr)

  // 等待上传
  let data: any = []
  dataArr.value.forEach((event: any) => {
    data.push({
      name: event.name,
      url: event.url,
      fileId: event.id,
      groupId: form.groupId
    })
  })

  console.log(data)
  await AliExpressApi.imageBankInfoCreate(data)
  dialogFormVisible.value = false
  ElMessage({
    type: 'success',
    message: '添加成功'
  })

  if (!formEl) return
  formEl.resetFields()

  if (dialogPageVisible.value) {
    toPage(queryParams.groupId)
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const toPage = async (id) => {
  loading.value = true
  dialogPageVisible.value = true

  selectIsShow.value = false
  form.groupId = id
  try {
    queryParams.groupId = id
    const data = await AliExpressApi.getImageBankInfoPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}
</script>

<style scoped lang="less">
.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.product-title {
  display: flex;
  align-items: center;
  // margin: 12px 0;
  > span {
    font-weight: bold;
    font-size: 22px;
  }
}

.box-card {
  background: #fff;
}

.pro-title {
  font-size: 18px;
  font-weight: 600;
  padding: 14px 20px;
  border-bottom: 1px solid #e6e6e6;
  > span {
    font-size: 14px;
    font-weight: 400;
    margin-left: 12px;
    > span {
      color: red;
    }
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.ctl-btns {
  display: flex;
  justify-content: space-between;
  padding: 14px 0;
  > span {
    color: #000;
    font-weight: bold;
  }
  > div {
    span {
      display: inline-block;
      font-size: 14px;
      text-align: center;
      margin-right: 18px;
      min-width: 88px;
      height: 32px;
      line-height: 32px;
      background: #ff5a59;
      border-radius: 5px;
      color: #fff;
      text-align: center;
      cursor: pointer;
    }
  }
}

:deep(.el-card__body) {
  padding: 0;
}
:deep(.el-table__header) {
  background: #f6f8fa;
}
:deep(.el-table th.el-table__cell) {
  background-color: #f6f8fa;
  color: #000;
}
:deep(.el-table tr) {
  color: #000;
}
:deep(.el-card) {
  border: none;
}
.star-cls {
  color: red;
  display: inline-block;
  margin: 0 4px;
}

// 列表样式
.list-cls {
  // display: flex;
  // flex-wrap: wrap;
  display: grid;
  justify-content: space-between;
  grid-template-columns: repeat(auto-fill, 24.1%);
}
.list-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 200px;
  overflow: hidden;
  cursor: pointer;
  position: relative;
  > img {
    width: 146px;
    height: 146px;
  }
  .title-cls {
    width: 100%;
    display: flex;
    justify-content: center;
    padding: 10px 4px;
    font-size: 12px;
    &:hover {
      color: #409eff;
    }
  }
  .title-cls {
    width: 100%;
    display: flex;
    justify-content: center;
    padding: 10px 4px;
    font-size: 12px;
    &:hover {
      color: #409eff;
    }
  }
  .list-box:hover {
    color: blue;
  }
  .delIcon {
    font-size: 20px;
    position: absolute;
    right: 0px;
    display: none;
    color: #363636 !important;
  }
  .delIcon:hover {
    color: red !important;
  }
  .delIconIsAcitive {
    display: block;
  }
}

.list-box {
  margin: 0 10px;
}
.list-cls1 {
  margin: 0;
}

.f-cls {
  display: flex;
  justify-content: center;
}

.upload-demo {
  width: 80%;
}
</style>
