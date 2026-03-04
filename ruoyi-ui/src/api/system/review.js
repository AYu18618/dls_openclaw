import request from '@/utils/request'

// 查询实例评价列表
export function listReview(query) {
  return request({
    url: '/system/oc_review/list',
    method: 'get',
    params: query
  })
}

// 查询实例评价详细
export function getReview(id) {
  return request({
    url: '/system/oc_review/' + id,
    method: 'get'
  })
}

// 新增实例评价
export function addReview(data) {
  return request({
    url: '/system/oc_review',
    method: 'post',
    data: data
  })
}

// 修改实例评价
export function updateReview(data) {
  return request({
    url: '/system/oc_review',
    method: 'put',
    data: data
  })
}

// 删除实例评价
export function delReview(id) {
  return request({
    url: '/system/oc_review/' + id,
    method: 'delete'
  })
}
