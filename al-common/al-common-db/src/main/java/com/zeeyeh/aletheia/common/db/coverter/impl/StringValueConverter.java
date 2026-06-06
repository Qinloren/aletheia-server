package com.zeeyeh.aletheia.common.db.coverter.impl;

import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.coverter.ValueConverter;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import org.springframework.stereotype.Component;

/**
 * 字符串类型值转换器
 */
@Component
public class StringValueConverter implements ValueConverter {
    @Override
    public ValueTypes supportType() {
        return ValueTypes.STRING;
    }

    @Override
    public <T> T convert(String rawValue, Class<T> type) {
        if (type != String.class) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "值类型不匹配");
        }
        return type.cast(rawValue);
    }
}
