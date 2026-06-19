package com.softeem.moviesystemadmin.module.system.controller;

import com.softeem.moviesystemadmin.module.system.entity.SysUserRole;
import com.softeem.moviesystemadmin.module.system.service.ISysUserRoleService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户角色关联 前端控制器
 */
@RestController
@RequestMapping("/system/sysUserRole")
public class SysUserRoleController {

    @Autowired
    private ISysUserRoleService service;

    @GetMapping("/page")
    public Result<Page<SysUserRole>> page(@RequestParam(defaultValue = "1") Integer current,
                                          @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<SysUserRole>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<SysUserRole> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SysUserRole entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody SysUserRole entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }
}
