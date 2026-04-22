package com.zeeyeh.aletheia.config.coverter;

import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import org.jspecify.annotations.Nullable;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class FlagEnumConverter implements Converter<String, FlagEnums> {
    @Override
    public @Nullable FlagEnums convert(String source) {
        return FlagEnums.fromValue(Integer.parseInt(source));
    }
}
