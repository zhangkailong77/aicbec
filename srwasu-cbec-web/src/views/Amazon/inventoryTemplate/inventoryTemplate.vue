<template>
  <div class="inventory">
    <div class="fanhui" @click="back">{{ '<' }} 返回运费模板列表</div>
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
                <el-input class="input" v-model="templateName" placeholder="请填写模板名称" />
              </div>
            </div>
            <div class="basic-info-div">
              <div class="firstdiv">选择发货地：</div>
              <div class="lastdiv">
                <el-radio-group v-model="delivery">
                  <el-radio-button :label="delivery" />
                </el-radio-group>
              </div>
            </div>
            <div class="basic-info-div">
              <div class="firstdiv">发货地邮编：</div>
              <div class="lastdiv">
                <el-input class="input" v-model="postal" placeholder="请填写发货地邮编" />
              </div>
            </div>
            <div class="basic-info-div">
              <div class="firstdiv">支持物流方式：</div>
              <div class="lastdiv">
                <el-radio-group v-model="logisticsType">
                  <el-radio :label="1">快递</el-radio>
                  <el-radio :label="2">空运快箱</el-radio>
                  <el-radio :label="3">海运快箱</el-radio>
                </el-radio-group>
              </div>
            </div>
            <div class="basic-info-div">
              <div class="firstdiv">解决方案：</div>
              <div class="lastdiv">
                <el-radio-group v-model="solution" @change="solutionChange($event)">
                  <el-radio-button label="1">普货解决方案（一件代发专区适用）</el-radio-button>
                  <el-radio-button label="2">带电解决方案（一件代发专区适用）</el-radio-button>
                  <el-radio-button label="3">美容个护解决方案</el-radio-button>
                  <el-radio-button label="4">眼镜解决方案</el-radio-button>
                  <el-radio-button label="5">自定义方案</el-radio-button>
                </el-radio-group>
              </div>
            </div>
            <div class="basic-info-div">
              <div class="firstdiv1"></div>
              <div class="lastdiv">
                <div class="div">
                  <div v-if="solution == '1'">
                    <span class="txt">适配行业/商品：服装、流行配饰、鞋帽、箱包、礼品工艺品、运动户外用品、包装&印刷、宠物用品等行业中的普货商品。
                      解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。
                      特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</span>
                  </div>
                  <div v-if="solution == '2'">
                    <span class="txt">适配行业/商品：手表、蓝牙耳机、智能穿戴设备、美容仪器、家用小电器等 电池和功率要求：仅支持内置电池和配套电池，功率≤100Wh。（大功率不适用）
                      解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。
                      特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</span>
                  </div>
                  <div v-if="solution == '3'">
                    <span class="txt">适配行业/商品：口红、眼影、玻尿酸、沐浴露，洗发水、肥皂、墨水、笔类、香薰蜡烛等。 本套解决方案不适合含酒精类产品。</span>
                  </div>
                  <div v-if="solution == '4'">
                    <span class="txt">适配行业/商品：眼镜</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="basic-info-div" v-if="solution != '5'">
              <div class="firstdiv">运费调整比例：</div>
              <div class="lastdiv">
                <el-input-number v-model="num" :min="1" :max="120" controls-position="right" />
              </div>
            </div>
            <div class="basic-info-div" v-if="solution != '5'">
              <div class="firstdiv1"></div>
              <div class="lastdiv">
                <p class="txt">买家支付运费 = 平台运费 * 运费调整比例</p>
                <p class="txt">例如：亚马逊物流运费是 100 USD，则向买家展示和收取运费为 119 USD</p>
              </div>
            </div>
          </div>
          <div class="basic-info-foter" v-if="solution != '5'">
            <p class="tit">说明</p>
            <p>1: 关于目的国国家系统已自动将对应运力线可承运的国家默认选中，如需更改可配置完成之后进入编辑页面进行修改。</p>
            <p>2: 关于发货地仓库系统根据发货地邮编对仓到门的运力线进行了智能选择，如需更改可配置完成之后进入编辑页面进行修改。</p>
          </div>
          <div class="logistics" v-if="solution == '5'">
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
                  <el-checkbox v-model="fedEx" label="FedEx IP" size="large" @change="fedexChange" />
                  <el-checkbox v-model="upsSaver" label="UPS Saver" size="large" disabled />
                  <el-checkbox v-model="upsSaver1" label="UPS Saver香港" size="large" @change="upsSaver1Change" />
                  <el-checkbox v-model="hkdhl" label="HKDHL" size="large" disabled />
                </div>
                <div class="checkDiv">
                  <span class="span">行业专线</span>
                  <el-checkbox v-model="general3c" label="全球3C&普货专线" size="large" @change="general3cChange" />
                  <el-checkbox v-model="general" label="全球普货专线" size="large" disabled />
                  <el-checkbox v-model="cosmetics" label="全球化妆品专线" size="large" disabled />
                  <el-checkbox v-model="hkdhl1" label="HKDHL" size="large" disabled />
                </div>
                <div class="tit">快递-标准</div>
                <div class="checkDiv">
                  <span class="span">跨境直采</span>
                  <el-checkbox v-model="fedexIe" label="FedEx IE香港" size="large" @change="fedexIeChange" />
                  <el-checkbox
v-model="upsExpedited" label="UPS Expedited香港" size="large"
                    @change="upsExpeditedChange" />
                  <el-checkbox v-model="aramex" label="ARAMEX" size="large" disabled />
                  <el-checkbox v-model="dpex" label="DPEX" size="large" disabled />
                  <el-checkbox v-model="dpexHongKong" label="DPEX香港" size="large" disabled />
                </div>
                <div class="checkDiv">
                  <span class="span">行业专线</span>
                  <el-checkbox v-model="dedicated" label="中美无忧专线" size="large" disabled />
                  <el-checkbox v-model="standard" label="标准3C&普货专线" size="large" @change="standardChange" />
                  <el-checkbox v-model="europeCargo" label="欧美普货专线" size="large" disabled />
                  <el-checkbox v-model="heavyGoods" label="全球重货专线" size="large" disabled />
                  <el-checkbox v-model="northAmerica" label="北美特殊品专线" size="large" disabled />
                  <el-checkbox v-model="wigHotline" label="假发专线" size="large" disabled />
                </div>
                <div class="tit">快递-经济</div>
                <div class="checkDiv">
                  <span class="span">跨境直采</span>
                  <el-checkbox v-model="postalEMS" label="邮政EMS" size="large" @change="postalEMSChange" />
                </div>
                <div class="checkDiv">
                  <span class="span">行业专线</span>
                  <el-checkbox v-model="pureElectricity" label="全球纯电专线" size="large" @change="pureElectricityChange" />
                </div>
                <div class="tit">小包</div>
                <div class="checkDiv">
                  <span class="span">跨境直采</span>
                  <el-checkbox v-model="postalEUB" label="邮政e邮宝" size="large" @change="postalEUBChange" />
                </div>
                <div class="checkDiv">
                  <span class="span">行业专线</span>
                  <el-checkbox v-model="globalGeneral" label="全球普货小包" size="large" @change="globalGeneralChange" />
                </div>
              </div>
            </div>
            <div class="freightDetails">
              <div class="header">
                <p class="tit">填写运费详情</p>
              </div>
              <div class="table">
                <div class="table-header">
                  <div>承运商</div>
                  <div>详细配置</div>
                  <div>发往国际和地区</div>
                  <div>计费类型</div>
                  <div>收费细则</div>
                  <div>送达时间</div>
                  <div>操作</div>
                </div>
                <div class="table-foter">
                  <div class="tab-foter" v-for="(item, index) in tabData" :key="index">
                    <div class="div-box" v-if="item.flag">
                      <!-- 承运商 -->
                      <div class="div">
                        <span v-if="item.carrier == '自由物流'">{{ item.carrier }}{{ index - 9 }}</span>
                        <span v-else>{{ item.carrier }}</span>
                      </div>
                      <!-- 详细配置 -->
                      <div class="div">
                        <div class="line-div">
                          <span class="span">物流类型</span>
                          {{ item.configuration.logisticsType }}
                        </div>
                        <div class="line-div">
                          <span class="span">服务类型</span>
                          <span class="serviceType">{{ item.configuration.types }}</span>
                        </div>
                        <div class="line-div">
                          <span class="span">发货地</span>
                          <el-select
v-model="item.configuration.deliveryVal" class="m-2" placeholder="请选择"
                            style="width: 120px">
                            <el-option
v-for="item in options" :key="item.value" :label="item.label"
                              :value="item.value" />
                          </el-select>
                        </div>
                        <div class="line-div">
                          <span class="span">发货地邮编</span>
                          <el-input class="input" v-model="item.configuration.youbian" placeholder="请填写邮编" />
                        </div>
                      </div>
                      <!-- 发往国际和地区 -->
                      <div class="div">
                        <div class="div-area">
                          <pre>{{ item.area }}</pre>
                        </div>
                        <div class="tabcolor" @click="xiugai(index)">修改</div>
                      </div>
                      <!-- 计费类型 -->
                      <div class="div">
                        <el-select v-model="item.jifeiType" class="m-2" placeholder="请选择" style="width: 120px">
                          <el-option
v-for="item in logisticsOptions" :key="item.value" :label="item.label"
                            :value="item.value" />
                        </el-select>
                      </div>
                      <!-- 收费细则 -->
                      <div class="div">
                        <div>
                          <span class="span">运费调整比例</span>
                          <el-input-number class="input" v-model="item.freight" />%
                        </div>
                        <div class="div-span">
                          <span class="span1">买家支付运费=平台运费X运费调整比例</span>
                          <span class="span1">例如:亚马逊物流运费是100USD,则向买家展示和收取的运费为100USD</span>
                        </div>
                      </div>
                      <!-- 送达时间 -->
                      <div class="div deliveryTime">
                        <div class="divs">
                          <div>
                            <el-input class="input" v-model="item.deliveryTimeMin" />
                            <span>－</span>
                            <el-input class="input" v-model="item.deliveryTimeMax" />
                          </div>
                          <div class="data">工作天</div>
                        </div>

                      </div>
                      <!-- 操作 -->
                      <div class="div tabcolor" v-if="item.carrier == '自由物流'" @click="dellogistics(index)">删除</div>
                      <div class="div" v-else></div>
                    </div>
                  </div>
                </div>
              </div>
              <div class="xinzenglogistics" @click="addlogistics">
                <div>+ 新增自由物流</div>
              </div>
            </div>
          </div>
        </div>
        <!-- 发往国际和地区修改 -->
        <el-dialog v-model="centerDialogVisible" title="选择国家" width="50%" align-center>
          <div class="eldialog">
            <p>按照地理去选择国家</p>
            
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
                      <el-checkbox :label="item" v-for="(item, itemIndex) in group.items" :key="itemIndex">{{ item
                        }}</el-checkbox>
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
        </el-dialog>
        <div class="inventory-foter">
          <div @click="submitEdit" v-if="btnFlag">提交编辑</div>
          <div @click="saveTemplate" v-else>保存运费模板</div>
          <div @click="back">取消</div>
        </div>
    </div>
</template>

<script lang="ts" setup>
import { ref, onMounted, computed } from "vue"
import { useRoute, useRouter } from "vue-router"
import { ElMessage, ElNotification } from 'element-plus'
import type { TabsPaneContext } from 'element-plus'
import {
  getTemplate, //获得运费模板
  templateCreate, //创建运费模板
  templateUpdate, //更新运费模板
  getSellerId
} from '@/api/amazon/index'
const route = useRoute()
const router = useRouter()
const templateName = ref(); //模板名称
const delivery = ref() //发货地
const postal = ref(); //发货地邮编
const logisticsType = ref() //物流方式
const solution = ref(); //解决方案
const solutionContent = ref('');
const num = ref(1)
const customFlag = ref(false); //自定义解决方案
const logisticsRadio = ref(''); //物流方式选择物品类型
const btnFlag = ref(false)

//快递优选-跨境直采
const fedEx = ref(false) // fedEx
const upsSaver = ref(false) // UPS Saver
const upsSaver1 = ref(false) // UPS Saver香港
const hkdhl = ref(false) // HKDHL

//快递优选-行业专线
const general3c = ref(false); //全球3C&普货专线
const general = ref(false); //全球普货专线
const cosmetics = ref(false); //全球化妆品专线
const hkdhl1 = ref(false); //HKDHL
//快递标准-跨境直采
const fedexIe = ref(false); //FedEx IE香港
const upsExpedited = ref(false); //UPS Expedited香港
const aramex = ref(false); //ARAMEX
const dpex = ref(false); //DPEX
const dpexHongKong = ref(false); //DPEX香港
//快递标准-行业专线
const dedicated = ref(false); //中美无忧专线
const standard = ref(false); //标准3C&普货专线
const europeCargo = ref(false); //欧美普货专线
const heavyGoods = ref(false); //全球重货
const northAmerica = ref(false); //北美特殊品专线
const wigHotline = ref(false); //假发专线
//快递经济-跨境直采
const postalEMS = ref(false); //邮政EMS
//快递经济-行业专线
const pureElectricity = ref(false); //全球纯电专线
//小包-跨境直采
const postalEUB = ref(false); //邮政e邮宝
//小包-行业专线
const globalGeneral = ref(false); //全球普货小包
const tabDataIdx = ref()
const tabDataFlag = ref(false)

const tabData = ref([{
  carrier: 'FedEx IP',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false,
}, {
  carrier: 'UPS Saver香港',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '全球3C&普货专线',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: 'FedEx IE香港',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: 'UPS Expedited香港',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '标准3C&普货专线',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '邮政EMS',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '全球纯电专线',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '邮政e邮宝',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}, {
  carrier: '全球普货小包',
  configuration: { //详细配置
    logisticsType: '亚马逊物流',
    types: '仓到门 DPV',
    deliveryVal: '',
    youbian: '',
    fahuo: ''
  },
  area: '',
  jifeiType: '亚马逊物流', //计费类型
  freight: '0',
  deliveryTimeMin: '4',
  deliveryTimeMax: '7',
  flag: false
}])

//详细配置发货地
const options = [
  { value: '地区一', label: '地区一' },
  { value: '地区二', label: '地区二' },
  { value: '地区三', label: '地区三' }
]

//计费类型
const logisticsOptions = [
  { value: 'Option1', label: '亚马逊物流' }
]

async function getInit(id) {
  const result = await getTemplate({ id })
  templateName.value = result.title;
  postal.value = result.placeOfDeliveryCode
  delivery.value = result.placeOfDelivery
  logisticsType.value = result.supportLogisticsMode
  solution.value = result.solution
  logisticsRadio.value = result.light ===2 ? '2' : '1';
  console.log("result.light",result.light)
  console.log("logisticsRadio",logisticsRadio.value)
  if(result?.rate){
    num.value = result.rate
  }
  
  console.log(222, result)
  if (result.freightTemplateCarrierList) {
    result.freightTemplateCarrierList.forEach((item, idx) => {
      item.detailConfig = JSON.parse(item.detailConfig);
      console.log(222, item)
      if (item.carrier == 'FedEx IP') {
        tabData.value[0] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }

      if (item.carrier == 'UPS Saver香港') {
        tabData.value[1] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }

      if (item.carrier == '全球3C&普货专线') {
        tabData.value[2] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }

      if (item.carrier == 'FedEx IE香港') {
        tabData.value[3] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == 'UPS Expedited香港') {
        tabData.value[4] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == '标准3C&普货专线') {
        tabData.value[5] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == '邮政EMS') {
        tabData.value[6] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == '全球纯电专线') {
        tabData.value[7] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == '邮政e邮宝') {
        tabData.value[8] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }
      if (item.carrier == '全球普货小包') {
        tabData.value[9] = {
          carrier: item.carrier,
          configuration: {
            logisticsType: item.chargeType ? '亚马逊物流' : '',
            types: item.detailConfig.fuwuType,
            deliveryVal: item.detailConfig.fahuo,
            youbian: item.detailConfig.fahuoEmail
          },
          area: item.country.replace(/,/g, '\n'),
          jifeiType: item.chargeType ? '亚马逊物流' : '',
          freight: item.chargingRulesProportion,
          deliveryTimeMin: item.deliveryTimeMin,
          deliveryTimeMax: item.deliveryTimeMax,
          flag: true,
        }
      }

    });
  }

  console.log('333', result)
  if (result.freightTemplateCarrierList) {
    result.freightTemplateCarrierList.forEach(item => {
      if (item.carrier == 'FedEx IP') {
        fedEx.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == 'UPS Saver香港') {
        upsSaver1.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '全球3C&普货专线') {
        general3c.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == 'FedEx IE香港') {
        fedexIe.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == 'UPS Expedited香港') {
        upsExpedited.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '标准3C&普货专线') {
        standard.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '邮政EMS') {
        postalEMS.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '全球纯电专线') {
        pureElectricity.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '邮政e邮宝') {
        postalEUB.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
      if (item.carrier == '全球普货小包') {
        globalGeneral.value = true
        tabData.value.forEach(itm => {
          if (item == itm.carrier) {
            itm.flag = true
          }
        })
      }
    })
  }
}

onMounted(() => {
  if (route.query.id) {
    getInit(route.query.id)
    btnFlag.value = true
  }

  if (route.query.area) {
    delivery.value = route.query.area
    btnFlag.value = false
  }

  if (route.query.id && route.query.type) {
    getInit(route.query.id)
    btnFlag.value = false
  }
})

const fedexChange = (e) => { tabData.value[0].flag = e ? true : false }
const upsSaver1Change = (e) => { tabData.value[1].flag = e ? true : false }
const general3cChange = (e) => { tabData.value[2].flag = e ? true : false }
const fedexIeChange = (e) => { tabData.value[3].flag = e ? true : false }
const upsExpeditedChange = (e) => { tabData.value[4].flag = e ? true : false }
const standardChange = (e) => { tabData.value[5].flag = e ? true : false }
const postalEMSChange = (e) => { tabData.value[6].flag = e ? true : false }
const pureElectricityChange = (e) => { tabData.value[7].flag = e ? true : false }
const postalEUBChange = (e) => { tabData.value[8].flag = e ? true : false }
const globalGeneralChange = (e) => { tabData.value[9].flag = e ? true : false }

//提交编辑
const submitEdit = async () => {
  if (!templateName.value) {
    ElMessage.error({ message: '运费模板名称不能为空' })
    return
  } else if (!postal.value) {
    ElMessage.error({ message: '发货地邮编不可为空' })
    return
  } else if (!/^[1-9]\d{5}$/.test(postal.value)) {
    ElMessage.error({ message: '请填写正确的6位数邮编' })
    return
  } else if (!logisticsType.value) {
    ElMessage.error({ message: '请选择支持的物流方式' })
    return
  } else if (!solution.value) {
    ElMessage.error({ message: '请选择解决方案' })
    return
  }

  if (solution.value == "5") {
    if (
      fedEx.value || upsSaver1.value || general3c.value ||
      fedexIe.value || upsExpedited.value || standard.value ||
      postalEMS.value || pureElectricity.value || postalEUB.value ||
      globalGeneral.value
    ) {
      tabData.value.forEach(item => {
        if (item.flag) {
          if (!item.configuration.deliveryVal) {
            ElMessage.error({ message: '请选择发货地' })
            tabDataFlag.value = false
            return
          } else if (!item.configuration.youbian) {
            ElMessage.error({ message: '请填写发货地邮编' })
            tabDataFlag.value = false
            return
          } else if (!/^[1-9]\d{5}$/.test(item.configuration.youbian)) {
            ElMessage.error({ message: '请填写正确的6位数邮编' })
            tabDataFlag.value = false
            return
          } else if (!item.area) {
            ElMessage.error({ message: '发往国家和地区不可为空' })
            tabDataFlag.value = false
            return
          } else {
            tabDataFlag.value = true
          }
        }
      })
    }
  } else {
    tabDataFlag.value = true
  }

  let array = [];
  tabData.value.forEach((item, index) => {
    if (item.flag) {
      array.push({
        freightTemplateId: route.query.id,
        carrier: item.carrier, //承运商
        type: item.configuration.types ? 1 : 0, //服务类型
        detailConfig: {
          wuliuType: item.configuration.logisticsType,
          fuwuType: item.configuration.types,
          fahuo: item.configuration.deliveryVal,
          fahuoEmail: item.configuration.youbian
        },
        country: item.area.split('\n').join(','),
        chargeType: item.jifeiType ? 1 : 0,
        chargingRulesProportion: item.freight,
        deliveryTimeMin: item.deliveryTimeMin,
        deliveryTimeMax: item.deliveryTimeMax,
      })
    }
  })

  array.forEach(item => {
    item.detailConfig = JSON.stringify(item.detailConfig);
  });

  let optimizationDirectMining = []; //优选跨境直采
  let optimizationDedicatedLine = []; //优选行业专线
  let standardDirectMining = []; //标准跨境直采
  let standardDedicatedLine = []; //标准行业专线
  let economicsDirectMining = []; //经济跨境直采
  let economicsDedicatedLine = []; //经济行业专线
  let smallBagDirectMining = []; //小包跨境直采
  let smallBagDedicatedLine = []; //小包行业专线
  //优选跨境直采
  if (fedEx.value) {
    let label = 'FedEx IP'
    optimizationDirectMining.push(label)
  }
  if (upsSaver1.value) {
    let label = 'UPS Saver香港'
    optimizationDirectMining.push(label)
  }
  //优选行业专线
  if (general3c.value) {
    let label = "全球3C&普货专线"
    optimizationDedicatedLine.push(label)
  }
  //标准跨境直采
  if (fedexIe.value) {
    let label = "FedEx IE香港"
    standardDirectMining.push(label)
  }
  if (upsExpedited.value) {
    let label = "UPS Expedited香港"
    standardDirectMining.push(label)
  }
  //标准行业专线
  if (standard.value) {
    let label = "标准3C&普货专线"
    standardDedicatedLine.push(label)
  }
  //经济跨境直采
  if (postalEMS.value) {
    let label = "邮政EMS"
    economicsDirectMining.push(label)
  }
  //经济行业专线 
  if (pureElectricity.value) {
    let label = "全球纯电专线";
    economicsDedicatedLine.push(label)
  }
  //小包跨境直采 
  if (postalEUB.value) {
    let label = "邮政e邮宝";
    smallBagDirectMining.push(label)
  }
  //小包行业专线
  if (globalGeneral.value) {
    let label = "全球普货小包"
    smallBagDedicatedLine.push(label)
  }

  if (tabDataFlag.value) {
    const result = await templateUpdate({
      id: route.query.id,
      title: templateName.value, //模板名称
      placeOfDelivery: delivery.value, //发货地
      placeOfDeliveryCode: postal.value, //发货邮编
      supportLogisticsMode: logisticsType.value, //支持物流方式
      solution: solution.value, //解决方案
      optimizationDirectMining: solution.value == '5' ? optimizationDirectMining.join(',') : '', //优选跨境直采
      optimizationDedicatedLine: solution.value == '5' ? optimizationDedicatedLine.join(',') : '', //优选行业专线
      standardDirectMining: solution.value == '5' ? standardDirectMining.join(',') : '', //标准跨境直采
      standardDedicatedLine: solution.value == '5' ? standardDedicatedLine.join(',') : '', //标准行业专线
      economicsDirectMining: solution.value == '5' ? economicsDirectMining.join(',') : '', //经济跨境直采
      economicsDedicatedLine: solution.value == '5' ? economicsDedicatedLine.join(',') : '', //经济行业专线
      smallBagDirectMining: solution.value == '5' ? smallBagDirectMining.join(',') : '', //小包跨境直采
      smallBagDedicatedLine: solution.value == '5' ? smallBagDedicatedLine.join(',') : '', //小包行业专线
      freightTemplateCarrierList: array,
      light: logisticsRadio.value,
      rate:num.value
    })
    if (result) {
      ElNotification.success({ title: '修改成功' })
      router.go(-1)
    }
  }
}

//保存运费模板
const saveTemplate = async () => {
  if (!templateName.value) {
    ElMessage.error({ message: '运费模板名称不能为空' })
    return
  } else if (!postal.value) {
    ElMessage.error({ message: '发货地邮编不可为空' })
    return
  } else if (!/^[1-9]\d{5}$/.test(postal.value)) {
    ElMessage.error({ message: '请填写正确的6位数邮编' })
    return
  } else if (!logisticsType.value) {
    ElMessage.error({ message: '请选择支持的物流方式' })
    return
  } else if (!solution.value) {
    ElMessage.error({ message: '请选择解决方案' })
    return
  }else if (!num.value) {
    ElMessage.error({ message: '请输入运费调整比例' })
    return
  }

  if (solution.value == "5") {
    if (
      fedEx.value || upsSaver1.value || general3c.value ||
      fedexIe.value || upsExpedited.value || standard.value ||
      postalEMS.value || pureElectricity.value || postalEUB.value ||
      globalGeneral.value
    ) {
      tabData.value.forEach(item => {
        if (item.flag) {
          if (!item.configuration.deliveryVal) {
            ElMessage.error({ message: '请选择发货地' })
            tabDataFlag.value = false
            return
          } else if (!item.configuration.youbian) {
            ElMessage.error({ message: '请填写发货地邮编' })
            tabDataFlag.value = false
            return
          } else if (!/^[1-9]\d{5}$/.test(item.configuration.youbian)) {
            ElMessage.error({ message: '请填写正确的6位数邮编' })
            tabDataFlag.value = false
            return
          } else if (!item.area) {
            ElMessage.error({ message: '发往国家和地区不可为空' })
            tabDataFlag.value = false
            return
          } else {
            tabDataFlag.value = true
          }
        }
      })
    }
  } else {
    tabDataFlag.value = true
  }

  let array = [];
  tabData.value.forEach((item, index) => {
    if (item.flag) {
      array.push({
        carrier: item.carrier, //承运商
        type: item.configuration.types ? 1 : 0, //服务类型
        detailConfig: {
          wuliuType: item.configuration.logisticsType,
          fuwuType: item.configuration.types,
          fahuo: item.configuration.deliveryVal,
          fahuoEmail: item.configuration.youbian
        },
        country: item.area.split('\n').join(','),
        chargeType: item.jifeiType ? 1 : 0,
        chargingRulesProportion: item.freight,
        deliveryTimeMin: item.deliveryTimeMin,
        deliveryTimeMax: item.deliveryTimeMax,
      })
    }
  })

  array.forEach(item => {
    item.detailConfig = JSON.stringify(item.detailConfig);
  });

  let optimizationDirectMining = []; //优选跨境直采
  let optimizationDedicatedLine = []; //优选行业专线
  let standardDirectMining = []; //标准跨境直采
  let standardDedicatedLine = []; //标准行业专线
  let economicsDirectMining = []; //经济跨境直采
  let economicsDedicatedLine = []; //经济行业专线
  let smallBagDirectMining = []; //小包跨境直采
  let smallBagDedicatedLine = []; //小包行业专线
  //优选跨境直采
  if (fedEx.value) {
    let label = 'FedEx IP'
    optimizationDirectMining.push(label)
  }
  if (upsSaver1.value) {
    let label = 'UPS Saver香港'
    optimizationDirectMining.push(label)
  }
  //优选行业专线
  if (general3c.value) {
    let label = "全球3C&普货专线"
    optimizationDedicatedLine.push(label)
  }
  //标准跨境直采
  if (fedexIe.value) {
    let label = "FedEx IE香港"
    standardDirectMining.push(label)
  }
  if (upsExpedited.value) {
    let label = "UPS Expedited香港"
    standardDirectMining.push(label)
  }
  //标准行业专线
  if (standard.value) {
    let label = "标准3C&普货专线"
    standardDedicatedLine.push(label)
  }
  //经济跨境直采
  if (postalEMS.value) {
    let label = "邮政EMS"
    economicsDirectMining.push(label)
  }
  //经济行业专线 
  if (pureElectricity.value) {
    let label = "全球纯电专线";
    economicsDedicatedLine.push(label)
  }
  //小包跨境直采 
  if (postalEUB.value) {
    let label = "邮政e邮宝";
    smallBagDirectMining.push(label)
  }
  //小包行业专线
  if (globalGeneral.value) {
    let label = "全球普货小包"
    smallBagDedicatedLine.push(label)
  }

  if (tabDataFlag.value) {
    const result = await templateCreate({
      title: templateName.value, //模板名称
      placeOfDelivery: delivery.value, //发货地
      placeOfDeliveryCode: postal.value, //发货邮编
      supportLogisticsMode: logisticsType.value, //支持物流方式
      solution: solution.value, //解决方案
      optimizationDirectMining: solution.value == '5' ? optimizationDirectMining.join(',') : '', //优选跨境直采
      optimizationDedicatedLine: solution.value == '5' ? optimizationDedicatedLine.join(',') : '', //优选行业专线
      standardDirectMining: solution.value == '5' ? standardDirectMining.join(',') : '', //标准跨境直采
      standardDedicatedLine: solution.value == '5' ? standardDedicatedLine.join(',') : '', //标准行业专线
      economicsDirectMining: solution.value == '5' ? economicsDirectMining.join(',') : '', //经济跨境直采
      economicsDedicatedLine: solution.value == '5' ? economicsDedicatedLine.join(',') : '', //经济行业专线
      smallBagDirectMining: solution.value == '5' ? smallBagDirectMining.join(',') : '', //小包跨境直采
      smallBagDedicatedLine: solution.value == '5' ? smallBagDedicatedLine.join(',') : '', //小包行业专线
      rate: num.value,
      light: logisticsRadio.value,
      freightTemplateCarrierList: array, //承运商列表
      sellerId: getSellerId()
    })
    if (result) {
      ElNotification.success({ title: '添加成功' })
      setTimeout(() => {
        router.go(-1)
      }, 500)
    }

  }

}


const back = () => { router.go(-1) }

const solutionChange = (e) => {
  customFlag.value = e == '5' ? false : true
  solutionContent.value = e
  logisticsRadio.value = ""
}


//新增自由物流
const addlogistics = () => {
  tabData.value.push({
    carrier: '自由物流',
    configuration: { //详细配置
      logisticsType: '亚马逊物流',
      types: '仓到门 DPV',
      deliveryVal: '',
      youbian: '',
      fahuo: ''
    },
    area: '',
    jifeiType: '亚马逊物流', //计费类型
    freight: '0',
    deliveryTimeMin: '4',
    deliveryTimeMax: '7',
    flag: true,
  })
}

//删除自由物流
const dellogistics = (idx) => {
  tabData.value.splice(idx, 1)
}


//物流方式物品类型选择
const logisticsChange = (e) => {
  if (e == 1) {
    tabData.value.forEach(item => {
      if (item.flag) {
        item.flag = false
      }
    })
    upsSaver1.value = false
    fedexIe.value = false
    upsExpedited.value = false

    fedEx.value = true
    general3c.value = true
    standard.value = true
    postalEMS.value = true
    pureElectricity.value = true
    postalEUB.value = true
    globalGeneral.value = true
    tabData.value[0].flag = true
    tabData.value[2].flag = true
    tabData.value[5].flag = true
    tabData.value[6].flag = true
    tabData.value[7].flag = true
    tabData.value[8].flag = true
    tabData.value[9].flag = true
  } else {
    tabData.value.forEach(item => {
      if (item.flag) {
        item.flag = false
      }
    })
    fedEx.value = false
    general3c.value = false
    standard.value = false
    postalEMS.value = false
    pureElectricity.value = false
    postalEUB.value = false
    globalGeneral.value = false

    upsSaver1.value = true
    fedexIe.value = true
    upsExpedited.value = true
    tabData.value[1].flag = true
    tabData.value[3].flag = true
    tabData.value[4].flag = true
  }
}





//发往国际和地区弹窗
const centerDialogVisible = ref(false)
const checked = ref(false)

const xiugai = (idx) => {
  console.log(idx)
  tabDataIdx.value = idx
  centerDialogVisible.value = true
}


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
  let array = [];
  array.push(nanmeizhou.value[0].checkedItems); // 添加元素4到数组末尾
  array.push(ouzhou.value[0].checkedItems); // 添加元素4到数组末尾
  array.push(feizhou.value[0].checkedItems)
  array.push(beimeizhou.value[0].checkedItems)
  array.push(dayangzhou.value[0].checkedItems)
  array.push(yazhou.value[0].checkedItems)
  array.push(nanjizhou.value[0].checkedItems)
  console.log(array[0] + array[1] + array[2] + array[3] + array[4] + array[5] + array[6]);

  add.value = [array[0] + array[1] + array[2] + array[3] + array[4] + array[5] + array[6]]
  tabData.value[tabDataIdx.value].area = add.value.join(',').replace(/,/g, '\n');
  centerDialogVisible.value = false;
}
</script>

<style scoped>
.inventory {
  padding: 20px 150px;
}

.fanhui {
  margin-bottom: 20px;
  font-size: 13px;
  color: #666;
  cursor: pointer;
}

.templateTitle {
  margin-bottom: 20px;
  font-size: 20px;
  color: #333;
}

.step {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
}

.step ::v-deep .el-step__main {
  margin-top: 10px;
}

.step ::v-deep .el-step__head.is-success {
  color: #1047f5;
  border-color: #1047f5;
}

.step ::v-deep .el-step__description.is-success {
  color: black;
}

.inventory-content {
  padding: 30px;
  margin-top: 20px;
  background: #fff;
  border-radius: 8px;
}

.inventory-content-tit {
  font-size: 17px;
  color: #333;
}

.basic-info {
  padding: 0 50px;
  margin-top: 20px;
}

.basic-info-div {
  display: flex;
  margin-top: 20px;
  font-size: 13px;
  align-items: center;
}

.basic-info-div .firstdiv,
.firstdiv1 {
  position: relative;
  width: 120px;
}


.basic-info-div .firstdiv::before {
  color: red;
  content: '*';
}

.basic-info-div .lastdiv {
  flex: 1;
}


.basic-info-div div span.txt,
.basic-info-div div p.txt {
  font-size: 15px !important;
  color: #999;
}

.basic-info-div .input {
  width: 200px;
}

.basic-info-div ::v-deep .is-active .el-radio-button__inner {
  color: #1047f5;
  text-align: center;
  background: #e9eeff;
}

.basic-info-foter {
  padding: 20px 30px;
  border-top: 1px solid #dcdcdc;
}

.basic-info-foter p.tit {
  font-size: 20px;
}

.basic-info-foter p {
  margin: 0;
  margin-top: 10px;
  font-size: 15px;
  color: #999;
}

.logistics .header p.tit,
.freightDetails .header p.tit {
  font-size: 17px !important;
  color: #333;
}

.logistics .header p {
  font-size: 15px !important;
  color: #999;
}

.logistics-content {
  padding: 30px 20px;
}

.logistics-content .span {
  display: inline-block;
  width: 100px;
  font-size: 15px;
  color: #999;
}

.logistics-content .logistics-radio {
  margin-left: 10px;
}

.logistics-content .logistics-radio ::v-deep .el-radio {
  height: 25px;
  font-size: 10px;
  text-align: center;
  border-radius: 15px;
}

.logistics-content .logistics-radio ::v-deep .el-radio:first-child {
  margin-right: 10px;
}

.logistics-content .logistics-radio ::v-deep .is-checked {
  color: #fff;
  background: #1047f5;
}

.logistics-content .logistics-radio ::v-deep .is-checked .el-radio__label {
  color: #fff;
}

.logistics-content .logistics-radio ::v-deep .el-radio .el-radio__label {
  font-size: 10px;
}

.logistics-content .logistics-radio ::v-deep .el-radio .el-radio__input {
  display: none;
}

.logistics-content .tit {
  margin: 10px 0;
  font-size: 15px;
}

.checkDiv {
  display: flex;
  align-items: center;
}

.freightDetails .table {
  width: 100%;
  border: 1px solid #dfdfdf;
}

.tab-div {
  display: flex;
  align-items: center;
  margin-top: 15px;
}

.tab-div:first-child {
  margin-top: 0;
}

.tab-div .span {
  width: 70px;
  margin-right: 10px;
  font-size: 12px;
}

.tab-div .input {
  width: 100px;
}

.deliveryTime {
  display: flex;
  box-sizing: border-box;
  flex-direction: column !important;
}

.deliveryTime .divs {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.deliveryTime .data {
  margin-top: 10px;
  font-size: 15px;
  color: #868282;
  text-align: left;
}

.deliveryTime .input {
  width: 80px !important;
}



.tab-div .saver {
  width: 100px;
  height: 30px;
  font-size: 12px;
  line-height: 30px;
  border: 1px solid #d1d1d1;
  border-radius: 15px;
}

.tab-div .logistics {
  font-size: 12px;
}

.freight-span {
  font-size: 12px;
  color: #999;
}

.freight-input {
  width: 80px;
  margin: 0 10px;
}

.freight-time-input {
  width: 90px;
}

.tab-span {
  margin: 0 10px;
}

.tab-div-span {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
  text-align: left;
}

.tab-div-span p {
  margin: 0;
}

.xiugai {
  font-size: 12px;
  color: #1047f5;
  cursor: pointer;
}

::v-deep .el-dialog .el-dialog__body {
  padding: 0 20px !important;
}

.eldialog p {
  margin: 0;
}

.tabs ::v-deep .el-tabs .el-tabs__content .el-tab-pane .el-checkbox-group .el-checkbox {
  width: 180px;
}

.inventory-foter {
  display: flex;
  margin: 20px;
}

.inventory-foter div {
  width: 120px;
  height: 40px;
  line-height: 40px;
  color: #000;
  text-align: center;
  cursor: pointer;
  background: #fff;
  border-radius: 100px;
}

.inventory-foter div:first-child {
  margin-right: 20px;
  color: #fff;
  background: #1047f5;
}

.table-header {
  display: flex;
  height: 50px;
  flex-direction: row;
  align-items: center;
  background: #dfdfdf;
}

.table-header div {
  flex: 1;
  text-align: center;
}

.tab-foter {
  display: flex;
}

.tab-foter .div-box {
  border-bottom: 1px solid #dfdfdf;
}


.table-foter .tab-foter:last-child .div-box {
  border-bottom: none;
}

.tab-foter .div-box {
  display: flex;
  width: 100%;
}

.tab-foter .div-box .div {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-right: 1px solid #dfdfdf;
}

.tab-foter .div-box .div:last-child {
  border-right: none;
}

.tab-foter .div-box .div .div-area {
  display: -webkit-box;
  width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 5;
}

.tab-foter .div {
  flex: 1;
  text-align: center;
}

.tab-foter .div .span {
  width: 100px;
  margin-right: 10px;
  color: #868282;
  text-align: right;
}

.div-span {
  display: flex;
  padding: 0 20px;
  flex-direction: column;
  align-items: flex-start;
  justify-content: center;
  margin-top: 10px;
}

.tab-foter .div-box .div .span1 {
  color: #868282;
  text-align: left;
}

.tab-foter .div .line-div {
  display: flex;
  align-items: center;
  margin: 10px 0;
}

.tab-foter .div .line-div .serviceType {
  width: 100px;
  height: 30px;
  font-size: 15px;
  line-height: 30px;
  color: #617bcf;
  cursor: pointer;
  border: 1px solid #617bcf;
  border-radius: 100px;
}

.tab-foter .div .input {
  width: 150px;
}

.noneData {
  margin: 20px 0;
  font-size: 15px;
  color: #999;
  text-align: center;
}

.xinzenglogistics {
  width: 100%;
  height: 50px;
  font-size: 15px;
  line-height: 50px;
  color: #1047f5;
  text-align: center;
  cursor: pointer;
  background: #f5f7fa;
  border: 1px solid #f5f7fa;
}

.tabcolor {
  color: #1047f5;
  cursor: pointer;
}
</style>