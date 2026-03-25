<template>
  <div class="page">
    <div class="main">
      <div style="margin-right: 50px">
        <div v-if="form.isAdd">
          <div class="ozon-h1">现在您可以在Ozon上销售商品了</div>
          <div class="ozon-h2">在第一批订单之后，销售统计信息将显示在此处。而现在我们为您收集了有用的材料</div>
          <div class="ozob-imgs">
            <div class="left-img">
              <div class="img ozon-h1">电商平台知识库</div>
            </div>
            <div class="right-img">
              <div class="img ozon-h1">商品</div>
            </div>
          </div>
        </div>
        <div v-else class="welcome-section">
          <div class="welcome-container">
            <!-- 左侧部分 -->
            <div class="left-section">
              <div class="ozon-h1">欢迎来到Ozon Seller</div>
              <div class="steps">
                <div class="step active">
                  <span class="step-number">1</span>
                  <span class="step-text">请指定付款资料</span>
                </div>
                <div class="step">
                  <span class="step-number">2</span>
                  <span class="step-text">请等待验证</span>
                </div>
                <div class="step">
                  <span class="step-number">3</span>
                  <span class="step-text">请签订合同</span>
                </div>
                <div class="step">
                  <span class="step-number">4</span>
                  <span class="step-text">请上传商品</span>
                </div>
                <div class="step">
                  <span class="step-number">5</span>
                  <span class="step-text">请设置物流</span>
                </div>
                <div class="step">
                  <span class="step-number">6</span>
                  <span class="step-text">请开始销售</span>
                </div>
              </div>
            </div>

            <!-- 右侧部分 -->
            <div class="right-section">
              <h1 class="main-title">{{ currentStep === 1 ? '请检查数据' : currentStep === 2 ? '请添加法人的地址' : currentStep === 3
                ? '请添加联系方式' : currentStep === 4 ? '请上传文件' : '设置付款信息' }}</h1>
              <div class="sub-title">5中的第{{ currentStep }}步</div>
              <div class="form-content">
                <!-- 第一步表单 -->
                <template v-if="currentStep === 1">
                  <OzonCustomInput v-model="form.country" label="公司名称" />
                  <OzonCustomInput v-model="form.creditId" label="统一社会信用代码" />
                  <el-button type="primary" class="next-btn" @click="handleNext">
                    下一步
                  </el-button>
                </template>

                <!-- 第二步表单 -->
                <template v-if="currentStep === 2">
                  <OzonCustomInput v-model="form.registereCountry" label="国家" disabled />
                  <OzonCustomInput v-model="form.addressCity" label="城市" />
                  <OzonCustomInput v-model="form.address1" label="地址" />
                  <div class="button-group">
                    <el-button class="back-btn" @click="handleBack">返回</el-button>
                    <el-button type="primary" class="next-btn" @click="handleNext">下一步</el-button>
                  </div>
                </template>

                <!-- 第三步表单 -->
                <template v-if="currentStep === 3">
                  <div class="contact-info">
                    <div class="info-tip">
                      请添加聊天工具，我们将通过它来联系您。您可以在方便的时候回答，无需漫游费用。
                    </div>
                    <div class="contact-select">
                      <div class="select-header">

                        <span class="select-text">电话号码或昵称</span>
                      </div>
                      <OzonCustomInput v-model="form.socialPhone" label="可以找到您的电话号码或昵称" placeholder="请输入" />
                    </div>
                    <div class="button-group">
                      <el-button class="back-btn" @click="handleBack">返回</el-button>
                      <el-button type="primary" class="next-btn" @click="handleNext">下一步</el-button>
                    </div>
                  </div>
                </template>

                <!-- 第四步表单 -->
                <template v-if="currentStep === 4">
                  <div class="document-info">
                    <div class="info-tip">
                      以下任何文件都可以：
                      <ul>
                        <li>来自商业登记处的有关特定法人的信息摘录</li>
                        <li>法人注册证书</li>
                        <li>经营许可证</li>
                      </ul>
                    </div>
                    <div class="upload-area">
                      <el-upload
v-if="!form.certificateUrl" class="upload-box" drag :action="uploadUrl"
                        :show-file-list="false" :limit="1" :on-success="handleUploadSuccess"
                        :on-error="handleUploadError" :before-upload="beforeUpload" accept=".jpg,.png,.pdf">
                        <div class="upload-content">
                          <el-icon class="upload-icon">
                            <Upload />
                          </el-icon>
                          <div class="text-container">
                            <div class="upload-text">请选择文件或将文件拖到此区域</div>
                            <div class="upload-tip">格式为 JPG, PNG, PDF，大小不超过 32 MB</div>
                          </div>
                        </div>
                      </el-upload>

                      <div v-else class="file-preview">
                        <div class="file-info">
                          <el-icon class="file-icon">
                            <Document />
                          </el-icon>
                          <span class="file-name">{{ getFileName(form.documentUrl) }}</span>
                        </div>
                        <el-button class="delete-btn" @click="handleRemoveFile">
                          <el-icon>
                            <Delete />
                          </el-icon>
                        </el-button>
                      </div>
                    </div>
                    <div class="button-group">
                      <el-button class="back-btn" @click="handleBack">返回</el-button>
                      <el-button type="primary" class="next-btn" @click="handleNext">下一步</el-button>
                    </div>
                  </div>
                </template>

                <!-- 第五步表单 -->
                <template v-if="currentStep === 5">
                  <div class="payment-info">
                    <div class="info-tip">
                      请在支付系统页面绑定钱包到账户。如果您还没有钱包，请在那里创建。稍后，在"合同"标签页上，您可以连接所有其他支付方式。
                    </div>
                    <div class="payment-select">
                      <div class="select-group">
                        <OzonCustomDrop
v-model="form.ewallet" label="电子钱包" :options="[
                          { label: 'LianLian Pay', value: 'LianLian Pay' },
                          { label: 'Pingpong Pay', value: 'Pingpong Pay' }
                        ]" />
                        <div class="currency-box">
                          <div class="currency-label">货币</div>
                          <div class="currency-value">CNY/CNH</div>
                          <el-icon class="info-icon">
                            <InfoFilled />
                          </el-icon>
                        </div>
                      </div>
                      <div class="payment-tip">只有在"合同"标签页接受要约后，才能更改支付方式</div>
                    </div>
                    <div class="button-group">
                      <el-button class="back-btn" @click="handleBack">返回</el-button>
                      <el-button type="primary" class="next-btn" @click="handleNext">完成</el-button>
                    </div>
                  </div>
                </template>
              </div>
            </div>
          </div>
        </div>

        <div class="title-group">
          <div class="group-item">
            <div class="ozon-h1">卖家排行榜</div>
            <div class="titlt-bar">
              <OzonTitleBar :title="'带有价格指数的商品份额'" :value="'< 1%'" />
            </div>
          </div>
          <div class="group-item color-bg">
            <div class="price-index">
              <p class="title">价格指数</p>
              <p class="percentage">0 %</p>
              <p class="info">有利</p>
              <p class="description">指数影响商品在搜索结果中的排名</p>
            </div>
          </div>
          <div class="group-item color-bg">
            <div class="price-index">
              <p class="title">登上顶端</p>
              <p class="percentage">我们建议</p>
              <p class="info">以增加销售额</p>
              <p class="description">开启推广</p>
            </div>
          </div>
          <div class="group-item color-bg">
            <div class="price-index">
              <p class="title">取消百分比</p>
              <p class="percentage">-.-- &nbsp;&nbsp;-.--</p>
              <p class="info">今天 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 昨天</p>
              <p class="description">指标应低于 %</p>
            </div>
          </div>
          <div class="group-item color-bg">
            <div class="price-index">
              <p class="title">逾期发货</p>
              <p class="percentage">-.-- &nbsp;&nbsp;-.--</p>
              <p class="info">今天 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 昨天</p>
              <p class="description">指标应低于 %</p>
            </div>
          </div>
          <div class="group-item">
            <div class="ozon-h1">FBS订单 </div>
            <div class="titlt-bar">
              <OzonTitleBar :title="'等待备货'" :value="'0'" />
            </div>
            <div class="titlt-bar">
              <OzonTitleBar :title="'等待发运'" :value="'0'" />
            </div>
            <div class="titlt-bar">
              <OzonTitleBar :title="'运输中'" :value="'0'" />
            </div>
          </div>
        </div>
      </div>
      <div>
        <div class="ozon-h1">新的</div>
        <div class="ozon-home-FPB"></div>
        <div class="home-emit"></div>
      </div>
    </div>

    <!-- 上传状态提示 -->
    <div v-if="uploadStatus.show" class="upload-status-tip">
      <div class="upload-status-content" :class="uploadStatus.type">
        <div class="status-icon">
          <el-icon v-if="uploadStatus.type === 'uploading'" class="loading">
            <Loading />
          </el-icon>
          <el-icon v-else-if="uploadStatus.type === 'success'" class="success">
            <CircleCheckFilled />
          </el-icon>
          <el-icon v-else-if="uploadStatus.type === 'error'" class="error">
            <CircleCloseFilled />
          </el-icon>
        </div>
        <span class="status-text">{{ uploadStatus.message }}</span>
        <el-progress 
          v-if="uploadStatus.type === 'uploading'"
          :percentage="uploadProgress" 
          :show-text="false"
          :stroke-width="2"
          class="upload-progress"
        />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import OzonTitleBar from '../components/OzonTitleBar.vue'
import { Upload, Document, Delete, InfoFilled, Loading, CircleCheckFilled, CircleCloseFilled } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import OzonCustomDrop from '@/views/Ozon/components/OzonCustomDrop.vue'
import { addCompanyInfoApi } from '@/api/ozon/warehouse'

const userInfo = JSON.parse(localStorage.getItem('userInfo') as string)

const currentStep = ref(1)

const uploadUrl = import.meta.env.VITE_UPLOAD_URL

const form = ref({
  userId: userInfo.id,
  country: userInfo.country,//公司名称
  creditId: userInfo.creditId,//统一社会信用代码
  registereCountry: userInfo.registereCountry,//国家
  payTaxesCode: '91350100M000100Y43',//公司纳税人识别号
  addressCity: '',//城市
  address1: '',//地址
  isAdd: userInfo.isAdd,//是否添加
  address: computed(() => {
    return form.value.addressCity + form.value.address1
  }),
  socialPhone: '',//电话号码或昵称
  certificateUrl: '',//文件
  ewallet: '',//钱包
})

// 上传状态
const uploadStatus = ref({
  show: false,
  type: 'uploading' as 'uploading' | 'success' | 'error',
  message: ''
})

// 上传进度
const uploadProgress = ref(0)

const handleNext = async () => {
  if (currentStep.value < 5) {
    currentStep.value++
  } else {
    const res = await addCompanyInfoApi(form.value)
    console.log(res)
    localStorage.setItem('userInfo', JSON.stringify(res))
    form.value.isAdd = 1
    ElMessage.success('提交成功')
    // 刷新当前页面
    // window.location.reload()
  }
}

const handleBack = () => {
  currentStep.value--
}

// 显示上传状态提示
const showUploadStatus = (type: 'uploading' | 'success' | 'error', message: string) => {
  uploadStatus.value = {
    show: true,
    type,
    message
  }
  
  // 成功或失败状态3秒后自动隐藏
  if (type !== 'uploading') {
    uploadProgress.value = 100
    setTimeout(() => {
      uploadStatus.value.show = false
      uploadProgress.value = 0
    }, 3000)
  }
  // 上传中状态添加进度效果
  else {
    uploadProgress.value = 0
    const interval = setInterval(() => {
      if (uploadProgress.value < 90) {
        uploadProgress.value += 10
      } else {
        clearInterval(interval)
      }
    }, 500)
  }
}

// 修改文件上传相关函数
const beforeUpload = (file: File) => {
  const isValidType = ['application/pdf', 'image/jpeg', 'image/png'].includes(file.type)
  const isLt32M = file.size / 1024 / 1024 < 32

  if (!isValidType) {
    ElMessage.error('只能上传 PDF、JPG 或 PNG 格式的文件!')
    return false
  }
  if (!isLt32M) {
    ElMessage.error('文件大小不能超过 32MB!')
    return false
  }
  showUploadStatus('uploading', '正在上传文件...')
  return true
}

const handleUploadSuccess = (response: any) => {
  uploadStatus.value.show = false
  uploadProgress.value = 100
  form.value.certificateUrl = response.data
  const fileName = getFileName(response.data)
  ElMessage.success(`文件 ${fileName} 上传成功`)
  showUploadStatus('success', '文件上传成功')
}

const handleUploadError = () => {
  uploadStatus.value.show = false
  uploadProgress.value = 0
  showUploadStatus('error', '上传失败，请重试')
  form.value.certificateUrl = ''
  uploadRef.value?.clearFiles()
}

const handleRemoveFile = () => {
  form.value.certificateUrl = ''
  uploadRef.value?.clearFiles()
  uploadStatus.value.show = false
  uploadProgress.value = 0
}

// 获取文件名
const getFileName = (url: string) => {
  if (!url) return ''
  return url.split('/').pop() || url
}
</script>

<style scoped lang="less">
div {
  box-sizing: border-box;
}

.page {
  padding-top: 30px;
  width: 100%;
  background-color: #FFF;

  .main {
    width: 1400px;
    margin: 0 auto;
    display: flex;
  }
}

.ozon-h1 {
  height: 44px;
  padding-bottom: 11px;
  padding-top: 11px;
  font-size: 17px;
  line-height: 22px;
  color: #0d1d2d;
  font-weight: 600;
}

.ozon-h2 {
  font-weight: 400;
  font-size: 15px;
  line-height: 24px;
  font-variant-numeric: normal;
  margin: 0 0 24px;
}

.ozob-imgs {
  display: flex;
  width: 800px;
  height: 300px;
  justify-content: space-between;

  .left-img {
    height: 300px;
    width: 384px;
    border-radius: 25px;
    background: radial-gradient(50% 50% at 50% 50%, rgba(113, 188, 255, .5) 21.87%, rgba(246, 248, 251, 0) 100%);

    .img {
      &:hover {
        scale: 1.1;
      }

      height: 300px;
      width: 384px;
      height: 300px;
      border-radius: 25px;
      background-size: 100% 100%;
      background-image: url('@/assets/imgs/ozon/home-left-img.png');
    }
  }

  .right-img {
    height: 300px;
    width: 384px;
    border-radius: 25px;
    background: radial-gradient(50% 50% at 50% 50%, rgba(113, 188, 255, .5) 21.87%, rgba(246, 248, 251, 0) 100%);

    .img {
      &:hover {
        scale: 1.1;
      }

      height: 300px;
      width: 384px;
      height: 300px;
      border-radius: 25px;
      background-size: 100% 100%;
      background-image: url('@/assets/imgs/ozon/home-right-img.png');
    }
  }
}

.title-group {
  display: flex;
  width: 800px;
  justify-content: space-between;
  flex-wrap: wrap;
  margin-bottom: 100px;

  .color-bg {
    background-color: #f5f7fa;
    border-radius: 25px;

    .price-index {
      width: 100%;
      height: 100%;
      padding: 10px 30px;
    }

    .title {
      margin: 0;
      padding: 5px 0;
      font-size: 18px;
      font-weight: 700;
      color: #333;
    }

    .percentage {
      font-size: 24px;
      font-weight: 800;
      color: #0c1d2d;
      margin: 10px 0;
    }

    .info {
      margin: 0;
      font-size: 16px;
      font-weight: 500;
      color: #333;
    }

    .description {
      margin: 0;
      font-size: 14px;
      color: #888;
      margin-top: 10px;
    }
  }

  .group-item {
    height: 200px;
    width: 384px;
    margin-top: 30px;
  }
}

.titlt-bar {
  width: 384px;
  height: 44px;
  margin-bottom: 5px;
}

.ozon-home-FPB {
  width: 160px;
  height: 200px;
  margin-top: 20px;
  background-size: 100% 100%;
  background-image: url('@/assets/imgs/ozon/home-FPB.png');
}

.home-emit {
  width: 480px;
  height: 360px;
  background-size: 100% 100%;
  margin-top: 40px;
  background-image: url('@/assets/imgs/ozon/home-emit.png');
}

.steps {
  margin-top: 30px;
  display: flex;
  flex-direction: column;
  gap: 20px;

  .step {
    display: flex;
    align-items: center;
    gap: 15px;
    color: #666;

    &.active {
      color: #005bff;

      .step-number {
        background-color: #005bff;
        color: white;
      }
    }

    .step-number {
      width: 24px;
      height: 24px;
      border-radius: 50%;
      background-color: #e4e7ed;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 14px;
    }

    .step-text {
      font-size: 16px;
    }
  }
}

.welcome-section {
  height: 480px;
  box-sizing: border-box;
  border-radius: 25px;
  border: 1px solid #E4E7ED;
  margin-bottom: 30px;

  .welcome-container {
    display: flex;

    .left-section {
      width: 250px;
      height: 100%;
      border-right: 1px solid #E4E7ED;
      padding: 30px;
    }

    .right-section {
      flex: 1;
      padding: 30px;
      height: 100%;

      .main-title {
        margin: 0;
        font-size: 32px;
        font-weight: bold;
        color: #333;
        margin-bottom: 12px;
      }

      .sub-title {
        font-size: 16px;
        color: #666;
        margin-bottom: 40px;
      }

      .form-content {
        display: flex;
        flex-direction: column;
        gap: 24px;

        .button-group {
          display: flex;
          gap: 12px;
          margin-top: 20px;
        }

        .back-btn {
          width: 120px;
          height: 40px;
          border: 1px solid #dcdfe6;

          &:hover {
            border-color: #005bff;
            color: #005bff;
          }
        }

        .next-btn {
          width: 120px;
          height: 40px;
          margin-top: 0;
          background-color: #005bff;
          border: none;

          &:hover {
            background-color: #0046cc;
          }
        }
      }
    }
  }
}

.contact-info {
  .info-tip {
    background-color: #f0f7ff;
    padding: 16px;
    border-radius: 8px;
    color: #333;
    font-size: 14px;
    line-height: 1.5;
    margin-bottom: 24px;
  }

  .contact-select {
    margin-bottom: 24px;

    .select-header {
      display: flex;
      align-items: center;
      gap: 8px;
      margin-bottom: 16px;



      .select-text {
        font-size: 16px;
        color: #333;
      }
    }
  }
}

.document-info {
  .info-tip {
    background-color: #f0f7ff;
    padding: 16px;
    border-radius: 8px;
    color: #333;
    font-size: 14px;
    line-height: 1.5;
    margin-bottom: 24px;

    ul {
      margin: 8px 0 0 20px;
      padding: 0;

      li {
        margin-bottom: 4px;
      }
    }
  }

  .upload-area {
    margin-bottom: 24px;

    .upload-box {
      :deep(.el-upload) {
        width: 100%;
      }

      :deep(.el-upload-dragger) {
        width: 100%;
        height: 100px;
        border: 2px dashed #dcdfe6;
        border-radius: 8px;

        &:hover {
          border-color: #005bff;
        }
      }
    }

    .upload-content {
      padding: 12px;
      text-align: center;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 16px;

      .upload-icon {
        font-size: 32px;
        color: #999;
      }

      .text-container {
        text-align: left;

        .upload-text {
          font-size: 14px;
          color: #333;
          margin-bottom: 4px;
        }

        .upload-tip {
          font-size: 12px;
          color: #999;
        }
      }
    }

    .file-preview {
      width: 100%;
      height: 100px;
      border: 2px solid #e4e7ed;
      border-radius: 8px;
      padding: 0 16px;
      display: flex;
      align-items: center;
      justify-content: space-between;

      .file-info {
        display: flex;
        align-items: center;
        gap: 8px;

        .file-icon {
          font-size: 24px;
          color: #999;
        }

        .file-name {
          font-size: 14px;
          color: #333;
          word-break: break-all;
        }
      }

      .delete-btn {
        padding: 8px;
        color: #999;
        border: none;

        &:hover {
          color: #f56c6c;
          background: transparent;
        }
      }
    }
  }
}

.payment-info {
  .info-tip {
    background-color: #f0f7ff;
    padding: 16px;
    border-radius: 8px;
    color: #333;
    font-size: 14px;
    line-height: 1.5;
    margin-bottom: 24px;
  }

  .payment-select {
    margin-bottom: 24px;

    .select-group {
      display: flex;
      gap: 16px;
      margin-bottom: 8px;

      .currency-box {
        flex: 1;
        display: flex;
        align-items: center;
        border-bottom: 1px solid #dcdfe6;

        .currency-label {
          color: #999;
          font-size: 12px;
        }

        .currency-value {
          color: #333;
          font-size: 14px;
        }

        .info-icon {
          color: #999;
          font-size: 16px;
          cursor: pointer;

          &:hover {
            color: #005bff;
          }
        }
      }
    }

    .payment-tip {
      font-size: 12px;
      color: #999;
      margin-top: 8px;
    }
  }
}

.upload-status-tip {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 9999;

  .upload-status-content {
    display: flex;
    align-items: center;
    padding: 12px 20px;
    border-radius: 4px;
    color: #fff;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    &.uploading {
      background: rgba(0, 0, 0, 0.75);

      .loading {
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
    }

    .upload-progress {
      width: 60px;
      margin-left: 8px;
      
      :deep(.el-progress-bar__inner) {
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
</style>
