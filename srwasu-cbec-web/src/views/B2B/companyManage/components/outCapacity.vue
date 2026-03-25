<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 15:24:06
 * @FilePath: outCapacity.vue
 * @Descripttion: 
-->

<template>
  <div class="production-capacity">
    <el-form
ref="ruleFormRef" :model="ruleForm" :rules="rules" label-width="200px" class="production-capacity-ruleForm"
      :size="formSize" status-icon label-suffix=":" label-position="right">
      <el-form-item label="上一年销售额" prop="salesAmount">
        <el-select v-model="ruleForm.salesAmount" class="m-2" placeholder="请选择上一年销售额">
          <el-option v-for="itec in cooperationAmountList" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="出口比例" prop="exportRatio">
        <el-select v-model="ruleForm.exportRatio" class="m-2" placeholder="请选择出口比例">
          <el-option v-for="itec in exportRatio" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="主要市场及占比" prop="proportion">
        <el-row>
          <el-col :span="8">
            <el-progress :percentage="percentage()" />
          </el-col>
          <el-col :span="24">
            <el-row>
              <el-col :span="8" v-for="(item, i) in proportionList" :key="i">
                <el-form-item>
                  <el-row>
                    <el-col :span="5">
                      <el-input v-model="item.ratio" @change="hadlerChange('proportion')" />
                    </el-col>
                    <el-col :span="19">
                      <span style="padding-left: 15px">{{ item.title }}</span>
                    </el-col>
                  </el-row>
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>
        </el-row>
      </el-form-item>
      <el-form-item label="公司出口年份" prop="exportYears">
        <el-select v-model="ruleForm.exportYears" class="m-2" placeholder="公司出口年份">
          <el-option v-for="itec in yearsList" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="是否添加客户案例" prop="isAddCaseCustomers">
        <el-col :span="8">
          <el-radio-group v-model="ruleForm.isAddCaseCustomers">
            <el-radio :label="1" size="large">是</el-radio>
            <el-form :model="caseCustomerForm">
              <section class="form-card-box" v-if="ruleForm.isAddCaseCustomers == 1">
                <div class="form-card-item" v-for="(item, index) in caseCustomerForm" :key="index">
                  <main class="main">
                    <el-form-item label="项目/客户名称" prop="customerName">
                      <el-col :span="16">
                        <el-input v-model="item.customerName" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="客户所在国家" prop="country">
                      <el-col :span="16">
                        <el-select v-model="item.country" class="m-2" placeholder="公司出口年份">
                          <el-option
v-for="itec in countryList" :key="itec.value" :label="itec.label"
                            :value="itec.value" />
                        </el-select>
                      </el-col>
                    </el-form-item>
                    <el-form-item label="交易产品名称" prop="productName">
                      <el-col :span="16">
                        <el-input v-model="item.productName" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="年交易额" prop="yearAmount">
                      <el-row :gutter="1">
                        <el-col :span="5">US$</el-col>
                        <el-col :span="16">
                          <el-input v-model="item.yearAmount" />
                        </el-col>
                      </el-row>
                    </el-form-item>
                    <el-form-item label="合作照片" prop="cooperationImg">
                      <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                        <header>
                          <el-upload
:show-file-list="false" class="upload-demo" :limit="3" :auto-upload="false"
                            @change="handlerSelect($event, 'cooperationImg', index)">
                            <template #trigger>
                              <el-button size="small">从我的电脑上传</el-button>
                            </template>
                          </el-upload>
                          <span style="padding: 0 5px">|</span>
                          <el-button type="text" size="small" @click="deleteAll('cooperationImg', index)">
                            全部删除
                          </el-button>
                        </header>
                        <p style="padding: 0; margin: 0; font-size: 12px; color: #888">图片建议上传尺寸16：9，最大 2M ，支持JPG和PNG格式</p>
                        <el-divider border-style="dashed" />
                        <div class="img-boxs">
                          <div class="img-item" v-for="(its, i) in cooperationImgList[index]" :key="i">
                            <el-image :src="its" v-if="its" style="width: 100%;height: 100%">
                              <template #placeholder>
                                <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                                </div>
                              </template>
                            </el-image>
                            <div class="delAction">
                              <el-button
type="text" size="small"
                                @click="handlerDelete('cooperationImg', index, i)">删除</el-button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </el-form-item>
                    <el-form-item label="交易凭证" prop="transactionReceipt">
                      <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                        <header>
                          <el-upload
:show-file-list="false" class="upload-demo" :limit="3" :auto-upload="false"
                            @change="handlerSelect($event, 'transactionReceipt', index)">
                            <template #trigger>
                              <el-button size="small">从我的电脑上传</el-button>
                            </template>
                          </el-upload>
                          <span style="padding: 0 5px">|</span>
                          <el-button type="text" size="small" @click="deleteAll('transactionReceipt', index)">
                            全部删除
                          </el-button>
                        </header>
                        <p style="padding: 0; margin: 0; font-size: 12px; color: #888">图片建议上传尺寸16：9，最大 2M ，支持JPG和PNG格式</p>
                        <el-divider border-style="dashed" />
                        <div class="img-boxs">
                          <div class="img-item" v-for="(its, i) in transactionReceiptList[index]" :key="i">
                            <el-image :src="its" v-if="its" style="width: 100%;height: 100%">
                              <template #placeholder>
                                <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                                </div>
                              </template>
                            </el-image>
                            <div class="delAction">
                              <el-button
type="text" size="small"
                                @click="handlerDelete('transactionReceipt', index, i)">删除</el-button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </el-form-item>
                  </main>
                  <div class="right-action" v-if="index == caseCustomerForm.length - 1">
                    <span style="padding-left: 10px">
                      <el-icon color="#333" size="16px">
                        <Plus @click="addForm('caseCustomerForm')" />
                      </el-icon>
                    </span>
                    <span style="padding-left: 8px" v-if="caseCustomerForm.length > 1">
                      <el-icon color="#333" size="16px">
                        <Minus @click="removeForm('caseCustomerForm', index)" />
                      </el-icon>
                    </span>
                  </div>
                </div>
              </section>
            </el-form>

            <el-radio :label="0" size="large">否</el-radio>
          </el-radio-group>
        </el-col>
      </el-form-item>

      <el-form-item label="外贸部门员工" prop="departmentStaff">
        <el-select v-model="ruleForm.departmentStaff" class="m-2" placeholder="请选择上一年销售额">
          <el-option v-for="itec in peopleList" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="是否能跨行业采购" prop="isCross">
        <el-col :span="8">
          <el-radio-group v-model="ruleForm.isCross">
            <el-radio :label="1" size="large">是</el-radio>
            <!-- <section class="form-card-box" v-if="ruleForm.isCross == 1">
              <div
                class="form-card-item"
                v-for="(item, index) in ruleForm.factoryList"
                :key="index"
              >
                <main class="main">
                  <el-form-item label="项目/客户名称" prop="factoryName">
                    <el-col :span="16">
                      <el-input v-model="item.factoryName" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="客户所在国家" prop="factoryName">
                    <el-col :span="16">
                      <el-input v-model="item.factoryName" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="交易产品名称" prop="factoryName">
                    <el-col :span="16">
                      <el-input v-model="item.factoryName" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="年交易额" prop="factoryName">
                    <el-col :span="16">
                      US$
                      <el-input v-model="item.factoryName" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="合作照片" prop="factoryList">
                    <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                      <header>
                        <el-button size="small">从我的电脑上传</el-button>
                        <span style="padding: 0 5px">|</span>
                        <el-button type="text" size="small"> 全部删除 </el-button>
                      </header>
                      <p style="padding: 0; margin: 0; font-size: 12px; color: #888"
                        >图片建议上传尺寸16：9，最大 2M ，支持JPG和PNG格式</p
                      >
                      <el-divider border-style="dashed" />
                      <div class="img-boxs">
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                      </div>
                    </div>
                  </el-form-item>
                  <el-form-item label="交易凭证" prop="factoryList">
                    <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                      <header>
                        <el-button size="small">从我的电脑上传</el-button>
                        <span style="padding: 0 5px">|</span>
                        <el-button type="text" size="small"> 全部删除 </el-button>
                      </header>
                      <p style="padding: 0; margin: 0; font-size: 12px; color: #888"
                        >图片建议上传尺寸16：9，最大 2M ，支持JPG和PNG格式</p
                      >
                      <el-divider border-style="dashed" />
                      <div class="img-boxs">
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                        <div class="img-item">
                          <div class="delAction">
                            <el-button type="text" size="small">删除</el-button>
                          </div>
                        </div>
                      </div>
                    </div>
                  </el-form-item>
                </main>
                <div class="right-action" v-if="index == 0">
                  <span style="padding-left: 10px">
                    <el-icon><Plus @click="addForm" /></el-icon>
                  </span>
                  <span style="padding-left: 10px" v-if="ruleForm.factoryList.length > 1">
                    <el-icon><Minus @click="removeForm" /></el-icon>
                  </span>
                </div>
              </div>
            </section> -->
            <el-radio :label="0" size="large">否</el-radio>
          </el-radio-group>
        </el-col>
      </el-form-item>
      <el-form-item label="研发人员数量" prop="researchNum">
        <el-select v-model="ruleForm.researchNum" class="m-2" placeholder="请选择上一年销售额">
          <el-option v-for="itec in peopleList" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="质检人员数量" prop="qualityTestingNum">
        <el-select v-model="ruleForm.qualityTestingNum" class="m-2" placeholder="请选择上一年销售额">
          <el-option v-for="itec in peopleList" :key="itec.value" :label="itec.label" :value="itec.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="出口方式" prop="exportType">
        <el-row>
          <el-checkbox-group v-model="exportType" @change="hadlerChange('exportType')">
            <el-col :span="24">
              <el-checkbox :label="1">通过代理出口</el-checkbox>
            </el-col>
            <el-col :span="24">
              <el-checkbox :label="3">有自营进出口权</el-checkbox>
            </el-col>
          </el-checkbox-group>
          <el-col :span="24" v-if="exportType.includes(3)">
            <section class="form-card-box">
              <div class="form-card-item">
                <main class="main">
                  <el-form-item label="对外贸易经营者备案登记表编号" prop="registrationNo">
                    <el-col :span="16">
                      <el-input v-model="ruleForm.registrationNo" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="备案登记表中公司英文名称" prop="registrationCompanyEnglishName">
                    <el-col :span="16">
                      <el-input v-model="ruleForm.registrationCompanyEnglishName" />
                    </el-col>
                  </el-form-item>
                  <el-form-item label="备案登记表照片" prop="registrationImg">
                    <div style="display: flex">
                      <div class="img-box">
                        <el-image
:src="ruleForm.registrationImg" style="width: 100%;height: 100%"
                          v-if="ruleForm.registrationImg">
                          <template #placeholder>
                            <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                            </div>
                          </template>
                        </el-image>
                      </div>
                      <div class="upload-box">
                        <el-upload
:show-file-list="false" class="upload-demo" :limit="1" :auto-upload="false"
                          @change="handlerSelect($event, 'registrationImg')">
                          <template #trigger>
                            <el-button size="small">从我的电脑上传</el-button>
                          </template>
                        </el-upload>
                        <p style="padding: 0; margin: 0; font-size: 12px; color: #888">仅支持jpg png图片，且文件小于200K</p>
                        <el-button size="small" type="text" @click="deleteAll('registrationImg', 0)">删除</el-button>
                      </div>
                    </div>
                  </el-form-item>
                </main>
              </div>
            </section>
          </el-col>
        </el-row>
      </el-form-item>
      <el-form-item label="最近的出口港口" prop="exportPort">
        <el-row :gutter="10">
          <el-col :span="4" v-for="(item, index) in portList" :key="index">
            <el-input v-model="portList[index]" @change="hadlerChange('exportPort')" />
          </el-col>
        </el-row>
        <el-col :span="24">
          <div class="tips-title">每个港口填入一个空格中。</div>
        </el-col>
      </el-form-item>
      <el-form-item label="备货期" prop="leadTime">
        <el-row :gutter="10">
          <el-col :span="21">
            <el-input v-model="ruleForm.leadTime" />
          </el-col>
          <el-col :span="3"> 天 </el-col>
        </el-row>
        <el-col :span="24">
          <div class="tips-title">请输入从下单到交货的平均时间，仅限输入数字</div>
        </el-col>
      </el-form-item>
      <el-form-item label="是否有海外办事处" prop="isOverseasBranch">
        <el-col :span="8">
          <el-radio-group v-model="ruleForm.isOverseasBranch">
            <el-radio :label="1" size="large">是</el-radio>
            <el-form :model="caseOverseasForm" v-if="ruleForm.isOverseasBranch == 1">
              <section class="form-card-box">
                <div class="form-card-item" v-for="(item, index) in caseOverseasForm" :key="index">
                  <main class="main">
                    <el-form-item label="国家/地区" prop="country">
                      <el-col :span="16">
                        <el-select v-model="item.country" class="m-2" placeholder="公司出口年份">
                          <el-option
v-for="itec in countryList" :key="itec.value" :label="itec.label"
                            :value="itec.value" />
                        </el-select>
                      </el-col>
                    </el-form-item>
                    <el-form-item label="省份" prop="province">
                      <el-col :span="16">
                        <el-input v-model="caseOverseasForm[index].province" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="城市" prop="city">
                      <el-col :span="16">
                        <el-input v-model="caseOverseasForm[index].city" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="街道地址" prop="streetAddress">
                      <el-col :span="16">
                        <el-input v-model="caseOverseasForm[index].streetAddress" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="联系电话" prop="contactTel">
                      <el-col :span="16">
                        <div style="width: 100%; height: 20px"></div>
                        <div style="width: 100%">
                          <el-form
class="production-capacity-children" label-position="top" :size="formSize" status-icon
                            label-suffix=":">
                            <el-row :gutter="10">
                              <el-col :span="8" v-for="(itv, j) in contactTelList[index]" :key="j">
                                <el-form-item :label="itv.title" prop="num">
                                  <el-input v-model="itv.num" @change="hadlerChange('contactTel', index)" />
                                </el-form-item>
                              </el-col>
                            </el-row>
                          </el-form>
                        </div>
                      </el-col>
                    </el-form-item>
                    <el-form-item label="职能" prop="functional">
                      <el-col :span="16">
                        <el-select v-model="caseOverseasForm[index].functional" class="m-2">
                          <el-option
v-for="itec in functionalList" :key="itec.value" :label="itec.label"
                            :value="itec.value" />
                        </el-select>
                      </el-col>
                    </el-form-item>
                    <el-form-item label="负责人" prop="personInCharge">
                      <el-col :span="16">
                        <el-input v-model="caseOverseasForm[index].personInCharge" />
                      </el-col>
                    </el-form-item>
                    <el-form-item label="工作人数" prop="workPersonNum">
                      <el-col :span="16">
                        <el-input v-model="caseOverseasForm[index].workPersonNum" />
                      </el-col>
                    </el-form-item>

                    <el-form-item label="房产/租赁证明" prop="leaseCertificateImg">
                      <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                        <header>
                          <el-upload
:show-file-list="false" class="upload-demo" :limit="3" :auto-upload="false"
                            @change="handlerSelect($event, 'leaseCertificateImg', index)">
                            <template #trigger>
                              <el-button size="small">从我的电脑上传</el-button>
                            </template>
                          </el-upload>
                          <span style="padding: 0 5px">|</span>
                          <el-button type="text" size="small" @click="deleteAll('leaseCertificateImg', index)">
                            全部删除
                          </el-button>
                        </header>
                        <div class="img-boxs">
                          <div class="img-item" v-for="(its, i) in leaseCertificateImgList[index]" :key="i">
                            <el-image :src="its" v-if="its" style="width: 100%;height: 100%" >
                              <template #placeholder>
                                <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                                </div>
                              </template>
                            </el-image>
                            <div class="delAction">
                              <el-button
type="text" size="small"
                                @click="handlerDelete('leaseCertificateImg', index, i)">删除</el-button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </el-form-item>
                    <el-form-item label="办公室照片" prop="officeImg">
                      <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
                        <header>
                          <el-upload
                          
:show-file-list="false" class="upload-demo" :limit="3" :auto-upload="false"
                            @change="handlerSelect($event, 'officeImg', index)">
                            <template #trigger>
                              <el-button size="small">从我的电脑上传</el-button>
                            </template>
                          </el-upload>
                          <span style="padding: 0 5px">|</span>
                          <el-button type="text" size="small" @click="deleteAll('officeImg', index)">
                            全部删除
                          </el-button>
                        </header>
                        <div class="img-boxs">
                          <div class="img-item" v-for="(its, i) in officeImgList[index]" :key="i">
                            <el-image :src="its" v-if="its" style="width: 100%;height: 100%" >
                              <template #placeholder>
                                <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                                </div>
                              </template>
                            </el-image>
                            <div class="delAction">
                              <el-button
type="text" size="small"
                                @click="handlerDelete('officeImg', index, i)">删除</el-button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </el-form-item>
                  </main>
                  <div class="right-action" v-if="index == 0">
                    <span style="padding-left: 10px">
                      <el-icon size="16px" color="#333">
                        <Plus @click="addForm('caseOverseasForm')" />
                      </el-icon>
                    </span>
                    <span style="padding-left: 8px" v-if="caseOverseasForm.length > 1">
                      <el-icon size="16px" color="#333">
                        <Minus @click="removeForm('caseOverseasForm', index)" />
                      </el-icon>
                    </span>
                  </div>
                </div>
              </section>
            </el-form>
            <el-radio :label="0" size="large">否</el-radio>
          </el-radio-group>
        </el-col>
      </el-form-item>

      <el-form-item label="贸易方式下的交货条款" prop="deliveryTerms">
        <el-checkbox-group v-model="deliveryTerms" @change="hadlerChange('deliveryTerms')">
          <el-row>
            <el-col v-for="(item, index) in deliveryTermsList" :key="index" :span="8"><el-checkbox
                :label="item" /></el-col>
          </el-row>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="接受的支付货币" prop="paymentCurrency">
        <el-checkbox-group v-model="paymentCurrency" @change="hadlerChange('paymentCurrency')">
          <el-row>
            <el-col v-for="(item, index) in paymentCurrencyList" :key="index" :span="8"><el-checkbox
                :label="item" /></el-col>
          </el-row>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="接受的付款方式" prop="payType">
        <el-checkbox-group v-model="payType" @change="hadlerChange('payType')">
          <el-row>
            <el-col v-for="(item, index) in payTypeList" :key="index" :span="8"><el-checkbox :label="item" /></el-col>
          </el-row>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="语言能力" prop="language">
        <el-checkbox-group v-model="language" @change="hadlerChange('language')">
          <el-row>
            <el-col v-for="(item, index) in languageList" :key="index" :span="8"><el-checkbox :label="item" /></el-col>
          </el-row>
        </el-checkbox-group>
      </el-form-item>
    </el-form>
  </div>
</template>

<script lang="ts" setup>
import { uploadImgs } from '@/api/B2B/attestation/index'

import { FormFace } from '@/api/B2B/company/capacity'
import { FormFace as CaseForm, del as customerDel } from '@/api/B2B/company/customs'
import { FormFace as OverseasForm, del as overseasDel } from '@/api/B2B/company/overseas'
import { page as dictPage } from '@/api/B2B/dict/index'

import { Plus, Minus } from '@element-plus/icons-vue'
import { dayjs, type FormInstance, type FormRules } from 'element-plus'
//
defineExpose({
  initData,
  submit
})
// interface RuleForm {
//   factoryList: {
//     comid: number
//     contract: UploadUserFile[]
//     cooperationAmount: string
//     cooperationYears: string
//     createTime: string
//     detail: { chanpin: number; num: number; unit: string }[]
//     factoryName: string
//     id: number
//     updateTime: string
//   }[]
// }
// data
const ruleFormRef = ref<FormInstance>()
const mainBusinessList = ref<Array<string>>(['', '', '', ''])
const radio = ref<string>('1')
const formSize = 'default'
const tipsShow = ref<boolean>(false)
const rules = reactive<FormRules<FormFace>>({
  // factoryList: [{ required: true, message: '是否增加合作工厂信必填', trigger: 'blur' }]
})
const unitList = ref<Array<{ label: string; value: string }>>([
  {
    label: 'Acre',
    value: 'Acre'
  },
  {
    label: 'Ampere',
    value: 'Ampere'
  },
  {
    label: 'Bag',
    value: 'Bag'
  },
  {
    label: 'Barrel',
    value: 'Barrel'
  }
])
const cooperationAmountList = ref<Array<{ label: string; value: string }>>([
  {
    label: '---Please select---',
    value: ''
  },
  {
    label: 'Below $100 Thousand',
    value: 'Below $100 Thousand'
  },
  {
    label: '$100 Thousand - $300 Thousand',
    value: '$100 Thousand - $300 Thousand'
  },
  {
    label: '$300 Thousand - $500 Thousand',
    value: '$300 Thousand - $500 Thousand'
  },
  {
    label: '$500 Thousand - $1 Million',
    value: '$500 Thousand - $1 Million'
  },
  {
    label: '$1 Million - $2.5 Million',
    value: '$1 Million - $2.5 Million'
  },
  {
    label: '$2.5 Million - $5 Million',
    value: '$2.5 Million - $5 Million'
  },
  {
    label: '$5 Million - $10 Million',
    value: '$5 Million - $10 Million'
  },
  {
    label: 'Above $10 Million',
    value: 'Above $10 Million'
  }
])
const yearsList: { label: number; value: number }[] = []

const exportRatio: { label: string; value: string }[] = []
const proportionList = ref<{ title: string; ratio: string }[]>([
  {
    title: ' % North America',
    ratio: '0'
  },
  {
    title: ' % South America',
    ratio: '0'
  },
  {
    title: ' % Eastern Europe',
    ratio: '0'
  },
  {
    title: ' % Southeast Asia',
    ratio: '0'
  },
  {
    title: ' % Africa',
    ratio: '0'
  },
  {
    title: ' % Oceania',
    ratio: '0'
  },
  {
    title: ' % Mid East',
    ratio: '0'
  },
  {
    title: ' % Eastern Asia',
    ratio: '0'
  },
  {
    title: ' % Western Europe',
    ratio: '0'
  },
  {
    title: ' % Central America',
    ratio: '0'
  },
  {
    title: ' % Northern Europe',
    ratio: '0'
  },
  {
    title: ' % Southern Europe',
    ratio: '0'
  },
  {
    title: ' % South Asia',
    ratio: '0'
  },
  {
    title: ' % Domestic Market',
    ratio: '0'
  }
])
const peopleList: { label: string; value: string }[] = [
  { label: '---Please select---', value: '' },
  { label: '0 People', value: '0 People' },
  { label: '1-2 People', value: '1-2 People' },
  { label: '3-5 People', value: '3-5 People' },
  { label: '6-10 People', value: '6-10 People' },
  { label: '11-20 People', value: '11-20 People' },
  { label: '21-50 People', value: '21-50 People' },
  { label: 'Above 50 People', value: 'Above 50 People' }
]
const exportType = ref<string[]>([])
const functionalList: { label: string; value: string }[] = [
  {
    label: '销售',
    value: '销售'
  }
]
const cooperationImgList = ref<Array<string[]>>([['', '', '']])
const transactionReceiptList = ref<Array<string[]>>([['', '', '']])
const leaseCertificateImgList = ref<Array<string[]>>([['', '', '']])
const officeImgList = ref<Array<string[]>>([['', '', '']])
// 港口
const portList = ref<string[]>(['', '', ''])
const contactTelList = ref<Array<{ title: string; num: string }[]>>([
  [
    { title: '国家代码', num: '' },
    { title: '地区区号', num: '' },
    { title: '号码', num: '' }
  ]
])
const countryList = ref<{ label: string; value: string }[]>([])
// 初始化出口比例
exportRatioLoad()

const ruleForm = ref<FormFace>({
  comid: 0,
  salesAmount: '',
  exportRatio: '',
  topProportion: '',
  proportion: '',
  exportYears: Number(dayjs().format('YYYY')),
  isAddCaseCustomers: 0,
  departmentStaff: '',
  isCross: 0,
  researchNum: '',
  qualityTestingNum: '',
  exportType: 0,
  registrationNo: '',
  registrationCompanyEnglishName: '',
  registrationImg: '',
  exportPort: '',
  leadTime: 0,
  isOverseasBranch: 0,
  deliveryTerms: '',
  paymentCurrency: '',
  payType: '',
  language: ''
})
const caseCustomerForm = ref<CaseForm[]>([
  {
    comid: 0,
    exportCapacityId: 0,
    customerName: '',
    country: '',
    productName: '',
    yearAmount: '',
    cooperationImg: '',
    transactionReceipt: ''
  }
])
const caseOverseasForm = ref<OverseasForm[]>([
  {
    comid: 0,
    exportCapacityId: 0,
    country: '',
    province: '',
    city: '',
    streetAddress: '',
    contactTel: '',
    functional: '',
    personInCharge: '',
    workPersonNum: 0,
    leaseCertificateImg: '',
    officeImg: ''
  }
])

const percentage = computed(() => {
  return () => {
    let numArr: number[] = proportionList.value.map((itc) => {
      return Number(itc.ratio)
    })
    return numArr.reduce((acc, cur) => acc + cur, 0)
  }
})
const deliveryTerms = ref<string[]>([])
const paymentCurrency = ref<string[]>([])
const payType = ref<string[]>([])
const language = ref<string[]>([])

const deliveryTermsList: string[] = [
  'FOB',
  'CFR',
  'CIF',
  'EXW',
  'FAS',
  'CIP',
  'FCA',
  'CPT',
  'DEQ',
  'DDP',
  'DDU',
  'Express Delivery',
  'DAF',
  'DES'
]
const paymentCurrencyList: string[] = [
  'USD',
  'EUR',
  'JPY',
  'CAD',
  'AUD',
  'HKD',
  'GBP',
  'CNY',
  'CHF'
]
const payTypeList: string[] = [
  'T/T',
  'L/C',
  'D/P D/A',
  'MoneyGram',
  'Credit Card',
  'PayPal',
  'Western Union',
  'Cash',
  'Escrow'
]
const languageList: string[] = [
  'English',
  'Chinese',
  'Spanish',
  'Japanese',
  'Portuguese',
  'German',
  'Arabic',
  'French',
  'Russian',
  'Korean',
  'Hindi',
  'Italian'
]
// function

const addForm = (str) => {
  switch (str) {
    case 'caseCustomerForm':
      caseCustomerForm.value.push({
        comid: 0,
        exportCapacityId: 0,
        customerName: '',
        country: '',
        productName: '',
        yearAmount: '',
        cooperationImg: '',
        transactionReceipt: ''
      })
      transactionReceiptList.value.push(['', '', ''])
      cooperationImgList.value.push(['', '', ''])
      break
    case 'caseOverseasForm':
      caseOverseasForm.value.push({
        comid: 0,
        exportCapacityId: 0,
        country: '',
        province: '',
        city: '',
        streetAddress: '',
        contactTel: '',
        functional: '',
        personInCharge: '',
        workPersonNum: 0,
        leaseCertificateImg: '',
        officeImg: ''
      })
      contactTelList.value.push([
        { title: '国家代码', num: '' },
        { title: '地区区号', num: '' },
        { title: '号码', num: '' }
      ])
      leaseCertificateImgList.value.push(['', '', ''])
      officeImgList.value.push(['', '', ''])
      break
  }
}
const removeForm = async (str, index) => {
  switch (str) {
    case 'caseCustomerForm':
      if (caseCustomerForm.value[index]?.id) {
        const res = await customerDel({ id: caseCustomerForm.value[index]?.id })
        if (res) {
          caseCustomerForm.value.splice(index, 1)
        }
        ElNotification({
          title: '提示',
          message: res ? '删除成功' : '删除失败',
          type: res ? 'success' : 'error'
        })
      } else {
        caseCustomerForm.value.splice(index, 1)
      }

      break
    case 'caseOverseasForm':
      if (caseOverseasForm.value[caseOverseasForm.value.length - 1]?.id) {
        const res = await overseasDel({ id: caseOverseasForm.value[caseOverseasForm.value.length - 1]?.id })
        if (res) {
          caseOverseasForm.value.splice(caseOverseasForm.value.length - 1, 1)
          contactTelList.value.splice(caseOverseasForm.value.length - 1, 1)

        }
        ElNotification({
          title: '提示',
          message: res ? '删除成功' : '删除失败',
          type: res ? 'success' : 'error'
        })
      } else {
        caseOverseasForm.value.splice(caseOverseasForm.value.length - 1, 1)
        contactTelList.value.splice(caseOverseasForm.value.length - 1, 1)
      }
      break
  }
}
const hadlerChange = (str, index) => {
  console.log(str)
  switch (str) {
    case 'proportion':
      ruleForm.value.proportion = JSON.stringify(proportionList.value)
      break
    case 'exportType':
      ruleForm.value.exportType = 3
      break
    case 'exportPort':
      ruleForm.value.exportPort = portList.value.join(',')
      break
    case 'deliveryTerms':
      ruleForm.value.deliveryTerms = deliveryTerms.value.join(',')
      break
    case 'paymentCurrency':
      ruleForm.value.paymentCurrency = paymentCurrency.value.join(',')
      break
    case 'payType':
      ruleForm.value.payType = payType.value.join(',')
      break
    case 'language':
      ruleForm.value.language = language.value.join(',')
      break
    case 'contactTel':
      caseOverseasForm.value[index].contactTel = JSON.stringify(contactTelList.value[index])
      break
  }
}
async function uploadFunc(list, name, uploadFile, currentForm, index) {
  let indes: number = list.value[index].findIndex((itc) => !itc)
  if (indes != -1) {
    const res = await uploadImgs({ file: uploadFile.raw })
    if (res.data) {
      // callback(res.data,indes)
      list.value[index][indes] = res.data
      currentForm.value[index][name] = list.value[index].filter((itc) => itc).join(',')
    }
  } else {
    return ElMessage({
      showClose: true,
      message: '请删除图片重新上传',
      type: 'info'
    })
  }
}
const handlerSelect = async (uploadFile, str, index) => {
  switch (str) {
    case 'cooperationImg':
      uploadFunc(cooperationImgList, 'cooperationImg', uploadFile, caseCustomerForm, index)
      break
    case 'transactionReceipt':
      uploadFunc(transactionReceiptList, 'transactionReceipt', uploadFile, caseCustomerForm, index)
      break
    case 'registrationImg':
      const res = await uploadImgs({ file: uploadFile.raw })
      console.log(res, '上传')
      if (res.data) {
        ruleForm.value.registrationImg = res.data
      }
      break
    case 'leaseCertificateImg':
      uploadFunc(
        leaseCertificateImgList,
        'leaseCertificateImg',
        uploadFile,
        caseOverseasForm,
        index
      )
      break
    case 'officeImg':
      uploadFunc(officeImgList, 'officeImg', uploadFile, caseOverseasForm, index)
      break
  }
  console.log(caseOverseasForm.value, 'caseOverseasForm')
}

const handlerDelete = async (str, index, indes) => {
  switch (str) {
    case 'cooperationImg':
      cooperationImgList.value[index][indes] = ''
      caseCustomerForm.value[index][str] = cooperationImgList.value[index].join(',')
      break
    case 'transactionReceipt':
      transactionReceiptList.value[index][indes] = ''
      caseCustomerForm.value[index][str] = transactionReceiptList.value[index].join(',')
      break
    case 'registrationImg':
      ruleForm.value.registrationImg = ''
      break
    case 'leaseCertificateImg':
      leaseCertificateImgList.value[index][indes] = ''
      caseOverseasForm.value[index][str] = leaseCertificateImgList.value[index].join(',')
      break
    case 'officeImg':
      officeImgList.value[index][indes] = ''
      caseOverseasForm.value[index][str] = officeImgList.value[index].join(',')
      break
  }
}
const deleteAll = async (str, index) => {
  switch (str) {
    case 'cooperationImg':
      cooperationImgList.value[index] = ['', '', '']
      caseCustomerForm.value[index][str] = ''
      break
    case 'transactionReceipt':
      transactionReceiptList.value[index] = ['', '', '']
      caseCustomerForm.value[index][str] = ''
      break
    case 'registrationImg':
      ruleForm.value.registrationImg = ''
      break
    case 'leaseCertificateImg':
      leaseCertificateImgList.value[index] = ['', '', '']
      caseOverseasForm.value[index][str] = ''
      break
    case 'officeImg':
      officeImgList.value[index] = ['', '', '']
      caseOverseasForm.value[index][str] = ''
      break
  }
}
// 出口比例
async function loadCountryList() {
  const res = await dictPage({ pageNo: 1, pageSize: 100, type: 10 })
  countryList.value = res.list.map((itc) => {
    return { label: itc.name, value: itc.id + '' }
  })
}
function exportRatioLoad() {
  let year: number = Number(dayjs().format('YYYY'))

  for (let i = 0; i < 10; i++) {
    let str: string = `${i * 10 + 1}% - ${(i + 1) * 10}%`
    exportRatio.push({ label: str, value: str })
    yearsList.push({ label: year - i, value: year - i })
  }
}

function initData(data, data2, data3) {
  try {
    // 初始化国家数据
    loadCountryList()
  } catch {
  } finally {
    if (data?.length > 0) {
      ruleForm.value = data[0]
      // 市场占比
      let proportionArr: { title: string; ratio: string }[] = isJson(ruleForm.value.proportion)
      proportionList.value.map((itc) => {
        let index = proportionArr.findIndex((itv) => itv.title == itc.title)
        if (index != -1) {
          itc.ratio = proportionArr[index].ratio
        }
      })
      //  出口方式
      exportType.value = [ruleForm.value.exportType.toString()]
      //  出口港口
      const exportPortArr: string[] = ruleForm.value.exportPort.split(',')
      exportPortArr.map((itc, i) => {
        portList.value[i] = itc
      })
      //  贸易方式下的交货条款
      deliveryTerms.value = ruleForm.value.deliveryTerms.split(',')
      //  接受的支付货币
      paymentCurrency.value = ruleForm.value.paymentCurrency.split(',')

      //  接受的付款方式
      payType.value = ruleForm.value.payType.split(',')

      //  语言能力
      language.value = ruleForm.value.language.split(',')

      // 是否添加客户案例
      if (data2?.length > 0) {
        caseCustomerForm.value = data2
        caseCustomerForm.value.map((itc, index) => {
          initImageList(cooperationImgList, itc.cooperationImg, index)
          initImageList(transactionReceiptList, itc.transactionReceipt, index)
        })
      }

      // 是否有海外办事处
      if (data3?.length > 0) {
        caseOverseasForm.value = data3
        caseOverseasForm.value.map((itc, index) => {
          if (itc?.contactTel) {
            let contactTelObj = isJson(itc.contactTel)

            if (contactTelObj?.length > 0) {
              if (contactTelList.value[index]) {
                contactTelObj.map((itv, v) => {
                  contactTelList.value[index][v] = itv
                })
              } else {
                contactTelList.value.push(contactTelObj)
              }
            } else {
              contactTelList.value.push([
                { title: '国家代码', num: '' },
                { title: '地区区号', num: '' },
                { title: '号码', num: '' }
              ])
            }
          }
          initImageList(leaseCertificateImgList, itc.leaseCertificateImg, index)
          initImageList(officeImgList, itc.officeImg, index)
        })
      }
    }
  }
}
function isJson(val) {
  let str: any = []
  try {
    str = JSON.parse(val)
  } catch {
    str = []
  } finally {
    return str
  }
}
// list 图片数组列表 imgs 返回的图片字符串 index 第index项
function initImageList(list, imgs, index) {
  let imglist: string[] = imgs.split(',')
  if (list.value[index]) {
    imglist.map((itv, indes) => {
      list.value[index][indes] = itv
    })
  } else {
    list.value.push(['', '', ''])
    imglist.map((itv, indes) => {
      list.value[list.value.length - 1][indes] = itv
    })
  }
}
function submit() {
  return {
    capacityForm: ruleForm.value,
    customerForm: caseCustomerForm.value,
    overseasForm: caseOverseasForm.value
  }
}
</script>

<style scoped lang="less">
.production-capacity {
  background: #fff;

  :deep(.el-form-item__label) {
    text-align: right;
  }

  .production-capacity-ruleForm {
    :deep(.el-form-item__label) {
      font-weight: 700;
      color: #666;
      font-size: 12px;
    }

    :deep(.el-input, .el-textarea) {
      font-size: 12px;
    }

    :deep(.el-form-item) {
      margin-top: 15px;
    }

    .production-capacity-children {
      :deep(.el-form-item__label) {
        font-size: 12px;

        font-weight: 400;
        color: #666;
      }
    }

    .tips-title {
      color: #999;
      font-size: 12px;
      line-height: 1.8;
    }

    .form-card-box {
      width: 750px;

      .form-card-item {
        position: relative;
        width: 100%;
        border: 1px solid #c9c9c9;
        box-sizing: border-box;
        margin-top: 10px;

        .right-action {
          width: 50px;
          position: absolute;
          right: -50px;
          top: 2px;
        }

        .main {
          box-sizing: border-box;
          padding: 36px 20px;
        }
      }
    }
  }

  .img-box {
    width: 124px;
    height: 124px;
    border: 1px solid #ccc;
    margin-right: 10px;
  }

  .upload-box {
    .smallimg3 {
      position: relative;
      width: 17px;

      img {
        width: 100%;
      }

      .tips {
        position: absolute;
        left: 0;
        top: 40px;
        border: 1px solid #ccc;
        background: #fff;
        z-index: 99;

        header {
          height: 6px;
          background: #e2ebf7;
        }

        .content {
          width: 310px;
          padding: 10px 8px;
          font-size: 12px;
          word-break: break-all;
          overflow-wrap: break-word;
          color: #333;
          text-align: left;
          cursor: auto;
          line-height: 1.4;
        }
      }
    }
  }

  .upload-card {
    width: 100%;

    header {
      display: flex;
      align-items: center;
    }

    :deep(.el-divider--horizontal) {
      margin: 5px 0 10px 0;
    }

    .img-boxs {
      display: flex;
      padding-bottom: 12px;

      .img-item {
        position: relative;
        width: 74px;
        height: 74px;
        margin-right: 6px;
        background-image: url('@/assets/imgs/b2b/bg_pic_no_image.gif');
        background-size: 100% 100%;

        .delAction {
          position: absolute;
          left: -10px;
          bottom: -25px;
        }
      }
    }
  }
}
</style>
