<template>
  <div class="officeAdres">
    <div class="office-header">
      <div class="office-home" @click="home">首页</div>
      <span>></span>
      <div>退货地址</div>
    </div>
    <div class="office-container">
      <div class="office-titview">
        <div>退货地址</div>
      </div>
      <div v-if="selAdres">
        <div class="select-adres-header">
          <div>选择地址</div>
          <div class="adres">
            <div @click="tianjiaAdres">添加地址</div>
            <div @click="deleteAdres">删除地址</div>
          </div>
        </div>
        <div class="select-adres-list">
          <el-radio-group v-model="AuthoCheck">
            <el-radio v-for="item in authTypeList" :key="item.id" :label="item.id">
              <div class="box-width">
                {{
        `${item.address || ''}${item.address ? ',' : ''}
                ${item.address2 || ''}${item.address2 ? ',' : ''}
                ${item.country || ''}${item.country ? ',' : ''}
                ${item.province || ''}${item.province ? ',' : ''}
                ${item.city || ''}${item.city ? ',' : ''}
                ${item.postcode || ''}${item.postcode ? ',' : ''}
                ${'+86' + item.telephone || ''}
                `
      }}
              </div>
            </el-radio>
          </el-radio-group>
        </div>
        <div class="select-foter">
          <div @click="home">取消</div>
          <div @click="selectConform">保存设置</div>
        </div>
      </div>
    </div>

    <el-dialog v-model="dialogVisible" title="添加新地址" width="50%" top="10px" :showClose="false">
      <div class="el-line">
        收件人名称
        <el-input v-model="fullName" />
      </div>
      <!-- <div class="el-line">
        地址名称
        <el-input v-model="adresVal" />
      </div> -->
      <div class="el-line area">
        国家/地区
        <el-select v-model="countryVal" clearable placeholder="选择国家/地区">
          <el-option v-for="item in country" :key="item.id" :label="item.countryName" :value="item.countryName" />
        </el-select>
      </div>

      <div class="el-line">
        电话号码
        <el-input v-model="tel" />
      </div>
      <div class="el-line">
        邮政编码
        <el-input v-model="postcode" />
      </div>
      <div class="el-line">
        地址
        <el-input class="el-line" v-model="adres" placeholder="街道地址、邮政信箱、公司名称、转交" />
        <el-input v-model="adres2" placeholder="公寓、套房、单元、建筑、楼层等（可选）" />
      </div>
      <el-checkbox v-model="defaultAdres">将此设为我的默认地址</el-checkbox>

      <template #footer>
        <div class="footer">
          <span class="dialog-footer">
            <el-button @click="dialogVisible = false">取消</el-button>
            <el-button type="primary" @click="confirm">保存地址</el-button>
          </span>
        </div>
      </template>
    </el-dialog>

    <foter />
  </div>
</template>

<script lang="ts" setup name="">
import { useRouter, useRoute } from "vue-router"
import adresAlert from "../adresAlert/adresAlert.vue"
import { ElMessageBox, ElNotification, ElMessage } from 'element-plus'
import foter from "@/views/Amazon/foter/foter.vue"
import { ref, reactive, onMounted } from "vue"
import {
  addressesPaging,
  nationalColumn,
  addAddress,
  returnUpdate,
  getCompany,
  deleteCompany
} from '@/api/amazon/index.ts'
const router = useRouter()
const route = useRoute()
const selAdres = ref(true)
const AuthoCheck = ref()
const authTypeList = ref()//地址列表
const dialogVisible = ref(false)
const adresVal = ref() //地址名称
const countryVal = ref() //选择的国家
const country = ref()  //国家列表
const fullName = ref() //全名
const tel = ref() //电话号码
const postcode = ref() //邮政编码
const adres = ref(); //地址1
const adres2 = ref(); //地址2
const defaultAdres = ref(false); //将此设为我的默认地址
const empower = ref(false);
const deliveryVal = ref(''); //送货时间





async function init() {
  try {
    const result = addressesPaging({
      sellerId: route.query.id,
      type: 3,
    })
    const data = await result;
    authTypeList.value = data.list;
    console.log(data.list)

    data.list.forEach(item => {
      if (item.enable == 1) {
        AuthoCheck.value = item.id
      }
    })

  } catch (error) {
    console.error('Error fetching data:', error);
  }
}

onMounted(async () => {
  init()
  //获取国家列
  const result = await nationalColumn()
  country.value = result.list.sort((a, b) => a.id - b.id);
})


const home = () => { router.go(-1) }

//保存设置
const selectConform = async () => {
  console.log(AuthoCheck.value)
  const result = await returnUpdate({
    id: AuthoCheck.value
  })
  if (result) {
    ElMessage.success({ message: '保存设置成功' })
    setTimeout(() => { router.go(-1) }, 500)
  }
}

//添加地址
const tianjiaAdres = () => { dialogVisible.value = true }

//保存地址
const confirm = async () => {
  if (!fullName.value) {
    ElNotification.error({
      title: '错误',
      message: '收件人名称不能为空'
    })
    return
  } else if (!countryVal.value) {
    ElNotification.error({
      title: '错误',
      message: '请选择国家'
    })
    return
  } else if (!tel.value) {
    ElNotification.error({
      title: '错误',
      message: '电话号码不能为空'
    })
    return
  } else if (!/^1[3-9]\d{9}$/.test(tel.value)) {
    ElNotification.error({
      title: '错误',
      message: '请输入正确的11位手机号'
    })
  } else if (!postcode.value) {
    ElNotification.error({
      title: '错误',
      message: '邮政编码不能为空'
    })
    return
  } else if (!/^[1-9]\d{5}$/.test(postcode.value)) {
    ElNotification.error({
      title: '错误',
      message: '请填写正确的6位数邮编'
    })
    return
  } else if (!adres.value) {
    ElNotification.error({
      title: '错误',
      message: '地址不能为空'
    })
    return
  } else {
    const result = await addAddress({
      type: 3,
      sellerId: route.query.id,
      country: countryVal.value,
      fullName: fullName.value,
      telephone: tel.value,
      postcode: postcode.value,
      address: adres.value,
      address2: adres2.value,
      enable: defaultAdres.value ? 1 : 0,
      instructions: empower.value ? 1 : 0,
      deliveryDate: deliveryVal.value
    })
    if (result) {
      dialogVisible.value = false;
      ElMessage.success({ message: '添加成功' })
      setTimeout(() => {
        init()
      }, 500)
      adresVal.value = "",
        countryVal.value = "",
        tel.value = "",
        postcode.value = "",
        adres.value = "",
        adres2.value = "",
        defaultAdres.value = false,
        empower.value = false,
        deliveryVal.value = ""
    } else {
      console.error('Error fetching data');
    }
  }
}

//删除地址
const deleteAdres = async () => {
  ElMessageBox.confirm('是否删除该地址 ?', '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  )
    .then(async () => {
      const result = await getCompany({
        id: AuthoCheck.value
      })
      if (result.enable == 0) {
        const result = await deleteCompany({
          id: AuthoCheck.value
        });
        console.log(result);
        init()
      } else {
        ElMessage.error({ message: '默认地址不能删除', });
        return false; // 终止遍历
      }
    })
    .catch(() => {
      ElMessage({
        type: 'info',
        message: 'Delete canceled',
      })
    })
}

</script>

<style scoped>
.officeAdres {
  padding: 10px 20px;
}

.office-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.office-home {
  font-weight: 600;
  cursor: pointer;
}

.office-header span {
  margin: 0 5px;
}

.office-container {
  width: 50%;
}

.office-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.office-content {
  margin-top: 20px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.office-content-header {
  padding: 10px;
  font-size: 12px;
  background: #f0f2f2;
}

.office-content-info {
  padding: 10px;
}

.office-adres-text {
  font-size: 12px;
}

.office-adres-foter {
  display: flex;
  margin: 20px 0 10px;
  font-size: 12px;
  color: #0066c0;
  cursor: pointer;
}

.office-adres-foter div {
  margin-right: 30px;
}

.select-adres-header,
.add-adres-header {
  display: flex;
  margin-top: 20px;
  font-size: 12px;
  justify-content: space-between;
}

.select-adres-header .adres {
  display: flex;
}

.select-adres-header .adres div {
  margin-left: 20px;
  cursor: pointer;
}

.select-adres-header .adres div:first-child {
  color: #0066c0;
}

.select-adres-header .adres div:last-child {
  color: red;
}

.select-adres-list {
  padding: 30px;
  margin-top: 20px;
  overflow: hidden;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.select-adres-list .el-radio-group {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.box-width {
  width: 90%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.select-foter {
  display: flex;
  margin-top: 30px;
  font-size: 12px;
}

.select-foter div {
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  flex: 1;
}

.select-foter div:first-child {
  background: #e0e0e0;
}

.select-foter div:last-child {
  margin-left: 20px;
  background: #febd69;
}

.add-adres-header .adres {
  color: #0066c0;
  cursor: pointer;
}

.adres-tit {
  font-size: 12px;
}

.adres-red::before {
  color: red;
  content: '*';
}

.adres-box {
  display: flex;
}

.adres-box-view {
  flex: 1;
}

.adres-box .adres-box-view:first-child {
  margin-right: 20px;
}

.adres-line {
  margin-top: 20px;
}

.area {
  display: flex;
  flex-direction: column;
}

.el-line {
  margin-bottom: 10px;
}

.adres-line .el-select {
  width: 100%;
}

.footer {
  text-align: center !important;
}

.footer .dialog-footer .el-button--default {
  color: #000;
  background: #e0e0e0;
}

.footer .dialog-footer .el-button--default:hover {
  color: #000;
}

.footer .dialog-footer .el-button--primary {
  background: #febd69;
  border-color: #febd69;
}
</style>