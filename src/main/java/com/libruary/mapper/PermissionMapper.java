package com.libruary.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.libruary.entity.Permission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 权限Mapper接口
 */
@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {

    /**
     * 根据用户ID查询权限列表
     */
    @Select("SELECT p.* FROM sys_permission p JOIN sys_role_permission rp ON p.id = rp.permission_id JOIN sys_role r ON rp.role_id = r.id JOIN sys_user u ON r.id = u.role_id WHERE u.id = #{userId}")
    List<Permission> findPermissionsByUserId(@Param("userId") Long userId);

    /**
     * 检查用户是否拥有指定权限
     */
    @Select("SELECT COUNT(1) > 0 FROM sys_permission p JOIN sys_role_permission rp ON p.id = rp.permission_id JOIN sys_role r ON rp.role_id = r.id JOIN sys_user u ON r.id = u.role_id WHERE u.id = #{userId} AND p.permission_code = #{permissionCode}")
    boolean hasPermission(@Param("userId") Long userId, @Param("permissionCode") String permissionCode);

}