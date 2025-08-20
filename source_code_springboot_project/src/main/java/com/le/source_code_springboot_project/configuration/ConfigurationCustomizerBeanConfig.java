package com.le.source_code_springboot_project.configuration;

import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 程序员阿乐
 * @version 1.0
 * @date 2025-08-07
 * @description
 */
@Configuration
public class ConfigurationCustomizerBeanConfig {

    @Bean
    public ConfigurationCustomizer configurationCustomizer() {
        return configuration -> {
            configuration.setCacheEnabled(true);
            configuration.setLazyLoadingEnabled(false);
            System.out.println("自定义配置已触发!");
        };
    }
}
