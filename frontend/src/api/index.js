import axios from 'axios';
import router from '@/router';

const api = axios.create({
    baseURL: 'http://localhost:8081/api', 
    timeout: 5000,
    // headers: { 'Content-Type': 'application/json' }
});

// 請求攔截器：自動帶入 Token
api.interceptors.request.use(config => {
    const token = localStorage.getItem('user_token');
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
}, error => Promise.reject(error));

api.interceptors.response.use(
    (response) => response,
    (error) => {
        if (error.response && error.response.status === 401) {
        localStorage.removeItem('token');
        router.push('/login');
        alert('登入已過期，請重新登入');
        }
        return Promise.reject(error);
    }
);

export default api;