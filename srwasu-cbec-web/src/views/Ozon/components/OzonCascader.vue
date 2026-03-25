<template>
  <div class="filter-container">
    <!-- 筛选器按钮 -->
    <div class="filter-toggle" @click="toggleExpand">
      筛选器 {{ isExpanded ? '▴' : '▾' }}
    </div>

    <!-- 筛选器展开的卡片 -->
    <div v-if="isExpanded" class="filter-dropdown">
      <!-- 左侧分类 -->
      <div class="filter-sidebar">
        <ul class="filter-list">
          <li
            v-for="(filter, index) in filters"
            :key="index"
            :class="{ active: index === activeFilter }"
            class="filter-item"
            @click="selectFilter(index)"
          >
            条件{{ index + 1 }}
          </li>
        </ul>
      </div>

      <!-- 右侧内容 -->
      <div class="filter-content">
        <slot name="content" :active-filter="activeFilter" ></slot>
      </div>

      <!-- 操作按钮 -->
      <div class="filter-footer">
        <el-button class="filter-footer-apply" size="small" @click="applyFilters">
          应用
        </el-button>
        <el-button class="filter-footer-reset" size="small" @click="resetFilters">
          重置
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { ElButton } from 'element-plus';

const isExpanded = ref(false);
const activeFilter = ref(0); // 当前激活的分类索引

// 左侧筛选器选项
const filters = ['条件1', '条件2', '条件3', '条件4'];

const toggleExpand = () => {
  isExpanded.value = !isExpanded.value;
};

const selectFilter = (index) => {
  activeFilter.value = index;
};

const applyFilters = () => {
  console.log('应用的筛选条件:', `条件${activeFilter.value + 1}`);
};

const resetFilters = () => {
  activeFilter.value = 0;
  console.log('筛选条件已重置');
};
</script>

<style scoped>
.filter-container {
  position: relative;
}

.filter-toggle {
  display: flex;
  width: 30%;
  height: 50px;
  font-size: 16px;
  color: #7a7a7b;
  cursor: pointer;
  background-color: #f0f2f5;
  border: 2px solid #f0f2f5;
  border-radius: 10px;
  justify-content: center;
  align-items: center;
}

.filter-toggle:hover {
  background-color: white;
  border-color: #bbc9d7;
}

.filter-dropdown {
  position: absolute;
  top: 100%;
  left: 0;
  z-index: 10;
  width: 160%;
  height: 350px;
  padding: 10px;
  margin-top: 10px;
  background: #fff;
  border: 1px solid #ebeef5;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgb(0 0 0 / 10%);
}

.filter-sidebar {
  float: left;
  width: 30%;
  border-right: 1px solid #ebeef5;
}

.filter-list {
  padding: 10px;
  margin-top: 5%;
  margin-left: 0;
  list-style: none;
}

.filter-item {
  padding: 8px;
  margin-bottom: 10px;
  font-size: 16px;
  color: #606266;
  cursor: pointer;
}

.filter-item.active {
  border-left: #005cff 5px solid;
}

.filter-content {
  width: 70%;
  padding: 16px;
  margin-left: 31%;
  font-size: 14px;
}

.filter-footer {
  position: absolute;
  bottom: 10px;
  left: 10px;
  display: flex;
  justify-content: flex-start;
  align-items: center;
  gap: 5px;
  width: calc(100% - 20px);
  padding: 0 10px;
}

.filter-footer .el-button {
  height: 40px;
  min-width: 60px;
  margin-top: 10px;
  margin-bottom: 5px !important;
  font-size: 15px;
  font-weight: bold;
  border-radius: 6px;
}

.filter-footer-apply {
  color: white;
  background-color: #005cff;
  border-color: #005cff;
}

.filter-footer-apply:hover {
  color: white;
  background-color: #0045bd;
  border-color: #0045bd;
}

.filter-footer-reset {
  color: #005cff;
  background-color: #f0f2f5;
  border-color: #f0f2f5;
}

.filter-footer-reset:hover {
  color: #005cff;
  background-color: #e6ebf1;
  border-color: #e6ebf1;
}
</style>
