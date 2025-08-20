package com.le.source_code_springboot_project.controller;

import com.le.source_code_springboot_project.entity.User;
import com.le.source_code_springboot_project.service.UserService;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/2/28  10:41
 */
@RestController
@RequestMapping("/hello")
public class HelloController {

    @Resource
    private UserService userService;

    public HelloController() {
    }

    @InitBinder
    public void initBinder(WebDataBinder webDataBinder) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);
        webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, false));
    }
    
    @GetMapping("/hello")
    @ResponseBody
    public String test(Date date) {
        System.out.println("aaa");
        return date.toString();
    }

    @GetMapping("/he")
    public String testJsp() {
        return "aaabbb";
    }
    
    
    @GetMapping("/name")
    @ResponseBody
    public String testRequestMapping(@RequestParam("name") String name) {
        return name + "jiLe";
    }
    
    @GetMapping("/map")
    @ResponseBody
    public Map testMap() {
        Map map = new HashMap();
        map.put("name", "zhangsna");
        return map;
    }

    @GetMapping("/list")
    public List<User> getAllUser() {
        return userService.getAllUser();
    }

    @PostMapping("/register")
    public String userRegister() {
        User user = new User();
        user.setUserAccount("error");
        user.setUserPassword("123456");
        try {
            userService.register(user);
        } catch (Exception e) {
            System.out.println("事务处理失败");
        }
        return "事务处理成功";
    }

    @GetMapping("/get/id")
    public User getUserById(@RequestParam("id") Long id) {
        User user = userService.getUserById(1L);
        System.out.println(user);
        return user;
    }
}
