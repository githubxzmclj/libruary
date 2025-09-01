package com.libruary.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户信息控制器，提供需要认证才能访问的接口
 */
@RestController
@RequestMapping("/api/userInfo")
public class UserInfoController {
    
    /**
     * 获取当前登录用户的信息
     * 该接口需要有效的JWT token才能访问
     */
    @GetMapping("/current")
    public Map<String, Object> getCurrentUserInfo() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // 从Spring Security上下文中获取当前认证的用户信息
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication != null && authentication.isAuthenticated()) {
                // 获取用户名
                String username = authentication.getName();
                
                response.put("success", true);
                response.put("username", username);
                response.put("message", "成功获取用户信息");
            } else {
                response.put("success", false);
                response.put("message", "用户未认证");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取用户信息失败：" + e.getMessage());
        }
        
        return response;
    }
}