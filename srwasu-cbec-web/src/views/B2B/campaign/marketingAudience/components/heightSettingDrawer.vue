<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-07 17:58:37
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\marketingAudience\components\heightSettingDrawer.vue
 * @Descripttion: 
-->
<template>
  <el-drawer v-model="isVisiable" :close-on-click-modal="false" size="70%">
    <template #title>
      <span style="font-size: 24px; color: #333">高级设置</span>
    </template>
    <div class="content">
      <div class="tabs">
        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
          <el-tab-pane label="用户管理" name="first">
            <div class="tabs-box">
              <header class="title">
                <span class="sub-title">设置多语言站点投放 设置后次日生效</span>
                <span>（北京时间）</span>
              </header>
              <main class="sub-content">
                <el-checkbox-group v-model="userManger">
                  <div style="width: 100%">
                    <el-row>
                      <el-col :span="3" v-for="item in languageList" :key="item">
                        <el-checkbox size="small" :label="item">{{ item }}</el-checkbox>
                      </el-col>
                    </el-row>
                  </div>
                </el-checkbox-group>
              </main>
            </div>
          </el-tab-pane>
          <el-tab-pane label="多地域投放" name="second">
            <div class="no-open"> 此功能仅对L4级别的直通车用户开放 </div>
          </el-tab-pane>
          <el-tab-pane label="分时段投放" name="third">
            <div class="no-open"> 此功能仅对L4级别的直通车用户开放 </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
    <template #footer>
      <div class="footer-btn">
        <el-button type="primary" round @click="handlerOk"> 确定</el-button>
      </div>
    </template>
  </el-drawer>
</template>
<script setup lang="ts">
const emits = defineEmits(['update:visiable'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const isVisiable = computed({
  set: (val) => {
    emits('update:visiable', val)
  },
  get: () => props.visiable
})
const activeName = ref<string>('first')
const userManger = ref<Array<string | number>>([])

const handlerOk = () => {
  emits('update:visiable', false)
}

// languageList
const languageList = ref<Array<string>>([
  '西班牙语站',
  '葡萄牙语站',
  '法语站',
  '德语站',
  '意大利语站',
  '日语站',
  '俄语站',
  '阿拉伯语站',
  '韩语站',
  '泰语站',
  '越南语站',
  '土耳其语站',
  '荷兰语站',
  '希伯来语站',
  '印尼语站',
  '印地语站',
  '英文站',
])
</script>

<style lang="less" scoped>
.el-drawer {
  background: #f2f2f2;
}

.content {
  .tabs {
    .tabs-box {
      width: 100%;
      height: 380px;
      padding: 30px 0;

      .title {
        color: #333;
        font-size: 12px;

        .sub-title {
          color: rgb(153, 153, 153);
        }
      }

      .sub-content {
        margin-top: 20px;
        width: 100%;
      }
    }

    .no-open {
      line-height: 380px;
      text-align: center;
      width: 100%;
      height: 380px;
      font-size: 12px;
      color: #333;
    }
  }
}

.footer-btn {
  display: flex;
}
</style>
