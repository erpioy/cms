import { createApp } from 'vue'
import ElementPlus from 'element-plus' // 导入依赖
import 'element-plus/dist/index.css'  // 样式
import App from './App.vue'
import '@/assets/main.scss'
import router from '@/router'
import { createPinia } from 'pinia'
import { createPersistedState } from 'pinia-plugin-persistedstate'
import locale from 'element-plus/dist/locale/zh-cn.js'

const app = createApp(App)
const pinia = createPinia()
const persist = createPersistedState()

app.use(pinia)
pinia.use(persist)
app.use(router)
app.use(ElementPlus,{locale})
app.mount('#app')