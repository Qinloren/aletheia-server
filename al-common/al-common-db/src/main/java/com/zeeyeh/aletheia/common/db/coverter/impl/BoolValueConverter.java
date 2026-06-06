package com.zeeyeh.aletheia.common.db.coverter.impl;

import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.coverter.ValueConverter;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import org.springframework.stereotype.Component;

/**
 * 布尔类型值转换器
 */
@Component
public class BoolValueConverter implements ValueConverter {
    @Override
    public ValueTypes supportType() {
        return ValueTypes.BOOL;
    }

    @Override
    public <T> T convert(String rawValue, Class<T> type) {
        if (type != Boolean.class && type != boolean.class) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "值类型不匹配");
        }
        return (T) parseBool(rawValue);
    }

    private Boolean parseBool(String rawValue) {
        return switch (rawValue.trim().toUpperCase()) {
            case "TRUE", "1", "Y", "YES", "ON" -> true;
            default -> false;
        };
    }
}
