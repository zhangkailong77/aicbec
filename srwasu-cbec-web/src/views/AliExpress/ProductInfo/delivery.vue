<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-25 16:58:54
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->

<template>
  <div>
    <div class="box-card" style="">

      <div v-if="condition == 1">
        <div class="steps">
          <div class="SteState">
            <div class="complete"><img
                src="data:image/png;base64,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" />
            </div>
            <div>选择物流</div>
            <div class="jiange">————————</div>
          </div>
          <div class="SteState">
            <div class="completeThree">2</div>
            <div class="tj">创建物流订单</div>
            <div class="jiange">————————</div>
          </div>
          <div class="SteState">
            <div class="completeThree">3</div>
            <div class="tj">订单完成</div>
          </div>
        </div>

        <div class="content">
          <div class="item">
            <h3>交易订单号</h3>
            <h5>4057238468845755</h5>
          </div>
          <div class="item">
            <h3>发货地址</h3>
            <h5>福建省厦门市湖里区区岳琉路271号</h5>
          </div>
          <div class="item">
            <h3>收货国家</h3>
            <h5>Chile</h5>
          </div>
          <div class="item">
            <h3>包裹重量</h3>
            <h5>1.2kg</h5>
          </div>
        </div>

        <div class="table">
          <span>服务名称</span>
          <span>参考运输时效</span>
          <span>测算运费</span>
        </div>

        <div class="content content1">
          <span>
            <el-radio v-model="radio1" :label="1" size="large">官方物流</el-radio></span>
          <span>预计10天到达</span>
          <span>US$28.50</span>
        </div>
        <div class="content content1">
          <span>
            <el-radio
v-model="radio1" :label="2"
              size="large">自定义物流&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</el-radio></span>
          <span>&nbsp;</span>
          <span>US$28.50</span>
        </div>

        <div class="content ">
          <el-button type="danger" size="large" @click="condition = 2">下一步，创建物流订单</el-button>
        </div>
      </div>

      <div v-if="condition == 2">
        <div class="steps">
          <div class="SteState">
            <div class="complete"><img
                src="data:image/png;base64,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" />
            </div>
            <div>选择物流</div>
            <div class="jiangeActive">————————</div>
          </div>
          <div class="SteState">
            <div class="completeTwo">2</div>
            <div class="tj">创建物流订单</div>
            <div class="jiange">————————</div>
          </div>
          <div class="SteState">
            <div class="completeThree">3</div>
            <div class="tj">订单完成</div>
          </div>
        </div>

        <div class="content">
          <div class="item">
            <h3>确定发件信息(海关申报使用)</h3>
          </div>

          <el-form :model="form1" label-width="auto" style="max-width: 600px">
            <el-form-item label="发件姓名：">
              <el-input v-model="form1.name1" />
            </el-form-item>
            <el-form-item label="联系电话：">
              <el-input v-model="form1.name2" />
            </el-form-item>
            <el-form-item label="联系地址：">
              <el-input v-model="form1.name3" />
            </el-form-item>
            <el-form-item label="邮政编码：">
              <el-input v-model="form1.name4" />
            </el-form-item>
          </el-form>
          <br />
          <div class="item">
            <h3>包裹揽收方案</h3>
          </div>

          <el-radio-group v-model="radio1" size="large">
            <el-radio-button :label="1">上门揽货</el-radio-button>
            <el-radio-button :label="2">自送至中转仓库</el-radio-button>
          </el-radio-group>
          <br />

          <div class="item">
            <h3>退货地址</h3>
          </div>
          <el-form :model="form2" label-width="auto" style="max-width: 600px">
            <el-form-item label="中文姓名：">
              <el-input v-model="form2.name1" />
            </el-form-item>
            <el-form-item label="联系电话：">
              <el-input v-model="form2.name2" />
            </el-form-item>
            <el-form-item label="邮政编码：">
              <el-input v-model="form2.name3" />
            </el-form-item>
            <el-form-item label="中文地址：">
              <el-input v-model="form2.name4" />
            </el-form-item>
          </el-form>
          <br />

          <div class="item">
            <h3>如何处理海外无法投递的退件</h3>
          </div>
          <div class="item">
            <el-radio-group v-model="radio2" size="large">
              <el-radio :label="1" border>退回</el-radio>
              <el-radio :label="2" border>销毁</el-radio>
            </el-radio-group>
          </div>


          <div class="content2">
            <el-checkbox v-model="checked1" label="我已阅读并同意《在线发货-阿里巴巴使用者协议》" size="large" />
            <br />
            <el-button type="danger" size="large" @click="clickMenu">提交发货</el-button>
            <el-button size="large" @click="condition = 1">返回</el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
// import * as AliExpressApi from '@/api/aliExpress/product'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import * as AliexpressApi from '@/api/aliExpress/trad'


// import * as AliExpressApiB2B from '@/api/B2B/inquiry'

defineOptions({ name: 'Delivery' })

const { push } = useRouter()

const { currentRoute } = useRouter()
const { query } = currentRoute.value
const radio1 = ref(1)
const radio2 = ref(1)

const checked1 = ref(false);

const condition = ref(1)

const form1 = reactive({
  name1: '',
  name2: '',
  name3: '',
  name4: '',
});
const form2 = reactive({
  name1: '',
  name2: '',
  name3: '',
  name4: '',
});


// const breadTags = ref()
// if (query.categoryName) {
//   breadTags.value = query.categoryName
// }

// const submitData = async () => {
//   console.log('提交')
// console.log(productAddOneChild.value.verifyForm()) // 产品属性
// console.log(productAddOneSubOneChild.value.verifyForm(), productAddOneSubOneChild.value) // 产品标题
// console.log(productAddOneSubTwoChild.value.verifyForm(), productAddOneSubTwoChild.value.from) // 零售价
// // console.log(productAddOneSubFourChild.value.verifyForm(), productAddOneSubFourChild.value.from) // 产品详情描述
// console.log(productAddTwoChild.value.verifyForm(), productAddTwoChild.value.from) // 包装信息
// // console.log(productAddThreeChild.value.verifyForm(), productAddThreeChild.value.from) // 物流信息
// console.log(productAddFourChild.value.verifyForm()) // 发布协议
// if (
//   productAddOneChild.value.verifyForm() &&
//   productAddOneSubOneChild.value.verifyForm() &&
//   productAddOneSubTwoChild.value.verifyForm() &&
//   productAddTwoChild.value.verifyForm() &&
//   productAddFourChild.value.verifyForm()
// ) {
//   let basicAttrs = productAddOneChild.value.customOptions // 商品属性
//   let goodsSpec = productAddOneChild.value.specs // 商品规格,规格数据json

//   let title = productAddOneChild.value.from.titleRef // 产品标题
//   let imgs = productAddOneSubOneChild.value.from.imgStr // 产品图片
//   let saleType = productAddOneSubOneChild.value.from.saleTypeRef // 材质类型
//   let inventoryReduceType = productAddOneSubOneChild.value.from.inventoryReduceTypeRef // 库存扣减
//   let unit = productAddOneSubOneChild.value.from.unitRef // 计量单位

//   let retailPrice = productAddOneSubTwoChild.value.from.retailPriceRef // 商品零售价
//   let inventory = productAddOneSubTwoChild.value.from.inventoryRef // 库存
//   let deliveryDate = productAddOneSubTwoChild.value.from.deliveryDateRef // 发货期

//   let description = productAddOneSubFourChild.value.descriptionRef // 产品详情

//   let weight = productAddTwoChild.value.from.weightRef // 产品重量
//   let d14 = productAddTwoChild.value.from.lRef // 长
//   let d15 = productAddTwoChild.value.from.wRef // 宽
//   let d16 = productAddTwoChild.value.from.hRef // 高

//   let freightTemplateId = productAddThreeChild.value.freightTemplateIdRef // 运费模板

//   let videoUrl = productAddOneSubThreeChild.value.fileVideoStr // 商品视频
//   let vodeoCoverUrl = productAddOneSubThreeChild.value.fileImgStr // 商品视频封面

//   let from: any = {
//     title: title,
//     unit: unit,
//     saleType: saleType,
//     inventoryReduceType: inventoryReduceType,
//     retailPrice: retailPrice,
//     inventory: inventory,
//     deliveryDate: deliveryDate,
//     description: description,
//     weight: weight,
//     size: d14 + ',' + d16 + ',' + d15,
//     putAway: 0,
//     freightTemplateId: freightTemplateId,
//     basicAttrs: basicAttrs,
//     goodsSpec: goodsSpec,
//     imgs: imgs,
//     videoUrl: videoUrl,
//     vodeoCoverUrl: vodeoCoverUrl,
//   }
//   console.log(from)

//   if (query.id) {
//     from.id = query.id
//     await AliExpressApi.goodsUpdate(from)
//     ElMessage({
//       type: 'success',
//       message: '产品修改成功'
//     })
//   } else {
//     await AliExpressApi.goodsCreate(from)
//     ElMessage({
//       type: 'success',
//       message: '产品添加成功'
//     })
//   }

//   push({
//     path: '/smtPro/productMg'
//   })
// }
// }

/** 初始化 **/
onMounted(async () => {
  // let obj = AliExpressApiB2B.get(null);
  // console.log("11111111111111111111111")
  // console.log(obj)

  if (query.id) {
    // let data = await AliExpressApi.goodsGet(query.id)
    // console.log(data)
    // productAddOneChild.value.from.titleRef = data.title // 产品标题
    // console.log(JSON.parse(data.goodsSpec))
    // productAddOneChild.value.customOptions = data.basicAttrs // 商品属性
    // productAddOneChild.value.skuArr = JSON.parse(data.goodsSpec)[0] // 商品规格,规格数据json
    // productAddOneChild.value.specSkusList = JSON.parse(data.goodsSpec)[1] // 商品规格,规格数据json

    // productAddOneSubOneChild.value.from.imgStr = data.imgs // 产品图片
    // productAddOneSubOneChild.value.from.saleTypeRef = data.saleType // 材质类型
    // productAddOneSubOneChild.value.from.inventoryReduceTypeRef = data.inventoryReduceType // 库存扣减
    // productAddOneSubOneChild.value.from.unitRef = data.unit // 计量单位

    // productAddOneSubTwoChild.value.from.retailPriceRef = data.retailPrice // 商品零售价
    // productAddOneSubTwoChild.value.from.inventoryRef = data.inventory // 库存
    // productAddOneSubTwoChild.value.from.deliveryDateRef = data.deliveryDate // 发货期

    // productAddOneSubFourChild.value.descriptionRef = data.description // 产品详情

    // productAddTwoChild.value.from.weightRef = data.weight // 产品重量
    // productAddTwoChild.value.from.lRef = data.size.split(',')[0] // 长
    // productAddTwoChild.value.from.wRef = data.size.split(',')[1] // 宽
    // productAddTwoChild.value.from.hRef = data.size.split(',')[2] // 高

    // productAddThreeChild.value.freightTemplateIdRef = data.freightTemplateId // 运费模板


    // productAddOneSubThreeChild.value.fileVideoStr = data.videoUrl // 商品视频
    // productAddOneSubThreeChild.value.fileImgStr = data.vodeoCoverUrl // 商品视频封面
  }
})

const clickMenu = async () => {
  // alert(radio1.value)
  if (!form1.name1 || !form1.name2 || !form1.name3 || !form1.name4) {
    ElMessage({
      type: 'warning',
      message: '请输入确定发件信息'
    })
    return;
  }
  if (!form2.name1 || !form2.name2 || !form2.name3 || !form2.name4) {
    ElMessage({
      type: 'warning',
      message: '请输入退货地址信息'
    })
    return;
  }

  if (!checked1.value) {
    ElMessage({
      type: 'warning',
      message: '请阅读并同意《在线发货-阿里巴巴使用者协议》'
    })
    return;
  }

  // 发货计分
  let num = 2;
  if (radio1.value == 1) {
    num++;
  }
  if (radio2.value == 1) {
    num++;
  }
  await AliexpressApi.fahuojifen(num);
  ElMessage({
    type: 'success',
    message: '提交成功'
  })


  const data = await AliexpressApi.orderPage({status:""})

  data.list.forEach(element => {
    if (element.id == query.id) {
      element.status = 2;
    }
  });
  localStorage.setItem("orderList", JSON.stringify(data.list));

  push({
    path: '/smtTrading/index'
  })
}

// function scrollToAnchor(anchorId) {
// const targetElement = document.getElementById(anchorId)
// if (targetElement) {
//   // window.location.hash = anchorId // 设置 URL 中的锚点
//   targetElement.scrollIntoView({ behavior: 'smooth' }) // 滚动到目标元素
// }
// }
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

.bread-cls {
  padding: 10px 10px;
  display: flex;
  font-size: 14px;
  align-items: center;

  >div>span {
    display: inline-flex;
    align-items: center;
    font-size: 14px;
  }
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

.product-title {
  display: flex;
  align-items: center;
  margin: 12px 0;

  >span {
    font-weight: bold;
    font-size: 22px;
  }
}

.steps {
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  border-radius: 5px;
  padding: 16px 10px;

  .SteState {
    display: flex;
    align-items: center;
    color: #ff5a59;
    font-size: 14px;

    .complete {
      display: flex;
      align-items: center;
      text-align: center;
      margin-right: 4px;

      >img {
        width: 26px;
        height: 26px;
      }
    }

    .completeTwo {
      margin-left: 10px;
      width: 26px;
      height: 26px;
      background: #ff5a59;
      text-align: center;
      border-radius: 50%;
      color: #fff;
      line-height: 26px;
      margin-right: 10px;
    }

    .completeThree {
      margin-left: 10px;
      width: 26px;
      height: 26px;
      // background: #ff5a59;
      text-align: center;
      border-radius: 50%;
      // color: #fff;
      line-height: 26px;
      margin-right: 10px;
      background: #fff;
      border: 1px solid #000;
      opacity: 0.5;
      color: #000;
    }

    .jiange {
      margin-left: 10px;
      color: #d8d8d8;
      font-family: Helvetica, sans-serif;
    }

    .jiangeActive {
      color: #ff5a59;
      // background: #ff5a59;
    }

    .tj {
      color: #000;
      opacity: 0.5;
    }
  }
}

:deep(.el-radio-button__original-radio:checked+.el-radio-button__inner) {
  background-color: #ff5a59;
  border-color: #ff5a59;
  box-shadow: -1px 0 0 0 #ff5a59;
}

:deep(.el-radio-button__inner:hover) {
  color: #ff5a59;
}

:deep(.el-radio.is-bordered.is-checked, .el-radio__input.is-checked+.el-radio__label) {
  color: #ff5a59;
  border-color: #ff5a59;
}

:deep(.el-radio__input.is-checked .el-radio__inner) {
  color: #ff5a59;
  border-color: #ff5a59;
  background-color: #ff5a59;
}

:deep(.el-radio__input.is-checked+.el-radio__label) {
  color: #ff5a59;
}

.content {
  padding: 50px 150px;
  background-color: #fff;
}

.item {
  margin-bottom: 50px;

  h5 {
    color: #AAAAAA;
  }
}

.table {
  margin: 20px;
  width: 100%;
  display: flex;
  justify-content: space-evenly;
  font-size: 20px;
  font-weight: bold;
}

.content1 {
  display: flex;
  justify-content: space-evenly;
  font-size: 14px;
  padding: 10px 0px;
  // font-weight: bold;
}

.content2 {
  background-color: #fff;
  padding: 0px 150px 50px 150px;
  text-align: right;
}
</style>
