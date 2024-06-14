import { getRequest, postRequest, postRequestJson } from '@/api/requests'

const api = {
  // 登录
  usernameLogin: '/api/login',
  // 数据库
  database: '/api/database'
}






export async function queryDatabaseList(params: any) {
  return postRequest<any, any>(api.database + '/queryDatabaseList', params)
}

export async function queryDatabaseTable(params: any) {
  return postRequest<any, any>(api.database + '/queryDatabaseTable', params)
}

export async function queryTableInformation(params: any) {
  return postRequest<any, any>(api.database + '/queryTableInformation', params)
}

export async function queryData(params: any) {
  return postRequest<any, any>(api.database + '/queryData', params)
}

export async function queryFieldValuesWithCount(params: any) {
  return getRequest<any, any>(api.database + '/queryFieldValuesWithCount', params)
}

export async function queryDataByImport(params: any) {
  return postRequestJson<any, any>(api.database + '/queryDataByImport', params)
}

export async function saveLog(params: any) {
  return postRequest<any, any>(api.database + '/saveLog', params)
}

export async function queryLogList() {
  return getRequest<any, any>(api.database + '/queryLogList')
}

export async function queryLogById(params: any) {
  return getRequest<any, any>(api.database + '/queryLogById', params)
}