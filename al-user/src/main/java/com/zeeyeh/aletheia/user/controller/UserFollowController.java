package com.zeeyeh.aletheia.user.controller;

import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.model.dto.UserFollowPageDto;
import com.zeeyeh.aletheia.user.model.vo.UserInterActiveVo;
import com.zeeyeh.aletheia.user.service.UserFollowService;
import org.springframework.web.bind.annotation.*;

/**
 * 用户关注接口控制器
 */
@RestController
@RequestMapping("user/follow")
public class UserFollowController {

    private final UserFollowService userFollowService;

    public UserFollowController(UserFollowService userFollowService) {
        this.userFollowService = userFollowService;
    }

    /**
     * 关注用户
     *
     * @param userId         当前用户ID
     * @param targetUserId   被关注用户ID
     */
    @PostMapping("follow")
    public void followUser(@RequestParam("userId") Long userId,
                           @RequestParam("targetUserId") Long targetUserId) {
        userFollowService.followUser(userId, targetUserId);
    }

    /**
     * 取消关注
     *
     * @param userId         当前用户ID
     * @param targetUserId   被关注用户ID
     */
    @PostMapping("unfollow")
    public void unfollowUser(@RequestParam("userId") Long userId,
                             @RequestParam("targetUserId") Long targetUserId) {
        userFollowService.unfollowUser(userId, targetUserId);
    }

    /**
     * 是否关注
     *
     * @param userId         当前用户ID
     * @param targetUserId   被关注用户ID
     * @return 是否关注
     */
    @GetMapping("isFollow")
    public Boolean isFollow(@RequestParam("userId") Long userId,
                               @RequestParam("targetUserId") Long targetUserId) {
        return userFollowService.isFollowing(userId, targetUserId);
    }

    /**
     * 查询关注列表
     *
     * @param queryDto 查询参数
     * @return 关注列表
     */
    @GetMapping("page/following")
    public PageResult<UserInterActiveVo> listFollowing(UserFollowPageDto queryDto) {
        return userFollowService.listFollowing(queryDto);
    }

    /**
     * 查询粉丝列表
     *
     * @param queryDto 查询参数
     * @return 粉丝列表
     */
    @GetMapping("page/followers")
    public PageResult<UserInterActiveVo> listFollowers(UserFollowPageDto queryDto) {
        return userFollowService.listFollowers(queryDto);
    }
}
