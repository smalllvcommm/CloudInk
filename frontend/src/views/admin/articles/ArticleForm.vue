<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { articleApi } from '@/api/article'
import { categoryApi } from '@/api/category'
import { tagApi } from '@/api/tag'

const route = useRoute()
const router = useRouter()

const articleId = route.params.id as string

const title = ref('')
const content = ref('')
const summary = ref('')
const categoryId = ref<number | null>(null)
const tagIds = ref<number[]>([])
const status = ref<'published' | 'draft'>('draft')

const categories = ref<any[]>([])
const tags = ref<any[]>([])
const loading = ref(false)

onMounted(() => {
  fetchCategories()
  fetchTags()
  
  if (articleId) {
    fetchArticle()
  }
})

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

const fetchTags = async () => {
  try {
    const response: any = await tagApi.list()
    if (response.code === 200) {
      tags.value = response.data || []
    }
  } catch (err) {
    console.error('获取标签失败:', err)
  }
}

const fetchArticle = async () => {
  try {
    loading.value = true
    const response: any = await articleApi.detail(parseInt(articleId))
    if (response.code === 200) {
      const data = response.data
      title.value = data.title || ''
      content.value = data.content || ''
      summary.value = data.summary || ''
      categoryId.value = data.categoryId || null
      tagIds.value = data.tagIds || []
      status.value = (data.status as 'published' | 'draft') || 'draft'
    }
  } catch (err) {
    console.error('获取文章失败:', err)
  } finally {
    loading.value = false
  }
}

const toggleTag = (tagId: number) => {
  const index = tagIds.value.indexOf(tagId)
  if (index === -1) {
    tagIds.value.push(tagId)
  } else {
    tagIds.value.splice(index, 1)
  }
}

const handleSubmit = async () => {
  if (!title.value.trim()) {
    alert('请输入文章标题')
    return
  }
  
  if (!content.value.trim()) {
    alert('请输入文章内容')
    return
  }

  try {
    loading.value = true
    
    const articleData = {
      title: title.value.trim(),
      content: content.value.trim(),
      summary: summary.value.trim() || undefined,
      categoryId: categoryId.value || undefined,
      tagIds: tagIds.value,
      status: status.value
    }

    let response: any
    if (articleId) {
      response = await articleApi.update(parseInt(articleId), articleData)
    } else {
      response = await articleApi.create(articleData)
    }

    if (response.code === 200) {
      router.push('/admin/articles')
    }
  } catch (err) {
    console.error('保存文章失败:', err)
    alert('保存失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

const handleCancel = () => {
  router.push('/admin/articles')
}
</script>

<template>
  <div class="article-form">
    <div class="form-header">
      <h2>{{ articleId ? '编辑文章' : '新建文章' }}</h2>
      <div class="form-actions">
        <button class="btn btn-secondary" @click="handleCancel">取消</button>
        <button class="btn btn-primary" @click="handleSubmit" :disabled="loading">
          {{ loading ? '保存中...' : '保存' }}
        </button>
      </div>
    </div>

    <div v-if="loading" class="loading">
      <div class="loading-spinner"></div>
    </div>

    <form v-else class="form-content">
      <div class="form-group">
        <label for="title">文章标题</label>
        <input
          type="text"
          id="title"
          v-model="title"
          placeholder="请输入文章标题"
          class="form-input"
        />
      </div>

      <div class="form-group">
        <label for="summary">摘要</label>
        <textarea
          id="summary"
          v-model="summary"
          placeholder="请输入文章摘要（可选）"
          class="form-textarea"
          rows="3"
        ></textarea>
      </div>

      <div class="form-row">
        <div class="form-group">
          <label for="category">分类</label>
          <select id="category" v-model="categoryId" class="form-select">
            <option :value="null">请选择分类</option>
            <option v-for="category in categories" :key="category.id" :value="category.id">
              {{ category.name }}
            </option>
          </select>
        </div>

        <div class="form-group">
          <label for="status">状态</label>
          <select id="status" v-model="status" class="form-select">
            <option value="draft">草稿</option>
            <option value="published">已发布</option>
          </select>
        </div>
      </div>

      <div class="form-group">
        <label>标签</label>
        <div class="tag-selector">
          <button
            v-for="tag in tags"
            :key="tag.id"
            :class="['tag-item', { selected: tagIds.includes(tag.id) }]"
            @click="toggleTag(tag.id)"
          >
            {{ tag.name }}
          </button>
        </div>
      </div>

      <div class="form-group">
        <label for="content">文章内容</label>
        <textarea
          id="content"
          v-model="content"
          placeholder="请输入文章内容（支持 Markdown）"
          class="form-textarea content-textarea"
          rows="20"
        ></textarea>
      </div>
    </form>
  </div>
</template>

<style scoped>
.article-form {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.form-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #eee;
}

.form-header h2 {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.form-actions {
  display: flex;
  gap: 12px;
}

.btn {
  padding: 10px 24px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  border: none;
}

.btn-primary {
  background: #667eea;
  color: #fff;
}

.btn-secondary {
  background: #f5f5f5;
  color: #666;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.form-content {
  max-width: 800px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.form-input,
.form-textarea,
.form-select {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.form-textarea {
  resize: vertical;
}

.content-textarea {
  font-family: 'Consolas', 'Monaco', monospace;
  line-height: 1.6;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.tag-selector {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-item {
  padding: 8px 16px;
  background: #f5f5f5;
  color: #666;
  border-radius: 20px;
  font-size: 14px;
  border: none;
  cursor: pointer;
  transition: all 0.3s ease;
}

.tag-item.selected {
  background: #667eea;
  color: #fff;
}
</style>