<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-21 10:45:26
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls"> 搜索类目 </div>
      <el-input v-model="searchVal" placeholder="请输入内容" class="input-with-select" style="width: 400px" size="large">
        <template #append>
          <el-button :icon="Search" @click="searchFun" />
        </template>
      </el-input>
      <div class="main-content">
        <el-cascader-panel :options="options" :props="{ label: 'title', value: 'id' }" v-model="casVal"
          @change="handleChange" />
        <div class="bread-cls">
          <span>当前选择的：</span>
          <div>
            <span v-for="(it, index) in breadTags" :key="index" :class="{ isParent: index !== breadTags?.length - 1 }">
              {{ it }}
              <el-icon :color="'#666'" v-if="index !== breadTags?.length - 1" style="margin: 0 4px">
                <Icon icon="ep:arrow-right" :size="16" />
              </el-icon>
            </span>
          </div>
        </div>
        <div class="btn-group">
          <div @click="addProduct">确定</div>
          <div>取消</div>
          <div>清空</div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { Search } from '@element-plus/icons-vue'
// import { casData } from './mock'
import { ElMessage } from 'element-plus'
// import * as AliExpressApi from '@/api/aliExpress/product'
import * as AliExpressApiB2B from '@/api/B2B/inquiry/category'

defineOptions({ name: 'ProductPublish' })

const { push } = useRouter()

const searchVal = ref('')
const casVal = ref('')
// const options: any = ref([...casData])
const options: any = ref([])

const breadTags: any = ref('')
// const breadValue: any = ref('')
const handleChange = (value) => {
  console.log(value)
  const transRoot = [
    {
      value: '0-0',
      name: '',
      children: [...options.value]
    }
  ]
  breadTags.value = findParentNodes(value[value.length - 1], transRoot)
  // breadValue.value = value
}

const findParentNodes = (childCode: string | number, rootData: any[]) => {
  const results: any = []
  const queue = [childCode]
  const dfs: any = (root: any, currentCode: string) => {
    if (root.id === currentCode) {
      results.push(root.title)
      if (root?.parentId !== '0') {
        queue.push(root?.parentId)
      }
    } else {
      root.children?.forEach((item: any) => dfs(item, currentCode))
    }
  }

  while (queue.length) {
    const head = queue.shift()
    if (!head) {
      break
    }
    dfs(rootData[0], head)
  }
  // const transName = results?.reverse()?.join('/') || ''
  const transName = results?.reverse()
  return transName
}

const searchFun = async () => {
  // 过滤后的菜单
  // options.value = await AliExpressApi.getTree({ param: searchVal.value })
  options.value = await AliExpressApiB2B.get({ keywords: searchVal.value })
}

/** 初始化 **/
onMounted(async () => {
  options.value = await AliExpressApiB2B.get(null);
  // console.log("11111111111111111111111")
  // console.log(obj)

  // options.value = await AliExpressApi.getTree(null)
})

const addProduct = () => {
  if (!breadTags.value || breadTags.value?.length == 0) {
    ElMessage({
      type: 'warning',
      message: '请选择商品分类'
    })
    return
  }
  push({
    path: '/smtPro/addProduct',
    query: {
      categoryName: breadTags.value,
      categoryId: casVal.value[casVal.value.length - 1]
    }
  })
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}

.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.title-cls {
  color: #000;
  font-weight: bold;
  padding: 20px 0px;
}

:deep(.el-cascader-panel.is-bordered) {
  border: none;
}

.bread-cls {
  padding: 30px 10px;
  display: flex;
  align-items: center;

  >div>span {
    display: inline-flex;
    align-items: center;
    font-size: 16px;
  }
}

.isParent {
  color: #000;
  font-weight: bold;
}

.btn-group {
  display: flex;

  >div {
    width: 100px;
    height: 40px;
    line-height: 40px;
    background: #ff5a59;
    color: #fff;
    border-radius: 5px;
    text-align: center;
    cursor: pointer;
  }

  >div:nth-child(2),
  >div:nth-child(3) {
    background: #ff8b80;
    margin-left: 14px;
  }
}
</style>
