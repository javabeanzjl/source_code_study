package com.le.source_code_springboot_project;

import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

// 禁用自动配置
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class,
        MybatisAutoConfiguration.class})
@MapperScan("com.le.source_code_springboot_project.mapper")
public class SourceCodeSpringbootProjectApplication {


    public static void main(String[] args) {
        SpringApplication.run(SourceCodeSpringbootProjectApplication.class, args);
    }

}
