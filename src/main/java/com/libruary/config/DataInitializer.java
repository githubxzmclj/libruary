package com.libruary.config;

import com.libruary.entity.Role;
import com.libruary.entity.Permission;
import com.libruary.entity.User;
import com.libruary.entity.RolePermission;
import com.libruary.service.RoleService;
import com.libruary.service.PermissionService;
import com.libruary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 数据初始化类，用于在应用启动时初始化角色、权限和测试用户数据
 */
@Component
public class DataInitializer implements ApplicationRunner {

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 初始化权限
        initPermissions();
        
        // 初始化角色
        initRoles();
        
        // 初始化角色-权限关联
        initRolePermissions();
        
        // 初始化测试用户
        initTestUsers();
    }

    /**
     * 初始化权限数据
     */
    private void initPermissions() {
        // 检查是否已存在权限数据
        if (permissionService.count() == 0) {
            List<Permission> permissions = new ArrayList<>();
            
            // 图书管理权限
            permissions.add(createPermission("BOOK_MANAGE", "图书管理", "管理图书信息"));
            permissions.add(createPermission("BOOK_ADD", "添加图书", "添加新图书"));
            permissions.add(createPermission("BOOK_EDIT", "编辑图书", "编辑图书信息"));
            permissions.add(createPermission("BOOK_DELETE", "删除图书", "删除图书"));
            permissions.add(createPermission("BOOK_VIEW", "查看图书", "查看图书信息"));
            
            // 用户管理权限
            permissions.add(createPermission("USER_MANAGE", "用户管理", "管理用户信息"));
            permissions.add(createPermission("USER_ADD", "添加用户", "添加新用户"));
            permissions.add(createPermission("USER_EDIT", "编辑用户", "编辑用户信息"));
            permissions.add(createPermission("USER_DELETE", "删除用户", "删除用户"));
            permissions.add(createPermission("USER_VIEW", "查看用户", "查看用户信息"));
            
            // 借阅管理权限
            permissions.add(createPermission("BORROW_MANAGE", "借阅管理", "管理图书借阅"));
            permissions.add(createPermission("BORROW_BOOK", "借阅图书", "办理图书借阅"));
            permissions.add(createPermission("RETURN_BOOK", "归还图书", "办理图书归还"));
            permissions.add(createPermission("BORROW_HISTORY", "借阅历史", "查看借阅历史"));
            
            // 供应商管理权限
            permissions.add(createPermission("SUPPLIER_MANAGE", "供应商管理", "管理供应商信息"));
            permissions.add(createPermission("SUPPLIER_ADD", "添加供应商", "添加新供应商"));
            permissions.add(createPermission("SUPPLIER_EDIT", "编辑供应商", "编辑供应商信息"));
            
            // 编目管理权限
            permissions.add(createPermission("CATALOG_MANAGE", "编目管理", "管理图书编目"));
            permissions.add(createPermission("CATALOG_ADD", "添加编目", "添加图书编目"));
            permissions.add(createPermission("CATALOG_EDIT", "编辑编目", "编辑图书编目"));
            
            // 读者权限
            permissions.add(createPermission("READER_VIEW_BOOK", "读者查看图书", "读者查看图书信息"));
            permissions.add(createPermission("READER_BORROW", "读者借阅", "读者申请借阅"));
            permissions.add(createPermission("READER_RETURN", "读者归还", "读者申请归还"));
            permissions.add(createPermission("READER_HISTORY", "读者历史", "读者查看自己的借阅历史"));
            
            // 保存权限数据（使用单个保存而非批量，避免SQL Server获取生成键的问题）
            for (Permission permission : permissions) {
                permissionService.save(permission);
            }
            System.out.println("初始化权限数据完成，共创建" + permissions.size() + "个权限");
        }
    }

    /**
     * 初始化角色数据
     */
    private void initRoles() {
        // 检查是否已存在角色数据
        if (roleService.count() == 0) {
            // 创建角色
            Role supplierRole = createRole("图书馆供应商", "负责图书供应和供应商管理");
            Role catalogerRole = createRole("图书馆图书编目员", "负责图书编目和分类");
            Role circulationRole = createRole("图书馆借阅部员工", "负责图书借阅和归还管理");
            Role readerRole = createRole("读者", "普通借阅用户");
            
            // 保存角色（使用单个保存而非批量，避免SQL Server获取生成键的问题）
            roleService.save(supplierRole);
            roleService.save(catalogerRole);
            roleService.save(circulationRole);
            roleService.save(readerRole);
            
            System.out.println("初始化角色数据完成，共创建4个角色");
        }
    }
    
    /**
     * 初始化角色-权限关联数据
     */
    private void initRolePermissions() {
        // 检查是否已存在角色-权限关联数据
        // 这里简化处理，假设如果有权限表和角色表中有数据但关联表为空，则进行初始化
        if (permissionService.count() > 0 && roleService.count() > 0) {
            // 查询所有角色
            List<Role> roles = roleService.list();
            // 查询所有权限
            List<Permission> permissions = permissionService.list();
            
            System.out.println("\n请在数据库中执行以下SQL语句来初始化角色-权限关联数据：\n");
            
            // 为每个角色分配相应的权限
            for (Role role : roles) {
                List<Integer> permissionIds = new ArrayList<>();
                
                // 根据角色名称分配不同的权限
                if ("图书馆供应商".equals(role.getRoleName())) {
                    // 供应商角色：图书管理、供应商管理相关权限
                    permissionIds.addAll(getPermissionIdsByCodes(permissions, 
                            "BOOK_MANAGE", "BOOK_ADD", "BOOK_EDIT", "BOOK_VIEW",
                            "SUPPLIER_MANAGE", "SUPPLIER_ADD", "SUPPLIER_EDIT"));
                } else if ("图书馆图书编目员".equals(role.getRoleName())) {
                    // 编目员角色：图书管理、编目管理相关权限
                    permissionIds.addAll(getPermissionIdsByCodes(permissions, 
                            "BOOK_MANAGE", "BOOK_ADD", "BOOK_EDIT", "BOOK_VIEW",
                            "CATALOG_MANAGE", "CATALOG_ADD", "CATALOG_EDIT"));
                } else if ("图书馆借阅部员工".equals(role.getRoleName())) {
                    // 借阅部员工角色：图书管理、借阅管理、用户管理相关权限
                    permissionIds.addAll(getPermissionIdsByCodes(permissions, 
                            "BOOK_MANAGE", "BOOK_VIEW",
                            "BORROW_MANAGE", "BORROW_BOOK", "RETURN_BOOK", "BORROW_HISTORY",
                            "USER_MANAGE", "USER_VIEW"));
                } else if ("读者".equals(role.getRoleName())) {
                    // 读者角色：基础的读者权限
                    permissionIds.addAll(getPermissionIdsByCodes(permissions, 
                            "READER_VIEW_BOOK", "READER_BORROW", "READER_RETURN", "READER_HISTORY"));
                }
                
                // 输出角色-权限关联的SQL语句
                if (!permissionIds.isEmpty()) {
                    System.out.println("-- 为角色'" + role.getRoleName() + "'分配权限");
                    for (Integer permissionId : permissionIds) {
                        System.out.println("INSERT INTO sys_role_permission (role_id, permission_id) VALUES (" + role.getId() + ", " + permissionId + ");");
                    }
                    System.out.println();
                }
            }
            
            System.out.println("角色-权限关联SQL语句生成完成，请在数据库中执行上述SQL语句");
        }
    }
    
    /**
     * 根据权限代码列表获取权限ID列表
     */
    private List<Integer> getPermissionIdsByCodes(List<Permission> permissions, String... codes) {
        List<Integer> permissionIds = new ArrayList<>();
        for (Permission permission : permissions) {
            for (String code : codes) {
                if (code.equals(permission.getPermissionCode())) {
                    permissionIds.add(permission.getId());
                    break;
                }
            }
        }
        return permissionIds;
    }

    /**
     * 初始化测试用户数据
     */
    private void initTestUsers() {
        // 检查是否已存在用户数据
        if (userService.count() == 0) {
            // 创建测试用户
            List<User> users = new ArrayList<>();
            
            // 图书馆供应商用户
            users.add(createUser("supplier", "123456", "供应商用户", "supplier@example.com", "13800138001", 1));
            
            // 图书馆图书编目员用户
            users.add(createUser("cataloger", "123456", "编目员用户", "cataloger@example.com", "13800138002", 2));
            
            // 图书馆借阅部员工用户
            users.add(createUser("circulation", "123456", "借阅部用户", "circulation@example.com", "13800138003", 3));
            
            // 读者用户
            users.add(createUser("reader", "123456", "读者用户", "reader@example.com", "13800138004", 4));
            
            // 保存用户（使用单个保存而非批量，避免SQL Server获取生成键的问题）
            for (User user : users) {
                userService.save(user);
            }
            
            System.out.println("初始化测试用户数据完成，共创建4个用户");
        }
    }

    /**
     * 创建权限对象
     */
    private Permission createPermission(String permissionCode, String permissionName, String description) {
        Permission permission = new Permission();
        permission.setPermissionCode(permissionCode);
        permission.setPermissionName(permissionName);
        permission.setDescription(description);
        return permission;
    }

    /**
     * 创建角色对象
     */
    private Role createRole(String roleName, String description) {
        Role role = new Role();
        role.setRoleName(roleName);
        role.setDescription(description);
        return role;
    }

    /**
     * 创建用户对象
     */
    private User createUser(String username, String password, String nickname, String email, String phone, Integer roleId) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // 加密密码
        user.setNickname(nickname);
        user.setEmail(email);
        user.setPhone(phone);
        user.setRoleId(roleId);
        user.setStatus(1); // 启用状态
        return user;
    }

}