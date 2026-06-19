import request from '@/utils/request'

export function getPage(params) {
  return request({
    url: '/system/sysMenu/page',
    method: 'get',
    params
  })
}

export function getList() {
  return request({
    url: '/system/sysMenu/list',
    method: 'get'
  })
}

export function save(data) {
  return request({
    url: '/system/sysMenu/save',
    method: 'post',
    data
  })
}

export function update(data) {
  return request({
    url: '/system/sysMenu/update',
    method: 'put',
    data
  })
}

export function remove(id) {
  return request({
    url: `/system/sysMenu/delete/${id}`,
    method: 'delete'
  })
}
