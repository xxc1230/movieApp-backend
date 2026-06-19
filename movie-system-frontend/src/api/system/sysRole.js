import request from '@/utils/request'

export function getPage(params) {
  return request({
    url: '/system/sysRole/page',
    method: 'get',
    params
  })
}

export function getList() {
  return request({
    url: '/system/sysRole/list',
    method: 'get'
  })
}

export function save(data) {
  return request({
    url: '/system/sysRole/save',
    method: 'post',
    data
  })
}

export function update(data) {
  return request({
    url: '/system/sysRole/update',
    method: 'put',
    data
  })
}

export function remove(id) {
  return request({
    url: `/system/sysRole/delete/${id}`,
    method: 'delete'
  })
}

export function getRoleMenus(roleId) {
  return request({
    url: `/system/sysRole/menus/${roleId}`,
    method: 'get'
  })
}

export function assignMenus(data) {
  return request({
    url: '/system/sysRole/assignMenus',
    method: 'post',
    data
  })
}
