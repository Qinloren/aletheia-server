package com.zeeyeh.aletheia.user.model.dto;

import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户分页查询参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = User.class)
public class UserPageQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 用户状态
     */
    private UserStatus status;

    /**
     * 注册来源
     */
    private String registerSource;

    /**
     * 创建时间-起点
     */
    private LocalDateTime createdAtStart;

    /**
     * 创建时间-终点
     */
    private LocalDateTime createdAtEnd;

    /**
     * 页码
     */
    @Builder.Default
    private Integer page = 1;

    /**
     * 每页大小
     */
    @Builder.Default
    private Integer pageSize = 10;
}
