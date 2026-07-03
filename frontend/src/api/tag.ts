import api from './client'

export interface Tag {
  id: number
  name: string
  color: string
  count: number
  createTime: string
}

export const tagApi = {
  list: () => {
    return api.get('/tags')
  },
  hot: (limit?: number) => {
    return api.get('/tags/hot', { params: { limit } })
  },
  get: (id: number) => {
    return api.get(`/tags/${id}`)
  },
  create: (data: Partial<Tag>) => {
    return api.post('/tags', data)
  },
  update: (id: number, data: Partial<Tag>) => {
    return api.put(`/tags/${id}`, data)
  },
  delete: (id: number) => {
    return api.delete(`/tags/${id}`)
  }
}