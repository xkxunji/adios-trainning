package com.neu.tourism.mapper;

import com.neu.tourism.entity.RolePermission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RolePermissionMapper {
    List<RolePermission> getRolePermissionsByRoleIds(List<Long> roleIds);
}
