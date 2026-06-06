package com.zeeyeh.aletheia.user.coverter;

import com.zeeyeh.aletheia.user.model.vo.UserInterActiveVo;
import com.zeeyeh.aletheia.user.model.vo.UserProfileVo;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserInfoConverter {

    /**
     * 转换用户交互信息
     * @param user 用户信息
     * @param profile 用户资料信息
     * @return 用户交互信息
     */
    @Mappings({
            @Mapping(source = "user.id", target = "userId"),
            @Mapping(source = "user.username", target = "username"),
            @Mapping(source = "user.email", target = "email"),
            @Mapping(source = "user.mobile", target = "mobile"),
            @Mapping(source = "user.status", target = "status"),
            @Mapping(source = "profile.nickname", target = "nickname"),
            @Mapping(source = "profile.avatar", target = "avatar"),
            @Mapping(source = "user.lastLoginIp", target = "lastLoginIp"),
            @Mapping(source = "user.createdAt", target = "createdAt"),
            @Mapping(source = "user.updatedAt", target = "updatedAt"),
            @Mapping(source = "profile.gender", target = "gender"),
            @Mapping(source = "profile.birthday", target = "birthday"),
            @Mapping(source = "profile.location", target = "location"),
            @Mapping(source = "profile.website", target = "website"),
            @Mapping(source = "profile.company", target = "company"),
            @Mapping(source = "profile.position", target = "position"),
            @Mapping(source = "profile.education", target = "education"),
            @Mapping(source = "profile.interests", target = "interests"),
            @Mapping(source = "profile.signature", target = "signature"),
    })
    UserInterActiveVo toUserInterActiveVo(UserVo user, UserProfileVo profile);
}
