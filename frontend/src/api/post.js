import api from './index';

export const createPostApi = (postData) => {
    return api.post('/posts/create', postData);
};

export const getPostListApi = () => {
    return api.get('/posts');
}

export const getPostDetailApi = (postId) => {
    return api.get(`/posts/${postId}`);
}
