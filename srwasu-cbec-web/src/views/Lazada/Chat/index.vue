<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-17 17:44:56
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-11 17:06:58
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="page-view-container">
    <div class="box flex">
      <el-icon class="tableImgTextIcon"><EditPen color='#409eff'/></el-icon>
      <p>欢迎体验新的聊天设置，您可以在这里发送您的反馈</p>
    </div>
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick" style="margin-top: 20px;">
      <el-tab-pane label="用户管理" name="用户管理">
        <div class="box">
          <h3>工作时间</h3>
          <el-row :gutter="20">
            <el-col>
              <div class="flex WorkBox">
                <p style="margin-right: 20px;">工作日</p>
                  <div class="demo-time-range" v-if="from.work.flag">
                    <el-time-select
                      :disabled="from.work.disabled"
                      v-model="from.work.startTime"
                      style="width: 240px"
                      :max-time="from.work.endTime"
                      class="mr-4"
                      placeholder="开始时间"
                      start="08:30"
                      step="00:15"
                      end="18:30"
                     
                    />
                    <el-time-select
                      v-model="from.work.endTime"
                      style="width: 240px"
                      :disabled="from.work.disabled"
                      :min-time="from.work.startTime"
                      placeholder="结束时间"
                      start="08:30"
                      step="00:15"
                      end="18:30"
                    />
                  </div>
                  <div class="demo-time-range" v-else>
                    <el-time-select
                      v-model="from.work.editStart"
                      style="width: 240px"
                      :max-time="from.work.editEnd"
                      class="mr-4"
                      placeholder="开始时间"
                      start="08:30"
                      step="00:15"
                      end="18:30"
                     
                    />
                    <el-time-select
                      v-model="from.work.editEnd"
                      style="width: 240px"
                      :min-time="from.work.editStart"
                      placeholder="结束时间"
                      start="08:30"
                      step="00:15"
                      end="18:30"
                    />
                  </div>
                  <el-icon class="tableImgTextIcon" @click="handlerEditer('work')" v-if="from.work.flag"><EditPen color='#1a71ff'/></el-icon>
                  <el-space v-else>
                    <el-button type="primary" @click="handlerOk('work')">确认</el-button>
                    <el-button @click="handlerCancel('work')">取消</el-button>
                  </el-space>

              </div>
            </el-col>
          </el-row>
            <el-row :gutter="20">
            <el-col>
              <div class="flex WorkBox">
                <p style="margin-right: 35px;">周末</p>
                  <div class="demo-time-range" v-if="from.zhoumo.flag">
                    <el-time-select
                      v-model="from.zhoumo.startTime"
                      style="width: 240px"
                      :disabled="from.zhoumo.disabled"

                      :max-time="from.zhoumo.endTime"
                      class="mr-4"
                      placeholder="开始时间"
                      start="00:00"
                      step="00:15"
                      end="18:30"
                    />
                    <el-time-select
                      v-model="from.zhoumo.endTime"
                      style="width: 240px"
                      :disabled="from.zhoumo.disabled"

                      :min-time="from.zhoumo.startTime"
                      placeholder="结束时间"
                      start="08:30"
                      step="00:15"
                      end="23:59"
                    />
                  </div>
                  <div class="demo-time-range" v-else>
                    <el-time-select
                      v-model="from.zhoumo.editStart"
                      style="width: 240px"

                      :max-time="from.zhoumo.editEnd"
                      class="mr-4"
                      placeholder="开始时间"
                      start="00:00"
                      step="00:15"
                      end="18:30"
                    />
                    <el-time-select
                      v-model="from.zhoumo.editEnd"
                      style="width: 240px"
                      :min-time="from.zhoumo.editStart"
                      placeholder="结束时间"
                      start="08:30"
                      step="00:15"
                      end="23:59"
                    />
                  </div>
                  <el-icon class="tableImgTextIcon" @click="handlerEditer('zhoumo')" v-if="from.zhoumo.flag"><EditPen color='#1a71ff'/></el-icon>
                  <el-space v-else>
                    <el-button type="primary" @click="handlerOk('zhoumo')">确认</el-button>
                    <el-button @click="handlerCancel('zhoumo')">取消</el-button>
                  </el-space>
              </div>
            </el-col>
          </el-row>
        </div>
        <div class="box" style="margin-top: 20px;">
          <h3>砍价设置</h3>
          <div class="flex">
            <p style="font-size: 16px;">允许买家砍价</p>
            <p style="margin-top: 9px;margin-left: 4px;font-size: 14px;color: #0A62F3;">了解更多</p>
          </div>
        </div>
          <div class="box" style="margin-top: 20px;">
          <h3>消息分流设置</h3>
          <div class="flexList">
            <h4>开启LISA</h4>
              <el-switch v-model="valueSwitch" />
          </div>
          <p>开启LISA来快速且大规模地回复用户常见的询单问题</p>
          <div class="flexList">
            <h4>LISA优先级设置</h4>
            <div>
              <p>人工客服优先 <el-icon ><EditPen/></el-icon></p>
            </div>
          </div>
          <p>LISA有两种接待优先级设置来适配您的不同使用场景</p>
           <el-divider />
            <div class="flexList">
            <p>消息分流给IM主账号</p>
            <div>
              主账号邮箱: southoceanabc@gmail.com
              <el-switch v-model="valueSwitch" />
            </div>  
          </div>
          <p>开启后，新消息也会分配给主账号</p>
           <el-divider />
           <div class="flex">
            <p style="font-size: 16px;">消息权重分流</p>
            <p style=" margin-top: 9px;margin-left: 4px;font-size: 14px;color: #0A62F3;">了解更多</p>
          </div>
          <div class="flexList">
            <p>消打开权重分流，客服子账号的权重越高，分流给他的会话数越多</p>
              <el-switch v-model="valueSwitch" />
          </div>
          <div class="flexList" style="margin-top: 20px;">
            <div>
                <el-button type="info" disabled>删除</el-button>
                <el-button type="info" disabled>修改权重</el-button>
            </div>
            <div>
                <el-input v-model="input" style="width: 240px" placeholder="电子邮件，用户名" />
                <el-button type="primary" style="margin-left: 20px;">添加用户</el-button>
            </div>
          </div>
            <el-table :data="tableData" style="width: 100%;margin-top: 20px;">
              <el-table-column prop="date" label="邮箱" />
              <el-table-column prop="name" label="账号名称"/>
              <el-table-column prop="address" label="权重" />
              <el-table-column prop="operation" label="操作"  width="80" >
                <template #dropdown>
                   <p style="color: #0A62F3;">删除</p>
                </template> 
              </el-table-column>
            </el-table>
        </div>
      </el-tab-pane>
      <el-tab-pane label="快速回复" name="快速回复">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="自动回复" name="自动回复">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="Chat通知" name="Chat通知">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="常驻关键词" name="常驻关键词">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="多店铺管理" name="多店铺管理">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="禁用词" name="禁用词">
        <el-empty description="description" />
      </el-tab-pane>
      <el-tab-pane label="客服状态" name="客服状态">
        <el-empty description="description" />
      </el-tab-pane>
    </el-tabs>  
  </div>
</template>
<script lang="ts" setup>
import { EditPen } from '@element-plus/icons-vue'

const valueSwitch=ref(false)
const  activeName=ref('用户管理')
const from = reactive({
   work:{
    startTime:'08:30',
    endTime:'18:30',
    disabled:true,
    editStart:'',
    editEnd:'',
    flag:true
  },
  zhoumo:{
    startTime:'00:00',
    endTime:'23:59',
    disabled:true,
    editStart:'',
    editEnd:'',
    flag:true
  }
})
const tableData = [
  {
    date: '123456789@qq.com',
    name: '张三丰',
    address: '1',
    operation:'删除'
  },
]

const handlerEditer = (type) => {
  from[type].disabled = false
  from[type].flag = false
  from[type].editStart = from[type].startTime
  from[type].editEnd = from[type].endTime

}
const handlerOk = (type) => {
  from[type].flag = true
  from[type].disabled = true

  from[type].startTime = from[type].editStart
  from[type].endTime = from[type].editEnd

}
const handlerCancel = (type) => {
  from[type].flag = true
  from[type].disabled = true

}
</script>
<style scoped lang="less">
.page-view-container{
    height: 100%;
    padding: 12px 0;
    margin: 0 24px;
}
.box{
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
p{
  font-size: 14px;
  margin-top: 6px;
  margin-bottom: 6px;
}
.tableImgTextIcon{
  margin-left: 4px;
  position: relative;
  top: 8px;
  margin-right: 10px;
}
.WorkBox{
  background: #F9F9F9;
  box-sizing: border-box;
  padding: 10px;
}
.flexList{
  display: flex;
  justify-content: space-between;
  padding-right: 30px;
}
</style>
