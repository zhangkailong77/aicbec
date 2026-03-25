<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-17 17:34:33
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-05-15 15:31:53
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="page-view-container">
    <div class="box">
       <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
        <el-tab-pane label="店铺资料" name="店铺资料">
          <p style="font-size: 16px;" class="tesxtbold">店铺Logo:<span style="margin-left: 10px;font-size: 12px;">推荐上传600*600像素，JPEG格式的图片，最大不能超过1MB。店铺logo会是用在所有透出店铺的页面中</span></p>
          <div class="imgBG">
            <el-upload  :show-file-list="false" v-model:file-list="filelist"   @change="handlerUpload"  multiple accept=".jpg, .jpeg, .png" list-type="picture-card">
               <div class="w-100%" v-if="filelist.length > 0">
                <el-image :src="filelist[0].url" class="avatar" style="width: 100%;"  />

               </div>
                <div class="imgs1" v-else>
                  <Icon style icon="fa:image" />
                  <span>上传Logo</span>
                        <!-- <span>({{ fileList.length }}/9)</span> -->
              </div>
            </el-upload>
            
            <div style="margin-top: 10px;">
               <el-button>保存</el-button>
            </div>
          </div>
          <p style="font-size: 16px;" class="tesxtbold">店铺名称:<span style="margin-left: 10px;font-size: 12px;">请不要使用非法词用于店铺名称。注意：你的店铺链接会随着店铺名称同时修改，老链接会在1个月内失效。</span></p>
          <div class="tetx-box">
              <span>Thai:</span>
              <el-input
                v-model="form.chinese"
                style="width: 240px"
                maxlength="50"
                placeholder="Southocean_Thai"
                show-word-limit
                type="text"
                @change="handlerChinese"
              />
          </div>
          <div class="tetx-box">
              <span>English:</span>
              <el-input
                v-model="form.english"
                style="width: 240px"
                maxlength="50"
                placeholder="Southocean_Thai"
                show-word-limit
                type="text"
                @change="handlerEnglish"

              />
          </div>
          <div style="margin-top: 10px;">
               <el-button>保存</el-button>
          </div>
        <p style="font-size: 16px;" class="tesxtbold">店铺链接:<span style="margin-left: 10px;font-size: 12px;">消费者可以通过你的店铺链接直接访问到你的店铺，你也可以分享链接或下载二维码分享到社交媒体或其他站点中</span></p>
          <el-input
            v-model="input"
            style="width: 340px"
            placeholder="https://www.taobao.com/"
            disabled
          />
          <div class="flex">
             <p class="tesxtbold">店铺粉丝劵
               :<span style="margin-left: 10px;font-size: 12px;color: green;">使用中</span></p>
            <div style="margin-top: 16px;margin-left: 40px;">
               <el-button>立即设置</el-button>
            </div>
          </div>
         <span style="margin-right: 10px;margin-left: 40px;font-size: 16px;">显示模式:</span>
         <el-checkbox v-model="checked1" label="非关注者弹框" size="large" />
         <p style="margin-left: 40px;">粉丝券可以帮助你获得更多的粉丝和流量。如果符合条件，还可以获得粉丝券弹层功能：1. LazMall店铺或头部店铺；2. 券的折扣超过15% （以当前站点的实际规则为准）</p>
         <div class="flex">
          <p class="tesxtbold">商品详情页banner:<span style="margin-left: 10px;font-size: 12px;color: red;">使用中</span></p>
          <div style="margin-top: 16px;margin-left: 40px;">
               <el-button>立即设置</el-button>
          </div>
         </div>
         
         <p style="margin-left: 40px;">粉丝券可以帮助你获得更多的粉丝和流量。如果符合条件，还可以获得粉丝券弹层功能：1. LazMall店铺或头部店铺；2. 券的折扣超过15% （以当前站点的实际规则为准）</p>
        </el-tab-pane>
        <el-tab-pane label="我的店铺类目" name="我的店铺类目"><el-empty description="description" /></el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>
<script lang="ts" setup>
import {uploadImgs} from '@/api/lazada/goods/index'
const filelist = ref([])
const { t ,locale } = useI18n()
const activeName=ref('店铺资料')
const form = reactive({
  chinese:'',
  english:''
})

const handlerChinese = () => {
  locale.value = 'en'
  form.english = t(form.chinese)
}
const handlerEnglish = () => {
  locale.value = 'zh'

  form.chinese = t(form.english)

}
const handlerUpload =async (options) => {
  console.log(options)
  const res = await uploadImgs({ file: options.raw })
  filelist.value = [{url:res.data,name:'1'}]
}
</script>
<style scoped lang="less">
.page-view-container{
    height: 100%;
    padding: 12px 0;
    margin: 0 24px;
}
.box{
  background: #fff;
  padding: 10px;
}
  .imgs1 {
      width: 80px;
      height: 80px;
      cursor: pointer;
      color: #237EDD;
      display: flex;
      align-items: center;
      justify-content: center;
      flex-direction: column;

      span {
        display: block;
        margin: 0;
        line-height: 14px;
        font-size: 12px;
        text-align: center;
      }
    }
  .tetx-box{
    padding-left: 30px;
    margin-top: 10px;
  }
  .tetx-box span{
    font-size: 16px;
    font-weight: 500;
    margin-right: 10px;
    text-align: right;
    display: -webkit-inline-box;
    width: 60px;
  }
  .tesxtbold{
    font-weight: 500;
  }
  span{
    font-weight: none;
  }
</style>
