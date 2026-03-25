<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 10:00:13
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="order-box">
    <section class="order">
      <header class="order-title">
        <span>所有订单  </span>
        <span>
          <el-popover placement="bottom" :width="200" trigger="click" content="您当前没有订单可处理">
            <template #reference>
              <el-button size="large">订单事务</el-button>
            </template>
          </el-popover>
        </span>
      </header>
      <main class="main">
        <div class="order-tabs">
          <div class="tab">
            <ul>
              <li
v-for="item in tabList" :key="item.id" :class="{ activeTab: item.id === active }"
                @click="handlerActive(item)">
                <div class="tab-style">
                  <span>{{ item.title }}</span>
                  <span>{{ item.num }}</span>
                </div>
              </li>
            </ul>
          </div>
          <div class="order-table">
            <tabAll :status="active" />
          </div>
        </div>
      </main>
    </section>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import tabAll from './components/tableAll.vue'
import { count } from '@/api/B2B/order/index'
const active = ref<string | number>('')
const tabList = ref<{ title: string; num: number; id: number | string }[]>([
  {
    title: '全部',
    num: 0,
    id: ''
  },
  {
    title: '待确认',
    num: 0,
    id: 0
  },
  {
    title: '待支付',
    num: 0,
    id: 1
  },
  {
    title: '待发货',
    num: 0,
    id: 2
  },
  {
    title: '发货中',
    num: 0,
    id: 3
  },
  {
    title: '已完成',
    num: 0,
    id: 4
  },
  {
    title: '退款',
    num: 0,
    id: 5
  },
  {
    title: '丢件',
    num: 0,
    id: 6
  },
  {
    title: '退货',
    num: 0,
    id: 7
  }
])

const handlerActive = (item) => {
  active.value = item.id
}
async function initData() {
  const countRes = await count();
  let countArr: number[] = []
  if (countRes.length > 0) {
    countRes.forEach((item) => {
      const index = tabList.value.findIndex(itc => itc.id === item.status)
      if (index != -1) {
        tabList.value[index].num = item.count
      }
      countArr.push(item.count)
    })
    tabList.value[0].num = countArr.reduce((oldVal, newVal) => oldVal + newVal)
  }
}
onMounted(async () => {
  await initData()
})
</script>

<style scoped lang="less">
.order-box {
  width: 100%;
  box-sizing: border-box;
  padding: 0 40px;

  .order {
    width: 100%;

    .order-title {
      width: 100%;
      height: 64px;
      display: flex;
      justify-content: space-between;
      color: #333;
      font-size: 18px;

      span {
        padding-top: 24px;
      }
    }

    .main {
      .order-tabs {
        width: 100%;

        .tab {
          width: 100%;

          ul,
          li {
            list-style: none;
            margin: 0;
            padding: 0;
          }

          ul {
            width: 100%;
            display: flex;
            align-items: center;

            li {
              cursor: pointer;
              width: 81px;
              height: 31px;
              line-height: 31px;
              border: 1px solid #967ffe;
              display: flex;
              justify-content: space-around;
              margin-right: 4px;

              .tab-style {
                span {
                  cursor: pointer;
                  list-style: none;
                  text-align: center;
                  font-size: 12px;

                  font-weight: 400;
                  color: #666;

                  &:last-of-type {
                    color: #ff0000;
                    padding-left: 10px;
                  }
                }
              }
            }

            .activeTab {
              background-color: #967ffe;

              .tab-style {
                span {
                  &:first-of-type {
                    color: #fff;
                  }
                }
              }
            }
          }
        }

        .table {
          width: 100%;
        }
      }
    }
  }
}
</style>
