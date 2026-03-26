<template>
    <div class="view-container flex-center">
        <div class="dark-card create-card" v-if="postDetail">
            <h2 class="form-title">編輯貼文</h2>

            <div class="input-item">
                <label>貼文圖片 (點擊圖片可更換新圖)</label>
                <div class="upload-container" @click="$refs.fileInput.click()">
                    <input 
                        type="file" 
                        ref="fileInput" 
                        style="display: none" 
                        @change="onFileSelected" 
                        accept="image/*" 
                    />
                    
                    <img v-if="imagePreview" :src="imagePreview" class="preview-img" alt="貼文圖片" />
                    <div v-else class="upload-placeholder">📤 上傳圖片</div>
                </div>
                <p v-if="newImageFile" class="file-hint">✨ 已選取新圖片：{{ newImageFile.name }}</p>
            </div>

            <div class="input-item">
                <label>標題</label>
                <input 
                type="text" 
                v-model="postDetail.title" 
                class="dark-input" 
                placeholder="" 
                />
            </div>

            <div class="input-item">
                <label>內容</label>
                <textarea 
                v-model="postDetail.content" 
                class="dark-input text-area" 
                placeholder=""
                ></textarea>
            </div>

            <div class="action-row">
                <button class="btn-cancel" @click="router.back()">取消修改</button>
                <button class="btn-submit" @click="handleUpdate" :disabled="isUpdating">
                {{ isUpdating ? '更新中...' : '確認更新' }}
                </button>
            </div>
        </div>
        
        <div v-else class="loading-box flex-center">
            <div class="spinner"></div>
            <p>正在抓取原貼文資料...</p>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getUpdatePostDetailApi, updatePostApi } from '@/api/post'; 

const route = useRoute();
const router = useRouter();
const postId = route.params.id;

const postDetail = ref(null);  
const imagePreview = ref(null); 
const newImageFile = ref(null);
const isUpdating = ref(false); 

const fetchOldPostData = async () => {
    try {
        const res = await getUpdatePostDetailApi(postId);
        const data = res.data;
        postDetail.value = data;
        
        if (data.image) {
            imagePreview.value = `http://localhost:8081${data.image}`;
        }
    } catch (error) {
        console.error("抓取失敗", error);
        alert("貼文不存在或發生錯誤");
        router.back(); // 失敗就退回上一頁
    }
};

const onFileSelected = (event) => {
    const file = event.target.files[0];
    if (file) {
        newImageFile.value = file; // 儲存要上傳的 File
        imagePreview.value = URL.createObjectURL(file); // 產生網址替換掉原本的舊圖預覽
    }
};

const handleUpdate = async () => {
  // 基本檢查
    if (!postDetail.value.title || !postDetail.value.content) {
        alert("標題與內容不能為空！");
        return;
    }

    isUpdating.value = true;
    
    const formData = new FormData();
    formData.append('title', postDetail.value.title);
    formData.append('content', postDetail.value.content);
    if (newImageFile.value) {
        formData.append('image', newImageFile.value);
    }

    try {
        await updatePostApi(postId, formData);
        alert("貼文更新成功！");
        router.push(`/post/${postId}`);
    } catch (error) {
        console.error("更新失敗", error);
        alert("更新失敗：" + (error.response?.data || "伺服器錯誤"));
    } finally {
        isUpdating.value = false; // 解鎖按鈕
    }
};

// 啟動生命週期
onMounted(() => {
    fetchOldPostData();
});
</script>

<style scoped>
/* 樣式基本延用你新增頁的 CSS，再加上一點細節調整 */
.view-container {
    min-height: 100vh;
    background-color: #0d1117; /* 暗色背景 */
    padding: 20px;
}
.dark-card {
    margin: 0 auto;
    background-color: #1a1a2e;
    padding: 30px;
    border-radius: 12px;
    width: 100%;
    max-width: 600px;
    box-shadow: 0 8px 30px rgba(0,0,0,0.5);
}
.form-title {
    color: #fff;
    text-align: center;
    margin-bottom: 30px;
}
.input-item {
    margin-bottom: 20px;
}
.input-item label {
    color: #aab4be;
    display: block;
    margin-bottom: 8px;
    font-size: 0.9rem;
}
.dark-input {
    width: 100%;
    background-color: #0d1117;
    border: 1px solid #333;
    color: #fff;
    padding: 12px;
    border-radius: 8px;
    font-size: 1rem;
}
.dark-input:focus {
    outline: none;
    border-color: #007bff;
}
.text-area {
    height: 200px;
    resize: none;
}
.upload-container {
    border: 2px dashed #333;
    border-radius: 8px;
    padding: 10px;
    cursor: pointer;
    display: flex;
    justify-content: center;
    align-items: center;
    transition: border-color 0.2s;
    overflow: hidden;
}
.upload-container:hover {
    border-color: #007bff;
}
.preview-img {
    width: 100%;
    max-height: 300px;
    object-fit: cover; /* 保持比例填滿 */
    border-radius: 6px;
}
.file-hint {
    font-size: 0.85rem;
    color: #4ade80; /* 綠色提示 */
    margin-top: 5px;
    text-align: right;
}
.btn-submit {
    background-color: #007bff;
    color: #fff;
    border: none;
    padding: 12px 24px;
    border-radius: 8px;
    cursor: pointer;
}
.btn-submit:disabled {
    background-color: #555;
    cursor: not-allowed;
}

/* 簡單的載入中樣式 */
.loading-box {
    color: #fff;
    flex-direction: column;
    gap: 15px;
}
</style>