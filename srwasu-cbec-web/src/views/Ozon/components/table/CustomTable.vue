<script setup lang="ts">
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'

interface Header {
  main: string
  sub?: string
  key: string
  subKey?: string
  minWidth?: number | string
}

interface Row {
  [key: string]: string | number
}

const props = defineProps<{
  fixedHeaders: Header[]
  rows: Row[]
  actionColumnWidth?: number | string | '100px'
  showCellBorders?: boolean
  showRowDividers?: boolean
  rowHeight?: number | string
  headerHeight?: number | string
  enableAction?: boolean
}>()

const {
  actionColumnWidth = '100px',
  rowHeight = '60px',
  headerHeight = '60px'
} = props

/** ======== 标准化工具函数 ======== **/
function normalizeMinWidth(width?: number | string) {
  if (!width) return '0px'
  return typeof width === 'number' ? `${width}px` : width
}

function normalizeHeight(height?: number | string) {
  if (typeof height === 'number') return `${height}px`
  return height || ''
}

/** ======== 响应式状态 ======== **/
const tableContainer = ref<HTMLElement | null>(null)
const containerWidth = ref(0)

/** ======== 计算最小总宽度 ======== **/
const totalMinWidth = computed(() => {
  const fixedHeadersWidth = props.fixedHeaders.reduce(
    (acc, header) => acc + parseFloat(normalizeMinWidth(header.minWidth)),
    0
  )
  const actionWidth = parseFloat(normalizeMinWidth(props.actionColumnWidth))
  return fixedHeadersWidth + actionWidth
})

/** ======== 计算列宽 ======== **/
const columnWidths = computed(() => {
  const minWidths = props.fixedHeaders.map(header =>
    parseFloat(normalizeMinWidth(header.minWidth))
  )
  const actionWidth = parseFloat(normalizeMinWidth(props.actionColumnWidth))

  if (containerWidth.value <= totalMinWidth.value) {
    return [...minWidths, actionWidth].map(width => `${width}px`)
  } else {
    const remainingWidth = containerWidth.value - totalMinWidth.value
    const extraWidth = remainingWidth / (props.fixedHeaders.length + (props.actionColumnWidth ? 1 : 0))
    return [...minWidths, actionWidth].map(width => `${width + extraWidth}px`)
  }
})

/** ======== Resize 监听 ======== **/
const resizeObserver = new ResizeObserver((entries) => {
  containerWidth.value = entries[0].contentRect.width
})

onMounted(() => {
  if (tableContainer.value) {
    resizeObserver.observe(tableContainer.value)
  }
})

onBeforeUnmount(() => {
  resizeObserver.disconnect()
})
</script>

<template>
  <div class="table-scroll-wrapper">
    <div
      class="enhanced-table"
      ref="tableContainer"
      :class="{
      'no-cell-borders': !showCellBorders,
      'no-row-dividers': !showRowDividers
    }"
    >
      <div class="table-wrapper">
        <div class="left-fixed-table-columns">
          <table>
            <thead>
              <tr>
              <!-- 固定列 -->
              <th
                v-for="(header, index) in fixedHeaders"
                :key="header.key"
                :data-key="header.key"
                class="fixed left"
                :style="{
                minWidth: normalizeMinWidth(header.minWidth),
                width: columnWidths[index],
                height: normalizeHeight(headerHeight)
              }"
              >
                <div class="cell">
                  <slot :name="`header-${header.key}`" :header="header">
                    <div class="header-content">
                      <div class="main-header">{{ header.main }}</div>
                      <div v-if="header.sub" class="sub-header">{{ header.sub }}</div>
                    </div>
                  </slot>
                </div>
              </th>

              <!-- 操作列 -->
              <th
                v-if="enableAction"
                class="fixed right"
                :style="{
                minWidth: normalizeMinWidth(actionColumnWidth),
                width: columnWidths[fixedHeaders.length],
                height: normalizeHeight(headerHeight)
              }"
              >
                <div class="cell">
                  <slot name="header-action">
                    <div class="header-content">
                      <div class="main-header">操作</div>
                    </div>
                  </slot>
                </div>
              </th>
            </tr>
            </thead>

            <tbody class="table-body" v-if="rows.length>0">
              <tr
              v-for="(row, rowIndex) in rows"
              :key="rowIndex"
              :style="{ height: normalizeHeight(rowHeight) }"
              >
                <!-- 固定列数据 -->
                <td
                  v-for="(header, index) in fixedHeaders"
                  :key="header.key"
                  :data-key="header.key"
                  class="fixed left"
                  :style="{
                  minWidth: normalizeMinWidth(header.minWidth),
                  width: columnWidths[index],
                  height: normalizeHeight(rowHeight)
                }"
                >
                  <div class="cell">
                    <slot :name="`cell-${header.key}`" :row="row" :text="row[header.key]">
                      <div class="main-content">{{ row[header.key] }}</div>
                      <div v-if="header.subKey" class="sub-content">
                        {{ row[header.subKey] }}
                      </div>
                    </slot>
                  </div>
                </td>
                <!-- 滚动列数据 -->
                <!-- 操作列数据 -->
                <td
                  v-if="enableAction"
                  class="fixed right"
                  :style="{
                  minWidth: normalizeMinWidth(actionColumnWidth),
                  width: columnWidths[fixedHeaders.length],
                  height: normalizeHeight(rowHeight)
                }"
                >
                  <slot name="actions" :row="row"></slot>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <div v-if="rows.length<=0" class="empty-tip">
          <slot name="empty-tip"></slot>
        </div>
      </div>
    </div>

  </div>

</template>

<style scoped>
.enhanced-table {
  position: relative;
  border-radius: 4px;
  background: white;
  font-family: system-ui, sans-serif;
  width: 100%;
  overflow: visible;
}

.enhanced-table tbody tr:hover td.fixed {
  background-color: inherit !important;
  filter: brightness(0.98);
}

.table-wrapper {
  width: max-content;
  height: 100%;
  min-width: 100%;
  position: relative;
}

table {
  border-collapse: collapse;
  border-spacing: 0;
  table-layout: fixed;
  width: auto;
}

th,
td {
  border: 1px solid #ebeef5;
  background: #ffffff;
  box-sizing: border-box;
  line-height: 1;
  word-wrap: break-word;
  padding: 0;
  position: relative;
  width: 100%;
  height: 100%;
}

.table-body tr:hover {
  background: #f5f7fa;
  td {
    background: #f5f7fa;
  }
}


th {
  position: sticky;
  top: 0;
  background: #f5f7fa;

  transition: background 0.2s;
  font-weight: 600;
}

.fixed {
  position: sticky;

}

.fixed.left {
  left: 0;

}

.fixed.right {
  right: 0;

}

.header-content {
  display: flex;
  flex-direction: column;
  height: 100%;
  justify-content: center;
}

.main-header {
  font-size: 13px;
  color: #303133;
}

.sub-header {
  font-size: 12px;
  color: #909399;
}

.main-content {
  padding: 5px;
  font-size: 14px;
  color: #606266;
}

.sub-content {
  padding: 0 5px;
  font-size: 12px;
  color: #909399;
}

.cell {
  width: 100%;
  height: 100%;
}

.no-cell-borders th,
.no-cell-borders td {
  border: none !important;
}

.no-row-dividers th,
.no-row-dividers tbody tr:not(:last-child) td {
  border-bottom: none !important;
}

.enhanced-table:not(.no-row-dividers) th,
.enhanced-table:not(.no-row-dividers) tbody tr td {
  border-bottom: 2px solid #ebeef5 !important;
}

.empty-tip{
  display: flex;
  justify-content: center;
  align-content: center;
  width: 100vw;
  height: 100%;
}
</style>
