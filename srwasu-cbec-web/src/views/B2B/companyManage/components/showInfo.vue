<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 15:25:07
 * @FilePath: showInfo.vue
 * @Descripttion: 
-->

<template>
  <div class="production-capacity">
    <el-form
ref="ruleFormRef" :rules="rules" label-width="200px" class="production-capacity-ruleForm" :size="formSize"
      status-icon label-suffix=":" label-position="right">
      <el-form-item label="公司标志" prop="companyLogo">
        <div style="display: flex">
          <div class="img-box">
            <el-image :src="baseInfo.companyLogo" v-if="baseInfo?.companyLogo" style="width: 100%;height: 100%">
              <template #placeholder>
                <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                </div>
              </template>
            </el-image>
          </div>
          <div class="upload-box">
            <el-upload
:show-file-list="false" class="upload-demo" :auto-upload="false" :limit="1"
              @change="handlerSelect($event, 'companyLogo', 0)">
              <template #trigger>
                <el-button size="small">从我的电脑上传</el-button>
              </template>
            </el-upload>
            <p style="padding: 0; margin: 0; font-size: 12px; color: #888">仅支持jpg png图片，且文件小于200K，建议像素：100（宽），100（高）</p>
            <div class="smallimg3">
              <img
@click="tipsShow = !tipsShow"
                src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB4AAAAdCAYAAAC9pNwMAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAAEnQAABJ0Ad5mH3gAAAIHSURBVEhL7ZXbL0NBEMb9/29CxCURDzwQkaCIEE1IlEQvNE2pujRuUeISpUWdsb9lTk6x7Ykj9dIvmXS7M7Nfd+abbZf8EzrEbUOHuG3oELcNoYjfvLrcVM6leJmU9PGSJPanZW130hrrdGnZ+oghNgxaEldfKnJyk5etwwWJ50dlITsgs9s9MpPptsaaPXzEEEtOKzQlVtLVvXGJZXoltmNIcn2ymO+Xpb1Ba6zZw0cMsWHIncSUTEm5lZLFiyOydjjWYOzpjyBWyZuV3UlMvygdt1DS5cKQFMoJqZnb1F4fzacx81m42rA+JSeHXM5wwUmMWOgbJVTSg+sta5mzRd/uqmV5fL6z+0pODrmc4YKTGPUiGvrHgVj2fEWSJzH/O1aulMQz8eWHkr9HDrmo3QUnMWOivQ0Sqa3sD0vqdF7uq5dSeb6V4ueNMe01Z7jgJGZGGRctc9Ag3SxN2f6+1J9MjxMNfnLI5QwXfkXMTWuG0PNeJXcRt6oO+iMRNys1ovqAZ9df/ZFKjTC+iktt/WjCqDhpbf144pvfF5cRqAtO4p/GSW31YNQfJ9ZBH7GRxsn1gGCp0zkjrAcrLvodJCU20gPiejIhQNX6XLIOkhIb6ckE//InoVBySkffEA23Ylww1uzhIyYMKWhJDCgZ/UIsqJ0xYUYx1qgXHzHNyhtEKOK/h8g7lZ/K9x4QJh4AAAAASUVORK5CYII=" />
              <div class="tips" v-show="tipsShow">
                <header></header>
                <div class="content">
                  阿里巴巴强烈推荐您能够把贵公司的公司标志上传到网上，向买家展示良好的公司形象。切勿随便上传动物照片、联系信息、产品图片或个人照片。
                </div>
              </div>
            </div>
            <el-button size="small" type="text" @click="deleteAll('companyLogo')">删除</el-button>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="公司详细信息" prop="companyDetails">
        <el-col :span="8">
          <el-input type="textarea" v-model="baseInfo.companyDetails" maxlength="4000" />
          <div class="tips-title">剩余：
            <span style="color: red">{{ 4000 - baseInfo.companyDetails.length }}</span> ;
          </div>
          <div class="tips-title">请简要描述您公司的核心优势，如：我们有20年的设计研发经验</div>
        </el-col>
      </el-form-item>
      <el-form-item label="公司形象展示图" prop="companyDisplayImage">
        <div class="upload-card" style="padding: 10px; border: 1px solid #ccc">
          <header>
            <el-upload
:show-file-list="false" class="upload-demo" :auto-upload="false" :limit="3"
              @change="handlerSelect($event, 'companyDisplayImage', index)">
              <template #trigger>
                <el-button size="small">从我的电脑上传</el-button>
              </template>
            </el-upload>
            <span style="padding: 0 5px">|</span>
            <el-button type="text" size="small" @click="deleteAll('companyDisplayImage')">
              全部删除
            </el-button>
          </header>
          <p style="padding: 0; margin: 0; font-size: 12px; color: #888">仅支持jpg png图片，且文件小于200K，建议像素：100（宽），100（高）</p>
          <el-divider border-style="dashed" />
          <div class="img-boxs">
            <div class="img-item" :key="i" v-for="(its, i) in companyDisplayImageList">
              <el-image :src="its" v-if="its" style="width: 100%;height: 100%">
                <template #placeholder>
                  <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                  </div>
                </template>
              </el-image>
              <div class="delAction">
                <el-button type="text" size="small" @click="handlerDelete('companyDisplayImage', i)">删除</el-button>
              </div>
            </div>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="是否参加过展会或将要参加展会" prop="factoryList">
        <el-col :span="8">
          <el-radio label="1" size="large" v-model="radio" name="radio">是</el-radio>
          <section class="form-card-box" v-if="radio == '1'">
            <div class="form-card-item" v-for="(item, index) in ruleForm" :key="index">
              <main class="main">
                <el-form-item label="参展展会名称" prop="exhibitionName">
                  <el-col :span="16">
                    <el-input v-model="item.exhibitionName" />
                  </el-col>
                </el-form-item>
                <el-form-item label="参展展会时间" prop="exhibitionYear">
                  <el-row :gutter="10">
                    <el-col :span="8">
                      <el-select v-model="item.exhibitionYear">
                        <el-option :label="its" :value="its" v-for="its in yearsList" :key="its" />
                      </el-select>
                    </el-col>
                    <el-col :span="8">
                      <el-select v-model="item.exhibitionMonth">
                        <el-option :label="its" :value="its" v-for="its in monthsList" :key="its" />
                      </el-select>
                    </el-col>
                  </el-row>
                </el-form-item>
                <el-form-item label="展会举办国家/地区" prop="exhibitionCountry">
                  <el-select v-model="item.exhibitionCountry" class="m-2" placeholder="请选择展会举办国家/地区">
                    <el-option v-for="itec in countryList" :key="itec.value" :label="itec.label" :value="itec.value" />
                  </el-select>
                </el-form-item>
                <el-form-item label="展会详情" prop="exhibitionContent">
                  <el-col :span="16">
                    <el-input type="textarea" v-model="item.exhibitionContent" maxlength="240" />
                    <div class="tips-title">剩余：
                      <span style="color: red">{{ 240 - item.exhibitionContent?.length }}</span>
                      ;
                    </div>
                    <div class="tips-title">请简要描述您公司的核心优势，如：我们有20年的设计研发经验</div>
                  </el-col>
                </el-form-item>
                <el-form-item label="参展照片" prop="exhibitionImg">
                  <div class="upload-card">
                    <header>
                      <el-upload
:show-file-list="false" class="upload-demo" :limit="3" :auto-upload="false"
                        @change="handlerSelect($event, 'exhibitionImg', index)">
                        <template #trigger>
                          <el-button size="small">从我的电脑上传</el-button>
                        </template>
                      </el-upload>
                      <span style="padding: 0 5px">|</span>
                      <el-button type="text" size="small" @click="deleteAll('exhibitionImg', index)">
                        全部删除
                      </el-button>
                    </header>
                    <p style="padding: 0; margin: 0; font-size: 12px; color: #888">图片建议上传尺寸16：9，最大 2M ，支持JPG和PNG格式</p>
                    <el-divider border-style="dashed" />
                    <div class="img-boxs">
                      <div class="img-item" v-for="(its, i) in exhibitionImgList[index]" :key="i">
                        <el-image :src="its" v-if="its" style="width: 100%;height: 100%">
                          <template #placeholder>
                            <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中...">
                            </div>
                          </template>
                        </el-image>
                        <div class="delAction">
                          <el-button
type="text" size="small"
                            @click="handlerDelete('exhibitionImg', index, i)">删除</el-button>
                        </div>
                      </div>
                    </div>
                  </div>
                </el-form-item>
              </main>
              <div class="right-action" v-if="index == 0">
                <span style="padding-left: 10px">
                  <el-icon>
                    <Plus @click="addForm('ruleForm')" />
                  </el-icon>
                </span>
                <span style="padding-left: 10px" v-if="ruleForm.length > 1">
                  <el-icon>
                    <Minus @click="removeForm" />
                  </el-icon>
                </span>
              </div>
            </div>
          </section>
          <el-radio label="0" size="large" v-model="radio" name="radio">否</el-radio>
        </el-col>
      </el-form-item>
    </el-form>
  </div>
</template>

<script lang="ts" setup>
import { page as dictPage } from '@/api/B2B/dict/index'
import { uploadImgs } from '@/api/B2B/attestation/index'
import dayjs from 'dayjs'
import { FormFace, del as showInfoDel } from '@/api/B2B/company/exhibition'
import { Plus, Minus } from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
//
defineExpose({
  initData,
  submit
})
interface RuleForm {
  companyLogo: string
  companyDetails: string
  companyDisplayImage: string
}
// data
const baseInfo = ref<RuleForm>({
  companyLogo: '',
  companyDetails: '',
  companyDisplayImage: ''
})
const companyDisplayImageList = ref<string[]>(['', '', ''])
const ruleFormRef = ref<FormInstance>()
const radio = ref<string>('1')
const formSize = 'default'
const tipsShow = ref<boolean>(false)
const rules = reactive<FormRules<RuleForm>>({})
const exhibitionImgList = ref<string[][]>([['', '', '']])

const ruleForm = ref<FormFace[]>([
  {
    comid: 0,
    exhibitionName: '',
    exhibitionYear: 0,
    exhibitionMonth: 0,
    exhibitionCountry: '',
    exhibitionContent: '',
    exhibitionImg: ''
  }
])
const countryList = ref<{ label: string; value: string }[]>([])
const yearsList: string[] = []
const monthsList: string[] = []
listLoad()
// function
async function loadCountryList() {
  const res = await dictPage({ pageNo: 1, pageSize: 100, type: 10 })
  countryList.value = res.list.map((itc) => {
    return { label: itc.name, value: itc.id + '' }
  })
}
function listLoad() {
  let year: number = Number(dayjs().format('YYYY'))
  let num: number = year - 1801
  for (let i = 0; i <= num; i++) {
    yearsList.push(`${year - i}`)
    if (i < 12) {
      monthsList.push(`${i + 1}`)
    }
  }
}

const addForm = (str) => {
  switch (str) {
    case 'ruleForm':
      ruleForm.value.push({
        comid: 0,
        exhibitionName: '',
        exhibitionYear: 0,
        exhibitionMonth: 0,
        exhibitionCountry: '',
        exhibitionContent: '',
        exhibitionImg: ''
      })
      exhibitionImgList.value.push(['', '', ''])
      break
  }
}
const removeForm = async () => {
  if (ruleForm.value[ruleForm.value.length - 1]?.id) {
    const res = await showInfoDel({ id: ruleForm.value[ruleForm.value.length - 1]?.id })
    if (res) {
      ruleForm.value.splice(ruleForm.value.length - 1, 1)
    }
    ElNotification({
      title: '提示',
      message: res ? '删除成功' : '删除失败',
      type: res ? 'success' : 'error'
    })
  } else {
    ruleForm.value.splice(ruleForm.value.length - 1, 1)
  }
}
const handlerSelect = async (uploadFile, str, index) => {
  switch (str) {
    case 'companyLogo':
      const res = await uploadImgs({ file: uploadFile.raw })
      if (res.data) {
        baseInfo.value.companyLogo = res.data
      }
      break
    case 'companyDisplayImage':
      let indes: number = companyDisplayImageList.value.findIndex((itc) => !itc)
      if (indes != -1) {
        const res2 = await uploadImgs({ file: uploadFile.raw })
        if (res2.data) {
          companyDisplayImageList.value[indes] = res2.data
          baseInfo.value.companyDisplayImage = companyDisplayImageList.value
            .filter((itv) => itv)
            .join(',')
        }
      } else {
        return ElMessage({
          showClose: true,
          message: '请删除图片重新上传',
          type: 'info'
        })
      }

      break
    case 'exhibitionImg':
      let indev: number = exhibitionImgList.value[index].findIndex((itc) => !itc)
      if (indev != -1) {
        const res3 = await uploadImgs({ file: uploadFile.raw })
        if (res3.data) {
          exhibitionImgList.value[index][indev] = res3.data
          ruleForm.value[index].exhibitionImg = exhibitionImgList.value
            .filter((itv) => itv)
            .join(',')
        }
      } else {
        return ElMessage({
          showClose: true,
          message: '请删除图片重新上传',
          type: 'info'
        })
      }
      break
  }
}
const deleteAll = (str, index) => {
  switch (str) {
    case 'companyLogo':
      baseInfo.value[str] = ''
      break
    case 'companyDisplayImage':
      companyDisplayImageList.value = ['', '', '']
      baseInfo.value.companyDisplayImage = ''
      break
    case 'exhibitionImg':
      exhibitionImgList.value[index] = ['', '', '']
      ruleForm.value[index].exhibitionImg = ''
      break
  }
}
const handlerDelete = async (str, index, indes) => {
  switch (str) {
    case 'companyDisplayImage':
      companyDisplayImageList.value[index] = ''
      baseInfo.value.companyDisplayImage = companyDisplayImageList.value.join(',')
      break
    case 'exhibitionImg':
      exhibitionImgList.value[index][indes] = ''
      ruleForm.value[index].exhibitionImg = exhibitionImgList.value[index].join(',')
      break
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
function initData(data, data2) {
  console.log(data,'是否参加展会------------------11111',data2)
  try {
    loadCountryList()
  } catch {
  } finally {
    if(data?.length > 0){
      ruleForm.value = data
       ruleForm.value.map((itc, index) => {
      initImageList(exhibitionImgList, itc.exhibitionImg, index)
    })
    }else{
      radio.value = '0'
    }
    baseInfo.value = data2
      let imgList: string[] = baseInfo.value.companyDisplayImage.split(',')
    imgList.map((itc, j) => {
      companyDisplayImageList.value[j] = itc
    })
   
    
  }
}

function submit() {
  console.log(ruleForm.value, '提交数据')
  return { showForm: ruleForm.value, baseInfoSon: baseInfo.value }
}
</script>

<style scoped lang="less">
.production-capacity {
  background: #fff;

  .production-capacity-ruleForm {
    :deep(.el-form-item__label) {
      font-weight: 700;
      color: #666;
      font-size: 12px;
    }

    :deep(.el-input, .el-textarea) {
      font-size: 12px;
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
    margin-right: 6px;
    background-image: url('@/assets/imgs/b2b/bg_pic_no_image.gif');
        background-size: 100% 100%;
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
