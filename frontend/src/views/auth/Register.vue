<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { type RegisterRequest } from '@/api/auth'

const router = useRouter()
const authStore = useAuthStore()

const username = ref('')
const password = ref('')
const confirmPassword = ref('')
const email = ref('')
const showPassword = ref(false)
const isSubmitting = ref(false)
const error = ref<string | null>(null)
const success = ref(false)

watch(() => authStore.error, (newError) => {
  error.value = newError
})

const handleSubmit = async () => {
  if (!username.value || !password.value || !confirmPassword.value) {
    error.value = '请填写完整信息'
    return
  }

  if (password.value !== confirmPassword.value) {
    error.value = '两次密码不一致'
    return
  }

  isSubmitting.value = true
  error.value = null
  authStore.clearError()

  try {
    const data: RegisterRequest = {
      username: username.value,
      password: password.value,
      email: email.value || undefined
    }
    await authStore.register(data)
    success.value = true
    setTimeout(() => {
      router.push('/login')
    }, 2000)
  } catch {
    error.value = '注册失败，请稍后重试'
  } finally {
    isSubmitting.value = false
  }
}
</script>

<template>
  <div class="register-page">
    <div class="register-container">
      <div class="register-card">
        <div class="register-header">
          <h2>云墨博客</h2>
          <p>创建您的账户，开始记录思想</p>
        </div>

        <div v-if="success" class="success-message">
          <i class="fas fa-check-circle"></i>
          <p>注册成功！即将跳转到登录页面...</p>
        </div>

        <form v-else class="register-form" @submit.prevent="handleSubmit">
          <div v-if="error" class="register-error">
            {{ error }}
          </div>

          <div class="form-group">
            <div class="input-wrapper">
              <i class="fas fa-user input-icon"></i>
              <input
                type="text"
                v-model="username"
                placeholder="请输入用户名"
                :disabled="isSubmitting"
                class="form-input with-icon"
              />
            </div>
          </div>

          <div class="form-group">
            <div class="input-wrapper">
              <i class="fas fa-envelope input-icon"></i>
              <input
                type="email"
                v-model="email"
                placeholder="请输入邮箱（可选）"
                :disabled="isSubmitting"
                class="form-input with-icon"
              />
            </div>
          </div>

          <div class="form-group">
            <div class="input-wrapper">
              <i class="fas fa-lock input-icon"></i>
              <input
                :type="showPassword ? 'text' : 'password'"
                v-model="password"
                placeholder="请输入密码"
                :disabled="isSubmitting"
                class="form-input with-icon"
              />
              <button
                type="button"
                class="toggle-password"
                @click="showPassword = !showPassword"
                :disabled="isSubmitting"
              >
                <i :class="showPassword ? 'fas fa-eye-slash' : 'fas fa-eye'"></i>
              </button>
            </div>
          </div>

          <div class="form-group">
            <div class="input-wrapper">
              <i class="fas fa-lock input-icon"></i>
              <input
                :type="showPassword ? 'text' : 'password'"
                v-model="confirmPassword"
                placeholder="请确认密码"
                :disabled="isSubmitting"
                class="form-input with-icon"
              />
            </div>
          </div>

          <button
            type="submit"
            class="register-btn"
            :disabled="isSubmitting"
          >
            {{ isSubmitting ? '注册中...' : '注册' }}
          </button>
        </form>

        <div class="register-footer">
          <p>
            已有账户？
            <a href="/login" class="back-link">立即登录</a>
          </p>
          <a href="/" class="back-link">返回首页</a>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 20px;
}

.register-container {
  width: 100%;
  max-width: 450px;
}

.register-card {
  background: #fff;
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
}

.register-header {
  text-align: center;
  margin-bottom: 32px;
}

.register-header h2 {
  font-size: 28px;
  font-weight: 700;
  color: #333;
  margin-bottom: 8px;
}

.register-header p {
  font-size: 14px;
  color: #666;
}

.success-message {
  text-align: center;
  padding: 40px 20px;
}

.success-message i {
  font-size: 64px;
  color: #22c55e;
  margin-bottom: 16px;
}

.success-message p {
  font-size: 16px;
  color: #333;
}

.register-error {
  background: #fef2f2;
  border: 1px solid #fecaca;
  border-radius: 4px;
  padding: 12px;
  color: #dc2626;
  font-size: 14px;
  margin-bottom: 16px;
}

.form-group {
  margin-bottom: 20px;
}

.input-wrapper {
  position: relative;
}

.input-icon {
  position: absolute;
  left: 14px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.form-input {
  width: 100%;
  padding: 14px 16px 14px 44px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 15px;
  transition: border-color 0.3s ease;
}

.form-input:focus {
  border-color: #667eea;
  outline: none;
}

.toggle-password {
  position: absolute;
  right: 14px;
  top: 50%;
  transform: translateY(-50%);
  background: none;
  border: none;
  color: #999;
  cursor: pointer;
}

.register-btn {
  width: 100%;
  padding: 14px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
}

.register-btn:hover:not(:disabled) {
  opacity: 0.9;
  transform: translateY(-1px);
}

.register-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.register-footer {
  text-align: center;
  margin-top: 24px;
}

.register-footer p {
  font-size: 14px;
  color: #666;
  margin-bottom: 12px;
}

.back-link {
  color: #667eea;
  font-weight: 500;
  transition: color 0.3s ease;
}

.back-link:hover {
  color: #764ba2;
}
</style>