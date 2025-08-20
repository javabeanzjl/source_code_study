package com.le.source_code_springboot_project.configuration;

import com.le.source_code_springboot_project.entity.LifecycleDemoBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/3/14  8:06
 */
@Configuration
public class AppConfig {

    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public LifecycleDemoBean lifecycleDemoBean() {
        return new LifecycleDemoBean();
    }

}
