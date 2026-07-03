<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { articleApi, type Article } from '@/api/article'
import { useAuthStore } from '@/stores/auth'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()
const article = ref<Article | null>(null)
const loading = ref(true)

onMounted(() => {
  authStore.initAuth()
  const id = parseInt(route.params.id as string)
  fetchArticle(id)
})

const fetchArticle = async (id: number) => {
  try {
    loading.value = true
    const response: any = await articleApi.get(id)
    if (response.code === 200) {
      article.value = response.data
    }
  } catch (err) {
    console.error('获取文章失败:', err)
  } finally {
    loading.value = false
  }
}

const formatDate = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  })
}

const handleBack = () => {
  router.back()
}

const handleEdit = () => {
  router.push(`/admin/articles/${article.value?.id}/edit`)
}
</script>

<template>
  <div class="article-detail-page">
    <nav class="navbar">
      <div class="container navbar-container">
        <div class="navbar-brand">
          <a href="/" class="brand-link">云墨</a>
        </div>
        <div class="navbar-links">
          <a href="/" class="nav-link">首页</a>
        </div>
        <div class="navbar-user">
          <template v-if="authStore.isAuthenticated">
            <span class="user-name">{{ authStore.user?.username }}</span>
          </template>
          <template v-else>
            <a href="/login" class="auth-btn">登录</a>
          </template>
        </div>
      </div>
    </nav>

    <div class="container article-content">
      <div v-if="loading" class="loading">
        <div class="loading-spinner"></div>
        <p>加载中...</p>
      </div>

      <article v-else-if="article" class="article">
        <button class="back-btn" @click="handleBack">
          <i class="fas fa-arrow-left"></i> 返回
        </button>

        <header class="article-header">
          <h1 class="article-title">{{ article.title }}</h1>
          <div class="article-meta">
            <span class="article-date">{{ formatDate(article.createTime) }}</span>
            <span class="article-views">
              <i class="fas fa-eye"></i> {{ article.views }}
            </span>
            <span class="article-likes">
              <i class="fas fa-heart"></i> {{ article.likes }}
            </span>
          </div>
        </header>

        <div class="article-body" v-html="article.content"></div>

        <div class="article-actions">
          <button v-if="authStore.isAuthenticated" class="edit-btn" @click="handleEdit">
            <i class="fas fa-edit"></i> 编辑文章
          </button>
        </div>
      </article>

      <div v-else class="not-found">
        <i class="fas fa-file-excel"></i>
        <p>文章不存在</p>
        <a href="/" class="back-link">返回首页</a>
      </div>
    </div>

    <footer class="footer">
      <div class="container">
        <p>© 2026 云墨博客. 保留所有权利.</p>
      </div>
    </footer>
  </div>
</template>

<style scoped>
.navbar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 16px 0;
}

.navbar-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.navbar-brand .brand-link {
  font-size: 24px;
  font-weight: 700;
  color: #fff;
}

.navbar-links {
  display: flex;
  gap: 24px;
}

.nav-link {
  color: rgba(255, 255, 255, 0.9);
  font-size: 16px;
}

.navbar-user {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-name {
  color: #fff;
  font-weight: 500;
}

.auth-btn {
  padding: 8px 16px;
  background: rgba(255, 255, 255, 0.2);
  color: #fff;
  border-radius: 4px;
  font-size: 14px;
}

.article-content {
  padding: 40px 0;
  max-width: 800px;
}

.back-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
  background: #f5f5f5;
  border: none;
  border-radius: 4px;
  color: #666;
  font-size: 14px;
  cursor: pointer;
  margin-bottom: 24px;
}

.back-btn:hover {
  background: #eee;
}

.article-header {
  margin-bottom: 32px;
}

.article-title {
  font-size: 32px;
  font-weight: 700;
  color: #333;
  line-height: 1.4;
  margin-bottom: 16px;
}

.article-meta {
  display: flex;
  gap: 24px;
  font-size: 14px;
  color: #999;
}

.article-body {
  font-size: 16px;
  line-height: 1.8;
  color: #444;
}

.article-body h2 {
  font-size: 24px;
  font-weight: 600;
  margin: 24px 0 16px;
  color: #333;
}

.article-body h3 {
  font-size: 20px;
  font-weight: 600;
  margin: 20px 0 12px;
  color: #333;
}

.article-body p {
  margin-bottom: 16px;
}

.article-body img {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  margin: 16px 0;
}

.article-body code {
  background: #f4f4f4;
  padding: 2px 6px;
  border-radius: 4px;
  font-family: monospace;
  font-size: 14px;
}

.article-body pre {
  background: #2d2d2d;
  color: #ccc;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
  margin: 16px 0;
}

.article-body pre code {
  background: none;
  padding: 0;
  color: inherit;
}

.article-body blockquote {
  border-left: 4px solid #667eea;
  padding-left: 16px;
  margin: 16px 0;
  color: #666;
}

.article-actions {
  margin-top: 40px;
  padding-top: 24px;
  border-top: 1px solid #eee;
}

.edit-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 12px 24px;
  background: #667eea;
  color: #fff;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.edit-btn:hover {
  opacity: 0.9;
}

.not-found {
  text-align: center;
  padding: 80px 20px;
}

.not-found i {
  font-size: 64px;
  color: #ddd;
  margin-bottom: 16px;
}

.not-found p {
  font-size: 18px;
  color: #999;
  margin-bottom: 24px;
}

.back-link {
  color: #667eea;
  font-weight: 500;
}

.footer {
  background: #333;
  color: #fff;
  padding: 32px 0;
  text-align: center;
  margin-top: 40px;
}

.footer p {
  font-size: 14px;
  opacity: 0.8;
}
</style>