<template>
  <div class="wrap">
    <div class="wrap-box">
      <div class="headerlogo">
        <img class="logo" src="@/assets/imgs/amaz/registerlogo.png" />
      </div>
      <div class="tab-box">
        <div class="tab-div-tit">创建账户</div>
        <div class="tab-line">
          <span class="span">您的姓名</span>
          <el-input v-model="name" placeholder="请输入您的姓名" />
        </div>
        <div class="tab-line">
          <span class="span">邮箱地址</span>
          <el-input v-model="email" placeholder="请输入邮箱地址" />
        </div>
        <div class="tab-line">
          <span class="span">密码</span>
          <el-input v-model="pasword" type="password" placeholder="请输入密码" />
          <span class="span">密码必须至少为6个字符</span>
        </div>
        <div class="tab-line">
          <span class="span">再次输入密码</span>
          <el-input v-model="confirmPasword" type="password" placeholder="请确认密码" />
        </div>
        <div class="tab-line">
          <span class="span-tit">请输入您看到的字符</span>
          <div class="yzdiv">
            <img class="yzimg" src="@/assets/imgs/amaz/yz.jfif" />
          </div>
        </div>
        <div class="tab-line">
          <span class="span">输入字符</span>
          <el-input v-model="yzcode" placeholder="请输入验证字符" />
        </div>
        <div class="create-btn" @click="createAccount">创建您的 Amazon 账户</div>
        <div class="tab-foter">
          创建账户，即视为您同意遵守 Amazon 的<span>使用条件</span>和<span>隐私声明。</span>
        </div>
      </div>
      <div class="foter">
        <div class="foter-header">
          <span>使用条件</span>
          <span>隐私声明</span>
          <span>帮助</span>
        </div>
        <div class="foter-tisp">版权所有 © 1999-2021 年，亚马逊公司或其附属公司</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref  } from "vue"
import { ElMessage } from 'element-plus'
import { useRouter  } from "vue-router"
const router = useRouter()
const name = ref('');
const email = ref();
const pasword = ref('');
const confirmPasword = ref('');
const yzcode = ref('');
const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,4}$/;

const createAccount = () => {
  if(!name.value){
    ElMessage.error('请输入您的姓名');
    return
  }else if(!email.value){
    ElMessage.error('请输入邮箱地址');
    return
  }else if(!emailRegex.test(email.value)){
    ElMessage.error('请输入正确的邮箱地址');
    return
  }else if(!pasword.value){
    ElMessage.error('请输入密码');
    return
  }else if(pasword.value.length<6){
    ElMessage.error('密码至少为6个字符');
    return
  }else if(!confirmPasword.value){
    ElMessage.error('请再次输入密码');
    return
  }else if(pasword.value != confirmPasword.value){
    ElMessage.error('密码不一致请重新输入');
    return
  }else
   if(!yzcode.value){
    ElMessage.error('请输入验证字符');
    return
  }else if(yzcode.value != '5374'){
    ElMessage.error('请输入正确的验证字符');
    return
  }
  
  let account = {
    email: email.value,
    pasword: pasword.value,
    username:name.value
  }
  localStorage.setItem('account',JSON.stringify(account))
  router.push({ 
    path: '/registerEmail'
  })

  
}

</script>

<style scoped >
.wrap{
  width: 100%;
	height: 100vh;
  margin: 0 auto;
	overflow-y: scroll;
}

.wrap-box{
  display: flex;
  width: 380px;
  height: auto;
  padding: 50px 0;
  margin: auto;
  box-sizing: border-box;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.headerlogo{
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.logo{
  height: 30px;
}

.tab-box{
  width: 100%;
  padding: 20px 10px;
  margin-top: 20px;
  border: 1px solid #ddd;
  box-sizing: border-box;
}

.tab-div-tit{
  font-size: 20px;
}

.tab-line{
  margin-top: 10px;
}

.tab-line .span{
  font-size: 12px;
}

.tab-line .span-tit{
  font-size: 14px;
}

.tab-line .yzdiv{
  display: flex;
  margin-top: 10px;
  box-sizing: border-box;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.tab-line .yzdiv .yzimg{
  width: 80%;
  height: 100px;
}

.create-btn{
  width: 100%;
  height: 30px;
  padding: 5px 0;
  margin-top: 30px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.tab-foter{
  margin-top: 10px;
  font-size: 12px;
}

.tab-foter span{
  color: #aaa;
}

.foter{
  padding: 30px 0;
}

.foter-header{
  display: flex;
  font-size: 13px;
  color: #999;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.foter-header span:nth-child(2){
  margin: 0 30px;
}

.foter-tisp{
  margin-top: 20px;
  font-size: 12px;
}
</style>