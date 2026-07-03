<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { tagApi } from '@/api/tag'

const tags = ref<any[]>([])
const loading = ref(true)
const showModal = ref(false)
const isEditing = ref(false)
const tagName = ref('')
const editingId = ref<number | null>(null)

onMounted(() => {
  fetchTags()
})

const fetchTags = async () => {
  try {
    loading.value = true
    const response: any = await tagApi.list()
    if (response.code === 200) {
      tags.value = response.data || []
    }
  } catch (err) {
    console.error('获取标签失败:', err)
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEditing.value = false
  editingId.value = null
  tagName.value = ''
  showModal.value = true
}

const handleEdit = (tag: any) => {
  isEditing.value = true
  editingId.value = tag.id
  tagName.value = tag.name
  showModal.value = true
}

const handleSave = async () => {
  if (!tagName.value.trim()) {
    alert('请输入标签名称')
    return
  }

  try {
    let response: any
    if (isEditing.value && editingId.value) {
      response = await tagApi.update(editingId.value, { name: tagName.value.trim() })
    } else {
      response = await tagApi.create({ name: tagName.value.trim() })
    }

    if (response.code === 200) {
      showModal.value = false
      fetchTags()
    }
  } catch (err) {
    console.error('保存标签失败:', err)
    alert('保存失败，请稍后重试')
  }
}

const handleDelete = async (id: number) => {
  if (confirm('确定要删除这个标签吗？')) {
    try {
      const response: any = await tagApi.delete(id)
      if (response.code === 200) {
        fetchTags()
      }
    } catch (err) {
      console.error('删除标签失败:', err)
    }
  }
}

const handleCancel = () => {
  showModal.value = false
}

const formatDate = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}
</script>

<template>
  <div class="tag-list">
    <div class="list-header">
      <h2>标签管理</h2>
      <button class="create-btn" @click="handleAdd">
        <i class="fas fa-plus"></i> 添加标签
      </button>
    </div>

    <div v-if="loading" class="loading">
      <div class="loading-spinner"></div>
    </div>

    <div v-else-if="tags.length === 0" class="empty-state">
      <i class="fas fa-tags"></i>
      <p>暂无标签</p>
      <button class="create-btn" @click="handleAdd">添加标签</button>
    </div>

    <table v-else class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>标签名称</th>
          <th>创建时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="tag in tags" :key="tag.id">
          <td>{{ tag.id }}</td>
          <td>{{ tag.name }}</td>
          <td>{{ formatDate(tag.createTime) }}</td>
          <td>
            <button class="action-btn edit" @click="handleEdit(tag)">编辑</button>
            <button class="action-btn delete" @click="handleDelete(tag.id)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>

    <div v-if="showModal" class="modal-overlay" @click.self="handleCancel">
      <div class="modal-content">
        <div class="modal-header">
          <h3>{{ isEditing ? '编辑标签' : '添加标签' }}</h3>
          <button class="close-btn" @click="handleCancel">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label for="tag-name">标签名称</label>
            <input
              type="text"
              id="tag-name"
              v-model="tagName"
              placeholder="请输入标签名称"
              class="form-input"
            />
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-secondary" @click="handleCancel">取消</button>
          <button class="btn btn-primary" @click="handleSave">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.tag-list {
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
  border: none;
  cursor: pointer;
}

.create-btn:hover {
  opacity: 0.9;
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
  border: none;
  cursor: pointer;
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

.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
}

.modal-content {
  background: #fff;
  border-radius: 8px;
  width: 400px;
  max-width: 90%;
}

.modal-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px 24px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  font-size: 18px;
  font-weight: 600;
  margin: 0;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  color: #999;
  cursor: pointer;
}

.modal-body {
  padding: 24px;
}

.form-group {
  margin-bottom: 16px;
}

.form-group label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.form-input {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 16px 24px;
  border-top: 1px solid #eee;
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
</style>