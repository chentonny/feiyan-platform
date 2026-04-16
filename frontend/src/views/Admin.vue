<template>
  <div class="admin-layout">
    <div class="admin-sidebar">
      <el-menu :default-active="activeMenu" @select="handleMenuSelect">
        <el-menu-item index="news">
          <el-icon><Document /></el-icon>
          <span>文章管理</span>
        </el-menu-item>
        <el-menu-item index="categories">
          <el-icon><Folder /></el-icon>
          <span>分类管理</span>
        </el-menu-item>
        <el-menu-item index="tags">
          <el-icon><PriceTag /></el-icon>
          <span>标签管理</span>
        </el-menu-item>
        <el-menu-item index="users">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>
      </el-menu>
    </div>
    
    <div class="admin-content">
      <div v-if="activeMenu === 'news'">
        <el-card>
          <template #header>
            <div style="display: flex; justify-content: space-between; align-items: center;">
              <span>文章列表</span>
              <el-input v-model="newsSearch" placeholder="搜索文章" style="width: 200px;" @keyup.enter="fetchNews">
                <template #append>
                  <el-button @click="fetchNews">搜索</el-button>
                </template>
              </el-input>
            </div>
          </template>
          
          <el-table :data="newsList" stripe>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="title" label="标题" show-overflow-tooltip />
            <el-table-column prop="category" label="分类" width="100">
              <template #default="{ row }">
                <el-tag type="primary">{{ row.category }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="tag" label="标签" width="100">
              <template #default="{ row }">
                <el-tag v-if="row.tag" type="success">{{ row.tag }}</el-tag>
                <span v-else style="color: #999;">-</span>
              </template>
            </el-table-column>
            <el-table-column prop="authorName" label="作者" width="100" />
            <el-table-column prop="viewCount" label="浏览量" width="80" />
            <el-table-column prop="status" label="状态" width="80">
              <template #default="{ row }">
                <el-switch v-model="row.status" :active-value="1" :inactive-value="0" @change="handleStatusChange(row)" />
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="创建时间" width="160" />
            <el-table-column label="操作" width="150" fixed="right">
              <template #default="{ row }">
                <el-button type="primary" link @click="editNews(row)">编辑</el-button>
                <el-button type="danger" link @click="deleteNewsHandler(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
      
      <div v-if="activeMenu === 'categories'">
        <el-card>
          <template #header>
            <div style="display: flex; justify-content: space-between; align-items: center;">
              <span>分类列表</span>
              <el-button type="primary" @click="showCategoryDialog()">添加分类</el-button>
            </div>
          </template>
          
          <el-table :data="categoryList" stripe>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="name" label="分类名称" />
            <el-table-column prop="createTime" label="创建时间" width="180" />
            <el-table-column label="操作" width="150">
              <template #default="{ row }">
                <el-button type="primary" link @click="showCategoryDialog(row)">编辑</el-button>
                <el-button type="danger" link @click="deleteCategoryHandler(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
      
      <div v-if="activeMenu === 'tags'">
        <el-card>
          <template #header>
            <div style="display: flex; justify-content: space-between; align-items: center;">
              <span>标签列表</span>
              <el-button type="primary" @click="showTagDialog()">添加标签</el-button>
            </div>
          </template>
          
          <el-table :data="tagList" stripe>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="name" label="标签名称" />
            <el-table-column prop="createTime" label="创建时间" width="180" />
            <el-table-column label="操作" width="150">
              <template #default="{ row }">
                <el-button type="primary" link @click="showTagDialog(row)">编辑</el-button>
                <el-button type="danger" link @click="deleteTagHandler(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
      
      <div v-if="activeMenu === 'users'">
        <el-card>
          <template #header>
            <div style="display: flex; justify-content: space-between; align-items: center;">
              <span>用户列表</span>
              <el-button type="primary" @click="showUserDialog()">添加用户</el-button>
            </div>
          </template>
          
          <el-table :data="userList" stripe>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="username" label="用户名" />
            <el-table-column prop="nickname" label="昵称" />
            <el-table-column prop="role" label="角色" width="120">
              <template #default="{ row }">
                <el-tag :type="row.role === 'admin' ? 'danger' : 'primary'">{{ row.role === 'admin' ? '管理员' : '普通用户' }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="创建时间" width="180" />
            <el-table-column label="操作" width="200" fixed="right">
              <template #default="{ row }">
                <el-button type="primary" link @click="showUserDialog(row)">编辑</el-button>
                <el-button type="warning" link @click="showPasswordDialog(row)">修改密码</el-button>
                <el-button type="danger" link @click="deleteUserHandler(row.id)" :disabled="row.role === 'admin'">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
    </div>

    <el-dialog v-model="categoryDialogVisible" :title="categoryForm.id ? '编辑分类' : '添加分类'" width="400px">
      <el-form :model="categoryForm" :rules="categoryRules" ref="categoryFormRef" label-width="80px">
        <el-form-item label="分类名称" prop="name">
          <el-input v-model="categoryForm.name" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="categoryDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveCategory">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="tagDialogVisible" :title="tagForm.id ? '编辑标签' : '添加标签'" width="400px">
      <el-form :model="tagForm" :rules="tagRules" ref="tagFormRef" label-width="80px">
        <el-form-item label="标签名称" prop="name">
          <el-input v-model="tagForm.name" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="tagDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveTag">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="userDialogVisible" :title="userForm.id ? '编辑用户' : '添加用户'" width="400px">
      <el-form :model="userForm" :rules="userRules" ref="userFormRef" label-width="80px">
        <el-form-item label="用户名" prop="username" v-if="!userForm.id">
          <el-input v-model="userForm.username" />
        </el-form-item>
        <el-form-item label="昵称" prop="nickname">
          <el-input v-model="userForm.nickname" />
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="userForm.role" style="width: 100%;">
            <el-option label="普通用户" value="user" />
            <el-option label="管理员" value="admin" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="userDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveUser">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="passwordDialogVisible" title="修改密码" width="400px">
      <el-form :model="passwordForm" :rules="passwordRules" ref="passwordFormRef" label-width="80px">
        <el-form-item label="新密码" prop="password">
          <el-input v-model="passwordForm.password" type="password" show-password />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="passwordDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="savePassword">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="newsDialogVisible" title="编辑文章" width="600px">
      <el-form :model="newsForm" :rules="newsRules" ref="newsFormRef" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="newsForm.title" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-select v-model="newsForm.category" placeholder="选择分类" style="width: 100%;">
            <el-option v-for="cat in categoryList" :key="cat.id" :label="cat.name" :value="cat.name" />
          </el-select>
        </el-form-item>
        <el-form-item label="标签" prop="tag">
          <el-select v-model="newsForm.tag" placeholder="选择标签" clearable style="width: 100%;">
            <el-option v-for="tag in tagList" :key="tag.id" :label="tag.name" :value="tag.name" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input v-model="newsForm.content" type="textarea" :rows="10" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="newsDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveNews">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Document, User, PriceTag, Folder } from '@element-plus/icons-vue'
import { getNewsListForAdmin, updateNews, deleteNews, updateNewsStatus } from '../api/news'
import { getUsers, createUser, updateUser, deleteUser, updatePassword } from '../api/user'
import { getTags, createTag, updateTag, deleteTag } from '../api/tag'
import { getCategories, createCategory, updateCategory, deleteCategory } from '../api/category'

const activeMenu = ref('news')
const newsList = ref([])
const userList = ref([])
const tagList = ref([])
const categoryList = ref([])
const newsSearch = ref('')

const categoryDialogVisible = ref(false)
const tagDialogVisible = ref(false)
const userDialogVisible = ref(false)
const passwordDialogVisible = ref(false)
const newsDialogVisible = ref(false)

const categoryFormRef = ref(null)
const tagFormRef = ref(null)
const userFormRef = ref(null)
const passwordFormRef = ref(null)
const newsFormRef = ref(null)

const categoryForm = reactive({
  id: null,
  name: ''
})

const tagForm = reactive({
  id: null,
  name: ''
})

const userForm = reactive({
  id: null,
  username: '',
  nickname: '',
  role: 'user'
})

const passwordForm = reactive({
  id: null,
  password: ''
})

const newsForm = reactive({
  id: null,
  title: '',
  category: '',
  tag: '',
  content: ''
})

const categoryRules = {
  name: [{ required: true, message: '请输入分类名称', trigger: 'blur' }]
}

const tagRules = {
  name: [{ required: true, message: '请输入标签名称', trigger: 'blur' }]
}

const userRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
}

const passwordRules = {
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const newsRules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const handleMenuSelect = (index) => {
  activeMenu.value = index
  if (index === 'news') {
    fetchNews()
  } else if (index === 'users') {
    fetchUsers()
  } else if (index === 'tags') {
    fetchTags()
  } else if (index === 'categories') {
    fetchCategories()
  }
}

const fetchNews = async () => {
  const res = await getNewsListForAdmin({ keyword: newsSearch.value })
  newsList.value = res.data
}

const fetchUsers = async () => {
  const res = await getUsers()
  userList.value = res.data
}

const fetchTags = async () => {
  const res = await getTags()
  tagList.value = res.data
}

const fetchCategories = async () => {
  const res = await getCategories()
  categoryList.value = res.data
}

const handleStatusChange = async (row) => {
  await updateNewsStatus(row.id, row.status)
  ElMessage.success('状态更新成功')
}

const editNews = (row) => {
  newsForm.id = row.id
  newsForm.title = row.title
  newsForm.category = row.category
  newsForm.tag = row.tag || ''
  newsForm.content = row.content
  newsDialogVisible.value = true
}

const saveNews = async () => {
  const valid = await newsFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  await updateNews(newsForm.id, newsForm)
  ElMessage.success('更新成功')
  newsDialogVisible.value = false
  fetchNews()
}

const deleteNewsHandler = async (id) => {
  await ElMessageBox.confirm('确定要删除这篇文章吗？', '提示', { type: 'warning' })
  await deleteNews(id)
  ElMessage.success('删除成功')
  fetchNews()
}

const showCategoryDialog = (row = null) => {
  if (row) {
    categoryForm.id = row.id
    categoryForm.name = row.name
  } else {
    categoryForm.id = null
    categoryForm.name = ''
  }
  categoryDialogVisible.value = true
}

const saveCategory = async () => {
  const valid = await categoryFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  if (categoryForm.id) {
    await updateCategory(categoryForm.id, categoryForm)
  } else {
    await createCategory(categoryForm)
  }
  ElMessage.success('保存成功')
  categoryDialogVisible.value = false
  fetchCategories()
}

const deleteCategoryHandler = async (id) => {
  await ElMessageBox.confirm('确定要删除这个分类吗？', '提示', { type: 'warning' })
  await deleteCategory(id)
  ElMessage.success('删除成功')
  fetchCategories()
}

const showTagDialog = (row = null) => {
  if (row) {
    tagForm.id = row.id
    tagForm.name = row.name
  } else {
    tagForm.id = null
    tagForm.name = ''
  }
  tagDialogVisible.value = true
}

const saveTag = async () => {
  const valid = await tagFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  if (tagForm.id) {
    await updateTag(tagForm.id, tagForm)
  } else {
    await createTag(tagForm)
  }
  ElMessage.success('保存成功')
  tagDialogVisible.value = false
  fetchTags()
}

const deleteTagHandler = async (id) => {
  await ElMessageBox.confirm('确定要删除这个标签吗？', '提示', { type: 'warning' })
  await deleteTag(id)
  ElMessage.success('删除成功')
  fetchTags()
}

const showUserDialog = (row = null) => {
  if (row) {
    userForm.id = row.id
    userForm.username = row.username
    userForm.nickname = row.nickname
    userForm.role = row.role
  } else {
    userForm.id = null
    userForm.username = ''
    userForm.nickname = ''
    userForm.role = 'user'
  }
  userDialogVisible.value = true
}

const saveUser = async () => {
  const valid = await userFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  if (userForm.id) {
    await updateUser(userForm.id, userForm)
  } else {
    await createUser({ ...userForm, password: '123456' })
  }
  ElMessage.success('保存成功')
  userDialogVisible.value = false
  fetchUsers()
}

const showPasswordDialog = (row) => {
  passwordForm.id = row.id
  passwordForm.password = ''
  passwordDialogVisible.value = true
}

const savePassword = async () => {
  const valid = await passwordFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  await updatePassword(passwordForm.id, passwordForm.password)
  ElMessage.success('密码修改成功')
  passwordDialogVisible.value = false
}

const deleteUserHandler = async (id) => {
  await ElMessageBox.confirm('确定要删除这个用户吗？', '提示', { type: 'warning' })
  await deleteUser(id)
  ElMessage.success('删除成功')
  fetchUsers()
}

onMounted(() => {
  fetchNews()
  fetchTags()
  fetchCategories()
})
</script>
