package com.zeeyeh.aletheia.common.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverters;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.time.LocalDateTime;
import java.time.ZoneId;


@Configuration
public class LocalDateTimeConvertConfiguration implements WebMvcConfigurer {
    @Override
    public void configureMessageConverters(HttpMessageConverters.ServerBuilder builder) {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addSerializer(new ValueSerializer<LocalDateTime>() {
            @Override
            public Class<?> handledType() {
                return LocalDateTime.class;
            }

            @Override
            public void serialize(LocalDateTime value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
                gen.writeNumber(value.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            }
        });
        builder.withJsonConverter(new JacksonJsonHttpMessageConverter(JsonMapper.builder()
                .addModule(simpleModule)
                .build()));
    }
}
