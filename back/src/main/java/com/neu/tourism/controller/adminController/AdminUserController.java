package com.neu.tourism.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neu.tourism.dto.UserDTO;
import com.neu.tourism.entity.User;
import com.neu.tourism.mapper.UserMapper;
import com.neu.tourism.service.UserService;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.UserVO;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController {
    @Resource
    private UserService userService;
    @Resource
    private UserMapper userMapper;
    @Resource
    private PasswordEncoder passwordEncoder;

    //查询所有用户
    @GetMapping("/all")
    public R findAllUser() {
        List<User> userList = userService.list();
        return R.success("查询所有用户成功", userList);

    }
    //
    @GetMapping("/{pageNum}/{pageSize}")
    public R page(@PathVariable int pageNum, @PathVariable int pageSize,@RequestParam(value = "userName", required = false) String userName){
        System.out.println("AAAAAAAAAAAAA");
        System.out.println("username::::::"+userName);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        if(userName!=null && !userName.isEmpty()){
            queryWrapper.like("userName", userName);
        }
        IPage<User> page = new Page<>(pageNum,pageSize);
        IPage<User> result = userService.page(page,queryWrapper);
        return R.success("分页查询成功", result);
    }
//已弃用，被分页查询替代
//    @GetMapping("/{userName}")
//    public R findUserByName(@PathVariable String userName) {
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.like("userName", userName);
//        List<User> result = userService.list(queryWrapper);
//        if(result==null){
//            return R.error("用户不存在");
//        }
//        return R.success("查询用户成功", result);
//
//    }

    //添加用户，该模块未导入密码加密
    @PostMapping("/add") 
    public R findUserByName(@RequestBody UserVO userVO) {
        User user = new User();
        user.setUserId(userVO.getUserId());
        user.setUserName(userVO.getUserName());
        user.setAvatarUrl(userVO.getAvatarUrl());
        String encryptedPassword = passwordEncoder.encode(userVO.getPassword());
        user.setPassword(encryptedPassword);
        user.setSex(userVO.getSex());
        user.setEmail(userVO.getEmail());
        user.setPhone(userVO.getPhone());
        user.setProvince(userVO.getProvince());
        user.setRole(userVO.getRole());
        if(userVO.getAgencyId()!=0){
            user.setAgencyId(userVO.getAgencyId());
        }else{
            user.setAgencyId(null);
        }
        boolean result = userService.save(user);
        if(result){
            return R.success("新增用户成功");
        }else{
            return R.error("新增用户失败");
        }

    }
    //修改用户信息，该模块未导入密码加密
    @PostMapping("/update")
    public R updateUser(@RequestBody UserVO userVO) {
        User updateEntity = new User();
        updateEntity.setUserId(userVO.getUserId());
        updateEntity.setUserName(userVO.getUserName());
        updateEntity.setAvatarUrl(userVO.getAvatarUrl());
        String encryptedPassword = passwordEncoder.encode(userVO.getPassword());
        updateEntity.setPassword(encryptedPassword);
        updateEntity.setSex(userVO.getSex());
        updateEntity.setEmail(userVO.getEmail());
        updateEntity.setPhone(userVO.getPhone());
        updateEntity.setProvince(userVO.getProvince());
        updateEntity.setRole(userVO.getRole());
        if(userVO.getAgencyId()!=0){
            updateEntity.setAgencyId(userVO.getAgencyId());
        }else{
            updateEntity.setAgencyId(null);
        }

        boolean result = userService.updateById(updateEntity);
        if(result){
            return R.success("更新用户成功");
        }else{
            return R.error("更新用户失败");
        }

    }
    //根据id删除用户
    @DeleteMapping("/delete/{userId}")
    public R deleteUserById(@PathVariable Long userId) {
        int row = userMapper.deleteById(userId);
        if(row > 0){
            return R.success("删除用户成功");
        }else{
            return R.error("删除用户失败");
        }

    }
}
