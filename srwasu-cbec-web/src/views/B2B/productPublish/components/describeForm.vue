<!--
 * @Author: lijiangdong
 * @Date: 2024-01-27 11:19:32
 * @LastEditTime: 2024-02-04 10:58:21
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\components\describeForm.vue
 * @Description: 拆分页面表单,商品描述
-->

<template>
  <el-form ref="ruleFormRef" :model="localFormData" label-width="130px" class="basic-form" status-icon>
    <div class="basic-form-title">
      <span class="item-title">商品描述</span>
    </div>
    <div class="basic-form-body">
      <el-form-item label="产品图片">
        <div>
          <div class="flex-center">
            <el-button class="select-btn" round>
              浏览
              <el-upload :show-file-list="false" :auto-upload="false" :on-change="handleChange" multiple
                accept=".jpg, .jpeg, .png" list-type="picture-card" class="upload-btn" />
            </el-button>
            <el-tooltip placement="right" effect="light">
              <template #content>
                <div style="max-width: 240px; padding: 10px">请发布实物拍摄商品，确保发布商品图片享有所有权或者经授权使用，避免盗图处罚。具体查看
                  <a>《图片制作规范》</a> <a>《图片盗用处理规则》</a>。
                </div>
              </template>
              <img style="margin-left: 10px" width="16" height="16"
                src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" />
            </el-tooltip>
          </div>
          <div class="text">
            单张不超过5M,支持jpeg，jpg，png格式; <br />
            建议图片大于640*640，主题鲜明、图片清晰、提升买家满意度；<a>查看图片质量规范</a><br />
            您已同意图片守护服务协议；为图片添加守护可有效防止图片被盗；<a>查看协议</a>
            &nbsp;&nbsp;<a>图片守护使用说明</a>
          </div>
          <div class="img-list">
            <draggable v-model="fileList" @start="drag = true" @end="drag = false" animation="500">
              <template #item="{ element, index }">
                <div class="img-item">
                  <el-upload :show-file-list="false" :on-change="handleChange" :auto-upload="false" multiple
                    accept=".jpg, .jpeg, .png" list-type="picture-card">
                    <div class="imgs1">
                      <img :src="element" alt="" />
                    </div>
                  </el-upload>
                  <div class="del-btn" @click="delImage(index)">
                    <el-icon color="#bbb" :size="30">
                      <CircleCloseFilled />
                    </el-icon>
                  </div>
                </div>
              </template>
            </draggable>
            <img v-for="(_, index) in (6 - fileList.length)" :key="index"
              src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAKwAAACsBAMAAAAUH1rrAAAABGdBTUEAALGPC/xhBQAAAAFzUkdCAK7OHOkAAAASUExURf////f4+uzt8ers8sPFzuXm66s6ICMAAAK3SURBVGje7ZvhTuswDIXbSfzvLuI/S+QXCOwNyn/Ibd//Va597E2MFZRmqcR0bbbBNOnb6Yl9kmmie9mkuq2w+w3KsY51rGMd61jHOtaxjnWsYx3rWMf+b9ihW1d9GbZbW4517L1g91tgd8c5D82x/cz1d2iNfRLs/N4aO2s1xu4MO2yDfW+LfdoW+3FX2MYmPBj2+S4azMYhbzO8H5tETW4eNV1//BRgvz7GfYt0bD02oFbgS7GJsZEf902xKUZQmX8YmqpNKeIewmE99Ue1+GFw+lZw/zhPI1e52mh65fayLJiAXIFNJDeCXtyuBffH8VxvxQ0mpvID45M4EsIXLo2fq1StLtm5z5h9YcRuuqCOfalaOpkrXhDG4/CN1FVqY8hgQ2+ED3Yq6Kev1GJvgREXohLREMrdXVHL1arSKJKDOEu6iLxuD+NC9eWdgKYVplohDRHDsEgtVgsqiWq8QcZ8SC1Si71NGjQhqA3yPMPm6Sa1aAOZgwRrNc543SKNt3ib1Fw1mHVK68ofIcw3qZXl0mSATnQFBNNrvbdkExC1gzMMJkPXqxUGLhmitc9ywBvwS9XeWsygsygYGb9E/FSrFjkrAtVVvpPOGpqXpjpvhUqnVMA6BYtg7gaWPFerTZaNOVggsPYIc+QKpipvsSvYlg5o1KtPNmpXq1asNlgqnC5eRkK1wuCpzlu0lzYWjwadtcLyfMUtVQuwtFe0RI8Wj8FqrssE06pskSyewAh54OdTTSbY3oAGS2oJQjcjxqB+rDsnnDZ1XqOsI0yINELzXrq74pxAKk7nNureoG+kLTfXnRN0v9VlE3bW401WZ/KF3DXnBN3IdPVIk8eOeppEtNbb/WGp4MKfc/GHdAbqJ/W2XxAMnX9L4ljHOtaxjnWsYx3rWMc61rGOdaxjfz/2nv6L8x8/o4481XCirQAAAABJRU5ErkJggg=="
              alt="" />
          </div>
        </div>
      </el-form-item>
      <el-form-item label="产品详情描述">
        <div>
          <div class="text">
            智能编辑全新升级（查看<a>新手教程</a>和<a>FAQ</a>) <br />
            1.多图模块一键上传多张图片，单图模块一图多链，营销模块一键勾选推荐商品，提升商详流量利用率
            <br />
            2.批量投放推荐商品至多个商品，提升营销效率 <br />
            3.新增视频模块 <br />
            4.建议保持图片尺寸为750px（宽）*800px（高），表格的尺寸宽度为750px，超出750px的部分将无法展示。
            <br />
          </div>
        </div>
      </el-form-item>
      <div class="flex">
        <div class="editor-body">
          <TinymceEditor :value="localFormData.productDescription" @update:value="updateContent" :toolbar="editorToolbar"
            ref="tinymceRef" />
        </div>
        <div class="editor-insert">
          <p>导航模板</p>
          <el-select v-model="editorSelect" placeholder="请选择" style="width: 180px" :clearable="true">
            <el-option v-for="item in editorSelectList" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <p v-for="(item, index) in navigationList" :key="index" @click="insertContent(item.label)">{{ item.label }}</p>
        </div>
      </div>
    </div>
  </el-form>
</template>

<script lang="ts" setup>
import { ref } from "vue";
import { CircleCloseFilled } from '@element-plus/icons-vue'
import TinymceEditor from '@/components/TinymceEditor/index.vue'
import draggable from 'vuedraggable'
import { ElNotification, UploadProps } from 'element-plus';
import { uploadImgs } from '@/api/B2B/attestation/index'


const fileList = ref([]);

// 图片选取和上传
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  if (uploadFile.raw && uploadFile.raw.size > 5 * 1024 * 1024) {
    ElNotification.warning({
      title: '图片大小不能超过5M',
    });
    return;
  }

  if (fileList.value && fileList.value.length >= 6) {
    ElNotification.warning({
      title: '最多只能上传6张产品图片',
    });
  } else {
    const res = await uploadImgs({ file: uploadFile.raw })
    console.log(res.data)
    fileList.value.push(res.data as never);
    console.log('fileList: ', fileList.value)
    localFormData.value.productSpecificationsImg = fileList.value.join(',')
  }
};
const delImage = (index) => {
  fileList.value.splice(index, 1)
  localFormData.value.productSpecificationsImg = fileList.value.join(',')
}



// 拖动部分
const drag = ref(false)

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
  console.log('1', localFormData)
  if (props.modelValue.productSpecificationsImg) {
    fileList.value = props.modelValue.productSpecificationsImg.split(',')
  }
  localFormData.value = props.modelValue;
});
watchEffect(() => {
  console.log('2', localFormData)
  emits('update:modelValue', localFormData.value);
});


const editorToolbar = [
  'undo redo codesample bold italic underline strikethrough link alignleft aligncenter alignright alignjustify',
  'bullist numlist outdent indent removeformat forecolor backcolor |formatselect fontselect fontsizeselect image preview'
]

const navigationList = [
  {
    label: 'Product Description',
    value: 'Product Description'
  },
  {
    label: 'Our Services',
    value: 'Our Services'
  },
  {
    label: 'Company Information',
    value: 'Company Information'
  },
  {
    label: 'Packaging & Shipping',
    value: 'Packaging & Shipping'
  },
  {
    label: 'FAQ',
    value: 'FAQ'
  }
]

const editorSelectList = [
  {
    label: '普通',
    value: '普通'
  },
  {
    label: '精选',
    value: '精选'
  },
  {
    label: '新品',
    value: '新品'
  }
]


const updateContent = (v: string) => {
  localFormData.value.productDescription = v
}

const tinymceRef = ref<any>(null)
const insertContent = (content) => {
  content = '<div style="padding: 8px 0; border-bottom: 1px solid #ddd;" data-mce-style="padding: 8px 0; border-bottom: 1px solid #ddd;" contenteditable="false"><span style="background-color: #ddd; pointer-events: none; color: #333; font-weight: bold; padding: 8px 10px; line-height: 12px;" data-mce-style="background-color: #ddd; pointer-events: none; color: #333; font-weight: bold; padding: 8px 10px; line-height: 12px;" contenteditable="false">' + content + '</span></div>'
  tinymceRef.value.insert(content)
}

const editorSelect = ref('普通')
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

.upload-btn {
  position: absolute;
  inset: 0;
  opacity: 0;

  ::v-deep(.el-upload) {
    width: 100%;
    height: 100%;
  }
}

.select-btn {
  position: relative;
}


.img-list {
  display: flex;

  ::v-deep(div) {
    display: inline-block;
    width: 100%;
    height: 100%;
  }

  .img-item {
    position: relative;
    display: inline-block;
    width: 130px;
    height: 130px;
    margin-right: 20px;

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
}</style>
