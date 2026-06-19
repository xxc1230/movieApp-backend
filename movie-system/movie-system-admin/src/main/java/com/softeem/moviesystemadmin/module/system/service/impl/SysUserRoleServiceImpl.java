package com.softeem.moviesystemadmin.module.system.service.impl;

import com.softeem.moviesystemadmin.module.system.entity.SysUserRole;
import com.softeem.moviesystemadmin.module.system.mapper.SysUserRoleMapper;
import com.softeem.moviesystemadmin.module.system.service.ISysUserRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 用户角色关联 服务实现类
 */
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements ISysUserRoleService {
}
