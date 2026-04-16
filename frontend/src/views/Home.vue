<template>
  <div>
    <div class="search-box" style="margin-bottom: 20px;">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索文章..."
        style="width: 300px; margin-right: 10px;"
        @keyup.enter="handleSearch"
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
      </el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
    </div>

    <h3 style="margin-bottom: 15px; color: #333;">最新文章</h3>

    <el-row :gutter="20">
      <el-col :span="8" v-for="news in newsList" :key="news.id">
        <el-card class="news-card" @click="goToDetail(news.id)" style="margin-bottom: 20px;">
          <div style="position: relative;">
            <img v-if="news.coverImage" :src="news.coverImage" class="news-cover" alt="封面" />
            <div v-else class="news-cover" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); display: flex; align-items: center; justify-content: center; color: white; font-size: 48px;">
              <el-icon><Document /></el-icon>
            </div>
            <el-tag class="news-category-tag" type="primary">
              {{ news.category }}
            </el-tag>
          </div>
          <div style="padding: 10px 0;">
            <h3 style="margin: 0 0 10px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;">{{ news.title }}</h3>
            <p style="color: #666; font-size: 14px; overflow: hidden; text-overflow: ellipsis; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical;">
              {{ stripHtml(news.content) }}
            </p>
            <div style="display: flex; justify-content: space-between; color: #999; font-size: 12px; margin-top: 10px;">
              <span>{{ news.authorName }}</span>
              <span>
                <el-icon><View /></el-icon> {{ news.viewCount }}
              </span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-empty v-if="newsList.length === 0" description="暂无文章" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getLatestNews } from '../api/news'
import { Search, Document, View } from '@element-plus/icons-vue'

const router = useRouter()
const newsList = ref([])
const searchKeyword = ref('')

const fetchNews = async () => {
  const res = await getLatestNews(10)
  newsList.value = res.data
}

const handleSearch = () => {
  router.push(`/news?keyword=${searchKeyword.value}`)
}

const goToDetail = (id) => {
  router.push(`/news/${id}`)
}

const stripHtml = (html) => {
  if (!html) return ''
  return html.replace(/<[^>]+>/g, '').substring(0, 100)
}

onMounted(() => {
  fetchNews()
})
</script>
