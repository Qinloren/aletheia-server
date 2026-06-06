package com.zeeyeh.aletheia.auth.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.auth.model.dto.RoleCreateDto;
import com.zeeyeh.aletheia.auth.model.entity.Role;
import com.zeeyeh.aletheia.auth.model.vo.RoleVo;

import java.util.List;

/**
 * 角色表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface RoleService extends IService<Role> {

    /**
     * 创建角色
     * @param createDto 创建角色请求参数
     * @return 角色信息
     */
    Long createRole(RoleCreateDto createDto);

    /**
     * 删除角色
     * @param roleId 角色Id
     */
    void deleteRole(Long roleId);

    /**
     * 获取角色信息
      * @param roleId 角色Id
     * @return 角色信息
     */
    RoleVo getRoleById(Long roleId);

    /**
     * 列出所有角色
     * @return 角色列表
     */
    List<RoleVo> listAllRoles();
}
