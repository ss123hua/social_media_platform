<template>
  <div class="auth-wrapper">
    <div class="bg-decoration"></div>
    
    <div class="login-card">
      <div class="login-header">
        <div class="avatar-icon">👤</div>
        <h2>登入</h2>
      </div>

      <form @submit.prevent="handleLogin" class="login-form">
        <div class="input-group">
          <label>手機號碼</label>
          <div class="input-wrapper">
            <span class="prefix">📱</span>
            <input 
              type="tel" 
              v-model="loginForm.phone" 
              placeholder="" 
              required
            />
          </div>
        </div>

        <div class="input-group">
          <label>密碼</label>
          <div class="input-wrapper">
            <span class="prefix">🔒</span>
            <input 
              type="password" 
              v-model="loginForm.password" 
              placeholder="" 
              required
            />
          </div>
        </div>

        <button type="submit" class="btn-login">確認送出</button>
      </form>

      <div class="login-footer">
        還沒有帳號？ <router-link to="/register">立即註冊</router-link>
        <br>
        <router-link to="/" class="back-home">← 返回首頁</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue';
import { useRouter } from 'vue-router';
import { loginApi } from '@/api/auth';

const router = useRouter();
const loginForm = reactive({
  phone: '',
  password: ''
} );

const handleLogin = async () => {
  try {
    const response = await loginApi(loginForm);
    if (response.data.user) {
      console.log(response.data.user);
      alert('登入成功！');
      localStorage.setItem('user_token', response.data.user.token);
      localStorage.setItem('user_name', response.data.user.userName);
      localStorage.setItem('user_id', response.data.user.userId);
      router.push('/board');
    }
  } catch (error) {
    console.log(error)
    // alert('登入失敗：' + (error.response?.data?.message || '請檢查手機號碼或密碼'));
  }
};
</script>

<style scoped>
.auth-wrapper {
  background-color: #121417; /* 延續首頁深色 */
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
  overflow: hidden;
}

/* 呼應首頁圖片的粉色圓形背景裝飾 */
.bg-decoration {
  position: absolute;
  width: 500px;
  height: 500px;
  background: radial-gradient(circle, rgba(219, 39, 119, 0.15) 0%, rgba(18, 20, 23, 0) 70%);
  top: -100px;
  right: -100px;
  border-radius: 50%;
}

.login-card {
  width: 100%;
  max-width: 400px;
  background: rgba(30, 41, 59, 0.7); /* 半透明深藍 */
  backdrop-filter: blur(10px);
  padding: 40px;
  border-radius: 20px;
  border: 1px solid rgba(255, 255, 255, 0.1);
  box-shadow: 0 25px 50px rgba(0, 0, 0, 0.3);
  z-index: 1;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.avatar-icon {
  font-size: 3rem;
  margin-bottom: 10px;
}

.login-header h2 {
  font-size: 1.8rem;
  margin-bottom: 8px;
  color: #fff;
}

.login-header p {
  color: #94a3b8;
  font-size: 0.9rem;
}

/* 表單樣式 */
.input-group {
  margin-bottom: 20px;
}

.input-group label {
  display: block;
  color: #cbd5e1;
  margin-bottom: 8px;
  font-size: 0.9rem;
}

.input-wrapper {
  display: flex;
  align-items: center;
  background: #0f172a;
  border: 1px solid #334155;
  border-radius: 10px;
  padding: 0 15px;
  transition: border-color 0.3s;
}

.input-wrapper:focus-within {
  border-color: #db2777; /* 霓虹粉焦點色 */
}

.input-wrapper input {
  background: transparent;
  border: none;
  color: #fff;
  padding: 12px;
  width: 100%;
  outline: none;
}

.prefix {
  margin-right: 5px;
}

/* 登入按鈕：延續首頁藍色 */
.btn-login {
  width: 100%;
  padding: 14px;
  background-color: #2563eb;
  color: white;
  border: none;
  border-radius: 10px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  margin-top: 10px;
  transition: transform 0.2s, background 0.3s;
}

.btn-login:hover {
  background-color: #1d4ed8;
  transform: translateY(-2px);
}

.login-footer {
  margin-top: 25px;
  text-align: center;
  font-size: 0.9rem;
  color: #94a3b8;
}

.login-footer a {
  color: #db2777; /* 霓虹粉連結 */
  text-decoration: none;
  font-weight: 600;
}

.back-home {
  display: inline-block;
  margin-top: 15px;
  color: #64748b !important;
  font-weight: 400 !important;
}
</style>