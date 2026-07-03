<script setup lang="ts">import { ref, onMounted, computed } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '@/stores/auth';
import { articleApi, type Article } from '@/api/article';
import { categoryApi, type Category } from '@/api/category';
import { tagApi, type Tag } from '@/api/tag';
const router = useRouter();
const authStore = useAuthStore();
const articles = ref<Article[]>([]);
const categories = ref<Category[]>([]);
const tags = ref<Tag[]>([]);
const loading = ref(true);
const searchQuery = ref('');
const selectedCategory = ref<number | null>(null);
const currentPage = ref(1);
const totalPages = ref(1);
const totalCount = ref(0);
onMounted(() => {
 authStore.initAuth();
 fetchArticles();
 fetchCategories();
 fetchTags();
});
const fetchArticles = async () => {
 try {
 loading.value = true;
 const response: any = await articleApi.list({
 page: currentPage.value - 1,
 size: 10,
 categoryId: selectedCategory.value || undefined,
 keyword: searchQuery.value || undefined
 });
 if (response.code === 200) {
 articles.value = response.data.records || [];
 totalPages.value = response.data.pages || 1;
 totalCount.value = response.data.total || 0;
 }
 }
 catch (err) {
 console.error('获取文章失败:', err);
 }
 finally {
 loading.value = false;
 }
};
const fetchCategories = async () => {
 try {
 const response: any = await categoryApi.list();
 if (response.code === 200) {
 categories.value = response.data || [];
 }
 }
 catch (err) {
 console.error('获取分类失败:', err);
 }
};
const fetchTags = async () => {
 try {
 const response: any = await tagApi.hot(10);
 if (response.code === 200) {
 tags.value = response.data || [];
 }
 }
 catch (err) {
 console.error('获取标签失败:', err);
 }
};
const handleSearch = () => {
 currentPage.value = 1;
 fetchArticles();
};
const handleCategoryChange = (categoryId: number | null) => {
 selectedCategory.value = categoryId;
 currentPage.value = 1;
 fetchArticles();
};
const handlePageChange = (page: number) => {
 currentPage.value = page;
 fetchArticles();
};
const handleLogout = () => {
 authStore.logout();
};
const formatDate = (dateStr: string) => {
 const date = new Date(dateStr);
 return date.toLocaleDateString('zh-CN', {
 year: 'numeric',
 month: 'long',
 day: 'numeric'
 });
};
const handleArticleClick = (id: number) => {
 router.push(`/article/${id}`);
};
const displayedArticles = computed(() => articles.value);
</script>

<template>
  <div class="home-page">
    <nav class="navbar">
      <div class="container navbar-container">
        <div class="navbar-brand">
          <a href="/" class="brand-link">云墨</a>
        </div>
        <div class="navbar-links">
          <a href="/" class="nav-link">首页</a>
          <a href="/admin" class="nav-link">管理后台</a>
        </div>
        <div class="navbar-user">
          <template v-if="authStore.isAuthenticated">
            <span class="user-name">{{ authStore.user?.username }}</span>
            <button class="logout-btn" @click="handleLogout">退出</button>
          </template>
          <template v-else>
            <a href="/login" class="auth-btn">登录</a>
            <a href="/register" class="auth-btn">注册</a>
          </template>
        </div>
      </div>
    </nav>

    <div class="hero-section">
      <div class="container hero-content">
        <h1>云墨</h1>
        <p>记录思想，分享感悟</p>
      </div>
    </div>

    <div class="main-content container">
      <div class="content-wrapper">
        <div class="article-list">
          <div class="search-bar">
            <input
              type="text"
              v-model="searchQuery"
              placeholder="搜索文章..."
              @keyup.enter="handleSearch"
              class="search-input"
            />
            <button class="search-btn" @click="handleSearch">搜索</button>
          </div>

          <div class="category-filter">
            <button
              :class="['category-btn', { active: !selectedCategory }]"
              @click="handleCategoryChange(null)"
            >
              全部
            </button>
            <button
              v-for="category in categories"
              :key="category.id"
              :class="['category-btn', { active: selectedCategory === category.id }]"
              @click="handleCategoryChange(category.id)"
            >
              {{ category.name }}
            </button>
          </div>

          <div class="article-count">共 {{ totalCount }} 篇文章</div>

          <div v-if="loading" class="loading">
            <div class="loading-spinner"></div>
            <p>加载中...</p>
          </div>

          <div v-else-if="displayedArticles.length === 0" class="empty-state">
            <i class="fas fa-book-open"></i>
            <p>暂无文章</p>
          </div>

          <div v-else class="articles">
            <article
              v-for="article in displayedArticles"
              :key="article.id"
              class="article-card"
              @click="handleArticleClick(article.id)"
            >
              <h2 class="article-title">{{ article.title }}</h2>
              <p class="article-summary">{{ article.summary }}</p>
              <div class="article-meta">
                <span class="article-date">{{ formatDate(article.createTime) }}</span>
                <span class="article-views">
                  <i class="fas fa-eye"></i> {{ article.views }}
                </span>
                <span class="article-likes">
                  <i class="fas fa-heart"></i> {{ article.likes }}
                </span>
              </div>
            </article>
          </div>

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

        <aside class="sidebar">
          <div class="widget">
            <h3 class="widget-title">热门标签</h3>
            <div class="tag-cloud">
              <a
                v-for="tag in tags"
                :key="tag.id"
                href="#"
                class="tag-item"
                :style="{ backgroundColor: tag.color + '20', color: tag.color }"
              >
                {{ tag.name }}
              </a>
            </div>
          </div>

          <div class="widget">
            <h3 class="widget-title">文章分类</h3>
            <ul class="category-list">
              <li v-for="category in categories" :key="category.id">
                <a href="#" @click.prevent="handleCategoryChange(category.id)">
                  {{ category.name }}
                </a>
              </li>
            </ul>
          </div>
        </aside>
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
  position: sticky;
  top: 0;
  z-index: 100;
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
  transition: color 0.3s ease;
}

.nav-link:hover {
  color: #fff;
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

.logout-btn, .auth-btn {
  padding: 8px 16px;
  border-radius: 4px;
  font-size: 14px;
  transition: all 0.3s ease;
}

.logout-btn {
  background: rgba(255, 255, 255, 0.2);
  color: #fff;
}

.logout-btn:hover {
  background: rgba(255, 255, 255, 0.3);
}

.auth-btn {
  background: rgba(255, 255, 255, 0.2);
  color: #fff;
}

.auth-btn:hover {
  background: rgba(255, 255, 255, 0.3);
}

.hero-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 80px 0;
  text-align: center;
  color: #fff;
}

.hero-content h1 {
  font-size: 48px;
  font-weight: 700;
  margin-bottom: 16px;
}

.hero-content p {
  font-size: 18px;
  opacity: 0.9;
}

.main-content {
  padding: 40px 0;
}

.content-wrapper {
  display: grid;
  grid-template-columns: 1fr 300px;
  gap: 40px;
}

.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 24px;
}

.search-input {
  flex: 1;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.search-btn {
  padding: 12px 24px;
  background: #667eea;
  color: #fff;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.category-filter {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 24px;
}

.category-btn {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 20px;
  background: #fff;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.category-btn:hover {
  border-color: #667eea;
  color: #667eea;
}

.category-btn.active {
  background: #667eea;
  color: #fff;
  border-color: #667eea;
}

.article-count {
  font-size: 14px;
  color: #666;
  margin-bottom: 24px;
}

.articles {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.article-card {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: all 0.3s ease;
}

.article-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
}

.article-title {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 12px;
  color: #333;
}

.article-summary {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 16px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-meta {
  display: flex;
  gap: 24px;
  font-size: 13px;
  color: #999;
}

.sidebar {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.widget {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.widget-title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #333;
}

.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-item {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 13px;
}

.category-list {
  list-style: none;
}

.category-list li {
  margin-bottom: 8px;
}

.category-list a {
  color: #666;
  font-size: 14px;
  transition: color 0.3s ease;
}

.category-list a:hover {
  color: #667eea;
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