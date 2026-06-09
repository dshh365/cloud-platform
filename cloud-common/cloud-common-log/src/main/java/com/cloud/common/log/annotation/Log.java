package com.cloud.common.log.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    String title() default "";

    String description() default "";

    LogType logType() default LogType.OPERATION;

    public enum LogType {
        LOGIN, OPERATION, EXCEPTION
    }
}
