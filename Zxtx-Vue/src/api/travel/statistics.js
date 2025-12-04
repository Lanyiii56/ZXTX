import request from '@/utils/request'

// 获取统计概览
export function getOverview() {
  return request({
    url: '/travel/statistics/overview',
    method: 'get'
  })
}

// 获取各地区景点数量
export function getSpotByRegion() {
  return request({
    url: '/travel/statistics/spot-by-region',
    method: 'get'
  })
}

// 获取评分分布
export function getRatingDistribution() {
  return request({
    url: '/travel/statistics/rating-distribution',
    method: 'get'
  })
}

// 获取热门景点TOP10
export function getTopSpots() {
  return request({
    url: '/travel/statistics/top-spots',
    method: 'get'
  })
}

// 获取最新评论
export function getRecentComments() {
  return request({
    url: '/travel/statistics/recent-comments',
    method: 'get'
  })
}
