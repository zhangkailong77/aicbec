<template>
  <div class="three-dot-menu" ref="menuRef" @click.stop>
    <button
      class="menu-button"
      :class="{ active: menuOpen }"
      @click="toggleMenu"
      @mouseover="hover = true"
      @mouseleave="hover = false"
      :style="buttonStyle"
      aria-haspopup="true"
      :aria-expanded="menuOpen"
    >
      <ElIcon :style="{ transform: 'rotate(90deg)', color: iconColor }">
        <More />
      </ElIcon>
    </button>

    <div
      v-if="menuOpen"
      :class="['dropdown-menu', dropdownPositionClass]"
      :style="{ backgroundColor: dropdownBackgroundColor }"
      role="menu"
    >
      <div class="dropdown-items-container">
        <button
          v-for="(item, index) in menuItems"
          :key="index"
          class="dropdown-item"
          @click="handleAction(item)"
          role="menuitem"
        >
          <span class="dropdown-item-label">{{ item.label }}</span>
        </button>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import {
  ref,
  defineProps,
  defineEmits,
  computed,
  onMounted,
  onBeforeUnmount,
} from 'vue';
import { ElIcon } from 'element-plus';
import { More } from '@element-plus/icons-vue';

defineOptions({ name: 'OzonThreeDotMenu' });

const props = defineProps({
  menuItems: {
    type: Array,
  },
  position: {
    type: String,
    default: 'bottom',
  },
  buttonBackgroundColor: {
    type: String,
    default: 'rgba(240,240,240,0)',
  },
  hoverBackgroundColor: {
    type: String,
    default: '#e0e0e0',
  },
  activeBackgroundColor: {
    type: String,
    default: 'rgba(160,160,160,0.23)',
  },
  iconColor: {
    type: String,
    default: 'rgb(89,86,86)',
  },
});

const emit = defineEmits(['actionTriggered']);

const menuOpen = ref(false);
const hover = ref(false);

const menuId = Symbol('OzonThreeDotMenu');
const menuRef = ref<HTMLElement | null>(null);

const toggleMenu = () => {
  if (menuOpen.value) {
    menuOpen.value = false;
  } else {
    menuOpen.value = true;
    window.dispatchEvent(new CustomEvent('ozon-menu-opened', { detail: menuId }));
  }
};

const handleAction = (item: { label: string; action: string }) => {
  menuOpen.value = false;
  emit('actionTriggered', item.action);
};

const dropdownPositionClass = computed(() => {
  return props.position === 'top' ? 'dropdown-menu-top' : 'dropdown-menu-bottom';
});

const buttonStyle = computed(() => {
  let backgroundColor = props.buttonBackgroundColor;
  if (hover.value) {
    backgroundColor = props.hoverBackgroundColor;
  }
  if (menuOpen.value) {
    backgroundColor = props.activeBackgroundColor;
  }
  return {
    backgroundColor: backgroundColor,
  };
});

const handleClickOutside = (event: MouseEvent) => {
  if (menuRef.value && !menuRef.value.contains(event.target as Node)) {
    menuOpen.value = false;
  }
};

const handleGlobalMenuOpened = (event: Event) => {
  const customEvent = event as CustomEvent;
  if (customEvent.detail !== menuId) {
    menuOpen.value = false;
  }
};

onMounted(() => {
  document.addEventListener('click', handleClickOutside);
  window.addEventListener('ozon-menu-opened', handleGlobalMenuOpened);
});

onBeforeUnmount(() => {
  document.removeEventListener('click', handleClickOutside);
  window.removeEventListener('ozon-menu-opened', handleGlobalMenuOpened);
});
</script>

<style scoped>
.three-dot-menu {
  position: relative;
  display: inline-block;
}

.menu-button {
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
  color: blue;
  padding: 0;
  width: 40px;
  height: 40px;
  display: flex;
  justify-content: center;
  align-items: center;
  transition: background-color 0.2s ease, color 0.2s ease, transform 0.1s ease;
}

.menu-button.active {
  color: darkblue;
}

.menu-button:active {
  transform: scale(0.95);
}

.dropdown-menu {
  position: absolute;
  right: 0;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.2);
  border-radius: 10px;
  z-index: 1000;
  padding: 10px 0;
  background: white;
  white-space: nowrap;
}

.dropdown-menu-top {
  bottom: 100%;
  margin-bottom: 10px;
}

.dropdown-menu-bottom {
  top: 50px;
}

.dropdown-items-container {
  width: 100%;
}

.dropdown-item {
  display: block;
  width: 100%;
  padding: 10px;
  text-align: left;
  border: none;
  background: white;
  cursor: pointer;
  font-size: 15px;
  transition: background-color 0.2s ease;
}

.dropdown-item:hover {
  background-color: #f5f5f5;
}
</style>
