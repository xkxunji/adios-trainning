package com.neu.tourism.mapper;

import com.neu.tourism.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PermissionMapper {
    List<Permission> batchGetPermissionsByPermissionIds(List<Long> permissionIds);
}
