<template>
  <div class="page-container">
    <div class="commodity-create-page">
      <div class="header">
        <div class="left">
          <router-link to="/ozonProduct/commodityAdd" class="breadcrumb"> 添加商品 </router-link>
          <div class="title-row">
            <h1 class="title">商品创建</h1>
            <a href="#" class="help-link">如何创建商品变体</a>
          </div>
        </div>
      </div>

      <div class="steps">
        <div v-for="step in steps" :key="step.number" class="step" :class="{ active: currentStep === step.number }"
          @click="handleStepClick(step.number)">
          <span class="step-number">{{ step.number }}</span>
          {{ step.label }}
        </div>
      </div>

      <div class="content">
        <div v-if="currentStep === 1" class="main-section">
          <div class="form-section">
            <h2 class="section-title">商品信息</h2>

            <div class="form-item">
              <OzonCustomInput v-model="products.name" label="名称" />
            </div>
            <div class="form-item">
              <OzonCustomCascader v-model="products.categoryId" label="请选择分类" :options="categoryList" required
                @get-selected="getCategorySelected" error-message="请选择分类" />
            </div>

            <div class="variants-section">
              <div class="variant-card">
                <div class="variant-content">
                  <h3>创建一个变体</h3>
                  <p>一切如常：您将在个人中心中看到一个商品以及相关的商品卡片</p>
                </div>
              </div>

              <div class="variant-card active">
                <div class="variant-content">
                  <h3>创建多个变体</h3>
                  <p>您将在个人中心中看到几个类似的商品，它们将在Ozon网站上合并至一张商品卡片</p>
                </div>
              </div>
            </div>

            <div class="features-section">
              <h2 class="section-title">特征</h2>

              <div class="form-item">
                <OzonCustomDrop v-model="products.brandId" label="品牌" error-message="请选择品牌" :options="brandList" />
              </div>
              <div class="form-item">
                <OzonCustomInput v-model="products.origin" label="原产地" />
              </div>
              <div class="form-item">
                <OzonCustomInput v-model="products.info" label="简介" />
              </div>

              <div class="form-item" v-for="(item, index) in products.description.property" :key="index">
                <OzonCustomInput v-model="products.property[item]" :label="item" />
              </div>
            </div>
          </div>

          <div class="footer-buttons">
            <div class="left-buttons">
              <el-button class="cancel-btn">取消</el-button>
              <el-button class="more-btn">填写更多</el-button>
            </div>
            <el-button type="primary" class="next-btn" @click="currentStep = 2">下一步</el-button>
          </div>
        </div>

        <div v-if="currentStep === 2" class="main-section full-width">
          <div class="form-section features-section">
            <h2 class="section-title">可变特征</h2>
            <div class="tip-text">请指出商品的哪些参数不同，至少一个特征应有多个值——买家将可以根据它们来在卡片中选择变体。</div>

            <div class="features-content">
              <div v-for="(item, index) in products.description.variantProperty" :key="index" class="feature-item">
                <div class="feature-header">
                  <span class="feature-title">{{ item }}<el-icon class="info-icon">
                      <InfoFilled />
                    </el-icon></span>
                </div>
                <div class="feature-variants">
                  <div class="feature-variant" v-for="(property, index1) in products.variantPropertyValue[item]"
                    :key="index1">
                    <!-- <div class="form-item" v-if="products.description.variantPropertyList[item].length > 0">
                      <OzonCustomDrop
v-model="products.variantPropertyValue[item][index1]" :label="item" required
                        :error-message="`请输入${item}`" :options="products.description.variantPropertyList[item]" />
                    </div> -->
                    <div class="form-item">
                      <OzonCustomInput v-model="products.variantPropertyValue[item][index1]" :label="item" required
                        :error-message="`请输入${item}`" />
                    </div>
                    <el-button v-if="products.variantPropertyValue[item].length > 1" class="delete-btn"
                      @click="handleDeleteFeature(item, index1)">
                      <el-icon>
                        <Delete />
                      </el-icon>
                    </el-button>
                  </div>
                </div>
                <div class="add-feature">
                  <el-button class="add-btn" type="primary" plain @click="handleAddFeature(item)">添加变体</el-button>
                </div>
              </div>
            </div>
          </div>

          <div class="footer-buttons">
            <div class="left-buttons">
              <el-button class="cancel-btn" @click="currentStep = 1">返回</el-button>
            </div>
            <el-button type="primary" class="next-btn" @click="currentStep = 3">下一步</el-button>
          </div>
        </div>

        <div v-if="currentStep === 3" class="main-section full-width">
          <div class="form-section features-section">
            <h2 class="section-title">变体表格</h2>
            <div class="tip-text">我们先将其作为单独商品添加，接下来再合并为一张卡片。</div>
            <div class="tip-text">点击批量填写,可同时填写一列的所有数据<a href="#" class="link">如何填写表格</a></div>

            <div class="variants-table">
              <div class="table-header">
                <div class="header-tabs">
                  <div v-for="tab in tabs" :key="tab.key" class="tab-item" :class="{
                    active: activeTab === tab.key,
                    disabled: tab.key === 'duplicate' || tab.key === 'error'
                  }" @click="handleTabClick(tab.key)">
                    {{ tab.label }}
                    <span class="count" :class="{ error: tab.key === 'error' && tab.count > 0 }">
                      {{ tab.count }}
                    </span>
                  </div>
                </div>
              </div>

              <div class="table-content" :class="{ 'all-selected': isAllSelected }">
                <el-table :data="filteredVariantsData" border style="width: 100%">
                  <!-- 序号列 -->
                  <el-table-column type="index" label="序号" width="60" fixed="left" />

                  <!-- 动态列 - 修改为完全只读 -->
                  <el-table-column v-for="(column, index) in tableColumns" :key="index" :label="column.label"
                    :prop="column.prop" :width="column.width" :fixed="column.fixed || false">
                    <template #header="">
                      <div class="custom-header">
                        <div>{{ column.label }}</div>
                        <el-button v-if="column.batchEdit" class="batch-btn" @click="handleBatchEdit(column)">
                          批量填写
                        </el-button>
                      </div>
                    </template>
                    <template #default="scope">
                      <!-- 完全只读模式，不允许任何形式的编辑 -->
                      <div class="cell-content">
                        <el-input v-model="scope.row[column.prop]" size="small"
                          :placeholder="column.placeholder || '请输入'" clearable />
                      </div>
                    </template>
                  </el-table-column>

                  <!-- 照片列 - 保持可编辑状态 -->
                  <el-table-column label="照片" prop="imgUrl" width="200">
                    <template #header>
                      <div class="custom-header">
                        <div>照片</div>
                        <el-button class="batch-btn" @click="handleBatchMedia('photo')">
                          批量填写
                        </el-button>
                      </div>
                    </template>
                    <template #default="scope">
                      <div class="media-preview" @click="handleUploadPhoto(scope.row)">
                        <img v-if="scope.row.imgUrl && scope.row.imgUrl.length > 0" :src="scope.row.imgUrl[0]"
                          class="preview-image" />
                        <img v-else src="@/assets/imgs/ozon/upload-image.png" class="upload-icon" />
                      </div>
                    </template>
                  </el-table-column>

                  <!-- 颜色样本列 - 保持可编辑状态 -->
                  <el-table-column label="颜色样本" prop="colorSample" width="200">
                    <template #header>
                      <div class="custom-header">
                        <div>颜色样本</div>
                        <el-button class="batch-btn" @click="handleBatchMedia('colorSample')">
                          批量填写
                        </el-button>
                      </div>
                    </template>
                    <template #default="scope">
                      <div class="media-preview" @click="handleUploadColorSample(scope.row)">
                        <img v-if="scope.row.colorSample" :src="scope.row.colorSample" class="preview-image" />
                        <img v-else src="@/assets/imgs/ozon/upload-image.png" class="upload-icon" />
                      </div>
                    </template>
                  </el-table-column>

                  <!-- 操作列 -->
                  <el-table-column label="" width="100" fixed="right" text-align="center">
                    <template #default="scope">
                      <template v-if="scope.row.status === 'normal'">
                        <el-button link type="primary" @click="handleDeleteVariant(scope.row)">删除</el-button>
                      </template>
                      <template v-else>
                        <el-button link type="primary" @click="handleRestore(scope.row)">恢复</el-button>
                      </template>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>

          <div class="footer-buttons">
            <div class="left-buttons">
              <el-button class="cancel-btn" @click="currentStep = 2">返回</el-button>
            </div>
            <el-button type="primary" class="next-btn" @click="currentStep = 4">下一步</el-button>
          </div>
        </div>

        <div v-if="currentStep === 4" class="main-section full-width">
          <div class="preview-section">
            <h2 class="section-title">商品预览</h2>

            <!-- 基本信息 -->
            <div class="preview-block">
              <h3 class="block-title">基本信息</h3>
              <div class="preview-content">
                <div class="preview-item">
                  <span class="label">名称：</span>
                  <span class="value">{{ products.name }}</span>
                </div>
                <div class="preview-item">
                  <span class="label">简介：</span>
                  <span class="value">{{ products.info }}</span>
                </div>
                <!-- 商品属性 -->
                <div v-for="(value, key) in products.property" :key="key" class="preview-item">
                  <span class="label">{{ key }}：</span>
                  <span class="value">{{ value }}</span>
                </div>
              </div>
            </div>

            <!-- 变体数据 -->
            <div v-for="(detail, index) in products.details.filter((item) => item.status === 'normal')" :key="detail.id"
              class="preview-block variant-block">
              <h3 class="block-title">变体数据-{{ index + 1 }}</h3>

              <!-- 变体特征 -->
              <div class="preview-group">
                <h4 class="group-title">变体特征</h4>
                <div class="preview-content">
                  <div v-for="(feature, fIndex) in products.description.variantProperty" :key="feature"
                    class="preview-item">
                    <span class="label">{{ feature }}：</span>
                    <span class="value">{{ detail.feature[fIndex] }}</span>
                  </div>
                </div>
              </div>

              <!-- 变体表格信息 -->
              <div class="preview-group">
                <h4 class="group-title">基础信息</h4>
                <div class="preview-content">
                  <div class="preview-item">
                    <span class="label">货号：</span>
                    <span class="value">{{ detail.code }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">条形码：</span>
                    <span class="value">{{ detail.barCode }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">价格：</span>
                    <span class="value">{{ detail.price }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">折扣前价格：</span>
                    <span class="value">{{ detail.originalPrice }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">包装尺寸：</span>
                    <span class="value">{{ detail.volume }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">商品尺寸：</span>
                    <span class="value">{{ detail.frontVolume }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">毛重：</span>
                    <span class="value">{{ detail.frontWeight }}</span>
                  </div>
                  <div class="preview-item">
                    <span class="label">包装后重量：</span>
                    <span class="value">{{ detail.weight }}</span>
                  </div>
                </div>
              </div>

              <!-- 媒体信息 -->
              <div class="preview-group">
                <h4 class="group-title">媒体信息</h4>
                <div class="preview-content">
                  <div class="media-grid">
                    <!-- 照片 -->
                    <div class="media-item" v-if="detail.imgUrl && detail.imgUrl.length > 0">
                      <div class="media-label">照片</div>
                      <div class="media-images">
                        <img v-for="(url, imgIndex) in detail.imgUrl" :key="imgIndex" :src="url" alt="商品照片" />
                      </div>
                    </div>

                    <!-- 颜色样本 -->
                    <div class="media-item" v-if="detail.colorSample">
                      <div class="media-label">颜色样本</div>
                      <div class="media-images">
                        <img :src="detail.colorSample" alt="颜色样本" />
                      </div>
                    </div>

                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="footer-buttons">
            <div class="left-buttons">
              <el-button class="cancel-btn" @click="currentStep = 3">返回</el-button>
            </div>
            <el-button type="primary" class="next-btn" @click="handleSubmit">提交</el-button>
          </div>
        </div>

        <div v-if="currentStep === 1" class="info-section">
          <div class="info-header">
            <h2>Ozon上的名称显示</h2>
            <el-icon class="info-icon">
              <InfoFilled />
            </el-icon>
          </div>
          <div class="info-content">
            <div class="info-item">
              <div class="info-title">买家将看到什么</div>
              <el-icon class="expand-icon">
                <ArrowDown />
              </el-icon>
            </div>
            <div class="info-item">
              <div class="info-title">如何选择名称</div>
              <el-icon class="expand-icon">
                <ArrowDown />
              </el-icon>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
  <!-- 批量填写弹窗 -->
  <el-dialog v-model="batchDialogVisible" :title="`批量填写${currentColumn?.label}`" width="500px">
    <div class="batch-form">
      <OzonCustomInput v-model="batchValue" :label="currentColumn?.label || ''" :required="currentColumn?.required" />
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="batchDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleBatchConfirm"> 适用于所有 </el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 媒体批量上传弹窗 -->
  <el-dialog v-model="mediaDialogVisible" :title="`适用于所有商品的媒体`" width="800px" class="media-dialog">
    <div class="media-tabs">
      <div v-for="tab in mediaTabs" :key="tab.key" class="media-tab-item"
        :class="{ active: activeMediaTab === tab.key }" @click="activeMediaTab = tab.key">
        {{ tab.label }}
      </div>
    </div>

    <div class="media-content">
      <div class="media-header">
        上传{{
          activeMediaTab === 'photo'
            ? '照片'
            : activeMediaTab === 'colorSample'
              ? '颜色样本'
              : ''
        }}
      </div>
      <!-- 通用上传区域 -->
      <div class="upload-area" @click="triggerUpload" @drop.prevent="handleDrop" @dragover.prevent>
        <input ref="fileInput" type="file" multiple :accept="activeMediaTab === 'video' || activeMediaTab === 'videoCover' ? 'video/*' : 'image/*'
          " style="display: none" @change="handleFileChange" />
        <div class="upload-tip">
          <el-icon>
            <Upload />
          </el-icon>
          <div>请选择文件或将其拖文件到此区域</div>
          <div class="sub-tip">
            {{
              activeMediaTab === 'video'
                ? '格式：MP4, MOV. 大小：不大于 100 MB'
                : '格式：JPEG, JPG, PNG, HEIC, WEBP. 大小：不大于 10 MB'
            }}
          </div>
        </div>
      </div>
      <!-- 照片上传内容 -->
      <template v-if="activeMediaTab === 'photo'">
        <div class="tip-text">请挑选高质量的图片，从各个角度展示您的商品——这将有助于更便捷的商品与众不同。</div>
        <div class="image-preview-area">
          <div class="image-grid">
            <div v-for="(image, index) in previewImages" :key="index" class="image-item">
              <img :src="image.url" alt="preview" />
              <div class="image-actions">
                <el-icon class="delete-icon" @click="handleRemoveImage(index)">
                  <Delete />
                </el-icon>
              </div>
            </div>
            <!-- 空白占位图 -->
            <div v-for="i in 30 - previewImages.length" :key="`empty-${i}`" class="image-item empty">
              <div class="empty-placeholder"></div>
            </div>
          </div>
        </div>
      </template>



      <!-- 颜色样本上传内容 -->
      <template v-else-if="activeMediaTab === 'colorSample'">
        <div class="tip-text">请上传商品的颜色样本图片，帮助买家更好地了解商品颜色。</div>
        <div class="image-preview-area">
          <div class="image-grid">
            <!-- 修改为显示已上传的颜色样本 -->
            <div v-if="previewColorSample.length > 0" class="image-item">
              <img :src="previewColorSample[0].url" alt="color sample" />
              <div class="image-actions">
                <el-icon class="delete-icon" @click="handleRemoveColorSample()">
                  <Delete />
                </el-icon>
              </div>
            </div>
            <!-- 空白占位图 -->
            <div v-else class="image-item empty">
              <div class="empty-placeholder"></div>
            </div>
          </div>
        </div>
      </template>


    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="mediaDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleBatchMediaConfirm">
          {{ isFromHeader ? '适用于所有' : '适用当前' }}
        </el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 添加删除确认弹窗 -->
  <el-dialog v-model="deleteDialogVisible" title="删除确认" width="400px" class="delete-dialog">
    <div class="delete-content">
      <el-icon class="warning-icon">
        <Warning />
      </el-icon>
      <p class="delete-text">确定要删除该商品吗？</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="deleteDialogVisible = false">取消</el-button>
        <el-button type="danger" @click="confirmDelete"> 确认删除 </el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 上传状态提示组件 -->
  <el-dialog v-model="uploadStatusDialogVisible" title="上传状态" width="300px" class="upload-status-dialog">
    <div class="upload-status-content">
      <div class="status-icon">
        <el-icon v-if="uploadStatus === 'idle'" size="large">
          <Loading />
        </el-icon>
        <el-icon v-else-if="uploadStatus === 'uploading'" size="large">
          <Loading />
        </el-icon>
        <el-icon v-else-if="uploadStatus === 'success'" size="large">
          <Check />
        </el-icon>
        <el-icon v-else-if="uploadStatus === 'error'" size="large">
          <Close />
        </el-icon>
      </div>
      <div class="status-text">{{ uploadMessage }}</div>
      <div class="progress-bar">
        <div class="progress" :style="{ width: `${uploadProgress}%` }"></div>
      </div>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="uploadStatusDialogVisible = false">关闭</el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 上传状态提示 -->
  <div class="upload-status" v-if="uploadStatus !== 'idle'">
    <div class="upload-status-content" :class="uploadStatus">
      <el-icon class="status-icon">
        <Loading v-if="uploadStatus === 'uploading'" />
        <CircleCheck v-if="uploadStatus === 'success'" />
        <CircleClose v-if="uploadStatus === 'error'" />
      </el-icon>
      <span class="status-text">{{ uploadMessage }}</span>
      <el-progress v-if="uploadStatus === 'uploading'" :percentage="uploadProgress" :show-text="false"
        :stroke-width="2" />
    </div>
  </div>

  <!-- 添加自定义批量编辑弹窗 -->
  <el-dialog v-model="customBatchDialogVisible" :title="`批量填写${currentColumn?.label}`" width="500px">
    <div class="batch-form">
      <!-- 尺寸：长宽高 -->
      <template v-if="currentBatchType === 'size'">
        <div class="form-item">
          <OzonCustomInput v-model="sizeForm.length" label="包装长度-毫米" required />
        </div>
        <div class="form-item">
          <OzonCustomInput v-model="sizeForm.width" label="包装宽度-毫米" required />
        </div>
        <div class="form-item">
          <OzonCustomInput v-model="sizeForm.height" label="包装高度-毫米" required />
        </div>
      </template>

      <!-- 毛重 -->
      <template v-else-if="currentBatchType === 'weight'">
        <div class="form-item">
          <OzonCustomInput v-model="sizeForm.weight" label="毛重-克" required />
        </div>
      </template>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="customBatchDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleCustomBatchConfirm">适用于所有</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import {
  ArrowDown,
  InfoFilled,
  Delete,
  Upload,
  Warning,
  Loading,
  Check,
  Close,
  CircleCheck,
  CircleClose
} from '@element-plus/icons-vue'
import OzonCustomInput from '../components/OzonCustomInput.vue'
import OzonCustomDrop from '../components/OzonCustomDrop.vue'
import OzonCustomCascader from '../components/OzonCustomCascader.vue'
import {
  getproductCategoryListApi,
  getBrandIdByCategoryIdApi,
  addProductApi
} from '@/api/ozon/warehouse/index'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
const router = useRouter()
const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
const products = ref({
  name: '', //名称
  categoryId: '', //分类ID
  brandId: '', //品牌ID
  description: {
    property: [] as string[], //商品属性
    variantProperty: [] as string[], //变体属性的种类
    variantPropertyList: {} // 每种变体属性的值，若为空数组表示值为字符串
  }, //商品属性
  variantPropertyValue: {}, //变体属性值
  info: '', //简介
  origin: '', //原产地
  property: {}, //商品详情属性
  eval: 0, //评价
  rating: 0, //综合评级
  contentRating: 45, //内容评分
  visibility: 1, //是否公开
  storeId: TeamInfo.storeId,
  matchId: TeamInfo.matchId,
  details: [] as DetailItem[] // 使用接口类型
})

const currentStep = ref(1)

// 基础表格列配置
const baseTableColumns = [
  {
    label: '货号',
    prop: 'code',
    width: 200,
    fixed: 'left',
    required: true,
    batchEdit: true,
    placeholder: '请输入货号',
    editable: true,
  },
  {
    label: '条形码',
    prop: 'barCode',
    width: 200,
    batchEdit: true,
    placeholder: '请输入条形码',
    editable: false
  },
  {
    label: '价格',
    prop: 'price',
    width: 200,
    required: true,
    batchEdit: true,
    placeholder: '请输入价格',
    editable: false
  },
  {
    label: '折扣前价格',
    prop: 'originalPrice',
    width: 200,
    batchEdit: true,
    placeholder: '请输入折扣前价格',
    editable: false
  },
  {
    label: '尺寸',
    prop: 'volume',
    width: 200,
    required: true,
    batchEdit: true,
    placeholder: '请输入尺寸',
    useCustomBatch: true,
    editable: false
  },
  {
    label: '毛重',
    prop: 'weight',
    width: 200,
    required: true,
    batchEdit: true,
    placeholder: '请输入毛重',
    useCustomBatch: true,
    editable: false
  }
]

// 表格列配置
const tableColumns = ref([...baseTableColumns])

// 选择分类回调
const getCategorySelected = async (selected: categoryVO) => {
  if (selected) {
    // 获取品牌
    const res = await getBrandIdByCategoryIdApi({
      storeId: TeamInfo.storeId,
      matchId: TeamInfo.matchId,
      categoryId: selected.value
    })
    brandList.value = res.map((item) => ({
      label: item.name,
      value: item.id
    }))
    products.value.brandId = ''
    // 清空之前的数据
    products.value.description.variantProperty = []
    products.value.description.variantPropertyList = {}
    products.value.variantPropertyValue = {}
    products.value.property = {}
    // 获取属性的数组
    products.value.description.property = selected.property || []
    if (products.value.description.property.length > 0) {
      products.value.description.property.forEach((item: string) => {
        products.value.property[item] = ''
      })
    }

    // 获取变体属性的数组
    if (selected.variantProperty) {
      selected.variantProperty.forEach((item: string) => {
        let key = item.split('[')[0]
        // 添加变体属性种类
        products.value.description.variantProperty.push(key)
        let variantPropertyList = item.split('[')[1].slice(0, -1).split('、') || []
        // 添加变体属性种类值
        products.value.description.variantPropertyList[key] = variantPropertyList.map((val) => ({
          label: val,
          value: val
        }))
        products.value.variantPropertyValue[key] = ['']
      })
    } else {
      products.value.description.variantProperty = []
    }

    // 清空预览数据
    previewImages.value = []
    previewColorSample.value = []

    // 修改变体表格的行数
    updateVariantTable()
  }
}

interface categoryVO {
  label: string
  value: number
  children: categoryVO[] | undefined
  property: string[] | undefined //属性
  variantProperty: string[] | undefined //变体属性
}
// 转换函数
const convertToOptions = (items: any[]) => {
  return items.map((item) => ({
    value: item.id,
    label: item.name,
    children: item.childrenCategorys ? convertToOptions(item.childrenCategorys) : undefined,
    property: item.property,
    variantProperty: item.variantProperty
  }))
}
// 分类信息
const categoryList = ref<categoryVO[]>([])
const getProductCategoryList = async () => {
  const res = await getproductCategoryListApi()
  // 转换数据结构
  categoryList.value = convertToOptions(res)
}
interface VariantItem {
  id: number
  code: string
  name: string
  price: number
  discountPrice?: number
  size: string
  color?: string
  quantity?: number
  images: string[]
  colorSample?: string
  status: 'normal' | 'deleted'
}

// 修改变体表格行数
const updateVariantTable = () => {
  // 检查是否有任何变体属性的值数组长度大于1
  const hasMultipleValues = Object.values(products.value.variantPropertyValue).some(
    (values: string[]) => values.length > 1
  )
  // 获取所有变体属性的值数组
  const combinations = generateCombinations(
    products.value.description.variantProperty,
    products.value.variantPropertyValue
  )
  // 重新生成所有变体组合
  products.value.details = []
  if (hasMultipleValues) {
    // 创建变体详情
    combinations.forEach((combination, index: number) => {
      products.value.details.push({
        id: index + 1, // 添加id
        code: '',
        barCode: '',
        originalPrice: 0,
        price: 0,
        num: 0,
        volume: '',
        frontVolume: '',
        frontWeight: '',
        weight: '',
        feature: combination, // 变体特征组合
        imgUrl: [],
        colorSample: '',
        status: 'normal'
      })
    })
  } else {
    products.value.details.push({
      id: 1, // 添加id
      code: '',
      barCode: '',
      originalPrice: 0,
      price: 0,
      num: 0,
      volume: '',
      frontVolume: '',
      frontWeight: '',
      weight: '',
      feature: combinations[0], // 变体特征组合
      imgUrl: [],
      colorSample: '',
      status: 'normal'
    })
  }
}
// 添加新的变体属性值
const handleAddFeature = (item: string) => {
  products.value.variantPropertyValue[item].push('')
  updateVariantTable()
}
// 删除变体属性值
const handleDeleteFeature = (item: string, index: number) => {
  if (products.value.variantPropertyValue[item].length > 1) {
    products.value.variantPropertyValue[item].splice(index, 1)
    updateVariantTable()
  }
}
// 生成所有可能的变体组合
const generateCombinations = (
  propertyTypes: string[],
  propertyValues: Record<string, string[]>
) => {
  const combinations: string[][] = [[]]

  propertyTypes.forEach((type) => {
    const values = propertyValues[type]
    const newCombinations: string[][] = []

    combinations.forEach((combo) => {
      values.forEach((value) => {
        newCombinations.push([...combo, value])
      })
    })

    combinations.length = 0
    combinations.push(...newCombinations)
  })

  return combinations
}

const handleDeleteVariant = (row: VariantItem) => {
  currentDeleteRow.value = row
  deleteDialogVisible.value = true
}
const handleUploadPhoto = (row: VariantItem) => {
  handleBatchMedia('photo', row)
}
const handleUploadColorSample = (row: VariantItem) => {
  handleBatchMedia('colorSample', row)
}


const isAllSelected = ref(false)

// 添加标签页状态管理
const activeTab = ref('all')
const tabs = ref([
  { key: 'all', label: '所有商品', count: products.value.details.length },
  { key: 'deleted', label: '将被删除', count: 0 },
  { key: 'duplicate', label: '重复', count: 0 },
  { key: 'error', label: '有错误', count: 0 }
])

// 修改标签页点击处理函数
const handleTabClick = (key: string) => {
  // 重复和错误标签不可点击
  if (key === 'duplicate' || key === 'error') {
    return
  }
  activeTab.value = key
}

// 添加步骤数据
const steps = [
  { number: 1, label: '商品信息' },
  { number: 2, label: '可变特征' },
  { number: 3, label: '变体表格' },
  { number: 4, label: '预览' }
]

// 添加步骤点击处理函数
const handleStepClick = (step: number) => {
  currentStep.value = step
}

// 批量编辑相关
const batchDialogVisible = ref(false)
const batchValue = ref('')
const currentColumn = ref<any | null>(null)

// 修改批量编辑处理函数
const handleBatchEdit = (column: any) => {
  if (column.useCustomBatch) {
    handleCustomBatchEdit(column)
  } else {
    currentColumn.value = column

    // 设置默认值（以 barCode 为例）
    if (column.prop === 'barCode') {
      batchValue.value = 'YANZHI_BARCODE_001' 
    } else {
      batchValue.value = ''
    }

    batchDialogVisible.value = true
  }
}

const handleBatchConfirm = () => {
  if (currentColumn.value && batchValue.value) {
    products.value.details = products.value.details.map((row) => ({
      ...row,
      [currentColumn.value!.prop]: batchValue.value
    }))
    batchDialogVisible.value = false
  }
}

// 媒体弹窗相关
const mediaDialogVisible = ref(false)
const activeMediaTab = ref('photo')
const currentMediaType = ref('')

const mediaTabs = [
  { key: 'photo', label: '照片' },
  { key: 'colorSample', label: '颜色样本' },
]

// 添加来源标记
const isFromHeader = ref(false)
const currentRow = ref<any>(null)

// 打开媒体上传对话框
const handleBatchMedia = (type: string, row?: any) => {
  currentMediaType.value = type
  activeMediaTab.value = type
  isFromHeader.value = !row
  currentRow.value = row

  // 清空所有预览
  previewImages.value = []
  previewColorSample.value = []

  // 如果是编辑当前行，加载当前行的所有媒体内容到预览
  if (row) {
    // 加载照片
    if (row.imgUrl && row.imgUrl.length > 0) {
      previewImages.value = row.imgUrl.map((url: string) => ({
        url,
        file: new File([''], 'placeholder.jpg', { type: 'image/jpeg' })
      }))
    }
    // 加载颜色样本
    if (row.colorSample) {
      previewColorSample.value = [{
        url: row.colorSample,
        file: new File([''], 'placeholder.jpg', { type: 'image/jpeg' })
      }]
    }
  }

  mediaDialogVisible.value = true
}

interface PreviewImage {
  url: string
  file: File
}

const fileInput = ref<HTMLInputElement | null>(null)
const previewImages = ref<PreviewImage[]>([]) // 普通照片预览
const previewColorSample = ref<PreviewImage[]>([]) // 颜色样本预览

const triggerUpload = () => {
  fileInput.value?.click()
}

// 添加上传URL常量
const uploadUrl = import.meta.env.VITE_UPLOAD_URL

// 添加文件处理函数
const handleFileChange = (event: Event) => {
  const files = (event.target as HTMLInputElement).files
  if (files) {
    handleFiles(Array.from(files))
  }
}

// 添加拖拽处理函数
const handleDrop = (event: DragEvent) => {
  const files = event.dataTransfer?.files
  if (files) {
    handleFiles(Array.from(files))
  }
}


// 监听 products.value.details 的变化
watch(
  () => products.value.details,
  () => {
    // 更新标签页计数
    computeTabCounts()
  }
)


// 监听变体属性值的变化
watch(
  () => products.value.variantPropertyValue,
  () => {
    // 获取所有变体属性的值数组
    const combinations = generateCombinations(
      products.value.description.variantProperty,
      products.value.variantPropertyValue
    )
    // 更新现有变体的特征值
    products.value.details.forEach((detail, index) => {
      // 如果存在对应的组合，则更新特征值
      if (combinations[index]) {
        detail.feature = combinations[index]
      }
    })
  },
  { deep: true } // 深度监听对象变化
)

// 添加删除处理函数
const handleRemoveColorSample = () => {
  previewColorSample.value = []
}



// 添加提交处理函数
const handleSubmit = async () => {
  // 在这里处理表单提交逻辑
  console.log('提交的数据：', products.value)
  let data = JSON.parse(JSON.stringify(products.value))
  data.description = JSON.stringify(data.description)
  data.property = JSON.stringify(data.property)
  data.details = data.details.filter((item: any) => item.status !== 'deleted')
  data.details.forEach((item: any) => {
    item.feature = JSON.stringify(item.feature)
    item.imgUrl = JSON.stringify(item.imgUrl)
  })
  await addProductApi(data)
  ElMessage.success('商品添加成功')
  router.push('/ozonProduct/commoditylist')
}

// 添加上传状态管理
const uploadStatus = ref<'idle' | 'uploading' | 'success' | 'error'>('idle')
const uploadMessage = ref('')
const uploadProgress = ref(0)
const uploadStatusDialogVisible = ref(false)
// 添加文件上传函数
const uploadMedia = async (file: File) => {
  const formData = new FormData()
  formData.append('file', file)

  try {
    uploadStatus.value = 'uploading'
    uploadMessage.value = '正在上传...'
    uploadProgress.value = 0
    uploadStatusDialogVisible.value = true

    const response = await fetch(uploadUrl, {
      method: 'POST',
      body: formData
    })

    if (!response.ok) {
      throw new Error('Upload failed')
    }

    const result = await response.json()
    uploadStatus.value = 'success'
    uploadMessage.value = '上传成功'
    uploadProgress.value = 100

    // 3秒后关闭提示
    setTimeout(() => {
      uploadStatus.value = 'idle'
      uploadMessage.value = ''
      uploadProgress.value = 0
      uploadStatusDialogVisible.value = false
    }, 1000)
    return result.data
  } catch (error) {
    uploadStatus.value = 'error'
    uploadMessage.value = '上传失败，请重试'
    uploadProgress.value = 0

    // 3秒后关闭提示
    setTimeout(() => {
      uploadStatus.value = 'idle'
      uploadMessage.value = ''
      uploadStatusDialogVisible.value = false
    }, 3000)

    throw error
  }
}

// 修改文件处理函数
const handleFiles = async (files: File[]) => {
  for (const file of files) {
    try {
      const reader = new FileReader()
      reader.onload = (e) => {
        switch (activeMediaTab.value) {
          case 'colorSample':
            previewColorSample.value = [
              {
                // 只保留一张
                url: e.target?.result as string,
                file
              }
            ]
            break
          default:
            previewImages.value.push({
              url: e.target?.result as string,
              file
            })
        }
      }
      reader.readAsDataURL(file)

      // 上传文件并获取URL
      const uploadedUrl = await uploadMedia(file)

      // 更新预览中的URL
      switch (activeMediaTab.value) {
        case 'colorSample':
          if (previewColorSample.value.length > 0) {
            previewColorSample.value[0].url = uploadedUrl
          }
          break
        default:
          const photoIndex = previewImages.value.findIndex((img) => img.file === file)
          if (photoIndex !== -1) {
            previewImages.value[photoIndex].url = uploadedUrl
          }
      }
    } catch (error) {
      // 错误已在 uploadMedia 中处理
    }
  }
}

// 修改删除预览图片的函数
const handleRemoveImage = (index: number) => {
  switch (activeMediaTab.value) {

    case 'colorSample':
      previewColorSample.value = []
      break
    default:
      previewImages.value.splice(index, 1)
  }
}

// 修改批量媒体上传确认函数
const handleBatchMediaConfirm = () => {
  if (isFromHeader.value) {
    // 适用于所有行 - 每行都使用相同的媒体内容
    products.value.details = products.value.details.map((row) => ({
      ...row,
      imgUrl: previewImages.value.map((img) => img.url),
      colorSample: previewColorSample.value[0]?.url || '',
    }))
  } else if (currentRow.value) {
    // 适用当前行 - 更新当前行的所有媒体内容
    const index = products.value.details.findIndex((item) => item === currentRow.value)
    if (index !== -1) {
      products.value.details[index] = {
        ...products.value.details[index],
        imgUrl: previewImages.value.map((img) => img.url),
        colorSample: previewColorSample.value[0]?.url || '',
      }
    }
  }

  // 清空所有预览
  previewImages.value = []
  previewColorSample.value = []
  mediaDialogVisible.value = false
}




// 添加单元格值变化处理函数
const handleCellChange = (row: any, prop: string) => {
  // 这里可以添加验证逻辑
  console.log('cell changed:', row[prop])
}

// 删除相关
const deleteDialogVisible = ref(false)
const currentDeleteRow = ref<VariantItem | null>(null)

// 确认删除
const confirmDelete = () => {
  if (currentDeleteRow.value) {
    const index = products.value.details.findIndex((item) => item.id === currentDeleteRow.value!.id)
    if (index !== -1) {
      products.value.details[index].status = 'deleted'
      computeTabCounts()
    }
    deleteDialogVisible.value = false
    currentDeleteRow.value = null
  }
}

// 计算不同状态的数据数量
const computeTabCounts = () => {
  const normalCount = products.value.details.filter((item) => item.status === 'normal').length
  const deletedCount = products.value.details.filter((item) => item.status === 'deleted').length

  tabs.value = [
    { key: 'all', label: '所有商品', count: normalCount },
    { key: 'deleted', label: '将被删除', count: deletedCount },
    { key: 'duplicate', label: '重复', count: 0 },
    { key: 'error', label: '有错误', count: 0 }
  ]
}

// 根据当前标签页过滤数据
const filteredVariantsData = computed(() => {
  // 确保 products.value.details 存在
  if (!products.value.details) {
    return []
  }

  // 根据当前标签页过滤数据
  switch (activeTab.value) {
    case 'deleted':
      return products.value.details.filter((item) => item.status === 'deleted')
    case 'all':
    default:
      return products.value.details.filter((item) => item.status === 'normal')
  }
})


// 添加恢复功能
const handleRestore = (row: VariantItem) => {
  const index = products.value.details.findIndex((item) => item.id === row.id)
  if (index !== -1) {
    products.value.details[index].status = 'normal'
    computeTabCounts()
  }
}
// 品牌列表
const brandList = ref([])
onMounted(async () => {
  // 获取
  await getProductCategoryList()
})

interface DetailItem {
  id?: number
  code: string // 货号
  barCode: string // 条形码
  originalPrice: number // 折扣前价格
  price: number // 价格
  num: number // 数量
  volume: string // 包装尺寸
  frontVolume: string // 商品尺寸
  frontWeight: string // 包装前重量
  weight: string // 商品重量
  feature: string[] // 变体特征数组，按variantProperty顺序存储特征值
  imgUrl: string[] // 商品照片，支持多张
  colorSample: string // 颜色样本，单张
  status: string // 状态：normal-正常，deleted-已删除
}

// 监听变体属性值的变化
watch(
  () => products.value.variantPropertyValue,
  () => {
    // 获取所有变体属性的值数组
    const combinations = generateCombinations(
      products.value.description.variantProperty,
      products.value.variantPropertyValue
    )
    // 更新现有变体的特征值
    products.value.details.forEach((detail, index) => {
      // 如果存在对应的组合，则更新特征值
      if (combinations[index]) {
        detail.feature = combinations[index]
      }
    })
  },
  { deep: true } // 深度监听对象变化
)

// 尺寸和重量的批量编辑表单
const sizeForm = ref({
  length: '',
  width: '',
  height: '',
  weight: ''
})

// 自定义批量编辑弹窗
const customBatchDialogVisible = ref(false)
const currentBatchType = ref<'size' | 'weight'>('size')

// 处理自定义批量编辑
const handleCustomBatchEdit = (column: any) => {
  currentColumn.value = column
  currentBatchType.value = column.prop === 'volume' ? 'size' : 'weight'
  sizeForm.value = {
    length: '',
    width: '',
    height: '',
    weight: ''
  }
  customBatchDialogVisible.value = true
}

// 确认自定义批量编辑
const handleCustomBatchConfirm = () => {
  if (currentBatchType.value === 'size') {
    const sizeValue = `${sizeForm.value.length}*${sizeForm.value.width}*${sizeForm.value.height}`
    products.value.details = products.value.details.map((row) => ({
      ...row,
      volume: sizeValue, // 包装尺寸
      frontVolume: sizeValue // 商品尺寸
    }))
  }
  if (sizeForm.value.weight) {
    products.value.details = products.value.details.map((row) => ({
      ...row,
      frontWeight: sizeForm.value.weight, // 毛重
      weight: sizeForm.value.weight // 包装后重量
    }))
  }
  customBatchDialogVisible.value = false
}
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  min-height: 80vh;
  background-color: #fff;
}

.commodity-create-page {
  width: 80%;
  margin: 0 auto;
  margin-bottom: 50px;

  .header {
    padding: 24px 0;

    .left {
      .breadcrumb {
        font-size: 14px;
        color: #666;
        margin-bottom: 12px;
        text-decoration: none;
        transition: color 0.3s;

        &:hover {
          color: #005bff;
        }
      }

      .title-row {
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 16px;

        .title {
          font-size: 32px;
          font-weight: 600;
          color: #333;
          margin: 0;
        }

        .help-link {
          color: #005bff;
          text-decoration: none;
          font-size: 14px;
          font-weight: 500;

          &:hover {
            text-decoration: underline;
          }
        }
      }
    }
  }

  .steps {
    display: flex;
    gap: 32px;
    margin-bottom: 32px;
    border-bottom: 1px solid #e4e7ed;
    padding-bottom: 16px;
    position: relative;

    .step {
      display: flex;
      align-items: center;
      gap: 8px;
      color: #999;
      font-size: 16px;
      cursor: pointer;
      position: relative;

      .step-number {
        display: flex;
        align-items: center;
        justify-content: center;
        width: 24px;
        height: 24px;
        background: #f0f2f5;
        border-radius: 50%;
        font-size: 14px;
      }

      &.active {
        color: #005bff;
        font-weight: 500;

        .step-number {
          background: #005bff;
          color: #fff;
        }

        &::after {
          content: '';
          position: absolute;
          bottom: -17px;
          left: 0;
          width: 100%;
          height: 2px;
          background-color: #005bff;
        }
      }

      &:hover {
        color: #005bff;

        .step-number {
          background: #e6f0ff;
        }
      }
    }
  }

  .content {
    display: flex;
    gap: 24px;

    .main-section {
      flex: 2;

      &.full-width {
        flex: 1;
      }
    }

    .form-section {
      .section-title {
        font-size: 24px;
        font-weight: 600;
        color: #333;
        margin: 0 0 24px;
      }

      .form-item {
        width: 746px;
        height: 56px;
        margin-bottom: 20px;

        .floating-input {
          box-sizing: border-box;
          width: 100%;
          height: 100%;
          position: relative;
          background-color: #eff2f6;
          border-radius: 8px;
          cursor: text;
          padding: 0 12px;
          border: 2px solid transparent;
          transition: all 0.3s ease;

          &:hover {
            background-color: #fff;
            border-color: #bbcad7;
          }

          &:focus-within,
          &.has-value {
            background-color: #fff;
            border-color: #2f9bf9;
          }

          .floating-label {
            position: absolute;
            left: 12px;
            top: 50%;
            transform: translateY(-50%);
            font-size: 16px;
            color: #999;
            transition: all 0.3s ease;
            pointer-events: none;
            z-index: 100;
            font-size: 16px;

            &.is-focused {
              top: 8px;
              transform: scale(0.85);
              transform-origin: left top;
            }

            .required {
              color: #f56c6c;
              margin-left: 4px;
            }
          }

          .error-message {
            position: absolute;
            left: 12px;
            bottom: -20px;
            font-size: 12px;
            color: #f56c6c;
          }

          &:focus-within,
          &.has-value {
            &.error {
              border-color: #f56c6c;
            }
          }

          :deep(.custom-input) {
            border: none;

            .el-input__wrapper {
              box-shadow: none;
              background-color: transparent;
              padding: 20px 0 0;
            }

            .el-input__inner {
              border: none;
              outline: none;
              background-color: transparent;
              height: 24px;
              line-height: 24px;
              padding: 0;
              font-size: 16px;
              color: #333;

              &:focus {
                outline: none;
              }
            }
          }
        }

        .label {
          display: none;
        }

        .category-select {
          .selected-category {
            background: #eff2f6;
            border: 1px solid #dcdfe6;

            &:hover {
              background: #fff;
              border-color: #005bff;
            }
          }
        }
      }

      .variants-section {
        width: 746px;
        display: flex;
        gap: 20px;
        margin-top: 32px;

        .variant-card {
          flex: 1;
          background: #f5f7fa;
          border: 2px solid transparent;
          border-radius: 12px;
          cursor: pointer;
          transition: all 0.3s ease;

          &.active {
            border-color: #005bff;
            background-color: #f0f7ff;
          }

          .variant-content {
            padding: 20px;

            h3 {
              font-size: 18px;
              font-weight: 500;
              color: #333;
              margin: 0 0 12px;
            }

            p {
              font-size: 14px;
              color: #666;
              line-height: 1.5;
              margin: 0;
            }
          }
        }
      }

      .features-section {
        margin-top: 40px;

        .form-item {

          .feature-input,
          .feature-select {
            display: none;
          }
        }
      }

      .tip-text {
        font-size: 14px;
        color: #666;
        margin-bottom: 10px;
        line-height: 1.5;
      }

      .features-content {
        margin-bottom: 24px;
      }

      .feature-item {
        margin-bottom: 32px;
        padding: 24px;
        background: #fff;
        border-radius: 8px;

        .feature-header {
          margin-bottom: 16px;

          .feature-title {
            font-size: 16px;
            font-weight: 500;
            color: #333;
            display: flex;
            align-items: center;
            gap: 4px;

            .info-icon {
              color: #999;
              font-size: 14px;
              cursor: help;
            }
          }
        }

        .feature-variants {
          width: 768px;
          display: flex;
          flex-direction: column;
          gap: 12px;
        }

        .feature-variant {
          display: flex;
          align-items: center;
          gap: 12px;

          .delete-btn {
            flex-shrink: 0;
            padding: 8px;
            height: 32px;
            color: #999;
            border: none;
            background: transparent;

            &:hover {
              color: #f56c6c;
            }

            .el-icon {
              font-size: 16px;
            }
          }
        }

        .add-feature {
          margin-top: 16px;

          .add-btn {
            height: 32px;
            padding: 0 16px;
            font-size: 14px;
            border-radius: 4px;
            color: #005bff;
            border-color: #005bff;
            background-color: #f5f7fa;

            &:hover {
              color: #fff;
              background-color: #005bff;
            }
          }
        }
      }

      .info-icon {
        margin-left: 4px;
        font-size: 14px;
        color: #999;
        cursor: help;
      }
    }

    .info-section {
      width: 300px;
      flex: none;
      background: #fff;
      border: 1px solid #e4e7ed;
      border-radius: 12px;
      padding: 16px;
      height: fit-content;

      .info-header {
        display: flex;
        align-items: center;
        justify-content: space-between;
        margin-bottom: 12px;

        h2 {
          font-size: 16px;
          font-weight: 500;
          color: #333;
          margin: 0;
        }

        .info-icon {
          color: #999;
          font-size: 16px;
          cursor: help;
        }
      }

      .info-content {
        .info-item {
          display: flex;
          align-items: center;
          justify-content: space-between;
          padding: 12px;
          border-radius: 8px;
          cursor: pointer;
          transition: all 0.3s ease;

          &:hover {
            background-color: #f5f7fa;
          }

          .info-title {
            font-size: 14px;
            color: #333;
          }

          .expand-icon {
            color: #999;
            font-size: 16px;
          }

          &:not(:last-child) {
            margin-bottom: 4px;
          }
        }
      }
    }
  }

  .footer-buttons {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 40px;
    padding-top: 20px;
    border-top: 1px solid #e4e7ed;

    .left-buttons {
      display: flex;
      gap: 12px;
    }

    :deep(.el-button) {
      height: 32px;
      padding: 0 16px;
      font-size: 14px;
      border-radius: 4px;
      font-weight: normal;

      &.cancel-btn {
        color: #606266;
        border: 1px solid #dcdfe6;
        background-color: #fff;

        &:hover {
          color: #005bff;
          border-color: #005bff;
          background-color: #fff;
        }
      }

      &.more-btn {
        color: #005bff;
        border: 1px solid #005bff;
        background-color: #fff;

        &:hover {
          color: #fff;
          background-color: #005bff;
        }
      }

      &.next-btn {
        color: #fff;
        background-color: #005bff;
        border: none;

        &:hover {
          background-color: #004acc;
        }
      }
    }
  }

  .variants-table {
    .table-header {
      margin-bottom: 16px;

      .header-tabs {
        display: flex;
        gap: 0px;

        .tab-item {
          text-align: center;
          width: 120px;
          box-sizing: border-box;
          font-size: 16px;
          color: #666;
          cursor: pointer;
          border-radius: 5px;
          padding: 8px 0;
          position: relative;
          background-color: #f5f7fa;
          display: flex;
          align-items: center;
          justify-content: center;
          gap: 8px;

          .count {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            min-width: 20px;
            height: 20px;
            padding: 0 6px;
            background-color: #f5f7fa;
            border-radius: 10px;
            font-size: 12px;
            color: #666;
            box-sizing: border-box;

            &.error {
              background-color: #fff0f0;
              color: #f56c6c;
            }
          }

          &:hover {
            color: #333;
            background-color: #ffffff;
            border: 2px solid #434344;

            .count {
              background-color: #f5f7fa;
            }
          }

          &.active {
            color: #333;
            font-weight: 500;
            border: 2px solid #005bff;

            .count {
              background-color: #f5f7fa;
            }
          }

          &.disabled {
            cursor: not-allowed;
            opacity: 0.6;

            &:hover {
              color: #666;
              background-color: #f5f7fa;
              border: none;
            }
          }
        }
      }
    }

    .table-content {
      border: 2px solid transparent;
      border-radius: 8px;
      transition: all 0.3s ease;

      &.all-selected {
        border-color: #2f9bf9;
      }

      :deep(.el-table) {
        border-radius: 8px;
        overflow: hidden;

        .el-table__header {
          th {
            background-color: #f5f7fa;
            color: #333;
            font-weight: 500;
            height: 48px;
          }
        }

        .el-table__body {
          td {
            padding: 8px;
            height: 48px;
          }
        }

        .el-checkbox__input.is-checked .el-checkbox__inner {
          background-color: #2f9bf9;
          border-color: #2f9bf9;
        }

        .el-button {
          padding: 4px 0;
          height: 24px;
          font-size: 14px;
        }

        .upload-icon {
          width: 24px;
          height: 24px;
          cursor: pointer;
          transition: opacity 0.3s ease;

          &:hover {
            opacity: 0.8;
          }
        }

        td {
          .cell {
            display: flex;
            justify-content: center;
            align-items: center;
          }
        }

        .custom-header {
          display: flex;
          align-items: center;
          justify-content: center;
          flex-direction: column;

          .batch-btn {
            padding: 2px;
            height: 32px;
            width: 88px;
            min-width: auto;
            color: #245bff;
            background-color: #e1e6ee;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;

            &:hover {
              background-color: #b3b1b1;
            }
          }
        }

        .el-input {
          .el-input__wrapper {
            padding: 0 8px;
            box-shadow: none;
            background-color: transparent;

            &:hover {
              background-color: #f5f7fa;
            }

            &.is-focus {
              background-color: #fff;
              box-shadow: 0 0 0 1px #005bff inset;
            }
          }

          .el-input__inner {
            height: 32px;
            text-align: center;
            color: #333;
            font-size: 14px;

            &::placeholder {
              color: #999;
            }
          }
        }
      }
    }
  }

  .link {
    color: #005bff;
    text-decoration: none;

    &:hover {
      text-decoration: underline;
    }
  }
}

.batch-form {
  padding: 20px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding-top: 20px;
}

.media-dialog {
  :deep(.el-dialog__body) {
    padding: 0;
  }

  .media-tabs {
    display: flex;
    border-bottom: 1px solid #e4e7ed;
    padding: 0 20px;

    .media-tab-item {
      padding: 12px 16px;
      cursor: pointer;
      color: #666;
      position: relative;

      &.active {
        color: #005bff;
        font-weight: 500;

        &::after {
          content: '';
          position: absolute;
          bottom: -1px;
          left: 0;
          width: 100%;
          height: 2px;
          background-color: #005bff;
        }
      }
    }
  }

  .media-content {
    padding: 20px;

    .media-header {
      font-weight: 700;
      font-size: 24px;
      margin-bottom: 16px;
    }

    .tip-text {
      margin-bottom: 16px;
      color: #666;
      font-size: 14px;
    }

    .image-preview-area {
      margin-bottom: 20px;

      .image-grid {
        display: grid;
        grid-template-columns: repeat(6, 1fr);
        gap: 12px;
        padding: 16px;
        background: #f5f7fa;
        border-radius: 8px;

        .image-item {
          aspect-ratio: 1;
          position: relative;
          border-radius: 4px;
          overflow: hidden;
          background-color: #e4e7ed;

          img {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }

          &.empty {
            background-color: #e4e7ed;
          }

          .image-actions {
            position: absolute;
            top: 0;
            right: 0;
            padding: 4px;
            display: none;

            .delete-icon {
              color: #fff;
              font-size: 16px;
              cursor: pointer;
              background: rgba(0, 0, 0, 0.5);
              padding: 4px;
              border-radius: 4px;

              &:hover {
                background: rgba(0, 0, 0, 0.7);
              }
            }
          }

          &:hover .image-actions {
            display: block;
          }
        }

        .video-item {
          aspect-ratio: 1;
          position: relative;
          border-radius: 4px;
          overflow: hidden;
          background-color: #e4e7ed;

          video {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }

          .image-actions {
            position: absolute;
            top: 0;
            right: 0;
            padding: 4px;
            display: none;

            .delete-icon {
              color: #fff;
              font-size: 16px;
              cursor: pointer;
              background: rgba(0, 0, 0, 0.5);
              padding: 4px;
              border-radius: 4px;

              &:hover {
                background: rgba(0, 0, 0, 0.7);
              }
            }
          }

          &:hover .image-actions {
            display: block;
          }
        }
      }
    }

    .video-preview-area {
      margin-bottom: 20px;

      .video-grid {
        display: grid;
        grid-template-columns: repeat(3, 1fr);
        gap: 16px;

        .video-item {
          aspect-ratio: 16/9;
          background: #e4e7ed;
          border-radius: 4px;
          position: relative;
          overflow: hidden;

          video {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }

          &.empty {
            display: flex;
            align-items: center;
            justify-content: center;
          }

          .empty-video {
            text-align: center;
            color: #999;

            .el-icon {
              font-size: 32px;
              margin-bottom: 8px;
            }

            .video-tip {
              font-size: 12px;
              margin-top: 4px;
              color: #666;
            }
          }

          .video-actions {
            position: absolute;
            top: 8px;
            right: 8px;
            display: none;

            .delete-icon {
              color: #fff;
              font-size: 16px;
              cursor: pointer;
              background: rgba(0, 0, 0, 0.5);
              padding: 4px;
              border-radius: 4px;

              &:hover {
                background: rgba(0, 0, 0, 0.7);
              }
            }
          }

          &:hover .video-actions {
            display: block;
          }
        }
      }
    }

    .upload-area {
      border: 2px dashed #e4e7ed;
      border-radius: 8px;
      height: 200px;
      display: flex;
      align-items: center;
      justify-content: center;
      cursor: pointer;
      margin-top: 20px;

      &:hover {
        border-color: #005bff;
      }

      .upload-tip {
        text-align: center;
        color: #666;

        .el-icon {
          font-size: 32px;
          margin-bottom: 8px;
        }

        .sub-tip {
          font-size: 12px;
          margin-top: 8px;
          color: #999;
        }
      }
    }
  }
}

.delete-dialog {
  :deep(.el-dialog__body) {
    padding: 20px;
  }

  .delete-content {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 16px;
    padding: 20px 0;

    .warning-icon {
      font-size: 48px;
      color: #f56c6c;
    }

    .delete-text {
      font-size: 16px;
      color: #333;
      margin: 0;
    }
  }

  .dialog-footer {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    padding-top: 20px;

    :deep(.el-button) {
      &.el-button--danger {
        background-color: #f56c6c;
        border-color: #f56c6c;
        color: #fff;

        &:hover {
          background-color: #f78989;
          border-color: #f78989;
        }
      }
    }
  }
}

.preview-section {
  padding: 24px;

  .section-title {
    font-size: 24px;
    font-weight: 600;
    margin-bottom: 24px;
  }

  .preview-block {
    background: #fff;
    border-radius: 8px;
    padding: 24px;
    margin-bottom: 24px;

    &.variant-block {
      border: 1px solid #e4e7ed;
    }

    .block-title {
      font-size: 20px;
      font-weight: 600;
      margin-bottom: 20px;
      color: #333;
      padding-bottom: 12px;
      border-bottom: 1px solid #e4e7ed;
    }

    .preview-group {
      margin-bottom: 24px;

      .group-title {
        font-size: 18px;
        font-weight: 500;
        margin-bottom: 16px;
        color: #666;
        font-size: 16px;
        font-weight: 600;
        margin-bottom: 20px;
        color: #333;
        position: relative;
        padding-left: 12px;

        &::before {
          content: '';
          position: absolute;
          left: 0;
          top: 50%;
          transform: translateY(-50%);
          width: 4px;
          height: 16px;
          background-color: #005bff;
          border-radius: 2px;
        }
      }
    }

    .preview-content {
      .preview-item {
        display: flex;
        margin-bottom: 16px;
        font-size: 16px;
        line-height: 24px;

        .label {
          width: 120px;
          font-weight: 600;
          color: #333;
        }

        .value {
          flex: 1;
          color: #666;
        }
      }
    }

    .media-grid {
      display: flex;
      flex-direction: column;
      gap: 20px;

      .media-item {
        width: 100%;

        .media-label {
          font-weight: 600;
          margin-bottom: 8px;
          color: #333;
        }

        .media-images,
        .media-videos {
          display: flex;
          flex-wrap: wrap;
          gap: 8px;

          img,
          video {
            width: 120px;
            height: 120px;
            aspect-ratio: 1;
            object-fit: cover;
            border-radius: 4px;
          }
        }
      }
    }
  }
}

.upload-status-dialog {
  :deep(.el-dialog__body) {
    padding: 20px;
  }

  .upload-status-content {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 16px;

    .status-icon {
      font-size: 48px;
      color: #67c23a;
    }

    .status-text {
      font-size: 16px;
      color: #606266;
    }

    .progress-bar {
      width: 100%;
      height: 10px;
      background-color: #f5f7fa;
      border-radius: 5px;
      overflow: hidden;

      .progress {
        height: 100%;
        background-color: #409eff;
        border-radius: 5px;
        transition: width 0.3s ease;
      }
    }
  }

  .dialog-footer {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    padding-top: 20px;

    :deep(.el-button) {
      &.el-button--primary {
        background-color: #409eff;
        border-color: #409eff;
        color: #fff;

        &:hover {
          background-color: #66b1ff;
          border-color: #66b1ff;
        }
      }
    }
  }
}

.upload-status {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 9999;

  .upload-status-content {
    display: flex;
    align-items: center;
    padding: 12px 20px;
    border-radius: 4px;
    background: rgba(0, 0, 0, 0.75);
    color: #fff;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    &.uploading {
      background: rgba(0, 0, 0, 0.75);

      .status-icon {
        animation: rotating 1s linear infinite;
      }
    }

    &.success {
      background: rgba(67, 160, 71, 0.9);
    }

    &.error {
      background: rgba(244, 67, 54, 0.9);
    }

    .status-icon {
      font-size: 20px;
      margin-right: 8px;
    }

    .status-text {
      font-size: 14px;
      margin-right: 12px;
    }

    :deep(.el-progress) {
      width: 60px;
      margin-left: 8px;

      .el-progress-bar__inner {
        background-color: #fff;
      }
    }
  }
}

@keyframes rotating {
  from {
    transform: rotate(0deg);
  }

  to {
    transform: rotate(360deg);
  }
}

.media-preview {
  width: 80px;
  height: 80px;
  border-radius: 4px;
  overflow: hidden;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px dashed #dcdfe6;

  &:hover {
    border-color: #409eff;
  }

  .preview-image {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }

  .upload-icon {
    width: 32px;
    height: 32px;
    opacity: 0.6;
  }
}

.batch-form {
  .form-item {
    margin-bottom: 20px;
  }
}

.cell-content {
  padding: 8px;
  min-height: 24px;
  line-height: 24px;
  word-break: break-all;
  display: flex;
  align-items: center;
  justify-content: center;

  span {
    color: #606266;
    font-size: 14px;
  }
}
</style>
