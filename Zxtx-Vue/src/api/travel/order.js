import request from '@/utils/request'

export function listOrder(query) {
  return request({ url: '/travel/order/list', method: 'get', params: query })
}

export function getOrder(id) {
  return request({ url: '/travel/order/' + id, method: 'get' })
}

export function updateOrder(data) {
  return request({ url: '/travel/order', method: 'put', data: data })
}

export function delOrder(id) {
  return request({ url: '/travel/order/' + id, method: 'delete' })
}
