package com.cloud.common.log.aspect;

import com.alibaba.fastjson2.JSON;
import com.cloud.common.log.annotation.Log;
import com.cloud.common.core.context.SecurityContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@Aspect
@Component
public class LogAspect {

    @AfterReturning(pointcut = "@annotation(controllerLog)", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Log controllerLog, Object jsonResult) {
        handleLog(joinPoint, controllerLog, null, jsonResult);
    }

    @AfterThrowing(pointcut = "@annotation(controllerLog)", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, Log controllerLog, Exception e) {
        handleLog(joinPoint, controllerLog, e, null);
    }

    private void handleLog(JoinPoint joinPoint, Log controllerLog, Exception e, Object jsonResult) {
        try {
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            String username = SecurityContextHolder.getUsername();
            String requestMethod = null;

            StringBuilder logMessage = new StringBuilder();
            logMessage.append("[").append(controllerLog.title()).append("] ");
            logMessage.append("方法: ").append(className).append(".").append(methodName);
            logMessage.append(" | 用户: ").append(username != null ? username : "匿名");

            if (e != null) {
                logMessage.append(" | 异常: ").append(e.getMessage());
                log.error(logMessage.toString());
            } else {
                if (jsonResult != null) {
                    String result = JSON.toJSONString(jsonResult);
                    if (result.length() > 500) {
                        result = result.substring(0, 500) + "...";
                    }
                    logMessage.append(" | 结果: ").append(result);
                }
                log.info(logMessage.toString());
            }
        } catch (Exception ex) {
            log.error("日志记录异常", ex);
        }
    }
}
