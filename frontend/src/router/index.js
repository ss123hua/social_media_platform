// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router';
import HomeView from '@/components/HomeView.vue';
import LoginView from '@/components/LoginView.vue';
import RegisterView from '@/components/RegisterView.vue';
import PostListView from '@/components/PostListView.vue';
import CreatePostView from '@/components/CreatePostView.vue';


const routes = [
    { path: '/', component: HomeView },
    { path: '/login', component: LoginView },
    { path: '/register', component: RegisterView },
    { path: '/board', component: PostListView },
    { 
        path: '/create-post', 
        component: CreatePostView,
        meta: { requiresAuth: true } // 需要登入才能存取
    },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

// // 導航守衛：檢查驗證狀態
// router.beforeEach((to, from, next) => {
//   const isAuthenticated = !!localStorage.getItem('user_token');

//   if (to.meta.requiresAuth && !isAuthenticated) {
//     // 雖然前端可以阻擋，但後端 API 必須也要有 401 驗證，防止 XSS/SQL Injection 後的越權操作
//     next('/login');
//   } else {
//     next();
//   }
// });

export default router;