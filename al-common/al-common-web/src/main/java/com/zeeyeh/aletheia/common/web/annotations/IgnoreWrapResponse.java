package com.zeeyeh.aletheia.common.web.annotations;

import java.lang.annotation.*;

/**
 * 忽略响应封装
 */
@Target({
        ElementType.TYPE,
        ElementType.METHOD
})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IgnoreWrapResponse {
}
