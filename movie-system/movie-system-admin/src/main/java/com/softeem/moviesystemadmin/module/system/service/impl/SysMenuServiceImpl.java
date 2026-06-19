package com.softeem.moviesystemadmin.module.system.service.impl;

import com.softeem.moviesystemadmin.module.system.entity.SysMenu;
import com.softeem.moviesystemadmin.module.system.mapper.SysMenuMapper;
import com.softeem.moviesystemadmin.module.system.service.ISysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 菜单权限 服务实现类
 */
@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {
}
