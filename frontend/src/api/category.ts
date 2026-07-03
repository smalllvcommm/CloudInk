import api from './client'

export interface Category {
  id: number
  name: string
  description: string
  sortOrder: number
  status: number
  parentId: number
  createTime: string
  updateTime: string
}

export const categoryApi = {
  list: () => {
    return api.get('/categories')
  },
  get: (id: number) => {
    return api.get(`/categories/${id}`)
  },
  create: (data: Partial<Category>) => {
    return api.post('/categories', data)
  },
  update: (id: number, data: Partial<Category>) => {
    return api.put(`/categories/${id}`, data)
  },
  delete: (id: number) => {
    return api.delete(`/categories/${id}`)
  }
}