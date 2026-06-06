package com.zeeyeh.aletheia.auth.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.auth.model.entity.UserRole;

import java.util.Set;

/**
 * 用户角色关联表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserRoleService extends IService<UserRole> {

    /**
     * 给用户分配角色
     * @param userId 用户ID
     * @param roleId 角色ID
     */
    void bindRole(Long userId, Long roleId);

    /**
     * 删除用户角色
     * @param userId 用户Id
     * @param roleId 角色Id
     */
    void unbindRole(Long userId, Long roleId);

    /**
     * 根据用户ID获取角色列表
     * @param userId 用户Id
     * @return 角色列表
     */
    Set<Long> getRoles(Long userId);

    /**
     * 根据角色Id获取用户列表
      * @param roleId 角色Id
     * @return 用户列表
     */
    boolean hasRole(Long userId, Long roleId);
}
