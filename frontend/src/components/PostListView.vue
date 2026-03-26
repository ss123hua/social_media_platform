<template>
  <div class="view-container">
    <div class="content-limit">
      <h1 class="page-title">全台社群即時動態</h1>
      
      <router-link to="/create-post" class="add-post-btn">
        新增發文
      </router-link>

      <div class="post-grid">
        <div v-for="post in posts" :key="post.postId" class="post-card" @click="$router.push(`/post/${post.postId}`)">
          <div class="card-header">
            <div class="user-meta">
              <div class="avatar-icon blue">»</div>
              <div class="dots-menu">⋮</div>
            </div>
            <img :src="'http://localhost:8081' + post.image || 'default-image.png'" alt="post image" class="post-img">
          </div>

          <div class="card-body">
            <h3>{{ post.title }}</h3>
            <p>{{ post.content }}</p>
          </div>

          <div class="card-footer">
            <div class="interaction-icons">
              <span>♡ {{ post.likeCount }}</span> 
              <span>💬</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { getPostListApi } from '@/api/post';

const posts = ref([]);

const fetchPosts = async () => {
  try {
    const response = await getPostListApi();
    posts.value = response.data;
  } catch (error) {
    console.error('撈取貼文失敗:', error);
  }
};

// 組件掛載後執行
onMounted(() => {
  fetchPosts();
});
</script>

<style scoped>
.view-container { background-color: #121417; min-height: 100vh; padding: 40px 20px; }
.content-limit { max-width: 600px; margin: 0 auto; }
.page-title { text-align: center; color: white; font-size: 24px; margin-bottom: 30px; }

.add-post-btn {
  display: block; background-color: #2563eb; color: white; text-align: center;
  padding: 12px; border-radius: 8px; text-decoration: none; margin-bottom: 30px; font-weight: bold;
}

.post-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; }
.post-card { background-color: #1e293b; border-radius: 12px; padding: 15px; cursor: pointer; }
.post-card {
  border: 1px solid #ddd;
  border-radius: 8px;
  margin-bottom: 20px;
  cursor: pointer;
  overflow: hidden;
  transition: transform 0.2s;
}
.post-card:hover {
  transform: translateY(-5px);
}
.post-img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}
.user-meta { display: flex; justify-content: space-between; align-items: center; }
.avatar-icon { background: #3b82f6; width: 30px; height: 30px; border-radius: 50%; text-align: center; line-height: 30px; }
.dots-menu { color: #94a3b8; }

.card-body h3 { font-size: 16px; margin: 15px 0 10px; color: white; }
.card-body p { font-size: 13px; color: #94a3b8; line-height: 1.4; }

.card-footer { display: flex; justify-content: space-between; align-items: center; margin-top: 20px; border-top: 1px solid #334155; padding-top: 10px; }
.team-label { font-size: 10px; color: #64748b; }
.interaction-icons { color: #94a3b8; font-size: 14px; display: flex; gap: 10px; }
</style>