<!--
 * @Author: lijiangdong
 * @Date: 2024-01-26 17:56:33
 * @LastEditTime: 2024-02-04 10:25:47
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\index.vue
 * @Description: 去发布页面
-->

<template>
  <LayoutHeader>
    <div class="page-bg">
      <section class="form-body" v-if="showCategories">
        <language-categories @next-page="showPage" />
      </section>
      <section class="form-body" v-if="!showCategories && categoriesForm.categoriesId != ''">
        <marketing @return-page="showPage" :categoriesForm="categoriesForm" />
      </section>
    </div>

    <!-- <marketing @return-page="showPage" :categoriesForm="categoriesForm" /> -->
  </LayoutHeader>
</template>

<script lang="ts" setup>
import LayoutHeader from '../components/LayoutHeader.vue'
import languageCategories from './components/languageCategories.vue'
import marketing from './components/marketing.vue'
import { ref } from 'vue'

// 获取form的值
const categoriesForm = ref<any>({
  categoriesId: ''
})

// showCategories
const showCategories = ref<boolean>(true)
const showPage = (val: boolean, form: object) => {
  console.log('qiehuan')
  showCategories.value = val
  categoriesForm.value = form
}

// 获取url传值
const route = useRoute()
const queryParam = route.query.id
console.log('queryParam', queryParam)
if (queryParam) {
  categoriesForm.value.categoriesId = '-1'
  showCategories.value = false
}
</script>

<style lang="scss" scoped>
.page-bg {
  width: 100%;
  height: 100%;
  padding-bottom: 80px;
  // overflow-y: auto;
  background: #f5f7fa;
  box-sizing: border-box;
}
</style>
