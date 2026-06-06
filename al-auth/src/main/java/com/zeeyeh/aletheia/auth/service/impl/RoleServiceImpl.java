package com.zeeyeh.aletheia.auth.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.auth.mapper.RoleMapper;
import com.zeeyeh.aletheia.auth.model.dto.RoleCreateDto;
import com.zeeyeh.aletheia.auth.model.entity.Role;
import com.zeeyeh.aletheia.auth.model.vo.RoleVo;
import com.zeeyeh.aletheia.auth.service.RoleService;
import io.github.linpeilie.Converter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
    private final Converter converter;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(Converter converter, RoleMapper roleMapper) {
        this.converter = converter;
        this.roleMapper = roleMapper;
    }

    @Override
    public Long createRole(RoleCreateDto createDto) {
        Role role = converter.convert(createDto, Role.class);
        role.setCreatedAt(LocalDateTime.now());
        role.setUpdatedAt(LocalDateTime.now());
        this.save(role);
        return role.getId();
    }

    @Override
    public void deleteRole(Long roleId) {
        roleMapper.deleteById(roleId);
    }

    @Override
    public RoleVo getRoleById(Long roleId) {
        Role role = this.getById(roleId);
        return converter.convert(role, RoleVo.class);
    }

    @Override
    public List<RoleVo> listAllRoles() {
        List<Role> list = this.list();
        return list.stream()
                .map(role -> converter.convert(role, RoleVo.class))
                .toList();
    }
}
