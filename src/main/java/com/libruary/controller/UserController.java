package com.libruary.controller;

import com.libruary.entity.User;
import com.libruary.service.UserService;
import com.libruary.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 用户登录接口
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginForm) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String username = loginForm.get("username");
            String password = loginForm.get("password");
            
            if (username == null || password == null) {
                response.put("success", false);
                response.put("message", "用户名或密码不能为空");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            User user = userService.login(username, password);
            
            if (user != null) {
                // 登录成功
                response.put("success", true);
                response.put("message", "登录成功");
                
                // 构建用户信息（不包含敏感信息）
                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("id", user.getId());
                userInfo.put("username", user.getUsername());
                userInfo.put("nickname", user.getNickname());
                userInfo.put("roleId", user.getRoleId());
                
                response.put("user", userInfo);
                
                // 使用JWT工具类生成真实的token
                String token = jwtUtils.generateToken(
                    user.getUsername(),
                    user.getId(),
                    user.getRoleId(),
                    user.getNickname()
                );
                response.put("token", token);
                
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                // 登录失败
                response.put("success", false);
                response.put("message", "用户名或密码错误");
                return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
            }
        } catch (Exception e) {
            System.out.println("=============");
            System.out.println(e);
            System.out.println("=============");
            response.put("success", false);
            response.put("message", "服务器内部错误：" + e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}