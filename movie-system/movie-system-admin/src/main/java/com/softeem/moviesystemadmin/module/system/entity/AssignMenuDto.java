package com.softeem.moviesystemadmin.module.system.entity;

import lombok.Data;
import java.util.List;

@Data
public class AssignMenuDto {
    private Long roleId;
    private List<Long> menuIds;
}
