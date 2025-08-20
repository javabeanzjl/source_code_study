package com.le.source_code_springboot_project.service;

import org.springframework.stereotype.Service;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/5/14  9:02
 */
@Service
public class OrderServiceImpl implements OrderService{
    @Override
    public String getOrderId() {
        System.out.println("执行获取订单逻辑");
        return "order-100";
    }
}
