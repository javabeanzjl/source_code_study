package com.le.source_code_springboot_project.utils;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author 程序员阿乐
 * @version 1.0
 * @date 2025-08-10
 * @description 事务连接工具类
 */
public class ConnectionTracker {

    private static final ThreadLocal<Map<String, Connection>> connections = new ThreadLocal<>();

    public static void track(String operation, Connection conn) {
        Map<String, Connection> map = connections.get();
        if (map == null) {
            map = new LinkedHashMap<>();
            connections.set(map);
        }
        map.put(operation, conn);
    }

    public static void printTrackRecord() {
        Map<String, Connection> map = connections.get();
        if (map != null) {
            System.out.println("============连接追踪报告===========");

            map.forEach((op, conn) -> {
                try {
                    System.out.printf("操作: %-20s | 连接: %s | 自动提交: %b | 隔离级别: %d%n",
                            op,
                            conn,
                            conn.getAutoCommit(),
                            conn.getTransactionIsolation());

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            });
        }
    }
}
