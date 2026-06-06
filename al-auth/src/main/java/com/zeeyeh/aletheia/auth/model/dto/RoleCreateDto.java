package com.zeeyeh.aletheia.auth.model.dto;

import com.zeeyeh.aletheia.auth.model.entity.Role;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色创建请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Role.class)
public class RoleCreateDto {

    /**
     * 角色名
     */
    private String name;

    /**
     * 角色描述
     */
    private String description;
}
