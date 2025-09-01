package com.libruary.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.libruary.entity.Permission;
import com.libruary.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 角色Mapper接口
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {

    /**
     * 根据用户ID查询角色
     */
    @Select("SELECT r.* FROM sys_role r JOIN sys_user u ON r.id = u.role_id WHERE u.id = #{userId}")
    Role findByUserId(@Param("userId") Long userId);

    /**
     * 根据角色ID查询权限
     */
    @Select("SELECT p.* FROM sys_permission p JOIN sys_role_permission rp ON p.id = rp.permission_id WHERE rp.role_id = #{roleId}")
    List<Permission> findPermissionsByRoleId(@Param("roleId") Integer roleId);

}