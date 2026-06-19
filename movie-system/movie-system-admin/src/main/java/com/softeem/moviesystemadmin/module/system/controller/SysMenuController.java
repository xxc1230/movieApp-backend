package com.softeem.moviesystemadmin.module.system.controller;

import com.softeem.moviesystemadmin.module.system.entity.SysMenu;
import com.softeem.moviesystemadmin.module.system.service.ISysMenuService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单权限 前端控制器
 */
@RestController
@RequestMapping("/system/sysMenu")
public class SysMenuController {

    @Autowired
    private ISysMenuService service;

    @GetMapping("/page")
    public Result<Page<SysMenu>> page(@RequestParam(defaultValue = "1") Integer current,
                                      @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<SysMenu>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<SysMenu> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SysMenu entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody SysMenu entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }
}
