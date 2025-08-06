package com.neu.tourism.springsecurity;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.neu.tourism.entity.*;
import com.neu.tourism.mapper.*;
import jakarta.annotation.Resource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Resource
    UserMapper userMapper;
    @Resource
    private UserRoleMapper userRoleMapper;
    @Resource
    private RoleMapper roleMapper;
    @Resource
    private RolePermissionMapper rolePermissionMapper;
    @Resource
    private PermissionMapper permissionMapper;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.getUserByName(username);
        if(Objects.isNull(user)){
            throw new UsernameNotFoundException(username);
        }
        /*
         * 不为空说明数据库中存在,将信息送到SpringSecurity上下文中
         * 参考InMemoryUserDetailsManager类中的loadUserByUsername方法逻辑
         */
        List<UserRole> userRoles = userRoleMapper.getUserRolesByUserId(user.getUserId());
        //角色名称列表
        List<String> roleNames = new ArrayList<>();
        //权限名称列表
        List<String> permissionNames = new ArrayList<>();
        if(!CollectionUtils.isEmpty(userRoles)){
            List<Long> roleIds = userRoles.stream().map(UserRole::getRoleId).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(roleIds)){
                //查询角色信息
                List<Role> roles = roleMapper.batchGetRolesByRoleIds(roleIds);
                if (!CollectionUtils.isEmpty(roles)){
                    List<String> roleNameList = roles.stream().map(Role::getRoleName).collect(Collectors.toList());
                    roleNames.addAll(roleNameList);
                }
                //查询权限
                List<RolePermission> rolePermissions = rolePermissionMapper.getRolePermissionsByRoleIds(roleIds);
                if (!CollectionUtils.isEmpty(rolePermissions)){
                    List<Long> permissionIdList = rolePermissions.stream().map(RolePermission::getPermissionId).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(permissionIdList)){
                        List<Permission> permissions = permissionMapper.batchGetPermissionsByPermissionIds(permissionIdList);
                        if (!CollectionUtils.isEmpty(permissions)){
                            List<String> permissionNameList = permissions.stream().map(Permission::getPermissionName).collect(Collectors.toList());
                            if (!CollectionUtils.isEmpty(permissionNameList)){
                                permissionNames.addAll(permissionNameList);
                            }
                        }
                    }
                }
            }
        }
        return new LoginUserDetails(user,roleNames,permissionNames);
    }
}
