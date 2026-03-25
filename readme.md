# 實作社群媒體平台

### 環境
| 分類 | 技術 | 版本 |
|-|-|-|
|前端|Vue|@vue/cli 5.0.9|
|後端|Spring boot|4.0.4|
||Java|21|
|資料庫|Mysql||

### 功能
1. 註冊功能
使用者可以透過註冊功能註冊帳號,以手機號碼進行註冊與登入。
2. 登入驗證功能
系統需實作身份驗證功能,以確保只有登入的使用者可以發文或留言。
3. 發文功能
    - 新增發文
    - 列出所有發文
    - 編輯或刪除發文
4. 留言功能

### 實作

##### 前端

- 安裝node.js
- 在終端機檢查安裝成功
```bash
node -v
npm -v
```
- 安裝vue
```bash
npm install -g @vue/cli
vue --version
vue create frontend

cd frontend
npm run serve
```

##### 後端
下載IDE (intellij)、Java JDK、mysql

![configuration](./1774421596212.jpg)