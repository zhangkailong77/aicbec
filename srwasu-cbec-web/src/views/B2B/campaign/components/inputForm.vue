<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-22 14:54:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-23 15:31:18
 * @FilePath: inputForm.vue
 * @Descripttion: 
-->
/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-22 14:54:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-22 14:56:04
 * @FilePath: inputForm.jsx
 * @Descripttion: 
 */
<template>
  <el-tooltip class="tooltipDom" raw-content effect="light" placement="right" trigger="click" ref="tooltipRef" >
    <template #content>
      <div style="width: 400px" @click="visible = true">
        <el-row v-if="type == 'select'">
          <el-col :span="24">
            <div>
              <el-radio-group v-model="radio">
                <el-radio label="0">

                  <div style="display: flex; align-items: center">
                    <span> 行业智能出价</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px">系统提供行业智能出价和手动出价两种方式。
                          行业智能出价，将基于行业出价水平、您的预
                          算、流量质量等为您智能调价，并通过机器学
                          习为您获取更多转化效果；手动出价，点击价
                          格=总消耗/总点击量，系统将给出出价建议，
                          并基于您的出价为您智能调整出价。受限于价
                          格限定、流量竞争环境变化等因素，手动设置
                          出价，可能会错失部分高价值流量，优化能力
                          弱于行业智能出价。</div>
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </span>
                    </el-tooltip>
                  </div>
                </el-radio>
                <el-radio label="1">
                  <div style="display: flex; align-items: center">
                    <span> 手动出价</span>
                    <el-tooltip class="box-item" effect="light" placement="bottom">
                      <template #content>
                        <div style="max-width: 250px">您当前设置的出价为您的计划最高出价，最低
                          出价默认3元，系统将在您投放时，根据您的
                          流量转化率智能出价；</div>
                      </template>
                      <span style="padding-top: 5px; padding-left: 5px">
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </span>
                    </el-tooltip>
                  </div>
                </el-radio>
              </el-radio-group>
            </div>
          </el-col>



        </el-row>

        <el-row :gutter="10">
          <el-col :span="12" v-if="type == 'input'">
            <el-input v-model="inputVal" />
          </el-col>

          <el-col :span="5">
            <el-button
style="width: 72px; height: 26px" @click="handlerAction('ok')" color="#409eff" plain
              round>确定</el-button>
          </el-col>
          <el-col :span="5">
            <el-button
style="width: 72px; height: 26px" @click="handlerAction('cancle')" color="#606266" plain
              round>取消</el-button>
          </el-col>
          <el-col :span="24" v-if="type == 'select' && radio == '1'">
            <div style="display: flex;align-items: center;padding: 5px;">
              <span style="padding-right: 5px;">￥</span>
              <el-input v-model="inputVal" style=" width: 50%" />
            </div>
          </el-col>
          <el-col :span="24" v-if="type == 'select' && radio == '1'">
            <div>
              <span>{{ selectValue || '' }}</span>
              <span style="padding-right: 20px;"> Top10平均出价：￥ 8 </span>
              <el-tooltip append-to="" :teleported="true" raw-content effect="light" placement="top-end"  trigger="click" ref="tooltipRef2">
                <template #content>
                  <el-card style="width: 574px;" @click="tooltipRef.onOpen()">
                    <el-tabs class="demo-tabs">
                      <el-tab-pane label="推荐行业">
                        <el-cascader-panel
                          ref="cascaderRef"
                          v-model="cascaderForm.value" 
                          :options="store.$state.sellIndustry" 
                          :props="{
                            label: 'title',
                            value: 'title',
                            children: 'children',
                          }" 
                          size="large" />
                      </el-tab-pane>
                      <el-tab-pane label="全部行业">
                        <el-cascader-panel
                          ref="cascaderRef"
                          v-model="cascaderForm.value" 
                          :options="store.$state.allIndustry" 
                          :props="{
                            label: 'title',
                            value: 'title',
                            children: 'children',
                          }" 
                          size="large" />
                      </el-tab-pane>
                    </el-tabs>
                    <el-space :size="12">
                      <el-button
style="width: 72px; height: 26px" @click="handlerSubmit('ok')" color="#409eff" plain
                        round>确定</el-button>
                      <el-button
style="width: 72px; height: 26px" @click="handlerSubmit('cancle')" color="#606266" plain
                        round>取消</el-button>

                    </el-space>
                  </el-card>
                </template>
                <el-link :underline="false" @click="handlerOpen2">
                  更换行业
                  <el-icon>
                    <ArrowDown />
                  </el-icon>
                </el-link>
              </el-tooltip>

            </div>
          </el-col>
        </el-row>
      </div>
    </template>
    <el-icon :size="12">
      <Edit @click="handlerOpen" />
    </el-icon>
  </el-tooltip>

</template>
<script setup>

import { Edit, QuestionFilled, ArrowDown } from '@element-plus/icons-vue'
import {useB2bStore} from '@/store/modules/b2b'
const store = useB2bStore()
const emits = defineEmits(['update:value', 'update:visiable', 'submit'])
const props = defineProps({
  value: {
    type: String,
    default: ''
  },
  row: {
    type: Object,
    default: () => { }
  },
   name: {
    type: String,
    default: ''
  },
  type: {
    type: String,
    default: 'input'
  }
})
const cascaderForm = reactive({
  value:[],
  label:[]
})
const visible2= ref(false)
const visible= ref(false)
const selectValue = ref('')
const cascaderRef = ref()
const radio = ref(props.value  ? '1' :  '0')
const tooltipRef = ref(null)
const tooltipRef2 = ref(null)
const inputVal = ref(props.value)

const handlerAction = (type) => {
  if (type == 'ok') {
    if(radio.value == '0'){
      inputVal.value=''
    }
    emits('update:value', inputVal.value)
    emits('submit', props.name, inputVal.value, { row: props.row })
  }
  tooltipRef.value.onClose()
}

const handlerOpen = () => {
  inputVal.value = props.value
  tooltipRef.value.onOpen()

}
const handlerOpen2 = () => {
  tooltipRef2.value.onOpen()
  tooltipRef.value.onOpen()
}
const handlerSubmit = (type) => {
  if (type == 'ok') {
    console.log(cascaderForm,'cascaderForm--')
    if(cascaderForm.value?.length>0){
      selectValue.value = cascaderForm.value[cascaderForm.value.length - 1]
    }
    
  }
  tooltipRef2.value.onClose()

}


</script>