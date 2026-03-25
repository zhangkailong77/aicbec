<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-01 15:04:14
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 15:53:43
 * @FilePath: dialogTips.vue
 * @Descripttion: 
-->
<template>
  <el-dialog
  align-center
      v-model="dialogVisible"
      title=""
      width="500"
      @close="handelDetail(1)"
    >
    <el-result
    icon="success"
    title="更新成功"
  >
    <template #extra>
      <el-button @click="handelDetail(1)">查看详情</el-button>
          <el-button type="primary" @click="handelDetail(2)">
            返回列表页面({{times}}s)
          </el-button>
    </template>
  </el-result>
    
    </el-dialog>
</template>

<script setup lang='ts'>
const emit = defineEmits(['update:visiable','callback'])
const router = useRouter()
const props =defineProps({
  visiable:{
    type:Boolean,
    default: false
  },
})
const times = ref(5)
const dialogVisible = computed({
  set:(val) => {emit('update:visiable',val)},
  get:() => props.visiable
})
const time = setInterval(()=>{
    times.value-=1
    if(times.value == 0){
      handelDetail(2)
      
     
    }
  },1000)
const handelDetail = (num) => {
  emit('update:visiable',false)
  clearInterval(time)
  times.value  = 0
  if(num == 1){
    return emit('callback')
  }else{
    router.go(-1)
  }
}

</script>


<style lang='scss' scoped>

</style>