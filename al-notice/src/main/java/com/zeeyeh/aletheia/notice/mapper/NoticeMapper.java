package com.zeeyeh.aletheia.notice.mapper;

import com.mybatisflex.core.BaseMapper;
import com.zeeyeh.aletheia.notice.model.entity.Notice;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通知表 映射层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Mapper
public interface NoticeMapper extends BaseMapper<Notice> {

}
