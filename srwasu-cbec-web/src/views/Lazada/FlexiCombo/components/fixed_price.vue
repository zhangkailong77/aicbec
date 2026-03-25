<template>
  <div class="page-container">
    <div class="container">
      <div class="card-container">
        <section class="card">
          <div>


            <div class="info">
              <p class="discount">Discount Overview:</p>
              <div>
                <span>
                    购买{{count}}件总价{{limit}}
                </span><br />
              </div>
            </div>
           
              <div class="form-container">
                <div class="input-group">
                  <label for="input3"> <span class="required">*</span>总件数</label>
                  <el-input v-model="count" placeholder="" />
                </div>
                <div class="input-group">
                  <label for="input4"> <span class="required">*</span>总价</label>
                  <el-input v-model="limit" placeholder="" />
                </div>
              </div>


          </div>
        </section>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue';

const count = ref('');
const limit = ref('');
</script>

<style lang="scss" scoped>
.form-container {
  display: flex;
  flex-wrap: wrap;
  /* 允许子元素换行 */
  justify-content: flex-start;
  /* 子元素靠左对齐 */

  width: 100%;
  /* 容器宽度 */
}

.container {
  display: flex;
  justify-content: space-between;
  width: 95%;
  background-color: rgb(251, 252, 253);
  margin: 20px;
  border-radius: 18px;
  padding-right: -50px;
  border: 1px solid #ccc;
  padding: 50px;
}

.form-container {
  padding: 20px;
  background-color: #fff;
  margin: 20px;
  border-radius: 16px;
  display: flex;
  flex-wrap: wrap;
  justify-content: flex-start;
  width: 90%;
  position: relative;
}



.tier-title {
  font-size: 18px;
  /* 增加标题字体大小 */
}

.close-button {
  font-size: 20px;
  /* 增加关闭按钮的字体大小 */
}

.input-group {
  display: flex;
  flex-direction: column;
  width: 25%;
  margin-right: 2%;
  margin-top: 2%;
}

.input-group:nth-child(2n) {
  margin-right: 0;
}

.input-group label {
  margin-bottom: 0px;
}

.required {
  color: red;
}

.card-container {
  display: flex;
  flex-direction: column;
  width: 100%;
}

.info {
  background-color: rgb(223, 235, 255);
  border-radius: 18px;
  padding-left: 20px;
  padding-top: 2px;
  padding-bottom: 20px;
  font-size: 14px;
  margin-top: 10px;
}

.discount {
  font-size: 16px;
  color: blue;
  margin-top: 10px;
}
</style>
