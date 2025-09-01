package com.libruary.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.libruary.entity.User;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {
    
    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 用户信息，如果登录失败则返回null
     */
    User login(String username, String password);
}