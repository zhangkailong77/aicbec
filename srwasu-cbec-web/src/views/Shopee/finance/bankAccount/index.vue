<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 10:12:18
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-15 09:46:56
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="finance-bank-account">
    <section class="wallets">
      <h2 class="title">银行账号</h2>
      <main class="wallets-card">
        <el-row>
          <el-col :span="8">
            <section class="create card" @click="handlerClick(undefined)">
              <el-icon :size="30" color="#999">
                <Plus />
              </el-icon>
              <span class="add-text">新增银行账号</span>
            </section>
          </el-col>
          <el-col
            :span="8"
            v-for="(item, index) in accountList"
            :key="index"
          >
            <section class="card bank-card" @click="handlerClick(item)">
              <header class="card-header">
                <div class="top">
                  <div class="left">
                    <div class="logo">
                      <img :src="index > 3 ? logoA : logoB" />
                    </div>
                  </div>
                  <div class="right">
                    <div class="name"> {{ item?.bankName }} </div>
                    <div class="approved">
                      <el-icon color="#00bfa5">
                        <SuccessFilled />
                      </el-icon>
                      <span class="label">{{ index < 4 ? '已验证' : '已提交' }}</span>
                    </div>
                  </div>
                </div>
              </header>
              <main class="card-body">
                <div class="end-num">****  {{ bankNumCom(item?.bankNum) }} </div>
                <div class="desc">
                  <span class="text"> {{ item?.bankCount }} </span>
                  <span class="yushe" v-if="item?.flag == 1">预设</span>
                </div>
              </main>
            </section>
          </el-col>
        </el-row>
      </main>
    </section>
    <add-back-account v-model:visiable="visiable" :edit="edit" :data="selectData" v-if="visiable" @submit="handlerSubmit" />
  </div>
</template>

<script setup lang="ts">
import logoA from '@/assets/imgs/shopee/my-11134014-7qul1-ljv0qe0lsoye83.jpg'
import logoB from '@/assets/imgs/shopee/my-11134014-7quky-ljv0sj0r3zo67f.jpg'

import { bankPage } from '@/api/shopee/finance/bankAccount'

import addBackAccount from '../components/addBackAccount.vue'
import { Plus, SuccessFilled } from '@element-plus/icons-vue'
const accountList = ref([])

const selectData = ref()
const edit = ref(true)
const visiable = ref(false)
// computed
const bankNumCom = computed(()=>{
  return str => {
    return str && str.substr(-4) || ''
  }
})
// function
const handlerClick = (val) => {
  if (val) {
    selectData.value = val
    edit.value = false
  } else {
    selectData.value = undefined
    edit.value = true
  }
  visiable.value = true
}
const loadData = async () => {
  const res = await bankPage({ pageNo: 1, pageSize: 100 })
  accountList.value = res.list
}
const handlerSubmit = () => {
  loadData()
}
onMounted(async () => {
  await loadData()
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.finance-bank-account {
  position: relative;
  display: flex;
  width: 100%;
  max-width: 1640px;
  min-width: 1026px;
  min-height: calc(100vh - 75px - 72px);
  margin: 0 auto;
  margin-top: 16px;
  flex-direction: column;

  .wallets {
    padding: 24px 24px 0;
    margin-bottom: 16px;
    background-color: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(74 74 78 / 16%);

    > .title {
      margin-bottom: 0.83em;
      font-size: 20px;
      font-weight: 500;
      line-height: 28px;
      color: #333;
    }

    .wallets-card {
      .bank-card {
        margin-bottom: 40px;
        box-shadow: 0 0.2rem 0.4rem rgb(0 0 0 / 9%);
        transition: box-shadow 0.5s ease;

        &:hover {
          box-shadow: 0 0.5rem 1rem rgb(0 0 0 / 12%);
        }

        .card-header {
          position: relative;
          height: 80px;
          padding: 0 24px;
          background-color: #666;
          border-radius: 0.8rem 0.8rem 0 0;

          .top {
            position: absolute;
            bottom: -28px;
            display: flex;

            .left {
              .logo {
                display: inline-block;
                width: 48px;
                height: 48px;
                padding: 0;
                margin-right: 16px;
                background-color: #fff;
                border-radius: 4px;
              }
            }

            .right {
              .name {
                width: 253px;
                margin-bottom: 0.8em;
                overflow: hidden;
                font-size: 18px;
                font-weight: 500;
                line-height: 1.3em;
                letter-spacing: 1px;
                color: #fff;
                text-overflow: ellipsis;
                text-transform: uppercase;
                white-space: nowrap;
              }

              .approved {
                display: flex;
                font-size: 14px;
                font-weight: 400;
                color: #00bfa5;
                text-transform: none;
                align-items: center;

                .label {
                  padding-left: 5px;
                }
              }
            }
          }
        }

        .card-body {
          position: absolute;
          right: 0;
          bottom: 20px;
          width: 100%;
          padding: 0 32px;

          .end-num {
            display: block;
            margin-bottom: 0.8em;
            overflow: hidden;
            font-family: 'Courier New', Courier, 'Lucida Console', Monaco, monospace;
            font-size: 24px;
            letter-spacing: 1px;
            color: #666;
            text-overflow: ellipsis;
            text-transform: uppercase;
            white-space: nowrap;
          }

          .desc {
            display: flex;

            .text {
              display: block;
              overflow: hidden;
              font-family: 'Courier New', Courier, 'Lucida Console', Monaco, monospace;
              font-size: 24px;
              letter-spacing: 1px;
              color: #666;
              text-overflow: ellipsis;
              text-transform: uppercase;
              white-space: nowrap;
            }

            .yushe {
              display: flex;
              align-items: center;
              padding: 2px 8px;
              font-size: 10px;
              font-weight: 400;
              color: #40d0bd;
              text-align: center;
              text-transform: uppercase;
              white-space: nowrap;
              vertical-align: middle;
              background: rgb(64 208 189 / 15%);
              border-radius: 2px;
            }
          }
        }
      }

      .card {
        position: relative;
        width: 336px;
        height: 210px;
        max-width: 100%;
        overflow: hidden;
        cursor: pointer;
        background-color: #fff;
        border-radius: 0.8rem;
      }

      .create {
        position: relative;
        display: flex;
        margin-bottom: 24px;
        background: none !important;
        border: 1px dashed #bababa;
        flex-direction: column;
        justify-content: center;
        align-items: center;

        :deep(.el-icon) {
          position: absolute;
          top: 40%;
        }

        .add-text {
          position: absolute;
          top: 60%;
          width: 100%;
          height: 24px;
          line-height: 1;
          color: #8c8c8c;
          text-align: center;
        }

        &:hover {
          border-color: #00bfa5;
          transition: border-color 0.5s ease;

          .add-text {
            color: #00bfa5;
          }
        }
      }
    }
  }
}
</style>
