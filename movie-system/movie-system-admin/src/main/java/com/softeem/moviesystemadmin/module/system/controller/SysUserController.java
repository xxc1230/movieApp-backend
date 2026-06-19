package com.softeem.moviesystemadmin.module.system.controller;

import com.softeem.moviesystemadmin.module.system.entity.SysUser;
import com.softeem.moviesystemadmin.module.system.service.ISysUserService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 后台管理员 前端控制器
 */
@RestController
@RequestMapping("/system/sysUser")
public class SysUserController {

    @Autowired
    private ISysUserService service;

    @GetMapping("/page")
    public Result<Page<SysUser>> page(@RequestParam(defaultValue = "1") Integer current,
                                      @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<SysUser>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<SysUser> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SysUser entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody SysUser entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }

    @Autowired
    private com.softeem.moviesystemadmin.module.system.service.ISysUserRoleService sysUserRoleService;

    @GetMapping("/roles/{userId}")
    public Result<List<Long>> getUserRoles(@PathVariable Long userId) {
        List<Long> roleIds = sysUserRoleService.list(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.softeem.moviesystemadmin.module.system.entity.SysUserRole>()
                        .eq("user_id", userId)
        ).stream().map(com.softeem.moviesystemadmin.module.system.entity.SysUserRole::getRoleId).toList();
        return Result.success(roleIds);
    }

    @PostMapping("/assignRoles")
    public Result<Boolean> assignRoles(@RequestBody com.softeem.moviesystemadmin.module.system.entity.AssignRoleDto dto) {
        sysUserRoleService.remove(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.softeem.moviesystemadmin.module.system.entity.SysUserRole>()
                .eq("user_id", dto.getUserId()));

        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            List<com.softeem.moviesystemadmin.module.system.entity.SysUserRole> list = dto.getRoleIds().stream().map(roleId -> {
                com.softeem.moviesystemadmin.module.system.entity.SysUserRole ur = new com.softeem.moviesystemadmin.module.system.entity.SysUserRole();
                ur.setUserId(dto.getUserId());
                ur.setRoleId(roleId);
                return ur;
            }).toList();
            sysUserRoleService.saveBatch(list);
        }
        return Result.success(true);
    }
}
