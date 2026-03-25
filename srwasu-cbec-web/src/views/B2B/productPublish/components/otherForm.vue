<!--
 * @Author: lijiangdong
 * @Date: 2024-01-31 18:03:34
 * @LastEditTime: 2024-02-04 14:24:30
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\components\otherForm.vue
 * @Description: 特殊服务及其它表单
-->

<template>
  <el-form ref="localFormDataRef" :model="localFormData" :rules="rules" label-width="130px" class="basic-form" status-icon>
    <div class="basic-form-title">
      <span class="item-title">特殊服务及其它</span>
      <span class="item-title-small">系统自动填写内容来自“同店商品复制”，以标题加粗形式展示，修改后取消加粗</span>
    </div>
    <div class="basic-form-body">
      <el-form-item label="样品服务设置">
        <div>
          <el-radio-group v-model="localFormData.sampleServiceSettings">
            <el-radio :label="1" size="large">支持样品服务</el-radio>
            <el-radio :label="0" size="large">不支持</el-radio>
          </el-radio-group>
          <p class="text-small p-tips">支持在线拿样，有助承接买家需求并提升交易概率；设置样品后，您需要设置对应的运费模板</p>
          <div class="radio-change" v-if="localFormData.sampleServiceSettings == '1'">
            <el-form-item label="单次最多索样数量" class="m-t-20px">
              <el-input type="number" v-model="localFormData.maxSearchNumber" style="width: 280px" />
              <span class="p-l-10px">{{ localFormData.measurementName }}</span>
            </el-form-item>
            <el-form-item label="样品单价" class="m-t-20px" v-if="localFormData.productSpecificationsColor[0].value === ''">
              <el-input type="number" v-model="localFormData.samplePrice" style="width: 280px">
                <template #prepend>US $</template>
              </el-input>
              <span class="p-l-10px">{{ localFormData.measurementName }}</span>
            </el-form-item>
            <div v-else class="m-t-10px">
              <el-table :data="localFormData.productSpecificationsColor" border style="width: 100%">
                <el-table-column prop="value" label="颜色" />
                <el-table-column prop="price" label="价格">
                  <template #default="scope">
                    <span v-if="scope.row.disabledSample">{{ scope.row.priceSample }}</span>
                    <el-input v-else type="number" v-model="scope.row.priceSample" placeholder="请输入价格" style="width: 130px" />
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="100">
                  <template #default="{ row }">
                    <el-button type="text" size="small" @click="row.disabledSample = !row.disabledSample">{{ row.disabledSample ? '已禁用' : '已启用' }}</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <el-form-item label="样品包描述" class="m-t-20px">
              <el-input v-model="localFormData.sampleDescription" show-word-limit type="textarea" maxlength="150" style="width: 280px" />
            </el-form-item>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="商品溯源">
        <div>
          <el-radio-group v-model="localFormData.productTraceability">
            <el-radio :label="1" size="large">支持溯源(推荐)</el-radio>
            <el-radio :label="0" size="large">不支持</el-radio>
          </el-radio-group>
          <p class="text-small p-tips">请确保该商品为下游电商平台同款，且支持买家通过下游平台的商品编码检索（前台场景搭建中）</p>
          <div class="radio-change" v-if="localFormData.productTraceability == '1'">
            <el-form-item label="下游平台" class="m-t-20px">
              <el-select v-model="localFormData.downstreamPlatforms" filterable placeholder="可选择或输入" style="width: 280px">
                <el-option v-for="item in downstreamList" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="下游平台商品编码" class="m-t-20px">
              <el-input v-model="localFormData.downstreamCode" placeholder="例如 亚马逊ASIN码：B00xxxxx" show-word-limit maxlength="50" style="width: 280px" />
              <span class="p-l-10px"><a>如何填写?</a></span>
            </el-form-item>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="支持定制">
        <div>
          <el-radio-group v-model="localFormData.supportFlag">
            <el-radio :label="1" size="large">支持定制（推荐）</el-radio>
            <el-radio :label="0" size="large">不支持</el-radio>
          </el-radio-group>
          <p class="text-small p-tips">设置与表达定制能力，有助承接需要订制的买家需求与提升沟通效率</p>
          <div class="radio-change" v-if="localFormData.supportFlag == '1'">
            <el-form-item label="定制内容" class="m-t-20px">
              <div>
                <div>已选择0项/5项</div>
                <el-checkbox-group v-model="checkboxI" @change="handleCheckedCitiesChange" class="p-l-20px">
                  <el-checkbox class="check-box" :label="item.name" v-for="(item, index) in supportList" :key="index">
                    <span class="check-box-text">{{ item.name }}</span>
                    <el-input type="number" v-model="item.value" placeholder="请输入最小起定量" style="width: 200px" />
                    <span class="p-l-10px">{{ localFormData.measurementName }}</span>
                    <el-icon class="m-l-10px" color="#333" v-if="index > 2" @click="delSupport(index)">
                      <Delete />
                    </el-icon>
                  </el-checkbox>
                </el-checkbox-group>
                <div class="p-l-20px m-t-10px">
                  <el-input placeholder="自定义服务名称" v-model="supportName" show-word-limit maxlength="50" style="width: 200px" />
                  <el-button class="m-l-10px" round @click="addCheckbox">+添加</el-button>
                </div>
              </div>
            </el-form-item>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="私域品服务">
        <div>
          <el-radio-group v-model="localFormData.privateFlag">
            <el-radio :label="1" size="large">私域产品</el-radio>
            <el-radio :label="0" size="large">不支持</el-radio>
          </el-radio-group>
        </div>
      </el-form-item>
    </div>
  </el-form>
</template>

<script lang="ts" setup>
import { ref } from "vue";
import { page as dictPage } from '@/api/B2B/dict/index'
import { Delete } from '@element-plus/icons-vue'


const handleCheckedCitiesChange = (val: any) => {
  localFormData.value.supportContent = val.map((item: string) => {
    return supportList.value.find((i) => i.name === item)
  })
}
const supportList = ref<Array<{ value: string, name: string }>>([
  { value: '', name: 'LOGO定制' },
  { value: '', name: '外包装定制' },
  { value: '', name: '图案定制' },
])
const checkboxI = ref<Array<string>>([]);
const supportName = ref('')
const addCheckbox = () => {
  if (supportName.value === '') {
    return
  }
  if (supportList.value.length >= 8) {
    return
  }
  const isRepeat = supportList.value.some(item => item.name === supportName.value)
  if (isRepeat) {
    return
  }
  supportList.value.push({
    value: '',
    name: supportName.value
  })
  // 清空
  supportName.value = ''
}
const delSupport = (index: number) => {
  supportList.value.splice(index, 1)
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
  if (localFormData.value.supportContent.length > 0) {
    checkboxI.value = [];
    localFormData.value.supportContent.forEach((item: any) => {
      checkboxI.value.push(item.name)
      const index = supportList.value.findIndex(i => i.name === item.name)
      if (index === -1) {
        supportList.value.push(item)
      } else {
        supportList.value[index].value = item.value
      }
    })
  }
  localFormData.value = props.modelValue;
});
watchEffect(() => {
  emits('update:modelValue', localFormData.value);
});

const pageLocation = ref({
  pageNo: 1,
  pageSize: 100,
  type: 9
})

const measurementList = ref<Array<{ id: string, name: string }>>([]);
const getdictData = async () => {
  const res = await dictPage(pageLocation.value)
  measurementList.value = res.list
  console.log(res)
}
onMounted(() => {
  getdictData()
})

// downstreamList
const downstreamList = ref<Array<{ value: string, label: string }>>([
  { value: 'AE', label: 'AE' },
  { value: 'Amazon', label: 'Amazon' },
  { value: 'Costco', label: 'Costco' },
  { value: 'Ebay', label: 'Ebay' },
  { value: 'Frainger', label: 'Frainger' },
  { value: 'Home Depot', label: 'Home Depot' },
  { value: 'Houzz', label: 'Houzz' },
  { value: 'Lazada', label: 'Lazada' },
  { value: "'Lowe's", label: "Lowe's" },
  { value: 'Shopee', label: 'Shopee' },
  { value: 'Walmart', label: 'Walmart' },
  { value: 'Wayfair', label: 'Wayfair' },
  { value: 'Wish', label: 'Wish' },
])

</script>

<style lang="scss" scoped>
::v-deep(input[type="number"]) {
  appearance: textfield;
}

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
</style>
