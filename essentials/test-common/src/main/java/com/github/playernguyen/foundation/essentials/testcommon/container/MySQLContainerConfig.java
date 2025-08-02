package com.github.playernguyen.foundation.essentials.testcommon.container;

import org.testcontainers.containers.MySQLContainer;

public class MySQLContainerConfig {

    private static final String DATABASE_NAME = "testdb";
    private static MySQLContainer<?> container;

    public static synchronized void start() {
        if (container != null && container.isRunning()) return;

        container = new MySQLContainer<>("mysql:8.4")
                .withDatabaseName(DATABASE_NAME)
                .withUsername("testuser")
                .withPassword("testpass");

        container.start();
    }

    public static String getJdbcUrl() {
        if (container == null || !container.isRunning()) {
            throw new IllegalStateException("MySQL container is not started");
        }
        return container.getJdbcUrl();
    }

    public static String getUsername() {
        return container.getUsername();
    }

    public static String getPassword() {
        return container.getPassword();
    }

    public static String getHost() {
        return container.getHost();
    }

    public static Integer getPort() {
        return container.getMappedPort(3306);
    }

    public static String getDatabaseName() {
        return container.getDatabaseName();
    }

    public static void stop() {
        if (container != null) container.stop();
    }

}
