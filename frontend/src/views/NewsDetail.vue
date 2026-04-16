<template>
  <div v-if="news">
    <el-card>
      <template #header>
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <el-tag type="primary">{{ news.category }}</el-tag>
          <span style="color: #999; font-size: 14px;">
            <el-icon><View /></el-icon> {{ news.viewCount }} 次浏览
          </span>
        </div>
      </template>
      
      <h1 style="margin-bottom: 20px;">{{ news.title }}</h1>
      
      <div style="color: #999; font-size: 14px; margin-bottom: 20px;">
        <span>作者：{{ news.authorName }}</span>
        <span style="margin-left: 20px;">发布时间：{{ news.createTime }}</span>
      </div>

      <div v-if="news.videoUrl" style="margin-bottom: 20px;">
        <video :src="news.videoUrl" controls style="max-width: 100%; border-radius: 8px;"></video>
      </div>

      <div class="news-content" v-html="news.content" ref="contentRef"></div>
    </el-card>

    <div style="margin-top: 20px;">
      <el-button @click="$router.back()">返回</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getNewsById } from '../api/news'
import { View } from '@element-plus/icons-vue'

const route = useRoute()
const news = ref(null)
const contentRef = ref(null)

const addCopyButtons = () => {
  if (!contentRef.value) return
  
  const preBlocks = contentRef.value.querySelectorAll('pre')
  
  preBlocks.forEach((pre) => {
    const wrapper = document.createElement('div')
    wrapper.className = 'code-block-wrapper'
    pre.parentNode.insertBefore(wrapper, pre)
    
    const copyBtn = document.createElement('button')
    copyBtn.className = 'copy-code-btn'
    copyBtn.innerHTML = '复制代码'
    wrapper.appendChild(copyBtn)
    
    wrapper.appendChild(pre)
    
    copyBtn.onclick = async () => {
      const code = pre.querySelector('code')?.textContent || pre.textContent
      try {
        await navigator.clipboard.writeText(code)
        copyBtn.innerHTML = '已复制!'
        copyBtn.classList.add('copied')
        setTimeout(() => {
          copyBtn.innerHTML = '复制代码'
          copyBtn.classList.remove('copied')
        }, 2000)
      } catch (err) {
        ElMessage.error('复制失败')
      }
    }
  })
}

const fetchNews = async () => {
  const res = await getNewsById(route.params.id)
  news.value = res.data
  
  await nextTick()
  if (window.Prism && contentRef.value) {
    window.Prism.highlightAllUnder(contentRef.value)
  }
  addCopyButtons()
}

onMounted(() => {
  fetchNews()
})
</script>

<style scoped>
.news-content {
  line-height: 1.8;
  font-size: 16px;
}
.news-content :deep(img) {
  max-width: 100%;
  border-radius: 8px;
  margin: 10px 0;
}
.news-content :deep(video) {
  max-width: 100%;
  border-radius: 8px;
  margin: 10px 0;
}
.news-content :deep(.code-block-wrapper) {
  position: relative;
  margin: 16px 0;
}
.news-content :deep(pre) {
  background: #2d2d2d;
  border-radius: 8px;
  padding: 16px;
  padding-top: 40px;
  margin: 0;
  overflow-x: auto;
}
.news-content :deep(pre code) {
  font-family: 'Fira Code', 'Consolas', 'Monaco', monospace;
  font-size: 14px;
  line-height: 1.5;
}
.news-content :deep(code) {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 4px;
  font-family: 'Fira Code', 'Consolas', 'Monaco', monospace;
  font-size: 14px;
}
.news-content :deep(pre code) {
  background: transparent;
  padding: 0;
}
.news-content :deep(.copy-code-btn) {
  position: absolute;
  top: 8px;
  right: 8px;
  z-index: 10;
  padding: 4px 12px;
  background: rgba(255, 255, 255, 0.1);
  border: 1px solid rgba(255, 255, 255, 0.2);
  border-radius: 4px;
  color: #fff;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s;
}
.news-content :deep(.copy-code-btn:hover) {
  background: rgba(255, 255, 255, 0.2);
}
.news-content :deep(.copy-code-btn.copied) {
  background: #52c41a;
  border-color: #52c41a;
}
</style>
