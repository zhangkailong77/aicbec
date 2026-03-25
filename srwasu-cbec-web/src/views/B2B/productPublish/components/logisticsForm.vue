<!--
 * @Author: lijiangdong
 * @Date: 2024-01-27 11:30:58
 * @LastEditTime: 2024-02-04 14:05:30
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\components\logisticsForm.vue
 * @Description: 拆分页面表单,物流信息
-->
<template>
  <el-form ref="ruleFormRef" :model="localFormData" :rules="rules" label-width="130px" class="basic-form" status-icon>
    <div class="basic-form-title">
      <span class="item-title">物流信息</span>
    </div>
    <div class="basic-form-body">
      <el-form-item label="每个商品长宽高（含包装" prop="length">
        <div class="flex">
          <el-input type="number" v-model="localFormData.length" placeholder="长" style="width: 100px" />
          CM X
          <el-input type="number" v-model="localFormData.width" placeholder="宽" style="width: 100px" />
          CM X
          <el-input type="number" v-model="localFormData.height" placeholder="高" style="width: 100px" />
          CM / {{ localFormData.measurementName }}
        </div>
      </el-form-item>
      <el-form-item label="每件商品毛重" prop="grossWeight">
        <div>
          <div>
            <el-input type="number" v-model="localFormData.grossWeight" placeholder="请输入数量" style="width: 230px" />
            KG / {{ localFormData.measurementName }}
          </div>
          <div class="text-small"> 精确到小数点后三位 </div>
        </div>
      </el-form-item>
      <el-form-item label="发货期">
        <div class="teables-border">
          <div class="teables">
            <div class="teables-title">
              <span class="input-width">数量({{ localFormData.measurementName }})</span>
              <span class="input-width">预计时间(天)</span>
              <span class="del-width"></span>
            </div>
            <div class="teables-body" v-for="(item, index) in localFormData.productDelivery" :key="index">
              <div class="teables-body-item">
                <div class="input-width">
                  <span class="form-icon">≤</span>
                  <el-input type="number" v-model="item.num" style="width: 130px" />
                </div>
                <div class="input-width">
                  <el-input type="number" v-model="item.time" style="width: 130px" />
                </div>
                <div class="del-width">
                  <img v-show="localFormData.productDelivery?.length > 1" @click="removeDelivery(index)" class="form-icon" width="15" height="15" src="data:image/png;base64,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" alt="" />
                </div>
              </div>
            </div>
            <div class="teables-footer">
              <el-button type="primary" text @click="addDelivery" v-if="localFormData.productDelivery?.length < 3">新增数量区间</el-button>（可设置不超过 3 个区间数量）
            </div>
          </div>
          <div class="teables-right">
            <div class="teables-title">
              <span>预览({{ localFormData.measurementName }})</span>
            </div>
            <span style="line-height: 20px">
              请根据不同起订量设置合理发货期（<a>发货期如何计算</a>）注意：发货期将作为订单约定进入信保保障流程，请务必设置合理发货时间，避免因订单未能按期发货，导致的纠纷退款和由此引起的平台处罚，账户清退等（<a>相关处罚规则</a>）。
            </span>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="运费模板" prop="freightTemplate">
        <el-select v-model="localFormData.freightTemplate" filterable placeholder="可选择或输入" style="width: 240px" text-color="#ff6e01">
          <el-option v-for="item in freightTemplateList" :key="item.id" :label="item.templeteName" :value="item.id" text-color="#ff6e01" />
        </el-select>
        <el-button type="primary" text @click="openFreightTemplate">快捷生成运费模板</el-button>
      </el-form-item>
      <el-form-item label="包装方式">
        <el-input show-word-limit maxlength="1500" type="textarea" v-model="localFormData.productPackage" placeholder="请输入内容" />
      </el-form-item>
      <el-form-item label="包装图片">
        <div>
          <div class="text-small">支持jpg 、png。文件大小：小于2MB</div>
          <div class="flex m-t-10px">
            <div class="img-item" v-for="(item, index) in fileList" :key="index">
              <el-image :src="item" class="package-img" :preview-src-list="fileList" />
              <div class="del-btn" @click="delImage(index)">
                <el-icon color="#bbb" :size="30">
                  <CircleCloseFilled />
                </el-icon>
              </div>
            </div>
            <el-upload v-if="fileList.length < 2" :show-file-list="false" :on-change="handleChange" :auto-upload="false" accept=".jpg, .jpeg, .png" list-type="picture-card">
              <!-- <img v-if="localFormData.packageImg" :src="localFormData.packageImg" class="avatar" /> -->
              <el-icon class="img-uploader-icon">
                <Plus />
              </el-icon>
            </el-upload>
          </div>
        </div>
      </el-form-item>
    </div>
  </el-form>


  <!-- 运费模板弹窗 -->
  <el-dialog title="快捷生成运费模板" v-model="dialogVisible" width="1000px" append-to-body :before-close="handleClose" destroy-on-close>
    <div class="dialog-body">
      <el-form label-width="120px">
        <el-form-item label="运费模板名称">
          <el-col :span="5">
            <el-input v-model="freightForm.templeteName" placeholder="请输入运费模板名称" />
          </el-col>
        </el-form-item>

        <el-form-item label="发货地">
          <el-button type="primary" plain>中国大陆</el-button>
        </el-form-item>
        <el-form-item label="发货地邮编">
          <el-col :span="5">
            <el-input v-model="freightForm.shippingCode" placeholder="请输入发货地邮编" />
          </el-col>
        </el-form-item>
        <el-form-item label="解决方案">
          <div>
            <div>
              <span v-for="(item, index) in solutionList" :key="index" @click="checkSolution(item.value)" :class="item.value === solutionActive ? 'c-btn primary' : 'c-btn'">{{ item.label }}</span>
            </div>
            <div v-show="solutionActive === '0'">
              <p class="dialog-text">适配行业/商品：服装、流行配饰、鞋帽、箱包、礼品工艺品、运动户外用品、包装&印刷、宠物用品等行业中的普货商品。</p>
              <p class="dialog-text">解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</p>
            </div>
            <div v-show="solutionActive === '1'">
              <p class="dialog-text">适配行业/商品：手表、蓝牙耳机、智能穿戴设备、美容仪器、家用小电器等</p>
              <p class="dialog-text">电池和配套电池，功率≤100Wh。（大功率不适用）</p>
              <p class="dialog-text">解决方案中的线路是系统推荐组合，包含快递/小包/多式联运。若快捷模板中的解决方案无法满足您的诉求，请自行去新建模板或快捷创建后去编辑修改。特殊的商品请务必先咨询物流服务商确保可承运再进行配置。</p>
            </div>
            <div v-show="solutionActive === '2'">
              <p class="dialog-text">适配行业/商品：口红、眼影、玻尿酸、沐浴露，洗发水、肥皂、墨水、笔类、香薰蜡烛等。</p>
              <p class="dialog-text">本套解决方案不适合含酒精类产品。</p>
            </div>
            <div v-show="solutionActive === '3'">
              <p class="dialog-text">适配行业/商品：眼镜</p>
            </div>
          </div>
        </el-form-item>
        <el-form-item label="运费调整比例">
          <div>
            <el-input-number v-model="freightForm.rate" controls-position="right" />
            <P class="dialog-text">买家支付运费 = 平台运费 * 运费调整比例</P>
            <P class="dialog-text">例如：阿里物流运费是 100 USD，则向买家展示和收取运费为 120 USD</P>
          </div>
        </el-form-item>
        <div class="illustrate">
          <p class="dialog-text">说明</p>
          <p class="dialog-text">1: 关于目的国国家 系统已自动将对应运力线可承运的国家默认选中，如需更改可配置完成之后进入编辑页面进行修改。</p>
          <p class="dialog-text">2: 关于发货地仓库 系统根据发货地邮编对仓到门的运力线进行了智能选择，如需更改可配置完成之后进入编辑页面进行修改。</p>
        </div>
      </el-form>
      <div class="dialog-btn">
        <el-button type="primary" @click="creatTemplate">创建</el-button>
      </div>
    </div>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref } from "vue";
import { Plus, CircleCloseFilled } from '@element-plus/icons-vue'
import { page as freightPage, create as freightCreate, FormFace } from '@/api/B2B/freight/index'
import { ElNotification, UploadProps } from 'element-plus';
import { uploadImgs } from '@/api/B2B/attestation/index'

const fileList = ref([]);
// 图片选取和上传
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  if (uploadFile.raw && uploadFile.raw.size > 2 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过2M',
    });
    return;
  }

  if (fileList.value && fileList.value.length >= 6) {
    ElNotification.warning({
      title: '最多只能上传2张产品图片',
    });
  } else {
    const res = await uploadImgs({ file: uploadFile.raw })
    console.log(res.data)
    fileList.value.push(res.data as never);
    console.log('fileList: ', fileList.value)
    localFormData.value.packageImg = fileList.value.join(',')
  }
};
const delImage = (index) => {
  fileList.value.splice(index, 1)
  localFormData.value.productSpecificationsImg = fileList.value.join(',')
}

const solutionActive = ref('1')
const solutionList = ref([
  {
    value: "0",
    label: "普货解决方案（一件代发专区适用）",
  },
  {
    value: "1",
    label: "带电解决方案（一件代发专区适用）",
  },
  {
    value: "2",
    label: "美容个护解决方案",
  },
  {
    value: "3",
    label: "眼镜解决方案",
  },
]);

// checkSolution
const checkSolution = (val: string) => {
  solutionActive.value = val
  freightForm.value.solution = val
  console.log('checkSolution', val)
}


const dialogVisible = ref<boolean>(false)

const handleClose = (done: any) => {
  done()
}

const openFreightTemplate = () => {
  dialogVisible.value = true
  console.log('openFreightTemplate')
}

const removeDelivery = (index: number) => {
  localFormData.value.productDelivery.splice(index, 1);
  console.log('removeDelivery', index)
}

const addDelivery = () => {
  localFormData.value.productDelivery.push({
    num: "",
    time: "",
  });
}

const pageLocation = ref({
  pageNo: 1,
  pageSize: 100
})
const freightTemplateList = ref<FormFace[]>([])
const getFreightData = async () => {
  const res = await freightPage(pageLocation.value);
  console.log('res: ', res)
  freightTemplateList.value = res.list
  console.log('freightTemplateList: ', freightTemplateList.value)
}

onMounted(() => {
  getFreightData()
})

// 继承FormFace
const freightForm = ref<FormFace>({
  shippingLocation: '中国大陆',
  shippingCode: '',
  solution: '',
  rate: null,
  templeteName: ""
})

const creatTemplate = async () => {
  const res = await freightCreate(freightForm.value)
  console.log('creatTemplate', res)
  dialogVisible.value = false
  getFreightData()
}

// 对数据进行绑定
const emits = defineEmits(['update:modelValue'])
const props = defineProps({
  modelValue: {
    type: Object,
    default: () => ({})
  },
});
const localFormData = ref(props.modelValue)
watchEffect(() => {
  if (localFormData.value.packageImg.length > 0) {
    fileList.value = localFormData.value.packageImg.split(',')
  }
  localFormData.value = props.modelValue;
});
watchEffect(() => {
  emits('update:modelValue', localFormData.value);
});
</script>

<style lang="scss" scoped>
a {
  color: #5584ff;
  cursor: pointer;

  &:hover {
    color: #5584ff;
    text-decoration: underline;
  }
}

.flex {
  display: flex;
}

.p-tips {
  width: 100%;
  font-size: 12px;
  color: #999;
}

.page-title {
  width: 100%;
  padding: 0 20px;
  box-sizing: border-box;
}

.flex-bet {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.flex-center {
  display: flex;
  align-items: center;
}

.basic-form {
  padding: 0;
  border-radius: 20px;

  .basic-form-title {
    width: 100%;
    padding: 30px 20px;
    border-bottom: 1px solid rgb(230 230 230);
    box-sizing: border-box;
  }

  .basic-form-body {
    width: 80%;
    padding: 30px 0;
    margin: 0 auto;
    box-sizing: border-box;
  }

  .form-icon {
    margin-left: 5px;
  }

  .input-body {
    display: flex;
    width: 100%;
    align-items: center;
    margin-top: 10px;
  }

  .add-btn {
    margin-top: 20px;

    p {
      font-size: 12px;
      font-weight: 400;
      color: #999;
    }
  }
}

.text {
  font-size: 12px;
  line-height: 24px;
  color: #999;
}

.img-list {
  margin-top: 10px;

  img {
    width: 130px;
    height: 130px;

    &+img {
      margin-left: 20px;
    }
  }
}

.bor {
  padding-top: 10px;
  font-size: 14px;
  color: #bbb;
  border-top: 1px dashed #999;
}

.custom-icon {
  padding: 0 8px;
}

.editor-body {
  width: 100%;
}

.editor-insert {
  width: 300px;
  height: 500px;
  padding: 0 20px;
  border: 1px solid #ccc;
  box-sizing: border-box;
}

.check-box {
  width: 100%;
  margin-top: 15px;
}

.check-box-text {
  display: inline-block;
  width: 120px;
}

.teables-border {
  display: flex;
  width: 100%;
  border: 1px solid #d8d8d8;
  border-radius: 6px;
}

.teables-right {
  width: 25%;
  padding-left: 10px;
  border-left: 1px solid #d8d8d8;
  box-sizing: border-box;

  .teables-title {
    display: flex;
    width: 100%;
    height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
  }

  .teables-body-item {
    display: flex;
    height: 45px;
    padding: 0 10px;
    line-height: 45px;
    box-sizing: border-box;
  }

  .preview {
    width: 100%;
  }
}

.item-title {
  font-size: 18px;
}

.item-title-small {
  padding-left: 10px;
  font-size: 14px;
  color: #999;
}

.teables-border {
  display: flex;
  width: 100%;
  border: 1px solid #d8d8d8;
  border-radius: 6px;
}

.teables-right {
  width: 25%;
  padding-left: 10px;
  border-left: 1px solid #d8d8d8;
  box-sizing: border-box;

  .teables-title {
    display: flex;
    width: 100%;
    height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
  }

  .teables-body-item {
    display: flex;
    height: 45px;
    padding: 0 10px;
    line-height: 45px;
    box-sizing: border-box;
  }

  .preview {
    width: 100%;
  }
}

.teables {
  width: 75%;
  border-radius: 6px;

  .teables-title {
    display: flex;
    width: 100%;
    height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
    box-sizing: border-box;

    span {
      padding-left: 10px;
    }

    .input-width {
      width: 50%;
    }

    .del-width {
      width: 10%;
    }
  }

  .teables-body {
    width: 100%;
    height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
    box-sizing: border-box;

    .teables-body-item {
      display: flex;
      height: 45px;
      padding: 0 10px;
      line-height: 45px;
      box-sizing: border-box;

      .input-width {
        width: 50%;
      }

      .del-width {
        width: 10%;
      }
    }
  }

  .img-uploader .avatar {
    display: block;
    width: 178px;
    height: 178px;
  }
}

.dialog-body {
  .c-btn {
    display: inline-block;
    height: 30px;
    padding: 0 10px;
    margin: 0 10px;
    font-size: 12px;
    line-height: 30px;
    color: #333;
    vertical-align: top;
    cursor: pointer;
    background: #f4f4f4;
    border: 1px solid #fff;
    border-radius: 4px;
    box-sizing: border-box;

    &.primary {
      color: #1047f5;
      background: #e9eeff;
      border: 1px solid #1047f5;
    }
  }

  .illustrate {
    padding: 0 20px;
    padding-top: 10px;
    margin-top: 10px;
    border-top: 1px solid #ddd;
  }

  .dialog-text {
    margin: 0;
    color: #999;
  }

  .dialog-btn {
    display: flex;
    align-items: center;
    justify-content: center;
    padding-top: 20px;
  }
}

.img-item {
  position: relative;
  width: 148px;
  height: 148px;
  margin-right: 20px;
  overflow: hidden;
  border: 1px solid rgb(230 230 230);
  border-radius: 4px;

  .package-img {
    width: 148px;
    height: 148px;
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
</style>
