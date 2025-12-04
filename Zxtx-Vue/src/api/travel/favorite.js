import request from '@/utils/request'

export function listFavorite(query) {
  return request({ url: '/travel/favorite/list', method: 'get', params: query })
}

export function getFavorite(id) {
  return request({ url: '/travel/favorite/' + id, method: 'get' })
}

export function delFavorite(id) {
  return request({ url: '/travel/favorite/' + id, method: 'delete' })
}
