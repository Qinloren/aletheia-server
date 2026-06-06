package com.zeeyeh.aletheia.auth.api.model.vo;

import com.zeeyeh.aletheia.auth.api.model.entity.UserProfile;
import com.zeeyeh.aletheia.auth.api.model.enums.UserGender;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;
import java.time.LocalDateTime;

/**
 * 用户资料
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = UserProfile.class)
public class UserProfileVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 资料Id
     */
    private Long id;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 性别：0-未知，1-男，2-女
     */
    private UserGender gender;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 个性签名
     */
    private String signature;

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
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
