<template>
  <div class="identity">
    <div class="navbar_stype14">
      <div class="leftLogo">
        <img class="img" src="@/assets/imgs/amaz/registerlogo.png" />
        <span>seller centeal</span>
      </div>
      <div class="userInfoBox">
        <div class="div">完成</div>
        <div class="div">设置</div>
      </div>
    </div>
    <div class="wrap">
      <div class="TopSteps">身份验证</div>
      <div class="wrap-content">
        <div class="content-tisp">我代表具有有效的营业执照的公司或企业管理该账户</div>
        <div class="content-box">
          <div class="content-info">
            <div class="content-info-tit">上传报告</div>
            <div class="cont-box">
              <div class="cont-line">
                <div class="cont-line-first">名称</div>
                <div class="cont-line-last">{{ accountInfo?.xingshi }}{{ accountInfo?.mingzi }},
                  {{ accountInfo?.farenradio }}
                </div>
              </div>
              <div class="cont-line">
                <div class="cont-line-first">出生日期</div>
                <div class="cont-line-last">{{ accountInfo?.chusheng }}</div>
              </div>
              <div class="cont-line">
                <div class="cont-line-first">身份数据</div>
                <div class="cont-line-last">
                  {{ accountInfo?.youxiao }}
                  <div>{{ accountInfo?.identity }}#：{{ accountInfo?.shenfen }}</div>
                  <div>有效期：{{ accountInfo?.youxiao }}</div>
                  <div>签发国：{{ accountInfo?.qianfaguo }}</div>
                </div>
              </div>
            </div>

            <div class="cont-box">
              <div class="cont-line">
                <div class="cont-line-first">身份证明文件</div>
                <div class="cont-line-last">
                  <div>从下拉列表中选择文件类型</div>
                  <el-select v-model="shenfenzhengming" placeholder="选择身份信息" size="large" class="input">
                    <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
                  </el-select>
                  <div class="upload">
                    <img class="image" v-if="zhengmianimg" :src="zhengmianimg" />
                    <el-upload
v-if="flag" ref="upload" class="upload-demo" :limit="1" :auto-upload="false"
                      :show-file-list="false" :on-change="zhengmianUpload">
                      <template #trigger>
                        <el-button type="primary">上传正面</el-button>
                      </template>

                    </el-upload>


                  </div>
                  <div class="upload">
                    <img class="image" v-if="fanmianimg" :src="fanmianimg" />
                    <el-upload
v-if="flag" ref="upload" class="upload-demo" :limit="1" :auto-upload="false"
                      :show-file-list="false" :on-change="beimianUpload">
                      <template #trigger>
                        <el-button type="primary">上传背面</el-button>
                      </template>
                    </el-upload>
                  </div>
                </div>
              </div>
            </div>
            <div class="cont-box">
              <div class="cont-line">
                <div class="cont-line-first">公司地址</div>
                <div class="cont-line-last">
                  <div>{{ accountInfo?.gongsiAdres.area }},{{ accountInfo?.gongsiAdres.city }},{{
                    accountInfo?.gongsiAdres.street1 }}</div>
                  <div>{{ accountInfo?.gongsiAdres.youbian }}</div>
                  <div>{{ accountInfo?.gongsiAdres.adresVal }}</div>
                </div>
              </div>
            </div>

            <div class="cont-box">
              <div class="cont-line">
                <div class="cont-line-first">企业名称</div>
                <div class="cont-line-last">{{ accountInfo?.qiyename }}</div>
              </div>
              <div class="cont-line">
                <div class="cont-line-first">营业执照编号</div>
                <div class="cont-line-last">{{ accountInfo?.yingye }}</div>
              </div>
            </div>

            <div class="cont-box">
              <div class="cont-line">
                <div class="cont-line-first">业务文件</div>
                <div class="cont-line-last">
                  <div class="upload">
                    <img class="image" v-if="yingyezhizhao" :src="yingyezhizhao" />
                    <el-upload
v-if="flag" ref="upload" class="upload-demo" :limit="1" :auto-upload="false"
                      :show-file-list="false" :on-change="yingyeUpload">
                      <template #trigger>
                        <el-button type="primary">上传营业执照</el-button>
                      </template>
                    </el-upload>
                  </div>
                </div>
              </div>
            </div>
            <div class="tijiao">
              <div @click="submit" v-if="flag">提交</div>
              <div @click="homeindex" v-else>去商家首页</div>
            </div>
          </div>
        </div>
      </div>
      <registerFoter />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { onMounted, ref, reactive } from "vue"
import registerFoter from "@/views/Amazon/registerFoter/registerFoter.vue"
import emitter from '@/utils/EventBus.ts'
import { ElNotification, genFileId } from 'element-plus'
import type { UploadInstance, UploadProps, UploadRawFile } from 'element-plus'
import { registerIdentityUpload, createSellerInfo } from '@/api/amazon/index.ts'
import { useRouter } from "vue-router"
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const router = useRouter()
const shenfenzhengming = ref(''); //身份证明文件
const accountInfo = ref(JSON.parse(localStorage.getItem('accountInfo')))
const route = useRoute();
const zhengmianimg = ref();
const zhengmianref = ref()
const fanmianimg = ref();
const yingyezhizhao = ref();
const identity = ref();
const flag = ref(true)

//身份证明文件
const options = [
  { value: '身份证', label: '身份证' },
  { value: '护照', label: '护照' },
  { value: '港澳通行证', label: '港澳通行证' },
  { value: '外国人居住证', label: '外国人居住证' }
]

const zhengmianUpload = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  zhengmianimg.value = res.data
}

const beimianUpload = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  fanmianimg.value = res.data
}

const yingyeUpload = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  yingyezhizhao.value = res.data
}


//提交
const submit = async () => {
  console.log(accountInfo.value,'提交----')
  if (!shenfenzhengming.value) {
    ElNotification.error({ title: "请选择身份证明文件类型" })
    return
  }

  if (shenfenzhengming.value == "身份证") {
    if (!zhengmianimg.value) {
      ElNotification.error({ title: "请上传身份证正面照片" })
      return
    } else if (!fanmianimg.value) {
      ElNotification.error({ title: "请上传身份证背面照片" })
      return
    } else if (!yingyezhizhao.value) {
      ElNotification.error({ title: "请上传营业执照照片" })
      return
    }
  } else if (shenfenzhengming.value == "护照") {
    if (!zhengmianimg.value) {
      ElNotification.error({ title: "请上传护照正面照片" })
      return
    } else if (!fanmianimg.value) {
      ElNotification.error({ title: "请上传护照背面照片" })
      return
    } else if (!yingyezhizhao.value) {
      ElNotification.error({ title: "请上传营业执照照片" })
      return
    }
  } else if (shenfenzhengming.value == "港澳通行证") {
    if (!zhengmianimg.value) {
      ElNotification.error({ title: "请上传通行证正面照片" })
      return
    } else if (!fanmianimg.value) {
      ElNotification.error({ title: "请上传通行证背面照片" })
      return
    } else if (!yingyezhizhao.value) {
      ElNotification.error({ title: "请上传营业执照照片" })
      return
    }
  } else if (shenfenzhengming.value == "外国人居住证") {
    if (!zhengmianimg.value) {
      ElNotification.error({ title: "请上传居住证正面照片" })
      return
    } else if (!fanmianimg.value) {
      ElNotification.error({ title: "请上传居住证背面照片" })
      return
    } else if (!yingyezhizhao.value) {
      ElNotification.error({ title: "请上传营业执照照片" })
      return
    }
  }

  if (accountInfo.value.identity == "身份证") {
    identity.value = 0
  } else if (accountInfo.value.identity == "护照") {
    identity.value = 1
  } else if (accountInfo.value.identity == "港澳通行证") {
    identity.value = 2
  } else if (accountInfo.value.identity == "外国人居住证") {
    identity.value = 3
  }

  
  let date=accountInfo.value.youxiao;

console.log('Original date:', date);


  
  accountInfo.value.youxiao = `${date} 00:00:00`;


console.log( accountInfo.value.youxiao)
  const res = await createSellerInfo({
    uid: store.user.id,
    birthday: accountInfo.value.chusheng,
    cardholder: accountInfo.value.chikaname,
    city: accountInfo.value.shizhenarea,
    companyName: accountInfo.value.weiyigongsi,
    country: accountInfo.value.guojia,
    countryImg: accountInfo.value.qianfaguoImg,
    creditCard: accountInfo.value.kahao,
    creditCardDate: accountInfo.value.cardyouxiao,
    email: JSON.parse(localStorage.getItem('account')).email, //邮箱
    firstName: accountInfo.value.mingzi,
    identityCart: accountInfo.value.shenfen,
    identityCountry: accountInfo.value.qianfaguo,
    identityDate: accountInfo.value.youxiao,
    identityType: identity.value,
    imgback: fanmianimg.value,
    imgfront: zhengmianimg.value,
    isAmazon: accountInfo.value.checked1 ? 1 : 0,
    isBrandAgency: accountInfo.value.daileiradio == '是' ? 1 : 0,
    isLegal: accountInfo.value.farenradio == '法定代表人' ? 1 : 0,
    isUpc: accountInfo.value.bianmaradio == '是' ? 1 : 0,
    lastName: accountInfo.value.xingshi,
    license: yingyezhizhao.value,
    password: JSON.parse(localStorage.getItem('account')).pasword, //密码
    postcode: accountInfo.value.maiyoubian,
    province: accountInfo.value.zhouarea, //省
    registerCompanyName: accountInfo.value.qiyename,
    registerNumber: accountInfo.value.yingye,
    storeName: accountInfo.value.dianpuname,
    street: accountInfo.value.jiedao, //街道
    telephone: accountInfo.value.shoujitel,
    url: accountInfo.value.wangzhan,
    username: JSON.parse(localStorage.getItem('account')).username,
    ymxAddress: {
      address: accountInfo.value.gongsiAdres.street1,
      province: accountInfo.value.gongsiAdres.area,
      city: accountInfo.value.gongsiAdres.city,
      country: accountInfo.value.gongsiAdres.adresVal,
      postcode: accountInfo.value.gongsiAdres.youbian,
      type: 0,
    },
    ymxBillAddress: {
      address: accountInfo.value.zhangdanAdres.street1,
      province: accountInfo.value.zhangdanAdres.area,
      city: accountInfo.value.zhangdanAdres.city,
      country: accountInfo.value.zhangdanAdres.adresVal,
      postcode: accountInfo.value.zhangdanAdres.youbian,
      type: 1,
    }
  })
  if (res) {
    console.log("提交成功")
    ElNotification({
      title: '成功',
      message: '创建企业信息成功',
      type: 'success',
    })
    flag.value = false
    return
  } else {
    console.log("请求失败,请稍后重试")
    return
  }
}

const homeindex = () => {
  router.push('/amazon/index')
}

</script>

<style scoped >
.identity {
  width: 100%;
  height: 100vh;
  margin: 0 auto;
  overflow-y: scroll;
}

.navbar_stype14 {
  position: fixed;
  top: 0;
  left: 0;
  z-index: 222;
  display: flex;
  width: 100%;
  padding: 10px 35px;
  background: #f6f6f6;
  border: 1px solid #ddd;
  box-shadow: 0 0.01rem 0.16rem 0 #fff;
  box-sizing: border-box;
  flex-direction: row;
  align-items: center;
  justify-content: space-between;
}

.leftLogo {
  display: flex;
  flex-direction: row;
  align-items: center;
}

.leftLogo .img {
  width: 80px;
}

.leftLogo span {
  margin: -12px 0 0 10px;
  font-size: 20px;
}

.userInfoBox {
  display: flex;
}

.userInfoBox .div {
  width: 100px;
  height: 50px;
  line-height: 50px;
  text-align: center;
  cursor: pointer;
}

.userInfoBox .div:first-child {
  margin-right: 10px;
  color: #fff;
  background: rgb(255 96 0);
}

.wrap {
  margin-top: 70px;
}

.TopSteps {
  padding: 30px 20px;
  font-size: 25px;
  color: #858688;
  text-align: center;
  background: #fff;
  box-shadow: 0 2px 5px #ccc;
  box-sizing: border-box;
}

.wrap-content {
  margin-top: 40px;
}

.content-tisp {
  margin-top: 20px;
  font-size: 20px;
  text-align: center;
}

.content-box {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.content-info {
  width: 800px;
  margin-top: 30px;
}

.content-info-tit {
  font-size: 20px;
}

.cont-box {
  margin-top: 20px;
  border: 1px solid #d9d9d9;
}

.cont-box .cont-line:last-child {
  border-bottom: none;
}

.cont-line {
  display: flex;
  border-bottom: 1px solid #d9d9d9;
}

.cont-line .cont-line-first {
  width: 350px;
  padding: 20px;
  background: #f3f3f3;
  box-sizing: border-box;
}

.cont-line .cont-line-last {
  flex: 1;
  padding: 20px 30px;
  box-sizing: border-box;
}

.cont-line-last ::v-deep .input {
  margin-top: 20px;
}

.cont-line-last .upload .image {
  width: 100%;
  height: 200px;
  margin-top: 20px;
}

.tijiao {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  padding: 30px 0 50px;
}

.tijiao div {
  width: 300px;
  height: 40px;
  font-size: 20px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.upload ::v-deep .upload-demo .el-upload {
  width: 100%;
}

.upload ::v-deep .upload-demo .el-button {
  width: 100%;
  height: 50px;
  margin-top: 40px;
  line-height: 50px;
  color: #000;
  text-align: center;
  cursor: pointer;
  background: #dddd;
  border-color: transparent;
}
</style>