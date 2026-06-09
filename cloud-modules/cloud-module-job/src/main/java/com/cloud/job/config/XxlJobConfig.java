package com.cloud.job.config;

import com.xxl.job.core.executor.impl.XxlJobSpringExecutor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class XxlJobConfig {

    @Value("${xxl.job.admin.addresses:http://127.0.0.1:8088/xxl-job-admin}")
    private String adminAddresses;

    @Value("${xxl.job.executor.appname:cloud-job}")
    private String appName;

    @Value("${xxl.job.executor.port:9999}")
    private int port;

    @Bean
    public XxlJobSpringExecutor xxlJobExecutor() {
        log.info("初始化XXL-Job执行器: appName={}, port={}, adminAddresses={}", appName, port, adminAddresses);
        XxlJobSpringExecutor executor = new XxlJobSpringExecutor();
        executor.setAdminAddresses(adminAddresses);
        executor.setAppname(appName);
        executor.setPort(port);
        executor.setLogPath("./logs/xxl-job");
        executor.setLogRetentionDays(7);
        return executor;
    }
}
