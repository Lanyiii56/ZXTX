import request from '@/utils/request'

export function listMessage(query) {
  return request({ url: '/travel/message/list', method: 'get', params: query })
}

export function getMessage(id) {
  return request({ url: '/travel/message/' + id, method: 'get' })
}

export function delMessage(id) {
  return request({ url: '/travel/message/' + id, method: 'delete' })
}
