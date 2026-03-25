<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-03 12:01:37
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <!-- <div class="EngName">
      <span class="EngRight"><span>*</span>产品标题：</span>
      <el-input v-model="from.titleRef" placeholder="" style="width: 320px" />
      <span class="tips">您还可以输入128/128个字符</span>
    </div> -->
    <div class="EngName" style="align-items: flex-start">
      <span class="EngRight"><span>*</span>产品图片：</span>
      <div class="msDescribe">
        <div class="Mswords">
          图片格式jpg,png,jpeg,gif，文件大小300KB以内；图片像素建议大于800*800；
          横向和纵向比例建议1:1到1:1.3之间；图片中产品主体占比建议大于70%；背景白色或纯色，风格统一；
          如：左上角，不宜过大。 不建议自行添加促销标签或文字。切勿盗用他人图片，以免受网规处罚。
        </div>
      </div>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <div class="">
        <div class="">
          <!-- <el-button type="primary">本地上传</el-button> -->
          <el-upload
            v-model:file-list="from.fileList"
            class="upload-demo"
            :data="null"
            action="#"
            :http-request="submitUpload"
            list-type="picture"
            multiple
            :show-file-list="false"
            accept=".jpg,.png"
          >
            <el-button type="primary">本地上传</el-button>
          </el-upload>
          <el-button style="margin-top: 10px;" type="primary" @click="dialogTableVisible = true">相册上传</el-button>
          <div class="imgArr">
            <div v-for="item in from.imgStr" :key="item.fileId" class="itemImg">
              <img :src="item.url" />
              <div class="text">
                <!-- <el-button type="primary" link>更改图片</el-button> -->
                <el-upload
                  v-model:file-list="from.fileList"
                  class="upload-demo"
                  action="#"
                  :http-request="submitUpload"
                  :data="item.fileId"
                  list-type="picture"
                  multiple
                  :show-file-list="false"
                  accept=".jpg,.png"
                >
                  <el-button type="primary" link>更改图片</el-button>
                </el-upload>
                <el-button type="danger" link @click="delImgFun(item.fileId)">删除</el-button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>计量单位：</span>
      <el-select v-model="from.unitRef" class="m-2" placeholder="请选选择" style="width: 320px">
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>销售方式：</span>
      <el-radio-group v-model="from.saleTypeRef" class="ml-4">
        <el-radio :label="1" size="large">按件出售</el-radio>
        <el-radio :label="2" size="large">打包出售</el-radio>
      </el-radio-group>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>库存减扣方式：</span>
      <el-radio-group v-model="from.inventoryReduceTypeRef" class="ml-4">
        <el-radio :label="1" size="large">下单减库存</el-radio>
        <el-radio :label="2" size="large">付款减库存</el-radio>
      </el-radio-group>
    </div>
  </div>

  <el-dialog v-model="dialogTableVisible" :before-close="closeWin" destroy-on-close>
    <el-row>
      <div
        v-show="!dialogFormVisible"
        v-for="(item, index) in list"
        :key="index"
        class="list-box"
        @click="toPage(item.id)"
      >
        <img :src="folderImg" alt="文件组" />
        <div class="title-cls"> {{ item.groupName }} </div>
      </div>
      <el-checkbox-group
        v-show="dialogFormVisible"
        v-model="checkedCities"
        @change="handleCheckedCitiesChange"
      >
        <div v-for="(item, index) in list" :key="index" class="list-box">
          <img :src="item.url" />
          <div class="title-cls">
            <el-checkbox :label="item.id">{{ item.name }}</el-checkbox></div
          >
        </div>
      </el-checkbox-group>
    </el-row>
    <el-row>
      <Pagination
        :total="total"
        v-model:page="queryParams.pageNo"
        v-model:limit="queryParams.pageSize"
        layout="prev, pager, next, jumper, ->, total"
        @pagination="getList"
      />
    </el-row>
    <el-row>
      <el-button @click="verifyFun">确认</el-button>
      <el-button @click="closeWin1">取消</el-button>
    </el-row>
  </el-dialog>
</template>

<script lang="ts" setup>
import { reactive } from 'vue'
import { ElNotification } from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/product'
import folderImg from '@/assets/imgs/aliExpress/folder.png'

defineOptions({ name: 'ProductAddOneSubOne' })

const checkedCities = ref([])
const dialogTableVisible = ref(false)
const list: any = ref([]) // 列表的数据
const total = ref(0) // 列表的总页数
const dialogFormVisible = ref(false)

const from = reactive({
  titleRef: '',
  unitRef: 1,
  saleTypeRef: 1,
  inventoryReduceTypeRef: 1,
  imgStr: [],
  fileList: []
})
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  id: '',
  groupId: ''
})
const options = [
  {
    value: 1,
    label: '台'
  },
  {
    value: 2,
    label: '副'
  },
  {
    value: 3,
    label: '条'
  },
  {
    value: 4,
    label: '卷'
  },
  {
    value: 5,
    label: '辆'
  },
  {
    value: 6,
    label: '件'
  },
  {
    value: 7,
    label: '个'
  }
]

const closeWin = async (done: () => void) => {
  done()
  queryParams.groupId = ''
  dialogFormVisible.value = false
  checkedCities.value = []
  await getList()
}
const closeWin1 = async () => {
  queryParams.groupId = ''
  dialogFormVisible.value = false
  dialogTableVisible.value = false
  checkedCities.value = []
  await getList()
}

const handleCheckedCitiesChange = (value: string[]) => {
  const checkedCount = value.length
  console.log(checkedCount)
}

const verifyFun = () => {
  let imgStrArr: any = []
  console.log(checkedCities.value)
  checkedCities.value.forEach((id) => {
    list.value.forEach((item: any) => {
      if (item.id == id) {
        let d = {
          url: item.url,
          fileId: item.fileId
        }
        imgStrArr.push(d)
      }
    })
  })
  console.log(imgStrArr)
  console.log(from.imgStr)
  from.imgStr = [].concat(from.imgStr, imgStrArr);
  closeWin1()
}

/** 查询列表 */
const getList = async () => {
  const data = await AliExpressApi.getImageBankGroupPage(queryParams)
  list.value = data.list
  total.value = data.total
}

const toPage = async (id) => {
  queryParams.groupId = id
  const data = await AliExpressApi.getImageBankInfoPage(queryParams)
  list.value = data.list
  total.value = data.total
  dialogFormVisible.value = true
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const verifyForm = () => {
  // if (!from.titleRef) {
  //   ElNotification({
  //     message: '产品标题不能为空',
  //     type: 'warning'
  //   })
  //   return false
  // }

  if (!from.imgStr || from.imgStr.length < 1) {
    ElNotification({
      message: '请选择产品图片',
      type: 'warning'
    })
    return false
  }
  return true
}

const submitUpload = async (file) => {
  console.log(file)
  if(file.data) {
    delImgFun(file.data)
  }
  let data = await AliExpressApi.uploadFile({
    file: file.file,
    path: file.name
  })
  console.log(data.data.url)
  let d: any = {
    url: data.data.url,
    fileId: data.data.id
  }
  from.imgStr.push(d)
  // console.log(form)
}

const delImgFun = (fileId: any) => {
  from.imgStr = from.imgStr.filter((word: any) => word.fileId != fileId)
}

defineExpose({
  verifyForm,
  from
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
      > span {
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
}
:deep(.el-checkbox-group) {
  display: flex;
  flex-wrap: wrap;
}
.mg-l-20 {
  margin-left: 20px;
}
.imgArr {
  display: flex;
  flex-wrap: wrap;
}
.itemImg {
  width: 150px;
  height: 150px;
  display: flex;
  flex-direction: column;
  align-content: center;
  justify-content: space-evenly;
  flex-wrap: wrap;
}
.itemImg img {
  width: 100px;
  height: 100px;
}

.upload-demo {
  display: flex;
}
.text {
  display: flex;
  justify-content: space-around;
}
</style>
