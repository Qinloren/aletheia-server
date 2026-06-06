package com.zeeyeh.aletheia.user.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.user.model.dto.UserProfileUpdateDto;
import com.zeeyeh.aletheia.user.model.entity.UserProfile;
import com.zeeyeh.aletheia.user.model.vo.UserProfileVo;

import java.util.Collection;
import java.util.List;

/**
 * 用户资料表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserProfileService extends IService<UserProfile> {

    /**
     * 初始化资料
     * @param userId 用户Id
     * @param nickname 昵称
     * @param avatar 头像
     */
    void initProfile(Long userId, String nickname, String avatar);

    /**
     * 根据用户Id获取资料
     * @param userId 用户Id
     * @return 资料
     */
    UserProfileVo getProfileById(Long userId);

    /**
     * 根据用户Id批量获取资料
     * @param userIds 用户Id列表
     * @return 资料
     */
    List<UserProfileVo> batchGetProfileByUserIds(Collection<Long> userIds);

    /**
     * 更新资料
     * @param userId 用户Id
     * @param updateDto 更新资料
     */
    void updateProfile(Long userId, UserProfileUpdateDto updateDto);

    /**
     * 更新头像
     * @param userId 用户Id
     * @param avatar 头像
     */
    void updateAvatar(Long userId, String avatar);

    /**
     * 更新昵称
     * @param userId 用户Id
     * @param nickname 昵称
     */
    void updateNickname(Long userId, String nickname);

    /**
     * 更新个性签名
     * @param userId 用户Id
     * @param signature 个性签名
     */
    void updateSignature(Long userId, String signature);
}
