package com.github.playernguyen.foundation.essentials.db;

import com.github.playernguyen.foundation.essentials.db.config.ApplicationConfigTest;
import com.github.playernguyen.foundation.essentials.db.config.BaseDatabaseConfig;
import com.github.playernguyen.foundation.essentials.db.config.MySQLDatabaseConfig;
import com.github.playernguyen.foundation.essentials.db.model.type.DatabaseConfigType;
import com.github.playernguyen.foundation.essentials.db.pool.DatabasePool;
import com.github.playernguyen.foundation.essentials.testcommon.container.MySQLContainerConfig;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySQLDatabasePoolTest {

    @BeforeAll
    public static void setup() {
        MySQLContainerConfig.start();
    }

    @AfterAll
    public static void close() {
        MySQLContainerConfig.stop();
    }

    @Test
    void testConnectionWithMySQL() throws SQLException {
        // Arrange
        BaseDatabaseConfig baseDatabaseConfig = buildDatabaseConfig();

        // Act
        DatabasePool databasePool = new DatabasePool(baseDatabaseConfig);

        // Arrange
        Assertions.assertDoesNotThrow(() -> databasePool.getDataSource().getConnection());
    }

    @Test
    void testQueryWithMySQL() throws SQLException {
        // Arrange
        BaseDatabaseConfig baseDatabaseConfig = buildDatabaseConfig();

        // Act
        DatabasePool databasePool = new DatabasePool(baseDatabaseConfig);

        // Arrange
        Assertions.assertDoesNotThrow(() -> {
            try (Connection connection = databasePool.getDataSource().getConnection()) {
                try (PreparedStatement preparedStatement = connection
                        .prepareStatement("CREATE TABLE a (id INT NOT NULL);")) {
                    preparedStatement.execute();
                }
            }
        });
    }

    private BaseDatabaseConfig buildDatabaseConfig() {
        BaseDatabaseConfig baseDatabaseConfig = new BaseDatabaseConfig();
        baseDatabaseConfig.setHostname(MySQLContainerConfig.getHost());
        baseDatabaseConfig.setPort(MySQLContainerConfig.getPort());
        baseDatabaseConfig.setType(DatabaseConfigType.MYSQL);

        MySQLDatabaseConfig mySQLDatabaseConfig = new MySQLDatabaseConfig();
        mySQLDatabaseConfig.setUsername(MySQLContainerConfig.getUsername());
        mySQLDatabaseConfig.setPassword(MySQLContainerConfig.getPassword());
        mySQLDatabaseConfig.setDatabase(MySQLContainerConfig.getDatabaseName());

        baseDatabaseConfig.setMysql(mySQLDatabaseConfig);
        ApplicationConfigTest applicationConfigTest = new ApplicationConfigTest();

        applicationConfigTest.setDatabase(baseDatabaseConfig);
        return baseDatabaseConfig;
    }

}
