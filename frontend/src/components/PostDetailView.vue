<template>
  <div class="view-container flex-center" v-if="post">
    <div class="detail-card">
      <div class="post-header">
        <h3>{{ post.title }}</h3>
        <div class="dots-menu">⋮</div>
      </div>

      <div v-if="post.image" class="post-image-container">
        <img :src="'http://localhost:8081' + post.image" class="post-image" alt="貼文圖片" />
      </div>

      <p class="post-text">{{ post.content }}</p>
      
      <div class="actions">
        <span>❤️ {{ post.likeCount }}</span>
      </div>

      <div class="comment-section">
        <h4 class="comment-title">留言區域</h4>

        <div class="comment-list">
          <div class="comment-row">
            <div class="comment-avatar green">👤</div>
            <div class="comment-content">
              <strong>李小梅</strong>
              <p>喜歡這篇分享！</p>
            </div>
          </div>
        </div>

        <div class="comment-input-box">
          <textarea placeholder="發表留言..."></textarea>
          <button class="btn-submit-comment">送出留言</button>
        </div>
      </div>
    </div>
  </div>
  
  <div v-else-if="loading" class="view-container flex-center">
    <p>載入中...</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import { getPostDetailApi } from '@/api/post';

const route = useRoute();
const post = ref(null);
const loading = ref(true);

const fetchPostDetail = async () => {
  try {
    const postId = route.params.id;
    // 🚩 確保 api/post.js 裡有這個 getPostDetailApi
    const res = await getPostDetailApi(postId);
    post.value = res.data;
  } catch (error) {
    console.error("抓取失敗", error);
    // alert("貼文不存在");
  } finally {
    loading.value = false;
  }
};

onMounted(() => {
  fetchPostDetail();
});
</script>

<style scoped>
.flex-center { display: flex; justify-content: center; align-items: center; background-color: #121417; min-height: 100vh; padding: 20px; }
.detail-card { background-color: #1e293b; width: 450px; padding: 25px; border-radius: 16px; color: white; }

.post-header { display: flex; align-items: center; gap: 15px; margin-bottom: 15px; }
.post-header h3 { flex: 1; font-size: 18px; }

.post-text { color: #cbd5e1; font-size: 14px; line-height: 1.6; margin-bottom: 15px; }
.team-tag { font-size: 10px; color: #64748b; border-bottom: 1px solid #334155; padding-bottom: 15px; }
.actions { padding: 10px 0; display: flex; gap: 15px; }

.comment-title { margin: 20px 0 10px; font-size: 16px; }
.comment-input-box { background: #0f172a; border-radius: 12px; padding: 15px; border: 1px solid #334155; }
.comment-input-box textarea { width: 100%; background: transparent; border: none; color: white; outline: none; resize: none; }
.team-tag-small { font-size: 10px; color: #475569; margin: 10px 0; }
.btn-submit-comment { width: 100%; background: #2563eb; color: white; border: none; padding: 10px; border-radius: 8px; font-weight: bold; }

.comment-list { margin-top: 25px; }
.comment-row { display: flex; gap: 15px; margin-bottom: 20px; }
.comment-avatar { width: 35px; height: 35px; border-radius: 50%; display: flex; justify-content: center; align-items: center; }
.green { background: #10b981; }
.comment-content strong { display: block; font-size: 13px; }
.comment-content p { font-size: 13px; color: #94a3b8; }
.post-image-container {
  width: 100%;
  margin: 15px 0;
  border-radius: 8px;
  overflow: hidden;
}
.post-image {
  width: 100%;
  display: block;
  object-fit: cover;
}
.post-text {
  white-space: pre-wrap; /* 讓內容支援換行 */
  margin-bottom: 20px;
}
</style>