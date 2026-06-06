package com.zeeyeh.aletheia.user.model.vo;

import com.zeeyeh.aletheia.user.model.enums.UserGender;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;
import java.time.LocalDateTime;

/**
 * 用户互动信息响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserInterActiveVo implements Serializable {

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
     * 头像URL
     */
    private String avatar;

    /**
     * 状态：0-禁用，1-正常，2-冻结，3-注销
     */
    private UserStatus status;

    /**
     * 性别：0-未知，1-男，2-女
     */
    private UserGender gender;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 所在地
     */
    private String location;

    /**
     * 个人网站
     */
    private String website;

    /**
     * 公司/组织
     */
    private String company;

    /**
     * 职位
     */
    private String position;

    /**
     * 教育经历
     */
    private String education;

    /**
     * 兴趣标签
     */
    private String interests;

    /**
     * 个性签名
     */
    private String signature;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginAt;

    /**
     * 最后登录Ip
     */
    private String lastLoginIp;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
