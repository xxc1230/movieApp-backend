package com.softeem.moviesystemadmin.module.system.service.impl;

import com.softeem.moviesystemadmin.module.system.entity.SysUser;
import com.softeem.moviesystemadmin.module.system.mapper.SysUserMapper;
import com.softeem.moviesystemadmin.module.system.service.ISysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 后台管理员 服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {
}
