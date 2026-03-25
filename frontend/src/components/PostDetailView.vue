<template>
  <div class="view-container flex-center">
    <div class="detail-card">
      <div class="post-header">
        <div class="avatar-icon blue">»</div>
        <h3>GCP Cloud Run 心得分享</h3>
        <div class="dots-menu">⋮</div>
      </div>
      
      <p class="post-text">GCP Cloud Run 心得分享是注釋節奏的修補，並努力...</p>
      <div class="team-tag">企業電腦網路 第四組小組報告</div>
      <div class="actions">❤️ 💬</div>

      <div class="comment-section">
        <h4 class="comment-title">留言區域</h4>
        <div class="comment-input-box">
          <textarea placeholder="發表留言..."></textarea>
          <div class="team-tag-small">企業電腦網路 第四組小組報告</div>
          <button class="btn-submit-comment">送出留言</button>
        </div>

        <div class="comment-list">
          <div class="comment-row">
            <div class="comment-avatar green">👤</div>
            <div class="comment-content">
              <strong>李小梅</strong>
              <p>喜歡老師～飛同學</p>
            </div>
          </div>
          <div class="comment-row">
            <div class="comment-avatar blue">👤</div>
            <div class="comment-content">
              <strong>yyy</strong>
              <p>愛愛當當好好吃喔</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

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
</style>