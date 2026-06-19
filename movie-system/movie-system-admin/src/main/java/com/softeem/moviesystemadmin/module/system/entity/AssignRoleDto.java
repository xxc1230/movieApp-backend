package com.softeem.moviesystemadmin.module.system.entity;

import lombok.Data;
import java.util.List;

@Data
public class AssignRoleDto {
    private Long userId;
    private List<Long> roleIds;
}
