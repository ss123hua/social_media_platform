import api from './index';

export const createPostApi = (postData) => {
    return api.post('/post/create', postData);
};
