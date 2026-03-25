<template>
  <div class="foter">
    <div class="account-foter-left">
        <div>帮助</div>
        <div>计划政策</div>
      </div>
      <div class="account-foter-right">
        © 1999-2021 年，亚马逊公司或其附属公司
      </div>
  </div>
</template>

<script lang="ts" setup name="Account">
import { useRouter  } from "vue-router"

const router = useRouter()

const home = () => {
  router.go(-1)
}

</script>

<style scoped>
  .foter{
    display: flex;
    padding: 10px 20px;
    margin-top: 30px;
    font-size: 12px;
    color: #999;
    border-top: 1px solid #ddd;
    justify-content: space-between;
  }

  .account-foter-left{ display: flex; }

  .account-foter-left div{ margin-right: 10px; }
</style>