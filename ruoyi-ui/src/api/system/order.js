import request from '@/utils/request'

// 查询交易订单列表
export function listOrder(query) {
  return request({
    url: '/system/oc_order/list',
    method: 'get',
    params: query
  })
}

// 查询交易订单详细
export function getOrder(id) {
  return request({
    url: '/system/oc_order/' + id,
    method: 'get'
  })
}

// 新增交易订单
export function addOrder(data) {
  return request({
    url: '/system/oc_order',
    method: 'post',
    data: data
  })
}

// 修改交易订单
export function updateOrder(data) {
  return request({
    url: '/system/oc_order',
    method: 'put',
    data: data
  })
}

// 删除交易订单
export function delOrder(id) {
  return request({
    url: '/system/oc_order/' + id,
    method: 'delete'
  })
}
