package com.zeeyeh.aletheia.notice.service.impl;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.notice.mapper.UserNoticeMapper;
import com.zeeyeh.aletheia.notice.model.dto.PageUserNoticeQueryDto;
import com.zeeyeh.aletheia.notice.model.dto.UserNoticeCreateDto;
import com.zeeyeh.aletheia.notice.model.entity.NoticeCacheKeys;
import com.zeeyeh.aletheia.notice.model.entity.UserNotice;
import com.zeeyeh.aletheia.notice.model.enums.UserNoticeStatus;
import com.zeeyeh.aletheia.notice.model.vo.UserNoticeVo;
import com.zeeyeh.aletheia.notice.service.UserNoticeService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class UserNoticeServiceImpl extends ServiceImpl<UserNoticeMapper, UserNotice> implements UserNoticeService {
    private final Converter converter;
    private final UserNoticeMapper userNoticeMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    @Value("${aletheia.redis.ttl:30}")
    private Long cacheTtl;

    public UserNoticeServiceImpl(Converter converter, UserNoticeMapper userNoticeMapper, RedisTemplate<String, Object> redisTemplate) {
        this.converter = converter;
        this.userNoticeMapper = userNoticeMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void createUserNotice(UserNoticeCreateDto createDto) {
        UserNotice userNotice = converter.convert(createDto, UserNotice.class);
        userNotice.setCreatedAt(LocalDateTime.now());
        userNotice.setUpdatedAt(LocalDateTime.now());
        this.save(userNotice);
    }

    @Override
    public PageResult<UserNoticeVo> pageNoticesByUserId(Long userId) {
        PageResult<UserNoticeVo> userNoticeVoPageResult = pageNotices(PageUserNoticeQueryDto.builder()
                .userId(userId)
                .build());
        return userNoticeVoPageResult;
    }

    @Override
    public PageResult<UserNoticeVo> pageNotices(PageUserNoticeQueryDto queryDto) {
        Page<UserNotice> userNoticePage = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<UserNotice> page = this.page(userNoticePage, QueryWrapper.create()
                .eq(UserNotice::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(UserNotice::getUserId, queryDto.getUserId(), ObjUtil.isNotNull(queryDto.getUserId()))
                .eq(UserNotice::getBusinessType, queryDto.getBusinessType(), StrUtil.isNotEmpty(queryDto.getBusinessType()))
                .eq(UserNotice::getTitle, queryDto.getTitle(), StrUtil.isNotEmpty(queryDto.getTitle()))
                .eq(UserNotice::getContent, queryDto.getContent(), StrUtil.isNotEmpty(queryDto.getContent()))
                .eq(UserNotice::getReadFlag, queryDto.getReadFlag(), ObjUtil.isNotNull(queryDto.getReadFlag()))
                .ge(UserNotice::getReadTime, queryDto.getReadTimeStart(), ObjUtil.isNotNull(queryDto.getReadTimeStart()))
                .le(UserNotice::getReadTime, queryDto.getReadTimeEnd(), ObjUtil.isNotNull(queryDto.getReadTimeEnd()))
                .eq(UserNotice::getJumpUrl, queryDto.getJumpUrl(), StrUtil.isNotEmpty(queryDto.getJumpUrl()))
        );
        PageResult<UserNoticeVo> pageResult = PageResult.<UserNoticeVo>builder()
                .page(page.getPageNumber())
                .pageSize(page.getPageSize())
                .totalPage(page.getTotalPage())
                .total(page.getRecords().size())
                .list(converter.convert(page.getRecords(), UserNoticeVo.class))
                .build();
        return pageResult;
    }

    @Override
    public UserNoticeVo detailById(Long noticeId) {
        String cacheKey = NoticeCacheKeys.noticeUserKey(noticeId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserNoticeVo) value;
        }
        UserNotice notice = this.getById(noticeId);
        if (notice == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "用户通知不存在");
        }
        redisTemplate.opsForValue().set(cacheKey, notice, cacheTtl, TimeUnit.SECONDS);
        return converter.convert(notice, UserNoticeVo.class);
    }

    @Override
    public void markAsRead(Long noticeId) {
        UserNotice notice = this.getById(noticeId);
        if (notice == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "用户通知不存在");
        }
        notice.setReadFlag(UserNoticeStatus.READ);
        this.updateById(notice);
    }

    @Override
    public void markAllAsRead(List<Long> noticeIds) {
        this.updateChain()
                .set(UserNotice::getReadFlag, UserNoticeStatus.READ)
                .in(UserNotice::getId, noticeIds)
                .update();
    }

    @Override
    public void deleteNotice(Long noticeId) {
        if (!this.queryChain().eq(UserNotice::getId, noticeId).exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR,"用户消息不存在");
        }
        userNoticeMapper.deleteById(noticeId);
    }

    @Override
    public void deleteNotices(List<Long> noticeIds) {
        userNoticeMapper.deleteBatchByIds(noticeIds);
    }

    @Override
    public long getUnreadNoticeCount(Long userId) {
        String cacheKey = NoticeCacheKeys.noticeUserUnreadKey(userId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (Long) value;
        }
        long counted = this.queryChain()
                .eq(UserNotice::getUserId, userId)
                .eq(UserNotice::getReadFlag, UserNoticeStatus.UNREAD)
                .count();
        redisTemplate.opsForValue().set(cacheKey, counted, cacheTtl, TimeUnit.SECONDS);
        return counted;
    }
}
