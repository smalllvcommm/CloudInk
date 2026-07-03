<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { articleApi } from '@/api/article'
import { categoryApi } from '@/api/category'
import { tagApi } from '@/api/tag'

const totalArticles = ref(0)
const totalCategories = ref(0)
const totalTags = ref(0)
const recentArticles = ref<any[]>([])
const loading = ref(true)

onMounted(() => {
  fetchStats()
  fetchRecentArticles()
})

const fetchStats = async () => {
  try {
    const [articleRes, categoryRes, tagRes] = await Promise.all([
      articleApi.list({ page: 0, size: 1 }),
      categoryApi.list(),
      tagApi.list()
    ])
    if (articleRes.code === 200) {
      totalArticles.value = articleRes.data.total || 0
    }
    if (categoryRes.code === 200) {
      totalCategories.value = (categoryRes.data as any[]).length
    }
    if (tagRes.code === 200) {
      totalTags.value = (tagRes.data as any[]).length
    }
  } catch (err) {
    console.error('获取统计数据失败:', err)
  }
}

const fetchRecentArticles = async () => {
  try {
    const response: any = await articleApi.recent(5)
    if (response.code === 200) {
      recentArticles.value = response.data || []
    }
  } catch (err) {
    console.error('获取最新文章失败:', err)
  } finally {
    loading.value = false
  }
}

const formatDate = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}
</script>

<template>
  <div class="dashboard">
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon articles-icon">
          <i class="fas fa-file-alt"></i>
        </div>
        <div class="stat-info">
          <h3>{{ totalArticles }}</h3>
          <p>文章总数</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon categories-icon">
          <i class="fas fa-folder"></i>
        </div>
        <div class="stat-info">
          <h3>{{ totalCategories }}</h3>
          <p>分类总数</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon tags-icon">
          <i class="fas fa-tags"></i>
        </div>
        <div class="stat-info">
          <h3>{{ totalTags }}</h3>
          <p>标签总数</p>
        </div>
      </div>
    </div>

    <div class="recent-section">
      <div class="section-header">
        <h2>最新文章</h2>
        <a href="/admin/articles" class="view-all">查看全部</a>
      </div>

      <div v-if="loading" class="loading">
        <div class="loading-spinner"></div>
      </div>

      <div v-else-if="recentArticles.length === 0" class="empty-state">
        <p>暂无文章</p>
      </div>

      <table v-else class="data-table">
        <thead>
          <tr>
            <th>标题</th>
            <th>分类</th>
            <th>浏览量</th>
            <th>创建时间</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="article in recentArticles" :key="article.id">
            <td>{{ article.title }}</td>
            <td>{{ article.categoryId || '-' }}</td>
            <td>{{ article.views }}</td>
            <td>{{ formatDate(article.createTime) }}</td>
            <td>
              <a :href="`/admin/articles/${article.id}/edit`" class="action-btn edit">编辑</a>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style scoped>
.dashboard {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 24px;
}

.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
}

.articles-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.categories-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.tags-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-info h3 {
  font-size: 32px;
  font-weight: 700;
  margin: 0;
  color: #333;
}

.stat-info p {
  font-size: 14px;
  color: #666;
  margin: 4px 0 0;
}

.recent-section {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}

.section-header h2 {
  font-size: 18px;
  font-weight: 600;
  margin: 0;
}

.view-all {
  color: #667eea;
  font-size: 14px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px 16px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.data-table th {
  font-weight: 600;
  color: #666;
  font-size: 14px;
}

.data-table td {
  font-size: 14px;
  color: #333;
}

.action-btn {
  padding: 6px 12px;
  border-radius: 4px;
  font-size: 13px;
  text-decoration: none;
}

.action-btn.edit {
  background: #f5f5f5;
  color: #666;
}

.action-btn.edit:hover {
  background: #eee;
}

.empty-state {
  text-align: center;
  padding: 40px;
  color: #999;
}
</style>