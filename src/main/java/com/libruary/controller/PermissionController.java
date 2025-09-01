package com.libruary.controller;

import com.libruary.entity.Permission;
import com.libruary.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限控制器
 */
@RestController
@RequestMapping("/api/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 获取所有权限
     */
    @GetMapping("/list")
    public ResponseEntity<List<Permission>> getAllPermissions() {
        List<Permission> permissions = permissionService.list();
        return new ResponseEntity<>(permissions, HttpStatus.OK);
    }

    /**
     * 根据权限ID获取权限信息
     */
    @GetMapping("/{permissionId}")
    public ResponseEntity<Permission> getPermissionById(@PathVariable Integer permissionId) {
        Permission permission = permissionService.getById(permissionId);
        if (permission != null) {
            return new ResponseEntity<>(permission, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * 根据用户ID获取用户的权限列表
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Permission>> getUserPermissions(@PathVariable Long userId) {
        List<Permission> permissions = permissionService.getPermissionsByUserId(userId);
        return new ResponseEntity<>(permissions, HttpStatus.OK);
    }

    /**
     * 检查用户是否拥有指定权限
     */
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkPermission(@RequestParam Long userId, @RequestParam String permissionCode) {
        boolean hasPermission = permissionService.hasPermission(userId, permissionCode);
        return new ResponseEntity<>(hasPermission, HttpStatus.OK);
    }

    /**
     * 添加权限
     */
    @PostMapping
    public ResponseEntity<Permission> addPermission(@RequestBody Permission permission) {
        boolean saved = permissionService.save(permission);
        if (saved) {
            return new ResponseEntity<>(permission, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 更新权限
     */
    @PutMapping("/{permissionId}")
    public ResponseEntity<Permission> updatePermission(@PathVariable Integer permissionId, @RequestBody Permission permission) {
        permission.setId(permissionId);
        boolean updated = permissionService.updateById(permission);
        if (updated) {
            return new ResponseEntity<>(permission, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 删除权限
     */
    @DeleteMapping("/{permissionId}")
    public ResponseEntity<Void> deletePermission(@PathVariable Integer permissionId) {
        boolean deleted = permissionService.removeById(permissionId);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}