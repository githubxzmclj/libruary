package com.libruary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.libruary.entity.Permission;
import com.libruary.mapper.PermissionMapper;
import com.libruary.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 权限服务实现类
 */
@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Autowired
    private PermissionMapper permissionMapper;

    @Override
    public List<Permission> getPermissionsByUserId(Long userId) {
        return permissionMapper.findPermissionsByUserId(userId);
    }

    @Override
    public boolean hasPermission(Long userId, String permissionCode) {
        return permissionMapper.hasPermission(userId, permissionCode);
    }

}