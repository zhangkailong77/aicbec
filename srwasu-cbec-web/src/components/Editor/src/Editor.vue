<template>
  <div class="z-99 border-1 border-[var(--el-border-color)] border-solid">
    <!-- 工具栏 -->
    <Toolbar
      :editor="editorRef"
      :editorId="editorId"
      class="border-0 b-b-1 border-[var(--el-border-color)] border-solid"
    />
    <!-- 编辑器 -->
    <Editor
      v-model="valueHtml"
      :defaultConfig="editorConfig"
      :editorId="editorId"
      :style="editorStyle"
      @on-change="handleChange"
      @on-created="handleCreated"
    />
  </div>
</template>

<script lang="ts" setup>
import { ref, computed, watch, onBeforeUnmount, shallowRef } from 'vue'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { IDomEditor, IEditorConfig } from '@wangeditor/editor'
import { ElMessage } from 'element-plus'

const props = defineProps({
  editorId: String,
  height: [Number, String],
  editorConfig: {
    type: Object,
    default: () => undefined
  },
  readonly: Boolean,
  modelValue: String
})

const emit = defineEmits(['change', 'update:modelValue'])
const editorRef = shallowRef<IDomEditor>()
const valueHtml = ref('')

// 监听modelValue的变化，确保数据同步
watch(() => props.modelValue, (val: string) => {
  if (val === valueHtml.value) return
  valueHtml.value = val
}, { immediate: true })

watch(() => valueHtml.value, (val: string) => {
  emit('update:modelValue', val)
})

// 初始化编辑器时的操作
const handleCreated = (editor: IDomEditor) => {
  editorRef.value = editor
}

// 配置编辑器：禁用某些功能但显示菜单
const editorConfig = computed((): IEditorConfig => {
  return Object.assign(
    {
      placeholder: '请输入内容...',
      readOnly: props.readonly,
      customAlert: (s: string, t: string) => {
        // 自定义提示，禁用时弹出提示
        ElMessage.warning(`${s} 功能已禁用`)
      },
      autoFocus: false,
      scroll: true,
      MENU_CONF: {
        // 禁用图片和视频的上传功能，同时保留按钮可见
        uploadImage: {
          async customUpload() {
            ElMessage.error('图片上传功能已禁用')
          }
        },
        uploadVideo: {
          async customUpload() {
            ElMessage.error('视频上传功能已禁用')
          }
        },
        // 如果需要禁用其他功能，比如加粗
        bold: {
          onClick() {
            ElMessage.error('加粗功能已禁用')
          }
        },
        italic: {
          onClick() {
            ElMessage.error('斜体功能已禁用')
          }
        }
      }
    },
    props.editorConfig || {}
  )
})

// 样式控制
const editorStyle = computed(() => {
  return {
    height: typeof props.height === 'number' ? `${props.height}px` : props.height
  }
})

const handleChange = (editor: IDomEditor) => {
  emit('change', editor)
}

// 销毁编辑器
onBeforeUnmount(() => {
  const editor = editorRef.value
  editor?.destroy()
})
</script>

<style src="@wangeditor/editor/dist/css/style.css"></style>
