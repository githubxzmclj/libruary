package com.libruary.controller;

import com.libruary.entity.Role;
import com.libruary.entity.Permission;
import com.libruary.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 角色控制器
 */
@RestController
@RequestMapping("/api/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 获取所有角色
     */
    @GetMapping("/list")
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = roleService.list();
        return new ResponseEntity<>(roles, HttpStatus.OK);
    }

    /**
     * 根据角色ID获取角色信息
     */
    @GetMapping("/{roleId}")
    public ResponseEntity<Role> getRoleById(@PathVariable Integer roleId) {
        Role role = roleService.getById(roleId);
        if (role != null) {
            return new ResponseEntity<>(role, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * 根据用户ID获取用户角色
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<Role> getRoleByUserId(@PathVariable Long userId) {
        Role role = roleService.getRoleByUserId(userId);
        if (role != null) {
            return new ResponseEntity<>(role, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * 获取角色的权限列表
     */
    @GetMapping("/{roleId}/permissions")
    public ResponseEntity<List<Permission>> getRolePermissions(@PathVariable Integer roleId) {
        List<Permission> permissions = roleService.getPermissionsByRoleId(roleId);
        return new ResponseEntity<>(permissions, HttpStatus.OK);
    }

    /**
     * 添加角色
     */
    @PostMapping
    public ResponseEntity<Role> addRole(@RequestBody Role role) {
        boolean saved = roleService.save(role);
        if (saved) {
            return new ResponseEntity<>(role, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 更新角色
     */
    @PutMapping("/{roleId}")
    public ResponseEntity<Role> updateRole(@PathVariable Integer roleId, @RequestBody Role role) {
        role.setId(roleId);
        boolean updated = roleService.updateById(role);
        if (updated) {
            return new ResponseEntity<>(role, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/{roleId}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer roleId) {
        boolean deleted = roleService.removeById(roleId);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}