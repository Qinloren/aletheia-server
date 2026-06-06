package com.zeeyeh.aletheia.common.db.coverter.impl;

import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.coverter.ValueConverter;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 数值类型值转换器
 */
@Component
public class NumberValueConverter implements ValueConverter {
    @Override
    public ValueTypes supportType() {
        return ValueTypes.NUMBER;
    }

    @Override
    public <T> T convert(String rawValue, Class<T> type) {
        try {
            Number number = rawValue.contains(".") ?
                    new BigDecimal(rawValue) :
                    Long.parseLong(rawValue);
            if (type == Integer.class || type == int.class) return type.cast(number.intValue());
            if (type == Long.class || type == long.class) return type.cast(number.longValue());
            if (type == Double.class || type == double.class) return type.cast(number.doubleValue());
            if (type == Float.class || type == float.class) return type.cast(number.floatValue());
            if (type == Short.class || type == short.class) return type.cast(number.shortValue());
            if (type == Byte.class || type == byte.class) return type.cast(number.byteValue());
            throw new ClassCastException("不支持的类型: " + type);
        } catch (NumberFormatException e) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "值类型转换失败");
        }
    }
}
