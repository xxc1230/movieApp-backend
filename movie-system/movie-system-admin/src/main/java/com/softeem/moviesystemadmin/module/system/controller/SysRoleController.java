package com.softeem.moviesystemadmin.module.system.controller;

import com.softeem.moviesystemadmin.module.system.entity.SysRole;
import com.softeem.moviesystemadmin.module.system.service.ISysRoleService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色表 前端控制器
 */
@RestController
@RequestMapping("/system/sysRole")
public class SysRoleController {

    @Autowired
    private ISysRoleService service;

    @GetMapping("/page")
    public Result<Page<SysRole>> page(@RequestParam(defaultValue = "1") Integer current,
                                      @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<SysRole>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<SysRole> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SysRole entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody SysRole entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }

    @Autowired
    private com.softeem.moviesystemadmin.module.system.service.ISysRoleMenuService sysRoleMenuService;

    @GetMapping("/menus/{roleId}")
    public Result<List<Long>> getRoleMenus(@PathVariable Long roleId) {
        List<Long> menuIds = sysRoleMenuService.list(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu>()
                        .eq("role_id", roleId)
        ).stream().map(com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu::getMenuId).toList();
        return Result.success(menuIds);
    }

    @PostMapping("/assignMenus")
    public Result<Boolean> assignMenus(@RequestBody com.softeem.moviesystemadmin.module.system.entity.AssignMenuDto dto) {
        // 先删除原来的
        sysRoleMenuService.remove(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu>()
                .eq("role_id", dto.getRoleId()));
        // 再插入新的
        if (dto.getMenuIds() != null && !dto.getMenuIds().isEmpty()) {
            List<com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu> list = dto.getMenuIds().stream().map(menuId -> {
                com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu rm = new com.softeem.moviesystemadmin.module.system.entity.SysRoleMenu();
                rm.setRoleId(dto.getRoleId());
                rm.setMenuId(menuId);
                return rm;
            }).toList();
            sysRoleMenuService.saveBatch(list);
        }
        return Result.success(true);
    }
}
