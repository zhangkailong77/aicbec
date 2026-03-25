<script setup lang="ts">
import EnhancedTable from './CustomTable.vue'
import { defineProps, computed, ref } from 'vue'
import OzonTableDropdown from '@/views/Ozon/components/table/OzonTableDropdown.vue'
import icons from '@/assets/svgs/ozon/icons.svg'

defineOptions({ name: 'OzonTable' })

interface HeaderStyle {
  textAlign?: 'left' | 'right' | 'center' | 'justify'
  fontWeight?: string
  fontSize?: string
  color?: string
  verticalAlign?: 'top' | 'middle' | 'bottom'
  padding?: number
}

interface Header {
  key: string
  main: string
  sub?: string
  minWidth?: number | string
  action?: 'search' | 'filter' | 'sort'
  style?: HeaderStyle
  hideable?: boolean
  handleCloseHeaderDropdown?: (header: Header) => void
  isApplyHeaderAction?: false
}

interface Row {
  [key: string]: any
}

const props = defineProps<{
  fixedHeaders: Header[]
  scrollableHeaders?: Header[]
  rows: Row[]
  actionColumnWidth?: number | string | '150px'
  showCellBorders?: boolean
  showRowDividers?: boolean
  rowHeight?: number | string
  headerHeight?: number | string
  enableAction?: boolean
}>()

// 计算属性：判断是否有滚动列
const hasScrollableHeaders = computed(() => {
  return props.scrollableHeaders && props.scrollableHeaders.length > 0
})

// 计算属性：生成样式对象
const getHeaderStyle = (header: Header) => {
  return {
    textAlign: header?.style?.textAlign || 'left',
    fontWeight: header?.style?.fontWeight || 'normal',
    fontSize: header?.style?.fontSize || '13px',
    color: header?.style?.color || '#303133',
    verticalAlign: header?.style?.verticalAlign || 'middle'
  }
}

// 用于存储列的显示状态
const visibleColumns = ref<Record<string, boolean>>({})

const handleCloseHeaderDropdown = (header: Header) => {
  if (header.handleCloseHeaderDropdown) {
    header.handleCloseHeaderDropdown(header)
  }
}

// 初始化列的显示状态
props.fixedHeaders.forEach((header) => {
  visibleColumns.value[header.key] = true
})

if (props.scrollableHeaders) {
  props.scrollableHeaders.forEach((header) => {
    visibleColumns.value[header.key] = true
  })
}

// 切换列的显示状态
const toggleColumnVisibility = (key: string) => {
  visibleColumns.value[key] = !visibleColumns.value[key]
}

// 过滤固定列，移除不可见的列
const visibleFixedHeaders = computed(() => {
  return props.fixedHeaders.filter((header) => visibleColumns.value[header.key])
})

// 过滤滚动列，移除不可见的列
const visibleScrollableHeaders = computed(() => {
  return (props.scrollableHeaders || []).filter((header) => visibleColumns.value[header.key])
})
</script>

<template>
  <EnhancedTable
    v-bind="$props"
    :fixed-headers="visibleFixedHeaders"
    :scrollable-headers="visibleScrollableHeaders"
    :cell-class="
      (row, column) => {
        if (column.fixed && column.index === fixedHeaders.length - 1 && hasScrollableHeaders) {
          return 'last-fixed-column'
        }
        return ''
      }
    "
  >
    <template
      v-for="(header, index) in fixedHeaders"
      :key="header.key"
      #[`header-${header.key}`]="{ header: h }"
    >
      <div
        class="custom-header"
        :class="{ 'last-fixed-column': index === fixedHeaders.length - 1 && hasScrollableHeaders }"
        v-if="visibleColumns[h.key]"
      >
        <template v-if="h?.action">
          <slot :name="`header-action-${h.key}`" :header="h">
            <OzonTableDropdown @close="handleCloseHeaderDropdown(header)">
              <template #trigger>
                <div class="text-container" :style="getHeaderStyle(h)">
                  <div class="main-header-container">
                    <span class="main-header">
                      {{ h.main }}
                    </span>
                    <span
                      class="action-header-icon"
                      :class="{ 'is-active': header.isApplyHeaderAction }"
                    >
                      <svg width="17" height="17">
                        <use
                          v-if="header.action === 'search'"
                          :href="`${icons}#icon-search`"
                          class="search-icon"
                          @click="handleSearch"
                        />
                      </svg>
                    </span>
                  </div>
                  <div v-if="h.sub" class="sub-header">{{ h.sub }}</div>
                </div>
              </template>
              <template #menu>
                <div class="dropdown-menu">
                  <slot :name="`header-action-menu-${h.key}`" :header="h"></slot>
                </div>
              </template>
            </OzonTableDropdown>
          </slot>
        </template>
        <template v-else>
          <slot :name="`header-${h.key}`" :header="h">
            <div class="text-container" :style="getHeaderStyle(h)">
              <div class="main-header">{{ h.main }}</div>
              <div v-if="h.sub" class="sub-header">{{ h.sub }}</div>
            </div>
          </slot>
        </template>
      </div>
    </template>

    <template
      v-for="header in scrollableHeaders"
      :key="header.key"
      #[`header-${header.key}`]="{ header: h }"
    >
      <div class="custom-header" v-if="visibleColumns[h.key]">
        <template v-if="h?.action">
          <OzonTableDropdown>
            <template #trigger>
              <div class="text-container" :style="getHeaderStyle(h)">
                <div class="main-header">{{ h.main }}</div>
                <div v-if="h.sub" class="sub-header">{{ h.sub }}</div>
              </div>
            </template>
            <template #menu>
              <div class="dropdown-menu">
                <slot :name="`header-action-menu-${h.key}`" :header="h"></slot>
              </div>
            </template>
          </OzonTableDropdown>
        </template>
        <template v-else>
          <slot :name="`header-${h.key}`" :header="h">
            <div class="text-container" :style="getHeaderStyle(h)">
              <div class="main-header">{{ h.main }}</div>
              <div v-if="h.sub" class="sub-header">{{ h.sub }}</div>
            </div>
          </slot>
        </template>
      </div>
    </template>

    <template v-if="enableAction" #header-action>
      <div class="custom-header first-action-column">
        <OzonTableDropdown>
          <template #trigger>
            <div
              class="action-wrapper"
              style="display: flex; justify-content: center; align-items: center"
            >
              <span class="action-icon">
                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16">
                  <path
                    fill="currentColor"
                    d="M5.316 3.352c-.326-.102-.654-.195-.982-.29-1.462-.423-1.837-.531-2.83 1.188-.992 1.72-.71 1.99.386 3.044q.369.357.743.706-.375.35-.742.705C.793 9.76.512 10.031 1.505 11.75c.992 1.72 1.367 1.61 2.83 1.188.326-.095.656-.189.981-.29.076.333.159.665.24.996C5.921 15.122 6.015 15.5 8 15.5s2.079-.378 2.444-1.856c.081-.332.164-.663.24-.996.325.101.652.195.98.29 1.462.422 1.838.531 2.831-1.188.993-1.72.712-1.99-.386-3.044q-.367-.357-.742-.706.375-.35.742-.706c1.098-1.055 1.379-1.325.386-3.044-.992-1.72-1.367-1.611-2.83-1.188-.327.095-.655.188-.981.29-.076-.333-.159-.664-.24-.996C10.079.878 9.985.5 8 .5S5.921.88 5.556 2.357q-.124.496-.24.995M8 10.5a2.5 2.5 0 1 1 0-5 2.5 2.5 0 0 1 0 5"
                  />
                </svg>
              </span>
            </div>
          </template>

          <template #menu>
            <div class="action-dropdown-menu">
              <div class="header">
                <h4>表格设置</h4>
              </div>

              <div class="body">
                <div
                  v-for="header in [...fixedHeaders, ...(scrollableHeaders || [])]"
                  :key="header.key"
                >
                  <label v-if="header.hideable !== false">
                    <ElSwitch
                      v-model="visibleColumns[header.key]"
                      width="20px"
                      active-color="#0a62f3"
                    />
                    {{ header.main }}
                  </label>
                </div>
              </div>

            </div>
          </template>
        </OzonTableDropdown>
      </div>
    </template>

    <template
      v-for="(header, index) in fixedHeaders"
      :key="header.key"
      #[`cell-${header.key}`]="{ row }"
    >
      <div
        class="cell-container"
        :class="{ 'last-fixed-column': index === fixedHeaders.length - 1 && hasScrollableHeaders }"
        v-if="visibleColumns[header.key]"
      >
        <slot :name="`cell-container-${header.key}`" :row="row">
          <div class="text-container" :style="getHeaderStyle(header)">
            <slot :name="`cell-${header.key}`" :row="row">
              <div class="main-content">{{ row[header.key] }}</div>
              <div v-if="header.subKey" class="sub-content">
                {{ row[header.subKey] }}
              </div>
            </slot>
          </div>
        </slot>
      </div>
    </template>

    <template
      v-for="header in scrollableHeaders"
      :key="header.key"
      #[`cell-${header.key}`]="{ row }"
    >
      <slot :name="`cell-${header.key}`" :row="row">
        <div class="cell-container" v-if="visibleColumns[header.key]">
          <slot :name="`cell-container-${header.key}`" :row="row">
            <div class="text-container" :style="getHeaderStyle(header)">
              <slot :name="`cell-${header.key}`" :row="row">
                <div class="main-content">{{ row[header.key] }}</div>
                <div v-if="header.subKey" class="sub-content">
                  {{ row[header.subKey] }}
                </div>
              </slot>
            </div>
          </slot>
        </div>
      </slot>
    </template>

    <template v-if="enableAction" #actions="{ row }">
      <div class="cell-container first-action-column">
        <slot name="actions" :row="row"></slot>
      </div>
    </template>

    <template #empty-tip>
      <slot name="empty-tip"></slot>
    </template>
  </EnhancedTable>
</template>

<style scoped>
.custom-header {
  display: flex;
  flex-direction: column;
  justify-content: center;
  height: 100%;
  box-sizing: border-box;
}

.main-header-container {
  display: flex;
  align-items: center;
}

.main-header {
  font-size: inherit;
  color: inherit;

}

.action-header-icon {
  display: flex;
  align-items: center;
}

.action-header-icon.is-active {
  color: #0a62f3;
}

.sub-header {
  font-size: 13px;
  padding-top: 5px;
  color: #909399;
}

.text-container {
  padding: 16px 12px;
  width: 100%;
  height: 100%;
  box-sizing: border-box;
}

.cell-container {
  display: flex;
  flex-direction: column;
  justify-content: center;
  height: 100%;
  box-sizing: border-box;
}

.last-fixed-column {
  box-shadow: 2px 0 0 0 rgba(198, 194, 194, 0.45);
}

.first-action-column {
  box-shadow: -2px 0 0 0 rgba(198, 194, 194, 0.45) !important;
}

.main-content {
  font-size: 14px;
  color: #606266;
}

.sub-content {
  font-size: 12px;
  padding-top: 10px;
  color: #909399;
}

.custom-dropdown {
  width: 100%;
  height: 100%;
  box-sizing: border-box;
}

.action-wrapper {
  width: 100%;
  height: 100%;
}

.action-icon {
  padding: 8px;
  border-radius: 4px;
  background: rgba(143, 143, 143, 0.14);
  color: #0a62f3;
}

.action-icon:hover {
  background: rgba(143, 143, 143, 0.32);
}

.action-dropdown-menu {
  background: white;
  width: 300px;
}

.action-dropdown-menu label {
  display: block;
  padding: 7px 10px;
  cursor: pointer;
  height: 30px;

}

.action-dropdown-menu label:hover {
  background-color: #f5f5f5;
}

.action-dropdown-menu .header {
  padding: 0 10px;
}

.action-dropdown-menu .body {
  padding: 10px 0;
  box-shadow: 0 -2px 6px rgba(99, 99, 99, 0.2);
  overflow: auto;
  max-height: 300px;
}

</style>
