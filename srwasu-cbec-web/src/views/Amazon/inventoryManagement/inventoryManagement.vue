<template>
  <div class="inventory">
    <div class="header-btn">
      <div class="add" @click="addShop">添加商品</div>
      <div class="batch-del" @click="kucunbatchDel">批量删除</div>
    </div>
    <div class="table">
      <el-table :data="tableData" style="width: 100%" :cell-style="{ textAlign: 'center' }"
        :header-cell-style="{ textAlign: 'center' }" @selection-change="handleSelectionChange">
        <el-table-column type="selection" />
        <el-table-column prop="goodsStatus" label="状态" width="100">
          <template #default="scope">
            <div>{{ scope.row.goodsStatus == 1 ? '在售' : '未在售' }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="spuImgsList" label="商品图片" width="150px">
          <template #default="scope">
            <img :src="scope.row.spuImgsList?.[0]?.imgUrl" class="imgStyle" />
          </template>
        </el-table-column>
        <el-table-column prop="title" label="商品信息" width="150" />
        <el-table-column label="创建日期状态更新日期">
          <template #default="scope">
            <div>{{ scope.row.createTime }}</div>
            <div>{{ scope.row.updateTime }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="stock" label="可售" width="150" />
        <el-table-column prop="price" label="费用预览" width="150">
          <template #default="scope">
            <span>{{ scope.row.minPrice + scope.row.postPrice }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格" />
        <el-table-column prop="minPrice" label="最低价+配送费">
          <template #default="{ row }">
            {{ row.minPrice * 1 + row.postPrice * 1 }}
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="edit(scope.row, 1)">编辑</el-button>
            <el-button link type="primary" size="small" @click="delivery(scope.row, 1)">亚马逊配送</el-button>
            <el-button link type="primary" size="small" @click="kucundel(scope.row, 1)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="elPagination">
      <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize" prev-text="上一页" next-text="下一页"
        :small="small" :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="total"
        @current-change="handleCurrentChange" />
    </div>

    <!-- 编辑商品弹窗 -->
    <el-dialog v-model="dialogVisible" width="40%" top="5%" destroy-on-close>
      <div class="eldialog">
        <div class="eldialog-line">
          <span class="span">商品名称</span>
          <el-input size="large" v-model="info.title" />
        </div>
        <div class="eldialog-line">
          <span class="span">主要图片</span>
          <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
            :on-change="mainUpload">
            <img v-if="mianImageUrl" :src="mianImageUrl" class="img" />
            <img class="img" v-else :src="info.spuImgsList[0].imgUrl" />
          </el-upload>
        </div>
        <div class="eldialog-line">
          <span class="span">状态</span>
          <el-select v-model="statusVal" class="m-2" placeholder="" size="large" style="width: 240px">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div class="eldialog-line">
          <span class="span">商品单价</span>
          <el-input size="large" v-model="info.price" />
        </div>
        <div class="eldialog-line">
          <span class="span">运送费</span>
          <el-input size="large" v-model="info.postPrice" />
        </div>

        <div class="EngName">
          <span class="EngRight"></span>
          <div class="sku-box">
            <div class="sku-ls" v-for="sk in skuArr" :key="sk.id">
              <div class="sku-ls-header">
                <span>规格标题：{{ sk.name }}</span>
                <span class="sku-ctrl sku-del" @click="removeSkuById(sk.id)">
                  删除
                </span>
              </div>
              <div class="sku-ls-foter">
                <!-- <span v-if="sk.ymxSkuList && !sk.children">
                  <el-checkbox v-model="sk.checked" v-for="(sc, index) in sk.ymxSkuList" :key="`${sk.id}${sc}${index}`"
                    :label="sc.skuContent" size="large" @change="transSku" />
                </span> -->

                <span style="padding: 0 0 0 10px" v-if="sk.children?.length > 0">
                  <el-checkbox v-model="sc.checked" v-for="(sc, index) in sk.children" :key="`${sk.id}${sc}${index}`"
                    :label="sc.name" size="large" @change="transSku" />
                </span>
                <span v-if="!ifAddSkuChildMap[sk.id]" class="sku-ctrl" style="margin-top: 20px"
                  @click="ifAddSkuChildMap[sk.id] = true">
                  +添加规格值
                </span>
                <template v-else>
                  <div class="sku-ls-add">
                    <el-input v-model="skuChildRef" placeholder="请输入规格值" style="width: 120px; margin-right: 0" />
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
                  </div>
                </template>
              </div>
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
              <td><el-input v-model="it.stock" placeholder="" style="width: 100px" /></td>
              <td>
                <el-input v-model="it.originalPrice" placeholder="" type="number" style="width: 100px">
                  <template #append>
                    <span>$</span>
                  </template>
                </el-input>
              </td>
            </tr>
          </table>
        </div>
        <div class="EngName" style="margin-top: 30px">
          <el-button type="primary" v-if="!ifAddSku" @click="ifAddSku = true">添加变体</el-button>
          <template v-else>
            <el-input v-model="skuRefValue" placeholder="请输入规格名" style="width: 120px; margin-right: 14px" />
            <el-button type="primary" @click="addGg">确认添加</el-button>
            <el-button type="primary" @click="removeSku">取消</el-button>
          </template>
        </div>

        <div class="confirm">
          <div @click="submit">确定</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElNotification, ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { CircleCheck, CircleClose } from '@element-plus/icons-vue'
import {
  goodsPage,
  goodsDelete,
  batchDelete,
  getGoods,
  updateGoods,
  registerIdentityUpload,
  getSellerId
} from '@/api/amazon/index.ts'

const route = useRoute()
const router = useRouter()
const dialogVisible = ref(false)
const tableData = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref()
const small = ref(false)
const background = ref(false)
const disabled = ref(false)

const statusVal = ref('')
const options = [
  { value: '1', label: '在售' },
  { value: '0', label: '未在售' }
]
const guigeList = ref([])
const variantFlag = ref(true)
const specificationName = ref()
const theSame = ref(false) //相同规格值
const guigeName = ref(false) //相同规格标题
const info = ref()
const inventory = ref() //库存
const price = ref() //
const selection = ref()
const selectionIdArr = ref([])
const ymxSkuList = ref([])
const mianImgVal = ref()
const mianImageUrl = ref()
const spuImgsList = ref([])
const skuFlag = ref(false)
const skuFlag1 = ref(false)
const skuFlag2 = ref(false)

//获取库存商品分页
async function init(val) {
  try {
    const result = await goodsPage({
      pageNo: val || currentPage.value,
      pageSize: pageSize.value,
      agreement: 0,
      title: route.query.title || '',
      sellerId: getSellerId()
    })
    console.log('result', result)
    tableData.value = result.list
    total.value = result.total
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  //获取库存商品分页
  init()
})

//库存分页
const handleCurrentChange = async (val: number) => {
  init(val)
}

//添加商品
const addShop = () => {
  router.push('/amazon/inventory/inventoryCommodity')
}

const handleSelectionChange = (e) => {
  console.log(e)
  selection.value = e
}

async function finishedGoods(id) {
  try {
    const result = await getGoods({ id })
    console.log("$$$", result)
    info.value = result
    const skuArrMap = new Map();
    const ymxSkuList = result.ymxSkuList
    //处理规格名和规格值
    ymxSkuList.forEach(item => {
      const names = item.skuContent.split(',');
      const values = item.skuValue.split(',');
      specSkuMenu.value = [...names, '库存', '你的价格']
      //列表展示：
      for (let i = 0; i < names.length; i++) {
        const name = names[i];
        const value = values[i];

        if (!skuArrMap.has(name)) {
          skuArrMap.set(name, []);
        }
        const existingValues = skuArrMap.get(name);
        const existingValue = existingValues.find(v => v.name === value);
        if (existingValue) {
          existingValue.checked = true;
        } else {
          existingValues.push({ name: value, checked: true });
        }
      }
    });
    skuArr.value = Array.from(skuArrMap).map(([name, children]) => ({
      name,
      id: new Date().getTime(),
      children
    }));
    // transSku()
    let menu: string[] = []
    const t = skuArr.value.map((it) => {
      menu.push(it.name || it.title)
      if (it?.children) {
        const filter = it?.children?.filter((it2) => it2.checked)
        const tF = filter?.map((it3) => it3.name) ?? []
        return tF
      }
      if (it?.ymxSkuList) {
        console.log("&88", it)
        const filter = it?.ymxSkuList?.filter((it2) => it2.checked)
        const tF = filter?.map((it3) => it3.skuValue) ?? []
        return tF
      }
      return []
    })
    const ff = t.filter((i) => i?.length != 0)
    const combinations = getAllCombinations(ff)
    // ymxSkuList
    specSkusList.value =
      combinations?.map((sk: string[]) => {
        return {
          id: new Date().getTime(),
          content: sk.join(','),
          stock: 999,
          originalPrice: null,
          currentPrice: null,
          deleted: false
        }
      }) ?? []
    specSkusList.value.forEach(itemA => {
      const matchingItem = ymxSkuList.find(item => {
        const skuValues = item.skuValue.split(',');
        const contents = itemA.content.split(',');
        return skuValues[0] === contents[0] && skuValues[1] === contents[1];
      });
      if (matchingItem) {
        itemA.stock = matchingItem.stock;
        itemA.originalPrice = matchingItem.price;
      }
    });

    // 输出更新后的 listA
    console.log('更新后', specSkusList);
    //
    dialogVisible.value = true
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}
//上传图片
const mainUpload = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  console.log(res)
  mianImgVal.value = res
  mianImageUrl.value = res.data
}


//编辑
const edit = (e) => {
  finishedGoods(e.id)
  if (e.goodsStatus == 1) {
    statusVal.value = '在售'
  } else {
    statusVal.value = '未在售'
  }
}

//编辑确定
const submit = async () => {
  if (!skuArr.value.length) {
    ElMessage.error({ message: '请添加规格' })
    return
  } else {
    skuFlag.value = true
  }

  if (skuFlag.value) {
    skuArr.value.forEach(item => {
      if (!item.children?.length) {
        ElMessage.error({ message: '请添加规格值' })
        return
      } else {
        skuFlag1.value = true
      }
    })
  }

  if (skuFlag1.value) {
    specSkusList.value.forEach(item => {
      if (!item.originalPrice) {
        ElMessage.error({ message: '请填写完整数据' })
        return
      } else {
        skuFlag2.value = true
      }
    })
  }

  if (skuFlag2.value) {
    spuImgsList.value.push(mianImgVal.value)
    let newDataAndImgUrlArr
    if (mianImgVal.value) {
      newDataAndImgUrlArr = spuImgsList.value.map(obj => {
        return {
          id: info.value.spuImgsList[0].id,
          name: obj.data,
          imgUrl: obj.data
        };
      });
    }


    const skuMap = new Map();
    skuArr.value.forEach(item => {
      specSkusList.value.forEach(itm => {
        const key = itm.content;
        const value = skuMap.get(key);
        if (value) {
          value.skuContent += ',' + item.name;
        } else {
          skuMap.set(key, {
            skuContent: item.name,
            skuValue: itm.content,
            stock: itm.stock,
            price: itm.originalPrice
          });
        }
      });
    });
    ymxSkuList.value = []
    ymxSkuList.value.push(...skuMap.values());
    if (newDataAndImgUrlArr) {
      const result = await updateGoods({
        id: info.value.id,
        title: info.value.title,
        goodsStatus: info.value.goodsStatus,
        price: info.value.price,
        postPrice: info.value.postPrice,
        ymxSkuList: ymxSkuList.value,
        spuImgsList: newDataAndImgUrlArr
      })
      if (result) {
        ElMessage.success({ message: "操作成功" })
        dialogVisible.value = false
        init()
      }
    } else {
      const result = await updateGoods({
        id: info.value.id,
        title: info.value.title,
        goodsStatus: info.value.goodsStatus,
        price: info.value.price,
        postPrice: info.value.postPrice,
        ymxSkuList: ymxSkuList.value
      })
      if (result) {
        ElMessage.success({ message: "操作成功" })
        dialogVisible.value = false
        init()
      }
    }
  }
}

//配送
const delivery = (e) => {
  router.push({
    path: '/amazon/inventoryDelivery',
    query: { id: e.id }
  })
}

//删除
const kucundel = async (e) => {
  if (!selection.value) {
    ElMessage.error('请选择需要删除的商品')
    return
  } else {
    const result = await goodsDelete({ id: e.id })
    if (result) {
      ElMessage.success('操作成功')
      init()
    }
  }
}

//批量删除
const kucunbatchDel = async () => {
  if (!selection.value) {
    ElMessage.error('请至少选择一个需要删除商品')
    return
  } else {
    const arr = selection.value.map((item) => `ids=${item.id}`)
    const result = await batchDelete(arr.join('&'))
    if (result) {
      ElMessage.success('操作成功')
      setTimeout(() => {
        init()
      }, 1000)
    }
  }
}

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
const skuArr = ref<ISku[]>([])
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
  console.log('111', skuArr)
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
    menu.push(it.name || it.title)
    if (it?.children) {
      const filter = it?.children?.filter((it2) => it2.checked)
      const tF = filter?.map((it3) => it3.name) ?? []
      return tF
    }



    if (it?.ymxSkuList) {
      console.log("&88", it)
      const filter = it?.ymxSkuList?.filter((it2) => it2.checked)
      const tF = filter?.map((it3) => it3.skuValue) ?? []
      return tF
    }

    return []
  })
  menu = menu?.length > 0 ? [...menu, '库存', '你的价格'] : []

  specSkuMenu.value = menu
  const ff = t.filter((i) => i?.length != 0)
  const combinations = getAllCombinations(ff)
  console.log('com', combinations)
  specSkusList.value =
    combinations?.map((sk: string[]) => {
      console.log("555", sk)
      return {
        id: new Date().getTime(),
        content: sk.join(','),
        stock: 999,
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

defineExpose({
  customOptions,
  specs,
  skuArr,
  specSkusList,
  verifyForm
})
</script>

<style scoped lang="less">
.inventory {
  padding: 0 40px;
}

.header-btn {
  display: flex;
  flex-direction: row;
  justify-content: flex-end;
  font-size: 13px;
}

.header-btn .add,
.header-btn .batch-del {
  width: 100px;
  height: 30px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  border-radius: 100px;
}

.add {
  background: #febd69;
}

.batch-del {
  margin-left: 20px;
  background: #c1bebe;
}

.table {
  width: 100%;
  margin-top: 30px;
}

.imgStyle {
  width: 100px;
}

.elPagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.eldialog {
  padding: 0 150px;
}

.eldialog-line {
  display: flex;
  align-items: center;
  margin-top: 20px;
}

.eldialog-line1 {
  margin-top: 20px;
}

.eldialog-line .span {
  display: inline-block;
  width: 100px;
}

.eldialog-line .img {
  width: 120px;
}

.eldialog-line-header {
  flex: 1;
  display: flex;
  justify-content: space-between;
}

.eldialog-line-header .delete {
  color: red;
  cursor: pointer;
}

.eldialog-line-content {
  display: flex;
  margin-top: 10px;
  flex-wrap: wrap;
}

.eldialog-line-content span {
  margin-right: 20px;
}

.variant-btn {
  width: 80px;
  height: 30px;
  line-height: 30px;
  color: #fff;
  text-align: center;
  cursor: pointer;
  background: #409eff;
  border-radius: 5px;
}

.variant-div {
  display: flex;
  align-items: center;
}

.variant-div .input {
  width: 150px;
}

.variant-div .variant-btn {
  margin-left: 20px;
}

.guigeValue {
  color: #409eff;
  cursor: pointer;
}

.guige-div {
  display: flex;
  margin-top: 20px;
  align-items: center;
}

.guige-div .input {
  width: 150px;
  margin-right: 10px;
}

.guige-div .el-icon {
  padding: 5px 10px;
  font-size: 25px;
  color: #409eff;
  cursor: pointer;
}

.eldialog-line1 .eldialog-box {
  height: auto;
}

.eldialog-box-header {
  display: flex;
  height: 40px;
  line-break: 40px;
  font-size: 20px;
  font-weight: 600;
  align-items: center;
}

.eldialog-box-header .div-tit {
  flex: 1;
  text-align: center;
}

.eldialog-box-content {
  display: flex;
}

.eldialog-box-content .div {
  margin: 0 10px;
  line-height: 40px;
  text-align: center;
  flex: 1;
  align-items: center;
}

.styles {
  width: 100px;
}

.confirm {
  display: flex;
  flex-direction: row;
  justify-content: center;
}

.confirm div {
  width: 120px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  background: #febd69;
  border-radius: 20px;
  margin-top: 30px;
  cursor: pointer;
}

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
    flex-direction: column;
    align-items: center;

    .sku-ls-header {
      width: 100%;
      display: flex;
      flex-direction: row;
      align-items: center;
      justify-content: space-between;
      height: 50px;
    }

    .sku-ls-foter {
      width: 100%;
      display: flex;
      flex-direction: column;

      .sku-ls-add {
        display: flex;
        flex-direction: ;
        align-items: center;
      }
    }

    .sku-ctrl {
      cursor: pointer;
      display: flex;
      align-items: center;
      color: #409eff;
    }

    .sku-del {
      color: red;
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
</style>
