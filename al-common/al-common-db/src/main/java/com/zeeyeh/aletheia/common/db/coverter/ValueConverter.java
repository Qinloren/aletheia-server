package com.zeeyeh.aletheia.common.db.coverter;

import com.zeeyeh.aletheia.common.db.enums.ValueTypes;

/**
 * 值类型转换策略接口
 */
public interface ValueConverter {

    /**
     * 当前转换器支持的值类型
     */
    ValueTypes supportType();

    /**
     * 转换值
     * @param rawValue 原始字符串值
     * @param typeClass 目标类型
     * @return 结果
     * @param <T> 目标类泛型
     */
    <T> T convert(String rawValue, Class<T> typeClass);
}
