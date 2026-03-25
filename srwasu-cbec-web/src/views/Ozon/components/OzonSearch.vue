<template>
  <OzonInput
    v-model="searchValue"
    :placeholder="placeholder"
    :is-show-float-label="false"
    :is-show-placeholder-input="true"
    @update:model-value="updateValue"
    @focus="handleFocus"
    @blur="handleBlur"
    @keydown="handleKeydown"
  >
    <!-- 前缀插槽：搜索图标 -->
    <template #prefixIcon>
      <svg width="24" height="24">
        <use :href="`${icons}#icon-search`" class="search-icon" @click="handleSearch"/>
      </svg>
    </template>

    <!-- 后缀插槽：加载动画和清除图标 -->
    <template #suffixIcon>
      <span class="loading-indicator" v-show="isLoading"></span>
      <ElIcon
        v-if="searchValue && !isLoading"
        class="clear-icon cursor-pointer"
        @click.stop="clearInput"
      >
        <Close />
      </ElIcon>
    </template>
  </OzonInput>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue';
import { Close } from '@element-plus/icons-vue';
import OzonInput from './OzonInput.vue';
import icons from '@/assets/svgs/ozon/icons.svg'

const props = defineProps({
  modelValue: {
    type: String,
    default: ''
  },
  placeholder: {
    type: String,
    default: '请输入搜索内容'
  },
  search: {
    type: Function,
    default: () => {}
  },
  searchOnChange: {
    type: Boolean,
    default: false
  }
});

const emit = defineEmits(['update:modelValue', 'search', 'focus', 'blur', 'keydown', 'clear']);

const searchValue = ref(props.modelValue);
const isLoading = ref(false);
const lastSearchValue = ref(props.modelValue);

const updateValue = (value) => {
  searchValue.value = value;
  emit('update:modelValue', value);

  if (props.searchOnChange) {
    handleSearch();
  }
};

const handleSearch = async () => {
  if (searchValue.value === lastSearchValue.value) {
    return;
  }

  isLoading.value = true;
  emit('search', searchValue.value);

  try {
    await props.search(searchValue.value);
    lastSearchValue.value = searchValue.value;
  } catch (error) {
    console.error('搜索失败:', error);
  } finally {
    isLoading.value = false;
  }
};

const clearInput = () => {
  searchValue.value = '';
  emit('update:modelValue', '');
  emit('clear');
  lastSearchValue.value = '';
};

const handleFocus = (event) => {
  emit('focus', event);
};

const handleBlur = (event) => {
  // if (searchValue.value !== lastSearchValue.value) {
  //   handleSearch();
  // }
  emit('blur', event);
};

const handleKeydown = (event) => {
  if (event.key === 'Enter') {
    handleSearch();
  }
  emit('keydown', event);
};

// 监听 modelValue 的变化，同步到 searchValue
watch(() => props.modelValue, (newValue) => {
  searchValue.value = newValue;
});
</script>

<style scoped>
@import url('@/views/Ozon/components/ozonBox.scss');

.search-icon {
  color: darkgray;
  cursor: pointer;
}

.clear-icon {
  color: #c0c4cc;
  cursor: pointer;
}

.clear-icon:hover {
  color: #909399;
}
</style>
