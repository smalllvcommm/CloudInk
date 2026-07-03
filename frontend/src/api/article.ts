import api from './client'

export interface Article {
  id: number
  title: string
  content: string
  summary: string
  categoryId: number
  userId: number
  views: number
  likes: number
  status: string
  cover: string
  createTime: string
  updateTime: string
}

export interface CreateArticleRequest {
  title: string
  content: string
  summary: string
  categoryId: number
  userId: number
  status: string
  cover?: string
  tagIds?: number[]
}

export interface UpdateArticleRequest {
  title?: string
  content?: string
  summary?: string
  categoryId?: number
  status?: string
  cover?: string
  tagIds?: number[]
}

export interface ArticleListResponse {
  code: number
  message: string
  data: {
    records: Article[]
    total: number
    size: number
    current: number
    pages: number
  }
}

export const articleApi = {
  list: (params: { page?: number; size?: number; categoryId?: number; keyword?: string }) => {
    return api.get<ArticleListResponse>('/articles', { params })
  },
  recent: (limit?: number) => {
    return api.get('/articles/recent', { params: { limit } })
  },
  get: (id: number) => {
    return api.get(`/articles/${id}`)
  },
  create: (data: CreateArticleRequest) => {
    return api.post('/articles', data)
  },
  update: (id: number, data: UpdateArticleRequest) => {
    return api.put(`/articles/${id}`, data)
  },
  delete: (id: number) => {
    return api.delete(`/articles/${id}`)
  }
}