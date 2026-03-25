<template>
  <el-dialog custom-class="card-dialog" v-model="dialogVisible" title="编辑分类" width="800" @close="dialogVisible = false">
    <div>
      <div class="card-body">
        <el-input v-model="ruleForm.search" @input="searchInput" class="search-input" placeholder="请输入产品关键词" :suffix-icon="Search" @keyup.enter="getCategory" />
        <el-cascader-panel ref="cascaderRef" style="height: 320px; margin-top: 15px; background: #fff;" :options="options" @change="selectCategories" :props="cascaderProps" v-model="categoriesId" />
      </div>
      <div class="card-bottom">
        <div>
          <span v-show="cName">正在选择的是：{{ cName }}</span>
        </div>
        <div>
          <el-button @click="cancelSelect">取消</el-button>
          <el-button type="primary" color="#ee4d2d" @click="confirmSelect">确认</el-button>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref } from "vue"
import { get } from '@/api/B2B/inquiry/category'
import { Search } from '@element-plus/icons-vue'

const cascaderProps = ref({
  label: 'title',
  value: 'id',
  emitPath: false
})


const ruleForm = ref({
  search: '',
  selectText: '',
})
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  },
  categories: {
    type: String,
    default: ''
  },
  categoriesName: {
    type: String,
    default: ''
  }
})
const options = ref([])

const getCategory = async () => {
  try {
    const res = await get({ keywords: ruleForm.value.search })
    console.log(res)
    options.value = res
  } catch (e) {
    console.log(e)
  }
}

onMounted(() => {
  getCategory();
})

const searchInput = (val: string) => {
  if (val === '') {
    getCategory()
  }
}

const emit = defineEmits(['update:visiable', 'update:categories', 'update:categoriesName'])
const dialogVisible = computed({
  set: (val) => { emit('update:visiable', val) },
  get: () => props.visiable
})

const categoriesId = ref(props.categories)
const cName = ref(props.categoriesName)

const cascaderRef = ref<any>(null);
const selectCategories = (val: any) => {
  const label = cascaderRef.value.getCheckedNodes(0)
  console.log(label[0].pathLabels)
  cName.value = label[0].pathLabels.join(' > ')
  console.log(props.categories)
}


const cancelSelect = () => {
  dialogVisible.value = false
}

const confirmSelect = () => {
  dialogVisible.value = false
  emit('update:visiable', false)
  emit('change', {
    categories: categoriesId.value,
    categoriesName: cName.value
  })
  // emit('change', categoriesId.value)
  // emit('change', cName.value)
}

</script>

<style lang="less" scoped>
:deep(.el-cascader-menu__wrap.el-scrollbar__wrap) {
  height: 320px;
}

.card-body {
  background: #f3f3f3;
  padding: 20px;
}

.search-input {
  width: 240px;
}

.card-bottom {
  display: flex;
  justify-content: space-between;
  margin-top: 20px;
}
</style>

<style>
:deep(.el-dialog__body) {
  padding-top: 10px !important;
}
</style>