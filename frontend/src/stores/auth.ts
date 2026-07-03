import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { authApi, type LoginRequest, type RegisterRequest } from '@/api/auth'

export const useAuthStore = defineStore('auth', () => {
  const isAuthenticated = ref(false)
  const user = ref<{ id: number; username: string; email: string; role: number } | null>(null)
  const error = ref<string | null>(null)

  const isAdmin = computed(() => user.value?.role === 0)

  const initAuth = () => {
    const token = localStorage.getItem('token')
    const userId = localStorage.getItem('userId')
    const username = localStorage.getItem('username')
    const email = localStorage.getItem('email')
    const role = localStorage.getItem('role')

    if (token && username) {
      isAuthenticated.value = true
      user.value = {
        id: userId ? parseInt(userId) : 0,
        username: username,
        email: email || '',
        role: role ? parseInt(role) : 0
      }
    }
  }

  const login = async (data: LoginRequest) => {
    try {
      const response: any = await authApi.login(data)
      if (response.code === 200) {
        const { token, id, username, email, role } = response.data
        localStorage.setItem('token', token)
        localStorage.setItem('userId', String(id))
        localStorage.setItem('username', username)
        localStorage.setItem('email', email || '')
        localStorage.setItem('role', String(role))
        user.value = { id, username, email: email || '', role }
        isAuthenticated.value = true
        error.value = null
      } else {
        error.value = response.message || '登录失败'
        throw new Error(response.message)
      }
    } catch (err: any) {
      error.value = err.response?.data?.message || '登录失败'
      throw err
    }
  }

  const register = async (data: RegisterRequest) => {
    try {
      const response: any = await authApi.register(data)
      if (response.code === 200) {
        error.value = null
      } else {
        error.value = response.message || '注册失败'
        throw new Error(response.message)
      }
    } catch (err: any) {
      error.value = err.response?.data?.message || '注册失败'
      throw err
    }
  }

  const logout = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('username')
    localStorage.removeItem('email')
    localStorage.removeItem('role')
    user.value = null
    isAuthenticated.value = false
  }

  const clearError = () => {
    error.value = null
  }

  return {
    isAuthenticated,
    user,
    error,
    isAdmin,
    initAuth,
    login,
    register,
    logout,
    clearError
  }
})