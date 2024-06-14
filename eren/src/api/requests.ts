import axios from 'axios'

// 创建 axios 实例
const request = axios.create({
    // API 请求的默认前缀
    baseURL: '',
    timeout: 360000
})

export async function getRequest<T = any, R = any>(url: string, params?: any) {
    return request.get<T, R>(url, {
        params: params,
        headers: {
            'Content-Type': 'application/json;charset=UTF-8',
        }
    })
}

export async function postRequest<T = any, R = any>(url: string, params: any) {
    return request.post<T, R>(url, JSON.stringify(params), {
        headers: {
            'Content-Type': 'application/json;charset=UTF-8',
        }
    })
}

export async function postRequestJson<T = any, R = any>(url: string, params: any) {
    return request.post<T, R>(url, params, {
        headers: {
            'Content-Type': 'application/json;charset=UTF-8',
        }
    })
}

// 响应拦截器
request.interceptors.response.use((response: any) => {
        return response
    },
    (error: any) => {
        // 请求失败的处理
        return Promise.reject(error)
    }
)
