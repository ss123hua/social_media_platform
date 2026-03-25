import axios from 'axios';

const api = axios.create({
    baseURL: 'http://localhost:8081/api', 
    timeout: 5000,
    headers: { 'Content-Type': 'application/json' }
});

// 請求攔截器：自動帶入 Token
api.interceptors.request.use(config => {
    const token = localStorage.getItem('user_token');
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
}, error => Promise.reject(error));

export default api;