<template>
  <div class="officeAdres">
    <div class="office-header">
      <div class="office-home" @click="home">首页</div>
      <span>></span>
      <div>公司地址</div>
    </div>
    <div class="office-container">
      <div class="office-titview">
        <div>公司地址</div>
      </div>
      <!-- 当前地址 -->
      <div v-if="currentSdres">
        <div class="office-content">
          <div class="office-content-header">当前企业</div>
          <div class="office-content-info">
            <template v-if="info">
              <div class="office-adres-text">{{ info?.address + info?.address2 ? info.address2 : '' }}</div>
              <div class="office-adres-text">{{ info?.province || '' + info?.city }}</div>
              <div class="office-adres-text">{{ info?.country }} {{ info?.postcode }}</div>
              <div class="office-adres-text">{{ info?.telephone }}</div>
            </template>
            <div class="office-adres-foter">
              <div @click="selectAdres">选择地址</div>
              <div @click="addAdres">添加新地址</div>
            </div>
          </div>
        </div>
      </div>
      <!-- 选择地址 -->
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
            <el-radio v-for="item in authTypeList" :index="item.enable" :key="item.id" :label="item.id">
              <div class="box-width">
                {{
                  `${item.address || ''},
                                ${item.address2 || ''}${item.address2 ? ',' : ''}
                                ${item.province || ''}${item.province ? ',' : ''}
                                ${item.city || ''}${item.city ? ',' : ''}
                                ${item.postcode || ''}${item.postcode ? ',' : ''}
                                ${item.telephone || ''}`
                }}
              </div>
            </el-radio>
          </el-radio-group>
        </div>
        <div class="select-foter">
          <div @click="selCancel">取消</div>
          <div @click="selectConform">保存设置</div>
        </div>
      </div>
      <!-- 添加地址 -->
      <div v-if="addadres">
        <div class="add-adres-header">
          <div>添加地址</div>
          <div class="adres">
            <div @click="selectAdres">选择地址</div>
          </div>
        </div>
        <div class="select-adres-list">
          <div>
            <div class="adres-tit adres-red">地址</div>
            <el-input v-model="adres" />
          </div>
          <div class="adres-line">
            <div class="adres-tit">地址2</div>
            <el-input v-model="adres2" />
          </div>
          <div class="adres-box">
            <div class="adres-box-view">
              <div class="adres-line">
                <div class="adres-tit adres-red">国家</div>
                <el-select v-model="countryVal" clearable placeholder="选择国家/地区">
                  <el-option v-for="item in country" :key="item.id" :label="item.countryName" :value="item.countryName" />
                </el-select>
              </div>
              <div class="adres-line">
                <div class="adres-tit adres-red">地区/市</div>
                <el-input v-model="city" />
              </div>
            </div>
            <div class="adres-box-view">
              <div class="adres-line">
                <div class="adres-tit">省/地区/州</div>
                <el-input v-model="province" />
              </div>
              <div class="adres-line">
                <div class="adres-tit adres-red">邮编</div>
                <el-input v-model="zipCode" />
              </div>
            </div>
          </div>
          <div class="adres-line">
            <div class="adres-tit adres-red">主要电话</div>
            <el-input v-model="tel" />
          </div>
        </div>
        <div class="select-foter">
          <div @click="addCancel">取消</div>
          <div @click="addConform">保存设置</div>
        </div>
      </div>
    </div>

    <foter />
  </div>
</template>

<script lang="ts" setup name="">
import { onMounted, ref, reactive } from "vue"
import { useRouter, useRoute } from "vue-router"
import { addressesPaging, addAddress, nationalColumn, companyUpdate, getCompany, deleteCompany } from '@/api/amazon/index.ts'
import foter from "@/views/Amazon/foter/foter.vue"
import { ElNotification, ElMessage, ElMessageBox } from 'element-plus'
const router = useRouter()
const route = useRoute()
const AuthoCheck = ref()
const authTypeList = ref()
const currentSdres = ref(true)
const selAdres = ref(false)
const addadres = ref(false)
const countryVal = ref('')
const adres = ref(); //添加地址地址1
const adres2 = ref();
const country = ref()
const province = ref()
const city = ref();
const zipCode = ref();
const tel = ref();


const info = ref()
onMounted(async () => {
  const result = await addressesPaging({
    sellerId: route.query.id,
    type: 5,
    enable: 1,
  })
  info.value = result.list[0]
  console.log(result)

  const res = await nationalColumn({})
  country.value = res.list.sort((a, b) => a.id - b.id);
})


const home = () => {
  router.go(-1)
}

//选择地址
const selectAdres = async () => {
  currentSdres.value = false
  selAdres.value = true
  addadres.value = false;
  const result = await addressesPaging({
    sellerId: route.query.id,
    type: 5,
  })

  authTypeList.value = result.list
  console.log(result.list)

  result.list.forEach(item => {
    if (item.enable == 1) {
      AuthoCheck.value = item.id
    }
  });

}
//选择地址取消
const selCancel = () => {
  currentSdres.value = true;
  selAdres.value = false;
}
//选择地址保存
const selectConform = async () => {
  const result = await companyUpdate({
    id: AuthoCheck.value,
    enable: 1
  })
  if (result) {
    ElMessage({
      message: '保存设置成功',
      type: 'success',
    })
    setTimeout(async () => {
      selAdres.value = false;
      currentSdres.value = true;

      const result = await addressesPaging({
        sellerId: route.query.id,
        type: 5,
        enable: 1,
      })
      info.value = result.list[0]
    }, 500)
  }

}

//添加地址
const addAdres = () => {
  currentSdres.value = false;
  addadres.value = true;
}

//添加地址保存
const addConform = async () => {
  if (!adres.value) {
    ElNotification.error({
      title: '错误',
      message: '地址不能为空'
    })
    return
  } else if (!countryVal.value) {
    ElNotification.error({
      title: '错误',
      message: '请选择国家'
    })
    return
  } else if (!city.value) {
    ElNotification.error({
      title: '错误',
      message: '地区/市不能为空'
    })
    return
  } else if (!zipCode.value) {
    ElNotification.error({
      title: '错误',
      message: '邮编不能为空'
    })
    return
  } else if (!tel.value) {
    ElNotification.error({
      title: '错误',
      message: '电话号码不能为空'
    })
    return
  } else if (!/^1[3-9]\d{9}$/.test(tel.value)) {
    ElNotification.error({ title: "请输入正确的11位手机号码" })
    return
  } else {
    const result = await addAddress({
      type: 5,
      sellerId: route.query.id,
      address: adres.value,
      address2: adres2.value,
      country: countryVal.value,
      province: province.value,
      city: city.value,
      postcode: zipCode.value,
      telephone: tel.value
    })
    if (result) {
      ElMessage({
        message: '添加成功',
        type: 'success',
      })

      setTimeout(() => {
        selAdres.value = true;
        addadres.value = false;
        selectAdres()
      }, 500)
      adres.value = '';
      adres2.value = '';
      countryVal.value = '';
      city.value = '';
      province.value = '';
      zipCode.value = '';
      tel.value = ''
    }
  }
}

//添加地址取消
const addCancel = () => {
  currentSdres.value = true;
  addadres.value = false;
}

const tianjiaAdres = () => {
  selAdres.value = false;
  addadres.value = true;
}

//删除地址
const deleteAdres = async () => {
  ElMessageBox.confirm(
    '是否删除该地址 ?',
    '提示',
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
        const res = await addressesPaging({
          sellerId: route.query.id,
          type: 0,
        })

        authTypeList.value = res.list
        res.list.forEach(item => {
          if (item.enable == 1) {
            AuthoCheck.value = item.id
          }
        });
      } else {
        ElMessage({
          message: '默认地址不能删除',
          type: 'error',
        });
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
  border: 1px solid #ddd;
  border-radius: 5px;
  box-sizing: border-box;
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

.adres-line .el-select {
  width: 100%;
}
</style>