import request from '@/utils/request'

export function listItinerary(query) {
  return request({ url: '/travel/itinerary/list', method: 'get', params: query })
}

export function getItinerary(id) {
  return request({ url: '/travel/itinerary/' + id, method: 'get' })
}

export function updateItinerary(data) {
  return request({ url: '/travel/itinerary', method: 'put', data: data })
}

export function delItinerary(id) {
  return request({ url: '/travel/itinerary/' + id, method: 'delete' })
}
