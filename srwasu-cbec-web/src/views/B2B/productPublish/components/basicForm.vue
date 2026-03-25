<!--
 * @Author: lijiangdong
 * @Date: 2024-01-27 10:33:24
 * @LastEditTime: 2024-03-05 09:47:18
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: basicForm.vue
 * @Description: 拆分页面表单,基础信息
-->

<template>
  <el-form ref="ruleFormRef" :model="localFormData" :rules="rules" label-width="130px" class="basic-form" status-icon>
    <div class="basic-form-title">
      <span class="item-title">基本信息</span>
      <span class="item-title-small" v-if="!onlyShowColor">“智能推荐”内容来自平台大数据推荐，需手动输入；系统自动填写内容来自“同店商品复制”，以标题加粗形式展示，修改后取消加粗</span>
    </div>
    <div class="basic-form-body">
      <el-form-item label="产品名称" prop="productName" v-if="!onlyShowColor">
        <el-col :span="22">
          <el-input maxlength="128" show-word-limit v-model="localFormData.productName" style="width: 100%" />
        </el-col>
        <el-col :span="2">
          <img class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgBAMAAACBVGfHAAAABGdBTUEAALGPC/xhBQAAAAFzUkdCAK7OHOkAAAAqUExURY6OjkdwTI+Pj4+Pj4+Pj4+Pj4+Pj4+Pj5CQkI+Pj4+Pj5CQkJOTk4+Pj6ksgkMAAAAOdFJOU/sAsthwsOjJLYufTBq7GyHk8wAAASBJREFUKM9jEAQB6eUGzFUbwUwGEHGKgaHYnIFhDUxAks2LRUjRYUnCRIiATIFjw0RRRUkOEfaDYIE2C8FiQVFFQXPB5gyQgExCozS3oJCi4IaNEmwHgQLiaax7DUECwrcD0gqBAhN63BmSpriXeKoxlJzgFGSQYREUdJhkxsCQrAliHWSQShQUXCwI0iJoJSgotpBBwFFQ0FIQZIvgZEFBEUaGDUC7WSACDkA3cTMAlUtwQwQ2NAK1MVQBBTggAg1AgeUMQP3SPBCBA0D/TmZgDg0N5w0NDUsNDb1QGhpqwMCspKTOq6SklqSkdKFISckAUwuGoRjWYjgMw+kYngN7fyqS9zECCDMIIYEsighkeDQYQ6MBM6IwohIzslGSAwB0b2YtayU9ywAAAABJRU5ErkJggg==" alt="" />
          <el-tooltip placement="bottom" effect="light">
            <template #content>
              <div style="max-width: 240px; padding: 10px">应包含品名、产品特征（属性）、行业标准、认证和型号等信息，避免罗列和堆砌。
                范例："Full Suspension Mountain Bike"。 <a>如何设置产品名称？</a></div>
            </template>
            <img class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" alt="" />
          </el-tooltip>
        </el-col>
      </el-form-item>
      <el-form-item label="产品关键词" prop="productKeyword" v-if="!onlyShowColor">
        <div class="input-body" v-for="(_, index) in localFormData.productKeyword" :key="index">
          <el-col :span="22">
            <el-input maxlength="128" show-word-limit v-model="localFormData.productKeyword[index]" :placeholder="`${index == 0 ? '请按正确格式填写：“修饰词+产品中心词+应用场景”，例如：“Red 8GB mp3 for sports' : ''}`" style="width: 100%" />
          </el-col>
          <img class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgBAMAAACBVGfHAAAABGdBTUEAALGPC/xhBQAAAAFzUkdCAK7OHOkAAAAqUExURY6OjkdwTI+Pj4+Pj4+Pj4+Pj4+Pj4+Pj5CQkI+Pj4+Pj5CQkJOTk4+Pj6ksgkMAAAAOdFJOU/sAsthwsOjJLYufTBq7GyHk8wAAASBJREFUKM9jEAQB6eUGzFUbwUwGEHGKgaHYnIFhDUxAks2LRUjRYUnCRIiATIFjw0RRRUkOEfaDYIE2C8FiQVFFQXPB5gyQgExCozS3oJCi4IaNEmwHgQLiaax7DUECwrcD0gqBAhN63BmSpriXeKoxlJzgFGSQYREUdJhkxsCQrAliHWSQShQUXCwI0iJoJSgotpBBwFFQ0FIQZIvgZEFBEUaGDUC7WSACDkA3cTMAlUtwQwQ2NAK1MVQBBTggAg1AgeUMQP3SPBCBA0D/TmZgDg0N5w0NDUsNDb1QGhpqwMCspKTOq6SklqSkdKFISckAUwuGoRjWYjgMw+kYngN7fyqS9zECCDMIIYEsighkeDQYQ6MBM6IwohIzslGSAwB0b2YtayU9ywAAAABJRU5ErkJggg==" alt="" />
          <img v-show="localFormData?.productKeyword?.length > 1" @click="removeInput(index)" class="form-icon" width="15" height="15" src="data:image/png;base64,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" alt="" />
          <el-tooltip placement="bottom" effect="light" v-if="index == 0">
            <template #content>
              <div style="max-width: 240px; padding: 10px">应包含品名、产品特征（属性）、行业标准、认证和型号等信息，避免罗列和堆砌。
                范例："Full Suspension Mountain Bike"。 <a>如何设置产品名称？</a></div>
            </template>
            <img class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" alt="" />
          </el-tooltip>
        </div>
        <div class="add-btn">
          <el-button v-if="localFormData?.productKeyword?.length < 3" @click="addKeywords" round>
            +添加产品关键词
          </el-button>
          <p> 请至少填写一个关键词，所有词在搜索排序上权重相同，请不要重复填写。 </p>
        </div>
      </el-form-item>
      <el-form-item label="产品分组" v-if="!onlyShowColor">
        <el-tree-select :props="{ value: 'id', label: 'name' }" v-model="localFormData.productGroup" :data="treeData" check-strictly :render-after-expand="false" style="width: 240px" />
        <el-tooltip placement="bottom" effect="light">
          <template #content>
            <div style="max-width: 240px; padding: 10px">产品组是您在网上公开展示产品的一个集合，您可以根据需要设置多个产品组，将同类产品放在一个产品组里面，方便买家查看。
              每个产品一次只能在一个产品组中。<a>了解更多</a></div>
          </template>
          <img class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" alt="" />

        </el-tooltip>
        <el-button type="primary" text @click="addGroup">添加分组</el-button>
      </el-form-item>
      <div class="bor" v-if="!onlyShowColor">
        <span>-&nbsp;&nbsp;商品属性</span>
        <span>请填写准确、完整地产品属性，以便买家迅速了解产品特征。</span>
      </div>
      <el-form-item class="p-t-20px" label="型号" v-if="!onlyShowColor">
        <el-col :span="8">
          <el-input v-model="localFormData.model" />
        </el-col>
      </el-form-item>
      <el-form-item class="p-t-20px" label="品牌" v-if="!onlyShowColor">
        <el-col :span="8">
          <el-input v-model="localFormData.productBrand" />
        </el-col>
      </el-form-item>
      <el-form-item class="p-t-20px" label="原产地" v-if="!onlyShowColor">
        <el-col :span="8">
          <el-select v-model="localFormData.productOrigin" filterable placeholder="可选择或输入" style="width: 240px">
            <el-option v-for="item in producerList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-col>
      </el-form-item>
      <el-form-item class="p-t-20px" label="自定义属性" v-if="!onlyShowColor">
        <el-col :class="`flex ${index == 0 ? '' : 'p-t-10px'}`" :span="24" v-for="(item, index) in localFormData.attribute" :key="index">
          <el-col :span="5">
            <el-input v-model="item.name" placeholder="属性名称 - 如：Style" />
          </el-col>
          <el-col :span="5" style="margin-left: 20px">
            <el-input v-model="item.value" placeholder="属性值 - 如：Luxury" />
          </el-col>
          <el-col :span="5" style="margin-left: 20px" v-if="localFormData?.attribute?.length > 1">
            <el-icon class="custom-icon" v-if="index == 0" color="rgb(204, 204, 204)">
              <ArrowUp />
            </el-icon>
            <el-icon class="custom-icon" v-else @click="upCoustom(index)">
              <ArrowUp />
            </el-icon>
            <el-icon class="custom-icon" v-if="index == localFormData?.attribute?.length - 1" color="rgb(204, 204, 204)">
              <ArrowDown />
            </el-icon>
            <el-icon class="custom-icon" v-else @click="downCoustom(index)">
              <ArrowDown />
            </el-icon>
            <img @click="delCoustom(index)" class="custom-icon" width="14" height="14" src="data:image/png;base64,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" alt="" />
          </el-col>
        </el-col>
        <el-button class="m-t-20px" v-if="localFormData?.attribute?.length < 10" @click="addCustom" round>
          +点我添加
        </el-button>
        <p class="p-tips">属性名和属性值必须同时填写，例：Style：Luxury</p>
      </el-form-item>
      <div class="bor" v-if="!onlyShowColor">
        <span>产品规格</span>
      </div>
      <el-form-item class="p-t-20px" label="颜色">
        <div width="100%">
          <div class="flex-center color-input" v-for="(item, index) in localFormData.productSpecificationsColor" :key="index" >
            <el-select v-model="localFormData.productSpecificationsColor[index].value"  placeholder="请输入或选择" style="width: 240px" filterable clearable allow-create >
              <el-option v-for="color in colorList" :key="color.value" :label="color.label" :value="color.value">
                <div class="flex items-center">
                  <el-tag :color="color.value" style="margin-right: 8px" size="small" />
                  <span>{{ color.label }}</span>
                </div>
              </el-option>
              <template #tag>
                <el-tag v-for="(color, index2) in localFormData.productSpecificationsColor" :key="index2" :color="color" />
              </template>
            </el-select>
            <el-upload :show-file-list="false" :auto-upload="false" class="color-uploader" :on-change="handleChange" accept=".jpg, .jpeg, .png">
              <img width="30" height="30" v-if="item?.image" :src="item?.image" class="avatar" />
              <el-icon v-else class="color-uploader-icon">
                <Plus />
              </el-icon>
            </el-upload>
            <img v-show="localFormData?.productSpecificationsColor?.length > 1" @click="removeColor(index)" class="form-icon" width="15" height="15" src="data:image/png;base64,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" alt="" />
          </div>
          <el-button class="m-t-10px" @click="addColor" round> +添加 </el-button>
        </div>
      </el-form-item>
    </div>
  </el-form>

  <!-- 弹窗添加分组 弹窗左侧为属性组件单选右侧为输入框,输入分组的名字 -->
  <el-dialog title="添加分组" v-model="addGroupVisible" width="600px">
    <div class="flex">
      <div style="min-width: 300px">
        <p>1. 选择目录</p>
        <el-tree :props="treeProps" :check-strictly="true" node-key="id" ref="dislogTree" :data="treeData" empty-text="暂无目录数据,请先创建" show-checkbox @check-change="handleCheckChange" />
      </div>
      <div>
        <p>2. 创建新分组</p>
        <el-input v-model="addGroupForm.name" placeholder="请输入分组名称" />
        <p>请现在左侧选择一个目录</p>
      </div>
    </div>
    <div class="dialog-footer">
      <el-button @click="addGroupVisible = false">取 消</el-button>
      <el-button type="primary" @click="createGroup">确 定</el-button>
    </div>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { ArrowUp, ArrowDown, Plus } from '@element-plus/icons-vue'

import { FormFace, page as groupPage, create } from '@/api/B2B/group/index'
import { uploadImgs } from '@/api/B2B/attestation/index'
import { page as dictPage } from '@/api/B2B/dict/index'
import { colorList } from '../json/color'
import { ElTree, UploadProps, FormInstance } from 'element-plus';


const treeData = ref<FormFace[]>([])
const addGroupForm = ref<FormFace>({
  name: '',
  parentId: 0,
  id: 0,
  sort: 0,
  status: false,
  level: false,
  url: "",
  createName: ""
})


const pageGroup = ref({
  pageNo: 1,
  pageSize: 100
})

const getGroupData = async () => {
  const res = await groupPage(pageGroup.value)
  treeData.value = res
  console.log(res)
}

const pageLocation = ref({
  pageNo: 1,
  pageSize: 100,
  type: 10
})
const producerList = ref([])
const getLocationData = async () => {
  const res = await dictPage(pageLocation.value)
  producerList.value = res.list
  console.log(res)
}

onMounted(() => {
  getGroupData()
  getLocationData()
})

const addGroupVisible = ref(false)


const addGroup = () => {
  addGroupVisible.value = true
}

const createGroup = async () => {
  console.log(addGroupForm.value)
  await create(addGroupForm.value)
  getGroupData();
}

const treeProps = ref({
  label: 'name',
  children: 'children',
  id: 'id'
})

const emits = defineEmits(['update:modelValue'])
const props = defineProps({
  modelValue: {
    type: Object,
    default: () => ({})
  },
  onlyShowColor: {
    type: Boolean,
    default: false
  }
});
const localFormData = ref(props.modelValue)
watchEffect(() => {
  console.log('1', localFormData)
  localFormData.value = props.modelValue;
});
watchEffect(() => {
  console.log('2', localFormData)
  emits('update:modelValue', localFormData.value);
});

const rules = {
  productName: [
    { required: true, message: '请输入产品名称', trigger: 'blur' },
  ],
  productKeyword: [
    { required: true, message: '请输入内容', trigger: 'blur' }
  ]
}

const addKeywords = () => {
  localFormData.value.productKeyword.push('')
}
const removeInput = (index: number) => {
  localFormData.value.productKeyword.splice(index, 1)
}

const addColor = () => {
  console.log(localFormData.value)
  localFormData.value.productSpecificationsColor.push({
    value: "",
    image: "",
    saleNum: '',
    price: '',
    priceSample: '',
    code: '',
    disabled: false,
    disabledSample: false
  });
};

const removeColor = (index: number) => {
  localFormData.value.productSpecificationsColor.splice(index, 1);
};

// 弹窗属性组件单选
const dislogTree: Ref<ElTree | null> = ref(null);
const num = ref(0)

const handleCheckChange = (data: any, checked: any) => {
  if (dislogTree.value === null) {
    return
  }

  num.value++
  if (num.value === 1) {
    addGroupForm.value.parentId = data.id
    addGroupForm.value.sort = data.children.length
    return;
  }

  if (num.value % 2 === 0) {
    if (checked) {
      dislogTree.value.setCheckedNodes([])
      dislogTree.value.setCheckedNodes([data])
      addGroupForm.value.parentId = data.id
      addGroupForm.value.sort = data.children.length
    } else {
      dislogTree.value.setCheckedNodes([])
    }
  }
}

// 上传文件
const handleChange: UploadProps['onChange'] = async (uploadFile) => {
  const res = await uploadImgs({ file: uploadFile.raw })
  if (res.data) {
    localFormData.value.productSpecificationsColor[localFormData.value.productSpecificationsColor.length - 1].image = res.data
  }
}

// 自定义属性添加删除和移动
const upCoustom = (index: number) => {
  const temp = localFormData.value.attribute[index]
  localFormData.value.attribute[index] = localFormData.value.attribute[index - 1]
  localFormData.value.attribute[index - 1] = temp
}
const downCoustom = (index: number) => {
  const temp = localFormData.value.attribute[index]
  localFormData.value.attribute[index] = localFormData.value.attribute[index + 1]
  localFormData.value.attribute[index + 1] = temp
}
const delCoustom = (index: number) => {
  localFormData.value.attribute.splice(index, 1)
}
const addCustom = () => {
  localFormData.value.attribute.push({
    name: "",
    value: "",
  });
};

const ruleFormRef = ref<FormInstance>();
const validateForm = async () => {
  console.log('验证')
  try {
    return await ruleFormRef.value?.validate()
  } catch (error) {
    return false
  }
}
defineExpose({ validateForm })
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

.color-input+.color-input {
  margin-top: 10px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}
</style>
