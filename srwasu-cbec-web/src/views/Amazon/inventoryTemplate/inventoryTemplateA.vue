<template>
  <div class="inventory">
    <div class="fanhui" @click="back">{{'<'}} 返回运费模板列表</div>
    <div class="templateTitle">运费模板设置</div>
    <div class="step">
      <el-steps :active="4" finish-status="success">
        <el-step title="" description="基础信息设置" />
        <el-step title="" description="选择当前发货地的承运商" />
        <el-step title="" description="填写运费详情" />
        <el-step title="" description="保存运费模板" />
      </el-steps>
    </div>
    <div class="inventory-content">
      <div class="inventory-content-tit">基础信息设置</div>
      <div class="basic-info">
        <div class="basic-info-div">
          <div class="firstdiv">模板名称：</div>
          <div class="lastdiv">
            <el-input v-model="title" class="input" placeholder="请填写模板名称" />
          </div>
        </div>
        <div class="basic-info-div">
          <div class="firstdiv">选择发货地：</div>
          <div class="lastdiv">
            <el-radio-group v-model="radio1">
              <el-radio-button label="中国大陆" />
            </el-radio-group>
          </div>
        </div>
        <div class="basic-info-div">
          <div class="firstdiv">发货地邮编：</div>
          <div class="lastdiv">
            <el-input v-model="placeOfDeliveryCode" class="input" placeholder="请填写发货地邮编" />
          </div>
        </div>
        <div class="basic-info-div">
          <div class="firstdiv">支持物流方式：</div>
          <div class="lastdiv">
            <el-radio-group v-model="radio">
              <el-radio :label="1">快递</el-radio>
              <el-radio :label="2">空运快箱</el-radio>
              <el-radio :label="3">海运快箱</el-radio>
            </el-radio-group>
          </div>
        </div>
        <div class="basic-info-div">
          <div class="firstdiv">解决方案：</div>
          <div class="lastdiv">
            <el-radio-group v-model="radio2" @change="solution($event)">
              <el-radio-button  label="普货解决方案（一件代发专区适用）" />
              <el-radio-button  label="带电解决方案（一件代发专区适用）" />
              <el-radio-button  label="美容个护解决方案" />
              <el-radio-button  label="眼镜解决方案" />
              <el-radio-button  label="自定义方案" />
            </el-radio-group>
          </div>
        </div>
        <div class="basic-info-div">
          <div class="firstdiv1"></div>
          <div class="lastdiv">
            <div class="div">
              <div v-if="solutionContent == '普货解决方案（一件代发专区适用）'">
                <span class="txt">适配行业/商品：服装、流行配饰、鞋帽、箱包、礼品工艺品、运动户外用品、包装&印刷、宠物用品等行业中的普货商品。 解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。 特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</span>
              </div>
              <div v-if="solutionContent == '带电解决方案（一件代发专区适用）'">
                <span class="txt">适配行业/商品：手表、蓝牙耳机、智能穿戴设备、美容仪器、家用小电器等 电池和功率要求：仅支持内置电池和配套电池，功率≤100Wh。（大功率不适用） 解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。 特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</span>
              </div>
              <div v-if="solutionContent == '美容个护解决方案'">
                <span class="txt">适配行业/商品：口红、眼影、玻尿酸、沐浴露，洗发水、肥皂、墨水、笔类、香薰蜡烛等。 本套解决方案不适合含酒精类产品。</span>
              </div>
              <div v-if="solutionContent == '眼镜解决方案'">
                <span class="txt">适配行业/商品：眼镜</span>
              </div>
              <!-- <div v-if="solutionContent == '自定义方案'">自定义方案</div> -->
            </div>
          </div>
        </div>
        <div class="basic-info-div" v-if="customFlag">
          <div class="firstdiv">运费调整比例：</div>
          <div class="lastdiv">
            <el-input-number
              v-model="num"
              :min="1"
              :max="120"
              controls-position="right"
              @change="handleChange"
            />
          </div>
        </div>
        <div class="basic-info-div" v-if="customFlag">
          <div class="firstdiv1"></div>
          <div class="lastdiv">
            <p class="txt">买家支付运费 = 平台运费 * 运费调整比例</p>
            <p class="txt">例如：亚马逊物流运费是 100 USD，则向买家展示和收取运费为 119 USD</p>
          </div>
        </div>
      </div>
      <div class="basic-info-foter" v-if="customFlag">
        <p>说明</p>
        <p>1: 关于目的国国家系统已自动将对应运力线可承运的国家默认选中，如需更改可配置完成之后进入编辑页面进行修改。</p>
        <p>2: 关于发货地仓库系统根据发货地邮编对仓到门的运力线进行了智能选择，如需更改可配置完成之后进入编辑页面进行修改。</p>
      </div>
      <!-- 物流方式选型 -->
      <div class="logistics" v-if="!customFlag">
        <div class="header">
          <p class="tit">物流方式选择</p>
          <p>1.务必关注各运力线的承运限制说明。不同商品类型配置不同运费模板，比如带电产品运费模板勾选可承运带电的运力线，不要配置普货运力线，避免错误配置买家选择下单后无法出运。</p>
          <p>2.运费模板中配置亚马逊国际站物流方案，买家选择该方案，卖家必须严肃化履约使用亚马逊国际站物流方案完成发货，不可使用商家自有线下渠道完成发货。</p>
        </div>
        <div class="logistics-content">
          <div>
            <span class="span">选择物品类型</span>
            <el-radio-group class="logistics-radio" v-model="logisticsRadio" @change="logisticsChange">
              <el-radio label="1" size="large" border>普货</el-radio>
              <el-radio label="2" size="large" border>带电</el-radio>
            </el-radio-group>
          </div>
          <div>
            <div class="tit">快递-优选</div>
            <div class="checkDiv">
              <span class="span">跨境直采</span>
              <el-checkbox-group v-model="xuancai" @change="checkboxChange($event)">
                <el-checkbox label="FedEx IP" />
                <el-checkbox label="UPS Saver" disabled />
                <el-checkbox label="UPS Saver香港" />
                <el-checkbox label="HKDHL" disabled/>
              </el-checkbox-group>
            </div>
            <div class="checkDiv">
              <span class="span">行业专线</span>
              <el-checkbox-group v-model="xuanzhuan" @change="checkboxChange($event)">
                <el-checkbox label="全球3C&普货专线" :ref="checkBoxRef" />
                <el-checkbox label="全球普货专线" disabled />
                <el-checkbox label="全球化妆品专线" disabled />
                <el-checkbox label="HKDHL" disabled />
              </el-checkbox-group>
            </div>
          </div>
          <!-- <div>
            <div class="tit">快递-标准</div>
            <div class="checkDiv">
              <span class="span">跨境直采</span>
              <el-checkbox-group v-model="biaocai" @change="checkboxChange($event)">
                <el-checkbox label="FedEx IE香港" />
                <el-checkbox label="UPS Expedited香港" />
                <el-checkbox label="ARAMEX" disabled />
                <el-checkbox label="DPEX" disabled />
                <el-checkbox label="DPEX香港" disabled />
              </el-checkbox-group>
            </div>
            <div class="checkDiv">
              <span class="span">行业专线</span>
              <el-checkbox-group v-model="biaozhuan" @change="checkboxChange($event)">
                <el-checkbox label="中美无忧专线" disabled />
                <el-checkbox label="标准3C&普货专线" />
                <el-checkbox label="欧美普货专线" disabled />
                <el-checkbox label="全球重货专线" disabled />
                <el-checkbox label="北美特殊品专线" disabled />
                <el-checkbox label="假发专线" disabled />
              </el-checkbox-group>
            </div>
          </div>
          <div>
            <div class="tit">快递-经济</div>
            <div class="checkDiv">
              <span class="span">跨境直采</span>
              <el-checkbox-group v-model="jingcai" @change="checkboxChange($event)">
                <el-checkbox label="邮政EMS" />
              </el-checkbox-group>
            </div>
            <div class="checkDiv">
              <span class="span">行业专线</span>
              <el-checkbox-group v-model="jingzhuan" @change="checkboxChange($event)">
                <el-checkbox label="全球纯电专线" />
              </el-checkbox-group>
            </div>
          </div>
          <div>
            <div class="tit">小包</div>
            <div class="checkDiv">
              <span class="span">跨境直采</span>
              <el-checkbox-group v-model="xiaocai" @change="checkboxChange($event)">
                <el-checkbox label="邮政e邮宝" />
              </el-checkbox-group>
            </div>
            <div class="checkDiv">
              <span class="span">行业专线</span>
              <el-checkbox-group v-model="xiaozhuan" @change="checkboxChange($event)">
                <el-checkbox label="全球普货小包" />
              </el-checkbox-group>
            </div>
          </div> -->
        </div>
      </div>
      <!-- 填写运费详情 -->
      <div class="freightDetails">
        <div class="header">
          <p class="tit">填写运费详情</p>
        </div>
        <div class="table">
          <div class="table-header">

            <el-table
:data="tableData" border 
              :cell-style="{ textAlign: 'center' }"
              v-if="flag"
              :header-cell-style="{ textAlign: 'center' }" 
            >
              <el-table-column prop="carrier" label="承运商" width="100px">
                <template #default="scope">
                  {{ scope.row.carrier }}
                </template>
              </el-table-column>
              <el-table-column prop="configuration" label="详细配置" width="220px" >
                <template #default="scope">
                  <div class="tab-div">
                    <span class="span">物流类型</span>
                    <div class="logistics">{{ scope.row.configuration.logisticsType }}</div>
                  </div>
                  <div class="tab-div">
                    <span class="span">服务类型</span>
                    <div class="saver">{{ scope.row.configuration.types }}</div>
                  </div>
                  <div class="tab-div">
                    <span class="span">发货地</span>
                    <el-select
                      v-model="scope.row.configuration.fahuo"
                      class="input"
                      placeholder="请选择"
                    >
                      <el-option
                        v-for="item in options"
                        :key="item.value"
                        :label="item.label"
                        :value="item.value"
                      />
                    </el-select>
                  </div>
                  <div class="tab-div">
                    <span class="span">发货地邮编</span>
                    <el-input class="input" v-model="scope.row.configuration.youbian" placeholder="请填写邮编" />
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="address" label="发往国际和地区"  width="180px">
                <span v-for="(item,index) in add" :key="index">
                  {{ item[1] }}
                </span>
                <span class="xiugai" @click="modify">修改</span>
              </el-table-column>
              <el-table-column prop="jifeiType" label="计费类型" width="120px" >
                <template #default="scope">
                  <el-select
                      v-model="scope.row.jifeiType"
                      class="input"
                      placeholder="请选择"
                      size="small"
                    >
                      <el-option
                        v-for="item in logisticsOptions"
                        :key="item.value"
                        :label="item.label"
                        :value="item.value"
                      />
                    </el-select>
                </template>
              </el-table-column>
              <el-table-column prop="charge" label="收费细则" width="250px">
                <template #default="scope">
                  <div class="tab-div">
                    <span class="freight-span">运费调整比例</span>
                    <el-input class="freight-input" v-model="scope.row.charge.freight" size="small" placeholder="请输入" />
                    <span class="freight-span">%</span>
                  </div>
                  <div class="tab-div-span">
                    <p class="freight-span">买家支付运费=平台运费X运费调整比例</p>
                    <p class="freight-span">例如:亚马逊物流运费是100USD,则向买家展示和收取的运费为100USD</p>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="deliveryTime" label="送达时间" style="flex: 1">
                <template #default="scope">
                  <div class="tab-div">
                    <el-input class="freight-time-input" v-model="scope.row.deliveryTime.startTime" size="small" placeholder="请输入" />
                    <span class="tab-span">-</span>
                    <el-input class="freight-time-input" v-model="scope.row.deliveryTime.endTime" size="small" placeholder="请输入" />
                  </div>
                  <div class="tab-div-span">
                    <p class="freight-span">工作天</p>
                  </div>
                </template>
              </el-table-column>
              <el-table-column label="操作" style="flex: 1 ">
                <template #default="scope">
                  <el-button 
                    size="small" 
                    link  
                    @click="removeListener(scope.$index)"
                  >删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <!-- 发往国际和地区修改 -->
      <!-- <el-dialog
        v-model="centerDialogVisible"
        title="选择国家"
        width="50%"
        align-center
      >
        <div class="eldialog">
          <p>按照地理去选择国家</p>
          <el-checkbox v-model="selectAll" @change="toggleAllCheckboxes">全选/全不选</el-checkbox>
          <div class="tabs">
            <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
              <el-tab-pane name="first">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>南美洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in nanmeizhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="second">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>欧洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in ouzhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="third">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>非洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in feizhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="fourth">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>北美洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in beimeizhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="fifth">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>大洋洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in dayangzhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="sixth">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>亚洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in yazhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
              <el-tab-pane name="seventh">
                <template #label>
                  <span class="custom-tabs-label">
                    <span>南极洲</span>
                  </span>
                </template>
                <div v-for="(group, index) in nanjizhou" :key="index">
                  <el-checkbox-group v-model="group.checkedItems">
                    <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item }}</el-checkbox>
                  </el-checkbox-group>
                </div>
              </el-tab-pane>
            </el-tabs>
          </div>
        </div>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="centerDialogVisible = false">取消</el-button>
            <el-button type="primary" @click="visibleConfiem">保存</el-button>
          </span>
        </template>
    </el-dialog> -->
    <el-button type="primary" @click="create">保存运费模板</el-button>
    <el-button @click="goBack">取消</el-button>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from "vue"
import { useRouter  } from "vue-router"
const router = useRouter()

import {templateCreate,getTemplate} from '@/api/amazon/index.ts'
import { ElNotification,ElMessage } from 'element-plus'
const radio1 = ref('中国大陆')
const radio = ref(1)
const radio2 = ref('普货解决方案（一件代发专区适用）')
const solutionContent = ref('');
const num = ref(120)
const customFlag = ref(false); //自定义解决方案
const logisticsRadio = ref(); //物流方式选择物品类型

const xuancai = ref(['']); //快递优选跨境直采
const xuanzhuan = ref(['']); //快递优选行业专线
const biaocai = ref(['']); //快递标签跨境直采
const biaozhuan = ref(['']); //快递标准行业专线
const jingcai = ref(['']); //快递经济跨境直采
const jingzhuan = ref(['']); //快递经济行业专线
const xiaocai = ref(['']); //小包跨境直采
const xiaozhuan = ref(['']); //小包行业专线


const isChecked = ref(); // 初始化为选中状态
const checkBoxRef = ref();
const result = ref()
const placeOfDeliveryCode=ref()
const title =ref()
const index=ref()
async function init() {

//回显
const Tid=router.currentRoute.value.query.Tid;
const res = await getTemplate({id:Tid})
if(res.solution==5){
  //走自定义路线
  result.value=res
  radio.value=result.value.supportLogisticsMode
  index.value=res.solution
  if(result.value.solution==1){
    radio2.value='普货解决方案（一件代发专区适用）'
  }else if(result.value.solution==2){
    radio2.value='带电解决方案（一件代发专区适用）'
  }else if(result.value.solution==3){
    radio2.value='美容个护解决方案'
  }else if(result.value.solution==4){
    radio2.value='眼镜解决方案'
  }else{
    radio2.value='自定义方案'
  }
  placeOfDeliveryCode.value=result.value.placeOfDeliveryCode
  title.value=result.value.title
}else{
  //普通路线
  result.value=res
  radio.value=result.value.supportLogisticsMode
  index.value=res.solution
  if(result.value.solution==1){
    radio2.value='普货解决方案（一件代发专区适用）'
  }else if(result.value.solution==2){
    radio2.value='带电解决方案（一件代发专区适用）'
  }else if(result.value.solution==3){
    radio2.value='美容个护解决方案'
  }else if(result.value.solution==4){
    radio2.value='眼镜解决方案'
  }else{
    radio2.value='自定义方案'
  }
  placeOfDeliveryCode.value=result.value.placeOfDeliveryCode
  title.value=result.value.title
}

//如果路由中的type是更新就更新按钮，并走更新接口，如果是copy就走新增接口

//清除router
router.removeRoute

}

// 初始化
onMounted(async () => {

if(router.currentRoute.value.query.type=='copy'){
  init()
}else{
  return
}
})

const back = () => {
  router.go(-1)
}

const goBack = () => {
  router.go(-1)
}

//创建模板
 const create = async () =>{
  if(!title.value){
    ElNotification.error({
      title: '错误',
      message: '模板名称不为空！'
    })
    return
  }else if(!placeOfDeliveryCode.value || placeOfDeliveryCode.value.toString().length!=6){
    ElNotification.error({
      title: '错误',
      message: '请输入正确的邮编！'
    })
    return
  }
  if(index.value==5){

  }else{
    const res=await templateCreate({
    title:title.value,
    placeOfDelivery:radio1.value,
    placeOfDeliveryCode:placeOfDeliveryCode.value,
    supportLogisticsMode:radio.value,
    solution:index.value
  })
  if(res){
    ElMessage({
    message: '添加成功',
    type: 'success',
    });

    // 延迟0.5秒后执行router.go(-1)
    setTimeout(() => {
      router.go(-1);
    }, 500);
  }
}
  
  
}

const solution = (e) => {
  if(e == "自定义方案"){
    customFlag.value = false;
  }else{
    customFlag.value = true;
  }
  solutionContent.value = e
  //获取index
  console.log('222',e)
  if(e=='普货解决方案（一件代发专区适用）'){
    index.value=1
  }else if(e=='带电解决方案（一件代发专区适用）'){
    index.value=2
  }else if(e=='美容个护解决方案'){
    index.value=3
  }else if(e=='眼镜解决方案'){
    index.value=4
  }else{
    index.value=5
  }
  console.log('dsfds',index.value)
}

const tableData = [{
  flag: true,
  carrier: 'FedEx IP', //承运商
  configuration:{ //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    youbian: '',
    fahuo: ''
  },
  charge:{ //收费细则
    freight: '',
  },
  deliveryTime:{ //送达时间
    startTime: '',
    endTime: '',
  },
  jifeiType: '亚马逊物流', //计费类型
},
// {
//   flag: false,
//   carrier: 'UPS Saver香港',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: 'FedEx IE香港',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: 'UPS Expedited香港',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: '标准3C&普货专线',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: '全球纯电专线',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: '邮政e邮宝',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// },{
//   flag: false,
//   carrier: '全球普货小包',
//   configuration:{ //详细配置
//     logisticsType: '亚马逊物流',
//     types: '仓到门 DPV',
//     youbian: '',
//     fahuo: ''
//   },
//   charge:{ //收费细则
//     freight: '',
//   },
//   deliveryTime:{ //送达时间
//     startTime: '',
//     endTime: '',
//   },
//   jifeiType: '亚马逊物流', //计费类型
// }
]



//物流方式物品类型选择
const logisticsChange = (e) => {
  if(e == 1){
    // console.log(tableData[0].flag = true)
   
    // console.log(tableData[0].flag)
    xuancai.value = ['FedEx IP']
    tableData[0].flag = true
    // xuanzhuan.value = ['全球3C&普货专线']
    // biaozhuan.value = ['标准3C&普货专线']
    // jingcai.value = ['邮政EMS']
    // jingzhuan.value = ['全球纯电专线']
    // xiaocai.value = ['邮政e邮宝']
    // xiaozhuan.value = ['全球普货小包']
  }else{
    xuancai.value = ['']
    tableData[0].flag = false
    // xuanzhuan.value = ['']
    // biaozhuan.value = ['']
    // jingcai.value = ['']
    // jingzhuan.value = ['']
    // xiaocai.value = ['']
    // xiaozhuan.value = ['']
    // xuancai.value = ['UPS Saver香港']
    // biaocai.value = ['FedEx IE香港','UPS Expedited香港']
  }
}

const checkboxChange = (e) => {
  // console.log(e)
}

//详细配置发货地
const options = [{
  value: 'Option1',
  label: '地区一',
},{
  value: 'Option2',
  label: '地区二',
},{
  value: 'Option3',
  label: '地区三',
}]

//计费类型
const logisticsOptions = [{
  value: 'Option1',
  label: '亚马逊物流'
}]

//发往国际和地区弹窗
const centerDialogVisible = ref(false)
const checked = ref(false)

const modify = () => {
  centerDialogVisible.value = true
}

import type { TabsPaneContext } from 'element-plus'

const activeName = ref('first')

const handleClick = (tab: TabsPaneContext, event: Event) => {
  console.log(tab, event)
}

//南美洲
const nanmeizhou = ref([{
  items: [
    '阿根廷', '多民族玻利维亚国', '博内尔、圣马丁圣尤斯特和萨巴',
    '巴西', '智利', '科科斯(基林)群岛', '哥伦比亚', '厄尔多尔',
    '福克兰(马尔维纳斯)群岛', '法属圭亚那', '圭亚那', '巴拉圭',
    '秘鲁', '苏里南', '乌拉圭', '委内瑞拉玻利瓦尔共和国'
  ],
  checkedItems: []
}]);


//欧洲
const ouzhou = ref([{
  items: [
    '英国', '德国', '法国', '俄罗斯', ' 奥兰群岛', '阿尔巴尼亚',
    '安道尔', '奥地利', '白俄罗斯', '比利时', '波斯尼亚和黑塞哥维那',
    '克罗地亚', '塞浦路斯', '捷克', '爱沙尼亚', '法罗群岛', '芬兰',
    '直布罗陀', '希腊', '格恩西岛', '罗马教廷', '匈牙利', '冰岛',
    '爱尔兰', '马恩岛', '意大利', '新泽西', '拉脱维亚', '列支敦士登',
    '立陶宛', '卢森堡', '马耳他', '摩纳哥', '黑山', '荷兰', '挪威',
    '波兰', '葡萄牙', '摩尔多瓦共和国', '北马其顿', '罗马尼亚',
    '圣马力诺', '塞尔维亚', '荷属圣马丁', '斯洛伐克', '斯洛文尼亚',
    '西班牙', '斯瓦尔巴特和扬马延岛', '瑞典', '瑞士', '乌克兰'
  ],
  checkedItems: []
}])

//非洲
const feizhou = ref([{
  items: [
    '阿尔及利亚', '安哥拉', '贝宁', '博茨瓦纳', '布基纳法索', '布隆迪',
    '佛得角', '喀麦隆', '中非共和国', '乍得', '科摩罗', '刚果',
    '科特迪瓦', '刚果民主共和国', '捷克', '吉布提', '埃及', '赤道几内亚',
    '厄立特里亚', '埃塞俄比亚', '加蓬', '冈比亚', '加纳', '几内亚',
    '几内亚比绍', '肯尼亚', '莱索托', '利比里亚', '利比亚', '马达加斯加',
    '马拉维', '马里', '毛里塔尼亚', '毛里求斯', '摩洛哥', '莫桑比克', '纳米比亚',
    '尼日尔', '尼日利亚', '卢旺达', '留尼汪', '圣赫勒拿', '圣多美和普林西比', 
    '塞内加尔', '塞舌尔', '塞拉利昂', '索马里', '南非', '南苏丹', '苏丹',  
    '斯威士兰', '多哥', '突尼斯', '乌干达', '唐桑尼亚联合共和国', '西撒哈拉',
    '赞比亚', '津巴布韦'
  ],
  checkedItems: []
}])

//北美洲
const beimeizhou = ref([{
  items: [
    '美国', '加拿大', '墨西哥', '美属萨摩亚', '安圭拉', '安提瓜和巴布达',
    '阿鲁巴', '巴哈马', '巴巴多斯', '伯利兹', '百慕大', '英属维尔京群岛',
    '开曼群岛', '哥斯达黎加', '古巴', '库拉索', '多米尼加', '多米尼加共和国',
    '萨尔瓦多', '格陵兰', '格林纳达', '瓜德罗普岛', '危地马拉', '海地',
    '洪都拉斯', '牙买加', '马提尼克', '蒙特塞拉特', '尼加拉瓜', '巴拿马',
    '波多黎各', '圣巴泰勒米', '圣基茨和尼维斯', '圣卢西亚', '法属圣马丁', 
    '圣文森特和格林纳丁斯', '特立尼达和多巴哥', '特克斯和凯科斯群岛',
    '美国本土外小岛屿', ' 美属维尔京群岛'
  ],
  checkedItems: []
}])

//大洋洲
const dayangzhou = ref([{
  items: [
    '澳大利亚', '圣诞岛', '库克群岛', '斐济', '法属波利尼西亚',
    '法属南半球领地', '关岛', '赫德岛和麦克唐纳群岛', '基里巴斯',
    '马绍尔群岛', '马约特', '密克罗尼西亚联邦 (联邦)', '瑙鲁',
    '新喀里多尼亚', '新西兰', '纽埃', '诺福克岛', '北马里亚纳群岛',
    '帕劳', '巴布亚新几内亚', '皮特凯恩', '萨摩亚', '所罗门群岛',
    '托克劳', '汤加', '图瓦卢', '瓦努阿图', '瓦利斯群岛和富图纳群岛'
  ],
  checkedItems: []
}])


//亚洲
const yazhou = ref([{
  items: [
    '印度', '韩国', '阿富汗', '亚美尼亚', '阿塞拜疆', '巴林', '孟加拉国',
    '不丹', '英属印度洋领地', '文莱达鲁萨兰国', '柬埔寨', '中国大陆',
    '朝鲜民主主义人民共和国', '格鲁吉亚', '中国香港', '印度尼西亚', 
    '伊朗 (伊斯兰共和国)', '伊拉克', '以色列', '日本', '约旦', '哈萨克斯坦', 
    '科威特', '吉尔吉斯斯坦', '老挝人民民主共和国', '黎巴嫩', '中国澳门',
    '马来西亚', '马尔代夫', '蒙古', '缅甸', '尼泊尔', '阿曼', '巴基斯坦', 
    '菲律宾', '卡塔尔', '沙特阿拉伯', '新加坡', '斯里兰卡', '巴勒斯坦国',
    '阿拉伯叙利亚共和国', '中国台湾', '塔吉克斯坦', '泰国', '东帝汶', '土耳其',
    '土库曼斯坦', '阿拉伯联合酋长国', '乌兹别克斯坦', '越南', '也门' 
  ],
  checkedItems: []
}])

//南极洲
const nanjizhou = ref([{
  items: [
    '南极洲', '布维岛' 
  ],
  checkedItems: []
}])

const selectAll = ref(false);

const toggleAllCheckboxes = () => {
  if (selectAll.value) {
    nanmeizhou.value[0].checkedItems = nanmeizhou.value[0].items.slice(); 
    ouzhou.value[0].checkedItems = ouzhou.value[0].items.slice()
    feizhou.value[0].checkedItems = feizhou.value[0].items.slice()
    beimeizhou.value[0].checkedItems = beimeizhou.value[0].items.slice()
    dayangzhou.value[0].checkedItems = dayangzhou.value[0].items.slice()
    yazhou.value[0].checkedItems = yazhou.value[0].items.slice()
    nanjizhou.value[0].checkedItems = nanjizhou.value[0].items.slice()
  } else {
    nanmeizhou.value[0].checkedItems = []; // Deselect all items
    ouzhou.value[0].checkedItems = []
    feizhou.value[0].checkedItems = []
    beimeizhou.value[0].checkedItems = []
    dayangzhou.value[0].checkedItems = []
    yazhou.value[0].checkedItems = []
    nanjizhou.value[0].checkedItems = []
  }
}

const add = ref([])
// //保存
const visibleConfiem = () => {
  console.log(nanmeizhou.value[0].checkedItems)
  console.log(ouzhou.value[0].checkedItems)
  console.log(feizhou.value[0].checkedItems)
  console.log(beimeizhou.value[0].checkedItems)
  console.log(dayangzhou.value[0].checkedItems)
  console.log(yazhou.value[0].checkedItems)
  console.log(nanjizhou.value[0].checkedItems)

  let array = [];
  array.push(nanmeizhou.value[0].checkedItems); // 添加元素4到数组末尾
  array.push(ouzhou.value[0].checkedItems); // 添加元素4到数组末尾
  array.push(feizhou.value[0].checkedItems)
  array.push(beimeizhou.value[0].checkedItems)
  array.push(dayangzhou.value[0].checkedItems)
  array.push(yazhou.value[0].checkedItems)
  array.push(nanjizhou.value[0].checkedItems)
  console.log(array[0]+array[1]+array[2]+array[3]+array[4]+array[5]+array[6]);

  add.value = [array[0]+array[1]+array[2]+array[3]+array[4]+array[5]+array[6]]
}

</script>

<style scoped >
.inventory{
  padding: 20px 150px;
}

.fanhui{
  margin-bottom: 20px;
  font-size: 13px;
  color: #666;
  cursor: pointer;
}

.templateTitle{
  margin-bottom: 20px;
  font-size: 20px;
  color: #333;
}

.step{
  padding: 20px;
  background: #fff;
  border-radius: 8px;
}

.step ::v-deep .el-step__main{
  margin-top: 10px;
}

.step ::v-deep .el-step__head.is-success{
  color: #1047f5;
  border-color: #1047f5;
}

.step ::v-deep .el-step__description.is-success{
  color: black;
}

.inventory-content{
  padding: 30px;
  margin-top: 20px;
  background: #fff;
  border-radius: 8px;
}

.inventory-content-tit{
  font-size: 17px;
  color: #333;
}

.basic-info{
  padding: 0 50px;
  margin-top: 20px;
}

.basic-info-div{
  display: flex;
  margin-top: 20px;
  font-size: 13px;
  align-items: center;
}

.basic-info-div .firstdiv,.firstdiv1{
  position: relative;
  width: 120px;
}


.basic-info-div .firstdiv::before{
  color: red;
  content: '*';
}

.basic-info-div .lastdiv{
  flex: 1;
}

.basic-info-div div span.txt{
  font-size: 10px!important;
  color: #999;
}

.basic-info-div div p.txt{
  font-size: 10px!important;
  color: #999;
}

.basic-info-div .input{
  width: 200px;
}

.basic-info-div ::v-deep .is-active .el-radio-button__inner{
  color: #1047f5;
  text-align: center;
  background: #e9eeff;
}

.basic-info-foter{
  padding: 20px 30px;
  border-top: 1px solid #dcdcdc;
}

.basic-info-foter p{
  margin: 0;
  margin-top: 10px;
  font-size: 10px;
  color: #999;
}

.logistics .header p.tit,
.freightDetails .header p.tit{
  font-size: 17px!important;
  color: #333;
}

.logistics .header p{
  font-size: 10px!important;
  color: #999;
}

.logistics-content{
  padding: 30px 20px;
}

.logistics-content .span{
  display: inline-block;
  width: 80px;
  font-size: 12px;
  color: #999;
}

.logistics-content .logistics-radio{
  margin-left: 10px;
}

.logistics-content .logistics-radio ::v-deep .el-radio{
  height: 25px;
  font-size: 10px;
  text-align: center;
  border-radius: 15px;
}

.logistics-content .logistics-radio ::v-deep .el-radio:first-child{ 
  margin-right: 10px;
}

.logistics-content .logistics-radio ::v-deep  .is-checked{
  color: #fff;
  background: #1047f5;
}

.logistics-content .logistics-radio ::v-deep  .is-checked .el-radio__label{
  color: #fff;
}

.logistics-content .logistics-radio ::v-deep .el-radio .el-radio__label{
  font-size: 10px;
}

.logistics-content .logistics-radio ::v-deep .el-radio .el-radio__input{
  display: none;
}

.logistics-content .tit{
  margin: 10px 0;
  font-size: 12px;
}

.checkDiv{
  display: flex;
  align-items: center;
}

.freightDetails .table{
  width: 100%;
}

.tab-div{
  display: flex;
  align-items: center;
  margin-top: 15px;
}

.tab-div:first-child{
  margin-top: 0;
}

.tab-div .span{
  width: 70px;
  margin-right: 10px;
  font-size: 12px;
}

.tab-div .input{
  width: 100px;
}

.tab-div .saver{
  width: 100px;
  height: 30px;
  font-size: 12px;
  line-height: 30px;
  border: 1px solid #d1d1d1;
  border-radius: 15px;
}

.tab-div .logistics{
  font-size: 12px;
}

.freight-span{
  font-size: 12px;
  color: #999;
}

.freight-input{
  width: 80px;
  margin: 0 10px;
}

.freight-time-input{
  width: 90px;
}

.tab-span{
  margin: 0 10px;
}

.tab-div-span{
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
  text-align: left;
}

.tab-div-span p{
  margin: 0;
}

.xiugai{
  font-size: 12px;
  color: #1047f5;
  cursor: pointer;
}

::v-deep .el-dialog .el-dialog__body{
  padding: 0 20px!important;
}

.eldialog p{
  margin: 0;
}

.tabs ::v-deep .el-tabs .el-tabs__content .el-tab-pane .el-checkbox-group .el-checkbox{
  width: 160px;
}
</style>
