<template>
  <div class="view-container flex-center">
    <div class="create-card">
      <h2 class="form-title">撰寫新發文</h2>
      
      <div class="input-item">
        <label>貼文標題</label>
        <input type="text" class="dark-input" />
      </div>

      <div class="input-item">
        <label>貼文內容</label>
        <textarea class="dark-input text-area"></textarea>
      </div>

      <div class="input-item">
        <label>添加媒體 (圖片/影片)</label>
        <div class="upload-placeholder">📤</div>
      </div>

      <div class="footer-label">企業電腦網路 第四組小組報告</div>

      <div class="action-row">
        <button class="btn-cancel" @click="$router.push('/board')">取消</button>
        <button class="btn-submit" @click="$router.push('/board')">發布</button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.flex-center { display: flex; justify-content: center; align-items: center; background-color: #121417; min-height: 100vh; }
.create-card { background-color: #1e293b; width: 400px; padding: 30px; border-radius: 16px; }
.form-title { font-size: 20px; color: white; margin-bottom: 25px; }

.input-item { margin-bottom: 20px; }
.input-item label { display: block; color: #94a3b8; font-size: 13px; margin-bottom: 8px; }

.dark-input { width: 100%; background: #0f172a; border: 1px solid #334155; border-radius: 8px; padding: 10px; color: white; }
.text-area { height: 120px; }

.upload-placeholder { background: #0f172a; border: 1px dashed #334155; height: 60px; display: flex; justify-content: center; align-items: center; color: #94a3b8; border-radius: 8px; }

.footer-label { font-size: 10px; color: #64748b; margin-bottom: 20px; }

.action-row { display: flex; justify-content: space-between; }
.btn-cancel { background: transparent; border: 1px solid #fff; color: white; padding: 10px 40px; border-radius: 8px; cursor: pointer; }
.btn-submit { background: #2563eb; border: none; color: white; padding: 10px 40px; border-radius: 8px; cursor: pointer; }
</style>