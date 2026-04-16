import api from './index'

export function getNewsList(params) {
  return api.get('/news', { params })
}

export function getNewsListForAdmin(params) {
  return api.get('/news/admin', { params })
}

export function getNewsByPage(page, pageSize) {
  return api.get('/news/page', { params: { page, pageSize } })
}

export function getLatestNews(limit = 10) {
  return api.get('/news/latest', { params: { limit } })
}

export function getNewsById(id) {
  return api.get(`/news/${id}`)
}

export function getNewsByCategory(category) {
  return api.get(`/news/category/${category}`)
}

export function createNews(data) {
  return api.post('/news', data)
}

export function updateNews(id, data) {
  return api.put(`/news/${id}`, data)
}

export function deleteNews(id) {
  return api.delete(`/news/${id}`)
}

export function updateNewsStatus(id, status) {
  return api.put(`/news/${id}/status`, null, { params: { status } })
}

export function uploadImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return api.post('/upload/image', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function uploadVideo(file) {
  const formData = new FormData()
  formData.append('file', file)
  return api.post('/upload/video', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function uploadRemoteImage(url) {
  return api.post('/upload/remote-image', { url })
}
