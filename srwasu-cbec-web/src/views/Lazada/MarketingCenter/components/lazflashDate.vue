<template>
  <div class="lazflash-date">
    <div class="left">
      <el-calendar v-model="value" @change="handlerChange" />
    </div>
    <div class="right" v-if="datalist.length > 0">
      <section class="card-item" v-for="(item,index) in datalist" :key="index">
        <h5 class="title">{{item.title}}</h5>
        <p class="regest">注册结束于<span>{{item.time}}</span></p>
        <span class="status-tag unregistered">{{item.status}}</span>
      </section>
    </div>
    <div class="right nodata" v-else>
        <div class="nodata-box">
          <img :src="imgA" style="width: 100%;" />
          <p class="no-text">此处没有可用的活动</p>
        </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import imgA from '@/assets/imgs/tiktok/O1CN01oRvisK1Htm1kSO31l_!!6000000000816-2-tps-234-232.png'
import dayjs from 'dayjs'

const props = defineProps({
  datalist:{
    type:Array,
    default: () => []
  }
})
const value = ref()

const handlerChange = (val) => {
  console.log(val, 'val-----')
}
</script>

<style lang="scss" scoped>
*{
  box-sizing: border-box;
}

p{
  padding: 0;
  margin: 0;
}

.lazflash-date {
  display: flex;
  margin: 20px 0 0;
  font-weight: 400;
  border: 1px solid #eee;
  border-radius: 8px 8px 16px 16px;
  flex-flow: row;

  .left {
    width: 100%;
    max-width: 600px;
    min-width: 400px;
    background-color: #fff;
    border-bottom-left-radius: 12px;
    border-top-left-radius: 12px;
    flex-flow: row;
    justify-content: center;
  }

  .right {
    width: 100%;
    flex-flow: column;
    padding: 20px;
    background-color: rgb(251 252 253 / 100%);

    .card-item {
      position: relative;
      width: 100%;
      padding: 20px 16px;
      margin: 0 0 8px;
      cursor: pointer;
      background: #fff;
      border: 1px solid #e3e7f1;
      border-radius: 8px;
      flex-flow: column;
      justify-content: center;

      &:hover{
        border: 1px solid #1a71ff;
      }

      .status-tag {
        position: absolute;
        top: 0;
        right: 0;
        padding: 2px 8px;
        margin: 0 !important;
        font-size: 12px;
        font-style: normal;
        color: #757f9c;
        background: #f2f3f7;
        border-radius: 0 8px;
      }

      .unregistered {
        color: #e72b00;
        background: #ffebe7;
      }

      .title {
        width: 100%;
        margin-top: 0;
        margin-bottom: 10px;
        overflow: hidden;
        font-size: 16px;
        font-weight: 600;
        color: rgb(0 0 0 / 65%);
        text-overflow: ellipsis;
        white-space: nowrap;
      }

      .regest {
        font-size: 14px;
        color: #595f6d;

        span {
          margin: 0 0 0 3px;
          font-weight: 600;
        }
      }
    }
  }

  .nodata{
    display: flex;
    align-items: center;
    justify-content: center;

    .nodata-box{
      img{
        width: 166px;
        margin: 0 0 17px;
      }

      .no-text{
        margin: 17px 0 0;
        font-size: 20px;
        font-weight: 600;
        color: rgb(0 0 0 / 65%);
        text-align: center;
      }
    }
  }
}
</style>
