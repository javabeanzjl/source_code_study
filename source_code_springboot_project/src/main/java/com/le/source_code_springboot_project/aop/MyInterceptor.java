package com.le.source_code_springboot_project.aop;

import com.le.source_code_springboot_project.service.OrderService;
import com.le.source_code_springboot_project.service.OrderServiceImpl;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/5/14  8:57
 */
@Component
public class MyInterceptor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof OrderService) {
            OrderService orderService = new OrderServiceImpl();
            Object proxyInstance = Proxy.newProxyInstance(orderService.getClass().getClassLoader(),
                    orderService.getClass().getInterfaces(), new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                            // 在调用目标方法之前，可以添加额外的逻辑
                            System.out.println("方法调用之前的操作");

                            // 调用目标对象的方法
                            Object result = method.invoke(bean, args);

                            // 在调用目标方法之后，可以添加额外的逻辑
                            System.out.println("方法调用之后的操作");

                            return result;
                        }
                    });
            return proxyInstance;
        }
        return bean;
    }
}
