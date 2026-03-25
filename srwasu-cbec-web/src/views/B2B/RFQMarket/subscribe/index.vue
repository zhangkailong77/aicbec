<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-12 18:15:50
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <div class="subscribe">
    <div class="subscribe-box">
      <div class="tips">
        <div style="width: 25px; padding-top: 5px">
          <el-icon size="14" color="#409eff">
            <Warning />
          </el-icon>
        </div>
        <div>
          <span>为了优化商品结构，提升买家体验，阿里巴巴将对发布类目进行优化，2018年4月17日起优先针对TApparel类目调整，升级后系统会删除无效订阅类目，请重新订阅以便获得更精准商机，敬请谅解。</span>
          <el-button type="primary" link>了解详情</el-button>。
        </div>
      </div>
      <header class="header">
        <div style="display: flex; align-items: center">
          <span class="title">商机订阅及设置</span>
          <el-tooltip class="box-item" effect="light" placement="right">
            <template #content>
              <div>系统会根据您设置的订阅类目及关键词，同时结合报价历史行为予以综合推荐RFQ！</div>
            </template>
            <span style="padding-top: 5px; padding-left: 5px">
              <el-icon size="20px">
                <QuestionFilled />
              </el-icon>
            </span>
          </el-tooltip>
        </div>
      </header>
      <main class="main" v-if="visiable">
        <div class="key-class">
          <header class="title">订阅类目及关键词</header>
          <div class="key-class-box">
            <div class="key-item">
              <div class="sub-title">
                <span>您已订阅的类目： </span>
                <span>(最多添加5个类目)</span>
              </div>
              <div class="sub-content">
                <div class="menu-list">
                  <div class="menu-item" v-for="(item, index) in categoryList" :key="index">
                    <el-space alignment="center">
                      <span class="menu-item-title" v-for="(items, indes) in item.value.label" :key="indes">
                        <span class="title-s">{{ items }}</span>
                        <el-icon>
                          <DArrowRight />
                        </el-icon>
                      </span>
                      <el-button type="text" @click="handlerUpdate(item)">修改类目</el-button>
                      <el-button type="text" @click="handlerRemove(item, index)">删除类目</el-button>
                    </el-space>
                  </div>
                  <div class="menu-item">
                    <el-space alignment="center">
                      <el-button size="small" :icon="Plus" @click="handlerAdd">添加类目</el-button>
                    </el-space>
                  </div>
                </div>
                <div class="xian"></div>
              </div>
            </div>
            <div class="key-item">
              <div class="sub-title">
                <span>为您推荐的订阅类目： </span>
              </div>
              <div class="sub-content">
                <div class="menu-list" v-loading="loading">
                  <div class="menu-item" v-for="(item, index) in sellList" :key="index">
                    <el-space alignment="center">
                      <span class="menu-item-title" v-for="(items, indes) in item.value.label" :key="indes">
                        <span class="title-s">{{ items }}</span>
                        <el-icon>
                          <DArrowRight />
                        </el-icon>
                      </span>
                      <el-button type="text" @click="cascaderSubmit({ record: item.value, type: 'add' })">订阅类目</el-button>
                    </el-space>
                  </div>

                </div>
              </div>
            </div>
            <div class="key-item">
              <div class="sub-title">
                <span>您已订阅的关键词： </span>
                <span> (最多可添加24个关键词) </span>
                <el-tooltip class="box-item" effect="light" placement="right">
                  <template #content>
                    <el-link>了解更多</el-link>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#333">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
              <div class="sub-content">
                <div class="menu-list">
                  <div class="menu-item menu-item-auto">
                    <el-space alignment="center" wrap>
                      <el-tag
v-for="(tag, index) in tags" :key="index" type="info" class="mx-1" closable effect="plain"
                        @close="tagClose(tag, index)">
                        {{ tag?.value }}
                      </el-tag>
                    </el-space>
                  </div>
                </div>
              </div>
            </div>
            <div class="key-item">
              <div class="sub-title">
                <span>可能感兴趣的订阅词： </span>
              </div>
              <div class="sub-content">
                <div class="menu-list">
                  <div class="menu-item">
                    <el-space alignment="center">
                      <el-input
v-model="words" placeholder="添加订阅词" style="width: 183px" show-word-limit
                        maxlength="100" />
                      <el-button size="small" :icon="Plus" @click="handlerAddWords">添加订阅词</el-button>
                    </el-space>
                  </div>
                </div>
              </div>
            </div>
          </div>

        </div>
        <div class="key-class">
          <header class="title">
            <span>推送方式选择</span>
            <el-tooltip class="box-item" effect="light" placement="right">
              <template #content>
                <el-link>了解更多</el-link>
              </template>
              <span style="padding-top: 5px; padding-left: 5px">
                <el-icon size="14px" color="#333">
                  <QuestionFilled />
                </el-icon>
              </span>
            </el-tooltip>
          </header>
          <div class="key-class-box">
            <div class="key-item">
              <div class="sub-content">
                <div class="menu-list">
                  <div class="menu-item tongzhi">
                    <el-space alignment="center">
                      <span style="color: #333">邮件通知</span>
                      <el-switch v-model="email" />
                    </el-space>
                    <div style="font-size: 12px; color: #666">开通邮件通知，系统每日会及时推送您感兴趣的商机，让你坐等商机。</div>
                  </div>
                  <div class="menu-item tongzhi">
                    <el-space alignment="center">
                      <el-button type="text" style="color: #333; outline: none">阿里卖家APP通知</el-button>
                      <el-switch v-model="notice" />
                    </el-space>
                    <div>
                      <span style="font-size: 12px; color: #666">开通后，系统会通过手机push消息予以实时推送优质商机，让您不错过任何优质商机。</span>
                      <el-link type="primary">点击下载阿里卖家APP。</el-link>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </main>
      <category-cascader
ref="cascaderRef" v-model:visiable="visiable" @submit="cascaderSubmit" :allList="categoryList"
        :data="list" v-else />
    </div>
  </div>
</template>
<script lang="ts" setup>
import categoryCascader from './components/categoryCascader.vue'
import { Warning, QuestionFilled, DArrowRight, Plus } from '@element-plus/icons-vue'
import { create as wordCreate, page as wordPage, del as wordDel, update as wordUpdate } from '@/api/B2B/rfq/wordSubscribe'
import { useUserStore } from '@/store/modules/user'
import { get as categoryGet } from '@/api/B2B/inquiry/category'
const store = useUserStore()
interface categoryFace {
  id: string
  text: string
  children?: categoryFace
}
const visiable = ref<boolean>(true)
const words = ref('')
const tags = ref([
  { name: '1111', id: '1' },
  { name: 'frfef', id: '2' }
])
const notice = ref(false)
const email = ref(false)
const loading = ref(false)
const cascaderRef = ref()
const list = ref([])
const categoryList = ref([])
const selectCategory = ref([])
const sellList = ref([])
const categoryRecursion = computed(() => {
  return (obj: categoryFace) => {
    let arr: { id: string; text: string }[] = []
    let func = (obj: categoryFace) => {
      arr.push({ id: obj.id, text: obj.text })
      if (obj?.children) {
        return func(obj?.children)
      } else {
        return arr || []
      }
    }
    return func(obj)
  }
})
const keyWordFilter = computed(() => {
  return (record, data) => {
    return data.map(itc => {
      let listArr = itc.value.value
      let longlist = listArr
      let shortlist = record
      if (record.length != listArr.length) {
        longlist = record.length > listArr.length ? record : listArr
        shortlist = record.length < listArr.length ? record : listArr
      }

      let flagArr = longlist.map((itb, index) => {
        return shortlist[index] ? itb == shortlist[index] : false
      })
      return flagArr.every(item => item === true)
    })
  }
})
const cascaderSubmit = async ({ record, type }) => {
  console.log(record, type, '类目问题-----')
  if (type == 'update') {
    record.value = JSON.stringify(record.value)
    await wordUpdate(record)
    return await wordLoad(3)
  }
  if (categoryList.value.length < 5) {
    if (type == 'add') {
      await wordCreate({
        type: 3,
        value: JSON.stringify(record),
        userId: store.$state.user.id
      })
    }
  } else {
    ElMessage({
      type: 'warning',
      message: '最多添加5个类目'
    })
  }
  await wordLoad(3)

}
const wordLoad = async (type = 1) => {
  const res = await wordPage({
    pageNo: 1,
    pageSize: 24,
    type
  })
  if (type == 3) {
    categoryList.value = res.list.map(itc => {
      if (itc.value) {
        itc.value = JSON.parse(itc.value)
      }
      return itc
    })
    if (selectCategory.value.length > 0) {
      loadSellWorld()
    }

  } else {
    tags.value = res.list
  }
}
const handlerRemove = async (record) => {
  if (categoryList.value.length <= 3) {
    ElMessage({
      type: 'warning',
      message: '最少需订阅三个类目才能保证推荐准确'
    })
    return
  }
  await wordDel({ id: record.id })
  await wordLoad(3)
}
const handlerAddWords = async () => {
  if (tags.value.length < 24) {
    await wordCreate({
      type: 1,
      value: words.value,
      userId: store.$state.user.id
    })
    words.value = ''
    await wordLoad()
  } else {
    ElNotification({
      type: 'warning',
      title: '最多可添加24个关键词'
    })
  }

}
const tagClose = async (record, index) => {
  await wordDel({ id: record.id })
  tags.value.splice(index, 1)

}
const handlerUpdate = (item) => {

  console.log(item, 'item-dadata')
  visiable.value = false
  nextTick(() => {
    cascaderRef.value.loadData(item)
  })
}
const handlerAdd = () => {
  visiable.value = false
}
function flattenCascaderData(data) {
  const result = [];
  const max = 10
  function traverse(node, path = [], pathName = []) {
    path.push(node.id);
    pathName.push(node.title)
    if (!node.children || node.children.length === 0) {
      result.push(JSON.parse(JSON.stringify({ value: { value: path, label: pathName } })));
    } else {
      node.children.forEach((child) => {
        if (result.length < max) {
          traverse(child, path, pathName);
        }
      });
    }
    path.pop();
    pathName.pop()
  }
  data.forEach((node) => {
    if (result.length < max) {
      traverse(node);
    }

  });

  return result;
}
function loadSellWorld() {
  let cateIndex = categoryList.value?.length
  sellList.value = []
  if (cateIndex == 5) {
    return
  } else {
    selectCategory.value.map((itb, indev) => {
      let arrFalg = keyWordFilter.value(itb.value.value, categoryList.value)
      if (!arrFalg.some(itc => itc)) {
        if (sellList.value.length < (5 - cateIndex)) {
          let arrFalg2 = keyWordFilter.value(itb.value.value, sellList.value)
          if (!arrFalg2.some(itc => itc)) {
            sellList.value.push(itb)
          }
        }

      }
    })
  }
}
onMounted(async () => {

  try {
    wordLoad()
    wordLoad(3)
    loading.value = true
    const res = await categoryGet({
      keywords: '',
      level: 2
    })
    list.value = res
    let datas = res.filter((itc, index) => index < 10)
    selectCategory.value = flattenCascaderData(datas)
    loadSellWorld()

  } finally {
    loading.value = false
  }



})
</script>
<style lang="less" scoped>
div {
  box-sizing: border-box;
}

.subscribe {
  width: 100%;
  padding: 20px 240px 25px 240px;
  margin: 0 auto;
  background: #fff;

  .subscribe-box {
    width: 100%;

    .tips {
      background: #fff;
      border: 2px solid #7abee8;
      border-radius: 0;
      padding: 12px;
      display: flex;
      color: #666;
      font-size: 14px;
    }

    .header {
      margin: 30px 0;
      display: flex;

      .title {
        font-size: 20px;
        color: #333;
      }
    }

    .main {
      color: #333;

      .key-class {
        .title {
          padding-bottom: 10px;
        }

        .key-class-box {
          border: 1px solid #dae2ed;
          padding: 18px 26px;
          margin-bottom: 40px;

          .key-item {
            .sub-title {
              padding: 12px 7px;
              font-size: 14px;

              span {
                &:nth-of-type(2) {
                  color: #9b9b9b;
                }
              }
            }

            .sub-content {
              font-size: 14px;

              .menu-list {
                .menu-item {
                  height: 21px;
                  margin: 10px 0;

                  .menu-item-title {
                    display: flex;
                    align-items: center;

                    .title-s {
                      padding-right: 5px;
                    }
                  }
                }

                .menu-item-auto {
                  height: auto;
                }

                .tongzhi {
                  height: auto;
                }
              }

              .xian {
                border: 1px dashed #ccc;
                margin: 20px 0;
              }
            }
          }
        }
      }
    }
  }
}
</style>
