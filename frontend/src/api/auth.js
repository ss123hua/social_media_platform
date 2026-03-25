import api from './index';

// 定義並匯入登入 API
export const loginApi = (loginData) => {
  return api.post('/auth/login', loginData);
};

// 你之後也可以在這裡加註冊 API
export const registerApi = (userData) => {
  return api.post('/auth/register', userData);
};