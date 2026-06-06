package com.zeeyeh.aletheia.common.db.coverter.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.coverter.ValueConverter;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import org.springframework.stereotype.Component;

/**
 * json类型值转换器
 */
@Component
public class JsonValueConverter implements ValueConverter {
    @Override
    public ValueTypes supportType() {
        return ValueTypes.JSON;
    }

    @Override
    public <T> T convert(String rawValue, Class<T> type) {
        if (type == String.class) {
            return type.cast(rawValue);
        }
        try {
            if (type == JSONObject.class) {
                return (T) JSON.parseObject(rawValue);
            }
            if (type == JSONArray.class) {
                return (T) JSON.parseArray(rawValue);
            }
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "值类型不支持");
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "值转换失败");
        }
    }
}
