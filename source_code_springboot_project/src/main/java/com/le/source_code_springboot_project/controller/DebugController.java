package com.le.source_code_springboot_project.controller;

import com.le.source_code_springboot_project.entity.User;
import com.le.source_code_springboot_project.service.UserService;
import org.aspectj.lang.reflect.NoSuchPointcutException;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

/**
 * @author 程序员阿乐
 * @version 1.0
 * @date 2025-08-09
 * @description
 */
@RestController("/debug")
public class DebugController {

    private final SqlSessionTemplate session;
    private final UserService userService;

    public DebugController(SqlSessionTemplate session, UserService userService) {
        this.session = session;
        this.userService = userService;
    }

    @GetMapping("/session")
    public List<Object> debug() {
        // 使用命名空间中的查询方案
        return session.selectList("com.le.source_code_springboot_project.mapper.UserMapper.getAllUser");
    }

    @PostMapping("/rollback")
    public void testRollBack() {
        User user = new User();
        user.setUserAccount("lisi");
        user.setUserPassword("1231231");
        try {
            userService.debugTransactionTiming(user);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/multi")
    public String testMultiOperation() {
        userService.verifySingleTxConnection();
        return "验证完毕";
    }

    @PostMapping("/rollbackFor")
    public String testRollbackFor() throws NoSuchPointcutException {
        userService.testRollbackFor();
        return "验证完毕";
    }
}
