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

// 檢查是否為作者，並取得編輯頁面所需的資料
export const getUpdatePostDetailApi = (postId) => {
    return api.get(`/posts/${postId}/edit`);
}

export const updatePostApi = (postId, postData) => {
    return api.put(`/posts/${postId}`, postData);
}

export const deletePostApi = (postId) => {
    return api.delete(`/posts/${postId}`);
}