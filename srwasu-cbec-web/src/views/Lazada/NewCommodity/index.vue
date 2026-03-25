<template>
  <div class="page-container">
    <h3>新增商品</h3>
    <el-row :gutter="10">
      <el-col :span="20">
        <el-form
          :model="form"
          label-width="auto"
          label-position="top"
          :rules="rules"
          ref="ruleFormRef"
        >
          <div class="box">
            <h4>基本信息</h4>
            <el-form-item label="商品标题">
              <el-input v-model="form.productName" placeholder="例如:尼康数码相机" />
            </el-form-item>
            <!-- <el-form-item label="类别" prop="name">
                    <el-cascader v-model="form.product_category" :options="options" style="width: 100%;"/>
                  </el-form-item> -->
            <el-form-item label="类别">
              <el-input v-model="form.productCategory" readonly @click="selectType" />
            </el-form-item>
            <el-form-item label="商品图片">
              <div class="imgBG">
                <draggable
                  v-model="fileList"
                  @start="drag = true"
                  @end="drag = false"
                  animation="500"
                   class="flex"
                >
                  <!-- <template #item="{ element }"> -->
                  <div class="img-item flex" v-for="(item, index) in fileList" :key="index">
                    <div class="">
                      <img class="add-img" :src="item" alt="" />
                    </div>
                    <div class="del-btn" @click="delImage(index)">
                      <el-icon color="#bbb" :size="30">
                        <CircleCloseFilled />
                      </el-icon>
                    </div>
                  </div>
                  <!-- </template> -->
                </draggable>
                <el-upload
                  :show-file-list="false"
                  :on-change="handleChange"
                  :auto-upload="false"
                  multiple
                  accept=".jpg, .jpeg, .png"
                  list-type="picture-card"
                >
                  <div class="imgs1">
                    <Icon style icon="fa:image" />
                    <span>添加图片</span>
                    <!-- <span>({{ fileList.length }}/9)</span> -->
                  </div>
                </el-upload>
              </div>
            </el-form-item>
            <el-form-item label="买家营销图">
              <div class="imgBG">
                <draggable
                  v-model="fileShoperList"
                  @start="drag = true"
                  @end="drag = false"
                  animation="500"
                  class="flex"
                >
                  <div class="img-item" v-for="(item, index) in fileShoperList" :key="index">
                    <div class="">
                      <img class="add-img" :src="item" alt="" />
                    </div>
                    <div class="del-btn" @click="delShoperImage(index)">
                      <el-icon color="#bbb" :size="30">
                        <CircleCloseFilled />
                      </el-icon>
                    </div>
                  </div>
                </draggable>
                <el-upload
                  :show-file-list="false"
                  :on-change="handleShoperChange"
                  :auto-upload="false"
                  multiple
                  accept=".jpg, .jpeg, .png"
                  list-type="picture-card"
                >
                  <div class="imgs1">
                    <Icon style icon="fa:image" />
                    <span>添加图片</span>
                  </div>
                </el-upload>
              </div>
            </el-form-item>
            <el-form-item label="视频">
              <div class="imgBG">
                <el-upload
                  :show-file-list="false"
                  :on-change="handleChangeMp4"
                  :limit="1"
                  v-if="!form.productVideo"
                  :auto-upload="false"
                  accept=".mp4"
                  list-type="picture-card"
                   class="flex"
                >
                  <div class="imgs1">
                    <Icon icon="fa-solid:photo-video" />
                    <span>添加影片</span>
                  </div>
                </el-upload>
                <video width="100" v-if="form.productVideo" :src="form.productVideo"></video>
                <div class="video-text">
                  <p>大小：最大 30Mb, 像素不可超过 1280x1280px,</p>
                  <p>时长：10s-60s</p>
                  <p>格式：MP4</p>
                  <p
                    >注意：您可以在影片处理过程中上架此商品。一旦处理完成，影片将显示在商品页面。</p
                  >
                </div>
              </div>
            </el-form-item>
          </div>
          <div class="box" style="margin-top: 20px">
            <h4 class="hText">产品规格</h4>
            <!-- <p class="hTextUp">添加更多属性以提高搜索性</p> -->
            <div class="panel-form">
              <el-row :gutter="30">
                <el-col :span="12">
                  <el-form-item label="品牌" prop="brand">
                    <el-select
                      v-model="form.brand"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in brandList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电池容量">
                    <div style="display: flex; width: 100%">
                      <el-input v-model="form.batteryCapacity" placeholder="请输入" />
                      <el-select
                        v-model="storageCapacityValue"
                        placeholder="请选择"
                        class="w-[140px]"
                      >
                        <el-option
                          v-for="item in batteryCapacityList"
                          :key="item.value"
                          :label="item.value"
                          :value="item.value"
                        />
                      </el-select>
                    </div>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="存储容量">
                    <el-select
                      v-model="form.storageCapacity"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in capacityList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="屏幕尺寸">
                    <el-select
                      v-model="form.screenSize"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in screenSizeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="主相机解析度">
                    <el-select
                      v-model="form.cameraResolution"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in cameraResolutionList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="保修种类">
                    <el-select
                      v-model="form.warrantyType"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in warrantyTypeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="质保期限">
                    <el-select
                      v-model="form.warrantyPeriod"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in warrantyPeriodList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="状态">
                    <el-select
                      v-model="form.iphoneState"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in stateList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电话型号">
                    <el-input v-model="form.phoneModel" placeholder="请输入" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="处理器种类">
                    <el-select
                      v-model="form.type"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in processorTypeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="RAM">
                    <el-select
                      v-model="form.ram"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in ramList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="SIM卡插口数量">
                    <el-select
                      v-model="form.sim"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in simMunList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="镜头数量">
                    <el-select
                      v-model="form.numberOfLenses"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in numberLensesList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电话特点">
                    <el-select
                      v-model="form.characteristics"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                      multiple
                      @change="
                        changeDisabled($event, 'characteristics', telephoneCharacteristicsList)
                      "
                    >
                      <el-option
                        v-for="item in telephoneCharacteristicsList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                        :disabled="item.disabled"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电话种类">
                    <el-select
                      v-model="form.phoneType"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in phoneTypeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <!-- <el-col :span="12">
                <el-form-item label="蜂窝">
                  <el-select v-model="form.cunchu" placeholder="请选择" class="w-[100%]" allow-create filterable default-first-option>
                    <el-option v-for="item in cellularList" :key="item.value" :label="item.value" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col> -->
                <el-col :span="12">
                  <el-form-item label="支援作业系统">
                    <el-select
                      v-model="form.operatingSystem"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in supportOperatingList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="充电线种类">
                    <el-select
                      v-model="form.chargingCable"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                      multiple
                      @change="changeDisabled($event, 'chargingCable', chargingCableList)"
                    >
                      <el-option
                        v-for="item in chargingCableList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                        :disabled="item.disabled"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="SIM卡种类">
                    <el-select
                      v-model="form.simType"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                      multiple
                      @change="changeDisabled($event, 'simType', chargingCableList)"
                    >
                      <el-option
                        v-for="item in simTypeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                        :disabled="item.disabled"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <!-- <el-col :span="12">
                <el-form-item label="防爆镜种类">
                  <el-select v-model="form.chargingCable" placeholder="请选择" class="w-[100%]" allow-create filterable default-first-option>
                    <el-option v-for="item in flameproofList" :key="item.value" :label="item.value" :value="item.value" :disabled="item.disabled" />
                  </el-select>
                </el-form-item>
              </el-col> -->
                <el-col :span="12">
                  <el-form-item label="电话壳种类">
                    <el-select
                      v-model="form.phoneCase"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                      multiple
                      @change="changeDisabled($event, 'phoneCase', chargingCableList)"
                    >
                      <el-option
                        v-for="item in phoneCaseTypeList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                        :disabled="item.disabled"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="尺寸（长 x 宽 x 高）">
                    <el-input v-model="form.size" placeholder="请输入" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="ROM">
                    <el-select
                      v-model="form.rom"
                      placeholder="请选择"
                      class="w-[100%]"
                      allow-create
                      filterable
                      default-first-option
                    >
                      <el-option
                        v-for="item in romList"
                        :key="item.value"
                        :label="item.value"
                        :value="item.value"
                      />
                    </el-select>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </div>
          <el-dialog v-model="promotionPriceModel" title="特殊价格" width="500">
            <div> <el-input placeholder="$" v-model="form.promotionPrice" /></div>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="promotionPriceModel = false">取消</el-button>
                <el-button type="primary" @click="promotionPricePrimaryModel()"> 确认 </el-button>
              </div>
            </template>
          </el-dialog>
          <div class="box" style="margin-top: 20px">
            <h4 class="hText">价格，库存，及商品属性</h4>
            <p class="hTextUp">当产品具有不同的SKU（例如颜色和尺寸）时，请添加SKU</p>
            <div
              class="SkuBox"
              v-for="(item, index) in goodsList"
              :key="index"
              style="margin-top: 20px"
            >
              <p>{{ `商品属性${index + 1}` }}</p>
              <el-input v-model="item.label" @change="handlerGoods(index)"/>
              <p>属性选项</p>
              <div style="margin-top: 10px" v-for="(itc, i) in item.value" :key="i">
                <el-input
                  placeholder="请输入"
                  v-model="item.value[i]"
                  @input="handlerValue(index, i)"
                  @change="handlerAttr(index, i)"
                  style="width: 340px"
                />
              </div>
            </div>
            <el-button style="margin-top: 10px" @click="specsAdd" v-if="goodsList.length < 2"
              >添加SKU({{ goodsList.length }}/2)</el-button
            >
            <el-form-item label="价格及库存" style="margin-top: 20px">
              <el-table :data="specsForm" style="width: 100%" border>
                <el-table-column
                  :prop="item.label"
                  :label="item.label"
                  :key="index"
                  v-for="(item, index) in goodsList.filter((iitc) => iitc.label)"
                >
                  <template #default="{ row }">
                    <div v-if="index == 0">{{ row[item.label] }}</div>
                    <div v-else>
                      <div class="bottom-border" v-for="(ites, i) in row[item.label]" :key="i">{{ ites }}</div>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="Price" label="价格">
                  <template #default="{ row }">
                    <el-input placeholder="$" v-model="row.Price" />
                  </template>
                </el-table-column>
                <el-table-column prop="promotionPrice" label="促销价格">
                  <template #default="scope">
                    <el-button @click="promotionPriceBOx(scope)" v-if="!scope.row.promotionPrice">增加</el-button>
                    <el-popover placement="top-start" title="" :width="200" trigger="hover" v-else>
                      <el-icon @click="promotionPriceBOx(scope)"><EditPen /></el-icon>
                      <template #reference>
                        <span>{{ scope.row.promotionPrice }}</span>
                      </template>
                    </el-popover>
                    <!-- <span style="font-size: 12px;">促销价与价格的比率必须介于 0.20 和 1.00 之间</span>
                              <el-input placeholder="$" v-model="form.promotionPrice"/> -->
                  </template>
                </el-table-column>
                <el-table-column prop="inventory" label="库存">
                  <template #default="{ row }">
                    <el-input-number
                      v-model="row.inventory"
                      class="mx-4"
                      :min="1"
                      controls-position="right"
                      @change="handleChangenum"
                    />
                  </template>
                </el-table-column>
                <el-table-column prop="SellerSKU" label="SellerSKU">
                  <template #default="{ row }">
                    <el-input placeholder="卖家SKU" v-model="row.SellerSKU" />
                  </template>
                </el-table-column>
                <el-table-column prop="PriceState" label="商品状态">
                  <template #default="{ row }">
                    <el-switch v-model="row.statPriceStateus" />
                  </template>
                </el-table-column>
              </el-table>
            </el-form-item>
          </div>
          <div class="box" style="margin-top: 20px">
            <h4 class="hText">商品描述</h4>
            <p class="hTextUp">详细描述</p>
            <div class="editor-body">
              <TinymceEditor
                :value="form.productDescript"
                @update:value="updateContent"
                :toolbar="editorToolbar"
                ref="tinymceRef"
              />
            </div>
          </div>
          <div class="box" style="margin-top: 20px">
            <h4 class="hText">物流和保修</h4>
            <p class="hTextUp">切换以输入不同SKU的包装尺寸和重量</p>
            <el-switch v-model="form.value2" />
            <span style="font-size: 12px">如果每个变体具有不同的尺寸和重量，请打开</span>
            <el-form-item label="包装重量">
              <el-input v-model="form.weight" placeholder="请输入" style="width: 240px">
                <template #append>kg</template>
              </el-input>
              <!-- <el-select v-model="warry.unit" placeholder="kg" style="width: 240px">
                <el-option label="g" value="g" />
                <el-option label="kg" value="kg" />
              </el-select> -->
            </el-form-item>
            <el-form-item label="包裹尺寸(厘米)长*宽*高">
              <div class="flex-c">
                <el-input v-model="packageSizeckg[0]" placeholder="宽" style="width: 240px">
                  <template #append>cm</template>
                </el-input>
                <Icon class="pl-8px pr-8px" icon="ep:close" />
                <el-input v-model="packageSizeckg[1]" placeholder="长" style="width: 240px">
                  <template #append>cm</template>
                </el-input>
                <Icon class="pl-8px pr-8px" icon="ep:close" />
                <el-input v-model="packageSizeckg[2]" placeholder="高" style="width: 240px">
                  <template #append>cm</template>
                </el-input>
              </div>
            </el-form-item>
            <el-form-item label="危险品">
              <el-radio-group v-model="form.dangerous">
                <el-radio :label="0">无</el-radio>
                <el-radio :label="1">含有电池/易燃/液体</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="Warranty Type">
              <el-select
                v-model="warry.warrantytype"
                placeholder="请选择"
                size="large"
                style="width: 100%"
              >
                <el-option
                  v-for="item in warrantyTypeList"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="Warranty">
              <el-select
                v-model="warry.warrantyperiod"
                placeholder="请选择"
                size="large"
                style="width: 100%"
              >
                <el-option
                  v-for="item in warrantyPeriodList"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="Warranty Policy">
              <el-input v-model="form.warrantyPolicy" />
            </el-form-item>
          </div>
          <div class="box" style="margin-top: 20px">
            <el-button type="primary" @click="submitForm(ruleFormRef, 1)">发布</el-button>
          </div>
        </el-form>
      </el-col>
      <el-col :span="8">
        <!-- <div>右边</div> -->
      </el-col>
    </el-row>
  </div>
  <categorySelect
    v-model:visiable="showDialog"
    v-model:categories="form.categoriesId"
    v-model:categoriesName="form.categoriesName"
    @change="categoriesChange"
  />
</template>
<script lang="ts" setup>
import { EditPen } from '@element-plus/icons-vue'
import TinymceEditor from '@/components/TinymceEditor/index.vue'
import { uploadImgs } from '@/api/B2B/attestation/index'
import * as AliExpressApi from '@/api/lazada/commodity'
import categorySelect from '../../Shopee/products/components/categorySelect.vue'
const fileList = ref([])
const fileShoperList = ref([])
const fileListMp4 = ref([])
const attribute = ref('')
const num = ref()
const selectRow = ref()
const promotionPriceModel = ref(false)
const PriceStateMoney = ref(true)
const { push } = useRouter()
const { query } = useRoute()
const warry = reactive({
  unit: '',
  warrantytype: '',
  warrantyperiod: ''
})
const storageCapacityValue = ref('')
const form = ref({
  id: '',
  productImg: '', // 基本资料
  productVideo: '',
  productName: '',
  categoriesId: '',
  productCategory: '',
  categoriesName: '',
  productDescript: '',
  ProductStatus: true,
  price: '1200',
  commodityNum: '',
  warrantyPolicy: '',
  brand: '', // 说明
  batteryCapacity: '',
  storageCapacity: '',
  phoneCase: '',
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
  sellerSku: '',
  rom: '', // 销售资料
  mainProduct: '',
  dangerous: false,
  preorder: false,
  shippingDays: 7,
  productPreservation: 1,
  hirePurchase: false,
  specifications: '',
  wholesale: '',
  specialPrice: '',
  promotionPrice: '',
  maxNum: '',
  minNum: '',

  freight: '', // 运费
  weight: '',
  packageSize: '',

  status: 2
})
const packageSizeckg = ref(['', '', ''])
const showDialog = ref(false)
const radio1 = ref('0')
const checked1 = ref(false)
const rules = reactive<FormRules<RuleForm>>({
  productImg: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productVideo: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productName: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productCategory: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  productDescript: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  brand: [{ required: true, message: 'Please input value', trigger: 'blur' }],
  freight: [{ required: true, message: 'Please input value', trigger: 'blur' }]
})
const updateContent = (v: string) => {
  console.log(v)
  form.value.productDescript = v
}
const batteryCapacityLists = ref([{ value: '无' }, { value: '每份订单' }, { value: '每一时段' }])
const brandList = ref([
  { value: 'Apple' },
  { value: 'Samsung' },
  { value: 'Huawei' },
  { value: 'Xiaomi' },
  { value: 'OPPO' },
  { value: 'Vivo' },
  { value: 'OnePlus' },
  { value: 'Sony' },
  { value: 'Google' },
  { value: 'Nokia' },
  { value: 'LG' },
  { value: 'HTC' },
  { value: 'Motorola' },
  { value: 'BlackBerry' }
])
const batteryCapacityList = ref([{ value: 'mAh' }, { value: 'cell' }, { value: 'Wh' }])
const capacityList = ref([
  { value: '32GB' },
  { value: '64GB' },
  { value: '128GB' },
  { value: '256GB' },
  { value: '512GB' }
])
const screenSizeList = ref([
  { value: '5.5inches' },
  { value: '5.8inches' },
  { value: '6inches' },
  { value: '6.4inches' }
])
const cameraResolutionList = ref([
  { value: '3MP' },
  { value: '5MP' },
  { value: '8MP' },
  { value: '12MP' }
])
const warrantyTypeList = ref([
  { value: '国际保固' },
  { value: '制造商保修' },
  { value: '供应商保修' },
  { value: '无保修' }
])
const warrantyPeriodList = ref([
  { value: '1个月' },
  { value: '2个月' },
  { value: '3个月' },
  { value: '6个月' },
  { value: '12个月' },
  { value: '24个月' },
  { value: '3年' },
  { value: '5年' }
])
const processorTypeList = ref([
  { value: 'Apple A13 Bionic' },
  { value: 'Snapdragon 865 Plus' },
  { value: 'Snapdragon 865' },
  { value: 'Exynos 990' },
  { value: 'Exynos 7885' },
  { value: 'Dimensity 1000+' },
  { value: 'Snapdragon 855' },
  { value: 'Snapdragon 855 Plus' },
  { value: 'Apple A12 Bionic' }
])
const stateList = ref([{ value: '翻新' }, { value: '其他' }])
const ramList = ref([{ value: '4GB' }, { value: '6GB' }, { value: '8GB' }])
const simMunList = ref([{ value: '1' }, { value: '2' }, { value: '3' }])
const numberLensesList = ref([
  { value: '1' },
  { value: '2' },
  { value: '3' },
  { value: '>3' },
  { value: '无相机' }
])
const telephoneCharacteristicsList = ref([
  { value: '可增加内存', disabled: false },
  { value: '指纹感应', disabled: false },
  { value: 'GPS', disabled: false },
  { value: 'NFC', disabled: false },
  { value: '触摸屏', disabled: false },
  { value: '放水', disabled: false },
  { value: 'Wifi', disabled: false }
])
const phoneTypeList = ref([{ value: '智能电话' }, { value: '功能电话' }])
// const cellularList = ref([
//   { value: 'GSM' },
//   { value: 'CDMA/EVDO' },
//   { value: 'LTE' },
//   { value: 'HSPA' },
// ]);
const supportOperatingList = ref([
  { value: 'Chrome OS' },
  { value: 'BlackBerry' },
  { value: 'iOS' },
  { value: 'Linux' },
  { value: 'Mac OS X' },
  { value: '其他' },
  { value: 'Symbian' },
  { value: '通用' }
])
const chargingCableList = ref([{ value: 'Type-C', disabled: false }])
const simTypeList = ref([
  { value: '微型', disabled: false },
  { value: 'Nano', disabled: false },
  { value: '标准', disabled: false }
])
// const flameproofList = ref([
//   { value: '其他' },
// ]);
const phoneCaseTypeList = ref([
  { value: '翻壳', disabled: false },
  { value: '其他', disabled: false }
])
const romList = ref([
  { value: '4GB' },
  { value: '6GB' },
  { value: '8GB' },
  { value: '12GB' },
  { value: '16GB' },
  { value: '24GB' },
  { value: '32GB' }
])
const goodsList = ref([
  {
    label: '',
    value: ['']
  }
])
const specsForm = ref([
  {
    Price: '',
    SpecialPrice: '',
    inventory: '',
    SellerSKU: '',
    PriceState: ''
  }
])
const specsAdd = () => {
  goodsList.value.push({
    label: '',
    value: ['']
  })
}
const handlerAttr = (index, i) => {
  if (goodsList.value[index].value[i]) {
    if (!goodsList.value[index].value[i + 1]) {
      goodsList.value[index].value.push('')
    }
  } else {
    if (i != 0) {
      goodsList.value[index].value.splice(i, 1)
    }
  }
}
const handlerGoods = (index)=>{
 let labelArr = goodsList.value.map(itc => itc.label)
  if(labelArr[0] && labelArr[1] && labelArr[0] == labelArr[1]){
    goodsList.value[index].label = ''
    ElMessage.error('商品属性不能重复')
  }
}

const handlerValue = (index, i) => {
  if (goodsList.value[index].value[i]) {
    let arr = []
    goodsList.value.map((itc, indec) => {
      itc.value.map((itn) => {
        if (itn) {
          if (indec == 0) {
            arr.push({
              [itc.label]: itn,
              Price: '',
              SpecialPrice: '',
              inventory: '',
              SellerSKU: '',
              PriceState: false
            })
          } else {
            arr.map((itu) => {
              itu[itc.label] = itc.value
            })
          }
        }
      })
    })

    specsForm.value = arr
  }
}
const promotionPriceBOx = (record) => {
  selectRow.value = record
  promotionPriceModel.value = true
}
const promotionPricePrimaryModel = () => {
  if (form.value.promotionPrice) {
    specsForm.value[selectRow.value.$index].promotionPrice = form.value.promotionPrice
    promotionPriceModel.value = false

  }else{
    ElMessage.error('请先输入价格')

  }
  // if (form.value.promotionPrice > form.value.specialPrice) {
  //   ElMessage.error('特价与价格的比率必须介于 0.20 和 1.00 之间')
  // } else {
  //   PriceStateMoney.value = false
  //   promotionPriceModel.value = false
  // }
}
const tinymceRef = ref<any>(null)
onMounted(async () => {
  if (query.id) {
    let res = await AliExpressApi.lazadaget({ id: query.id })
    form.value = res
    if (res.productCategory == '耳机') {
      productForm.value.categoriesId = '21914'
    }
    if (res.productCategory == '充电宝') {
      productForm.value.categoriesId = '21821'
    }
    if (res.productCategory == '平板电脑') {
      productForm.value.categoriesId = '21904'
    }
    if (res.productCategory == '充电线') {
      productForm.value.categoriesId = '21814'
    }
    PriceStateMoney.value = false
    packageSizeckg.value = form.value.packageSize.split(',')
    form.value.simType = res.simType.split(',')
    form.value.phoneCase = res.phoneCase.split(',')
    form.value.chargingCable = res.chargingCable.split(',')
    form.value.characteristics = res.characteristics.split(',')
    attribute.value = res.attribute ? JSON.parse(res.attribute) : {}
    fileList.value.push(...res.productImg.split(','))
    fileShoperList.value.push(...res.productShoperImg.split(','))
  }
  // fileList.value.push(data.productImg)
})
const selectType = () => {
  showDialog.value = true
}

const handleChangenum = () => {}
const categoriesChange = (val) => {
  console.log(val)
  form.value.categoriesId = val.categories
  form.value.categoriesName = val.categoriesName
  form.value.productCategory = val.categoriesName
}
// 视频选取和上传
const handleChangeMp4: UploadProps['onChange'] = async (uploadFile) => {
  // console.log(uploadFile)
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '视频大小不能超过5M'
    })
    return
  }

  const res = await uploadImgs({ file: uploadFile.raw })
  console.log(res.data)
  fileListMp4.value.push(res.data as never)
  console.log('fileList: ', fileListMp4.value)
  form.value.productVideo = fileListMp4.value.join(',')
}
// 图片选取和上传
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  // console.log(uploadFile)
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过5M'
    })
    return
  }

  if (fileList.value && fileList.value.length >= 9) {
    ElNotification.warning({
      title: '最多只能上传9张产品图片'
    })
  } else {
    const res = await uploadImgs({ file: uploadFile.raw })
    console.log(res.data)
    fileList.value.push(res.data as never)
    console.log('fileList: ', fileList.value)
    form.value.productImg = fileList.value.join(',')
  }
}
//营销图上传
const handleShoperChange: UploadProps['onChange'] = async (uploadFile) => {
  // console.log(uploadFile)
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过5M'
    })
    return
  }

  if (fileShoperList.value && fileShoperList.value.length >= 9) {
    ElNotification.warning({
      title: '最多只能上传9张产品图片'
    })
  } else {
    const res = await uploadImgs({ file: uploadFile.raw })
    console.log(res.data)
    fileShoperList.value.push(res.data as never)
    console.log('fileShoperList: ', fileShoperList.value)
    form.value.productShoperImg = fileShoperList.value.join(',')
  }
}
const delImage = (index) => {
  fileList.value.splice(index, 1)
  form.value.productImg = fileList.value.join(',')
}
const delShoperImage = (index) => {
  fileShoperList.value.splice(index, 1)
  form.value.productShoperImg = fileShoperList.value.join(',')
}
const submitForm = async (formEl: FormInstance | undefined, status) => {
  // // if (!formEl) return
  // // const valid = await formEl.validate()
  // // if (!valid) {
  // //   console.log('error submit!')
  // //   ElMessage({
  // //     message: 'Please input value.',
  // //     type: 'warning',
  // //   })
  // //   return
  // // }
  form.value.simType = form.value.simType.join(',')
  form.value.phoneCase = form.value.phoneCase.join(',')
  form.value.chargingCable = form.value.chargingCable.join(',')
  form.value.characteristics = form.value.characteristics.join(',')
  form.value.packageSize = packageSizeckg.value.join(',')
  form.value.status = 2
  if (query.id) {
    form.value.id = query.id.toString()
    await AliExpressApi.lazadaUpdate(form.value)
  } else {
    await AliExpressApi.lazadaCreate(form.value)
  }
  ElMessage({
    message: 'submit success.',
    type: 'success'
  })
  push({
    path: '/lazada/lazadaorder/index'
  })
}
</script>
<style scoped lang="less">
.page-container {
  max-width: 1800px;
  width: 100%;
  margin: 0 auto;
}

.box {
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
.imgBG {
  width: 100%;
  background: #f5f8fd;
  display: flex;
}
.editor-body {
  width: 100%;
}
.add-img,
.imgs1 {
  width: 140px;
  height: 148px;
  cursor: pointer;
  color: #237edd;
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
.video-text {
  padding-left: 20px;
  padding-top: 50px;
  color: #999;
  font-size: 12px;
  line-height: 14px;

  p {
    margin: 0;
  }
}
.hText {
  margin-bottom: 0;
}
.hTextUp {
  font-size: 14px;
  margin-top: 0;
  color: #999;
}
.SkuBox {
  width: 100%;
  background: #f5f8fe;
  border-radius: 8px;
  padding: 20px;
}
.flex-c-bet {
  display: flex;
  justify-content: space-between;
  align-items: center;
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
.panel-form {
  width: 95%;
  margin: 0 auto;
  margin-top: 20px;
}
</style>
