<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { articleApi } from '@/api/article'
import { categoryApi } from '@/api/category'

const articles = ref<any[]>([])
const categories = ref<any[]>([])
const loading = ref(true)
const searchQuery = ref('')
const selectedCategory = ref<number | null>(null)
const currentPage = ref(1)
const totalPages = ref(1)
const totalCount = ref(0)

onMounted(() => {
  fetchArticles()
  fetchCategories()
})

const fetchArticles = async () => {
  try {
    loading.value = true
    const response: any = await articleApi.list({
      page: currentPage.value - 1,
      size: 10,
      categoryId: selectedCategory.value || undefined,
      keyword: searchQuery.value || undefined
    })
    if (response.code === 200) {
      articles.value = response.data.records || []
      totalPages.value = response.data.pages || 1
      totalCount.value = response.data.total || 0
    }
  } catch (err) {
    console.error('获取文章失败:', err)
  } finally {
    loading.value = false
  }
}

const fetchCategories = async () => {
  try {
    const response: any = await categoryApi.list()
    if (response.code === 200) {
      categories.value = response.data || []
    }
  } catch (err) {
    console.error('获取分类失败:', err)
  }
}

const handleSearch = () => {
  currentPage.value = 1
  fetchArticles()
}

const handleCategoryChange = (categoryId: number | null) => {
  selectedCategory.value = categoryId
  currentPage.value = 1
  fetchArticles()
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchArticles()
}

const handleDelete = async (id: number) => {
  if (confirm('确定要删除这篇文章吗？')) {
    try {
      const response: any = await articleApi.delete(id)
      if (response.code === 200) {
        fetchArticles()
      }
    } catch (err) {
      console.error('删除文章失败:', err)
    }
  }
}

const formatDate = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}

const getCategoryName = (categoryId: number) => {
  const category = categories.value.find(c => c.id === categoryId)
  return category?.name || '-'
}
</script>

<template>
  <div class="article-list">
    <div class="list-header">
      <h2>文章管理</h2>
      <a href="/admin/articles/create" class="create-btn">
        <i class="fas fa-plus"></i> 新建文章
      </a>
    </div>

    <div class="search-bar">
      <input
        type="text"
        v-model="searchQuery"
        placeholder="搜索文章标题..."
        @keyup.enter="handleSearch"
        class="search-input"
      />
      <button class="search-btn" @click="handleSearch">搜索</button>

      <select
        v-model="selectedCategory"
        @change="handleCategoryChange(selectedCategory)"
        class="category-select"
      >
        <option :value="null">全部分类</option>
        <option v-for="category in categories" :key="category.id" :value="category.id">
          {{ category.name }}
        </option>
      </select>
    </div>

    <div class="article-count">共 {{ totalCount }} 篇文章</div>

    <div v-if="loading" class="loading">
      <div class="loading-spinner"></div>
    </div>

    <div v-else-if="articles.length === 0" class="empty-state">
      <i class="fas fa-file-alt"></i>
      <p>暂无文章</p>
      <a href="/admin/articles/create" class="create-btn">新建文章</a>
    </div>

    <table v-else class="data-table">
      <thead>
        <tr>
          <th>标题</th>
          <th>分类</th>
          <th>浏览量</th>
          <th>点赞数</th>
          <th>状态</th>
          <th>创建时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="article in articles" :key="article.id">
          <td>{{ article.title }}</td>
          <td>{{ getCategoryName(article.categoryId) }}</td>
          <td>{{ article.views }}</td>
          <td>{{ article.likes }}</td>
          <td>
            <span :class="['status-tag', article.status === 'published' ? 'published' : 'draft']">
              {{ article.status === 'published' ? '已发布' : '草稿' }}
            </span>
          </td>
          <td>{{ formatDate(article.createTime) }}</td>
          <td>
            <a :href="`/admin/articles/${article.id}/edit`" class="action-btn edit">编辑</a>
            <button class="action-btn delete" @click="handleDelete(article.id)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>

    <div v-if="totalPages > 1" class="pagination">
      <button
        class="page-btn"
        @click="handlePageChange(currentPage - 1)"
        :disabled="currentPage === 1"
      >
        <i class="fas fa-chevron-left"></i>
      </button>
      <button
        v-for="page in totalPages"
        :key="page"
        :class="['page-number', { active: currentPage === page }]"
        @click="handlePageChange(page)"
      >
        {{ page }}
      </button>
      <button
        class="page-btn"
        @click="handlePageChange(currentPage + 1)"
        :disabled="currentPage === totalPages"
      >
        <i class="fas fa-chevron-right"></i>
      </button>
    </div>
  </div>
</template>

<style scoped>
.article-list {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.list-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
}

.list-header h2 {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.create-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 10px 20px;
  background: #667eea;
  color: #fff;
  border-radius: 4px;
  font-size: 14px;
  text-decoration: none;
}

.create-btn:hover {
  opacity: 0.9;
}

.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.search-input {
  flex: 1;
  padding: 10px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.search-btn {
  padding: 10px 20px;
  background: #667eea;
  color: #fff;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.category-select {
  padding: 10px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  min-width: 150px;
}

.article-count {
  font-size: 14px;
  color: #666;
  margin-bottom: 16px;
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

.status-tag {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
}

.status-tag.published {
  background: #dcfce7;
  color: #22c55e;
}

.status-tag.draft {
  background: #fef3c7;
  color: #f59e0b;
}

.action-btn {
  padding: 6px 12px;
  border-radius: 4px;
  font-size: 13px;
  text-decoration: none;
  margin-right: 8px;
}

.action-btn.edit {
  background: #f5f5f5;
  color: #666;
}

.action-btn.edit:hover {
  background: #eee;
}

.action-btn.delete {
  background: #fee2e2;
  color: #dc2626;
  border: none;
}

.action-btn.delete:hover {
  background: #fecaca;
}

.empty-state {
  text-align: center;
  padding: 60px 20px;
}

.empty-state i {
  font-size: 48px;
  color: #ddd;
  margin-bottom: 16px;
}

.empty-state p {
  font-size: 16px;
  color: #999;
  margin-bottom: 24px;
}
</style>