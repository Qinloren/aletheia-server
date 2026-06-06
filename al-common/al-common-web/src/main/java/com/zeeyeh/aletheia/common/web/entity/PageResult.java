package com.zeeyeh.aletheia.common.web.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页数据列表
 * @param <T> 数据类型
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    /**
     * 页码
     */
    private long page;

    /**
     * 每页大小
     */
    private long pageSize;

    /**
     * 总页数
     */
    private long totalPage;

    /**
     * 总数
     */
    private long total;

    /**
     * 列表
     */
    private List<T> list;
}
