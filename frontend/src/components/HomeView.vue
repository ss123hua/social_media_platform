<script setup>
import { useRouter } from 'vue-router';

// 初始化路由
const router = useRouter();

/**
 * 處理頁面跳轉
 * @param {string} path 路徑 
 */
const goTo = (path) => {
  router.push(path);
};
</script>

<template>
  <div class="landing-page">
    

    <section class="hero-section">
      <div class="hero-text">
        <h1 class="title">串聯想法<br>定義你的社交新空間</h1>
        <p class="description">
          基於 Spring Boot 與 Vue.js 打造的跨界交流平台。<br>
          透過手機號碼快速驗證，開啟安全、匿名的對話視窗。
        </p>
        <div class="cta-group">
          <button class="btn btn-primary" @click="goTo('/login')">開始體驗</button>
          <button class="btn btn-outline" @click="goTo('/register')">註冊帳號</button>
        </div>
      </div>

      <div class="hero-graphic">
        <img src="../assets/home-banner.png" alt="Hero Banner" class="hero-image-render">
      </div>
    </section>

    <section class="features-section">
      <h2 class="section-title">平台特點</h2>
      <div class="feature-grid">
        <div class="feature-item">
          <div class="icon-box blue">📱</div>
          <h3>即時手機驗證</h3>
          <p>整合手機號碼註冊與登入流程，提供更直覺、安全的身份驗證體驗。</p>
        </div>
        <div class="feature-item">
          <div class="icon-box purple">🔒</div>
          <h3>安全性架構</h3>
          <p>嚴格防範 SQL Injection 與 XSS 攻擊，並透過資料庫 Stored Procedure 確保核心邏輯安全。</p>
        </div>
        <div class="feature-item">
          <div class="icon-box green">⚡</div>
          <h3>高效性能表現</h3>
          <p>採用三層式架構設計，優化後端 Application Server 處理效率，支撐高併發留言互動。</p>
        </div>
      </div>
    </section>

  </div>
</template>


<style scoped>
/* 全域容器設定 */
.landing-page {
  background-color: #121417; /* 深色背景 */
  color: #ffffff;
  min-height: 100vh;
  padding: 0 10%;
  font-family: 'PingFang TC', 'Microsoft JhengHei', sans-serif;
  overflow-x: hidden;
}

/* 導覽列樣式 */
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 30px 0;
}
.logo {
  font-size: 1.25rem;
  font-weight: 800;
  letter-spacing: 1px;
}
.nav-links .nav-item {
  color: #94a3b8;
  text-decoration: none;
  margin-left: 35px;
  font-size: 0.95rem;
  transition: color 0.3s;
}
.nav-links .nav-item:hover {
  color: #ffffff;
}
.login-link {
  border: 1px solid #334155;
  padding: 8px 20px;
  border-radius: 20px;
}

/* Hero Section */
.hero-section {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 100px 0 150px 0;
  gap: 50px;
}

.hero-text {
  flex: 1.2;
}
.title {
  font-size: 3rem;
  font-weight: 800;
  line-height: 1.1;
  margin-bottom: 25px;
  background: linear-gradient(to right, #ffffff, #94a3b8);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}
.description {
  color: #94a3b8;
  font-size: 1.15rem;
  line-height: 1.8;
  margin-bottom: 45px;
}

/* 按鈕設計 */
.cta-group {
  display: flex;
  gap: 20px;
}
.btn {
  padding: 14px 40px;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  border: none;
  transition: all 0.3s ease;
}
.btn-primary {
  background-color: #2563eb;
  color: #ffffff;
  box-shadow: 0 4px 15px rgba(37, 99, 235, 0.3);
}
.btn-primary:hover {
  transform: translateY(-2px);
  background-color: #1d4ed8;
}
.btn-outline {
  background: transparent;
  border: 1.5px solid #ffffff;
  color: #ffffff;
}
.btn-outline:hover {
  background: rgba(255, 255, 255, 0.1);
}

/* 右側圖形卡片 (複刻 CSS 繪圖) */
.hero-graphic {
  flex: 1;
  display: flex;
  justify-content: center;
}
.graphic-card {
  width: 460px;
  height: 290px;
  background: #ffffff;
  border-radius: 16px;
  position: relative;
  overflow: hidden;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.4);
}
.card-content {
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  color: #1e293b;
}
.sparkles {
  position: absolute;
  top: 25px;
  right: 45px;
  color: #db2777;
  font-size: 1.8rem;
}
.mega-phone {
  font-size: 4.5rem;
  display: block;
  margin-bottom: 15px;
  filter: drop-shadow(2px 4px 6px rgba(0,0,0,0.1));
}
.bubble-text {
  font-size: 1.8rem;
  text-align: center;
  line-height: 1.2;
}
.bubble-text strong {
  font-weight: 900;
  color: #1e293b;
}

/* 裝飾幾何圖形 */
.decor-shape {
  position: absolute;
  bottom: -40px;
  background-color: #db2777; /* 霓虹粉 */
}
.shape-left {
  width: 130px;
  height: 130px;
  left: 40px;
  border-radius: 50%;
}
.shape-right {
  width: 140px;
  height: 160px;
  right: 50px;
  border-radius: 0 0 70px 70px;
}

/* 下方白色特點區 */
.features-section {
  background-color: #ffffff;
  color: #0f172a;
  margin: 0 -12%; /* 寬度補償 */
  padding: 100px 12%;
}
.section-title {
  font-size: 2.25rem;
  font-weight: 800;
  margin-bottom: 60px;
  text-align: center;
}
.feature-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 40px;
}
.feature-item {
  padding: 40px;
  background: #f8fafc;
  border-radius: 16px;
  transition: 0.3s;
}
.feature-item:hover {
  transform: translateY(-10px);
  box-shadow: 0 10px 30px rgba(0,0,0,0.05);
}
.icon-box {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 1.8rem;
  margin-bottom: 25px;
}
.icon-box.blue { background-color: #dbeafe; }
.icon-box.purple { background-color: #f3e8ff; }
.icon-box.green { background-color: #dcfce7; }

.feature-item h3 {
  font-size: 1.35rem;
  margin-bottom: 15px;
}
.feature-item p {
  color: #64748b;
  line-height: 1.6;
}

/* Footer */
.home-footer {
  text-align: center;
  padding: 60px 0;
  color: #94a3b8;
  font-size: 0.9rem;
  border-top: 1px solid #1e293b;
}

/* 響應式微調 */
@media (max-width: 1024px) {
  .hero-section { flex-direction: column; text-align: center; }
  .hero-graphic { margin-top: 50px; }
  .feature-grid { grid-template-columns: 1fr; }
  .title { font-size: 2.5rem; }
  .graphic-card { width: 100%; max-width: 400px; }
}
</style>