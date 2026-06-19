package com.softeem.moviesystemadmin.module.system.controller;

import com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu;
import com.softeem.moviesystemadmin.module.system.service.ISysRoleMenuService;
import com.softeem.moviesystemadmin.common.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 角色菜单关联 前端控制器
 */
@RestController
@RequestMapping("/system/sysRoleMenu")
public class SysRoleMenuController {
    @Autowired
    private ISysRoleMenuService service;

    @GetMapping("/list")
    public Result<List<SysRoleMenu>> list() {
        return Result.success(service.list());
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SysRoleMenu entity) {
        return Result.success(service.save(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }
}
