<template>
  <div class="file">
    <div class="file-title">{{ info?.title }}</div>
    <div class="box" v-html="info?.content"></div>
  </div>
</template>

<script lang="ts" setup name="File">
import { onMounted, ref } from "vue"
import { noticesInfo } from '@/api/amazon/index.ts'
const info = ref();

onMounted(async()=>{
  const result = await noticesInfo({
    id: 1
  })
  console.log(result)
  info.value = result
})

</script>

<style scoped >
.file{
  padding: 25px;
}

.file-title{
  margin-bottom: 20px;
  font-size: 18px;
  font-weight: 500;
}

.box{
  margin-top: 25px;
}

.tit{
  margin: 0;
  font-size: 12px;
  font-weight: 600;
}

.txt{
  margin: 0;
  font-size: 12px;
}
</style>
