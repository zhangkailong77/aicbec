<template>
    <div class="judge-dashboard-container">
        <h1>评委工作台</h1>
        <p>欢迎您，评委！您已成功登录。</p>
        <el-button type="primary" @click="goBackToHome">返回首页</el-button>
    </div>
</template>

<script lang="ts" setup>
import { useRouter } from 'vue-router';
import { ElButton } from 'element-plus';

const router = useRouter();

const goBackToHome = () => {
    router.push('/');
};
</script>

<style scoped>
.judge-dashboard-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 100vh;
    color: #333;
}

h1 {
    font-size: 2.5rem;
    margin-bottom: 1rem;
}

p {
    font-size: 1.2rem;
    margin-bottom: 2rem;
}
</style>