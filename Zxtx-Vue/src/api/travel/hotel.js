import request from '@/utils/request'

export function listHotel(query) {
  return request({ url: '/travel/hotel/list', method: 'get', params: query })
}

export function getHotel(id) {
  return request({ url: '/travel/hotel/' + id, method: 'get' })
}

export function addHotel(data) {
  return request({ url: '/travel/hotel', method: 'post', data: data })
}

export function updateHotel(data) {
  return request({ url: '/travel/hotel', method: 'put', data: data })
}

export function delHotel(id) {
  return request({ url: '/travel/hotel/' + id, method: 'delete' })
}
