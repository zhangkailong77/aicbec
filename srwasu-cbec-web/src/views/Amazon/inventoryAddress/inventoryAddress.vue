<template>
  <div class="delivery">
    <div class="delivery-header">
      <div class="delivery-home" @click="back">编辑亚马逊发货地址</div>
      <span>></span>
      <div>选择新的发货地址</div>
    </div>
    <div class="delivery-head">请选择发货地址</div>
    <div class="warehousing">
      <div class="warehousing-header">编辑发货地址</div>
      <div class="warehousing-content">
        <el-radio-group v-model="adresSelect">
          <el-radio v-for="(item,index) in addressList" :key="index" :label="item.id">
            {{ `${item.country} ${item.province} ${item.city} ${item.address} ${item.address2 || ''}` }}
          </el-radio>
        </el-radio-group>
        <div class="warehousing-btn">
          <div class="div">
            <div class="line-div" @click="editAdres">编辑</div>
            <div class="del-div" @click="delAdres">删除</div>
          </div>
          <div class="line-div" @click="selectSend">选择地址发货</div>
        </div>
      </div>
    </div>
    <div class="delivery-head">请填写发货地址</div>
    <div class="send">
      <div class="label">带<span class="span">*</span>号的为必填项</div>
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>国家/地区</div>
        <el-select v-model="countryVal" placeholder="选择国家/地区">
          <el-option
            v-for="item in country"
            :key="item.id"
            :label="item.countryName"
            :value="item.countryName"
            size="large"
          />
        </el-select>
      </div>
      <!-- <div class="line-height">
        <div class="line-label"><span class="span">*</span>姓名</div>
        <el-input class="input" v-model="name" placeholder="请输入姓名" />
      </div> -->
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>地址1</div>
        <el-input class="input" v-model="adres" placeholder="请输入地址" />
      </div>
      <div class="line-height">
        <div class="line-label"><span class="span"></span>地址2</div>
        <el-input class="input" v-model="adres2" placeholder="请输入地址" />
      </div>
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>城市</div>
        <el-input class="input" v-model="city" placeholder="请输入城市" />
      </div>
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>州/省/地区</div>
        <el-input class="input" v-model="province" placeholder="请输入地区" />
      </div>
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>邮编</div>
        <el-input class="input" v-model="postcode" placeholder="请输入邮编" />
      </div>
      <div class="line-height">
        <div class="line-label"><span class="span">*</span>手机号码</div>
        <el-input class="input" v-model="tel" placeholder="请输入11位手机号码" />
      </div>
      <div class="adres-div" v-if="editFlag">
        <div @click="tianjia">添加地址</div>
      </div>
      <div class="adres-edit" v-else>
        <div class="cancel" @click="cancelEdit">取消编辑</div>
        <div class="modify" @click="modifyAdres">修改地址</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from "vue"
import { useRouter  } from "vue-router"
import { ElNotification, ElMessageBox, ElMessage } from 'element-plus'
import { 
  nationalColumn, 
  addAddress,
  addressesPaging,
  updateAdres,
  getCompany,
  deleteCompany,
  sendUpdate
} from '@/api/amazon/index.ts'
const router = useRouter()

const adresSelect = ref('')
const countryVal = ref() //选择的国家
const country = ref()  //国家列表
const name = ref(); //姓名
const adres = ref(); //地址1
const adres2 = ref();// 地址2
const city = ref(); //城市
const province = ref(); //省份
const postcode = ref(); //邮编
const tel = ref(); //电话
const addressList = ref([])//发货地址列表
const editFlag = ref(true)

const back = () => { router.go(-1) }

//获取国家列
async function countryList() {
  try {
    const result = nationalColumn()
    const data = await result; 
    country.value = data.list.sort((a, b) => a.id - b.id);
  } catch (error) {
    console.error('Error fetching data:', error);
  }
}

//获取地址分页
async function adresList() {
  try {
    const result = addressesPaging({
      type: 4,
    })
    const data = await result; 
    console.log(555,data.list)
    addressList.value = data.list

    data.list.forEach(item => {
      if(item.enable == 1){
        adresSelect.value = item.id
      }
    });

  } catch (error) {
    console.error('Error fetching data:', error);
  }
}

onMounted(()=>{
  //获取国家列
  countryList()

  //获取地址分页
  adresList()
})

const tianjia = async() => {
  if(!countryVal.value){
    ElNotification.error({ title: '国家不能为空' })
    return
  }else if(!adres.value){
    ElNotification.error({ title: '地址不能为空' })
    return
  }else if(!city.value){
    ElNotification.error({ title: '城市不能为空' })
    return
  }else if(!province.value){
    ElNotification.error({ title: '州/省/地区不能为空' })
    return
  }else if(!postcode.value){
    ElNotification.error({ title: '邮编不能为空' })
    return
  }else if(!/^[1-9]\d{5}$/.test(postcode.value)){
    ElNotification.error({ title: "请输入正确的6位邮编" })
    return
  }else if(!tel.value){
    ElNotification.error({ title: "手机号码不能为空" })
    return
  }else if(!/^1[3-9]\d{9}$/.test(tel.value)){
    ElNotification.error({ title: "请输入正确的11位手机号码" })
    return
  }else{
    const result =  await addAddress({
      type: 4,
      country: countryVal.value,
      address: adres.value,
      address2: adres2.value,
      city: city.value,
      province: province.value,
      postcode: postcode.value,
      telephone: tel.value,
    })
    
    addressList.value.push({
      country: countryVal.value,
      province: province.value,
      city: city.value,
      address: adres.value,
      address2: adres2.value,
      postcode: postcode.value,
    })
    
    countryVal.value = ''
    adres.value = ''
    adres2.value = ''
    province.value = ''
    city.value = ''
    postcode.value = '',
    tel.value = ''

    console.log(result)
  }
}

//编辑地址
const editAdres = () => {
  editFlag.value = false

  addressList.value.some(item => {
    if(item.id == adresSelect.value){
      countryVal.value = item.country
      adres.value = item.address
      adres2.value = item.address2
      city.value = item.city
      province.value = item.province
      postcode.value = item.postcode
      tel.value = item.telephone
    }
  })
}

//删除地址
const delAdres = async() => {
  ElMessageBox.confirm('是否删除该地址 ?','提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  )
  .then(async() => {
      const  result = await getCompany({
        id: adresSelect.value
      })
      if(result.enable == 0){
        const result = await deleteCompany({
          id: adresSelect.value
        });
        console.log(result);
        adresList()
      }else{
        ElMessage.error({message: '默认地址不能删除',});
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

//选择发货地
const selectSend = async() => {
  console.log(adresSelect.value)
  const result = await sendUpdate({
    id: adresSelect.value
  })
  console.log(result)
  router.go(-1)
}

//取消编辑
const cancelEdit = () => {
  editFlag.value = true
  countryVal.value = ''
  adres.value = ''
  adres2.value = ''
  province.value = ''
  city.value = ''
  postcode.value = '',
  tel.value = ''
}

//修改地址
const modifyAdres = async() => {
  if(!countryVal.value){
    ElNotification.error({ title: '国家不能为空' })
    return
  }else if(!adres.value){
    ElNotification.error({ title: '地址不能为空' })
    return
  }else if(!city.value){
    ElNotification.error({ title: '城市不能为空' })
    return
  }else if(!province.value){
    ElNotification.error({ title: '州/省/地区不能为空' })
    return
  }else if(!postcode.value){
    ElNotification.error({ title: '邮编不能为空' })
    return
  }else if(!/^[1-9]\d{5}$/.test(postcode.value)){
    ElNotification.error({ title: "请输入正确的6位邮编" })
    return
  }else if(!tel.value){
    ElNotification.error({ title: "手机号码不能为空" })
    return
  }else if(!/^1[3-9]\d{9}$/.test(tel.value)){
    ElNotification.error({ title: "请输入正确的11位手机号码" })
    return
  }else{
    const result =  await updateAdres({
      type: 4,
      id: adresSelect.value,
      country: countryVal.value,
      address: adres.value,
      address2: adres2.value,
      city: city.value,
      province: province.value,
      postcode: postcode.value,
      telephone: tel.value,
    })
    adresList()
    editFlag.value = true
    countryVal.value = ''
    adres.value = ''
    adres2.value = ''
    province.value = ''
    city.value = ''
    postcode.value = '',
    tel.value = ''

    console.log(result)
  }
}


</script>

<style scoped >
.delivery{
  padding: 30px 40px;
}

.delivery-header{
  display: flex;
  align-items: center;
  font-size: 15px;
}

.delivery-home{
  font-weight: 600;
  cursor: pointer;
}

.delivery-home span{
  margin: 0 5px;
}

.delivery-head{
  margin: 30px 0;
  font-size: 20px;
  font-weight: 550;
}

.warehousing,.send{
  overflow: hidden;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.warehousing-header{
  padding: 30px;
  font-size: 18px;
  color: #333;
  background: #f3f3f5;
  box-sizing: border-box;
}

.warehousing-content{
  position: relative;
  padding: 20px 30px;
  box-sizing: border-box;
  flex-direction: row;
}

.warehousing-content ::v-deep .el-radio-group{
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
}

.warehousing-btn,
.warehousing-btn .div{
  display: flex;
  flex-direction: row;
}

.warehousing-btn{
  margin-top: 30px;
  justify-content: space-between;
}

.warehousing-btn .line-div,
.del-div{
  height: 40px;
  padding: 0 30px;
  line-height: 40px;
  cursor: pointer;
  background: #febd69;
  border-radius: 100px;
}

.del-div{
  height: 40px;
  padding: 0 30px;
  margin-left: 20px;
  line-height: 40px;
  background: #fff;
  border: 1px solid #d1d1d1;
}

.send{
  padding: 20px 30px;
  box-sizing: border-box;
}

.send .span{
  display: inline-block;
  color: red;
}

.send .label{
  margin-right: 15px;
  font-size: 15px;
}

.line-height{
  display: flex;
  margin-top: 30px;
  align-items: center;
}

.line-height .line-label{
  width: 100px;
  margin-right: 20px;
  text-align: right;
}

.line-height ::v-deep .input,
.line-height ::v-deep .el-select{
  width: 300px;
}

.adres-div{
  margin: 30px 0 20px 150px;
}

.adres-div div{
  width: 150px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
  border-radius: 100px;
}

.adres-edit{
  display: flex;
  margin: 30px 0 20px 40px;
}

.adres-edit div{
  width: 150px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  border-radius: 100px;
}

.adres-edit div:first-child{
  margin-right: 30px;
  background: #d1d1d1;
}

.adres-edit div:last-child{
  background: #febd69;
}
</style>