import request from '@/utils/request'

// 查询创作者提现记录列表
export function listWithdrawal(query) {
  return request({
    url: '/system/oc_withdrawal/list',
    method: 'get',
    params: query
  })
}

// 查询创作者提现记录详细
export function getWithdrawal(id) {
  return request({
    url: '/system/oc_withdrawal/' + id,
    method: 'get'
  })
}

// 新增创作者提现记录
export function addWithdrawal(data) {
  return request({
    url: '/system/oc_withdrawal',
    method: 'post',
    data: data
  })
}

// 修改创作者提现记录
export function updateWithdrawal(data) {
  return request({
    url: '/system/oc_withdrawal',
    method: 'put',
    data: data
  })
}

// 删除创作者提现记录
export function delWithdrawal(id) {
  return request({
    url: '/system/oc_withdrawal/' + id,
    method: 'delete'
  })
}
