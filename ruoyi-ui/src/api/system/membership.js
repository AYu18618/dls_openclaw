import request from '@/utils/request'

// 查询会员购买记录列表
export function listMembership(query) {
  return request({
    url: '/system/oc_membership/list',
    method: 'get',
    params: query
  })
}

// 查询会员购买记录详细
export function getMembership(id) {
  return request({
    url: '/system/oc_membership/' + id,
    method: 'get'
  })
}

// 新增会员购买记录
export function addMembership(data) {
  return request({
    url: '/system/oc_membership',
    method: 'post',
    data: data
  })
}

// 修改会员购买记录
export function updateMembership(data) {
  return request({
    url: '/system/oc_membership',
    method: 'put',
    data: data
  })
}

// 删除会员购买记录
export function delMembership(id) {
  return request({
    url: '/system/oc_membership/' + id,
    method: 'delete'
  })
}
