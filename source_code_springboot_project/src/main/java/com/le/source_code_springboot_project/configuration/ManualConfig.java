package com.le.source_code_springboot_project.configuration;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * @author 程序员阿乐
 * @version 1.0
 * @date 2025-08-09
 * @description
 */

@Configuration
@EnableTransactionManagement// 启用声明式事务管理
public class ManualConfig {

    @Bean
    public DataSource dataSource() {
        DataSource dataSource = DataSourceBuilder.create()
                .driverClassName("com.mysql.cj.jdbc.Driver")
                .url("jdbc:mysql://localhost:3306/source_code_study?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8")
                .username("root")
                .password("root123456").build();
        return dataSource;
    }

    // 2. 手动配置SqlSessionFactory
    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactory = new SqlSessionFactoryBean();
        sqlSessionFactory.setDataSource(dataSource);
        // 手动配置关键参数（自动配置会处理这些）：
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath:mapper/*.xml");
        sqlSessionFactory.setMapperLocations(resources); // XML映射文件位置
        // factoryBean.setMapperLocations(...);    // XML映射文件位置
        // factoryBean.setTypeAliasesPackage(...); // 实体类别名包
        // factoryBean.setConfiguration(mybatisConfig); // MyBatis全局配置
        return sqlSessionFactory.getObject();
    }

    // 3. 手动配置事务管理器
    @Bean
    public PlatformTransactionManager txManager() {
        return new DataSourceTransactionManager(dataSource()); // 基于数据源的事务管理器
    }

    // 4、手动指定sqlSessionTemplate
    @Bean
    public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }

}
