package com.cloud.job.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DemoJobHandler {

    public void execute(String param) {
        log.info("Demo定时任务执行，参数: {}", param);
    }
}
