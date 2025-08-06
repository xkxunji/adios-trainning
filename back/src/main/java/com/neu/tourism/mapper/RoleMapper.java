package com.neu.tourism.mapper;

import com.neu.tourism.entity.Role;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RoleMapper {
    List<Role> batchGetRolesByRoleIds(List<Long> roleIds);
}
