import { createRouter, createWebHistory } from 'vue-router';
import HomeView from '@/components/HomeView.vue';
import LoginView from '@/components/LoginView.vue';
import RegisterView from '@/components/RegisterView.vue';
import PostListView from '@/components/PostListView.vue';
import CreatePostView from '@/components/CreatePostView.vue';
import PostDetailView from '@/components/PostDetailView.vue';
import EditPostView from '@/components/EditPostView.vue';

const routes = [
    { path: '/', component: HomeView },
    { path: '/login', component: LoginView },
    { path: '/register', component: RegisterView },
    { path: '/board', component: PostListView },
    { path: '/create-post', component: CreatePostView, meta: { requiresAuth: true } },
    { path: '/post/:id', component: PostDetailView, props: true },
    { path: '/post/edit/:id', component: EditPostView, props: true, meta: { requiresAuth: true } },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

router.beforeEach((to, from, next) => {
    const isAuthenticated = !!localStorage.getItem('user_token');

    if (to.meta.requiresAuth && !isAuthenticated) {
        // 雖然前端可以阻擋，但後端 API 必須也要有 401 驗證，防止 XSS/SQL Injection 後的越權操作
        next('/login');
    } else {
        next();
    }
});

export default router;