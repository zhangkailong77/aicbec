<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-19 18:47:07
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="content">
    <div class="product-side">
      <ul class="pl-0px side-list">
        <li class="side-item">
          <div class="item-icon"></div>
          <a>基本资料</a>
        </li>
        <li class="side-item">
          <div class="item-icon"></div>
          <a>说明</a>
        </li>
        <li class="side-item">
          <div class="item-icon"></div>
          <a>销售资料</a>
        </li>
        <li class="side-item">
          <div class="item-icon"></div>
          <a>运费</a>
        </li>
        <li class="side-item">
          <div class="item-icon"></div>
          <a>其他</a>
        </li>
      </ul>
    </div>
    <div class="product-main">
      <el-form :model="productForm" label-width="auto" :rules="rules" ref="ruleFormRef">
        <div class="product-panel">
          <h2 class="panel-title">基本资料</h2>
          <div class="panel-form">
            <el-form-item label="商品图片" prop="productSpecificationsImg">
              <div class="w-[100%]">
                <p class="mt-0px">*1:1图片</p>
                <div class="img-list">
                  <draggable v-model="fileList" @start="drag = true" @end="drag = false" animation="500">
                    <template #item="{ element, index }">
                      <div class="img-item">
                        <div class="">
                          <img class="add-img" :src="element" alt="" />
                        </div>
                        <div class="del-btn" @click="delImage(index)">
                          <el-icon color="#bbb" :size="30">
                            <CircleCloseFilled />
                          </el-icon>
                        </div>
                      </div>
                    </template>
                  </draggable>
                  <el-upload :show-file-list="false" :on-change="handleChange" v-if="fileList.length < 9"
                    :auto-upload="false" multiple accept=".jpg, .jpeg, .png" list-type="picture-card">
                    <div class="imgs1">
                      <Icon style icon="fa:image" />
                      <span>添加图片</span>
                      <span>({{ fileList.length }}/9)</span>
                    </div>
                  </el-upload>
                </div>
              </div>
              <div class="img-bg w-[100%]">
                <div class="flex-c">
                  <el-checkbox v-model="checkImg" label="3:4图片" size="large" />
                  <span class="pl-10px" style="color: #999;">通过为时尚商品添加 3:4 图片来打动买家。</span>
                  <span style="color: rgb(38 115 221);">了解更多</span>
                </div>
                <!-- <div v-if="checkImg">
                  <div class="img-list">
                    <draggable v-model="fileList" @start="drag = true" @end="drag = false" animation="500">
                      <template #item="{ element, index }">
                        <el-col :span="12">
                          <div class="img-item" style="height: 106px">
                            <div class="">
                              <img class="add-img" style="width: 80px;height: 106px;" :src="element" alt="" />
                            </div>
                            <div class="del-btn" @click="delImage(index)">
                              <el-icon color="#bbb" :size="30">
                                <CircleCloseFilled />
                              </el-icon>
                            </div>
                          </div>
                        </el-col>
                      </template>
                    </draggable>
                    <el-upload class="img-card34" :show-file-list="false" :on-change="handleChange" v-if="fileList.length < 9" :auto-upload="false" multiple accept=".jpg, .jpeg, .png" list-type="picture-card">
                      <div class="imgs1">
                        <Icon style icon="fa:image" />
                        <span>添加图片</span>
                        <span>({{ fileList.length }}/9)</span>
                      </div>
                    </el-upload>
                  </div>
                </div> -->
              </div>
            </el-form-item>
            <!-- <el-form-item label="商品影片" prop="productSpecificationsMp4">
              <el-upload :show-file-list="false" :on-change="handleChangeMp4" :limit="1"
                v-if="!productForm.productVideo" :auto-upload="false" accept=".mp4" list-type="picture-card">
                <div class="imgs1">
                  <Icon icon="fa-solid:photo-video" />
                  <span>添加影片</span>
                </div>
              </el-upload>
              <video width="80" v-if="productForm.productVideo" :src="productForm.productVideo"></video>
              <div class="video-text">
                <p>大小：最大 30Mb, 像素不可超过 1280x1280px,</p>
                <p>时长：10s-60s</p>
                <p>格式：MP4</p>
                <p>注意：您可以在影片处理过程中上架此商品。一旦处理完成，影片将显示在商品页面。</p>
              </div>
            </el-form-item> -->
            <el-form-item label="商品名称" prop="productName">
              <el-input v-model="productForm.productName" maxlength="120" show-word-limit placeholder="请输入商品名称" />
            </el-form-item>
            <el-form-item label="类别" prop="productCategory">
              <el-input v-model="productForm.productCategory" readonly @click="selectType" />
            </el-form-item>
            <el-form-item label="商品描述" prop="productDescript">
              <el-input type="textarea" v-model="productForm.productDescript" maxlength="3000" show-word-limit
                placeholder="请输入商品描述" :autosize="{ minRows: 8, maxRows: 12 }" />
            </el-form-item>
          </div>
        </div>
       
        <div class="product-panel">
          <h2 class="panel-title">说明</h2>
          <!-- 耳机21914 -->
          <div class="panel-form" v-if="productForm.categoriesId == '21914'">
            <el-row :gutter="30">
              <el-col :span="12">
                <el-form-item label="品牌" prop="brand">
                  <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_pp" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="连接种类">
                  <el-select v-model="attribute.ej_zl" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_zl" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耳机">
                  <el-select v-model="attribute.ej_lx" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_lx" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="游戏专用">
                  <el-select v-model="attribute.ej_yxzy" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_yxzy" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="可匹配设备">
                  <el-select v-model="attribute.ej_kppsb" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_kppsb" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="最高频率响应">
                  <el-select v-model="attribute.ej_zgpl" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_zgpl" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="最低频率响应">
                  <el-select v-model="attribute.ej_zdpl" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_zdpl" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="灵敏度">
                  <el-select v-model="attribute.ej_lmd" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_lmd" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="运动专用">
                  <el-select v-model="attribute.ej_ydzy" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_ydzy" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耳机配件">
                  <el-select v-model="attribute.ej_pj" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_pj" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耳机功能">
                  <el-select v-model="attribute.ej_gn" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option multiple>
                    <el-option v-for="item in ej_gn" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="耳机连接种类">
                  <el-select v-model="attribute.ej_ljljzl" placeholder="请选择" class="w-[140px]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_ljljzl" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="质保期限">
                  <el-select v-model="attribute.ej_bzqx" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="保修种类">
                  <el-select v-model="attribute.ej_bxzl" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="阻抗">
                  <el-input v-model="attribute.ej_zk" placeholder="请输入" />
                </el-form-item>
              </el-col>
            </el-row>
          </div>
          <!-- 充电宝21821 -->
          <div class="panel-form" v-else-if="productForm.categoriesId == '21821'">
            <el-row :gutter="30">
              <el-col :span="12">
                <el-form-item label="品牌" prop="brand">
                  <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_pp" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电宝容量">
                  <el-select v-model="attribute.cdb_rongliang" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in cdb_rongliang" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="端口数量">
                  <el-select v-model="attribute.cdb_duankou" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in simMunList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电宝特点">
                  <el-select v-model="attribute.cdb_tedian" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cdb_tedian" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="连接口">
                  <el-select v-model="attribute.cdb_lianjiekou" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in cdb_lianjiekou" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="保修种类">
                  <el-select v-model="attribute.cdb_bxzl" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="质保期限">
                  <el-select v-model="attribute.cdb_bzqx" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电线种类">
                  <el-select v-model="attribute.cdb_zhonglei" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cdx_zhonglei" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </div>
          <!-- 平板电脑21904 -->
          <div class="panel-form" v-else-if="productForm.categoriesId == '21904'">
            <el-row :gutter="30">
              <el-col :span="12">
                <el-form-item label="品牌" prop="brand">
                  <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_pp" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电子阅读器">
                  <el-select v-model="attribute.pbdn_dzydq" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_ydzy" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="平板型号">
                  <el-input v-model="attribute.pbdn_xinghao" placeholder="请输入" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电池容量">
                  <div style="display: flex;width: 100%;">
                    <el-input-number v-model="attribute.pbdn_dcrongliang" placeholder="请输入数字" type="number" />
                    <el-select v-model="attribute.pbdn_dcrongliang_unit" placeholder="请选择" class="w-[140px]">
                      <el-option v-for="item in batteryCapacityList" :key="item.value" :label="item.value"
                        :value="item.value" />
                    </el-select>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="存储容量">
                  <el-select v-model="attribute.pbdn_rongliang" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in pbdn_rongliang" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="屏幕尺寸">
                  <el-select v-model="attribute.pbdn_chicun" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in pbdn_chicun" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="主相机解析度">
                  <el-select v-model="attribute.pbdn_zxjjxd" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in pbdn_zxjjxd" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="尺寸（长 x 宽 x 高）">
                  <el-input v-model="attribute.size" placeholder="请输入" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电线种类">
                  <el-select v-model="attribute.pbdn_zhonglei" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in cdx_zhonglei" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>

              <el-col :span="12">
                <el-form-item label="保修种类">
                  <el-select v-model="attribute.pbdn_bxzl" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="质保期限">
                  <el-select v-model="attribute.pbdn_bzqx" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </div>
          <!-- 充电线21814 -->
          <div class="panel-form" v-else-if="productForm.categoriesId == '21942'">
            <el-row :gutter="30">
              <el-col :span="12">
                <el-form-item label="品牌" prop="brand">
                  <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ej_pp" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电线种类">
                  <el-select v-model="attribute.cdx_cdxzhonglei" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in cdx_zhonglei" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电力">
                  <el-input v-model="attribute.cdx_dianxian" placeholder="请输入" />
                </el-form-item>
              </el-col>

              <el-col :span="12">
                <el-form-item label="保修种类">
                  <el-select v-model="attribute.cdx_zhonglei" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="质保期限">
                  <el-select v-model="attribute.cdx_bzqx" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电缆长度">
                  <el-select v-model="attribute.cdx_changdu" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cdx_changdu" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电线特点">
                  <el-select v-model="attribute.cdx_tedian" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cdx_tedian" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="Has BSMI No">
                  <el-select v-model="attribute.cdx_hbn" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cdx_hbn" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </div>
          <!-- 收纳柜 24582 -->
<div class="panel-form" v-else-if="productForm.categoriesId == '24582'">
  <el-row :gutter="30">
    <!-- 品牌 -->
    <el-col :span="12">
      <el-form-item label="品牌" prop="brand">
        <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable default-first-option>
          <el-option v-for="item in ej_pp" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 尺寸（长宽高） -->
    <el-col :span="12">
      <el-form-item label="尺寸（长×宽×高）">
        <el-input v-model="attribute.sng_chicun" placeholder="请输入，如 80×40×180cm" />
      </el-form-item>
    </el-col>

    <!-- 保修期限 -->
    <el-col :span="12">
      <el-form-item label="保修期限">
        <el-select v-model="attribute.sng_baoxiuqixian" placeholder="请选择" class="w-[100%]" filterable>
          <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 保修类型 -->
    <el-col :span="12">
      <el-form-item label="保修类型">
        <el-select v-model="attribute.sng_baoxiuleixing" placeholder="请选择" class="w-[100%]" filterable>
          <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 组装类型 -->
    <el-col :span="12">
      <el-form-item label="组装类型">
        <el-select v-model="attribute.sng_zuzhuang" placeholder="请选择" class="w-[100%]" filterable>
          <el-option v-for="item in ej_zzlx" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 收藏用 -->
    <el-col :span="12">
      <el-form-item label="是否用于收藏">
        <el-select v-model="attribute.sng_shoucang" placeholder="请选择" class="w-[100%]" filterable>
          <el-option v-for="item in ej_sc" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 材料 -->
    <el-col :span="12">
      <el-form-item label="材料">
        <el-select v-model="attribute.sng_cailiao" placeholder="请选择" class="w-[100%]" filterable>
          <el-option v-for="item in ej_cl" :key="item.value" :label="item.value" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-col>

    <!-- 原产地 -->
    <el-col :span="12">
      <el-form-item label="原产地">
        <el-input v-model="attribute.sng_yuanchandi" placeholder="请输入" />
      </el-form-item>
    </el-col>

    <!-- 承重 -->
    <el-col :span="12">
      <el-form-item label="承重（kg）">
        <el-input v-model="attribute.sng_chengzhong" placeholder="请输入，如 30kg" />
      </el-form-item>
    </el-col>

    <!-- 特征 -->
    <el-col :span="12">
      <el-form-item label="特征">
        <el-input v-model="attribute.sng_tezhen" placeholder="请输入，如 防尘、防潮、可移动等" />
      </el-form-item>
    </el-col>
  </el-row>
</div>
          <!-- 手机21946 -->
          <div class="panel-form" v-else>
            <el-row :gutter="30">
              <el-col :span="12">
                <el-form-item label="品牌" prop="brand">
                  <el-select v-model="productForm.brand" placeholder="请选择或输入" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in brandList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电池容量">
                  <div style="display: flex;width: 100%;">
                    <el-input v-model="productForm.batteryCapacity" placeholder="请输入" type=number />
                    <el-select v-model="productForm.batteryCapacityUnit" placeholder="请选择" class="w-[140px]">
                      <el-option v-for="item in batteryCapacityList" :key="item.value" :label="item.value"
                        :value="item.value" />
                    </el-select>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="存储容量">
                  <el-select v-model="productForm.storageCapacity" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in capacityList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="屏幕尺寸">
                  <el-select v-model="productForm.screenSize" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in screenSizeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="主相机解析度">
                  <el-select v-model="productForm.cameraResolution" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in cameraResolutionList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="保修种类">
                  <el-select v-model="productForm.warrantyType" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in warrantyTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="质保期限">
                  <el-select v-model="productForm.warrantyPeriod" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in warrantyPeriodList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="状态">
                  <el-select v-model="productForm.iphoneState" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in stateList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话型号">
                  <el-input v-model="productForm.phoneModel" placeholder="请输入" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="处理器种类">
                  <el-select v-model="productForm.type" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in processorTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="RAM">
                  <el-select v-model="productForm.ram" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in ramList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="SIM卡插口数量">
                  <el-select v-model="productForm.sim" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in simMunList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="镜头数量">
                  <el-select v-model="productForm.numberOfLenses" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in numberLensesList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话特点">
                  <el-select v-model="productForm.characteristics" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option multiple
                    @change="changeDisabled($event, 'characteristics', telephoneCharacteristicsList)">
                    <el-option v-for="item in telephoneCharacteristicsList" :key="item.value" :label="item.value"
                      :value="item.value" :disabled="item.disabled" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话种类">
                  <el-select v-model="productForm.phoneType" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in phoneTypeList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="蜂窝">
                  <el-select v-model="productForm.honeycomb" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in cellularList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="支援作业系统">
                  <el-select v-model="productForm.operatingSystem" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in supportOperatingList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="充电线种类">
                  <el-select v-model="productForm.chargingCable" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option multiple
                    @change="changeDisabled($event, 'chargingCable', chargingCableList)">
                    <el-option v-for="item in chargingCableList" :key="item.value" :label="item.value"
                      :value="item.value" :disabled="item.disabled" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="SIM卡种类">
                  <el-select v-model="productForm.simType" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option multiple @change="changeDisabled($event, 'simType', chargingCableList)">
                    <el-option v-for="item in simTypeList" :key="item.value" :label="item.value" :value="item.value"
                      :disabled="item.disabled" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="防爆镜种类">
                  <el-select v-model="productForm.mirrorsType" placeholder="请选择" class="w-[100%]" allow-create
                    filterable default-first-option>
                    <el-option v-for="item in flameproofList" :key="item.value" :label="item.value"
                      :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话壳种类">
                  <el-select v-model="productForm.phoneCase" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option multiple @change="changeDisabled($event, 'phoneCase', chargingCableList)">
                    <el-option v-for="item in phoneCaseTypeList" :key="item.value" :label="item.value"
                      :value="item.value" :disabled="item.disabled" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="尺寸（长 x 宽 x 高）">
                  <el-input v-model="productForm.size" placeholder="请输入" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="ROM">
                  <el-select v-model="productForm.rom" placeholder="请选择" class="w-[100%]" allow-create filterable
                    default-first-option>
                    <el-option v-for="item in romList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </div>
          
        </div>

        <div class="product-panel">
          <h2 class="panel-title">销售资料</h2>
          <div class="panel-form">
            <el-form-item label="规格" prop="specsForm" :rules="specsFormRules">
              <div class="img-bg w-[100%]" v-for="(specs, specs_index) in specsForm" :key="specs_index">
                <div class="del-btn" @click="delSpecifications(specs_index)">
                  <el-icon color="#333" :size="20">
                    <Close />
                  </el-icon>
                </div>
                <el-row>
                  <el-col :span="12">
                    <el-input v-model="specs.name" placeholder="请输入规格名称，如：颜色" maxlength="14" show-word-limit />
                  </el-col>
                </el-row>

                <div class="line"></div>

                <draggable class="draggable-row" v-model="specs.list" @start="drag = true" @end="drag = false"
                  animation="500" handle=".drag-icon" :move="(e) => { draggableMove(e, specs.list.length) }">
                  <template #item="{ element, index }">
                    <el-col :span="12">
                      <div class="flex-c">
                        <!-- <el-upload class="specs-img-card" v-if="specs_index === 0"
                          :on-change="(file) => { uploadSpecs(file, specs_index, index) }" :show-file-list="false"
                          :auto-upload="false" multiple accept=".jpg, .jpeg, .png" list-type="picture-card">
                          <div class="imgs1">
                            <img v-if="element.img" src="" alt="" />
                            <Icon v-else style icon="fa:image" />
                          </div>
                        </el-upload> -->
                        <el-input class="ml-8px" v-model="element.value"
                          @input="specsInputAdd(specs_index, index, specs.list.length)" placeholder="请输入规格值，如：红色" maxlength="20"
                          show-word-limit />
                        <!-- 最后一个不显示 -->
                        <div v-if="index !== specs.list.length - 1" class="flex-c">
                          <Icon icon="ep:rank" class="drag-icon ml-6px"
                            style="font-size: 16px;color: #7c7c7c;cursor: pointer;" />
                          <el-icon class="ml-8px" color="#7c7c7c" size="16px" style="cursor: pointer;"
                            @click="delSpecsInput(specs_index, index)">
                            <Delete />
                          </el-icon>
                        </div>
                        <div v-else style="width: 70px;">
                        </div>
                      </div>
                    </el-col>
                  </template>
                </draggable>
              </div>

              <div class="img-bg w-[100%] mt-20px" v-if="specsForm.length < 2">
                <el-button @click="specsAdd" size="large" class="w-full">
                  <Icon icon="ep:plus" class="mr-5px" /> {{ specsForm.length === 0 ? '开启商品规格' : '添加规格' }}
                </el-button>
              </div>
            </el-form-item>


            <el-form-item label="规格表" v-if="specsForm[0]">
              <div class="flex-c" v-if="specsForm[0]">
                <el-input v-model="price" placeholder="价格" type="number">
                  <template #prepend>RM</template>
                </el-input>
                <el-input v-model="nums" placeholder="商品数量" type="number" />
                <el-input v-model="code" placeholder="商品货号" />
                <el-button class="ml-20px" color="#ee4d2d" @click="qbty">全部套用</el-button>
                <!-- <el-button class="ml-20px" color="#ee4d2d" disabled>全部套用</el-button> -->
              </div>

              <div class="img-bg w-[100%] mt-20px" v-if="false">
                <el-checkbox v-model="checked1">
                  <span>Set Days to Ship (DTS) for variations</span>
                </el-checkbox>
                <div class="check-text" v-show="!checked1">You can set the DTS information for each variation option.
                </div>
                <div class="check-text" v-show="checked1">DTS is set to 2 working days by default. For pre-orders, DTS
                  is set to
                  7-30 business days. Fill in your desired value under the DTS column.. Do note that once a variation
                  option is
                  set as pre-order, your product will be set as pre-order.</div>
              </div>

              <el-table class="mt-20px" :row-class-name="tableRowClassName" :data="specsForm[0].list" border
                style="width: 100%">
                <el-table-column :label="specsForm[0].name ? specsForm[0].name : '规格一'" width="180" center>
                  <template #default="{ row }">
                    <div class="column-row">{{ row.value }}</div>
                  </template>
                </el-table-column>
                <el-table-column prop="date" :label="specsForm[1].name" v-if="specsForm.length === 2" width="180"
                  center>
                  <template #default>
                    <div class="column-row-bottom" v-for="(item, index) in specsForm[1].list" :key="index">
                      <div class="column-row" v-if="specsForm[1].list.length - 1 !== index">{{ item.value }}</div>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="name" label="价格" width="180" center>
                  <template #default="{ row }">
                    <div v-if="row.objList.length > 1">
                      <div class="column-row" v-for="(item, index) in row.objList" :key="index">
                        <el-input @input="specsPriceChange(1)" v-model="item.price" placeholder="请输入" type="number" />
                      </div>
                    </div>
                    <el-input v-else @input="specsPriceChange(0)" v-model="row.price" placeholder="请输入" type="number" />
                  </template>
                </el-table-column>
                <el-table-column prop="num" label="商品数量" width="180" center>
                  <template #default="{ row }">
                    <div v-if="row.objList.length > 1">
                      <div class="column-row" v-for="(item, index) in row.objList" :key="index">
                        <el-input v-model="item.num" @input="specsQuantityChange" placeholder="请输入" type="number" />
                      </div>
                    </div>
                    <el-input v-else v-model="row.num" @input="specsQuantityChange" placeholder="请输入" type="number" />
                  </template>
                </el-table-column>
                <el-table-column prop="code" label="商品货号" width="180" center>
                  <template #default="{ row }">
                    <div v-if="row.objList.length > 1">
                      <div class="column-row" v-for="(item, index) in row.objList" :key="index">
                        <el-input v-model="item.code" placeholder="请输入" />
                      </div>
                    </div>
                    <el-input v-else v-model="row.code" placeholder="请输入" />
                  </template>
                </el-table-column>
              </el-table>
            </el-form-item>

            <el-form-item label="价格" prop="price">
              <el-input v-model="productForm.price" size="large" placeholder="请输入" type="number"
                style="width: 300px;" />
            </el-form-item>
            <el-form-item label="商品数量" prop="commodityNum">
              <el-input v-model="productForm.commodityNum" size="large" placeholder="请输入" type="number"
                style="width: 300px;" readonly />
                <div style="color: #999">根据规格数量自动计算</div>
            </el-form-item>

            <el-form-item label="最低购买量" prop="minNum" v-if="false">
              <el-input v-model="productForm.minNum" size="large" placeholder="请输入" type="number"
                style="width: 300px;" />
            </el-form-item>
            <el-form-item label="最高购买量" prop="maxNum">
              <div style="display: flex;width: 600px;">
                <el-select v-model="zuigaogoumailiang[0]" placeholder="请选择" class="w-[140px]" size="large">
                  <el-option v-for="item in batteryCapacityLists" :key="item.value" :label="item.value"
                    :value="item.value" />
                </el-select>
                <el-input v-model="zuigaogoumailiang[1]" placeholder="请输入" type="number" size="large" />
              </div>
            </el-form-item>

            <!-- <el-form-item label="规格">
              <div class="w-[100%]">
                <el-select v-model="productForm.maximumQuantity" placeholder="Select" style="width: 240px">
                  <el-option label="无" value="0" />
                  <el-option label="每份订单" value="1" />
                </el-select>
                <div class="img-bg w-[300px] mt-20px" v-if="productForm.maximumQuantity === '1'">
                  <div class="flex-c">
                    <span class="w-[60px]">数量</span>
                    <el-input v-model="productForm.name" placeholder="请输入商品名称" />
                  </div>
                </div>
              </div>
            </el-form-item> -->

            <el-form-item label="批发">
              <div v-if="wholesaleFlag">
                <el-table :data="wholesaleList" border style="width: 100%">
                  <el-table-column label="编号" width="180" center>
                    <template #default="scope">
                      批发价格{{ scope.$index + 1 }}
                    </template>
                  </el-table-column>
                  <el-table-column prop="numMin" label="数量下限" width="180">
                    <template #default="scope">
                      <el-input v-model="scope.row.numMin" placeholder="请输入" type="number" />
                    </template>
                  </el-table-column>
                  <el-table-column prop="numMax" label="数量上限" width="180">
                    <template #default="scope">
                      <el-input v-model="scope.row.numMax" placeholder="请输入" type="number" />
                    </template>
                  </el-table-column>
                  <el-table-column prop="price" label="单价" width="180">
                    <template #default="scope">
                      <el-input v-model="scope.row.price" placeholder="请输入" type="number" />
                    </template>
                  </el-table-column>
                  <el-table-column prop="name" label="操作" width="180">
                    <template #default="scope">
                      <el-icon color="#7c7c7c" size="16px" style="cursor: pointer;" @click="delWholesale(scope)">
                        <Delete />
                      </el-icon>
                    </template>
                  </el-table-column>
                </el-table>
                <div>
                  <el-button @click="addWholesale" size="large" class="w-full mt-20px">
                    <Icon icon="ep:plus" class="mr-5px" /> 新增批发价格
                  </el-button>
                </div>
                <div style="color: #999">当商品处于加购优惠和套装优惠时，批发将被隐藏。</div>
              </div>
              <div v-else style="color: #999">批发价只限定于相同价格的商品规格。</div>
            </el-form-item>
          </div>
        </div>

        <div class="product-panel">
          <h2 class="panel-title">运费</h2>
          <div class="panel-form">
            <el-form-item label="重量" prop="weight">
              <el-input v-model="productForm.weight" placeholder="请输入">
                <template #append>kg</template>
              </el-input>
            </el-form-item>
            <el-form-item label="包裹尺寸大小">
              <div class="flex-c">
                <el-input v-model="packageSizeckg[0]" placeholder="长">
                  <template #append>cm</template>
                </el-input>
                <Icon class="pl-8px pr-8px" icon="ep:close" />
                <el-input v-model="packageSizeckg[1]" placeholder="宽">
                  <template #append>cm</template>
                </el-input>
                <Icon class="pl-8px pr-8px" icon="ep:close" />
                <el-input v-model="packageSizeckg[2]" placeholder="高">
                  <template #append>cm</template>
                </el-input>
              </div>
            </el-form-item>
            <el-form-item label="危险物品">
              <el-radio-group v-model="productForm.dangerous" class="ml-4">
                <el-radio :value="false" :label="false">否</el-radio>
                <el-radio :value="true" :label="true">是的</el-radio>
              </el-radio-group>
            </el-form-item>

            <el-form-item label="运费">
              <el-descriptions direction="vertical" :column="1" border>
                <el-descriptions-item :label="item.name" v-for="(item, index) in freightList" :key="index">
                  <div class="flex-c-bet w-[100%]">
                    <div class="flex-c">
                      <p>{{ item.text }}</p>
                      <el-tag class="ml-20px" type="danger">Shopee物流服务</el-tag>
                    </div>
                    <div>
                      <el-switch v-model="item.open" />
                    </div>
                  </div>
                </el-descriptions-item>
              </el-descriptions>
            </el-form-item>
          </div>
        </div>


        <div class="product-panel">
          <h2 class="panel-title">其他</h2>
          <div class="panel-form">
            <el-form-item label="预购">
              <el-radio-group v-model="productForm.preorder" class="ml-4">
                <el-radio :value="false" :label="false">否</el-radio>
                <el-radio :value="true" :label="true">是</el-radio>
              </el-radio-group>
            </el-form-item>

            <el-form-item label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" v-if="productForm.preorder">
              我需要<el-input v-model="productForm.shippingDays" placeholder="请输入" size="large" type="number"
                style="width: 80px;" />出货天数（您可以填写7至
              30）
            </el-form-item>

            <el-form-item label="商品保存状态">
              <el-select v-model="productForm.productPreservation" placeholder="请选择" size="large" style="width: 300px;">
                <el-option label="全新" :value="1">全新</el-option>
                <el-option label="二手" :value="2">二手</el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="主商品货号">
              <el-input v-model="productForm.mainProduct" size="large" placeholder="请输入" style="width: 300px;" />
            </el-form-item>

            <el-form-item label="信用卡分期付款">
              <div>
                <el-radio-group v-model="productForm.hirePurchase" class="ml-4">
                  <el-radio :value="false" :label="false">否</el-radio>
                  <el-radio :value="true" :label="true">是</el-radio>
                </el-radio-group>
                <div class="img-bg w-[100%] mt-20px">
                  <div>当前允许的分期付款期限</div>
                  <!-- <el-checkbox-group v-model="checkList">
                    <el-checkbox label="3个月" value="1" />
                    <el-checkbox label="6个月" value="2" />
                    <el-checkbox label="12个月" value="3" />
                    <el-checkbox label="18个月" value="4" />
                    <el-checkbox label="24个月" value="5" />
                    <el-checkbox label="36个月" value="5" />
                  </el-checkbox-group> -->
                </div>
              </div>
            </el-form-item>
          </div>
        </div>

      </el-form>

      <el-affix position="bottom" :offset="20">
        <div class="product-panel mt-20px flex-end">
          <el-button type="primary" @click="topage">取消</el-button>
          <el-button type="primary" @click="submitForm(ruleFormRef, 1)">储存并下架</el-button>
          <el-button type="primary" color="#ee4d2d" @click="submitForm(ruleFormRef, 2)">储存并上架</el-button>
        </div>
      </el-affix>
    </div>

  </div>

  <categorySelect v-model:visiable="showDialog" v-model:categories="productForm.categoriesId"
    v-model:categoriesName="productForm.categoriesName" @change="categoriesChange" />
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElNotification, UploadProps, FormInstance, ElMessage } from 'element-plus'
import { Close, Delete } from '@element-plus/icons-vue'
import draggable from 'vuedraggable'
import { uploadImgs } from '@/api/B2B/attestation/index'
import categorySelect from "./components/categorySelect.vue"
import * as AliExpressApi from '@/api/shopee/product'
import { it } from 'node:test'

const { push } = useRouter()
const { query } = useRoute() // 查询参数

const checked1 = ref(false)

const wholesaleFlag = ref(true)


/** 初始化 **/
onMounted(async () => {
  if (query.id) {
    let data = await AliExpressApi.shopeeProductGet({ id: query.id });
    console.log(data)
    productForm.value = data;
    console.log(data.productCategory)
    if (data.productCategory == "耳机和耳麦" || data.productCategory == "消费电子 > 耳机和耳麦") {
      productForm.value.categoriesId = "21914";
    }
    if (data.productCategory == "移动电源" || data.productCategory == "消费电子 > 配件和零件 > 移动电源" || data.productCategory == "配件和零件 > 移动电源") {
      productForm.value.categoriesId = "21821";
    }
    if (data.productCategory == "平板电脑" || data.productCategory == "消费电子 > 计算机硬件和软件 > 平板电脑" || data.productCategory == "计算机硬件和软件 > 平板电脑") {
      productForm.value.categoriesId = "21904";
    }
    if (data.productCategory == "手机线" || data.productCategory == "消费电子 > 手机及配件 > 手机线" || data.productCategory == "手机及配件 > 手机线") {
      productForm.value.categoriesId = "21942";
    }


    packageSizeckg.value = productForm.value.packageSize.split(",");
    productForm.value.simType = data.simType.split(",");
    productForm.value.phoneCase = data.phoneCase.split(",");
    productForm.value.chargingCable = data.chargingCable.split(",");
    productForm.value.characteristics = data.characteristics.split(",");
    attribute.value = data.attribute ? JSON.parse(data.attribute) : {};
    // console.log(data.dangerous, parseInt(data.dangerous));
    // productForm.value.dangerous = parseInt(data.dangerous);


    // productForm.value.preorder = parseInt(data.preorder);
    productForm.value.productPreservation = parseInt(data.productPreservation);
    if (data.maxNum) zuigaogoumailiang.value = JSON.parse(data.maxNum);
    if (data.specifications) specsForm.value = JSON.parse(data.specifications);
    if (data.wholesale) wholesaleList.value = JSON.parse(data.wholesale);

    data.freight.split(",").forEach((element, index) => {
      freightList.value[index].open = JSON.parse(element);
    });
    console.log(freightList.value)
    // productForm.value.hirePurchase = parseInt(data.hirePurchase);
    console.log(data.productImg.split(","))
    fileList.value.push(...data.productImg.split(","))
    console.log(productForm.value.attribute)
    console.log(productForm.value)
  }
})

// 拖动部分
const drag = ref(false)
const showDialog = ref(false)
const checkImg = ref(false)
const packageSizeckg = ref(["", "", ""])

const freightList = ref([
  { name: 'Self Collection Point', text: 'Self Collection Point (SPX Express)(最大 12公斤)', disabled: false, open: false, value: '1' },
  { name: 'Doorstep Delivery', text: 'Doorstep Delivery', disabled: false, open: false, value: '2' },
  { name: 'Instant Delivery', text: 'Instant Delivery by ShopeeFood(最大 10公斤)', disabled: false, open: false, value: '3' },
  { name: 'Bulky Delivery', text: 'Bulky Delivery', disabled: false, open: false, value: '4' },
  { name: 'Economy Delivery (Mail Drop)', text: 'Economy Delivery (Mail Drop)', disabled: false, open: false, value: '5' },
  { name: 'Doorstep Delivery (Sea Shipping)', text: 'Doorstep Delivery (Sea Shipping)', disabled: false, open: false, value: '6' },
])

// 规格数据
const specsForm: any = ref([{
  name: '',
  list: [
    {
      img: '',
      value: '',
      price: '',
      num: 0,
      code: '',
      objList: []
    }
  ]
}])
const specsFormRules = ref([
  {
    validator: (rule: any, value: any, callback: any) => {
      console.log(specsForm.value[0].list)
      if (specsForm.value.length > 0) {
        let flags = specsForm.value[0].list[0].value && specsForm.value[0].name
        if (flags) {
          callback()
        } else {
          ElMessage.error('内容不能为空')
          callback(new Error('规格内容不能为空'))
        }
      } else {
        callback(new Error('规格最少一项'))
      }
    }, trigger: 'blur'
  }
])
const specsFormListRules = ref([
  {
    validator: (rule: any, value: any, callback: any) => {
      console.log(specsForm.value[0].list)
      if (specsForm.value.length > 0) {
        let flags = specsForm.value.map(itv => {
          return itv.list.every(ity => ity.code && ity.num && ity.price && ity.value)

        })

        if (flags.some(itk => !itk)) {
          callback(new Error('规格内容不能为空'))

        } else {
          callback()
        }
      } else {
        callback(new Error('规格最少一项'))
      }
    }, trigger: 'blur'
  }
])
// 批发数据
const wholesaleList: any = ref([])
// 最高购买量
const zuigaogoumailiang = ref(["", ""])
const ej_sc =ref([
  {value:'否'},
  {value:'是'}
])
const batteryCapacityLists = ref([
  { value: '无' },
  { value: '每份订单' },
  { value: '每一时段' }
])
const brandList = ref([
  { value: 'YANZ SHOKZ' },
  { value: 'Apple' },
  { value: 'Samsung' },
  { value: 'Huawei' },
  { value: 'Xiaomi' },
  { value: 'OPPO' },
  { value: 'YANZ ROLA' },
  { value: 'Vivo' },
  { value: 'OnePlus' },
  { value: 'Sony' },
  { value: 'Google' },
  { value: 'Nokia' },
  { value: 'LG' },
  { value: 'HTC' },
  { value: 'Motorola' },
  { value: 'YANZ Vipcase' }
]);
const batteryCapacityList = ref([
  { value: 'mAh' },
  { value: 'cell' },
  { value: 'Wh' }
])
const capacityList = ref([
  { value: '32GB', },
  { value: '64GB' },
  { value: '128GB' },
  { value: '256GB' },
  { value: '512GB' },
]);
const screenSizeList = ref([
  { value: '5.5inches' },
  { value: '5.8inches' },
  { value: '6inches' },
  { value: '6.4inches' },
]);
const cameraResolutionList = ref([
  { value: '3MP' },
  { value: '5MP' },
  { value: '8MP' },
  { value: '12MP' }
]);
const warrantyTypeList = ref([
  { value: '国际保固' },
  { value: '制造商保修' },
  { value: '供应商保修' },
  { value: '无保修' },
]);
const warrantyPeriodList = ref([
  { value: '1个月' },
  { value: '2个月' },
  { value: '3个月' },
  { value: '6个月' },
  { value: '12个月' },
  { value: '24个月' },
  { value: '3年' },
  { value: '5年' },
]);
const processorTypeList = ref([
  { value: 'Apple A12 Bionic' },
  { value: 'Apple A13 Bionic' },
  { value: 'Banana A13 Bionic' },
  { value: 'Dimensity 1000+' },
  { value: 'Snapdragon 865 Plus' },
  { value: 'Snapdragon 865' },
  { value: 'Exynos 990' },
  { value: 'Exynos 7885' },
  { value: 'Snapdragon 855' },
  { value: 'Snapdragon 855 Plus' }


])
const stateList = ref([
  { value: '翻新' },
  { value: '其他' },
]);
const ramList = ref([
  { value: '4GB' },
  { value: '6GB' },
  { value: '8GB' },
]);
const simMunList = ref([
  { value: '1' },
  { value: '2' },
  { value: '3' },
  { value: '4' },
  { value: '5' },
]);
const numberLensesList = ref([
  { value: '1' },
  { value: '2' },
  { value: '3' },
  { value: '>3' },
  { value: '无相机' },
]);
const telephoneCharacteristicsList = ref([
  { value: '可增加内存', disabled: false },
  { value: '指纹感应', disabled: false },
  { value: 'GPS', disabled: false },
  { value: 'NFC', disabled: false },
  { value: '触摸屏', disabled: false },
  { value: '放水', disabled: false },
  { value: 'Wifi', disabled: false },
])
const phoneTypeList = ref([
  { value: '智能电话' },
  { value: '功能电话' }
]);
const cellularList = ref([
  { value: 'GSM' },
  { value: 'CDMA/EVDO' },
  { value: 'LTE' },
  { value: 'HSPA' },
]);
const ej_cl =ref([
  {value:'金属'},
  {value:'塑料'},
  {value:'木制'},
  {value:'其他'},

])
const supportOperatingList = ref([
  { value: 'Chrome OS' },
  { value: 'BlackBerry' },
  { value: 'iOS' },
  { value: 'Linux' },
  { value: 'Mac OS X' },
  { value: '其他' },
  { value: 'Symbian' },
  { value: '通用' }
]);
const chargingCableList = ref([
  { value: 'Type C', disabled: false },
]);
const simTypeList = ref([
  { value: '微型', disabled: false },
  { value: 'Nano', disabled: false },
  { value: '标准', disabled: false },
]);
const flameproofList = ref([
  { value: '其他' },
]);
const phoneCaseTypeList = ref([
  { value: '翻壳', disabled: false },
  { value: '其他', disabled: false },
]);
const romList = ref([
  { value: '4GB' },
  { value: '6GB' },
  { value: '8GB' },
  { value: '12GB' },
  { value: '16GB' },
  { value: '24GB' },
  { value: '32GB' },
]);

const ej_pp = ref([
  { value: 'YANZ ROLA' },
  { value: 'NoBrand' },
  { value: 'ABKO' },
  { value: 'Dali' },
  { value: 'Danson' },
  { value: 'Camino' },
  { value: 'Galax' },
  { value: 'YANZ SHOKZ' },
  { value: 'Gaming Freak' },
  { value: 'YANZ Vipcase' },
  { value: 'Debra' },
  { value: 'Electro-Voice' },
  { value: 'Kaison' },
  { value: 'Denn' },
]);
const ej_zzlx =ref([
  { value: '需要组装' },
  { value: '不需要组装' }

])
const ej_lx = ref([
  { value: '骨传导式' },
  { value: '入耳式' },
  { value: '单边式贴耳式' },
  { value: '其他' },
  { value: '耳置式' },
]);
const ej_zl = ref([
  { value: '有线' },
  { value: '无线' },
]);
const ej_yxzy = ref([
  { value: '是' },
  { value: '否' },
]);
const ej_ydzy = ref([
  { value: '是' },
  { value: '否' },
]);
const ej_kppsb = ref([
  { value: '电话' },
  { value: '摩托车' },
  { value: '其他' },
  { value: '相机' },
  { value: '电脑&手拿电脑' },
]);
const ej_zgpl = ref([
  { value: '50000Hz' },
  { value: '20000Hz' },
  { value: '45000HZ' },
]);
const ej_zdpl = ref([
  { value: '45HZ' },
  { value: '90Hz' },
  { value: '50Hz' },
]);
const ej_lmd = ref([
  { value: '92dB' },
  { value: '90dB' },
  { value: '88dB' },
  { value: '86dB' },
]);
const ej_pj = ref([
  { value: '耳机扩音器' },
  { value: '音源线' },
  { value: '收纳盒' },
  { value: '音源分线头' },
  { value: '整线器' },
  { value: '耳垫' },
  { value: '替换耳塞' },
]);
const ej_gn = ref([
  { value: '音量控制' },
  { value: '内置麦克风' },
  { value: '降噪' },
  { value: '耐汗' },
  { value: '隔音' },
  { value: '遥控' },
]);
const ej_ljljzl = ref([
  { value: '蓝牙' },
  { value: 'AUX接口/耳机插孔' },
  { value: '启用NFC' },
]);

const cdb_rongliang = ref([
  { value: '<5000 mAh' },
  { value: '10001-20000mAh' },
  { value: '5000-10000mAh' },
  { value: '>20000mAh' },
]);
const cdb_tedian = ref([
  { value: '内置电线' },
  { value: '内置电话壳' },
  { value: '内置壁挂充电器' },
  { value: '快充' },
  { value: '多设备充电' },
  { value: '快充2.0' },
  { value: '快充3.0' },
  { value: '太阳能' },
]);
const cdb_lianjiekou = ref([
  { value: 'HDMI' },
  { value: '微型 USB' },
  { value: '迷你 USB' },
  { value: '其他' },
  { value: 'Type C' },
  { value: 'USB' },
  { value: 'VGA' },
]);

const pbdn_rongliang = ref([
  { value: '512GB' },
  { value: '256GB' },
  { value: '64GB' },
  { value: '32GB' },
  { value: '128GB' },
]);
const pbdn_chicun = ref([
  { value: '5.5inches' },
  { value: '5.8inches' },
  { value: '6inches' },
  { value: '6.3inches' },
]);
const pbdn_zxjjxd = ref([
  { value: '8MP' },
  { value: '12MP' },
  { value: '3MP' },
  { value: '5MP' },
]);

const cdx_zhonglei = ref([
  { value: '快充' },
  { value: '微型 USB' },
  { value: '其他' },
  { value: 'Type C' },
]);

const cdx_tedian = ref([
  { value: '防纠缠' },
  { value: '磁吸' },
]);

const cdx_changdu = ref([
  { value: '0.5m' },
  { value: '1m' },
  { value: '1.8m' },
  { value: '3m' },
]);
const cdx_hbn = ref([
  { value: 'Yes' },
  { value: 'No' },
]);

// changeDisabled
const changeDisabled = (val, type, list) => {
  if (productForm.value[type].length == 5) {
    list.forEach((item) => {
      if (!productForm.value[type].includes(item.value)) {
        item.disabled = true
      }
    })
  } else if (productForm.value[type].length > 5) {
    productForm.value[type].pop()
    ElNotification.warning({
      title: '最多只能选择5项',
    });
  } else {
    list.forEach((item) => {
      item.disabled = false
    })
  }
}

const fileList: any = ref([]);
const fileListMp4: any = ref([]);

// 图片选取和上传
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  // console.log(uploadFile)
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过5M',
    });
    return;
  }

  if (fileList.value && fileList.value.length >= 9) {
    ElNotification.warning({
      title: '最多只能上传9张产品图片',
    });
  } else {
    const res = await uploadImgs({ file: uploadFile.raw })
    console.log(res.data)
    fileList.value.push(res.data as never);
    console.log('fileList: ', fileList.value)
    productForm.value.productImg = fileList.value.join(',')
  }
};

// 视频选取和上传
const handleChangeMp4: UploadProps['onChange'] = async (uploadFile) => {
  // console.log(uploadFile)
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '视频大小不能超过5M',
    });
    return;
  }

  const res = await uploadImgs({ file: uploadFile.raw })
  console.log(res.data)
  fileListMp4.value.push(res.data as never);
  console.log('fileList: ', fileListMp4.value)
  productForm.value.productVideo = fileListMp4.value.join(',')
};

const delImage = (index) => {
  fileList.value.splice(index, 1)
  productForm.value.productImg = fileList.value.join(',')
}


// *******************************************规格部分
const uploadSpecs = async (uploadFile, index, index2) => {
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过5M',
    });
    return;
  }
  const res = await uploadImgs({ file: uploadFile.raw })
  specsForm.value[index].list[index2].img = res.data
}

// const delSpecs = (index) => {
//   specsForm.value.splice(index, 1)
// }

const specsAdd = () => {
  specsForm.value.push({
    name: '',
    list: [
      {
        img: '',
        value: '',
        price: '',
        num: '',
        code: '',
        objList: []
      }
    ]
  })
}


const attribute: any = ref({});
const price = ref("");
const nums = ref("");
const code = ref("");
const qbty = () => {

  specsForm.value.forEach(element => {
    element.list.forEach(element1 => {
      element1.objList.forEach(element2 => {
        element2.price = price.value;
        element2.num = nums.value;
        element2.code = code.value;
      });
      element1.price = price.value;
      element1.num = nums.value;
      element1.code = code.value;
    });
  });

  price.value = "";
  nums.value = "";
  code.value = "";
}

const specsInputAdd = (specs_index, index, num) => {
  if (index === num - 1) {
    // list最大长度为50
    if (specsForm.value[specs_index].list.length < 50) {
      if (specs_index == 0) {
        let obj: any = [];
        if (specsForm.value[1] && specsForm.value[1].list.length > 0) {
          for (let i = 0; i < specsForm.value[1].list.length - 1; i++) {
            obj.push({
              price: '',
              num: '',
              code: ''
            })
          }
        }
        specsForm.value[0].list.push({
          img: '',
          value: '',
          price: '',
          num: '',
          code: '',
          objList: obj
        })
      }

      if (specs_index == 1) {
        specsForm.value[1].list.push({
          img: '',
          value: '',
          price: '',
          num: '',
          code: '',
        })
        specsForm.value[0].list.forEach(item => {
          item.objList.push({
            price: '',
            num: '',
            code: ''
          })
        })
      }
    }
  }
}

const delSpecsInput = (specs_index, index) => {
  specsForm.value[specs_index].list.splice(index, 1)
  if (specs_index == 1) {
    specsForm.value[1].list.forEach(item => {
      item.objList.splice(index, 1)
    })
  }
}


const tableRowClassName = ({ row, rowIndex }) => {
  if (rowIndex === specsForm.value[0].list.length - 1) {
    return 'warning-row';
  }
  return '';
}

const specsPriceChange = (type) => {
  if (type === 1) {
    let flag = false;
    let price = null;
    specsForm.value[1].list.forEach((item, index) => {
      item.objList.forEach((item2, index2) => {
        if (index2 === 0) {
          price = item2.price
        } else {
          if (price !== item2.price) {
            flag = true
          }
        }
      });
    })
    if (flag && price != null && price !== '') {
      // wholesaleFlag.value = false
    }
  } else {
    let flag = false;
    let price = null;
    specsForm.value[0].list.forEach((item, index) => {
      if (index === 0) {
        price = item.price
      } else {
        if (price !== item.price) {
          flag = true
        }
      }
    })
    if (flag && price != null && price !== '') {
      // wholesaleFlag.value = false
    }
  }
}


const delSpecifications = (index) => {
  specsForm.value.splice(index, 1)
}
const draggableMove = (e, num) => {
  console.log(e.draggedContext.index)
  console.log(num)
  if (e.draggedContext.index == num) return false;
  return true;
}

const delWholesale = (scope) => {
  wholesaleList.value.splice(scope.$index, 1)
}
const addWholesale = () => {
  if (wholesaleList.value.length >= 5) {
    ElNotification.warning({
      title: '最多只能添加5个批发价格',
    });
    return;
  }
  wholesaleList.value.push({ numMin: '', numMax: '', price: '', code: '' })
}


const selectType = () => {
  showDialog.value = true
}

const rules = reactive({
  productImg: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productVideo: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productName: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productCategory: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productDescript: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  price: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  commodityNum: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  minNum: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  brand: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  freight: [{ required: true, message: 'Please input value', trigger: 'blur' }],
})
const ruleFormRef = ref<FormInstance>()
const storageCapacityValue = ref("");

const productForm = ref({
  id: "",
  productImg: '', // 基本资料
  productVideo: '',
  productName: '',
  categoriesId: '',
  productCategory: '',
  categoriesName: '',
  productDescript: '',

  attribute: '',

  brand: '', // 说明
  batteryCapacity: '',
  batteryCapacityUnit: '',
  storageCapacity: '',
  phoneCase: "",
  screenSize: '',
  cameraResolution: '',
  warrantyType: '',
  warrantyPeriod: '',
  iphoneState: '',
  phoneModel: '',
  type: '',
  ram: '',
  sim: '',
  numberOfLenses: '',
  characteristics: '',
  phoneType: '',
  operatingSystem: '',
  chargingCable: '',
  simType: '',
  size: '',
  mirrorsType: '',
  honeycomb: '',
  asin: '',

  rom: '', // 销售资料
  commodityNum: "",
  price: "",
  mainProduct: '',
  dangerous: false,
  preorder: false,
  shippingDays: 7,
  productPreservation: 1,
  hirePurchase: false,
  specifications: '',
  wholesale: "",

  maxNum: "",
  minNum: "",

  freight: "", // 运费
  weight: "",
  packageSize: '',

  status: 2,
})

const categoriesChange = (val) => {
  console.log(val.categories)

  productForm.value.categoriesId = val.categories
  productForm.value.categoriesName = val.categoriesName
  productForm.value.productCategory = val.categoriesName

}
// 计算商品数量总和
const totalCommodityNum = computed(() => {
  return specsForm.value.reduce((total, spec) => {
    return total + spec.list.reduce((specTotal, row) => {
      // 确保 num 是有效的数字，且 value 不为空，如果为空或无效则视为 0
      const num = Number(row.num) || 0;
      // 只有当 value 不为空时才累加
      return specTotal + (row.value ? num : 0);
    }, 0);
  }, 0);
});

// 监听商品数量总和的变化并更新表单
watch(specsForm, () => {
  productForm.value.commodityNum = totalCommodityNum.value;
}, { deep: true });

// 处理表格中商品数量的变化
const specsQuantityChange = () => {
  console.log('specsForm:', JSON.stringify(specsForm.value, null, 2));  // 输出 specsForm 的结构和数据
  productForm.value.commodityNum = totalCommodityNum.value;
  console.log('Total Commodity Num:', totalCommodityNum.value);
};

const submitForm = async (formEl: FormInstance | undefined, status) => {
  if (!formEl) return

  console.log(freightList)

  let freightArr = freightList.value.map(obj => obj.open);
  console.log(freightArr)

  const valid = await formEl.validate()
  if (!valid) {
    console.log('error submit!')
    ElMessage.error('请输入必填项')
    ElMessage({
      message: 'Please input value.',
      type: 'warning',
    })
    return
  }
  // console.log(fileList.value)

  productForm.value.specifications = JSON.stringify(specsForm.value)
  productForm.value.wholesale = JSON.stringify(wholesaleList.value)

  // productForm.value.specifications = specsForm[0].list.toString();
  productForm.value.packageSize = packageSizeckg.value.join(",");
  productForm.value.simType = productForm.value.simType.join(",");
  productForm.value.phoneCase = productForm.value.phoneCase.join(",");
  productForm.value.chargingCable = productForm.value.chargingCable.join(",");
  productForm.value.characteristics = productForm.value.characteristics.join(",");
  //productForm.value.productCategory = productForm.value.categoriesName.toString();
  productForm.value.status = status;
  productForm.value.freight = freightList.value.map(obj => obj.open).join(",");

  productForm.value.attribute = JSON.stringify(attribute.value);

  productForm.value.maxNum = JSON.stringify(zuigaogoumailiang.value);

  console.log(productForm.value)
  if (query.id) {
    productForm.value.id = query.id.toString();
    console.log(productForm.value)
    await AliExpressApi.shopeeProductUpdate(productForm.value);
  }
  else {
    await AliExpressApi.shopeeProductCreate(productForm.value);
  }
  ElMessage({
    message: 'submit success.',
    type: 'success',
  })

  push({
    path: "/shopee/goods/mine"
  })
}

const topage = () => {
  push({
    path: "/shopee/goods/mine"
  })
}

</script>

<style>
.el-table .warning-row {
  display: none;
}
</style>

<style scoped lang="less">
:deep(.el-upload--picture-card) {
  width: 80px;
  height: 80px;
  background-color: #fff;
}

:deep(.el-upload--picture-card:hover) {
  border-color: #ee4d2d;
  background-color: #f5ddd8;
}

:deep(.el-descriptions) {
  width: 100%;
}

.img-card34 {
  :deep(.el-upload--picture-card) {
    width: 80px;
    height: 106px;
    background-color: #fff;
  }
}

.specs-img-card {
  :deep(.el-upload--picture-card) {
    width: 30px;
    height: 30px;
    background-color: #fff;
  }
}

.flex-c-bet {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.flex-end {
  display: flex;
  justify-content: flex-end;
}

.w-full {
  width: auto;
  border: 1px dashed #b7b7b7;
  color: #ee4d2d;

  &:hover {
    border-color: #ee4d2d;
    background: #fceae6;
  }
}

.column-row {
  width: 100%;
  height: 60px;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid #e0e0e0;

  &:last-child {
    border-bottom: none;
  }
}

.column-row-bottom {
  border-bottom: 1px solid #e0e0e0;
  box-sizing: border-box;


  &:last-child {
    border-bottom: none;
  }

  &:nth-last-child(2) {
    border-bottom: none;
  }
}

.img-bg {
  background: #f6f6f6;
  border-radius: 4px;
  padding: 16px;
  position: relative;

  &+.img-bg {
    margin-top: 20px;
  }

  .del-btn {
    position: absolute;
    top: 0;
    right: 0;
    display: flex;
    width: 30px;
    height: 30px;
    cursor: pointer;
    align-items: center;
    justify-content: center;
  }
}

.flex-c {
  display: flex;
  align-items: center;
}

.content {
  min-width: 1400px;
  padding-bottom: 40px;
  background: #f6f6f6;
  padding-right: 20px;
  box-sizing: border-box;

  .product-side {
    position: fixed;
    width: 260px;
    padding-right: 16px;
    top: 82px;
    z-index: 10;
    background: #fff;
    -webkit-box-shadow: 0 1px 4px rgba(0, 0, 0, .12);
    box-shadow: 0 1px 4px rgba(0, 0, 0, .12);
    border-radius: 6px;

    .side-list {
      position: relative;

      &:after {
        content: ' ';
        position: absolute;
        top: 50%;
        transform: translateY(-50%);
        left: 32px;
        width: 1px;
        height: 85%;
        background: #e0e0e0;
        z-index: 2;
      }
    }

    .side-item {
      height: 34px;
      line-height: 34px;
      position: relative;
      -webkit-box-sizing: border-box;
      box-sizing: border-box;
      padding-left: 56px;
      list-style-type: none;
      font-size: 16px;
      color: #333;

      .item-icon {
        cursor: pointer;
        position: absolute;
        margin-left: -33px;
        margin-top: 10px;
        z-index: 1;
        display: flex;
        align-items: center;
        border: 2px solid #e0e0e0;
        border-radius: 50%;
        width: 15px;
        height: 15px;
        z-index: 3;
        background: #fff;
      }
    }
  }

  .product-main {
    margin-left: 300px;
  }

  .product-panel {
    overflow: hidden;
    padding: 24px 24px;
    background: #fff;
    -webkit-box-shadow: 0 1px 4px rgba(0, 0, 0, .12);
    box-shadow: 0 1px 4px rgba(0, 0, 0, .12);
    border-radius: 6px;

    &+.product-panel {
      margin-top: 15px;
    }

    .video-text {
      padding-left: 20px;
      color: #999;
      font-size: 12px;
      line-height: 14px;

      p {
        margin: 0;
      }
    }

    .panel-title {
      font-size: 20px;
      font-weight: 500;
      line-height: 22px;
      color: #333;
      margin: 0;
    }

    .panel-form {
      width: 85%;
      margin: 0 auto;
      margin-top: 20px;
    }

    .line {
      width: 100%;
      height: 1px;
      background: #e0e0e0;
      margin-top: 20px;
      margin-bottom: 20px;
    }

    .draggable-row {
      display: flex;
      flex-wrap: wrap;
      position: relative;
      box-sizing: border-box;

      .el-col:nth-child(odd) {
        padding-right: 15px;
      }

      .el-col:nth-child(even) {
        padding-left: 15px;
      }

      .el-col {
        margin-bottom: 20px;
      }
    }

    .check-text {
      padding-left: 8px;
      font-size: 14px;
      color: #999;
      line-height: 1.2;
    }

    .add-img,
    .imgs1 {
      width: 80px;
      height: 80px;
      cursor: pointer;
      color: #ee4d2d;
      display: flex;
      align-items: center;
      justify-content: center;
      flex-direction: column;

      span {
        display: block;
        margin: 0;
        line-height: 14px;
        font-size: 12px;
        text-align: center;
      }
    }

    .img-list {
      display: flex;

      .img-item {
        position: relative;
        display: inline-block;
        width: 80px;
        height: 80px;
        margin-right: 20px;
        border-radius: 4px;
        border: 1px solid #eee;

        .del-btn {
          position: absolute;
          top: 0;
          right: 0;
          display: flex;
          width: 30px;
          height: 30px;
          cursor: pointer;
          align-items: center;
          justify-content: center;
        }
      }
    }
  }
}
</style>