<template>
  <div class="view-container flex-center">
    <div class="create-card">
      <h2 class="form-title">撰寫新發文</h2>
      
      <div class="input-item">
        <label>上傳照片</label>
        <input type="file" ref="fileInput" style="display: none" @change="onFileSelected" accept="image/*" />
        <div class="upload-placeholder" @click="triggerUpload">
          <template v-if="!postData.imagePreview">
            📤
          </template>
          <template v-else>
            <img :src="postData.imagePreview" class="preview-img" />
          </template>
        </div>
      </div>

      <div class="input-item">
        <label>貼文標題</label>
        <input type="text" class="dark-input" v-model="postData.title" />
      </div>

      <div class="input-item">
        <label>貼文內容</label>
        <textarea class="dark-input text-area" v-model="postData.content"></textarea>
      </div>

      <div class="action-row">
        <button class="btn-cancel" @click="goBack()">取消</button>
        <button class="btn-submit" @click="handlePublish">發布</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import axios from 'axios';
import { useNav } from '@/utils/navigation'; 

const { goTo, goBack } = useNav();
const fileInput = ref(null); // 用來抓取隱藏的 input 標籤

const postData = ref({
  title: '',
  content: '',
  imageFile: null,
  imagePreview: null // 用來顯示預覽圖
});

// 觸發隱藏的檔案選取器
const triggerUpload = () => fileInput.value.click();

// 當使用者選好照片後
const onFileSelected = (event) => {
  const file = event.target.files[0];
  if (file) {
    postData.value.imageFile = file;
    // 產生預覽網址
    postData.value.imagePreview = URL.createObjectURL(file);
  }
};

// 送出發文
const handlePublish = async () => {
  if (!postData.value.title || !postData.value.content) {
    alert("請填寫標題與內容");
    return;
  }

  // 🚩 關鍵：圖片上傳必須用 FormData
  const formData = new FormData();
  formData.append('title', postData.value.title);
  formData.append('content', postData.value.content);
  if (postData.value.imageFile) {
    formData.append('image', postData.value.imageFile);
  }

  try {
    const res = await axios.post('http://localhost:8081/api/posts/create', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
        'Authorization': `Bearer ${localStorage.getItem('token')}` // 帶上 JWT
      }
    });
    console.log("發文成功", res.data);
    alert("發布成功！");
    goTo('/board');
  } catch (error) {
    console.error("發文失敗", error);
    alert("發文失敗，請檢查後端連線");
  }
};
</script>

<style scoped>
/* 讓預覽圖填滿容器 */
.preview-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 8px;
}
</style>

<style scoped>
.flex-center { display: flex; justify-content: center; align-items: center; background-color: #121417; min-height: 100vh; }
.create-card { background-color: #1e293b; width: 400px; padding: 30px; border-radius: 16px; }
.form-title { font-size: 20px; color: white; margin-bottom: 25px; }

.input-item { margin-bottom: 20px; }
.input-item label { display: block; color: #94a3b8; font-size: 13px; margin-bottom: 8px; }

.dark-input { width: 100%; background: #0f172a; border: 1px solid #334155; border-radius: 8px; padding: 10px; color: white; }
.text-area { height: 120px; }

.upload-placeholder { background: #0f172a; border: 1px dashed #334155; min-height: 60px; display: flex; justify-content: center; align-items: center; color: #94a3b8; border-radius: 8px; }

.footer-label { font-size: 10px; color: #64748b; margin-bottom: 20px; }

.action-row { display: flex; justify-content: space-between; }
.btn-cancel { background: transparent; border: 1px solid #fff; color: white; padding: 10px 40px; border-radius: 8px; cursor: pointer; }
.btn-submit { background: #2563eb; border: none; color: white; padding: 10px 40px; border-radius: 8px; cursor: pointer; }
</style>