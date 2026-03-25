<template>
  <div class="vacation">
    <div class="vacation-header">
      <div class="vacation-home" @click="home">首页</div>
      <span>></span>
      <div>假期设置</div>
    </div>
    <div class="vacation-titview">
      <div>假期设置</div>
    </div>
    <div class="vacation-head">
      <p class="tit">Amazon.com</p>
      <el-radio-group v-model="radio" class="ml-4">
        <el-radio label="0" size="large">在售</el-radio>
        <el-radio label="1" size="large">不可售</el-radio>
      </el-radio-group>
    </div>
    <div class="vacation-foter">
      <div class="vacationCancel" @click="home">取消</div>
      <div class="vacationSubmit" @click="save">保存</div>
    </div>
    <foter/>
  </div>
</template>

<script lang="ts" setup name="">
import { ref, onMounted } from "vue"
import { useRouter, useRoute  } from "vue-router"
import { ElNotification   } from 'element-plus'
import { updateInfo } from '@/api/amazon/index.ts'
import foter from "@/views/Amazon/foter/foter.vue"
const router = useRouter()
const route = useRoute()
const id = ref()
const radio = ref('0')


onMounted(()=>{
  radio.value = route.query.vacation
})

const save = async() => {
  const result = await updateInfo({
    vacation: radio.value,
    id: route.query.id
  })
  if(result){
    ElNotification.success({ title: "保存成功" })
    setTimeout(() => {
      router.go(-1)
    },500)
    return
  }else{
    console.log("保存失败")
    return
  }
}



const home = () => {
  router.go(-1)
}
</script>

<style scoped>
  .vacation{
    padding: 10px 20px;
  }

  .vacation-header{
    display: flex;
    align-items: center;
    font-size: 15px;
  }

  .vacation-home{
    font-weight: 600;
    cursor: pointer;
  }

  .vacation-header span{
    margin: 0 5px;
  }

  .vacation-titview{
    display: flex;
    padding: 10px 0;
    font-size: 12px;
    font-weight: 600;
    color: #e77600;
    justify-content: space-between;
  }

  .vacation-head{
    display: flex;
    margin-top: 30px;
    border-bottom: 1px solid #ddd;
  }

  .vacation-head .tit{
    margin-right: 100px;
    font-size: 13px;
    font-weight: 600;
  }

  .vacation-foter{
    display: flex;
    flex-direction: row;
    align-items: center;
    justify-content: center;
    margin-top: 20px;
    font-size: 13px;
  }

  .vacation-foter div{
    width: 60px;
    height: 25px;
    line-height: 25px;
    text-align: center;
    cursor: pointer;
  }

  .vacationCancel{
    margin-right: 10px;
    background: #e7e9ec;
  }

  .vacationSubmit{
    background: #febd69;
  }
</style>