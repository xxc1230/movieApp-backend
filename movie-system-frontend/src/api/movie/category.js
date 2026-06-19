import request from '@/utils/request'

export function getPage(params) {
  return request({
    url: '/movie/movieCategory/page',
    method: 'get',
    params
  })
}

export function getList() {
  return request({
    url: '/movie/movieCategory/list',
    method: 'get'
  })
}

export function save(data) {
  return request({
    url: '/movie/movieCategory/save',
    method: 'post',
    data
  })
}

export function update(data) {
  return request({
    url: '/movie/movieCategory/update',
    method: 'put',
    data
  })
}

export function remove(id) {
  return request({
    url: `/movie/movieCategory/delete/${id}`,
    method: 'delete'
  })
}
