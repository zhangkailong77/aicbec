<template>
    <header class="main-header">
        <div class="header-content">
            <div class="logo">
                <img src="../assets/logo.svg" alt="A base Logo" /> <!-- Vue的默认logo，可以替换 -->
                <span>产品库</span>
            </div>
            <nav class="main-nav">
                <a href="#" class="active">首页</a>
                <a href="#">发现</a>
                <a href="#">GPTS</a>
                <a href="#">排行榜</a>
                <a href="#">提交</a>
            </nav>
            <div class="user-actions">
                <a href="#">登录/注册</a>
            </div>
        </div>
    </header>
</template>

<style scoped>
/* 省略了logo图片，你可以自己添加一个 */
.main-header {
    background-color: #fff;
    border-bottom: 1px solid #e0e0e0;
    padding: 0 20px;
}

.header-content {
    max-width: 1200px;
    margin: 0 auto;
    height: 64px;
    display: flex;
    align-items: center;
    justify-content: space-between;
}

.logo {
    display: flex;
    align-items: center;
    font-size: 20px;
    font-weight: bold;
}

.logo img {
    height: 24px;
    margin-right: 8px;
}

.logo span {
    background-color: #4a90e2;
    color: white;
    font-size: 12px;
    padding: 2px 6px;
    border-radius: 4px;
    margin-left: 8px;
}

.main-nav a {
    margin: 0 16px;
    text-decoration: none;
    color: #333;
    font-size: 16px;
    padding: 8px;
    border-radius: 6px;
    transition: background-color 0.3s;
}

.main-nav a:hover,
.main-nav a.active {
    background-color: #f0f5ff;
    color: #4a90e2;
}

.user-actions a {
    text-decoration: none;
    color: #666;
    font-size: 16px;
}
</style>