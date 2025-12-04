import request from '@/utils/request'

export function listRegion(query) {
  return request({ url: '/travel/region/list', method: 'get', params: query })
}

export function listAllRegion(query) {
  return request({ url: '/travel/region/listAll', method: 'get', params: query })
}

export function getRegion(id) {
  return request({ url: '/travel/region/' + id, method: 'get' })
}

export function addRegion(data) {
  return request({ url: '/travel/region', method: 'post', data: data })
}

export function updateRegion(data) {
  return request({ url: '/travel/region', method: 'put', data: data })
}

export function delRegion(id) {
  return request({ url: '/travel/region/' + id, method: 'delete' })
}
