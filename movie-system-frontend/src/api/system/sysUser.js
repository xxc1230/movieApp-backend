import request from '@/utils/request'

export function getPage(params) {
  return request({
    url: '/system/sysUser/page',
    method: 'get',
    params
  })
}

export function save(data) {
  return request({
    url: '/system/sysUser/save',
    method: 'post',
    data
  })
}

export function update(data) {
  return request({
    url: '/system/sysUser/update',
    method: 'put',
    data
  })
}

export function remove(id) {
  return request({
    url: `/system/sysUser/delete/${id}`,
    method: 'delete'
  })
}

export function getUserRoles(userId) {
  return request({
    url: `/system/sysUser/roles/${userId}`,
    method: 'get'
  })
}

export function assignRoles(data) {
  return request({
    url: '/system/sysUser/assignRoles',
    method: 'post',
    data
  })
}
