<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-16 14:05:54
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-11 16:33:12
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="page-container">
    <h3>Store Campaign Banner</h3>
    <el-row :gutter="20">
      <el-col :span="19" style="margin-right: 20px">
        <div class="box">
          <el-alert
            title="Campaign banner size : 690 px * 204 px"
            type="success"
            :closable="false"
          />
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="Daily Campaign" name="first">
              <div style="margin-bottom: 10px">
                <el-switch v-model="Decorateswitch" />
                <span class="switchText">Display in product detail page</span>
              </div>
              <div class="img">
                <img style="width: 100%" src="@/assets/imgs/decorate.jpg" alt="" />
                <div class="position-btn">
                  <el-space direction="vertical" alignment="center">
                    <el-button :icon="Edit" plain>Edit Banner</el-button>
                    <el-button :icon="Upload" plain>Upload Photo</el-button>
                  </el-space>
                </div>
              </div>

              <div style="margin-top: 20px">
                <span class="switchText">Link to Page</span>
              </div>
              <div style="margin-top: 20px; margin-bottom: 30px">
                <el-input v-model="input" style="width: 300px" placeholder="URL" disabled />
                <el-button type="primary" plain>Select Link</el-button>
              </div>
              <div>
                <el-button type="info" plain disabled>Publish to All</el-button>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="box">
          <h4>Where Does it appear</h4>
          <span class="switchText"
            >This clickable banner will be displayed on all product detail pages</span
          >
          <div style="margin-top: 20px">
            <img style="width: 100%" src="@/assets/imgs/decorate-right.png" alt="" />
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script lang="ts" setup>
import { Upload, Edit } from '@element-plus/icons-vue'
const activeName = ref('first')
const Decorateswitch = ref(false)
</script>
<style scoped lang="less">
.page-container {
  max-width: 1800px;
  width: 100%;
  margin: 0 auto;
}
.box {
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
.switchText {
  font-size: 14px;
  color: #333;
  margin-left: 10px;
}
.img {
  width: 100%;
  height: 778px;
  position: relative;
  transition: display 2s;
  img{
    width: 100%;
    height: 100%;
  }
  .position-btn {
    position: absolute;
    left: 0;
    right: 0;
    top: 0;
    bottom: 0;
    background-color: rgba(0, 0, 0, 0.3);
    align-items: center;
    justify-content: center;
    display: none;
    transition: display .2s ease-in;
    
  }
  &:hover {
    .position-btn {
      display: flex;
    }
  }
}
</style>
