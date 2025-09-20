// 定制请求的实例
import axios from "axios";
import { ElMessage } from 'element-plus'
import { useTokenStore } from "@/stores/token.js"; 

// const baseURL = 'http://localhost:8080';
const baseURL = '/api';

const instance = axios.create({baseURL});


// 添加请求拦截器
instance.interceptors.request.use(
    (config)=>{
        // 请求前的回调
        // 添加token
        const tokenStore = useTokenStore();
        // 判断是否有token
        if(tokenStore.token){
            config.headers.Authorization = tokenStore.token;
        }
        return config;
    },
    (err)=>{
        // 请求错误的回调
        Promise.reject(err)
    }
)
// 不能用这种方式添加router
/* import { useRouter } from 'vue-router'
const router = useRouter(); */
import router from '@/router'
// 添加响应拦截器
// 拦截器本身是异步的
instance.interceptors.response.use(
    result=>{
        // 判断业务状态码
        if(result.data.code===0){
            return result.data;
        }
        // 操作失败
        // alert(result.data.meg ? result.data.msg : '服务异常')
        ElMessage.error(result.data.meg ? result.data.msg : '服务异常')
        // 异步操作的状态转换为失败
        return Promise.reject(result.data)
        
    },
    err=>{
        // 如果响应码为401未登录，给出相应提示，并跳转至登录页
        if(err.response.status===401){
            ElMessage.error('请先登录')
            router.push('/login')
        }else{
            // alert('服务异常')
            ElMessage.error('服务异常')
        }
        return Promise.reject(err); // 将异步的状态转换为失败的状态
    });
export default instance;














