import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'Home',
      component: () => import('@/views/Home.vue')
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/auth/Login.vue')
    },
    {
      path: '/register',
      name: 'Register',
      component: () => import('@/views/auth/Register.vue')
    },
    {
      path: '/article/:id',
      name: 'ArticleDetail',
      component: () => import('@/views/ArticleDetail.vue')
    },
    {
      path: '/admin',
      name: 'Admin',
      component: () => import('@/views/admin/Admin.vue'),
      children: [
        {
          path: '',
          name: 'AdminHome',
          component: () => import('@/views/admin/dashboard/Dashboard.vue')
        },
        {
          path: 'articles',
          name: 'ArticleList',
          component: () => import('@/views/admin/articles/ArticleList.vue')
        },
        {
          path: 'articles/create',
          name: 'CreateArticle',
          component: () => import('@/views/admin/articles/ArticleForm.vue')
        },
        {
          path: 'articles/:id/edit',
          name: 'EditArticle',
          component: () => import('@/views/admin/articles/ArticleForm.vue')
        },
        {
          path: 'categories',
          name: 'CategoryList',
          component: () => import('@/views/admin/categories/CategoryList.vue')
        },
        {
          path: 'tags',
          name: 'TagList',
          component: () => import('@/views/admin/tags/TagList.vue')
        }
      ]
    },
    {
      path: '/:pathMatch(.*)*',
      redirect: '/'
    }
  ]
})

export default router