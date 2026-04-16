<template>
  <div>
    <div style="margin-bottom: 20px;">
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

    <el-card>
      <el-table :data="newsList" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column label="标题" min-width="300">
          <template #default="{ row }">
            <el-link type="primary" @click="goToDetail(row.id)" style="font-size: 16px; color: #333;">
              {{ row.title }}
            </el-link>
          </template>
        </el-table-column>
        <el-table-column prop="category" label="分类" width="100">
          <template #default="{ row }">
            <el-tag type="primary" size="small">{{ row.category }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="tag" label="标签" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.tag" type="success" size="small">{{ row.tag }}</el-tag>
            <span v-else style="color: #999;">-</span>
          </template>
        </el-table-column>
        <el-table-column prop="authorName" label="作者" width="100" />
        <el-table-column prop="viewCount" label="浏览" width="80">
          <template #default="{ row }">
            <el-icon><View /></el-icon> {{ row.viewCount }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发布时间" width="160" />
      </el-table>

      <div style="margin-top: 20px; display: flex; justify-content: center;">
        <el-pagination
          v-model:current-page="currentPage"
          :page-size="pageSize"
          :total="total"
          layout="total, prev, pager, next, jumper"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <el-empty v-if="newsList.length === 0 && !loading" description="暂无文章" />
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { getNewsByPage } from '../api/news'
import { Search, View } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const newsList = ref([])
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(20)
const total = ref(0)
const loading = ref(false)

const fetchNews = async () => {
  loading.value = true
  try {
    const res = await getNewsByPage(currentPage.value, pageSize.value)
    newsList.value = res.data.list
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  if (searchKeyword.value) {
    router.push(`/?keyword=${searchKeyword.value}`)
  } else {
    fetchNews()
  }
}

const handlePageChange = (page) => {
  currentPage.value = page
  fetchNews()
}

const goToDetail = (id) => {
  router.push(`/news/${id}`)
}

watch(() => route.query.category, (newCategory) => {
  if (newCategory) {
    fetchNews()
  }
}, { immediate: true })

onMounted(() => {
  if (!route.query.category) {
    fetchNews()
  }
})
</script>
