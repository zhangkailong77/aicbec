<template>
  <div class="taxInfo">
    <div class="taxInfo-header">
      <div class="taxInfo-home" @click="home">首页</div>
      <span>></span>
      <div>税务信息</div>
    </div>
    <div class="taxInfo-container" v-if="taxInfoView">
      <div class="taxInfo-titview">
        <div>税务信息</div>
      </div>
      <div class="taxInfo-box tax-header">
        <div class="title">公司税务信息</div>
        <div class="txt">填写或编辑公司税务信息</div>
        <div class="btn" @click="taxEdit">填写/编辑税务信息</div>
      </div>
      <div class="taxInfo-box tax-foter">
        <div>
          <div class="title">法定公司名称</div>
          <div class="txt">{{ sellerInfo?.companyName || '' }}</div>
        </div>

        <div class="foter-div">
          <div class="title">公司设立地址</div>
          <div class="txt">
            {{ `${info?.province || ''} ${info?.city || ''} ${info?.address || ''} ${info?.address2 || ''}` }}
          </div>
          <div class="txt">{{ info?.postcode || '' }} {{ info?.country || '' }}</div>
        </div>
      </div>
    </div>
    <div class="taxInfo-container" v-if="taxInfoEdit">
      <div class="taxInfo-titview">
        <div>编辑税务信息</div>
      </div>
      <div>
        <p class="taxEait-title">您是否有RFC（联邦纳税登记）编号？</p>
        <el-radio-group v-model="isRfc">
          <el-radio :label="1" :value="1">是</el-radio>
          <el-radio :label="0" :value="0">否</el-radio>
        </el-radio-group>
      </div>
      <div>
        <p class="taxEdit-title">提供您的RFC（联邦纳税登记）编号</p>
        <el-input v-model="rfcCode" placeholder="格式AAA111111A1A或AAAA111111A1A" />
      </div>
      <div>
        <p class="taxEdit-title">提供您的RFC（联邦纳税登记）编号</p>
        <el-input v-model="rfcCode2" placeholder="重新输入RFC" />
      </div>
      <div>
        <p class="taxEdit-title">用于税收目的（或CSF目的，如果适用）的法定名称是什么？</p>
        <el-input v-model="legalName" placeholder="输入您的目的" />
      </div>
      <div class="taxAdres">
        <p>永久地址</p>
        <div v-if="permanentAdres">
          <p>{{ info?.address + info?.address2 }}</p>
          <p>{{ info?.city }}, {{ info?.province }} {{ info?.postcode }}</p>
          <p>{{ info?.country }}</p>
        </div>
        <div v-if="editAdres">
          <el-select class="edit-line" v-model="countryVal" :placeholder="editvalue">
            <el-option v-for="item in country" :key="item.id" :label="item.countryName" :value="item.countryName" />
          </el-select>
          <el-input class="edit-line" v-model="province" placeholder="省/地区/州" />
          <el-input class="edit-line" v-model="cityVal" placeholder="市/镇" />
          <el-input class="edit-line" v-model="adres1" placeholder="地址1" />
          <el-input class="edit-line" v-model="adres2" placeholder="地址2" />
          <el-input class="edit-line" v-model="postal" placeholder="邮编" />
        </div>

        <div class="edit" v-if="editbtnflag" @click="editbtn">编辑</div>

      </div>

      <div class="taxEdit-btn">
        <div class="cancel" @click="taxCancel">取消</div>
        <div class="submit" @click="confirm">提交</div>
      </div>
    </div>
    <foter />
  </div>
</template>

<script lang="ts" setup name="">
import { ref, onMounted } from "vue"
import { useRouter, useRoute } from "vue-router"
import foter from "@/views/Amazon/foter/foter.vue"
import { ElMessage } from 'element-plus'
import { getTaxInfo, updateTaxInfo, getSellerId, caeateTaxInfo, nationalColumn, accountInfo } from '@/api/amazon/index.ts'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const router = useRouter()
const taxInfoView = ref(true)
const taxInfoEdit = ref(false)
const isRfc = ref(1)
const isRfcs = ref(0);
const rfcCode = ref('')
const rfcCode2 = ref('')
const legalName = ref('')
const permanentAdres = ref(true)
const editAdres = ref(false)
const countryVal = ref('中国')
const country = ref()
const province = ref('')
const cityVal = ref('')
const adres1 = ref('')
const adres2 = ref('')
const postal = ref('')
const editbtnflag = ref(true)

const info = ref()

const sellerInfo = ref()

async function countryPage() {
  try {
    const result = nationalColumn()
    const data = await result; // 解析响应数据
    country.value = data.list.sort((a, b) => a.id - b.id);
  } catch (error) {
    console.error('Error fetching data:', error);
  }
}

async function init() {
  //获得税务信息
  const result = await getTaxInfo({ id: getSellerId() })
  info.value = result
  const res1 = await accountInfo({ uid: store.user.id })
  sellerInfo.value = res1
}


onMounted(async () => {
  countryPage()

  //获得税务信息
  init()

})

const home = () => { router.go(-1) }

const taxEdit = () => {
  taxInfoView.value = false;
  taxInfoEdit.value = true;
  permanentAdres.value = true;
  editAdres.value = false
  editbtnflag.value = true
  rfcCode.value = info.value.rfcCode
  rfcCode2.value = info.value.rfcCode
  legalName.value = info.value.legalName
}


const taxCancel = () => {
  taxInfoView.value = true;
  taxInfoEdit.value = false;
}

const editbtn = () => {
  permanentAdres.value = false
  editAdres.value = true
  editbtnflag.value = false

  province.value = info.value.province
  cityVal.value = info.value.city
  adres1.value = info.value.address
  adres2.value = info.value.address2
  postal.value = info.value.postcode


}

//提交
const confirm = async () => {
  if (rfcCode.value != rfcCode2.value) {
    ElMessage.error({ message: '两次输入的RFC(联邦纳税登记)编号不一致' })
    return
  }

  if (editAdres.value) {
    if (!countryVal.value) {
      ElMessage.error({ message: '请选择国家' })
      return
    } else if (!province.value) {
      ElMessage.error({ message: '请输入省/地区/州' })
      return
    } else if (!cityVal.value) {
      ElMessage.error({ message: '请填写地区/市' })
      return
    } else if (!adres1.value) {
      ElMessage.error({ message: '请填写地址' })
      return
    } else {
      submit()
    }
  } else {
    submit()
  }


  async function submit() {
    try {

      if (info.value && info.value.id) {
        const result = updateTaxInfo({
          id: info.value.id,
          isRfc: isRfc.value,
          rfcCode: rfcCode.value,
          legalName: legalName.value,
          country: countryVal.value,
          province: province.value,
          city: cityVal.value,
          address: adres1.value,
          address2: adres2.value,
          postcode: postal.value
        })
        const data = await result; // 解析响应数据
        if (data) {
          ElMessage.success({ message: '保存税务信息成功' })
          setTimeout(() => {
            taxInfoView.value = true;
            taxInfoEdit.value = false;
            init()
            rfcCode.value = ""
            rfcCode2.value = ""
            legalName.value = ""
          }, 500)
        }
      } else {
        const result = caeateTaxInfo({
          sellerId: getSellerId(),
          isRfc: isRfc.value,
          rfcCode: rfcCode.value,
          legalName: legalName.value,
          country: countryVal.value,
          province: province.value,
          city: cityVal.value,
          address: adres1.value,
          address2: adres2.value,
          postcode: postal.value
        })
        const data = await result; // 解析响应数据
        if (data) {
          ElMessage.success({ message: '保存税务信息成功' })
          setTimeout(() => {
            taxInfoView.value = true;
            taxInfoEdit.value = false;
            init()
            rfcCode.value = ""
            rfcCode2.value = ""
            legalName.value = ""
          }, 500)
        }
      }
    } catch (error) {
      console.error('Error fetching data:', error);
    }
  }


}
</script>

<style scoped>
.taxInfo {
  padding: 10px 20px;
}

.taxInfo-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.taxInfo-home {
  font-weight: 600;
  cursor: pointer;
}

.taxInfo-header span {
  margin: 0 5px;
}

.taxInfo-container {
  width: 50%;
}

.taxInfo-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.taxInfo-box {
  padding: 20px 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.tax-header {
  margin-top: 20px;
}

.tax-foter {
  margin: 20px 0 30px;
}

.taxInfo-box .title {
  font-size: 13px;
  font-weight: 600;
}

.taxInfo-box .txt {
  margin-top: 10px;
  font-size: 12px;
}

.taxInfo-box .btn {
  width: 150px;
  height: 30px;
  margin-top: 20px;
  font-size: 13px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.tax-foter .foter-div {
  margin-top: 20px;
}

.taxEdit-title {
  margin: 10px 0 0;
  font-size: 12px;
}

.taxAdres {
  margin: 20px 0 10px;
}

.taxAdres p {
  margin: 0;
  font-size: 12px;
}

.taxAdres .edit {
  width: 100px;
  height: 20px;
  margin: 30px 0 50px;
  font-size: 12px;
  line-height: 20px;
  text-align: center;
  cursor: pointer;
  border: 1px solid #d5d9d9;
  border-radius: 5px;
  box-shadow: 0 0 8px 2px rgb(4 0 0 / 8%);
}

.el-select {
  width: 100%;
}

.edit-line {
  margin-top: 10px;
}


.taxEdit-btn {
  display: flex;
  padding: 0 20px;
  margin-top: 20px;
}

.taxEdit-btn div {
  height: 25px;
  font-size: 12px;
  line-height: 25px;
  text-align: center;
  flex: 1;
  cursor: pointer;
}

.taxEdit-btn .cancel {
  margin-right: 20px;
  background: #ddd;
}

.taxEdit-btn .submit {
  background: #febd69;
}
</style>