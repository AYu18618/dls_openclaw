import request from '@/utils/request'

// 查询实例与标签关联列表
export function listTag(query) {
  return request({
    url: '/system/oc_tag/list',
    method: 'get',
    params: query
  })
}

// 查询实例与标签关联详细
export function getTag(instanceId) {
  return request({
    url: '/system/oc_tag/' + instanceId,
    method: 'get'
  })
}

// 新增实例与标签关联
export function addTag(data) {
  return request({
    url: '/system/oc_tag',
    method: 'post',
    data: data
  })
}

// 修改实例与标签关联
export function updateTag(data) {
  return request({
    url: '/system/oc_tag',
    method: 'put',
    data: data
  })
}

// 删除实例与标签关联
export function delTag(instanceId) {
  return request({
    url: '/system/oc_tag/' + instanceId,
    method: 'delete'
  })
}
