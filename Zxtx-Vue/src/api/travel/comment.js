import request from '@/utils/request'

export function listComment(query) {
  return request({ url: '/travel/comment/list', method: 'get', params: query })
}

export function getComment(id) {
  return request({ url: '/travel/comment/' + id, method: 'get' })
}

export function delComment(id) {
  return request({ url: '/travel/comment/' + id, method: 'delete' })
}
