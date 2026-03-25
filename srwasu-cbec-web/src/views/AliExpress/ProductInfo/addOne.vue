<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-03 12:03:39
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName">
      <span class="EngRight">
        <h3>产品基本属性</h3>
      </span>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>产品标题：</span>
      <el-input v-model="from.titleRef" placeholder="手机" style="width: 320px" />
      <!-- <span class="tips">您还可以输入128/128个字符</span> -->
    </div>
    <!-- {{ customOptions }} -->
    <div class="EngName" v-for="(opt, index) in customOptions" :key="opt.id">
      <span class="EngRight"><span v-if="index == 0" style="color:black;"></span><span>*</span>自定义属性：</span>
      <el-input v-model="opt.attribute" placeholder="属性名" style="width: 220px" :maxlength="20" show-word-limit />
      <el-input v-model="opt.attributeValue" placeholder="属性值" style="width: 220px" class="mg-l-20" :maxlength="20" show-word-limit />
      <el-button type="danger" link class="mg-l-20" @click="delOption(opt.id)" v-if="index != 0">删除</el-button>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <el-button type="primary" link @click="addOption">添加更多+</el-button>
    </div>
    <!-- {{ skuArr }} -->
    <div class="EngName">
      <span class="EngRight"><span>*</span>商品规格：</span>
      <el-button type="primary" v-if="!ifAddSku" @click="ifAddSku = true">添加规格</el-button>
      <template v-else>
        <el-input v-model="skuRefValue" placeholder="请输入规格名" style="width: 120px; margin-right: 14px" />
        <el-button type="primary" @click="addGg">确认添加</el-button>
        <el-button type="primary" @click="removeSku">取消</el-button>
      </template>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <div class="sku-box">
        <div class="sku-ls" v-for="sk in skuArr" :key="sk.id">
          <span>{{ sk.name }}：</span>
          <span class="sku-ctrl" @click="removeSkuById(sk.id)">
            <el-icon :color="'#666'" style="margin: 0 4px">
              <Icon icon="ep:circle-close" :size="20" />
            </el-icon>
          </span>
          <span style="padding: 0 0 0 10px" v-if="sk.children?.length > 0">
            <el-checkbox v-model="sc.checked" v-for="(sc, index) in sk.children" :key="`${sk.id}${sc}${index}`"
              :label="sc.name" size="large" @change="transSku" />
          </span>
          <span v-if="!ifAddSkuChildMap[sk.id]" class="sku-ctrl" @click="addSkuchild(sk.id)">
            <el-icon :color="'#666'" style="margin: 0 4px">
              <Icon icon="ep:circle-plus" :size="20" />
            </el-icon>
          </span>
          <template v-else>
            <el-input v-model="skuChildRef" placeholder="请输入规格值" style="width: 120px; margin-right: 0px" />
            <span class="sku-ctrl" @click="addSkuItem(sk)">
              <el-icon :color="'#666'" style="margin: 0 4px">
                <Icon icon="ep:circle-check" :size="20" />
              </el-icon>
            </span>
            <span class="sku-ctrl" @click="delSkuItem(sk)">
              <el-icon :color="'#666'" style="margin: 0 4px">
                <Icon icon="ep:circle-close" :size="20" />
              </el-icon>
            </span>
          </template>
        </div>
      </div>
    </div>
    <div class="sku-table">
      <!-- {{ specSkusList }} -->
      <table style="width: 100%">
        <tr style="font-weight: bold">
          <td v-for="(it, i) in specSkuMenu" :key="`${it}${i}`">{{ it }}</td>
        </tr>
        <tr v-for="(it, i) in specSkusList" :key="`${it.content}${i}`">
          <td v-for="(c, index) in transContent(it.content)" :key="`${c}${index}`">{{ c }}</td>
          <td>
            <el-input v-model="it.stock" placeholder="" style="width: 140px" @input="calculateTotalStock" />
          </td>
          <td>
            <el-input v-model="it.originalPrice" placeholder="" type="number" style="width: 140px">
              <template #append>
                <span>$</span>
              </template>
            </el-input>
          </td>
          <td>
            <el-input v-model="it.currentPrice" placeholder="" type="number" style="width: 140px">
              <template #append>
                <span>$</span>
              </template>
            </el-input>
          </td>
        </tr>
      </table>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, watch } from 'vue'
import { ElNotification } from 'element-plus'

defineOptions({ name: 'ProductAddOne' })

interface IArrts {
  id: number
  attribute: string
  attributeValue: string
  deleted?: false
}
const generateOption = (): IArrts => ({
  id: new Date().getTime(),
  attribute: '',
  attributeValue: '',
  deleted: false
})

const customOptions = ref([generateOption()])

const addOption = () => {
  const op = generateOption()
  customOptions.value.push(op)
}

const delSkuItem = (record: ISku) => {
  ifAddSkuChildMap.value[record.id] = false
  skuChildRef.value = ""
}

const delOption = (id: any) => {
  const findIndex = customOptions.value.findIndex((it) => it.id == id)
  customOptions.value.splice(findIndex, 1)
}

interface ISkuChild {
  name: string
  checked: boolean
}

interface ISku {
  name: string
  id?: number | string
  children?: Array<ISkuChild>
}

// 规格
const specs = ref('')
const ifAddSku = ref(false)
const skuRefValue = ref('')
const skuArr: any = ref<ISku[]>([])
const removeSku = () => {
  ifAddSku.value = false
  skuRefValue.value = ''
}
const addGg = () => {
  // console.log(skuRefValue.value)
  if (!skuRefValue.value) {
    ElNotification({
      title: '请填写规格名',
      // message: 'This is a warning message',
      type: 'warning'
    })
    return
  }
  const findItem = skuArr.value.find((it: ISku) => it.name == skuRefValue.value)
  if (findItem) {
    ElNotification({
      title: '规格名重复',
      type: 'warning'
    })
    return
  }
  skuArr.value.push({
    name: skuRefValue.value,
    id: new Date().getTime(),
    children: []
  })
  removeSku()
}

const addSkuchild = (id) => {
  for (var key in ifAddSkuChildMap.value) {
    console.log(ifAddSkuChildMap.value[key]);
    ifAddSkuChildMap.value[key] = false
  }
  skuChildRef.value = ""

  ifAddSkuChildMap.value[id] = true;
}

const ifAddSkuChild = ref(false)
const ifAddSkuChildMap = ref({})
const skuChildRef = ref('')
const addSkuItem = (record: ISku) => {
  const findObj: any = skuArr.value.find((it) => it.id == record.id)
  if (!findObj) {
    return
  }
  if (!skuChildRef.value) {
    ElNotification({
      title: '请输入规格值',
      type: 'warning'
    })
    return
  }
  if (!findObj?.children || findObj?.children?.length == 0) {
    // console.log(findObj)
    findObj.children = [
      {
        name: skuChildRef.value,
        checked: true
      }
    ]
  } else {
    const hasSameChild = findObj.children.find((it) => it.name == skuChildRef.value)
    if (hasSameChild) {
      ElNotification({
        title: '规格值重复',
        type: 'warning'
      })
      return
    }
    findObj.children.push({
      name: skuChildRef.value,
      checked: true
    })
  }
  transSku()
  clerSkuItem(record.id)
}

const removeSkuById = (id: any) => {
  const findIndex = skuArr.value.findIndex((it) => it.id == id)
  if (findIndex != undefined) {
    skuArr.value.splice(findIndex, 1)
  }
  transSku()
}

const clerSkuItem = (id: any) => {
  skuChildRef.value = ''
  ifAddSkuChild.value = false
  ifAddSkuChildMap.value[id] = false
}

interface ISecSku {
  id?: number
  content: string
  stock: number
  originalPrice: number
  currentPrice: number
  deleted?: boolean
}

const specSkusList: any = ref<ISecSku[]>([])
const specSkuMenu = ref<string[]>([])
const transSku = () => {
  let menu: string[] = []
  const t = skuArr.value.map((it) => {
    menu.push(it.name)
    if (it?.children) {
      const filter = it?.children?.filter((it2) => it2.checked)
      const tF = filter?.map((it3) => it3.name) ?? []
      return tF
    }
    return []
  })
  menu = menu?.length > 0 ? [...menu, '库存', '原价', '现价'] : []
  specSkuMenu.value = menu
  const ff = t.filter((i) => i?.length != 0)
  console.log('ttt', t, ff)
  const combinations = getAllCombinations(ff)
  specSkusList.value =
    combinations?.map((sk: string[]) => {
      return {
        id: new Date().getTime(),
        content: sk.join(','),
        stock: null,
        originalPrice: null,
        currentPrice: null,
        deleted: false
      }
    }) ?? []

  // console.log('6666', specSkusList.value)
}

watch(
  () => skuArr.value.length,
  () => {
    if (skuArr.value?.length == 0) {
      specSkusList.value = []
    }
  }
)

function getAllCombinations(arrays) {
  const combinations: any = []

  function generateCombinations(currentIndex, currentCombination: any) {
    if (currentIndex === arrays.length) {
      combinations.push(currentCombination)
      return
    }

    const currentArray = arrays[currentIndex]
    for (let i = 0; i < currentArray.length; i++) {
      const newArray = currentCombination.slice() // 复制当前组合
      newArray.push(currentArray[i]) // 添加当前数组的元素到组合中
      generateCombinations(currentIndex + 1, newArray) // 递归处理下一个数组
    }
  }

  generateCombinations(0, [])
  return combinations
}

const transContent = (content: string) => {
  return content?.split(',') ?? []
}

function isEmpty(obj) {
  return Object.values(obj).some(
    (value) =>
      value === null || typeof value === 'undefined' || (typeof value === 'string' && !value)
  )
}

const verifyForm = () => {
  if (!from.titleRef) {
    ElNotification({
      message: '产品标题不能为空',
      type: 'warning'
    })
    return false
  }

  // 调用 every 函数进行判断
  var result1 = customOptions.value.every(isEmpty)
  var result2 = specSkusList.value.every(isEmpty)

  if (result1 || result2) {
    ElNotification({
      message: '产品属性和商品规格不能为空',
      type: 'warning'
    })
    return false
  }

  console.log('自定义属性', customOptions.value)
  console.log('商品你规格', skuArr.value)
  console.log('规格数据', specSkusList.value)
  specs.value = JSON.stringify([skuArr.value, specSkusList.value])
  console.log(specs.value)
  return true
}

const from = reactive({
  titleRef: '',
})

defineExpose({
  from,
  customOptions,
  specs,
  skuArr,
  specSkusList,
  verifyForm
})
const emit = defineEmits(['update-stock']);
const calculateTotalStock = () => {
  const totalStock = specSkusList.value.reduce((total, item) => {
    return total + Number(item.stock || 0);
  }, 0);
  emit('update-stock', totalStock);  // 将总库存传递给父组件
};
</script>

<style scoped lang="less">
.pro-content {
  padding: 20px;

  .EngName {
    display: flex;
    align-items: center;
    margin-bottom: 20px;
    font-size: 13px;

    .EngRight {
      font-size: 13px;
      width: 150px;
      min-width: 150px;
      text-align: right;

      >span {
        color: red;
      }
    }
  }
}

.mg-l-20 {
  margin-left: 20px;
}

.sku-box {
  .sku-ls {
    padding: 6px 0;
    font-size: 13px;
    font-weight: bold;
    display: flex;
    align-items: center;

    .sku-ctrl {
      cursor: pointer;
      display: flex;
      align-items: center;
    }
  }
}

:deep(.el-checkbox) {
  margin-right: 15px;
}

table {
  font-size: 14px;

  tr td {
    text-align: center;
  }
}
input[type='number']::-webkit-outer-spin-button,
input[type='number']::-webkit-inner-spin-button {
  -webkit-appearance: none;
  margin: 0;
}
input[type='number'] {
  -moz-appearance: textfield;
}
</style>
