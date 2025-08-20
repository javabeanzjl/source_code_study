package com.le.source_code_springboot_project.service;

import com.le.source_code_springboot_project.entity.User;
import com.le.source_code_springboot_project.mapper.UserMapper;
import com.le.source_code_springboot_project.utils.ConnectionTracker;
import org.aspectj.lang.reflect.NoSuchPointcutException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.ConnectionHolder;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.transaction.support.TransactionTemplate;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/3/14  8:21
 */
@Service
public class UserService {

    private final TransactionTemplate transactionTemplate;

    private final UserMapper userMapper;

    private final DataSource dataSource;

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UserService(TransactionTemplate transactionTemplate, UserMapper userMapper, DataSource dataSource, JdbcTemplate jdbcTemplate) {
        this.transactionTemplate = transactionTemplate;
        this.userMapper = userMapper;
        this.dataSource = dataSource;
        this.jdbcTemplate = jdbcTemplate;
    }

    public void doSomething() {
        transactionTemplate.execute(status -> {
            try {
                // 如果所有操作都成功，事务将在方法结束时自动提交
            } catch (Exception e) {
                status.setRollbackOnly();
                throw e;
            }
            return null;// 返回值不是必须的
        });
    }

    public List<User> getAllUser() {
        return userMapper.getAllUser();
    }

    @Transactional
    public Integer register(User user) {
        Integer i = userMapper.insertUser(user);
        if ("error".equals(user.getUserAccount())) {
            throw new RuntimeException("测试事务回滚");
        }
        return i;
    }

    @Transactional
    public void debugTransactionTiming(User user) throws SQLException {
        // 获取当前事务状态
        boolean txActive = TransactionSynchronizationManager.isActualTransactionActive();
        System.out.println("业务方法内部 - 事务状态: " + txActive);

        ConnectionHolder holder = (ConnectionHolder) TransactionSynchronizationManager.getResource(dataSource);
        System.out.println("连接持有器: " + holder != null);

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void beforeCommit(boolean readOnly) {
                        System.out.println("事务即将提交！");
                    }
                });

        // 验证事务同步器
        System.out.println("事务同步器数量: " +
                TransactionSynchronizationManager.getSynchronizations().size()); // >0

        // 获取连接状态
        Connection conn = DataSourceUtils.getConnection(dataSource);
        System.out.println("业务方法内部 - 自动提交状态: " + conn.getAutoCommit());
        System.out.println("事务状态：" + conn.getTransactionIsolation());

        userMapper.insertUser(user);
    }

    @Transactional
    public User getUserById(Long id) {
        return userMapper.getUserById(id);
    }

    @Transactional
    public void multiInsert() {
        User user1 = new User();
        user1.setUserAccount("user1");
        user1.setUserPassword("password1");
        User user2 = new User();
        user2.setUserAccount("user2");
        user2.setUserPassword("password2");
        trackJdbcOperation(user1);
        trackJdbcOperation(user2);

        trackJdbcOperation("JdbcTemplate操作");

        ConnectionTracker.printTrackRecord();
    }

    private void trackJdbcOperation(String opName) {
        try {
            Connection conn = DataSourceUtils.getConnection(dataSource);
            ConnectionTracker.track(opName, conn);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void trackJdbcOperation(User user) {
        try {
            System.out.println("操作: 插入用户" + user.getUserAccount());
            Connection conn = DataSourceUtils.getConnection(dataSource);
            ConnectionTracker.track("操作: 插入用户", conn);
            userMapper.insertUser(user);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Transactional
    public void verifySingleTxConnection() {
        User user1 = new User();
        user1.setUserAccount("user1");
        user1.setUserPassword("password1");
        User user2 = new User();
        user2.setUserAccount("user2");
        user2.setUserPassword("password2");

        // 获取当前事务连接
        Connection txConn = DataSourceUtils.getConnection(dataSource);

        // 记录初始连接
        ConnectionTracker.track("初始连接", txConn);

        // 操作1：MyBatis操作
        userMapper.insertUser(user1);
        ConnectionTracker.track("MyBatis操作后",
                DataSourceUtils.getConnection(dataSource));

        // 操作2：JdbcTemplate操作
        jdbcTemplate.update("INSERT INTO user(userAccount, userPassword) VALUES(?,?)", "Jdbc_User2", "123456");
        ConnectionTracker.track("JdbcTemplate操作后",
                DataSourceUtils.getConnection(dataSource));

        // 操作3：直接使用连接
        try (Statement stmt = txConn.createStatement()) {
            stmt.executeUpdate("INSERT INTO user(userAccount, userPassword) VALUES('123124','231231234')");
            ConnectionTracker.track("直接连接操作后", txConn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // 打印结果
        ConnectionTracker.printTrackRecord();
    }

    @Transactional(rollbackFor = NoClassDefFoundError.class)
    public void testRollbackFor() throws NoSuchPointcutException {
        User user = new User();
        user.setUserAccount("user1");
        user.setUserPassword("password1");
        if ("user1".equals(user.getUserAccount())) {
            throw new NoSuchPointcutException("测试事务回滚");
        }
    }
}
