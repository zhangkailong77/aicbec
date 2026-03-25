<template>
  <div class="wrap">
    <div class="header">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item replace :to="{ path: '/manage/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>赛程管理</el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="box" :style="'height:' + viewportHeight + 'px'">
      <div>
        <el-input v-model="courseVal" class="input" size="large" placeholder="请输入赛程名称" />
        <el-select
v-model="courseTypes" @change="courseTypeChange" class="m-2 input" placeholder="请选择赛程类型" size="large"
          style="width: 240px">
          <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-button size="large" @click="seek">查询</el-button>
        <el-button size="large" :icon="Plus" @click="addCourse">添加赛程</el-button>
      </div>

      <el-table :data="tableData" class="el-table" :border="true" style="width: 100%">
        <el-table-column label="序号" type="index" :index="indexMethod" width="100" />
        <el-table-column prop="name" label="赛程名称" style="flex: 1" />
        <el-table-column prop="type" label="赛程类型" style="flex: 1">
          <template #default="scope">
            <!-- 赛程类型，0是全国预选赛，1是总决赛 -->
            <div class="operate">
              <div class="div" v-if="scope.row.type == 1">总决赛</div>
              <div class="div" v-if="scope.row.type == 0">全国预选赛（省赛）</div>
              <div class="div" v-if="scope.row.type == 2">社会赛道</div>
              <div class="div" v-if="scope.row.type == 3">院校赛道</div>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="状态" style="flex: 1">
          <template #default="scope">
            <div v-if="currentTimestamp < getTimestamp(scope.row.startTime)">
              <el-tag type="info">未开始</el-tag>
            </div>
            <div
v-else-if="
              currentTimestamp > getTimestamp(scope.row.startTime) &&
              currentTimestamp < getTimestamp(scope.row.endTime)
            ">
              <el-tag type="success">竞赛进行</el-tag>
            </div>

            <div
v-else-if="
              currentTimestamp > getTimestamp(scope.row.endTime) &&
              currentTimestamp < getTimestamp(scope.row.pstartTime)
            ">
              <el-tag type="info">等待评审</el-tag>
            </div>
            <div
v-else-if="
              currentTimestamp > getTimestamp(scope.row.pstartTime) &&
              currentTimestamp < getTimestamp(scope.row.pendTime)
            ">
              <el-tag type="warning">评审中</el-tag>
            </div>
            <div v-else>
              <el-tag type="info">已结束</el-tag>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <div class="operate">
              <!-- <div class="div" v-if="currentTimestamp > getTimestamp(scope.row.endTime)" @click="viewDetail(scope.row)">查看详情</div> -->
              <div class="div" @click="viewDetail(scope.row)">查看详情</div>
              <div class="div" @click="edit(scope.row)">编辑</div>
              <div class="div del" @click="deletes(scope.row)">删除</div>
            </div>
          </template>
        </el-table-column>
      </el-table>
      <div class="elPagination">
        <el-pagination
v-model:current-page="currentPage" v-model:page-size="pageSize" :small="small"
          :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="currentPageTotal"
          @current-change="handleCurrentChange" />
      </div>
    </div>

    <el-dialog
v-model="visible" :title="`${formType == 'add' ? '添加' : '编辑'}赛程`" class="el-dialogs"
      style="border-radius: 20px" top="5%">
      <div class="el-dialog-box">
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">赛程名称：</span>
            <el-input v-model="addCourseVal" class="input" size="large" placeholder="请输入赛程名称" style="width: 300px" />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span">赛程类型：</span>
            <el-select
:disabled="formType == 'update'" v-model="addCourseTypes" class="m-2 input" placeholder="请选择赛程类型"
              @change="courseOptions" size="large" style="width: 300px">
              <el-option v-for="item in addCourseOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </div>
        </div>
        <div class="el-dialog-box-line" v-if="provinceFlag">
          <div class="el-dialog-box-line-div">
            <span class="span">赛程省份：</span>
            <el-select
v-model="courseProvince" placeholder="请选择赛程省份" @change="provinceChange" class="input"
              size="large" style="width: 300px">
              <el-option v-for="item in provinces" :key="item.name" :label="item.label" :value="item.label" />
            </el-select>
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">竞赛起始时间：</span>
            <el-date-picker
v-model="competitionStartTime" type="datetime" class="input" size="large"
              placeholder="请选择起始时间" :default-time="defaultTime" @change="handlerTime('start', $event)"
              style="width: 300px" />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span">竞赛结束时间：</span>
            <el-date-picker
v-model="competitionEndTime" type="datetime" class="input" size="large"
              placeholder="请选择结束时间" :disabled-date="disabledDate" :default-time="defaultTime"
              @change="handlerTime('end', $event)" style="width: 300px" />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">评审起始时间：</span>
            <el-date-picker
              v-model="reviewStartTime"
              type="datetime"
              class="input"
              size="large"
              placeholder="请选择评审开始时间"
              :disabled-date="disabledDate"
              :default-time="defaultTime"
              @change="handlerTime('pstart', $event)"
              style="width: 300px"
            />
          </div>
          <div class="el-dialog-box-line-div">
            <span class="span">评审结束时间：</span>
            <el-date-picker
              v-model="reviewEndTime"
              type="datetime"
              class="input"
              size="large"
              placeholder="请选择评审结束时间"
              :disabled-date="disabledDate"
              :default-time="defaultTime"
              @change="handlerTime('pend', $event)"
              style="width: 300px"
            />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">分组数量：</span>
            <el-input
              v-model="groupCount"
              class="input"
              size="large"
              placeholder="请输入分组数量"
              style="width: 300px"
            />
          </div>
        </div>
        <div class="el-dialog-box-line">
          <div class="el-dialog-box-line-div">
            <span class="span">评委选择：</span>
            <el-select
              v-model="judgesValue"
              :disabled="judgesDisabled"
              multiple
              placeholder="请选择评委"
              class="input"
              size="large"
              style="width: 300px"
            >
              <el-option
                v-for="item in judgesOptions"
                :key="item.id"
                :label="item.nickname"
                :value="item.id"
              />
              <div class="pagination-controls">
              <el-button :disabled="pageNo === 1" @click="prevPage">上一页</el-button>
              <span>{{ pageNo }} / {{ totalPages }}</span>
              <el-button :disabled="pageNo === totalPages" @click="nextPage"
                >下一页</el-button
              >
            </div>
            </el-select>

            
          </div>
        </div>
        <div class="el-dialog-box-line" style="align-items: flex-start; justify-content: flex-start">
          <span class="span">选择参赛队伍：</span>
          <el-table
ref="tableRef" row-key="date" :data="tableData1" @select="selectManual" @select-all="selectAll"
            :border="true" style="width: 100%" @filter-change="filterChange">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="province" label="省份" width="180" column-key="date" :filters="provinceList" />
            <el-table-column prop="school" label="学校名称" style="flex: 1" />
            <el-table-column prop="name" label="团队名称" style="flex: 1" />
          </el-table>
        </div>
        <div class="elPagination">
          <el-pagination
v-model:current-page="currentPage2" v-model:page-size="pageSize2" :small="small"
            :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="currentPageTotal2"
            @current-change="handleCurrentChange2" />
        </div>
        <div class="el-dialog-foter">
          <div @click="cancel">取消</div>
          <div @click="confirm" v-if="schedulesFlag">提交</div>
          <div @click="editConfirm" v-else>提交</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted, nextTick, watch } from "vue";
import { Plus, ArrowRight } from "@element-plus/icons-vue";
import { ElMessage, ElMessageBox, ElButton } from "element-plus";
import { useRouter } from "vue-router";
import * as BannerApi from "@/api/manage/banner";
import { isExists } from "@/api/race/schedules/index";
import provinces from "../province";
import dayjs from "dayjs";
const router = useRouter();
const viewportHeight = window.innerHeight - 150;
const visible = ref(false);
const courseVal = ref(""); //列表赛程名称
const courseTypes = ref(""); //列表赛程类型
const addCourseVal = ref(""); //添加赛程赛类型
const groupCount = ref(); //添加分组数量
const addCourseTypes = ref(""); //添加赛程类型
const courseProvince = ref(""); //添加赛程省份
const currentPage = ref(1);
const pageSize = ref(30);
const currentPageTotal = ref();
const currentPage2 = ref(1);
const pageSize2 = ref(30);
const currentPageTotal2 = ref();
const small = ref(false);
const background = ref(true);
const disabled = ref(false);
const schedulesFlag = ref(true);
const currentTimestamp = ref(); //获取当前时间的时间戳

const tableData = ref([]);

const addCourseOptions = [
  {
    value: "0",
    label: "全国预选赛（省赛）",
  },
  {
    value: "1",
    label: "总决赛",
  },
  {
    value: "2",
    label: "社会赛道",
  },
  {
    value: "3",
    label: "院校赛道",
  },
];

const competitionStartTime = ref(""); //竞赛起始时间
const competitionEndTime = ref(""); //竞赛结束时间
const reviewStartTime = ref(""); //评审起始时间
const reviewEndTime = ref(""); //评审结束时间
const formType = ref("add"); // 表单类型
const judgesValue = ref<string[]>([]);
const judgesValueCopy = ref<string[]>([]);
const judgesOptions = ref();

const options = [
  {
    value: "",
    label: "全部",
  },
  {
    value: "0",
    label: "全国预选赛（省赛）",
  },
  {
    value: "1",
    label: "总决赛",
  },
  {
    value: "2",
    label: "社会赛道",
  },
  {
    value: "3",
    label: "院校赛道",
  },
];

const judgesDisabled = ref(false);

//禁用当前日期之前的日期选择
const disabledDate = (time) => {
  const currentDate = new Date();
  return time < currentDate.setHours(0, 0, 0, 0); // 禁用当前日期之前的日期
};

//选择日期获取当前的时分秒

const indexMethod = (index: number) => {
  return index + 1;
};

import type { TableColumnCtx, TableInstance } from "element-plus";
const currentTime = ref("");
const defaultTime = ref(dayjs().valueOf());
const getTimestamp = (timeString) => {
  return new Date(timeString).getTime();
};
const handlerTime = (record, val) => {
  switch (record) {
    case "start":
      competitionStartTime.value = dayjs(val).valueOf();
      if (
        competitionStartTime.value &&
        competitionEndTime.value &&
        competitionStartTime.value >= competitionEndTime.value
      ) {
        competitionStartTime.value = "";
        ElMessage({ type: "warning", message: "竞赛起始时间不能大于竞赛结束时间" });
      }
      if (
        competitionStartTime.value &&
        reviewStartTime.value &&
        reviewStartTime.value <= competitionStartTime.value
      ) {
        competitionStartTime.value = "";
        ElMessage({ type: "warning", message: "评审起始时间不能小于竞赛结起始时间" });
      }
      break;
    case "end":
      competitionEndTime.value = dayjs(val).valueOf();
      if (
        competitionStartTime.value &&
        competitionEndTime.value &&
        competitionStartTime.value >= competitionEndTime.value
      ) {
        competitionEndTime.value = "";
        ElMessage({ type: "warning", message: "竞赛结束时间不能小于竞赛起始时间" });
      }
      if (
        competitionStartTime.value &&
        reviewStartTime.value &&
        reviewStartTime.value <= competitionEndTime.value
      ) {
        reviewStartTime.value = "";

        ElMessage({ type: "warning", message: "竞赛结束始时间不能大于评审起始时间" });
      }
      break;
    case "pstart":
      reviewStartTime.value = dayjs(val).valueOf();
      if (
        reviewStartTime.value &&
        reviewEndTime.value &&
        reviewStartTime.value >= reviewEndTime.value
      ) {
        reviewStartTime.value = "";
        ElMessage({ type: "warning", message: "评审起始时间不能大于评审结束时间" });
      }
      if (
        competitionStartTime.value &&
        reviewStartTime.value &&
        reviewStartTime.value <= competitionEndTime.value
      ) {
        reviewStartTime.value = "";

        ElMessage({ type: "warning", message: "评审起始时间不能小于竞赛结束始时间" });
      }
      if (
        competitionStartTime.value &&
        reviewStartTime.value &&
        reviewStartTime.value <= competitionStartTime.value
      ) {
        reviewStartTime.value = "";

        ElMessage({ type: "warning", message: "评审起始时间不能小于竞赛开始始时间" });
      }
      break;
    case "pend":
      reviewEndTime.value = dayjs(val).valueOf();

      if (
        reviewStartTime.value &&
        reviewEndTime.value &&
        reviewStartTime.value >= reviewEndTime.value
      ) {
        reviewEndTime.value = "";
        ElMessage({ type: "warning", message: "评审结束时间不能小于评审起始时间" });
      }
      break;
  }
};
async function init(val, courseVal, courseTypes) {
  const result = await BannerApi.getCoursePage({
    pageSize: pageSize.value,
    pageNo: val || currentPage.value,
    name: courseVal || "",
    type: courseTypes || "",
  });
  tableData.value = result.list;
  currentPageTotal.value = result.total;
}

//添加赛程选择参赛队伍
const tableProvince = ref("");
async function teamSchedule(val, province) {
  if (province !== -1) {
    tableProvince.value = province;
  }
  const result = await BannerApi.getTeamsPage({
    pageSize: pageSize2.value,
    pageNo: val || currentPage2.value,
    province: tableProvince.value || "",
  });
  tableData1.value = result.list;
  console.log(tableData1.value);
  currentPageTotal2.value = result.total;
  console.log(currentPageTotal2.value);
}

//参赛队伍省份筛选
const provinceList = ref([]);
async function provinceFunc() {
  const result = await BannerApi.provinceScreen();
  provinceList.value = result.map((item) => {
    return {
      text: item.province,
      value: item.province,
    };
  });
}

const changeJudges = async (e) => {
  if (editId.value) {
    const t = await isExists({
      jId: e,
      sId: editId.value,
    });
    if (!t) {
      judgesValue.value = judgesValueCopy.value;
      ElMessage.error("评委已参与评分,无法删除");
    } else {
      judgesValueCopy.value = judgesValue.value;
    }
  } else {
    judgesValueCopy.value = judgesValue.value;
  }
};

//获取评委
async function pingwei() {
  const result = await BannerApi.juryPage({ pageNo: 1, pageSize: 1 });
  judgesOptions.value = result.list;
}

//下拉选择赛程搜索
const courseTypeChange = (e) => {
  init("", courseVal.value, e);
};

const provinceFlag = ref(true);
//赛程类型选择
const courseOptions = (e) => {
  if (e == 1) {
    provinceFlag.value = false;
  } else {
    provinceFlag.value = true;
  }
  // if (e == 1) {
  //   provinceFlag.value = false
  //   const result = await BannerApi.provinceScreen()
  //   provinceList.value = result.map(item => {
  //     return {
  //       text: item.province,
  //       value: item.province
  //     }
  //   })
  // } else {
  //   provinceFlag.value = true
  //   provinceList.value = ''
  // }
  // provinceList.value = e == 1 ? '' : provinceList.value
};

const provinceChange = async (e) => {
  // let province = e ? e.join(',') : ''
  // const result = await BannerApi.getTeamsPage({
  //   pageSize: pageSize2.value,
  //   pageNo: currentPage2.value,
  //   province: province
  // })
  // result.list.forEach(item => {
  //   if (item.province == e) {
  //     const dataArray = [item]
  //     tableData1.value = dataArray
  //   }
  // })
};

onMounted(async () => {
  await init();
  await teamSchedule();
  await pingwei();
  await provinceFunc();
  currentTimestamp.value = new Date().getTime();
  fetchJudges();
});

interface User {
  date: string;
  name: string;
  address: string;
  tag: string;
}

const tableRef = ref<TableInstance>();

const resetDateFilter = () => {
  tableRef.value!.clearFilter(["date"]);
};
// TODO: improvement typing when refactor table
const clearFilter = () => {
  // eslint-disable-next-line @typescript-eslint/ban-ts-comment
  // @ts-expect-error
  tableRef.value!.clearFilter();
};
const formatter = (row: User, column: TableColumnCtx<User>) => {
  return row.address;
};
const filterTag = (value: string, row: User) => {
  return row.tag === value;
};

function filterChange(e) {
  teamSchedule("", e.date.join(","));
}

const tableData1 = ref([]);

//查询
const seek = () => {
  init("", courseVal.value, courseTypes.value);
};

//添加赛程
const addCourse = async () => {
  currentPage2.value = 1;
  formType.value = "add";
  editId.value = "";
  teamSchedule();
  visible.value = true;
  provinceFlag.value = true;
  schedulesFlag.value = true;
  addCourseVal.value = "";
  groupCount.value = 1;
  addCourseTypes.value = "";
  competitionStartTime.value = "";
  competitionEndTime.value = "";
  reviewStartTime.value = "";
  reviewEndTime.value = "";
  judgesValue.value = [];
  judgesValueCopy.value = [];
  courseProvince.value = "";
  selectedItem.value = [];
  selectedIds.value = [];
  judgesDisabled.value = false;
  // 添加安全检查，确保tableRef存在
  if (tableRef.value && !selectedItem.value.length) {
    tableRef.value.clearSelection();
  }
};

//添加赛程取消
const cancel = () => {
  visible.value = false;
};

const selectedIds = ref<any>([]);
watch(selectedIds, (newVal) => {
  echoSelected(newVal);
});

//根据ids给弹框的表格进行选中回显
const echoSelected = (arr) => {
  arr.forEach((id) => {
    const index = tableData1.value.findIndex((item: any) => item.id == id);
    if (index != -1) {
      tableRef.value!.toggleRowSelection(tableData1.value[index], true);
    }
  });
};

//弹框表格 添加赛程选择参赛团队分页
const handleCurrentChange2 = async (val: number) => {
  await teamSchedule(val, -1);
  echoSelected(selectedIds.value);
};

//弹框表格选择:手动勾选单个
const selectManual = (items) => {
  //获取当前页所有id
  const currentAllIds = tableData1.value.map((item: any) => {
    return item.id;
  });
  //删除 selectedIds 中当前页所有存在的id
  currentAllIds.forEach((id) => {
    const index = selectedIds.value.indexOf(id);
    if (index != -1) selectedIds.value.splice(index, 1);
  });
  if (items.length) {
    items.forEach((item) => {
      const index = selectedIds.value.indexOf(item.id);
      if (index == -1) selectedIds.value.push(item.id);
    });
  }
};

//弹框表格选择:手动勾选全部
const selectAll = (e) => {
  //获取当前页所有id
  const currentAllIds = tableData1.value.map((item: any) => {
    return item.id;
  });
  if (e.length) {
    selectedIds.value = [...new Set(selectedIds.value.concat(currentAllIds))];
  } else {
    //删除 selectedIds 中当前页所有存在的id
    currentAllIds.forEach((id) => {
      const index = selectedIds.value.indexOf(id);
      if (index != -1) selectedIds.value.splice(index, 1);
    });
  }
};

//弹框表格选择变化
const selectedItem = ref<any>([]);

//添加赛程提交
const confirm = async () => {
  selectedItem.value = selectedIds.value;

  // if (groupCount.value) {
  //   if (!/^[1-9]\d*$/.test(groupCount.value)) {
  //     ElMessage.error("分组数量必须为正整数");
  //     return;
  //   }
  // }

  if (!addCourseVal.value) {
    ElMessage.error("请输入赛程名称");
    return;
  } else if (!addCourseTypes.value) {
    ElMessage.error("请选择赛程类型");
    return;
    } else if (!groupCount.value) {
      ElMessage.error("请选择参赛分组数量");
      return;
  } else if (provinceFlag.value) {
    if (!courseProvince.value) {
      ElMessage.error("请选择赛程省份");
      return;
    } else if (!competitionStartTime.value) {
      ElMessage.error("请选择竞赛起始时间");
      return;
    } else if (!competitionEndTime.value) {
      ElMessage.error("请选择竞赛结束时间");
      return;
    } else if (competitionEndTime.value < competitionStartTime.value) {
      ElMessage.error("竞赛结束时间不能小于竞赛开始时间");
      return;
    }
    else if (!reviewStartTime.value) {
      ElMessage.error("请选择评审起始时间");
      return;
    }
    else if (reviewStartTime.value < competitionEndTime.value) {
      ElMessage.error('评审开始时间不能小于竞赛结束时间')
      return
    }
    else if (!reviewEndTime.value) {
      ElMessage.error("请选择评审结束时间");
      return;
    } else if (reviewEndTime.value < reviewStartTime.value) {
      ElMessage.error("评审结束时间不能小于评审开始时间");
      return;
    } else if (!judgesValue.value.length) {
      ElMessage.error("请选择评委");
      return;
    } 
    else if (!selectedItem.value.length) {
      ElMessage.error("请选择参赛队伍");
      return;
    }
  } else {
    if (!competitionStartTime.value) {
      ElMessage.error("请选择竞赛起始时间");
      return;
    } else if (!competitionEndTime.value) {
      ElMessage.error("请选择竞赛结束时间");
      return;
    } else if (competitionEndTime.value < competitionStartTime.value) {
      ElMessage.error("竞赛结束时间不能小于竞赛开始时间");
      return;
    }
    else if (!reviewStartTime.value) {
      ElMessage.error("请选择评审起始时间");
      return;
    }
    else if (reviewStartTime.value < competitionEndTime.value) {
      ElMessage.error('评审开始时间不能小于竞赛结束时间')
      return
    }
    else if (!reviewEndTime.value) {
      ElMessage.error("请选择评审结束时间");
      return;
    } else if (reviewEndTime.value < reviewStartTime.value) {
      ElMessage.error("评审结束时间不能小于评审开始时间");
      return;
    } else if (!judgesValue.value.length) {
      ElMessage.error("请选择评委");
      return;
    } 
    else if (!selectedItem.value.length) {
      ElMessage.error("请选择参赛队伍");
      return;
    }
  }

  if (judgesValue.value.length < Number(groupCount.value)) {
    ElMessage.error("评委人数不能小于分组数量");
    return;
  }

  if (selectedItem.value.length < Number(groupCount.value)) {
    ElMessage.error("参赛队伍数量不能小于分组数量");
    return;
  }

  let teamIds = selectedItem.value; //团队
  let juryIds = []; //评委
  juryIds.push(judgesValue.value);

  let obj = {
    name: addCourseVal.value,
    groupCount: Number(groupCount.value),
    type: addCourseTypes.value,
    // province: province,
    province: courseProvince.value,
    startTime: dayjs(competitionStartTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    endTime: dayjs(competitionEndTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    pstartTime: dayjs(reviewStartTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    pendTime: dayjs(reviewEndTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    teamIds: teamIds.join(","),
    juryIds: juryIds.join(","),
  };
  if (obj?.type == "1") {
    delete obj.province;
  }
  const result = await BannerApi.createCourse(obj);
  if (result) {
    ElMessage.success("操作成功");
    visible.value = false;
    setTimeout(() => {
      init();
    }, 500);
  }
};

//编辑赛程提交
const editConfirm = async () => {
  selectedItem.value = selectedIds.value;

  if (groupCount.value) {
    if (!/^[1-9]\d*$/.test(groupCount.value)) {
      ElMessage.error("分组数量必须为正整数");
      return;
    }
  }

  if (!addCourseVal.value) {
    ElMessage.error("请输入赛程名称");
    return;
  } else if (!addCourseTypes.value) {
    ElMessage.error("请选择赛程类型");
    return;
  } else if (!groupCount.value) {
    ElMessage.error("请选择参赛分组数量");
    return;
  } else if (provinceFlag.value) {
    if (!courseProvince.value) {
      ElMessage.error("请选择赛程省份");
      return;
    } else if (!competitionStartTime.value) {
      ElMessage.error("请选择竞赛起始时间");
      return;
    } else if (!competitionEndTime.value) {
      ElMessage.error("请选择竞赛结束时间");
      return;
    } else if (competitionEndTime.value < competitionStartTime.value) {
      ElMessage.error("竞赛结束时间不能小于竞赛开始时间");
      return;
    } else if (!reviewStartTime.value) {
      ElMessage.error("请选择评审起始时间");
      return;
    }
    else if (reviewStartTime.value < competitionEndTime.value) {
      ElMessage.error('评审开始时间不能小于竞赛结束时间')
      return
    }
    else if (!reviewEndTime.value) {
      ElMessage.error("请选择评审结束时间");
      return;
    } else if (reviewEndTime.value < reviewStartTime.value) {
      ElMessage.error("评审结束时间不能小于评审开始时间");
      return;
    } else if (!judgesValue.value.length) {
      ElMessage.error("请选择评委");
      return;
    } else if (!selectedItem.value.length) {
      ElMessage.error("请选择参赛队伍");
      return;
    }
  } else {
    if (!competitionStartTime.value) {
      ElMessage.error("请选择竞赛起始时间");
      return;
    } else if (!competitionEndTime.value) {
      ElMessage.error("请选择竞赛结束时间");
      return;
    } else if (competitionEndTime.value < competitionStartTime.value) {
      ElMessage.error("竞赛结束时间不能小于竞赛开始时间");
      return;
    } else if (!reviewStartTime.value) {
      ElMessage.error("请选择评审起始时间");
      return;
    }
    else if (reviewStartTime.value < competitionEndTime.value) {
      ElMessage.error('评审开始时间不能小于竞赛结束时间')
      return
    }
    else if (!reviewEndTime.value) {
      ElMessage.error("请选择评审结束时间");
      return;
    } else if (reviewEndTime.value < reviewStartTime.value) {
      ElMessage.error("评审结束时间不能小于评审开始时间");
      return;
    } else if (!judgesValue.value.length) {
      ElMessage.error("请选择评委");
      return;
    } else if (!selectedItem.value.length) {
      ElMessage.error("请选择参赛队伍");
      return;
    }
  }

  if (judgesValue.value.length < Number(groupCount.value)) {
    ElMessage.error("评委人数不能小于分组数量");
    return;
  }

  if (selectedItem.value.length < Number(groupCount.value)) {
    ElMessage.error("参赛队伍数量不能小于分组数量");
    return;
  }

  let teamIdss = selectedItem.value; //团队
  let juryIdss = []; //评委
  juryIdss.push(judgesValue.value);

  const result = await BannerApi.schedulesUpdate({
    id: editId.value,
    name: addCourseVal.value,
    groupCount: Number(groupCount.value),
    type: addCourseTypes.value == "总决赛" ? 1 : 0,
    province: courseProvince.value || "",
    startTime: dayjs(competitionStartTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    endTime: dayjs(competitionEndTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    pstartTime: dayjs(reviewStartTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    pendTime: dayjs(reviewEndTime.value).format(`YYYY-MM-DD HH:mm:ss`),
    teamIds: teamIdss.join(","),
    juryIds: juryIdss.join(","),
  });
  if (result) {
    ElMessage.success("操作成功");
    visible.value = false;
    setTimeout(() => {
      init();
    }, 500);
  }
};

//查看详情
const viewDetail = (e) => {
  router.push({
    path: "/manage/courseDetail",
    query: { id: e.id },
  });
};
//编辑
const editId = ref();
const editIds = ref<any>([]);
const edit = (e) => {
  currentPage2.value = 1;
  formType.value = "update";
  visible.value = true;
  editId.value = e.id;

  provinceFlag.value = e.province ? true : false;
  schedulesFlag.value = false;
  addCourseVal.value = e.name;
  groupCount.value = e.groupCount;
  courseProvince.value = e.province;
  addCourseTypes.value = e.type == 1 ? "总决赛" : "全国预选赛（省赛）";
  competitionStartTime.value = e.startTime;
  competitionEndTime.value = e.endTime;
  reviewStartTime.value = e.pstartTime;
  reviewEndTime.value = e.pendTime;
  judgesValue.value = e.juryIds.split(",").map(Number);
  judgesValueCopy.value = e.juryIds.split(",").map(Number);
  // 获取竞赛起始时间和评审结束时间戳,判断现在时间是否在比赛中
  let startTime = new Date(e.startTime).getTime();
  let endTime = new Date(e.pendTime).getTime();
  let currentTimestamp = new Date().getTime();
  if (currentTimestamp > startTime && currentTimestamp < endTime) {
    judgesDisabled.value = true;
  } else {
    judgesDisabled.value = false;
  }

  editIds.value = e.teamIds.split(",");
  selectedItem.value = [];
  selectedIds.value = [];
  nextTick(() => {
    tableRef.value!.clearSelection();
    selectedIds.value = editIds.value.map((id) => +id);
  });
};

//删除
const deletes = async (e) => {
  ElMessageBox.confirm("是否确定删除此赛程？", "删除", {
    confirmButtonText: "确认删除",
    cancelButtonText: "取消",
    type: "warning",
  }).then(() => {
    BannerApi.schedulesDelete({ id: e.id });
    ElMessage.success("操作成功");
    setTimeout(() => {
      init();
    }, 500);
  });
};

//列表分页
const handleCurrentChange = (val: number) => {
  init(val);
};
// 数据


// 分页相关的状态
const pageNo = ref(1);
const totalPages = ref(1); // 总页数

// 获取当前页评委数据的函数
const fetchJudges = async () => {
  try {
    const result = await BannerApi.juryPage({ pageNo: pageNo.value, pageSize: 10 });
    console.log(result)

    if (result.list) {
      const pageSize = 10
      judgesOptions.value = result.list; // 设置当前页的数据
      totalPages.value = Math.ceil(result.total / pageSize); // 计算总页数
      console.log(totalPages.value)
    }
  } catch (error) {
    ElMessage.error('获取评委数据失败');
  }
};

// 下一页
const nextPage = () => {
  if (pageNo.value < totalPages.value) {
    pageNo.value++;
    fetchJudges(); // 获取下一页数据
  }
};

// 上一页
const prevPage = () => {
  if (pageNo.value > 1) {
    pageNo.value--;
    fetchJudges(); // 获取上一页数据
  }
};
</script>

<style scoped>
.pagination-controls {
  margin-top: 10px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.el-button {
  padding: 4px 10px;
}

.wrap {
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
  padding: 20px;
  margin-top: 6px;
  background: #fff;
  border-radius: 0 8px 8px;
  box-shadow: 4px 5px 16px 0 rgb(0 0 0 / 4%);
  box-sizing: border-box;
}

.box .input {
  width: 280px;
}

.box ::v-deep .el-button {
  color: #fff;
  background: #2742ac;
}

.box .el-table ::v-deep .operate {
  display: flex;
}

.box .el-table ::v-deep .operate .div {
  margin-right: 20px;
  color: #2742ac;
  cursor: pointer;
}

.box .el-table ::v-deep .operate .del {
  color: #e53838;
}

.box ::v-deep .el-dialogs {
  width: 70%;
  border-radius: 10px !important;
}

.box ::v-deep .el-dialogs .el-dialog__body {
  margin-right: 0 !important;
  border: 1px solid red !important;
}

.el-dialog-box {
  max-height: 70vh;
  padding: 0 20px;
  overflow-y: auto;
}

.el-dialog-box ::v-deep .el-dialog-box-line,
.el-dialog-box-line-div {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.el-dialog-box ::v-deep .el-dialog-box-line {
  justify-content: space-between;
  margin-bottom: 20px;
}

.el-dialog-box ::v-deep .el-dialog-box-line .span {
  position: relative;
  display: inline-block;
  width: 120px;
  text-align: right;
}

.el-dialog-box ::v-deep .el-dialog-box-line .span::before {
  color: red;
  content: "*";
}

.el-dialog-box ::v-deep .el-dialog-box-line .input {
  width: 100%;
}

.el-dialog-box .elPagination,
.elPagination {
  display: flex;
  justify-content: flex-end;
}

.elPagination {
  margin-top: 20px;
}

.el-dialog-box .elPagination ::v-deep .el-pager .is-active {
  background: #2742ac;
}

.el-dialog-foter {
  display: flex;
  justify-content: center;
  margin-top: 40px;
}

.el-dialog-foter>div {
  width: 94px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  cursor: pointer;
}

.el-dialog-foter>div:first-child {
  margin-right: 20px;
  background: #fff;
  border: 1px solid #ddd;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(159 178 233 / 10%), 0 1px 2px 0 rgb(159 178 233 / 10%),
    1px 3px 3px 0 rgb(159 178 233 / 9%), 2px 7px 4px 0 rgb(159 178 233 / 5%),
    3px 12px 5px 0 rgb(159 178 233 / 1%), 4px 19px 5px 0 rgb(159 178 233 / 0%);
}

.el-dialog-foter>div:last-child {
  color: #fff;
  background: #2742ac;
  border-radius: 10px;
  opacity: 1;
  box-shadow: 0 0 0 0 rgb(60 108 254 / 10%), 0 1px 1px 0 rgb(60 108 254 / 10%),
    0 2px 2px 0 rgb(60 108 254 / 9%), 0 5px 3px 0 rgb(60 108 254 / 5%),
    0 8px 3px 0 rgb(60 108 254 / 1%), 0 13px 4px 0 rgb(60 108 254 / 0%);
}
</style>
