<template>
  <div class="question">
    <div class="title">{{ info?.title }}</div>
    <div class="container" v-html="info?.content"></div>
  </div>
</template>

<script lang="ts" setup name="">
import { onMounted, ref } from "vue"
import { noticesInfo } from '@/api/amazon/index.ts'

const info = ref();


onMounted(async()=>{
  const result = await noticesInfo({
    id: 2
  })
  console.log(result)
  info.value = result
})


</script>

<style scoped>
  .question{
    padding: 30px;
  }

  .title{
    font-size: 20px;
  }

  .container{
    margin-top: 20px;
    font-size: 12px;
  }
</style>