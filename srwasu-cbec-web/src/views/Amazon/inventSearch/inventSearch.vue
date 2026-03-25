<template>
  <div class="inventory">
    <div class="inventory-txt">搜索您的商品分类</div>
    <div class="search-div">
      <el-input class="input" v-model="input" placeholder="例如：mp3播放器，棒球手套，DVD，吉他等" />
      <div class="search-btn" @click="search">搜索分类</div>
    </div>
    <div class="wrap">
      <div class="inventory-content">
        <div class="inventory-content-header">注意：如果您的产品类别未在下方列出，可能是因为需要批准、受到限制或您的申请正在审查中。了解更多或查看您的销售应用程序状态。</div>
        <div class="inventory-class-title">{{ allProducts }}</div>
        <div class="inventory-container">
          <el-cascader-panel class="el-cascader" style="height: 290px" :options="options" v-model="selectedValue" @change="onChange" />
        </div>
      </div>
      <div class="inventory-foter">
        <div class="fanhui" @click="back">返回</div>
        <div class="xiayibu" @click="next">下一步</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, toRaw } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElNotification } from 'element-plus'
import { getTree } from '@/api/amazon/index.ts'
import { get as getCategory } from '@/api/B2B/inquiry/category'

const input = ref('')
const router = useRouter()
const allProducts = ref('所有产品分类')
const options = ref()
const cascaderVal = ref()
const searchOptions = ref()

//树形转换
function transformData(data) {
  return data.map((item) => {
    const newItem = {
      value: `${item.id}${item.title}`,
      label: item.title,
      index: item.id
    }
    if (item.children) {
      newItem.children = transformData(item.children)
    }
    return newItem
  })
}

async function init() {
  //分类树
  // const tree = await getCategory({ keywords: ruleForm.search })
  const tree = await getCategory({ keywords: input.value })
  const result = transformData(tree)
  options.value = result
  searchOptions.value = result
}

onMounted(async () => {
  init()
})

const cascaderProps = ref({
  label: 'title',
  value: 'id'
})

//搜索分类
const search = () => {
  init()
  // if (input.value) {
  //   let arr = []
  //   let arrFlag = '';
  //   searchOptions.value.forEach(items => {
  //     if (input.value == items.label) { arr = items }
  //     if (items.children) {
  //       items.children.forEach(item => {
  //         if (input.value == item.label) { arr = items }
  //         if (item.children) {
  //           item.children.forEach(itm => {
  //             if (input.value == itm.label) { arr = items }
  //           })
  //         }
  //       })
  //     }
  //   })
  //   arrFlag = arr.length == '';
  //   if (arrFlag) {
  //     ElNotification.warning({ title: '未找到对应分类' })
  //   } else {
  //     options.value = [arr]
  //   }
  // } else {
  //   init()
  // }
}


const selectedValue = ref('')

const onChange = (value) => {
  if (value && value.length > 0) {
    const lastIndex = value[value.length - 1] // 获取最后一项的值
    let number = lastIndex.match(/\d+/) // 使用正则表达式匹配数字
    cascaderVal.value = number[0]
  }

  let list = toRaw(selectedValue.value)
  if (list[2]) {
    allProducts.value = `${list[0]}>${list[1]}>${list[2]}`.replace(/\d/g, '')
  } else if (list[1]) {
    allProducts.value = `${list[0]}>${list[1]}`.replace(/\d/g, '')
  } else {
    allProducts.value = `${list[0]}`.replace(/\d/g, '')
  }
}

//返回
const back = () => {
  router.go(-1)
}

//下一步
const next = () => {
  if (allProducts.value == '所有产品分类') {
    ElMessage.error('请选择商品分类')
    return
  }

  console.log('cascaderVal', cascaderVal.value)
  router.push({
    path: '/amazon/inventory/inventoryAddGoods',
    query: {
      cascaderVal: cascaderVal.value
    }
  })
}
</script>

<style scoped>
::v-deep(.el-cascader-menu__wrap.el-scrollbar__wrap) {
  height: 290px;
}

.inventory {
  padding: 0 40px;
}

.inventory-txt {
  font-size: 12px;
  font-weight: 600;
}

.search-div {
  display: flex;
  align-items: center;
  margin-top: 20px;
}

.search-div .input {
  width: 400px;
  height: 30px;
}

.search-btn {
  width: 100px;
  height: 30px;
  margin-left: 20px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #ebebeb;
  border: 1px solid #d1d1d1;
  border-radius: 3px;
}

.wrap {
  width: 90%;
  margin-top: 30px;
  overflow: hidden;
}

.inventory-content {
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.inventory-content-header {
  padding: 20px;
  font-size: 12px;
  border-bottom: 1px solid #d1d1d1;
}

.inventory-class-title {
  padding: 20px;
  font-size: 15px;
  font-weight: 700;
  color: #64bce3;
  border-bottom: 1px solid #d1d1d1;
}

.inventory-container {
  width: 100%;
  padding: 10px;
  box-sizing: border-box;
}

.inventory-container .el-cascader {
  height: 300px;
}

.inventory-foter {
  display: flex;
  flex-direction: row;
  justify-content: flex-end;
  margin: 30px 0 50px;
  font-size: 12px;
}

.inventory-foter div {
  width: 120px;
  height: 30px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  border-radius: 100px;
}

.inventory-foter .fanhui {
  background: #e0e0e0;
}

.inventory-foter .xiayibu {
  margin-left: 30px;
  background: #febd69;
}
</style>
