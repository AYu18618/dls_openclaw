import request from '@/utils/request'

// 查询实例信息列表
export function listInstance(query) {
  return request({
    url: '/system/oc_instance/list',
    method: 'get',
    params: query
  })
}

// 查询实例信息详细
export function getInstance(id) {
  return request({
    url: '/system/oc_instance/' + id,
    method: 'get'
  })
}

// 新增实例信息
export function addInstance(data) {
  return request({
    url: '/system/oc_instance',
    method: 'post',
    data: data
  })
}

// 修改实例信息
export function updateInstance(data) {
  return request({
    url: '/system/oc_instance',
    method: 'put',
    data: data
  })
}

// 删除实例信息
export function delInstance(id) {
  return request({
    url: '/system/oc_instance/' + id,
    method: 'delete'
  })
}
