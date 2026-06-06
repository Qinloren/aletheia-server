package com.zeeyeh.aletheia.notice.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.model.dto.NoticeTemplateCreateDto;
import com.zeeyeh.aletheia.notice.model.dto.NoticeTemplateUpdateDto;
import com.zeeyeh.aletheia.notice.model.dto.PageNoticeTemplateQueryDto;
import com.zeeyeh.aletheia.notice.model.entity.NoticeTemplate;
import com.zeeyeh.aletheia.notice.model.vo.NoticeTemplateVo;

/**
 * 通知模版表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface NoticeTemplateService extends IService<NoticeTemplate> {

    /**
     * 创建通知模版。
     * @param createDto 创建参数
     */
    void createTemplate(NoticeTemplateCreateDto createDto);

    /**
     * 更新通知模版。
     * @param updateDto 更新参数
     */
    void updateTemplate(NoticeTemplateUpdateDto updateDto);

    /**
     * 删除通知模版。
     * @param templateId 模版ID
     */
    void deleteTemplate(Long templateId);

    /**
     * 获取通知模版详情。
     * @param templateId 模版ID
     * @return 通知模版详情
     */
    NoticeTemplateVo detailById(Long templateId);

    /**
     * 根据模版码获取通知模版详情。
     * @param templateCode 模版代码
     * @return 通知模版详情
     */
    NoticeTemplateVo detailByCode(String templateCode);

    /**
     * 分页查询通知模版。
     * @param queryDto 查询参数
     * @return 通知模版列表
     */
    PageResult<NoticeTemplateVo> page(PageNoticeTemplateQueryDto queryDto);
}
