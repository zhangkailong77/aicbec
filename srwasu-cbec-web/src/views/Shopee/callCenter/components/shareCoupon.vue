<template>
  <el-dialog custom-class="share-coupon" align-center append-to-body v-model="dialogVisible" title="分享" width="768" @close="dialogVisible = false">
    <div class="dialog-box">
      <p class="title">
        <img src="@/assets/imgs/shopee/back.png" />
        <span class="text">在社交媒体上分享此促销以带动外来流量！</span>
      </p>
      <div class="share">
        <section class="list-item" v-for="(item, index) in list" :key="index">
          <span class="img">
            <img :src="item.url" />
          </span>
          <span class="text">{{ item.title }}</span>
        </section>
      </div>
      <p style="margin-top: 16px;margin-left: 40px">
        <el-input v-model="value" readonly disabled>
          <template #append>
            <el-link :underline="false" :icon="Link" type="primary">复制链接</el-link>
          </template>
        </el-input>
      </p>

    </div>
  </el-dialog>
</template>

<script setup lang='ts'>
import facebook from '@/assets/imgs/shopee/facebook.png'
import twitter from '@/assets/imgs/shopee/twitter.png'
import telegram from '@/assets/imgs/shopee/telegram.png'
import whatsapp from '@/assets/imgs/shopee/whatsapp.png'
import messenger from '@/assets/imgs/shopee/messenger.png'

import { Link } from '@element-plus/icons-vue'
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const value = ref('https://shopee.com.my/universal-link/search?evcode=U1VORjUwMDEw&')
const list = [
  {
    title: 'WhatsApp',
    url: whatsapp
  },
  {
    title: 'Facebook',
    url: facebook
  },
  {
    title: 'Twitter',
    url: twitter
  },
  {
    title: 'Messenger',
    url: messenger
  },
  {
    title: 'Telegram',
    url: telegram
  }
]
const emit = defineEmits(['update:visiable'])
const dialogVisible = computed({
  set: (val) => { emit('update:visiable', val) },
  get: () => props.visiable
})
</script>


<style lang='scss'>
.share-coupon{
  .el-dialog__body{
    padding-top: 0 !important;
  }
}

.dialog-box {
  padding: 24px;
  margin-bottom: 12px;
  background-color: rgb(250 250 250);

  .title {
    font-size: 16px;
    font-weight: 500;
    color: #333;

    .text {
      margin-left: 18px;

    }

  }

  .share {
    display: flex;
    align-items: center;
    margin: 16px 40px 0;

    .list-item {
      display: flex;
      width: 80px;
      margin-left: 24px;
      font-size: 14px;
      color: #999;
      text-align: center;
      text-decoration: none;
      cursor: pointer;
      flex-direction: column;
      justify-content: space-between;
      align-items: center;

      &:nth-of-type(1) {
        margin-left: 0;

      }

      .text {
        padding-top: 8px;
      }

      &:hover {
        .text {
          color: #409eff;
        }
      }

      .img {
        display: inline-block;
        width: 40px;
        height: 40px;
        background-color: aquamarine;
        border-radius: 100%;
      }


    }
  }
}
</style>