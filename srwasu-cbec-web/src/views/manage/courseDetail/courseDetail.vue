<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item replace :to="{ path: '/manage/course' }">赛程管理</el-breadcrumb-item>
        <el-breadcrumb-item>赛程详情</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="box">
      <div class="box-header">
        <div class="logo">
          <img class="img" src="@/assets/imgs/finals-img.png" />
          <span class="span">{{ titleContent?.type == 1 ? "总决赛" : "预选赛" }}</span>
        </div>
        <div class="box-header-div">
          <div class="course-title">{{ titleContent?.name }}</div>
          <div class="div">
            <div>
              <span class="span">赛程类型：</span>{{ titleContent?.type == 1 ? "总决赛" : "全国预选赛（省赛）" }}
            </div>
            <div><span class="span">评委：</span>{{ titleContent?.juryNames }}</div>
          </div>
          <div class="div">
            <div>
              <span class="span">竞赛起始时间：</span>{{ titleContent?.startTime }}
            </div>
            <div><span class="span">竞赛结束时间：</span>{{ titleContent?.endTime }}</div>
            <div>
              <span class="span">评审起始时间：</span>{{ titleContent?.pstartTime }}
            </div>
            <div>
              <span class="span">评审结束时间：</span>{{ titleContent?.pendTime }}
            </div>
          </div>
          <div class="finals">{{ titleContent?.type == 1 ? "总决赛" : "预选赛" }}</div>
        </div>
      </div>
      <div class="box-foter">
        <el-row :gutter="20">
          <el-col :span="18">
            <div class="box-foter-left">
              <el-button
style="margin-bottom: 20px" color="#2742AC" @click="viewfraction"
                :disabled="detailDisabled">查看详细分数</el-button>
              <el-table :data="tableData" class="el-table" border style="width: 100%">
                <el-table-column label="排名" type="index" :index="indexMethod" width="100" />
                <el-table-column prop="name" label="团队姓名" style="flex: 1" />
                <el-table-column prop="count1" label="平台操作分" style="flex: 1" />
                
                <!-- <el-table-column prop="count2" label="选品方案分（最终平均分）" style="flex: 1" /> -->
                <el-table-column prop="count3" label="总分" width="200" />
              </el-table>
              <div class="elPagination">
                <el-pagination
v-model:current-page="currentPage" v-model:page-size="pageSize" :small="small"
                  :disabled="disabled" :background="background" layout="prev, pager, next, jumper"
                  :total="currentPageTotal" @current-change="handleCurrentChange" />
              </div>
            </div>
          </el-col>
          <!-- <el-col :span="6">
            <div class="box-foter-right">
              <div class="box-foter-right-header">
                <div class="img">
                  <img src="@/assets/imgs/icon.png" />
                </div>
                <span class="txt">评委评分进度</span>
              </div>
              <div class="box-foter-right-content">
                <div class="box-progress" v-for="(item, index) in progressList" :key="index">
                  <span class="span">{{ item.nickname }}：</span>
                  <div class="box-progress-div">
                    <el-progress :text-inside="true" :stroke-width="20" :percentage="item.present"
                      :status="item.present == 100 ? 'success' : ''" />
                  </div>
                  <img class="progressImg" src="@/assets/imgs/progress-success.png" v-if="item.present == 100" />
                  <div class="progressImg" v-else></div>
                </div>
              </div>
            </div>
          </el-col> -->
        </el-row>
      </div>
    </div>
    <el-dialog v-model="visible" title="团队详细分数" style="width: 60%; border-radius: 20px" top="5%" @close="detailScore">
      <el-table
:data="tableData1" style="width: 100%" :header-cell-style="{ 'text-align': 'center', height: '50px' }"
        :cell-style="{ 'text-align': 'center', height: '80px' }" @selection-change="selectionChange">
        <el-table-column type="selection" width="50" :selectable="selectable" />
        <el-table-column label="排名" type="index" width="55" />
        <el-table-column prop="name" label="团队名称" width="150" show-overflow-tooltip />
        <el-table-column prop="school" label="学校名称" width="150" show-overflow-tooltip />
        <el-table-column label="平台操作分（3个模块分数）" show-overflow-tooltip>
          <template v-if="titleContent?.type">
            <el-table-column label="TikTok" width="120" show-overflow-tooltip>
              <template #default="scope">
                <div class="operate">
                  <div>{{ scope.row.platformScoreDOList?.[0]?.grade || 0 }}</div>
                </div>
              </template>
            </el-table-column>
          </template>

          <template v-else>
            <el-table-column label="亚马逊" width="120" show-overflow-tooltip>
              <template #default="scope">
                <div class="operate">
                  <div>{{ getGrade(0, scope.row.platformScoreDOList) || 0 }}</div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="速卖通" width="120" show-overflow-tooltip>

              <template #default="scope">
                <div class="operate">
                  <div>{{ getGrade(1, scope.row.platformScoreDOList) || 0 }}</div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="Shopee" width="120" show-overflow-tooltip>

              <template #default="scope">
                <div class="operate">
                  <div>{{ getGrade(2, scope.row.platformScoreDOList) || 0 }}</div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="Ozon" width="120" show-overflow-tooltip>

              <template #default="scope">
                <div class="operate">
                  <div>{{ getGrade(4, scope.row.platformScoreDOList) || 0 }}</div>
                </div>
              </template>
            </el-table-column>
          </template>
        </el-table-column>
        <!-- <el-table-column label="直播视频分（细分多个评委分数）" width="400">
          <el-table-column :label="`评委${index + 1}`" v-for="(item, index) in filterData()" :key="index" width="120">
            <template #default="{ row, $index }">
              <el-input v-if="row.worksGradeDOList[index]?.show" @blur="handlerCheck" @focus="handlerFocus"
                @change="handlerChange($index, index)" v-model="row.worksGradeDOList[index].grade"
                placeholder="请输入评分" />
              <div v-else>{{ row.worksGradeDOList[index]?.grade }}</div>
            </template>
          </el-table-column>
        </el-table-column> -->
        <el-table-column prop="count3" label="总分" width="120" show-overflow-tooltip />
        <!-- <el-table-column label="直播视频方案评语" width="350" show-overflow-tooltip>
          <el-table-column :label="`评委${index + 1}`" v-for="(item, index) in filterData()" :key="index" width="120">
            <template #default="{ row }">

              <div>{{ row.worksGradeDOList[index]?.comments }}</div>
            </template>
          </el-table-column>
        </el-table-column> -->
        <el-table-column label="操作">
          <template #default="scope">
            <div class="operate">
              <!-- <div class="div" @click="modify(scope.row)">修改</div> -->
              <!-- <div class="div baocun" @click="save(scope.row)">保存</div> -->
              <div class="div baocun" @click="save(scope.row)">查看详细分数</div>
            </div>
          </template>
        </el-table-column>
      </el-table>
      <div class="elPagination">
        <el-pagination
v-model:current-page="currentPage1" v-model:page-size="pageSize1" :small="small"
          :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="currentPageTotal1"
          @current-change="handleCurrentChange1" />
      </div>
      <div class="el-table-export" @click="exports">
        <img class="img" src="@/assets/imgs/export.png" />
        <span>导出</span>
      </div>
      <div class="el-table-export1" @click="exportsAllPages">
        <img class="img" src="@/assets/imgs/export.png" />
        <span>导出所有数据</span>
      </div>
      <div class="el-table-foter">
        <div @click="visible = false">关闭</div>
      </div>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from "@element-plus/icons-vue";
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import { ElMessage } from "element-plus";
import * as BannerApi from "@/api/manage/banner";
import download from "@/utils/download";
const route = useRoute();
const visible = ref(false);
const currentPage = ref(1);
const pageSize = ref(10);
const score = ref("");
const currentPageTotal = ref();
const currentPage1 = ref(1);
const pageSize1 = ref(10);
const currentPageTotal1 = ref();
const small = ref(false);
const background = ref(true);
const disabled = ref(false);
const detailDisabled = ref(true);
const titleContent = ref({
  name: "", //赛事名称
  type: "", //0是全国预选赛，1是总决赛
  juryNames: "", //评委juryNames, 使用,隔开
  startTime: "", //竞赛起始时间
  endTime: "", //竞赛结束时间
  pstartTime: "", //评审开始时间
  pendTime: "", //评审结束时间
});

const indexMethod = (index: number) => {
  return index + 1;
};
const tableData = ref(); //详细分数列表
const progressList = ref(); //评委评分进度列表
const tableData1 = ref([]); //团队详细分数列表

const filterData = computed(() => {
  return () => {
    const arr = tableData1.value || [];
    return arr?.length > 0 ? arr[0]?.worksGradeDOList : [];
  };
});
//获得赛程详情
async function init() {
  const result = await BannerApi.getCourseDetail({
    id: route.query.id,
  });
  titleContent.value = result;
  console.log(titleContent.value);
}

const getGrade = (type: number, list: Array) => {
  let grade = "";
  list?.forEach((item) => {
    if (item.type == type) {
      grade = item?.grade;
    }
  });
  return grade;
};

//获得详细分数列表
async function detailScore(val) {
  const result = await BannerApi.getListPage({
    id: route.query.id,
    pageSize: pageSize.value,
    pageIndex: val || currentPage.value,
  });
  // await scoreProgress();
  detailDisabled.value = !result;
  tableData.value = result.list;
  console.log("result" + result);
  currentPageTotal.value = result.total;
}

//评分进度列表
// async function scoreProgress() {
//   const result = await BannerApi.getGradingProgressList({
//     id: route.query.id,
//   });

//   progressList.value = result.map((item) => {
//     return {
//       nickname: item.nickname,
//       present: Math.round(item.present),
//     };
//   });
// }

onMounted(async () => {
  init();
  detailScore();
  // scoreProgress();
});

//团队详细分数修改
const modify = (e) => {
  console.log(e);
  e.worksGradeDOList.forEach((item) => {
    item.show = true;
  });
};

//团队详细分数保存
const save = async (e) => {
  nextTick(async () => {
    console.log("tttttttttttttttttttttttttttttt-1");
    //   e.worksGradeDOList.forEach(item => {
    //   delete item.show
    // })
    BannerApi.updateDetailList(e);
    teamScore();
    ElMessage.success("修改成功！");
  });
};

const selectionOptions = ref([]);
const selectionChange = (e) => {
  selectionOptions.value = e;
};

//导出
const exports = async () => {
  // 如果没有选中数据，阻止导出
  if (!selectionOptions.value.length) {
    return ElMessage.error("请选择要导出的数据");
  }

  try {
    // 调用API，传递选中的数据
    const excelData = await BannerApi.exportExcel({
      getDetailResp: selectionOptions.value,
    });

    // 调用下载方法，将返回的数据作为 Excel 文件下载
    download.excel(excelData, "团队详细分数.xlsx");

    // 导出成功提示
    ElMessage.success("导出成功！");
  } catch (error) {
    // 捕获错误并显示错误消息
    ElMessage.error("导出失败，请重试！");
    console.error("导出错误:", error);
  }
};
const selectable = (row, index) => {
  console.log(row, "数据数据数据数据数据");

  return row.platformScoreDOList?.length && row.worksGradeDOList?.length;
};
//团队详细分数
async function teamScore(val, exportAll = false) {
  // 判断是否是导出操作，如果是导出则获取所有数据
  const pageSize = exportAll ? currentPageTotal1.value : pageSize1.value;
  const pageIndex = exportAll ? 1 : val || currentPage1.value;

  const result = await BannerApi.getDetailListPage({
    id: route.query.id,
    pageSize, // 如果是导出，获取所有数据，否则按分页获取
    pageIndex, // 如果是导出，从第一页开始
  });

  tableData1.value = result.list;
  currentPageTotal1.value = result.total;

  if (!exportAll) {
    console.log(tableData1.value); // 普通分页请求时控制台输出
  }

  // 如果是导出操作，调用导出方法
  if (exportAll) {
    exports(tableData1.value);
  }
}
// 导出所有页数据
const exportsAllPages = async () => {
  // 启动加载动画
  const loadingInstance = ElLoading.service({
    lock: true,
    text: "正在导出数据...",
    background: "rgba(0, 0, 0, 0.7)",
  });

  try {
    const allData = [];
    const totalPages = Math.ceil(currentPageTotal1.value / pageSize1.value); // 计算总页数

    // 循环获取每一页的数据
    for (let pageIndex = 1; pageIndex <= totalPages; pageIndex++) {
      const result = await BannerApi.getDetailListPage({
        id: route.query.id,
        pageSize: pageSize1.value, // 每页条数
        pageIndex: pageIndex, // 当前页码
      });

      // 将每一页的数据加入到 allData 中
      allData.push(...result.list);
    }

    // 如果没有数据，阻止导出
    if (!allData.length) {
      ElMessage.error("没有数据可导出");
      return;
    }

    // 调用导出 API 或直接生成 Excel 文件
    const excelData = await BannerApi.exportExcel({ getDetailResp: allData });

    // 下载文件
    const fileName = titleContent.value.name
      ? titleContent.value.name + ".xlsx"
      : "导出数据.xlsx";
    download.excel(excelData, fileName);

    // 导出成功提示
    ElMessage.success("导出成功！");
  } catch (error) {
    // 捕获错误并显示错误消息
    ElMessage.error("导出失败，请重试！");
    console.error("导出错误:", error);
  } finally {
    // 无论成功还是失败，关闭加载动画
    loadingInstance.close();
  }
};

//查看详细分数
const viewfraction = async () => {
  visible.value = true;
  await teamScore();
};

//分页
const handleCurrentChange = (val: number) => {
  detailScore(val);
};

//团队详细分数分页
const handleCurrentChange1 = (val: number) => {
  teamScore(val);
};
const handlerFocus = (event) => {
  score.value = event.target.value;
};
const handlerChange = (newindex, currentIndex) => {
  if (tableData1.value[newindex]?.worksGradeDOList[currentIndex].grade > 100) {
    tableData1.value[newindex].worksGradeDOList[currentIndex].grade = score.value;
    return ElMessage({
      type: "error",
      message: "分数不能超过100分数",
    });
  }
};
const handlerCheck = (event) => {
  let reg = /^\d+(\.\d+)?$/;
  let reg2 = /^\d+(\.\d{1,2})?$/;
  if (!reg.test(event.target.value)) {
    event.target.value = score.value;
    return ElMessage({
      type: "error",
      message: "请输入正确分数",
    });
  } else if (!reg2.test(event.target.value)) {
    event.target.value = score.value;
    return ElMessage({
      type: "error",
      message: "正确分数不能超过两位小数",
    });
  }
};
</script>

<style scoped>
.wrap {
  min-width: 1200px;
  padding: 10px 20px;
}

.header {
  display: flex;
  font-size: 14px;
  color: #909399;
}

.header .arrow {
  margin: 0 5px;
}

.header span:last-child {
  color: #131414;
}

.box {
  padding: 20px 0;
  margin-top: 6px;
  border-radius: 0 8px 8px;
  box-shadow: 4px 5px 16px 0 rgb(0 0 0 / 4%);
  box-sizing: border-box;
}

.box-header {
  position: relative;
  display: flex;
  height: 160px;
  padding: 28px 50px 12px;
  background: #fff;
  border-radius: 8px;
  box-sizing: border-box;
  flex-direction: row;
}

.logo {
  display: flex;
  width: 80px;
  height: auto;
  flex-direction: column;
  align-items: center;
  margin-right: 60px;
}

.logo .img {
  width: 80px;
  height: 80px;
  background: #8a38f5;
  border-radius: 100%;
}

.logo .span {
  font-family: "Source Han Sans";
  font-size: 14px;
  font-weight: 500;
  line-height: 38px;
  color: #8a38f5;
}

.box-header-div {
  position: reactive;
  flex: 1;
}

.course-title {
  font-family: "Source Han Sans";
  font-size: 16px;
  font-weight: 400;
  line-height: 16px;
  color: #000;
}

.box-header-div .div {
  display: flex;
  margin-top: 20px;
  font-family: "Source Han Sans";
  font-size: 14px;
  font-weight: 400;
  color: #000;
}

.box-header-div .div .span {
  color: #4e5969;
}

.box-header-div .div div {
  margin-right: 100px;
}

.box-header-div .div div:last-child {
  margin-right: 0;
}

.finals {
  position: absolute;
  top: -5px;
  right: 30px;
  display: flex;
  width: 142px;
  height: 65px;
  font-family: "DingTalk JinBuTi";
  font-size: 18px;
  font-weight: 400;
  line-height: 38px;
  color: #fff;
  background: url("@/assets/imgs/finals2.png");
  background-size: cover;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.box-foter {
  margin-top: 20px;
}

.box-foter-left {
  width: 100%;
  padding: 20px;
  margin-right: 25px;
  background: #fff;
  border-radius: 8px;
  box-sizing: border-box;
}

.box-foter-left-btn {
  width: 116px;
  height: 32px;
  margin-bottom: 20px;
  font-size: 14px;
  font-weight: 400;
  line-height: 32px;
  color: #fff;
  text-align: center;
  cursor: pointer;
  background: #2742ac;
  border-radius: 4px;
}

.box-foter-right {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  box-sizing: border-box;
}

.elPagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.box-foter-right-header {
  display: flex;
  flex-direction: row;
  align-items: center;
}

.box-foter-right-header .img {
  display: flex;
  width: 32px;
  height: 32px;
  margin-right: 10px;
  background: rgb(39 66 172 / 15%);
  border-radius: 100%;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.box-foter-right-header .img img {
  width: 18px;
  height: 18px;
}

.box-foter-right-header .txt {
  font-family: "PingFang SC";
  font-size: 16px;
  font-weight: 400;
  line-height: 24px;
  color: rgb(0 0 0 / 90%);
}

.box-foter-right-content {
  padding: 0 20px;
  margin-top: 40px;
}

.box-progress {
  display: flex;
  margin-top: 30px;
  flex-direction: row;
  align-items: center;
}

.box-progress>.span {
  width: 100px;
  text-align: right;
}

.box-progress-div {
  width: 90%;
}

.box-progress .el-progress {
  width: 95%;
}

.box-progress .progressImg {
  width: 25px;
  height: 25px;
}

.operate {
  display: flex;
  justify-content: center;
}

.operate>.div {
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  color: #2742ac;
  cursor: pointer;
}

.operate .baocun {
  margin-left: 20px;
  color: #1eb1c8;
}

.el-table-export {
  display: flex;
  width: 82px;
  height: 32px;
  margin-top: 20px;
  cursor: pointer;
  background: #2742ac;
  border-radius: 4px;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.el-table-export>.img {
  width: 13px;
  height: 13px;
}

.el-table-export>span {
  margin-left: 5px;
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 24px;
  color: #fff;
}

.el-table-export1 {
  display: flex;
  width: 108px;
  height: 32px;
  margin-top: 20px;
  cursor: pointer;
  background: #2742ac;
  border-radius: 4px;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.el-table-export1>.img {
  width: 13px;
  height: 13px;
}

.el-table-export1>span {
  margin-left: 5px;
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 24px;
  color: #fff;
}

.el-table-foter {
  display: flex;
  margin-top: 74px;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.el-table-foter>div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  cursor: pointer;
  background: #fff;
  border: 1px solid #ddd;
  border-radius: 10px;
  box-shadow: 0 0 0 0 rgb(159 178 233 / 10%), 0 1px 2px 0 rgb(159 178 233 / 10%),
    1px 3px 3px 0 rgb(159 178 233 / 9%), 2px 7px 4px 0 rgb(159 178 233 / 5%),
    3px 12px 5px 0 rgb(159 178 233 / 1%), 4px 19px 5px 0 rgb(159 178 233 / 0%);
}
</style>
