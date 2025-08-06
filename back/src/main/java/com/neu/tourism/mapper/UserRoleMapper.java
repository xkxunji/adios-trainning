package com.neu.tourism.mapper;

import com.neu.tourism.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface UserRoleMapper {
    List<UserRole> getUserRolesByUserId(Long userId);
}
