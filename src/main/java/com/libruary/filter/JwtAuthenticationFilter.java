package com.libruary.filter;

import com.libruary.entity.Permission;
import com.libruary.service.PermissionService;
import com.libruary.utils.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * JWT认证过滤器，用于拦截请求并验证token
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Autowired
    private PermissionService permissionService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            // 从请求头中获取token
            String jwt = parseJwt(request);
            
            if (jwt != null && jwtUtils.validateToken(jwt)) {
                // 获取token中的用户名
                String username = jwtUtils.getUsernameFromJwtToken(jwt);
                Long userId = jwtUtils.getUserIdFromJwtToken(jwt);
                Integer roleId = jwtUtils.getRoleIdFromJwtToken(jwt);
                
                // 设置Spring Security上下文
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // 从数据库获取用户的权限信息
                    List<Permission> permissions = new ArrayList<>();
                    if (userId != null) {
                        permissions = permissionService.getPermissionsByUserId(userId);
                    }
                    
                    // 将权限转换为Spring Security的GrantedAuthority
                    List<SimpleGrantedAuthority> authorities = permissions.stream()
                            .map(permission -> new SimpleGrantedAuthority(permission.getPermissionCode()))
                            .collect(Collectors.toList());
                    
                    // 创建认证对象，包含用户信息和权限

                    UserDetails userDetails = User.withUsername(username)
                            .password("") // 密码通常不保留
                            .authorities(authorities)
                            .build();
                    UsernamePasswordAuthenticationToken authentication = 
                            new UsernamePasswordAuthenticationToken(userDetails, null, authorities);

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (Exception e) {
            logger.error("Cannot set user authentication: {}", e);
            // 可以在这里添加错误处理逻辑，比如返回401状态码
            // response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            // return;
        }
        
        filterChain.doFilter(request, response);
    }
    
    /**
     * 从请求头中解析出JWT token
     */
    private String parseJwt(HttpServletRequest request) {
        String headerAuth = request.getHeader("Authorization");
        
        if (StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7);
        }
        
        return null;
    }
}