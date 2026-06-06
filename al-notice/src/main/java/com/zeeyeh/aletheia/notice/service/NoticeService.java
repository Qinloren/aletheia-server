package com.zeeyeh.aletheia.notice.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.model.dto.NoticeCreateDto;
import com.zeeyeh.aletheia.notice.model.dto.PageNoticeQueryDto;
import com.zeeyeh.aletheia.notice.model.entity.Notice;
import com.zeeyeh.aletheia.notice.model.enums.NoticeStatus;
import com.zeeyeh.aletheia.notice.model.vo.NoticeVo;

import java.util.List;

/**
 * 通知表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface NoticeService extends IService<Notice> {

    /**
     * 创建通知
     * @param createDto 创建参数
     * @return 通知Id
     */
    Long createNotice(NoticeCreateDto createDto);

    /**
     * 更新通知状态
     * @param noticeId 通知Id
     * @param status 通知状态
     */
    void updateNoticeStatus(Long noticeId, NoticeStatus status);

    /**
     * 根据Id获取通知详情
     * @param noticeId 通知Id
     * @return 通知详情
     */
    NoticeVo detailById(Long noticeId);

    /**
     * 根据Id列表批量获取通知详情
     * @param noticeIds Id列表
     * @return 通知详情
     */
    List<NoticeVo> listNoticeByIds(List<Long> noticeIds);

    /**
     * 删除通知
     * @param noticeId 通知Id
     */
    void deleteNotice(Long noticeId);

    /**
     * 根据Id列表批量删除通知
      * @param noticeIds Id列表
     */
    void deleteNotices(List<Long> noticeIds);

    /**
     * 分页查询通知详情
     * @param queryDto 查询参数
     * @return 通知详情分页数据
     */
    PageResult<NoticeVo> page(PageNoticeQueryDto queryDto);
}
