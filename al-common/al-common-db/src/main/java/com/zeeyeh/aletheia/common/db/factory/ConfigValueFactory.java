package com.zeeyeh.aletheia.common.db.factory;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.zeeyeh.aletheia.common.db.dispatcher.ValueConverterDispatcher;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import org.springframework.stereotype.Component;

/**
 * 配置值工厂
 */
@Component
public class ConfigValueFactory {

    private final ValueConverterDispatcher valueConverterDispatcher;

    public ConfigValueFactory(ValueConverterDispatcher valueConverterDispatcher) {
        this.valueConverterDispatcher = valueConverterDispatcher;
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public String getConfigValueAsString(String config) {
        return this.getConfigValue(config, ValueTypes.STRING, String.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Integer getConfigValueAsInteger(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Integer.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Long getConfigValueAsLong(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Long.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Double getConfigValueAsDouble(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Double.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Float getConfigValueAsFloat(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Float.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Short getConfigValueAsShort(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Short.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Byte getConfigValueAsByte(String config) {
        return this.getConfigValue(config, ValueTypes.NUMBER, Byte.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public String getConfigValueAsRichText(String config) {
        return this.getConfigValue(config, ValueTypes.RICH_TEXT, String.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public Boolean getConfigValueAsBool(String config) {
        return this.getConfigValue(config, ValueTypes.BOOL, Boolean.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public JSONObject getConfigValueAsJsonObject(String config) {
        return this.getConfigValue(config, ValueTypes.JSON, JSONObject.class);
    }

    /**
     * 获取字符串类型配置值
     * @param config 配置
     * @return 配置值
     */
    public JSONArray getConfigValueAs(String config) {
        return this.getConfigValue(config, ValueTypes.JSON, JSONArray.class);
    }

    /**
     * 获取配置值
     * @param config 配置
     * @param clazz 值类型
     * @return 配置值
     * @param <T> 值类型类
     */
    public <T> T getConfigValue(String config, ValueTypes valueType, Class<T> clazz) {
        return valueConverterDispatcher.get(valueType).convert(config, clazz);
    }
}
