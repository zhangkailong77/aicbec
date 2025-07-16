<template>
    <section class="hero-section">
        <h1>发现最新最佳 <strong>AI</strong> 产品</h1>
        <p>20898+个最佳人工智能产品和服务, 每日持续更新</p>
        <div class="search-bar">
            <input type="text" placeholder="你在找什么？快告诉我...">
            <button>→</button>
        </div>
    </section>
</template>

<style scoped>
.hero-section {
    text-align: center;
    padding: 80px 20px;
}

h1 {
    font-size: 48px;
    font-weight: 600;
    margin-bottom: 16px;
    color: #222;
}

h1 strong {
    color: #4a90e2;
    /* 模仿Logo的蓝色 */
}

p {
    font-size: 18px;
    color: #666;
    margin-bottom: 32px;
}

.search-bar {
    display: flex;
    justify-content: center;
    align-items: center;
    max-width: 600px;
    margin: 0 auto;
}

input {
    width: 100%;
    padding: 16px 24px;
    font-size: 16px;
    border: 1px solid #e0e0e0;
    border-radius: 30px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
    outline: none;
    transition: border-color 0.3s;
}

input:focus {
    border-color: #4a90e2;
}

button {
    background-color: #fff;
    border: 1px solid #e0e0e0;
    border-radius: 50%;
    width: 48px;
    height: 48px;
    font-size: 24px;
    margin-left: -55px;
    /* 让按钮覆盖在输入框上 */
    cursor: pointer;
    transition: background-color 0.3s;
}

button:hover {
    background-color: #f5f5f5;
}
</style>