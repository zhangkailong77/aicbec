<template>
  <div class="back-card">
    <div class="option-box">
      <el-popover placement="bottom" :width="436" trigger="click" ref="popover">
        <div
          class="options"
          style="width: 100%; margin: 0; background-color: #fff; border-radius: 4px"
        >
          <header
            class="tips"
            style="
              padding: 16px 0;
              margin: 0 12px;
              font-size: 14px;
              font-weight: 500;
              line-height: 18px;
              color: #666;
              border-bottom: 1px solid #e5e5e5;
            "
          >
            选择银行账户
          </header>
          <el-radio-group v-model="valueCom" @change="handlerChange">
            <section class="option-item option-items" v-for="(item, index) in data" :key="index">
              <el-radio :label="item.id" size="large">
                <div class="left" style="display: flex; align-items: center; width: 100%">
                  <div
                    class="img"
                    :style="`
                      width: 32px;
                      height: 32px;
                      margin-right: 8px;
                      overflow: hidden;
                      background-image: url(${imgA});
                      background-position: center center;
                      background-repeat: no-repeat;
                      background-size: cover;
                      border-radius: 100%;
                      `"
                  >
                  </div>
                  <div class="content-s" style="width: calc(100% - 32px)">
                    <p class="content-items">
                      <span
                        class="sub-title"
                        style="
                          margin-right: 8px;
                          font-size: 14px;
                          color: #333;
                          word-break: break-word;
                          white-space: normal;
                        "
                        >{{ item.bankName }}</span
                      >
                      <span
                        class="status"
                        style="
                          padding: 2px 4px;
                          margin-right: 8px;
                          font-size: 12px;
                          font-weight: 500;
                          color: #40d0bd;
                          vertical-align: middle;
                          background: rgb(64 208 189 / 15%);
                          border-radius: 2px;
                        "
                        v-if="item.flag == 1"
                        >预设</span
                      >
                      <span class="end-text" style="font-size: 14px; line-height: 16px; color: #666"
                        >*{{ bankNumCom(item.bankNum) }}</span
                      >
                    </p>
                  </div>
                </div>
                <div class="right"> </div>
              </el-radio>
            </section>
          </el-radio-group>
        </div>
        <template #reference>
          <section class="option-item">
            <div class="left">
              <div class="img"></div>
              <div class="content-s">
                <p class="title">银行账户</p>
                <p class="content-items">
                  <span class="sub-title"> {{ selectCom()?.bankName }} </span>
                  <span class="status" v-if="selectCom()?.flag == 1">预设</span>
                  <span class="end-text">* {{ bankNumCom(selectCom()?.bankNum) }}</span>
                </p>
              </div>
            </div>
            <div class="right">
              <el-icon>
                <ArrowUp v-if="open" />
                <ArrowDown v-else />
              </el-icon>
            </div>
          </section>
        </template>
      </el-popover>
    </div>
  </div>
</template>

<script setup lang="ts">
import imgA from '@/assets/imgs/shopee/img_mywallet_default@3x.png'
import { ArrowDown, ArrowUp } from '@element-plus/icons-vue'

interface dataFace {
  bankName: string
  flag: boolean
  bankNum: string | number | null
}
const props = defineProps<{
  data: dataFace[]
  value: string
}>()
const popover = ref()
const open = ref(false)
const emit = defineEmits(['update:value'])
const valueCom = computed({
  set: (val) => {
    emit('update:value', val)
  },
  get: () => props.value
})
const selectCom = computed(() => {
  return () => {
    return props.data.find((itc) => itc.id == props.value)
  }
})
const bankNumCom = computed(() => {
  return (str) => {
    return (str && str.substr(-4)) || ''
  }
})
const handlerChange = () => {
  popover.value.hide()
}
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.back-card {
  .option-box {
    position: relative;

    .option-item {
      position: relative;
      display: flex;
      width: 436px;
      min-height: 72px;
      padding: 0 16px;
      margin-bottom: 16px;
      cursor: pointer;
      border: 1px solid #e5e5e5;
      border-radius: 4px;
      justify-content: space-between;
      align-items: center;

      .left {
        display: flex;
        align-items: center;

        .img {
          width: 32px;
          height: 32px;
          margin-right: 8px;
          background-image: url('@/assets/imgs/shopee/img_mywallet_default@3x.png');
          background-position: center center;
          background-repeat: no-repeat;
          background-size: cover;
          border-radius: 100%;
        }

        .content-items {
          .title {
            margin-bottom: 4px;
            overflow: hidden;
            font-size: 16px;
            font-weight: 500;
            color: #333;
            text-overflow: ellipsis;
            white-space: nowrap;
          }

          .sub-title {
            margin-right: 8px;
            font-size: 14px;
            color: #333;
            word-break: break-word;
            white-space: normal;
          }

          .status {
            padding: 2px 4px;
            margin-right: 8px;
            font-size: 12px;
            font-weight: 500;
            color: #40d0bd;
            vertical-align: middle;
            background: rgb(64 208 189 / 15%);
            border-radius: 2px;
          }

          .end-text {
            font-size: 14px;
            line-height: 16px;
            color: #666;
          }
        }
      }
    }

    .options {
      max-width: 436px;
      min-width: 436px;
      padding: 8px 0;
      margin: 0;
      background-color: #fff;
      border-radius: 4px;
      box-shadow:
        0 0 16px 0 rgb(0 0 0 / 10%),
        0 8px 16px 0 rgb(0 0 0 / 6%);

      .tips {
        padding: 16px 0;
        margin: 0 12px;
        font-size: 14px;
        font-weight: 500;
        line-height: 18px;
        color: #666;
        border-bottom: 1px solid #e5e5e5;
      }

      .option-item {
        border: none;
      }
    }
  }
}
</style>
