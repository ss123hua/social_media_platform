<template>
  <div class="auth-wrapper">
    <div class="bg-decoration-blob"></div>
    
    <div class="register-card">
      <div class="register-header">
        <div class="icon-badge">✨</div>
        <h2>註冊新帳號</h2>
        <p>加入 SocialNexus，開始你的跨界交流</p>
      </div>

      <form @submit.prevent="handleRegister" class="register-form">
        <div class="input-group">
          <label>手機號碼</label>
          <div class="input-wrapper">
            <span class="icon">📱</span>
            <input 
              type="tel" 
              v-model="formData.phone" 
              placeholder="請輸入手機號碼" 
              pattern="09[0-9]{8}"
              required
            />
          </div>
        </div>

        <div class="input-group">
          <label>顯示名稱</label>
          <div class="input-wrapper">
            <span class="icon">👤</span>
            <input 
              type="text" 
              v-model="formData.username" 
              placeholder="請輸入姓名" 
              required
            />
          </div>
        </div>
        
        <div class="input-group">
          <label>信箱</label>
          <div class="input-wrapper">
            <span class="icon">✉️</span>
            <input 
              type="email" 
              v-model="formData.email" 
              placeholder="請輸入信箱" 
              required
            />
          </div>
        </div>

        <div class="input-group">
          <label>設定密碼</label>
          <div class="input-wrapper">
            <span class="icon">🔒</span>
            <input 
              type="password" 
              v-model="formData.password" 
              placeholder="請輸入密碼" 
              required
            />
          </div>
        </div>

        <div class="input-group">
          <label>確認密碼</label>
          <div class="input-wrapper">
            <span class="icon">✔️</span>
            <input 
              type="password" 
              v-model="formData.confirmPassword" 
              placeholder="再次輸入密碼" 
              required
            />
          </div>
        </div>

        <button type="submit" class="btn-register" :disabled="isLoading">
          {{ isLoading ? '註冊中...' : '立即註冊' }}
        </button>
      </form>

      <div class="register-footer">
        已經有帳號了？ <router-link to="/login">登入</router-link>
        <div class="back-link">
          <router-link to="/">← 返回首頁</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { registerApi } from '@/api/auth';
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';

const router = useRouter();
const isLoading = ref(false);
const errorMessage = ref('');

const formData = reactive({
  phone: '',
  username: '',
  email: '',
  password: '',
  confirmPassword: ''
});

const handleRegister = async () => {
  // 1. 前端基本校驗
  if (formData.password !== formData.confirmPassword) {
    errorMessage.value = "兩次輸入的密碼不一致！";
    return; 
  }
  try {
    const response = await registerApi(formData);
    if (response.data.token) {
      alert("註冊成功！");
      router.push('/login');
    }
  } catch (error) {
    errorMessage.value = error.response?.data || "註冊失敗";
    alert('註冊失敗 ' + (error.response?.data?.message || ''));
  }
};
</script>

<style scoped>
.auth-wrapper {
  background-color: #121417;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  position: relative;
  overflow: hidden;
}

/* 霓虹裝飾球 */
.bg-decoration-blob {
  position: absolute;
  width: 600px;
  height: 600px;
  background: radial-gradient(circle, rgba(37, 99, 235, 0.1) 0%, rgba(18, 20, 23, 0) 70%);
  bottom: -200px;
  left: -200px;
  border-radius: 50%;
}

.register-card {
  width: 100%;
  max-width: 450px;
  background: rgba(30, 41, 59, 0.6);
  backdrop-filter: blur(12px);
  padding: 40px;
  border-radius: 24px;
  border: 1px solid rgba(255, 255, 255, 0.08);
  box-shadow: 0 30px 60px rgba(0, 0, 0, 0.4);
  z-index: 1;
}

.register-header {
  text-align: center;
  margin-bottom: 35px;
}

.icon-badge {
  font-size: 2.5rem;
  margin-bottom: 15px;
}

.register-header h2 {
  font-size: 1.75rem;
  font-weight: 700;
  margin-bottom: 10px;
  color: #fff;
}

.register-header p {
  color: #94a3b8;
  font-size: 0.95rem;
}

/* 表單佈局 */
.input-group {
  margin-bottom: 22px;
}

.input-group label {
  display: block;
  color: #cbd5e1;
  margin-bottom: 8px;
  font-size: 0.85rem;
  font-weight: 500;
}

.input-wrapper {
  display: flex;
  align-items: center;
  background: #0f172a;
  border: 1px solid #334155;
  border-radius: 12px;
  padding: 0 16px;
  transition: all 0.3s;
}

.input-wrapper:focus-within {
  border-color: #db2777; /* 霓虹粉焦點 */
  box-shadow: 0 0 0 3px rgba(219, 39, 119, 0.15);
}

.input-wrapper input {
  background: transparent;
  border: none;
  color: #fff;
  padding: 14px 10px;
  width: 100%;
  outline: none;
  font-size: 1rem;
}

.icon {
  font-size: 1.1rem;
  opacity: 0.7;
}

/* 註冊按鈕 */
.btn-register {
  width: 100%;
  padding: 16px;
  background: linear-gradient(135deg, #2563eb 0%, #1d4ed8 100%);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 1.1rem;
  font-weight: 700;
  cursor: pointer;
  margin-top: 15px;
  transition: all 0.3s;
}

.btn-register:hover:not(:disabled) {
  transform: translateY(-2px);
  filter: brightness(1.1);
  box-shadow: 0 8px 20px rgba(37, 99, 235, 0.4);
}

.btn-register:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.register-footer {
  margin-top: 30px;
  text-align: center;
  font-size: 0.95rem;
  color: #94a3b8;
}

.register-footer a {
  color: #db2777;
  text-decoration: none;
  font-weight: 600;
}

.back-link {
  margin-top: 20px;
}

.back-link a {
  color: #64748b !important;
  font-weight: 400 !important;
  font-size: 0.85rem;
}
</style>