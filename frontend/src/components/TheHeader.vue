<template>
    <header class="navbar">
        <div class="logo"><router-link to="/" class="nav-item">Social Media Platform</router-link></div>
        <nav class="nav-links">
            <router-link to="/board" class="nav-item">動態牆</router-link>
            <div v-if="username" class="user-info">
              <span>{{ username }}，您好</span>
              <button @click="handleLogout" class="logout-btn">登出</button>
            </div>

            <router-link v-else to="/login" class="nav-item login-link">
              登入
            </router-link>
        </nav>
    </header>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue';
import { useRouter, useRoute } from 'vue-router';

const router = useRouter();
const route = useRoute();
const username = ref('');

const checkLoginStatus = () => {
  username.value = localStorage.getItem('user_name') || '';
};

onMounted(() => {
  checkLoginStatus();
});

watch(() => route.path, () => {
  checkLoginStatus();
});

const handleLogout = () => {
  localStorage.removeItem('user_token');
  localStorage.removeItem('user_name');
  localStorage.removeItem('user_id');
  router.push('/login');
};
</script>

<style scoped>
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 80px;
  background-color: #121417; /* 延續圖片深色風格 */
}

.logo {
  color: white;
  font-weight: bold;
  cursor: pointer;
  font-size: 1.2rem;
}

.nav-links {
  display: flex;
  gap: 30px;
  align-items: center;
}

.nav-item {
  color: #94a3b8;
  text-decoration: none;
  font-size: 0.95rem;
  transition: color 0.3s;
}

.nav-item:hover, .nav-item.active {
  color: white;
}

.login-link {
  border: 1px solid #334155;
  padding: 8px 24px;
  border-radius: 20px;
  transition: all 0.3s;
}

.login-link:hover {
  background-color: #1e293b;
  border-color: #2563eb;
}
</style>