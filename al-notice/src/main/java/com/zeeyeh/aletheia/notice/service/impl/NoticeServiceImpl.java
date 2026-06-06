package com.zeeyeh.aletheia.notice.service.impl;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.mapper.NoticeMapper;
import com.zeeyeh.aletheia.notice.model.dto.NoticeCreateDto;
import com.zeeyeh.aletheia.notice.model.dto.PageNoticeQueryDto;
import com.zeeyeh.aletheia.notice.model.entity.Notice;
import com.zeeyeh.aletheia.notice.model.entity.NoticeCacheKeys;
import com.zeeyeh.aletheia.notice.model.enums.NoticeStatus;
import com.zeeyeh.aletheia.notice.model.vo.NoticeVo;
import com.zeeyeh.aletheia.notice.service.NoticeService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 通知表 服务层实现类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {
    private final Converter converter;
    private final NoticeMapper noticeMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    @Value("${aletheia.redis.ttl:30}")
    private Long cacheTtl;

    public NoticeServiceImpl(Converter converter, NoticeMapper noticeMapper, RedisTemplate<String, Object> redisTemplate) {
        this.converter = converter;
        this.noticeMapper = noticeMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Long createNotice(NoticeCreateDto createDto) {
        Notice notice = converter.convert(createDto, Notice.class);
        notice.setStatus(NoticeStatus.PENDING);
        notice.setCreatedAt(LocalDateTime.now());
        notice.setUpdatedAt(LocalDateTime.now());
        this.save(notice);
        return notice.getId();
    }

    @Override
    public void updateNoticeStatus(Long noticeId, NoticeStatus status) {
        if (!this.queryChain().eq(Notice::getId, noticeId).exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "通知不存在");
        }
        this.updateChain()
                .set(Notice::getStatus, status)
                .eq(Notice::getId, noticeId)
                .update();
    }

    @Override
    public NoticeVo detailById(Long noticeId) {
        String cacheKey = NoticeCacheKeys.noticeKey(noticeId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (NoticeVo) value;
        }
        Notice notice = this.getById(noticeId);
        if (notice == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "通知不存在");
        }
        NoticeVo noticeVo = converter.convert(notice, NoticeVo.class);
        redisTemplate.opsForValue().set(cacheKey, noticeVo, cacheTtl, TimeUnit.SECONDS);
        return noticeVo;
    }

    @Override
    public List<NoticeVo> listNoticeByIds(List<Long> noticeIds) {
        List<Notice> notices = this.listByIds(noticeIds);
        return notices.stream()
                .map(notice -> converter.convert(notice, NoticeVo.class))
                .toList();
    }

    @Override
    public void deleteNotice(Long noticeId) {
        if (!this.queryChain().eq(Notice::getId, noticeId).exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "通知不存在");
        }
        noticeMapper.deleteById(noticeId);
    }

    @Override
    public void deleteNotices(List<Long> noticeIds) {
        noticeMapper.deleteBatchByIds(noticeIds);
    }

    @Override
    public PageResult<NoticeVo> page(PageNoticeQueryDto queryDto) {
        Page<Notice> noticePage = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<Notice> page = this.page(noticePage, QueryWrapper.create()
                .eq(Notice::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(Notice::getBusinessType, queryDto.getBusinessType(), StrUtil.isNotEmpty(queryDto.getBusinessType()))
                .eq(Notice::getChannel, queryDto.getChannel(), StrUtil.isNotEmpty(queryDto.getChannel()))
                .eq(Notice::getReceiver, queryDto.getReceiver(), StrUtil.isNotEmpty(queryDto.getReceiver()))
                .eq(Notice::getTemplateCode, queryDto.getTemplateCode(), StrUtil.isNotEmpty(queryDto.getTemplateCode()))
                .eq(Notice::getTitle, queryDto.getTitle(), StrUtil.isNotEmpty(queryDto.getTitle()))
                .like(Notice::getContent, queryDto.getContent(), StrUtil.isNotEmpty(queryDto.getContent()))
                .like(Notice::getParamsJson, queryDto.getParamsJson(), StrUtil.isNotEmpty(queryDto.getParamsJson()))
        );
        List<Notice> records = page.getRecords();
        PageResult<NoticeVo> pageResult = PageResult.<NoticeVo>builder()
                .page(page.getPageNumber())
                .pageSize(page.getPageSize())
                .totalPage(page.getTotalPage())
                .total(page.getTotalRow())
                .list(converter.convert(records, NoticeVo.class))
                .build();
        return pageResult;
    }
}
