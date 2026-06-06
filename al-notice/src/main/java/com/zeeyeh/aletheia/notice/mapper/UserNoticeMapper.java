package com.zeeyeh.aletheia.notice.mapper;

import com.mybatisflex.core.BaseMapper;
import com.zeeyeh.aletheia.notice.model.entity.UserNotice;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户消息表 映射层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Mapper
public interface UserNoticeMapper extends BaseMapper<UserNotice> {

}
