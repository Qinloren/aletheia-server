package com.zeeyeh.aletheia.user.model.dto;

import com.zeeyeh.aletheia.user.model.entity.UserProfile;
import com.zeeyeh.aletheia.user.model.enums.UserGender;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;

/**
 * 用户信息更新请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = UserProfile.class)
public class UserProfileUpdateDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 性别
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
}
