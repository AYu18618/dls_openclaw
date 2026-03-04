import request from '@/utils/request'

// 查询用户收藏记录列表
export function listFavorite(query) {
  return request({
    url: '/system/oc_favorite/list',
    method: 'get',
    params: query
  })
}

// 查询用户收藏记录详细
export function getFavorite(userId) {
  return request({
    url: '/system/oc_favorite/' + userId,
    method: 'get'
  })
}

// 新增用户收藏记录
export function addFavorite(data) {
  return request({
    url: '/system/oc_favorite',
    method: 'post',
    data: data
  })
}

// 修改用户收藏记录
export function updateFavorite(data) {
  return request({
    url: '/system/oc_favorite',
    method: 'put',
    data: data
  })
}

// 删除用户收藏记录
export function delFavorite(userId) {
  return request({
    url: '/system/oc_favorite/' + userId,
    method: 'delete'
  })
}
