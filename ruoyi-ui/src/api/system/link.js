import request from '@/utils/request'

// 查询推广链接记录列表
export function listLink(query) {
  return request({
    url: '/system/oc_link/list',
    method: 'get',
    params: query
  })
}

// 查询推广链接记录详细
export function getLink(id) {
  return request({
    url: '/system/oc_link/' + id,
    method: 'get'
  })
}

// 新增推广链接记录
export function addLink(data) {
  return request({
    url: '/system/oc_link',
    method: 'post',
    data: data
  })
}

// 修改推广链接记录
export function updateLink(data) {
  return request({
    url: '/system/oc_link',
    method: 'put',
    data: data
  })
}

// 删除推广链接记录
export function delLink(id) {
  return request({
    url: '/system/oc_link/' + id,
    method: 'delete'
  })
}
