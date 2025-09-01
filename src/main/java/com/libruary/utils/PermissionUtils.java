package com.libruary.utils;

import com.libruary.entity.User;
import com.libruary.mapper.UserMapper;
import com.libruary.service.PermissionService;
import com.libruary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;

/**
 * 权限工具类，用于检查用户权限
 */
@Component
public class PermissionUtils {

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    /**
     * 检查当前登录用户是否拥有指定权限
     */
    public boolean hasPermission(String permissionCode) {
        try {
            // 获取当前登录用户信息
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if (principal instanceof String && principal.equals("anonymousUser")) {
                // 匿名用户，无权限
                return false;
            }
            
            if (principal instanceof UserDetails) {
                UserDetails userDetails = (UserDetails) principal;
                String username = userDetails.getUsername();
                
                // 从用户名获取用户ID
                User user = userMapper.findByUsername(username);
                
                if (user != null) {
                    return permissionService.hasPermission(user.getId(), permissionCode);
                }
            }
        } catch (Exception e) {
            // 出现异常时，默认返回无权限
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 检查指定用户是否拥有指定权限
     */
    public boolean hasPermission(Long userId, String permissionCode) {
        return permissionService.hasPermission(userId, permissionCode);
    }

    /**
     * 从请求头中提取token
     */
    public String extractTokenFromHeader(HttpServletRequest request) {
        String headerAuth = request.getHeader("Authorization");
        if (!StringUtils.isEmpty(headerAuth) && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7);
        }
        return null;
    }

}