<template>
  <div class="pro-content">
    <div class="wrap">
      <div class="box">
        <div class="inventory-header">
          <div class="div">基本信息</div>
          <div class="div">图片</div>
          <div class="div">产品规格</div>
          <div class="div">物流和交易信息</div>

        </div>
        <div class="inventory-header-border">
          <div class="div1" v-if="div1Flag"></div>
          <div class="div2" v-if="div4Flag"></div>
          <div class="div3" v-if="div2Flag"></div>
          <div class="div4" v-if="div3Flag"></div>
        </div>
        <div class="inventory-content">
          <!-- 基本信息 -->
          <div v-if="div1Flag">

            <div class="EngName">
              <span class="EngRight"> <span>*</span>商品名称：</span>
              <el-input class="input" v-model="provName" style="width: 220px" :maxlength="100" show-word-limit/>
            </div>
            <div class="EngName">
              <span class="EngRight"> <span>*</span>品牌：</span>
              <el-input class="input" v-model="brand" style="width: 220px" :maxlength="20" show-word-limit />
            </div>
            <div class="EngName" v-for="opt in customOptions" :key="opt.id">
              <span class="EngRight"><span>*</span>自定义属性：</span>
              <el-input v-model="opt.attribute" placeholder="自定义属性-如：保修" style="width: 220px" :maxlength="15" show-word-limit/>
              <el-input v-model="opt.attributeValue" placeholder="属性值-如：三年" style="width: 220px" :maxlength="25" show-word-limit class="mg-l-20" />
              <!-- <el-input v-model="opt.attribute" style="width: 220px" /> -->
              <!-- <el-input v-model="opt.attributeValue" style="width: 220px" class="mg-l-20" /> -->
              <el-button type="danger" link class="mg-l-20" @click="delOption(opt.id)"
                v-if="customOptions.length > 1">删除</el-button>
            </div>
            <div class="EngName">
              <span class="EngRight"></span>
              <el-button type="primary" link @click="addOption">添加更多+</el-button>
            </div>
          </div>
          <!-- 变化 -->
          <div v-if="div2Flag">
            <div class="change-tit">添加变体</div>
            <div class="change-txt-tit">列出以下主题的所有变体术语</div>
            <div class="change-txt">
              对于下面的字段，列出您的产品存在的变体。例如，如果您销售小号、中号和大号以及白色和黑色的海盗衬衫，请列出所有这些条款。即使您没有携带所有组合，
              或者某些组合暂时缺货，这也是必要的。在下一页上，您将能够删除任何无效的变体。
            </div>
            <div class="EngName guigetab" v-if="skuArr?.length > 0">
              <div class="guigetab-div" v-for="sk in skuArr" :key="sk.id">
                <div class="guigetab-header">
                  <div>规格标题：{{ sk.name }}</div>
                  <div class="change-box-del" @click="removeSkuById(sk.id)">删除</div>
                </div>
                <div class="guigetab-foter">
                  <div>
                    <span style="padding: 0 0 0 10px" v-if="sk.children?.length > 0">
                      <el-checkbox v-model="sc.checked" v-for="(sc, index) in sk.children"
                        :key="`${sk.id}${sc}${index}`" :label="sc.name" size="large" @change="transSku" />
                    </span>
                  </div>

                  <div class="addguige" v-if="!ifAddSkuChildMap[sk.id]" @click="ifAddSkuChildMap[sk.id] = true">
                    +添加规格值
                  </div>
                  <!-- </span> -->
                  <template v-else>
                    <div class="guigeadd">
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
            <div class="EngName">
              <el-button type="primary" class="add-change" v-if="!ifAddSku" @click="ifAddSku = true">添加变体</el-button>
              <template v-else>
                <div class="change-div">
                  <el-input v-model="skuRefValue" placeholder="请输入规格名" style="width: 120px; margin-right: 14px" />
                  <div type="primary" @click="addGg">确认添加</div>
                  <div type="primary" @click="removeSku">取消</div>
                </div>
              </template>
            </div>
            <div class="sku-table">
              <table style="width: 100%">
                <tr style="font-weight: bold">
                  <td v-for="(it, i) in specSkuMenu" :key="`${it}${i}`">{{ it }}</td>
                </tr>
                <tr v-for="(it, i) in specSkusList" :key="`${it.content}${i}`">
                  <td v-for="(c, index) in transContent(it.content)" :key="`${c}${index}`">{{ c }}</td>
                  <td><el-input v-model="it.stock" placeholder="" type="number" style="width: 100px" /></td>
                  <td>
                    <el-input v-model="it.originalPrice" placeholder="" type="number" style="width: 150px">
                      <template #append>
                        <span>$</span>
                      </template>
                    </el-input>
                  </td>
                </tr>
              </table>
            </div>
          </div>
          <!-- 提供 -->
          <div v-if="div3Flag">
            <div class="provide">

              <div class="provide-div">
                <span class="span">运输模板:</span>
                <el-select v-model="yunfeiTem" class="input" placeholder="运费模板" size="large">
                  <el-option v-for="item in options" :key="item.title" :label="item.title" :value="item.id" />
                </el-select>
              </div>
              <div class="provide-div">
                <span class="span">厂商建议零售价:</span>
                <el-input v-model="retailPrice" placeholder="请输入数字" class="input" type="number"
                  :formatter="(value) => `${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
                  :parser="(value) => value.replace(/\$\s?|(,*)/g, '')">
                  <template #suffix>
                    <span style="color: #606266;">$</span>
                  </template>
                </el-input>
              </div>
              <div class="provide-div">
                <span class="span">发货时间:付款起</span>
                <el-input class="input" v-model="deliveryTime" placeholder="" type="number" />
                <span class="span1">天后</span>
              </div>
              <div class="provide-div">
                <span class="span">最大订货量</span>
                <el-input class="input" v-model="orderQuantity" placeholder="" type="number" />
              </div>
              <div class="provide-div">
                <span class="span">商品尺寸：</span>
                <template v-for="(item, index) in goodsSizeList" :key="index">
                  <el-input v-model="goodsSizeList[index]" style="width: 60px" class="input"
                    :placeholder="index == 0 ? '长' : index == 1 ? '宽' : '高'" />
                  <span style="padding-right: 5px;">cm</span>
                </template>


                <!-- <el-input v-model="goodsSize" class="input" /> -->
              </div>
              <div class="provide-div">
                <span class="span">商品重量：</span>
                <el-input-number v-model="goodsWeight" class="input" :precision="2" :step="1" />
                <span>g</span>
              </div>
              <div class="provide-div">
                <span class="span">配送渠道</span>
                <el-radio-group v-model="agreement" class="radio-group">
                  <el-radio label="0" size="large">如果它销售，我想自己将这个项目运送给客户</el-radio>
                  <el-radio label="1" size="large">如果我的商品销售，我希望亚马逊发货并为我的商品提供客户服务。</el-radio>
                </el-radio-group>
              </div>
            </div>
          </div>
          <!-- 图片 -->
          <div v-if="div4Flag">
            <div class="div4img">
              <div class="img-header">
                <div class="img-div-main">
                  <p>主图</p>
                  <div class="avatar-div">
                    <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                      :on-change="mainUpload" :before-upload="beforeAvatarUpload">
                      <img v-if="mianImageUrl" :src="mianImageUrl" class="avatar" />
                      <el-icon v-else class="avatar-uploader-icon">
                        <Plus />
                      </el-icon>
                    </el-upload>
                  </div>
                </div>
                <div class="img-div-txt">
                  <p>在您修复列表之前，缺少主图像的列表不会出现在搜索或浏览中。</p>
                  <p class="p2">选择清晰、信息丰富且有吸引力的图像。</p>
                  <div class="div-p">
                    <p>图像必须满足以下要求：</p>
                    <p>产品必须至少填充图像的85%。图片必须仅展示待售产品，很少或没有道具，并且没有徽标、水印或插图。图片只能包含作为产品一部分的文本。</p>
                    <p>主图必须是纯白色背景，必须是照片（不是绘图），并且不得包含排除的配件。</p>
                    <p>图像的最长边必须至少为 1000 像素，最短边必须至少为
                      500像素才能进行缩放图片最长边不得超过 10000 像素。</p>
                    <p>JPEG 是首选的图像格式，但您也可以使用 TIFF 和 GIF 文件。</p>
                  </div>
                </div>
              </div>
              <div class="img-foter">
                <p class="foter-title">上传图片</p>
                <div class="foter-div">
                  <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                    :on-change="uploadImg1" :before-upload="beforeAvatarUpload">
                    <img v-if="uploadImage1" :src="uploadImage1" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                      <Plus />
                    </el-icon>
                  </el-upload>
                  <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                    :on-change="uploadImg2" :before-upload="beforeAvatarUpload">
                    <img v-if="uploadImage2" :src="uploadImage2" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                      <Plus />
                    </el-icon>
                  </el-upload>
                  <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                    :on-change="uploadImg3" :before-upload="beforeAvatarUpload">
                    <img v-if="uploadImage3" :src="uploadImage3" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                      <Plus />
                    </el-icon>
                  </el-upload>
                  <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                    :on-change="uploadImg4" :before-upload="beforeAvatarUpload">
                    <img v-if="uploadImage4" :src="uploadImage4" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                      <Plus />
                    </el-icon>
                  </el-upload>
                  <el-upload ref="upload" class="upload-demo" :limit="1" :auto-upload="false" :show-file-list="false"
                    :on-change="uploadImg5" :before-upload="beforeAvatarUpload">
                    <img v-if="uploadImage5" :src="uploadImage5" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                      <Plus />
                    </el-icon>
                  </el-upload>
                </div>
              </div>


            </div>
          </div>

        </div>
      </div>
      <div class="inventory-btn p1" v-if="div1Flag">
        <div class="fanhui" @click="prev1">返回</div>
        <div class="xiayibu" @click="next1">下一步</div>
      </div>

      <!-- 图片 -->
      <div class="inventory-btn p4" v-if="div4Flag">
        <div class="fanhui" @click="prev4">上一步</div>
        <div class="xiayibu" @click="next4">下一步</div>
      </div>
      <!-- 规格 -->
      <div class="inventory-btn p2" v-if="div2Flag">
        <div class="fanhui" @click="prev2">上一步</div>
        <div class="xiayibu" @click="next2">下一步</div>
      </div>
      <div class="inventory-btn p3" v-if="div3Flag">
        <div class="fanhui" @click="prev3">上一步</div>
        <div class="xiayibu" @click="next3">保存并完成</div>
      </div>

    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, watch, onMounted, computed } from 'vue'
import { ElNotification, ElMessage } from 'element-plus'
import { useRouter, useRoute } from 'vue-router'
import { Plus } from '@element-plus/icons-vue'
import type { UploadProps } from 'element-plus'
import { getMoBan, registerIdentityUpload, createGoods, getSellerId } from '@/api/amazon/index.ts'

const route = useRoute()
const router = useRouter()
const div1Flag = ref(true) //基本信息
const div2Flag = ref(false) //变化
const div3Flag = ref(false) //提供
const div4Flag = ref(false) //图片
const provName = ref('') //提供商品名称
const agreement = ref('0') //提供履行协议
const yunfeiTem = ref('') //运费模板
const retailPrice = ref('') //厂商建议零售价
const deliveryTime = ref('') //发货时间
const orderQuantity = ref('') //最大订货量
const brand = ref(); //品牌
const basicFlag = ref(false)
const changeFlag = ref(false)
const options = ref([])
const mianImageUrl = ref()
const uploadImage1 = ref()
const uploadImage2 = ref()
const uploadImage3 = ref()
const uploadImage4 = ref()
const uploadImage5 = ref()

const customAttribute = ref([])
const ymxSkuList = ref([])
const spuImgsList = ref([])
const img1 = ref()
const img2 = ref()
const img3 = ref()
const img4 = ref()
const img5 = ref()
const img6 = ref()
const goodsSize = ref()
const goodsWeight = ref()
const goodsSizeList = ref(['', '', ''])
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

// 运费模板
async function init() {
  //模板列表
  const result = await getMoBan({
    pageSize: 10,
    pageNo: 1,
    sellerId: getSellerId(),
  })
  options.value = result.list
}

onMounted(async () => {
  init()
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
  menu = menu?.length > 0 ? [...menu, '库存', '价格'] : []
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

//基本信息下一步
const next1 = () => {
  div3Flag.value = false
  div2Flag.value = false
  console.log("自定义属性", customOptions.value)
  if (!brand.value) {
    ElNotification.warning({ title: '请将必填项填写完整' })
    return false
  } else if (brand.value) {

    customOptions.value.forEach((item) => {
      if (!item.attribute || !item.attributeValue) {
        ElNotification.warning({ title: '请将必填项填写完整1' })
        basicFlag.value = false
        return false
      } else {
        basicFlag.value = true
      }
    })
  }

  if (basicFlag.value) {
    let newArr = customOptions.value.map(itv => {
      return { attribute: itv.attribute, attributeValue: itv.attributeValue }
    })
    customAttribute.value = [{
      attribute: '品牌',
      attributeValue: brand.value,
      isCustom: 0
    }, ...newArr]
    div1Flag.value = false
    div4Flag.value = true
  }
}

//变化下一步
const next2 = () => {
  div1Flag.value = false
  div4Flag.value = false

  if (skuArr.value.length == 0) {
    ElNotification.warning({ title: '请至少填写一个规格' })
    changeFlag.value = false
    return
  }
  if (skuArr.value) {
    skuArr.value.forEach((item) => {
      if (item.children.length == 0) {
        ElNotification.warning({ title: '请至少填写完整规格值' })
        changeFlag.value = false
        return
      }
      return
    })
  }

  if (specSkusList.value.length != 0) {
    specSkusList.value.forEach(item => {
      if (!item.stock || !item.originalPrice) {
        ElNotification.warning({ title: '请完整填写规格' })
        changeFlag.value = false
        return
      } else {
        changeFlag.value = true
      }
    })
  }

  if (changeFlag.value) {
    // Create a map to store the combined skuContent for each skuValue
    const skuMap = new Map();
    // Iterate through the data and combine skuContent for the same skuValue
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

    // Convert the map values to an array
    ymxSkuList.value = [...skuMap.values()];
    // Output the modified data format
    div2Flag.value = false
    div3Flag.value = true

  }
}


const newDataAndImgUrlArr = ref([])

//提供下一步
const next3 = async () => {
  div1Flag.value = false
  div2Flag.value = false

  if (!provName.value || !yunfeiTem.value || !retailPrice.value
    || !deliveryTime.value || !orderQuantity.value
  ) {

    return ElNotification.warning({ title: '请将必填项填写完整' })
  }
  if (!goodsSizeList.value.every(itc => itc)) {
    return ElNotification.warning({ title: '长宽高不能为空' })

  } else {
    let reg = /^[1-9]\d*(\.\d{1,2})?$/
    let reg2 = /^[1-9]\d*(\.\d+)?$/

    if (!(reg2.test(goodsSizeList.value[0]) && reg2.test(goodsSizeList.value[1]) && reg2.test(goodsSizeList.value[2]))) {
      return ElNotification.warning({ title: '请输入正确长度' })
    }
    if (!reg.test(goodsSizeList.value[0])) {
      goodsSizeList.value[0] = ''
      return ElNotification.warning({ title: '请输入长度最多只能保存两位小数' })
    } else if (!reg.test(goodsSizeList.value[1])) {
      goodsSizeList.value[1] = ''
      return ElNotification.warning({ title: '宽度最多只能保存两位小数' })
    } else if (!reg.test(goodsSizeList.value[2])) {
      goodsSizeList.value[2] = ''
      return ElNotification.warning({ title: '高度最多只能保存两位小数' })

    }
  }

  await createGoods({
    // 提交
    sellerId: getSellerId(),
    title: provName.value,
    categoryId: route.query.cascaderVal,
    freightTemplateId: yunfeiTem.value,
    price: retailPrice.value,
    deliveryDate: deliveryTime.value,
    maxOrderNum: orderQuantity.value,
    agreement: agreement.value,
    spuAttributeList: customAttribute.value,
    ymxSkuList: ymxSkuList.value,
    spuImgsList: newDataAndImgUrlArr.value,
    size: goodsSizeList.value.join(','),
    weight: goodsWeight.value * 1
  })
  newDataAndImgUrlArr.value = []
  ElMessage.success({ message: "操作成功" })
  router.push(`/amazon/inventory/inventoryManagement`)
}


//图片保存并完成
const next4 = async () => {
  if (!mianImageUrl.value) {
    ElNotification.warning({ title: '请上传商品主图' })
    return
  } else {
    spuImgsList.value = [img1.value, img2.value, img3.value, img4.value, img5.value, img6.value]

  }
  newDataAndImgUrlArr.value = [];
  spuImgsList.value.map(obj => {
    if (obj?.data) {
      newDataAndImgUrlArr.value.push({
        name: obj.data,
        imgUrl: obj.data
      })

    }
  });

  div4Flag.value = false
  div2Flag.value = true
}




//基本信息返回
const prev1 = () => {
  router.go(-1)
}

//变化上一步
const prev2 = () => {
  div1Flag.value = false
  div2Flag.value = false
  div3Flag.value = false
  div4Flag.value = true
}

//提供上一步
const prev3 = () => {
  div1Flag.value = false
  div2Flag.value = true
  div3Flag.value = false
  div4Flag.value = false
}

//图片上一步
const prev4 = () => {
  div1Flag.value = true
  div2Flag.value = false
  div3Flag.value = false
  div4Flag.value = false
}

//主图
const mainUpload = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img1.value = res
  mianImageUrl.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}

const uploadImg1 = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img2.value = res
  uploadImage1.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}
const uploadImg2 = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img3.value = res
  uploadImage2.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}
const uploadImg3 = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img4.value = res
  uploadImage3.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}
const uploadImg4 = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img5.value = res
  uploadImage4.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}
const uploadImg5 = async (rawFile) => {
  const res = await registerIdentityUpload({ file: rawFile.raw })
  img6.value = res
  uploadImage5.value = res.data.replace('http://127.0.0.1:48080', 'http://192.168.10.113:48080')
}

const beforeAvatarUpload: UploadProps['beforeUpload'] = (rawFile) => {
  if (rawFile.type !== 'image/jpeg') {
    ElMessage.error('Avatar picture must be JPG format!')
    return false
  } else if (rawFile.size / 1024 / 1024 > 2) {
    ElMessage.error('Avatar picture size can not exceed 2MB!')
    return false
  }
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
.wrap {
  width: 700px;
  height: auto;
  margin: auto;
}

.box {
  width: 100%;
  height: 100%;
  margin: auto;
  border: 1px solid #d1d1d1;
}

.inventory-header {
  display: flex;
  width: 400px;
  margin: 20px auto 10px;
  font-size: 13px;
  align-items: center;
  justify-content: center;
}

.inventory-header .div {
  width: 100px;
  text-align: center;
}

.inventory-header-border {
  width: 400px;
  height: 2px;
  margin: 0 auto;
  background: #e4e7ed;
}

.inventory-header-border .div1 {
  width: 20%;
  height: 4px;
  background: #006170;
}

.inventory-header-border .div2 {
  width: 20%;
  height: 4px;
  margin-left: 25%;
  background: #006170;
}

.inventory-header-border .div3 {
  width: 20%;
  height: 4px;
  margin-left: 53%;
  background: #006170;
}

.inventory-header-border .div4 {
  width: 20%;
  height: 4px;
  margin-left: 80%;
  background: #006170;
}

.inventory-content {
  padding: 20px 20px 30px;
}

.change-tit {
  font-size: 12px;
}

.change-txt-tit {
  margin: 30px 0 20px;
  font-size: 12px;
  color: #02a7f0;
}

.change-txt {
  font-size: 12px;
}

.inventory-btn {
  display: flex;
  flex-direction: row;
  justify-content: flex-end;
  margin: 20px 0;
}

.inventory-btn div {
  width: 100px;
  height: 30px;
  font-size: 13px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  border-radius: 5px;
}

.inventory-btn .fanhui {
  margin-right: 10px;
  background: #e0e0e0;
}

.inventory-btn .xiayibu {
  background: #febd69;
}

.provide-div {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  margin-top: 30px;
}

.provide-div .span {
  width: 100px;
  margin-right: 20px;
  font-size: 13px;
  text-align: right;
}

.provide-div .span::before {
  content: '*';
  color: red;
}

.provide-div .input {
  width: 200px;
  margin-right: 10px;
}

.provide-div .span1 {
  font-size: 13px;
}

.div4img {
  padding: 0 30px;

  .input-item {
    display: flex;
    align-items: center;
    padding: 10px 0;

    .label {
      width: 90px !important;
    }

    :deep(.el-input) {
      width: 200px;
    }
  }
}

.img-header {
  display: flex;
}

.img-foter {}

.foter-title {
  font-size: 13px;
}

.foter-div {
  display: flex;
}

.foter-div .el-upload img {
  width: 100px;
  height: 100px;
  margin-right: 20px;
}

.img-div-main {
  width: 200px;
  margin-right: 20px;
}

.img-div-main p {
  margin: 0;
  font-size: 12px;
  text-align: center;
}

.img-div-txt p {
  margin: 0;
  font-size: 12px;
}

.img-div-txt .p2 {
  padding: 0;
  margin-top: 20px;
}

.div-p {
  margin-top: 20px;
}

.div-p p {
  margin-top: 20px;
}

.radio-group {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
}

.radio-group ::v-deep .el-radio.el-radio--large .el-radio__label {
  font-size: 12px !important;
}

.add-change {
  width: 100px;
  height: 30px;
  margin-top: 40px;
  font-size: 13px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
  border: 1px solid #febd69;
  color: #000;
  border-radius: 5px;
}

.change-div {
  display: flex;
  align-items: center;
  margin-top: 40px;
}

.change-div div {
  width: 80px;
  height: 30px;
  margin-left: 10px;
  font-size: 13px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
  border-radius: 5px;
}

.guigetab {
  margin-top: 30px;
  display: flex;
  flex-direction: column;
  background: #fff;
  border: 1px solid #ffff;
}

.guigetab-div {
  width: 100%;
}

.guigetab-header {
  width: 100%;
  display: flex;
  justify-content: space-between;
  box-sizing: border-box;
  padding: 20px;
  background: #f7f7f7;
}

.change-box-del {
  color: #409eff;
  cursor: pointer;
}

.guigetab-foter {
  width: 100%;
  box-sizing: border-box;
  padding: 20px;
}

.guigetab-foter .addguige {
  font-size: 12px;
  color: #409eff;
  cursor: pointer;
}

.guigeadd {
  display: flex;
  align-items: center;
}

.avatar-div {
  margin-top: 10px;
}

.upload-demo .el-icon {
  width: 120px;
  height: 120px;
  background: rgb(221 221 221 / 50%);
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  font-size: 30px;
}


.avatar-uploader .avatar {
  display: block;
  width: 178px;
  height: 178px;
}

.avatar-uploader .el-upload {
  position: relative;
  overflow: hidden;
  cursor: pointer;
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.foter-div ::v-deep .el-icon.avatar-uploader-icon {
  width: 100px;
  height: 100px;
  margin-right: 20px;
  font-size: 28px;
  color: #8c939d;
  text-align: center;
  background: rgb(221 221 221 / 50%);
}

.upload-demo img {
  width: 120px;
  height: 120px;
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
</style>
