import request from '@/utils/request'

export function listFollow(query) {
  return request({ url: '/travel/follow/list', method: 'get', params: query })
}

export function getFollow(id) {
  return request({ url: '/travel/follow/' + id, method: 'get' })
}

export function delFollow(id) {
  return request({ url: '/travel/follow/' + id, method: 'delete' })
}
