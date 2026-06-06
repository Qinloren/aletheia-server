package com.zeeyeh.aletheia.notice.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.model.dto.PageUserNoticeQueryDto;
import com.zeeyeh.aletheia.notice.model.dto.UserNoticeCreateDto;
import com.zeeyeh.aletheia.notice.model.entity.UserNotice;
import com.zeeyeh.aletheia.notice.model.vo.UserNoticeVo;

import java.util.List;

/**
 * 用户消息表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserNoticeService extends IService<UserNotice> {

    /**
     * 创建用户消息
     * @param createDto 创建参数
     */
    void createUserNotice(UserNoticeCreateDto createDto);

    /**
     * 分页查询用户消息
     * @param userId 用户Id
     * @return 分页查询结果
     */
    PageResult<UserNoticeVo> pageNoticesByUserId(Long userId);

    /**
     * 分页查询用户消息
     * @param queryDto 查询参数
     * @return 分页查询结果
     */
    PageResult<UserNoticeVo> pageNotices(PageUserNoticeQueryDto queryDto);

    /**
     * 获取用户消息详情
     * @param noticeId 用户消息Id
     * @return 用户消息详情
     */
    UserNoticeVo detailById(Long noticeId);

    /**
     * 标记用户消息为已读
     * @param noticeId 用户消息Id
     */
    void markAsRead(Long noticeId);

    /**
     * 批量标记用户消息为已读
     * @param noticeIds 用户消息Id列表
     */
    void markAllAsRead(List<Long> noticeIds);

    /**
     * 删除用户消息
     * @param noticeId 用户消息Id
     */
    void deleteNotice(Long noticeId);

    /**
     * 批量删除用户消息
     * @param noticeIds 用户消息Id列表
     */
    void deleteNotices(List<Long> noticeIds);

    /**
     * 获取用户未读消息数量
     * @param userId 用户Id
      * @return 未读消息数量
     */
    long getUnreadNoticeCount(Long userId);
}
