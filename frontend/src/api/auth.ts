import api from './client'

export interface LoginRequest {
  username: string
  password: string
}

export interface RegisterRequest {
  username: string
  password: string
  email?: string
}

export interface User {
  id: number
  username: string
  email: string
  avatar: string
  role: number
}

export interface LoginResponse {
  code: number
  message: string
  data: {
    token: string
    id: number
    username: string
    email: string
    role: number
  }
}

export const authApi = {
  login: (data: LoginRequest) => {
    return api.post<LoginResponse>('/auth/login', data)
  },
  register: (data: RegisterRequest) => {
    return api.post('/auth/register', data)
  }
}