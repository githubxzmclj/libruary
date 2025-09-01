package com.libruary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.libruary.entity.User;
import com.libruary.mapper.UserMapper;
import com.libruary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User login(String username, String password) {
        // 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        
        // 由于当前数据库中存储的是明文密码，为了兼容现有数据，我们使用两种方式验证
        // 在实际生产环境中，应该统一使用加密密码
        if (user != null && (password.equals(user.getPassword()) || passwordEncoder.matches(password, user.getPassword()))) {
            // 登录成功
            return user;
        }
        return null;
    }
}