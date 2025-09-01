-- 创建数据库表结构
-- 注意：此脚本适用于Microsoft SQL Server

-- 创建角色表
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='sys_role' AND xtype='U')
BEGIN
    CREATE TABLE sys_role (
        id INT IDENTITY(1,1) PRIMARY KEY,
        role_name NVARCHAR(50) NOT NULL,
        description NVARCHAR(255),
        create_time DATETIME DEFAULT GETDATE(),
        update_time DATETIME DEFAULT GETDATE()
    );
    PRINT '创建角色表 sys_role 成功';
END
ELSE
BEGIN
    PRINT '角色表 sys_role 已存在';
END;

-- 创建权限表
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='sys_permission' AND xtype='U')
BEGIN
    CREATE TABLE sys_permission (
        id INT IDENTITY(1,1) PRIMARY KEY,
        permission_code NVARCHAR(50) NOT NULL,
        permission_name NVARCHAR(50) NOT NULL,
        description NVARCHAR(255),
        create_time DATETIME DEFAULT GETDATE(),
        update_time DATETIME DEFAULT GETDATE()
    );
    PRINT '创建权限表 sys_permission 成功';
END
ELSE
BEGIN
    PRINT '权限表 sys_permission 已存在';
END;

-- 创建角色-权限关联表
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='sys_role_permission' AND xtype='U')
BEGIN
    CREATE TABLE sys_role_permission (
        id INT IDENTITY(1,1) PRIMARY KEY,
        role_id INT NOT NULL,
        permission_id INT NOT NULL,
        FOREIGN KEY (role_id) REFERENCES sys_role(id),
        FOREIGN KEY (permission_id) REFERENCES sys_permission(id),
        UNIQUE (role_id, permission_id)
    );
    PRINT '创建角色-权限关联表 sys_role_permission 成功';
END
ELSE
BEGIN
    PRINT '角色-权限关联表 sys_role_permission 已存在';
END;

-- 检查用户表是否存在role_id字段，如果不存在则添加
IF NOT EXISTS (SELECT * FROM syscolumns WHERE id=object_id('sys_user') AND name='role_id')
BEGIN
    ALTER TABLE sys_user
    ADD role_id INT;
    PRINT '为用户表 sys_user 添加 role_id 字段成功';
END
ELSE
BEGIN
    PRINT '用户表 sys_user 的 role_id 字段已存在';
END;

-- 添加用户表到角色表的外键约束
IF NOT EXISTS (
    SELECT * 
    FROM sys.foreign_keys 
    WHERE name='FK_user_role' 
    AND parent_object_id=object_id('sys_user')
)
BEGIN
    ALTER TABLE sys_user
    ADD CONSTRAINT FK_user_role FOREIGN KEY (role_id) REFERENCES sys_role(id);
    PRINT '添加用户表到角色表的外键约束成功';
END
ELSE
BEGIN
    PRINT '用户表到角色表的外键约束已存在';
END;