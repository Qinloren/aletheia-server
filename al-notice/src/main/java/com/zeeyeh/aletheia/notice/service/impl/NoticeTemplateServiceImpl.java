package com.zeeyeh.aletheia.notice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.mapper.NoticeTemplateMapper;
import com.zeeyeh.aletheia.notice.model.dto.NoticeTemplateCreateDto;
import com.zeeyeh.aletheia.notice.model.dto.NoticeTemplateUpdateDto;
import com.zeeyeh.aletheia.notice.model.dto.PageNoticeTemplateQueryDto;
import com.zeeyeh.aletheia.notice.model.entity.NoticeCacheKeys;
import com.zeeyeh.aletheia.notice.model.entity.NoticeTemplate;
import com.zeeyeh.aletheia.notice.model.vo.NoticeTemplateVo;
import com.zeeyeh.aletheia.notice.service.NoticeTemplateService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 通知模版表 服务层实现类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class NoticeTemplateServiceImpl extends ServiceImpl<NoticeTemplateMapper, NoticeTemplate> implements NoticeTemplateService {
    private final Converter converter;
    private final NoticeTemplateMapper noticeTemplateMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    @Value("${aletheia.redis.ttl:30}")
    private Long cacheTtl;

    public NoticeTemplateServiceImpl(Converter converter, NoticeTemplateMapper noticeTemplateMapper, RedisTemplate<String, Object> redisTemplate) {
        this.converter = converter;
        this.noticeTemplateMapper = noticeTemplateMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void createTemplate(NoticeTemplateCreateDto createDto) {
        NoticeTemplate template = converter.convert(createDto, NoticeTemplate.class);
        template.setCreatedBy(RequestInfoHolder.getUserId());
        template.setCreatedAt(LocalDateTime.now());
        template.setUpdatedAt(LocalDateTime.now());
        this.save(template);
    }

    @Override
    public void updateTemplate(NoticeTemplateUpdateDto updateDto) {
        NoticeTemplate template = this.getById(updateDto.getId());
        if (template == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "模版不存在");
        }
        BeanUtil.copyProperties(updateDto, template, CopyOptions.create()
                .ignoreNullValue()
                .setIgnoreProperties("id", "createdBy", "createdAt", "updatedBy", "updatedAt", "deleted")
                .ignoreError());
        template.setUpdatedBy(RequestInfoHolder.getUserId());
        template.setUpdatedAt(LocalDateTime.now());
        this.updateById(template);
    }

    @Override
    public void deleteTemplate(Long templateId) {
        if (!this.queryChain().eq(NoticeTemplate::getId, templateId).exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "模版不存在");
        }
        noticeTemplateMapper.deleteById(templateId);
    }

    @Override
    public NoticeTemplateVo detailById(Long templateId) {
        String cacheKey = NoticeCacheKeys.noticeTemplateIdKey(templateId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (NoticeTemplateVo) value;
        }
        NoticeTemplate template = this.getById(templateId);
        if (template == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "模版不存在");
        }
        NoticeTemplateVo templateVo = converter.convert(template, NoticeTemplateVo.class);
        redisTemplate.opsForValue().set(cacheKey, templateVo, cacheTtl, TimeUnit.SECONDS);
        return templateVo;
    }

    @Override
    public NoticeTemplateVo detailByCode(String templateCode) {
        String cacheKey = NoticeCacheKeys.noticeTemplateCodeKey(templateCode);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (NoticeTemplateVo) value;
        }
        NoticeTemplate template = this.queryChain()
                .eq(NoticeTemplate::getCode, templateCode)
                .one();
        if (template == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "模版不存在");
        }
        NoticeTemplateVo templateVo = converter.convert(template, NoticeTemplateVo.class);
        redisTemplate.opsForValue().set(cacheKey, templateVo, cacheTtl, TimeUnit.SECONDS);
        return templateVo;
    }

    @Override
    public PageResult<NoticeTemplateVo> page(PageNoticeTemplateQueryDto queryDto) {
        Page<NoticeTemplate> templatePage = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<NoticeTemplate> page = this.page(templatePage, QueryWrapper.create()
                .eq(NoticeTemplate::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(NoticeTemplate::getCode, queryDto.getCode(), StrUtil.isNotEmpty(queryDto.getCode()))
                .eq(NoticeTemplate::getName, queryDto.getName(), StrUtil.isNotEmpty(queryDto.getName()))
                .eq(NoticeTemplate::getChannel, queryDto.getChannel(), StrUtil.isNotEmpty(queryDto.getChannel()))
                .eq(NoticeTemplate::getBusinessType, queryDto.getBusinessType(), StrUtil.isNotEmpty(queryDto.getBusinessType()))
                .eq(NoticeTemplate::getTitle, queryDto.getTitle(), StrUtil.isNotEmpty(queryDto.getTitle()))
                .eq(NoticeTemplate::getContent, queryDto.getContent(), StrUtil.isNotEmpty(queryDto.getContent()))
                .eq(NoticeTemplate::getLang, queryDto.getLang(), StrUtil.isNotEmpty(queryDto.getLang()))
                .eq(NoticeTemplate::getStatus, queryDto.getStatus(), ObjUtil.isNotNull(queryDto.getStatus()))
                .eq(NoticeTemplate::getBuiltIn, queryDto.getBuiltIn(), ObjUtil.isNotNull(queryDto.getBuiltIn()))
                .eq(NoticeTemplate::getRemark, queryDto.getRemark(), StrUtil.isNotEmpty(queryDto.getRemark()))
        );
        List<NoticeTemplate> records = page.getRecords();
        List<NoticeTemplateVo> list = records.stream()
                .map(template -> converter.convert(template, NoticeTemplateVo.class))
                .toList();
        PageResult<NoticeTemplateVo> pageResult = new PageResult<>(
                page.getPageNumber(),
                page.getPageSize(),
                page.getTotalPage(),
                page.getTotalRow(),
                list
        );
        return pageResult;
    }
}
