package com.zeeyeh.aletheia.user.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.model.dto.UserFollowPageDto;
import com.zeeyeh.aletheia.user.model.entity.UserFollow;
import com.zeeyeh.aletheia.user.model.vo.UserInterActiveVo;

/**
 * 用户关注表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserFollowService extends IService<UserFollow> {

    /**
     * 关注
     * @param userId 用户id
     * @param targetUserId 被关注用户id
     */
    void followUser(Long userId, Long targetUserId);

    /**
     * 取消关注
     * @param userId 用户id
     * @param targetUserId 被关注用户id
     */
    void unfollowUser(Long userId, Long targetUserId);

    /**
     * 是否关注
     * @param userId 用户id
     * @param targetUserId 被关注用户id
     * @return 是否关注
     */
    Boolean isFollowing(Long userId, Long targetUserId);

    /**
     * 查询关注列表
     * @param pageDto 查询参数
     * @return 关注列表
     */
    PageResult<UserInterActiveVo> listFollowing(UserFollowPageDto pageDto);

    /**
     * 查询粉丝列表
     * @param pageDto 查询参数
     * @return 粉丝列表
     */
    PageResult<UserInterActiveVo> listFollowers(UserFollowPageDto pageDto);
}
