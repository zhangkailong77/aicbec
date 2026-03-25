<template>
  <section class="key-indicators shadow">
    <header class="key-indicators-title">
      <div class="title-left">
        <span class="indicators">
          {{ title }}
        </span>
        <span class="time">
          (从2024-03-12 至 2024-03-19 GMT+8)
        </span>
      </div>
      <div class="more">
        <el-space :size="5">
          <slot name="more">
            <el-link :underline="false" type="primary">
              <Icon icon="fa:bar-chart" />
            </el-link>
            <el-link :underline="false" type="primary">商业分析</el-link>
          </slot>
        </el-space>

      </div>

    </header>
    <main class="key-indicators-content">
      <div class="content-item" v-for="(item, index) in  data" :key="index">
        <div class="content-item-title">
          <span>{{ item.title }}</span>
          <span class="qestion">
            <el-tooltip effect="light" class="box-item" placement="top">
              <template #content>
                <p style="max-width: 320px">{{ item.tip }}</p>
              </template>
              <Icon icon="fa:question-circle-o" color="#999"/>
              <!-- <el-icon color="#666">
                <QuestionFilled />
              </el-icon> -->
            </el-tooltip>

          </span>
        </div>
        <p class="content-item-num">
          <span class="text" v-if="item.unit">{{ item.unit }}</span>
          <span>{{ item.num }}</span>
        </p>
        <p class="content-item-desc">
          <span>{{ item.text }}</span>
          <span class="rate">
            {{ item.rate }}
            <Icon icon="fa-solid:arrow-down" color="#ff4742" :size="12" />
          </span>

        </p>
      </div>
    </main>
  </section>
</template>

<script setup lang='ts'>
defineProps({
  data:{
    type:Array,
    default:()=>[]
  },
  title:{
    type:String,
    default: ''
  }
})
</script>


<style lang='scss' scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.shadow {
  border-radius: 4px;
  box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);
}
// 关键指标
.key-indicators {
  padding: 24px;
  margin-bottom: 24px;
  background-color: #fff;
  box-sizing: border-box;

  .key-indicators-title {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    .title-left {
      display: flex;
      font-size: 18px;
      font-weight: 500;
      line-height: 20px;
      color: #333;

      .time {
        margin-left: 12px;
        font-size: 14px;
        font-weight: 400;
        color: #999;
      }
    }
  }

  .key-indicators-content {
    display: flex;

    .content-item {
      display: flex;
      width: 25%;
      min-width: fit-content;
      padding-left: 24px;
      border-right: 1px solid #e5e5e5;
      box-sizing: border-box;
      flex-direction: column;
      justify-content: space-around;

      &:nth-last-of-type(1) {
        border-right: 0;

      }

      .content-item-title {
        display: flex;
        font-weight: 500;
        line-height: 16px;
        color: #333;
        align-items: center;

        .qestion {
          margin-left: 4px;
          line-height: 16px;
        }
      }

      .content-item-num {
        margin: 8px 0;
        font-size: 22px;
        font-weight: 500;
        color: #333;

        .text {
          margin-right: 4px;
          font-size: 16px;
        }

      }

      .content-item-desc {
        color: #999;

        .rate {
          color: #333;
        }
      }
    }
  }


}
</style>