<template>
  <div class="view-container flex-center" v-if="post">
    <div class="detail-card">
      <div class="post-header">
        <h3>{{ post.title }}</h3>
        <div v-if="isAuthor" class="menu-container">
          <div class="dots-menu" @click="showMenu = !showMenu">⋮</div>
          <ul v-if="showMenu" class="menu-list">
            <li @click="goToEdit">編輯貼文</li>
            <li @click="handleDelete" class="delete-item">刪除貼文</li>
          </ul>
        </div>
      </div>

      <div v-if="post.image" class="post-image-container">
        <img :src="'http://localhost:8081' + post.image" class="post-image" alt="貼文圖片" />
      </div>

      <p class="post-text">{{ post.content }}</p>
      
      <div class="actions">
        <span>❤️ {{ post.likeCount }}</span>
      </div>

      <div class="comment-section">
        <h4 class="comment-title">留言區</h4>

        <div class="comment-list">
          <div v-for="comment in comments" :key="comment.comment_id"  class="comment-row">
            <div class="comment-avatar green">👤</div>
            <div class="comment-content">
              <strong>{{ comment.userName }}</strong>
              <p>{{ comment.content }}</p>
            </div>
          </div>
        </div>

        <div class="comment-input-box">
          <textarea placeholder="發表留言..." v-model="new_comment"></textarea>
          <button class="btn-submit-comment" @click="handleCommentSubmit">送出留言</button>
        </div>
      </div>
    </div>
  </div>
  
  <div v-else-if="loading" class="view-container flex-center">
    <p>載入中...</p>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getPostDetailApi, deletePostApi } from '@/api/post';
import { createCommentApi, getCommentListApi } from '@/api/comment';

const route = useRoute();
const router = useRouter();
const post = ref(null);
const comments = ref([]);
const new_comment = ref('');
const loading = ref(true);
const currentUser = ref(parseInt(localStorage.getItem('user_id')));
const showMenu = ref(false);

const isAuthor = computed(() => {
  return post.value && post.value.user.userId === currentUser.value;
});

const goToEdit = () => {
  showMenu.value = false;
  router.push(`/post/edit/${post.value.postId}`); 
};

// 刪除邏輯
const handleDelete = async () => {
  if (!confirm("確定要刪除這篇貼文嗎？")) return;
  try {
    await deletePostApi(post.value.postId);
    alert("刪除成功");
    router.push('/board'); 
  } catch (err) {
    alert("刪除失敗：" + (err.response?.data || "權限不足"));
  }
};

const handleCommentSubmit = async () => {
  try {
    const res = await createCommentApi(post.value.postId, { content: new_comment.value });
    if (res.status === 200) {
      alert("留言成功！");
      fetchComments();
      new_comment.value = ''; 
    } else {
      alert("留言失敗，請稍後再試");
    }
  } catch (err) {
    alert("留言失敗：" + (err.response?.data || "請稍後再試"));
  }
};

const fetchComments = async () => {
  try {
    const res = await getCommentListApi(post.value.postId);
    console.log(res)
    comments.value = res.data;
  } catch (err) {
    console.error("抓取留言失敗", err);
  }
};

const fetchPostDetail = async () => {
  try {
    const postId = route.params.id;
    const res = await getPostDetailApi(postId);
    post.value = res.data;
    fetchComments();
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

.header-wrapper {
  position: relative;
  width: 100%;
}

.dots-menu {
  cursor: pointer;
  font-size: 1.5rem;
  color: #aab4be;
  transition: color 0.2s;
}
.dots-menu:hover {
  color: #fff;
}

/* 🚩 彈出選單容器 */
.dropdown-menu {
  position: absolute;
  top: 30px;
  right: 0;
  background-color: #1a1a2e; /* 與卡片同色或稍淺 */
  border: 1px solid #333;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.5);
  z-index: 100;
  width: 120px;
  overflow: hidden;
}

.menu-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.menu-item {
  padding: 12px 15px;
  cursor: pointer;
  color: #fff;
  transition: background 0.2s;
  text-align: left;
  display: flex;
  align-items: center;
  gap: 8px;
}
.menu-item:hover {
  background-color: #2a2a4e;
}

/* 🚩 刪除項目的特殊顏色 */
.menu-item.delete {
  color: #ff4d4f;
}
.menu-item.delete:hover {
  background-color: rgba(255, 77, 79, 0.1);
}

/* 🚩 對話框疊加層 (Modals) */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.7);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 200;
}
</style>