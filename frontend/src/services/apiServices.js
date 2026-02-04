import api from './api'

// Auth services
export const authService = {
  login: (email, password) => api.post('/api/auth/login', { email, password }),
  register: (userData) => api.post('/api/auth/register', userData),
  getCurrentUser: () => api.get('/api/auth/me'),
}

// User services
export const userService = {
  getById: (id) => api.get(`/api/users/${id}`),
  updateProfile: (userData) => api.put('/api/users/me', userData),
}

// Question services
export const questionService = {
  getAll: (page = 0, size = 10) => api.get(`/api/questions?page=${page}&size=${size}`),
  getByCategory: (categoryId, page = 0, size = 10) => 
    api.get(`/api/questions/category/${categoryId}?page=${page}&size=${size}`),
  getUnanswered: (page = 0, size = 10) => 
    api.get(`/api/questions/unanswered?page=${page}&size=${size}`),
  getById: (id) => api.get(`/api/questions/${id}`),
  create: (questions) => api.post('/api/questions', questions),
}

// Answer services
export const answerService = {
  getAll: (userId = null, page = 0, size = 10) => {
    const url = userId 
      ? `/api/answers?userId=${userId}&page=${page}&size=${size}`
      : `/api/answers?page=${page}&size=${size}`;
    return api.get(url);
  },
  submit: (questionId, selectedAnswer) => 
    api.post('/api/answers', { questionId, selectedAnswer }),
}

// Course services
export const courseService = {
  getAll: () => api.get('/api/courses'),
}

// Category services
export const categoryService = {
  getAll: () => api.get('/api/categories'),
}
