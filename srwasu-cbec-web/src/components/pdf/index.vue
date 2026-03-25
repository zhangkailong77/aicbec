<!--
 * @Author: lijiangdong
 * @Date: 2024-02-27 11:32:40
 * @LastEditTime: 2024-02-27 11:32:43
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\components\pdf\index.vue
 * @Description: pdf查看
-->

<template>
  <div class="container">
    <iframe :src="pdfUrl" @load="removeButtons" width="100%" height="100%"></iframe>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
interface Props {
  url: string; // pdf文件地址
}
const props = defineProps<Props>();
const pdfUrl = ref(''); // pdf文件地址
const fileUrl = '/pdfjs-4.0.379-dist/web/viewer.html?file='; // pdfjs文件地址

onMounted(() => {
  pdfUrl.value = fileUrl + encodeURIComponent(props.url);
});

const removeButtons = () => {
  const iframe = document.querySelector('iframe');
  if (!iframe) return;
  
  try {
    const iframeDocument = iframe.contentDocument || iframe.contentWindow?.document;
    if (!iframeDocument) return;

    // 隐藏下载和打印按钮
    const downloadButton = iframeDocument.getElementById('download');
    const printButton = iframeDocument.getElementById('print');

    if (downloadButton) downloadButton.style.display = 'none';
    if (printButton) printButton.style.display = 'none';
  } catch (error) {
    console.warn('无法访问iframe内容，可能是跨域限制:', error);
  }
};
</script>


<style scoped lang="scss">
.container {
  width: 100%;
  height: 100%;
}
iframe {
  /* 隐藏下载和打印按钮 */
  #download, #print {
    display: none !important;
  }
}
</style>
  