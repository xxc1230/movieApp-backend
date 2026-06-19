import request from '@/utils/request'

export function getPage(params) {
  return request({
    url: '/movie/movie/page',
    method: 'get',
    params
  })
}

export function getList() {
  return request({
    url: '/movie/movie/list',
    method: 'get'
  })
}

export function save(data) {
  return request({
    url: '/movie/movie/save',
    method: 'post',
    data
  })
}

export function update(data) {
  return request({
    url: '/movie/movie/update',
    method: 'put',
    data
  })
}

export function remove(id) {
  return request({
    url: `/movie/movie/delete/${id}`,
    method: 'delete'
  })
}
