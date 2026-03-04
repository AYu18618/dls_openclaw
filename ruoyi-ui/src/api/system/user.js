import request from '@/utils/request'

// 查询前端业务用户列表
export function listUser(query) {
  return request({
    url: '/system/oc_oc_user/list',
    method: 'get',
    params: query
  })
}

// 查询前端业务用户详细
export function getUser(id) {
  return request({
    url: '/system/oc_oc_user/' + id,
    method: 'get'
  })
}

// 新增前端业务用户
export function addUser(data) {
  return request({
    url: '/system/oc_oc_user',
    method: 'post',
    data: data
  })
}

// 修改前端业务用户
export function updateUser(data) {
  return request({
    url: '/system/oc_oc_user',
    method: 'put',
    data: data
  })
}

// 删除前端业务用户
export function delUser(id) {
  return request({
    url: '/system/oc_oc_user/' + id,
    method: 'delete'
  })
}
