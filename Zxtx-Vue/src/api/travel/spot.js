import request from '@/utils/request'

export function listSpot(query) {
  return request({ url: '/travel/spot/list', method: 'get', params: query })
}

export function getSpot(id) {
  return request({ url: '/travel/spot/' + id, method: 'get' })
}

export function addSpot(data) {
  return request({ url: '/travel/spot', method: 'post', data: data })
}

export function updateSpot(data) {
  return request({ url: '/travel/spot', method: 'put', data: data })
}

export function delSpot(id) {
  return request({ url: '/travel/spot/' + id, method: 'delete' })
}
