<template>
  <div>
    <el-card>
      <template #header>
        <span>发布文章</span>
      </template>
      
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入文章标题" />
        </el-form-item>
        
        <el-form-item label="分类" prop="category">
          <el-select v-model="form.category" placeholder="选择分类" style="width: 100%;">
            <el-option v-for="cat in categoryList" :key="cat.id" :label="cat.name" :value="cat.name" />
          </el-select>
        </el-form-item>

        <el-form-item label="标签" prop="tag">
          <el-select v-model="form.tag" placeholder="选择标签" clearable style="width: 100%;">
            <el-option v-for="tag in tagList" :key="tag.id" :label="tag.name" :value="tag.name" />
          </el-select>
        </el-form-item>

        <el-form-item label="封面图片">
          <div style="display: flex; gap: 10px; align-items: flex-start;">
            <el-upload
              :show-file-list="false"
              :before-upload="beforeImageUpload"
              :http-request="handleImageUpload"
              accept="image/*"
            >
              <img v-if="form.coverImage" :src="form.coverImage" style="width: 200px; height: 150px; object-fit: cover; border-radius: 8px;" />
              <el-icon v-else style="width: 200px; height: 150px; border: 1px dashed #d9d9d9; border-radius: 8px; display: flex; align-items: center; justify-content: center; font-size: 28px; color: #8c939d;">
                <Plus />
              </el-icon>
            </el-upload>
            <el-button type="primary" @click="pasteFromClipboard">从剪贴板粘贴图片</el-button>
          </div>
          <div v-if="clipboardPreview" style="margin-top: 10px;">
            <img :src="clipboardPreview" style="max-width: 200px; max-height: 150px; border-radius: 8px; border: 1px solid #d9d9d9;" />
            <el-button type="success" size="small" @click="uploadClipboardImage" style="margin-left: 10px;">使用此图片</el-button>
            <el-button size="small" @click="clearClipboardPreview">清除</el-button>
          </div>
        </el-form-item>

        <el-form-item label="视频">
          <el-upload
            :show-file-list="false"
            :before-upload="beforeVideoUpload"
            :http-request="handleVideoUpload"
            accept="video/*"
          >
            <el-button type="primary">上传视频</el-button>
          </el-upload>
          <video v-if="form.videoUrl" :src="form.videoUrl" controls class="video-preview"></video>
        </el-form-item>

        <el-form-item label="内容" prop="content">
          <Editor
            v-model="form.content"
            :init="editorInit"
            api-key="8ih30tb8rq9snvs0q6uvn7dyoo9n9py818dt89pk7k1v8mcn"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">发布</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import Editor from '@tinymce/tinymce-vue'
import { createNews, uploadImage, uploadVideo, uploadRemoteImage } from '../api/news'
import { getTags } from '../api/tag'
import { getCategories } from '../api/category'
import { useUserStore } from '../stores/user'
import { Plus } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const formRef = ref(null)
const loading = ref(false)
const tagList = ref([])
const categoryList = ref([])
const clipboardPreview = ref(null)
const clipboardFile = ref(null)

const form = reactive({
  title: '',
  category: '知识库',
  tag: '',
  coverImage: '',
  videoUrl: '',
  content: ''
})

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const editorInit = {
  height: 500,
  language: 'zh_CN',
  language_url: '/tinymce/langs/zh_CN.js',
  plugins: [
    'anchor', 'autolink', 'charmap', 'codesample', 'emoticons', 'image', 'link', 'lists', 
    'media', 'searchreplace', 'table', 'visualblocks', 'wordcount', 'code', 'fullscreen',
    'preview', 'paste'
  ],
  toolbar: 'undo redo | blocks fontfamily fontsize | bold italic underline strikethrough | ' +
    'link image media table codesample | align lineheight | numlist bullist indent outdent | ' +
    'emoticons charmap | removeformat | code fullscreen preview',
  menubar: true,
  branding: false,
  promotion: false,
  paste_data_images: true,
  paste_as_text: false,
  images_reuse_filename: false,
  automatic_uploads: true,
  codesample_global_prismjs: true,
  codesample_languages: [
    { text: 'HTML/XML', value: 'markup' },
    { text: 'JavaScript', value: 'javascript' },
    { text: 'CSS', value: 'css' },
    { text: 'PHP', value: 'php' },
    { text: 'Ruby', value: 'ruby' },
    { text: 'Python', value: 'python' },
    { text: 'Java', value: 'java' },
    { text: 'C', value: 'c' },
    { text: 'C#', value: 'csharp' },
    { text: 'C++', value: 'cpp' },
    { text: 'SQL', value: 'sql' },
    { text: 'Bash', value: 'bash' },
    { text: 'JSON', value: 'json' },
    { text: 'TypeScript', value: 'typescript' },
    { text: 'Go', value: 'go' }
  ],
  images_upload_handler: async (blobInfo, progress) => {
    try {
      const file = blobInfo.blob()
      const res = await uploadImage(file)
      return res.data.url
    } catch (error) {
      ElMessage.error('图片上传失败')
      throw error
    }
  }
}

const fetchTags = async () => {
  const res = await getTags()
  tagList.value = res.data
}

const fetchCategories = async () => {
  const res = await getCategories()
  categoryList.value = res.data
  if (categoryList.value.length > 0 && !form.category) {
    form.category = categoryList.value[0].name
  }
}

const beforeImageUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt10M = file.size / 1024 / 1024 < 10
  
  if (!isImage) {
    ElMessage.error('只能上传图片文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('图片大小不能超过 10MB!')
    return false
  }
  return true
}

const beforeVideoUpload = (file) => {
  const isVideo = file.type.startsWith('video/')
  const isLt100M = file.size / 1024 / 1024 < 100
  
  if (!isVideo) {
    ElMessage.error('只能上传视频文件!')
    return false
  }
  if (!isLt100M) {
    ElMessage.error('视频大小不能超过 100MB!')
    return false
  }
  return true
}

const handleImageUpload = async (options) => {
  try {
    const res = await uploadImage(options.file)
    form.coverImage = res.data.url
    ElMessage.success('图片上传成功')
  } catch (error) {
    ElMessage.error('图片上传失败')
  }
}

const handleVideoUpload = async (options) => {
  try {
    const res = await uploadVideo(options.file)
    form.videoUrl = res.data.url
    ElMessage.success('视频上传成功')
  } catch (error) {
    ElMessage.error('视频上传失败')
  }
}

const pasteFromClipboard = async () => {
  try {
    const clipboardItems = await navigator.clipboard.read()
    for (const item of clipboardItems) {
      for (const type of item.types) {
        if (type.startsWith('image/')) {
          const blob = await item.getType(type)
          clipboardFile.value = new File([blob], 'clipboard-image.png', { type })
          clipboardPreview.value = URL.createObjectURL(blob)
          ElMessage.success('已从剪贴板获取图片')
          return
        }
      }
    }
    ElMessage.warning('剪贴板中没有图片')
  } catch (error) {
    ElMessage.error('无法读取剪贴板，请确保浏览器允许访问剪贴板')
  }
}

const uploadClipboardImage = async () => {
  if (!clipboardFile.value) return
  
  try {
    const res = await uploadImage(clipboardFile.value)
    form.coverImage = res.data.url
    ElMessage.success('图片上传成功')
    clearClipboardPreview()
  } catch (error) {
    ElMessage.error('图片上传失败')
  }
}

const clearClipboardPreview = () => {
  clipboardPreview.value = null
  clipboardFile.value = null
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    await createNews({
      ...form,
      authorId: userStore.user.id,
      authorName: userStore.user.nickname || userStore.user.username
    })
    ElMessage.success('发布成功')
    router.push('/')
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  formRef.value.resetFields()
  form.coverImage = ''
  form.videoUrl = ''
  form.tag = ''
  form.content = ''
  clearClipboardPreview()
}

onMounted(() => {
  fetchTags()
  fetchCategories()
})
</script>

<style scoped>
.video-preview {
  max-width: 100%;
  max-height: 300px;
  margin-top: 10px;
}
</style>
