import api from './index';

export const createCommentApi = (postId, commentData) => {
    return api.post(`/posts/${postId}/comments`, commentData);
};

export const getCommentListApi = (postId) => {
    return api.get(`/posts/${postId}/comments`);
}