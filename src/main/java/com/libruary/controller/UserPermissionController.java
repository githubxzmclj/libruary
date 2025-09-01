package com.libruary.controller;

import com.libruary.entity.Role;
import com.libruary.entity.Permission;
import com.libruary.entity.User;
import com.libruary.mapper.UserMapper;
import com.libruary.service.RoleService;
import com.libruary.service.PermissionService;
import com.libruary.service.UserService;
import com.libruary.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用户权限控制器
 * 用于获取当前登录用户的角色和权限信息
 */
@RestController
@RequestMapping("/api/user-permission")
public class UserPermissionController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    /**
     * 获取当前登录用户的角色信息
     */
    @GetMapping("/current-role")
    public ResponseEntity<Role> getCurrentUserRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                // 从username获取userId，假设用户表中有username到userId的映射
                // 这里简化处理，实际应该从用户服务中获取
                Long userId = getUserIdByUsername(username);
                if (userId != null) {
                    Role role = roleService.getRoleByUserId(userId);
                    if (role != null) {
                        return new ResponseEntity<>(role, HttpStatus.OK);
                    }
                }
            }
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    /**
     * 获取当前登录用户的权限列表
     */
    @GetMapping("/current-permissions")
    public ResponseEntity<List<Permission>> getCurrentUserPermissions() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                // 从username获取userId，假设用户表中有username到userId的映射
                Long userId = getUserIdByUsername(username);
                if (userId != null) {
                    List<Permission> permissions = permissionService.getPermissionsByUserId(userId);
                    return new ResponseEntity<>(permissions, HttpStatus.OK);
                }
            }
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    /**
     * 获取当前登录用户的角色和权限信息
     */
    @GetMapping("/current-user-info")
    public ResponseEntity<Map<String, Object>> getCurrentUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails) {
                Map<String, Object> userInfo = new HashMap<>();
                String username = ((UserDetails) principal).getUsername();
                userInfo.put("username", username);
                
                // 获取用户ID
                Long userId = getUserIdByUsername(username);
                if (userId != null) {
                    userInfo.put("userId", userId);
                    
                    // 获取角色信息
                    Role role = roleService.getRoleByUserId(userId);
                    if (role != null) {
                        userInfo.put("role", role);
                        userInfo.put("roleName", role.getRoleName());
                        
                        // 获取权限信息
                        List<Permission> permissions = permissionService.getPermissionsByUserId(userId);
                        userInfo.put("permissions", permissions);
                        
                        // 提取权限代码列表，方便前端快速判断
                        List<String> permissionCodes = permissions.stream()
                                .map(Permission::getPermissionCode)
                                .collect(Collectors.toList());
                        userInfo.put("permissionCodes", permissionCodes);
                    }
                }
                
                return new ResponseEntity<>(userInfo, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    /**
     * 从用户名获取用户ID
     */
    private Long getUserIdByUsername(String username) {
        try {
            // 从用户服务中根据用户名查询用户
            // 直接使用UserServiceImpl中已有的findByUsername方法
            User user = userMapper.findByUsername(username);
            if (user != null) {
                return user.getId();
            }
        } catch (Exception e) {
            // 处理异常
            e.printStackTrace();
        }
        return null;
    }

}