package com.libruary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.libruary.entity.Role;
import com.libruary.entity.Permission;
import com.libruary.mapper.RoleMapper;
import com.libruary.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 角色服务实现类
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public Role getRoleByUserId(Long userId) {
        return roleMapper.findByUserId(userId);
    }

    @Override
    public List<Permission> getPermissionsByRoleId(Integer roleId) {
        return roleMapper.findPermissionsByRoleId(roleId);
    }

}