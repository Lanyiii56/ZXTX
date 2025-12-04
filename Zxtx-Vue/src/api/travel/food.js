import request from '@/utils/request'

export function listFood(query) {
  return request({ url: '/travel/food/list', method: 'get', params: query })
}

export function getFood(id) {
  return request({ url: '/travel/food/' + id, method: 'get' })
}

export function addFood(data) {
  return request({ url: '/travel/food', method: 'post', data: data })
}

export function updateFood(data) {
  return request({ url: '/travel/food', method: 'put', data: data })
}

export function delFood(id) {
  return request({ url: '/travel/food/' + id, method: 'delete' })
}
