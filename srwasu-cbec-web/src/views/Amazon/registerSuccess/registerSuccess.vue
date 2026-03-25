<template>
  <div class="success">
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
      <div class="TopSteps">
        <el-steps :active="active" align-center finish-status="success">
          <el-step title="企业信息" />
          <el-step title="卖家信息" />
          <el-step title="账单存款" />
          <el-step title="商品信息" />
        </el-steps>
      </div>
      <div class="wrap-content">
        <div v-if="active == 0">
          <div class="content-tit">企业信息</div>
          <div class="content-tisp">我代表具有有效的营业执照的公司或企业管理该账户</div>
          <div class="content-box">
            <div class="content-info">
              <div class="info-header">
                <el-radio-group v-model="farenradio">
                  <el-radio label="法定代表人" size="large">法定代表人</el-radio>
                  <el-radio label="董事或代表人" size="large">董事或代表人</el-radio>
                </el-radio-group>
              </div>
              <div class="info-line">
                <div class="tit">身份信息</div>
                <div class="info-div-input">
                  <el-select v-model="identity" placeholder="选择身份信息" size="large" class="input">
                    <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
                  </el-select>
                  <el-input size="large" v-model="shenfen" class="input" placeholder="证件号码" />
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">有效期</div>
                    <el-date-picker
v-model="youxiao" type="date" placeholder="选择日期" :disabled-date="disabledDate"
                      size="large" class="input" format="YYYY-MM-DD " value-format="YYYY-MM-DD " />
                  </div>
                  <div class="div">
                    <div class="tit">签发国</div>
                    <el-select v-model="qianfaguo" placeholder="选择国家/地区" size="large" class="input">
                      <el-option
v-for="item in country" :key="item.id" :label="item.countryName"
                        :value="item.countryName" />
                    </el-select>
                  </div>
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">名字</div>
                    <el-input size="large" v-model="mingzi" class="input" placeholder="请输入名字" />
                  </div>
                  <div class="div">
                    <div class="tit">姓氏</div>
                    <el-input size="large" v-model="xingshi" class="input" placeholder="请输入姓氏" />
                  </div>
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">出生日期</div>
                    <el-date-picker
v-model="chusheng" type="date" placeholder="选择日期" :disabled-date="beborndDate"
                      size="large" class="input" format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                  </div>
                  <div class="div"></div>
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">用于向州或联邦政府登记的企业名称</div>
                    <el-input size="large" v-model="qiyename" class="input" />
                  </div>
                  <div class="div"></div>
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">营业执照编号</div>
                    <el-input size="large" v-model="yingye" class="input" />
                  </div>
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">公司地址</div>
            
                    <el-radio-group class="gongsi" v-model="compayVal">
                      <el-radio v-for="(item, index) in compayAddress" :key="index" :label="item">
                       {{ item.text }}
                      </el-radio>
                    </el-radio-group>
                    <div class="tianjia" @click="addAddress">+添加不同的公司地址</div>
                  </div>
                </div>
                <div class="active0next">
                  <div @click="activeNext">下一步</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <div v-if="active == 1">
          <div class="content-tit">告诉我们您的业务</div>
          <div class="content-box">
            <div class="content-info">
              <div class="info-line-div">
                <div class="div" style="margin-right: 0">
                  <div class="tit">街道地址</div>
                  <el-input size="large" v-model="jiedao" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">国家/地区</div>
                  <el-select v-model="guojia" placeholder="选择国家/地区" size="large" class="input">
                    <el-option
v-for="item in country" :key="item.id" :label="item.countryName"
                      :value="item.countryName" />
                  </el-select>
                </div>
                <div class="div">
                  <div class="tit">州/地区/省</div>
                  <el-input size="large" v-model="zhouarea" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">市/镇</div>
                  <el-input size="large" v-model="shizhenarea" class="input" />
                </div>
                <div class="div">
                  <div class="tit">邮编</div>
                  <el-input size="large" v-model="maiyoubian" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">选择唯一的公司显示名称</div>
                  <el-input size="large" v-model="weiyigongsi" class="input" />
                </div>
                <div class="div"></div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">如果在线销售商品，请输入网站URL（可选）</div>
                  <el-input size="large" v-model="wangzhan" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">选择接受PIN的选项，以验证您的电话号码</div>
                  <el-radio-group v-model="pinradio">
                    <el-radio label="电话" size="large">电话</el-radio>
                    <el-radio label="SMS" size="large">SMS</el-radio>
                  </el-radio-group>
                </div>
              </div>
              <template v-if="pinradio == '电话'">
                <div class="info-line-div">
                  <img class="imgs" src="@/assets/imgs/amaz/yz.jfif" />
                </div>
                <div class="info-line-div">
                  <div class="div">
                    <div class="tit">请输入以上字符</div>
                    <div class="div-input">
                      <el-input v-model="zifuyanzheng" />
                    </div>
                  </div>
                  <div class="div"></div>
                </div>
              </template>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">手机号码</div>
                  <el-input size="large" v-model="shoujitel" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">电话验证</div>
                  <div class="div-input">
                    <el-input size="large" v-model="yanzhengma" placeholder="输入PIN" />
                    <span class="div-btn" @click="lianxi" style="width: 200px">获取验证码</span>
                  </div>
                </div>
                <div class="div"></div>
              </div>
              <div class="active1next">
                <div class="shangyibu" @click="active1prev">上一步</div>
                <div class="xiayibu" @click="activ1eNext">下一步</div>
              </div>
            </div>
          </div>
        </div>
        <div v-if="active == 2">
          <div class="content-tit">设置您的收款方式</div>
          <div class="content-box">
            <div class="content-info">
              <div class="plan">
                <div class="info-tit1">您的出售计划：</div>
                <div class="info-tit2">专业销售计划</div>
              </div>
              <div class="info-tisp">月服服务：SGD29.95+其他销售费用。在 2021 年 6 月 30 日前无需支付月度订阅费。</div>
              <div class="info-line-div">
                <div class="div">
                  <div class="div-input">
                    <el-checkbox v-model="checked1" label="亚马逊物流" size="large" />
                  </div>
                  <div>获得访问亚马逊遗留配送资源和专业知识、饱受赞誉的客户服务以及Prime和免费配送选项的权限。
                    按时用付费</div>
                </div>
              </div>
              <div class="info-card">
                <div class="info-line-div">
                  <div class="tit">您的银行卡信息</div>
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">卡号</div>
                  <el-input size="large" v-model="kahao" />
                </div>

              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">持卡人姓名</div>
                  <el-input size="large" v-model="chikaname" class="input" />
                </div>
              </div>
              <div class="info-line-div">
                <div class="div">
                  <div class="tit">账单地址</div>
                  <el-radio-group class="gongsi" v-model="radio">
                    <el-radio v-for="(item, index) in adres" :key="index" :label="item">
                      {{item.text || ''}}
                    </el-radio>
                  </el-radio-group>
                  <div class="tianjia" @click="addAddress">+添加不同的账单地址</div>
                </div>
              </div>
              <div class="active2next">
                <div class="shangyibu" @click="active2prev">上一步</div>
                <div class="xiayibu" @click="activ2eNext">下一步</div>
              </div>
            </div>
          </div>

          <!-- -->
        </div>
        <div v-if="active == 3">
          <div class="content-tit">商品信息</div>
          <div class="content-box">
            <div class="content-info" style="width: 600px">
              <div class="info-line-div info-line-border">
                <div class="div">
                  <div class="tit">店铺名称</div>
                  <el-input size="large" v-model="dianpuname" class="input" />
                </div>
              </div>

              <div class="info-line-div info-line-border">
                <div class="div">
                  <div class="tit">您的商品是否全都拥有通用商品编码（UPC）？</div>
                  <el-radio-group v-model="bianmaradio">
                    <el-radio label="是" size="large">是</el-radio>
                    <el-radio label="否" size="large">否</el-radio>
                  </el-radio-group>
                </div>
              </div>

              <div class="info-line-div info-line-border">
                <div class="div">
                  <div class="tit">对于您想要在亚马逊上销售的任何商品，您是制造商还是品牌所有者
                    （或品牌代理或者代表）？</div>
                  <el-radio-group v-model="daileiradio">
                    <el-radio label="是" size="large">制造商</el-radio>
                    <el-radio label="否" size="large">品牌所有者（品牌代理）</el-radio>
                  </el-radio-group>
                </div>
              </div>
              <div class="active3next">
                <div class="shangyibu" @click="active3prev">上一步</div>
                <div class="xiayibu" @click="activ3eNext">下一步</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 添加不同的公司地址弹窗 -->
      <el-dialog v-model="dialogVisible" title="" width="50%" :before-close="handleClose">
        <div class="eldialog-box">
          <div class="eldialog-line">
            <div class="eldialog-div">
              <div class="eldialog-tit">国家/地区</div>
              <el-select v-model="adresVal" placeholder="选择国家/地区" size="large" class="input">
                <el-option v-for="item in country" :key="item.id" :label="item.countryName" :value="item.countryName" />
              </el-select>
            </div>
            <div class="eldialog-div">
              <div class="eldialog-tit">邮编</div>
              <el-input size="large" v-model="youbian" class="input" placeholder="请填写邮编" />
            </div>
          </div>
          <div class="eldialog-line">
            <div class="eldialog-div">
              <div class="eldialog-tit">州/地区/省</div>
              <el-input size="large" v-model="area" class="input" placeholder="州/地区/省" />
            </div>
            <div class="eldialog-div">
              <div class="eldialog-tit">市/镇</div>
              <el-input size="large" v-model="city" class="input" placeholder="市/镇" />
            </div>
          </div>
          <div class="eldialog-line">
            <div class="eldialog-div" style="margin-right: 0">
              <div class="eldialog-tit">街道地址</div>
              <el-input size="large" v-model="street1" class="input" placeholder="详细地址" />
            </div>
          </div>
          <div class="eldialog-line">
            <div class="eldialog-div" style="margin-right: 0">
              <div class="eldialog-tit">地址2</div>
              <el-input size="large" v-model="street2" class="input" placeholder="详细地址" />
            </div>
          </div>
        </div>
        <template #footer>
          <div class="dialog-foter">
            <span class="dialog-footer">
              <el-button type="primary" @click="tianjiaAdres"> 添加 </el-button>
            </span>
          </div>
        </template>
      </el-dialog>
      <registerFoter />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ElMessage, ElMessageBox, ElNotification } from 'element-plus'
import { onMounted, ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import registerFoter from '@/views/Amazon/registerFoter/registerFoter.vue'
import { reduce } from 'lodash-es'
import { nationalColumn } from '@/api/amazon/index.ts'
const router = useRouter()
const active = ref(0)
const farenradio = ref('法定代表人')
const pinradio = ref('电话')
const identity = ref('') //身份信息
const qianfaguo = ref('') //签发国
const qianfaguoImg = ref() //签发国图片
const youxiao = ref('') //有效期
const chusheng = ref('') //出生日期
const dialogVisible = ref(false) //添加不通的公司地址
const adresVal = ref('') //添加地址的国家地区
const youbian = ref() // 添加地址的邮编
const area = ref() //添加地址的州/地区
const city = ref() //添加地址的市/镇
const street1 = ref() //添加地址的街道地址1
const street2 = ref() //添加地址的地址2
const adres = reactive([])
const compayAddress = reactive([]) // 公司地址
const compayVal = ref()
const index = ref(1)
const radio = ref()
const checked1 = ref(true)

const shenfen = ref('')
const mingzi = ref()
const xingshi = ref()
const qiyename = ref()
const yingye = ref()

//买家信息
const jiedao = ref()
const guojia = ref()
const zhouarea = ref()
const shizhenarea = ref()
const maiyoubian = ref()
const weiyigongsi = ref()
const wangzhan = ref()
const zifuyanzheng = ref()
const shoujitel = ref()
const regex = /^1[3-9]\d{9}$/ //手机号码正则验证
const yanzhengma = ref()
const randomCode = ref()

//账单存款
const kahao = ref()
const chikaname = ref()

//商品信息
const dianpuname = ref()
const bianmaradio = ref('否')
const daileiradio = ref('否')

//有效期
const disabledDate = (time: Date) => {
  return time.getTime() < Date.now()
}

//出生日期
const beborndDate = (time: Date) => {
  return time.getTime() > Date.now()
}

//身份信息
const options = [
  { value: '身份证', label: '身份证' },
  { value: '护照', label: '护照' },
  { value: '港澳通行证', label: '港澳通行证' },
  { value: '外国人居住证', label: '外国人居住证' }
]

//签发国
const country = ref()

onMounted(async () => {
  ElMessage({
    message: '注册成功',
    type: 'success'
  })

  //获取国家列
  const result = await nationalColumn({})
  country.value = result.list.sort((a, b) => a.id - b.id)
})

const chineseIDCardRegex = /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/ //身份证号码正则
const chinesePassportRegex = /^1[45][0-9]{7}$|G[0-9]{8}$|P[0-9]{7}$|S[0-9]{7,8}$|D[0-9]+$/ //护照号码正则
const hongKongMacaoPassRegex = /^[HMhm]{1}([0-9]{10}|[0-9]{8})$/ //港澳通行证正则
const foreignerResidencePermitRegex = /^[a-zA-Z0-9]{3,21}$/ //外国人居住证正则

function every() {
  if (!youxiao.value) {
    ElNotification.error({ title: '请选择证件有效期' })
    return
  } else if (!qianfaguo.value) {
    ElNotification.error({ title: '请选择签发国' })
    return
  } else if (!mingzi.value) {
    ElNotification.error({ title: '名字不能为空' })
    return
  } else if (!xingshi.value) {
    ElNotification.error({ title: '姓氏不能为空' })
    return
  } else if (!chusheng.value) {
    ElNotification.error({ title: '请选择出生日期' })
    return
  } else if (!qiyename.value) {
    ElNotification.error({ title: '企业名称不能为空' })
    return
  } else if (!yingye.value) {
    ElNotification.error({ title: '营业执照编号不能为空' })
    return
  } else if (Object.keys(compayAddress).length === 0) {
    ElNotification.error({ title: '请添加公司地址' })
    return
  } else if (!compayVal.value) {
    ElNotification.error({ title: '请选择公司地址' })
    return
  } else if (compayVal.value) {
    active.value = 1
    return
  }
}

//企业信息下一步
const activeNext = () => {
  country.value.forEach((item) => {
    if (item.countryName == qianfaguo.value) {
      qianfaguoImg.value = item.countryImg
    }
  })

  if (!identity.value) {
    ElNotification.error({ title: '请选择身份信息' })
    return
  }
  console.log(identity.value)
  if (identity.value == '身份证') {
    if (!shenfen.value) {
      ElNotification.error({ title: '请输入身份证号码' })
      return
    } else if (!chineseIDCardRegex.test(shenfen.value)) {
      ElNotification.error({ title: '请输入合法身份证号' })
      return
    } else {
      every()
      return
    }
  } else if (identity.value == '护照') {
    if (!shenfen.value) {
      ElNotification.error({ title: '请输入护照号码' })
      return
    } else if (!chinesePassportRegex.test(shenfen.value)) {
      ElNotification.error({ title: '请输入合法的护照号码' })
      return
    } else {
      every()
      return
    }
  } else if (identity.value == '港澳通行证') {
    if (!shenfen.value) {
      ElNotification.error({ title: '请输入的港澳通行证号码' })
      return
    } else if (!hongKongMacaoPassRegex.test(shenfen.value)) {
      ElNotification.error({ title: '请输入合法的港澳通行证号码' })
      return
    } else {
      every()
      return
    }
  } else if (identity.value == '外国人居住证') {
    if (!shenfen.value) {
      ElNotification.error({ title: '请输入外国人居住证号码' })
      return
    } else if (foreignerResidencePermitRegex.test(shenfen.value)) {
      ElNotification.error({ title: '请输入合法的外国人居住证号码' })
      return
    } else {
      every()
      return
    }
  }
}

//买家信息上一步
const active1prev = () => {
  active.value = 0
}
//买家信息下一步
const activ1eNext = () => {
  if (!jiedao.value) {
    ElNotification.error({ title: '街道信息不能为空' })
    return
  } else if (!guojia.value) {
    ElNotification.error({ title: '请选择国家/地区' })
    return
  } else if (!zhouarea.value) {
    ElNotification.error({ title: '州/地区/省不能为空' })
    return
  } else if (!shizhenarea.value) {
    ElNotification.error({ title: '市/镇不能为空' })
    return
  } else if (!maiyoubian.value) {
    ElNotification.error({ title: '邮编不能为空' })
    return
  } else if (!/^[1-9]\d{5}$/.test(maiyoubian.value)) {
    ElNotification.error({ title: '请输入正确的6位邮编' })
    return
  } else if (!weiyigongsi.value) {
    ElNotification.error({ title: '唯一的公司显示名称不能为空' })
    return
  } else if (!zifuyanzheng.value && pinradio.value == '电话') {
    ElNotification.error({ title: '请输入图形验证码' })
    return
  } else if (zifuyanzheng.value != '5374' && pinradio.value == '电话') {
    ElNotification.error({ title: '请输入正确的验证码' })
    return
  } else if (!shoujitel.value) {
    ElNotification.error({ title: '手机号码不能为空' })
    return
  } else if (!regex.test(shoujitel.value)) {
    ElNotification.error({ title: '请输入正确的11位手机号码' })
    return
  } else if (shoujitel.value < 11) {
    ElNotification.error({ title: '请输入正确的11位手机号码' })
    return
  } else if (!yanzhengma.value) {
    ElNotification.error({ title: '请填写验证码' })
    return
  } else if (yanzhengma.value != randomCode.value) {
    ElNotification.error({ title: '请填写正确的验证码' })
    return
  } else {
    active.value = 2
  }
}

const generateRandomCode = () => {
  let code = ''
  for (let i = 0; i < 6; i++) {
    code += Math.floor(Math.random() * 10) // 生成一个0到9之间的随机数字
  }
  return code
}
//卖家信息电话验证
const lianxi = () => {
  randomCode.value = generateRandomCode()
  yanzhengma.value = randomCode.value
}

//账单存款上一步
const active2prev = () => {
  active.value = 1
}

//账单存款下一步
const activ2eNext = () => {
  if (!kahao.value) {
    ElNotification.error({ title: '卡号不能为空' })
    return
  } else if (!/^\d{16,19}$/.test(kahao.value)) {
    ElNotification.error({ title: '请输入16位或17位或19位银行卡号' })
    return
  } else if (!chikaname.value) {
    ElNotification.error({ title: '持卡人姓名不能为空' })
    return
  } else if (Object.keys(adres).length === 0) {
    ElNotification.error({ title: '请添加账单地址' })
    return
  } else if (!radio.value) {
    ElNotification.error({ title: '请选择账单地址' })
    return
  } else if (radio.value) {
    active.value = 3
    return
  }
}

//商品信息上一步
const active3prev = () => {
  active.value = 2
}

//商品信息下一步
const activ3eNext = () => {
  if (!dianpuname.value) {
    ElNotification.error({ title: '请填写店铺名称' })
    return
  }

  let paramsss = {
    farenradio: farenradio.value, //法定代表人
    identity: identity.value, //身份信息
    shenfen: shenfen.value, //证件号码
    youxiao: youxiao.value, //有效期
    qianfaguo: qianfaguo.value, //签发国
    qianfaguoImg: qianfaguoImg.value, //签发国图片
    mingzi: mingzi.value, //名字
    xingshi: xingshi.value, //姓氏
    chusheng: chusheng.value, //出生日期
    qiyename: qiyename.value, //企业名称
    yingye: yingye.value, //营业执照号
    province: area.value,
    adsProvince: compayVal.value.area,
    youbian: compayVal.value.youbian, //地址邮编
    gongsiAdres: compayVal.value, //公司地址

    jiedao: jiedao.value, //街道地址
    guojia: guojia.value, //国家地区
    zhouarea: zhouarea.value, //州地区
    shizhenarea: shizhenarea.value, //市镇
    maiyoubian: maiyoubian.value, //邮编
    weiyigongsi: weiyigongsi.value, //唯一公司显示名称
    wangzhan: wangzhan.value, //网站URL
    pinradio: pinradio.value, //pin选择
    zifuyanzheng: zifuyanzheng.value, //字符验证
    shoujitel: shoujitel.value, //手机号码
    yanzhengma: yanzhengma.value, //收集验证码

    checked1: checked1.value, //亚马逊物流
    kahao: kahao.value, //卡号
    chikaname: chikaname.value, //持卡人姓名
    zhangdanProvince: radio.value.area,
    zhangdanAdres: radio.value, //账单地址
    dianpuname: dianpuname.value,
    bianmaradio: bianmaradio.value, //商品编码UPC
    daileiradio: daileiradio.value //品牌所有者
  }

  localStorage.setItem('accountInfo', JSON.stringify(paramsss))
  router.push({
    path: '/registerIdentity'
  })
}

//添加不通公司地址
const addAddress = (e) => {
  dialogVisible.value = true
}

//添加地址
const tianjiaAdres = () => {
  if (!adresVal.value) {
    ElNotification({
      title: '请选择国家/地区',
      type: 'error'
    })
    return
  } else if (!youbian.value) {
    ElNotification({
      title: '邮编不能为空',
      type: 'error'
    })
    return
  } else if (!/^[1-9]\d{5}$/.test(youbian.value)) {
    ElNotification({
      title: '请输入正确的6位邮编格式',
      type: 'error'
    })
    return
  } else if (!area.value) {
    ElNotification({
      title: '州/地区/省不能为空',
      type: 'error'
    })
    return
  } else if (!city.value) {
    ElNotification({
      title: '市/镇不能为空',
      type: 'error'
    })
    return
  } else if (!street1.value) {
    ElNotification({
      title: '街道地址不能为空',
      type: 'error'
    })
    return
  }
  dialogVisible.value = false
  ElMessage.success('添加成功')

  index.value++;

  if (active.value == 0) {
    let textArr = [street1.value, city.value, area.value, youbian.value, adresVal.value]
    let newText = textArr.filter(itc => itc)
    compayAddress.push({
      adresVal: adresVal.value,
      youbian: youbian.value,
      area: area.value,
      city: city.value,
      street1: street1.value,
      label: index.value,
      text: newText.join(',')
    })
  } else if (active.value == 2) {
    let textArr = [street1.value, city.value, area.value, youbian.value, adresVal.value]
    let newText = textArr.filter(itc => itc)
    adres.push({
      adresVal: adresVal.value,
      youbian: youbian.value,
      area: area.value,
      city: city.value,
      street1: street1.value,
      label: index.value,
      text: newText.join(',')
    })
  }
  adresVal.value = ''
  youbian.value = ''
  area.value = ''
  city.value = ''
  street1.value = ''
  street2.value = ''
}
</script>

<style scoped>
.success {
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
  padding: 20px;
  background: #fff;
  box-shadow: 0 2px 5px #ccc;
  box-sizing: border-box;
}

.TopSteps ::v-deep .is-finish .el-step__icon,
.TopSteps ::v-deep .is-process {
  color: #c45500;
  border-color: #c45500;
}

.wrap-content {
  margin-top: 40px;
}

.content-tit {
  font-size: 25px;
  font-weight: 700;
  text-align: center;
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

.info-header ::v-deep .el-radio {
  margin-right: 300px;
}

.info-line .tit {
  margin-top: 20px;
  font-size: 18px;
}

.info-div-input {
  display: flex;
}

.info-div-input .input {
  flex: 1;
}

.info-div-input .input:first-child,
.info-line-div .div:first-child {
  margin-right: 20px;
}

.info-line-div {
  display: flex;
  margin-top: 10px;
}

.info-line-div .div {
  flex: 1;
}

.info-line-div .div ::v-deep .input {
  width: 100%;
}

.info-line-div .imgs {
  width: 200px;
  height: 100px;
}

.info-line-div .div-input {
  display: flex;
  align-items: center;
}

.info-line-div .div-input .div-btn {
  width: 100px;
  height: 30px;
  margin-left: 20px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.gongsi {
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  align-items: flex-start;
}

.tianjia {
  padding: 20px 0;
  color: #0066c0;
  cursor: pointer;
}

.active0next,
.active1next,
.active2next,
.active3next {
  display: flex;
  justify-content: center;
  padding: 30px 0 100px;
}

.active1next,
.active2next,
.active3next {
  margin-top: 50px;
}

.active0next div,
.active1next .xiayibu,
.active2next .xiayibu,
.active3next .xiayibu {
  width: 300px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.active1next .shangyibu,
.active2next .shangyibu,
.active3next .shangyibu {
  width: 300px;
  height: 40px;
  margin-right: 20px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
}

.plan {
  padding: 10px 0 20px;
  box-sizing: border-box;
}

.info-tit1 {
  font-size: 22px;
}

.info-tit2 {
  font-size: 20px;
}

.info-tisp {
  font-size: 20px;
  color: #565959;
}

.info-card .tit {
  margin: 30px 0;
  font-size: 20px;
  color: #565959;
}

.info-line-border {
  padding: 0 0 20px;
  border-bottom: 1px solid #e8e8e8;
}

.info-line-border .div:first-child {
  margin-right: 0;
}

.info-line-border ::v-deep .el-radio-group {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
}

/* 添加不同的公司地址弹窗start */
.eldialog-line {
  display: flex;
  margin-top: 20px;
}

.eldialog-line .eldialog-div {
  flex: 1;
}

.eldialog-line .eldialog-div:first-child {
  margin-right: 20px;
}

.eldialog-div ::v-deep .input {
  width: 100%;
}

.dialog-foter ::v-deep {
  display: flex;
  justify-content: center;
}

.dialog-foter ::v-deep .dialog-footer .el-button--primary {
  width: 200px;
  height: 40px;
  color: #000;
  background: #febd69;
  border: 1px solid #febd69;
}
</style>
