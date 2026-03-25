<template>
  <div class="page-view-container">
    <h3>设置</h3>
    <div class="box">
      <div class="profile-header">
        <div class="profile-header-avatar">
          <div class="image-card">
            <img src="https://lzd-img-global.slatic.net/g/shop/89bc410361311df361e0a6a2e5787948.png_80x80q80.png_.webp" alt=""/>
          </div>
        </div>
        <div class="profile-header-desc">
          <h4>Southocean_Thai</h4>
          <p>卖家ID: TH1JNE0S4F</p>
          <p>店铺地址: https://www.lazada.co.th/shop/southocean-thai</p>
        </div>
      </div>
      <el-row :gutter="20">
        <el-col :span="4">
          <div style="margin-left: 10px;">
            <h4>个人资料完整度</h4>
          </div>
          <div>
            <img src="@/assets/imgs/echarts.png" alt=""/>
          </div>
        </el-col>
        <el-col :span="20">
          <div>
            <h4>完成任务</h4>
            <p class="task">30% sellers register in same day with you has finished all the profile information and get professional ops now</p>
          </div>
              <el-row :gutter="20">
                  <el-col :span="6" v-for="(item,index) in topTextList" :key="index" style="margin-top: 20px;">
                    <div class="top-flexbox">
                      <p>{{item.name}}</p>
                      <el-icon class="top-flexbox-icon"> <CirclePlus color='#1a71ff'/></el-icon>
                    </div>
                  </el-col>
              </el-row>
        </el-col>
      </el-row>
      <el-divider />
      <h4>商家信息</h4>
      <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in MerchantInformation" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
       <h4>财务</h4>
       <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in financeList" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
       <h4>物流</h4>
          <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in logisticsList" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
      <h4>用户管理</h4>
          <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in userList" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
      <h4>聊天</h4>
          <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in chatList" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
      <h4>系统</h4>
          <el-row :gutter="20">
        <el-col :span=6 v-for="(item,index) in systemList" :key="index">
          <div class="box-soun">
            <img :src=item.img alt=""/>
            <div class="config-item-info">
              <p>{{item.text}}</p>
              <p>{{item.mesg}}</p>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>
<script lang="ts" setup>
import { CirclePlus } from '@element-plus/icons-vue'
const topTextList=[{name:'线上店铺经验'},{name:'线下店铺经验'},{name:'供应链'},{name:'社交媒体'},{name:'Lazada店铺计划'},{name:'品牌信息'}]
const MerchantInformation=[
  {
    img:'https://img.alicdn.com/imgextra/i3/O1CN01uo9PFN1gfuK8qQYGH_!!6000000004170-55-tps-60-60.svg',
    text:'卖家资料',
    mesg:'管理卖家档案'
  },
  {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01oyKjYW29O9pahfhQy_!!6000000008057-55-tps-60-60.svg',
    text:'商家信息',
    mesg:'您的身份信息'
  }, 
  {
    img:'https://img.alicdn.com/imgextra/i1/O1CN011VF78A1I9LO0Rut9Z_!!6000000000850-55-tps-60-60.svg',
    text:'品牌',
    mesg:'管理品牌'
  },
  {
    img:'https://img.alicdn.com/imgextra/i3/O1CN01zhmLC61vMs69yzU6N_!!6000000006159-55-tps-60-60.svg',
    text:'账户设置',
    mesg:'管理登录账户'
  },
  {
    img:'https://img.alicdn.com/imgextra/i2/O1CN01uHhvg81W6Va4vumRU_!!6000000002739-55-tps-60-60.svg',
    text:'商业经验',
    mesg:'包含邮箱账号，手机号和密码等的基础账号信息设置'
  }
]
const financeList=[
  {
    img:'https://img.alicdn.com/imgextra/i2/O1CN01sMPMUe1kldkFl0khQ_!!6000000004724-55-tps-60-60.svg',
    text:'银行账号',
    mesg:'管理银行'
  },
  {
    img:'https://img.alicdn.com/imgextra/i4/O1CN010YYh5x1cJge0HbBhZ_!!6000000003580-55-tps-60-60.svg',
    text:'佣金',
    mesg:'管理佣金'
  }, 
]
const logisticsList=[
   {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01WouGND1aXlaOajeoF_!!6000000003340-55-tps-60-60.svg',
    text:'发票号码',
    mesg:'管理发票'
  },
  {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01J2Akmc29GpUfPkXG9_!!6000000008041-55-tps-60-60.svg',
    text:'仓库',
    mesg:'您的送货地址'
  }, 
   {
    img:'	https://img.alicdn.com/imgextra/i2/O1CN014wEd4V1UhwtJMUi3T_!!6000000002550-55-tps-46-45.svg',
    text:'假日模式',
    mesg:'管理假日模式'
  },
  {
    img:'	https://img.alicdn.com/imgextra/i4/O1CN01KDbBhB1FYaMnHEDq9_!!6000000000499-55-tps-60-60.svg',
    text:'配送服务',
    mesg:'管理送货服务'
  }, 
   {
    img:'	https://img.alicdn.com/imgextra/i2/O1CN01aW29aU21QQs8f424c_!!6000000006979-55-tps-60-60.svg',
    text:'物流服务提供商',
    mesg:'管理运输提供商'
  },
  {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01SnlcTG28INDELqtYS_!!6000000007909-55-tps-60-60.svg',
    text:'营业时间',
    mesg:'管理营业时间'
  }, 
]
const  userList=[
   {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01MIyJbD1yNjgwBlq7y_!!6000000006567-55-tps-60-60.svg',
    text:'管理用户',
    mesg:'管理登录管理用户'
  },
  {
    img:'https://img.alicdn.com/imgextra/i4/O1CN01Ulg3BN1nzmpGrarHi_!!6000000005161-55-tps-60-60.svg',
    text:'管理角色',
    mesg:'管理您的登录电子邮件/电话/密码'
  }, 
]
const chatList=[
   {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01CcEdjr1poSG4ARa2A_!!6000000005407-55-tps-60-60.svg',
    text:'快速回复',
    mesg:'管理快速回复'
  },
   {
    img:'https://img.alicdn.com/imgextra/i1/O1CN01MIyJbD1yNjgwBlq7y_!!6000000006567-55-tps-60-60.svg',
    text:'自动回复',
    mesg:'管理自动回复'
  },
  {
    img:'https://img.alicdn.com/imgextra/i1/O1CN017kLpTr1uELDkFoNC7_!!6000000006005-55-tps-44-44.svg',
    text:'通知',
    mesg:'管理聊天通知'
  }, 
  {
    img:'https://img.alicdn.com/imgextra/i2/O1CN01l7gpN41YGFCk4AQPt_!!6000000003031-55-tps-60-60.svg',
    text:'聊天关键词标签',
    mesg:'管理聊天关键词标签'
  }, 
  {
    img:'	https://img.alicdn.com/imgextra/i2/O1CN014So3WJ1NN9P0jlbwW_!!6000000001557-55-tps-60-60.svg',
    text:'助理管理',
    mesg:'管理助理管理'
  }, 
]
const systemList=[
   {
    img:'https://img.alicdn.com/imgextra/i2/O1CN01LvDhym27XevToOEhT_!!6000000007807-55-tps-60-60.svg',
    text:'消息设置',
    mesg:'根据您的喜好来接收通知'
  },
  {
    img:'https://img.alicdn.com/imgextra/i2/O1CN01LvDhym27XevToOEhT_!!6000000007807-55-tps-60-60.svg',
    text:'模式设置',
    mesg:'在普通模式和简化模式之间切换'
  }, 
]
</script>
<style scoped lang="less">
.page-view-container{
    height: 100%;
    padding: 12px 0;
    margin: 0 24px;
}
.box{
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
p{
  font-size: 14px;
  margin-top: 6px;
  margin-bottom: 6px;
  color: #8C8F9D;
}
.profile-header{
  display: flex;
  border-bottom: 1px solid #efefef;
  padding-bottom: 16px;
  margin-bottom: 16px;
}
.profile-header-avatar{
  width: 80px;
  height: 80px;
  border-radius: 40px;
  overflow: hidden;
  border: 1px solid #efefef;
  margin-right: 16px;
  margin-top: 25px;
}
.image-card{
  width: 80px;
  height: 80px;
  display: flex;
  justify-content: center;
  align-items: center;
  overflow: hidden;
  position: relative;
  z-index: 0;
}
.image-card img{
  width: 100%;
  height: auto;
}
.task{
  display: inline-block;
  line-height: 16px;
  font-size: 14px;
  background-color: rgba(26,113,255,.1);
  padding: 4px 12px;
  border-radius: 12px;
  margin-bottom: 16px;
  color: #1a71ff;
  font-weight: 400;
}
.top-flexbox{
  display: flex;
  justify-content: space-between;
  background: #F8F9FD;
  border-radius:8px;
  height: 50px;
  line-height: 37px;
  padding: 0 10px;
}
.top-flexbox-icon{
  position: relative;
  top:16px;
  right: 0;
}
.box-soun{
    display: flex;
    height: 96px;
    background-color: #f9f9f9;
    border-radius: 12px;
    box-sizing: border-box;
    padding: 16px 8px;
    margin-bottom: 16px;
}
.config-item-info{
  margin-top: 4px;
  margin-left: 10px;
}
.config-item-info p:first-child{
  font-size: 18px;
  font-weight: 550;
  color: #333;
}
</style>
