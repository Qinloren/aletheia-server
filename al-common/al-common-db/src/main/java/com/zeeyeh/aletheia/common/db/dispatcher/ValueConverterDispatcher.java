package com.zeeyeh.aletheia.common.db.dispatcher;

import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.coverter.ValueConverter;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;

/**
 * 值类型转换调度器
 */
@Component
@RequiredArgsConstructor
public class ValueConverterDispatcher {

    private static final Log log = LogFactory.getLog(ValueConverterDispatcher.class);
    private final List<ValueConverter> converters;
    private EnumMap<ValueTypes, ValueConverter> converterEnumMap;

    @PostConstruct
    public void init() {
        this.converterEnumMap = new EnumMap<>(ValueTypes.class);
        for (ValueConverter converter : converters) {
            ValueTypes valueTypes = converter.supportType();
            ValueConverter putted = converterEnumMap.put(valueTypes, converter);
            if (putted != null) {
                log.info(String.format("检测到重复的转换器注册: type=%s，已有=%s，新增=%s", valueTypes, putted.getClass().getName(), converter.getClass().getName()));
            }
        }
        log.info(String.format("值类型转换器初始化完成，已注册 %d 个: %s", converterEnumMap.size(), converterEnumMap.keySet()));
    }

    /**
     * 根据值类型获取对应转换器
     * @param type 值类型
     * @return 值转换器
     */
    public ValueConverter get(ValueTypes type) {
        ValueConverter converter = converterEnumMap.get(type);
        if (converter == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "未找到 [" + type.name() + "] 对应值类型转换器");
        }
        return converter;
    }

    /**
     * 是否存在对应值类型转换器
      * @param type 值类型
     * @return 是否存在对应值类型转换器
     */
    public boolean hasConverter(ValueTypes type) {
        return converterEnumMap.containsKey(type);
    }
}
