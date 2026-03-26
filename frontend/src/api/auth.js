import api from './index';

export const loginApi = (loginData) => {
  return api.post('/auth/login', loginData);
};

export const registerApi = (userData) => {
  return api.post('/auth/register', userData);
};