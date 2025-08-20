package com.le.source_code_springboot_project;

import com.le.source_code_springboot_project.controller.HelloController;
import com.le.source_code_springboot_project.entity.LifecycleDemoBean;
import com.le.source_code_springboot_project.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.mockito.Mockito.mock;

@SpringBootTest
class SourceCodeSpringbootProjectApplicationTests {

    @Autowired
    private ApplicationContext context;
    
    @Autowired
    private OrderService orderService;
    
    @Test
    void contextLoads() {
        HelloController helloController = mock(HelloController.class);
        System.out.println(helloController.testRequestMapping("啊"));
    }

    @Test
    public void testBeanLifecycle() {
        System.out.println("获取LifecycleDemoBean实例...");
        LifecycleDemoBean bean = context.getBean(LifecycleDemoBean.class);
    }

    @Test
    public void testMyOrderService() {
        System.out.println(orderService.getOrderId());
    }

}
