package com.github.playernguyen.foundation.essentials.db.pool;

import com.github.playernguyen.foundation.essentials.db.config.BaseDatabaseConfig;
import com.github.playernguyen.foundation.essentials.db.model.type.DatabaseConfigType;
import com.github.playernguyen.foundation.essentials.db.provider.ConnectionStringProvider;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.Getter;

import javax.sql.DataSource;

public class DatabasePool {

    private final BaseDatabaseConfig config;
    @Getter
    private DataSource dataSource;
    private final ConnectionStringProvider connectionStringProvider;

    public DatabasePool(BaseDatabaseConfig config) {
        this.config = config;
        this.connectionStringProvider = new ConnectionStringProvider(config);

        this.loadDataSource();
    }

    private void loadDataSource() {
        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(getJdbcUrlFromConfig());
        hikariConfig.setMaximumPoolSize(config.getMaxPoolSize());

        this.dataSource = new HikariDataSource(hikariConfig);
    }

    private String getJdbcUrlFromConfig() {
        DatabaseConfigType databaseConfigType = DatabaseConfigType.from(config.getType().name());
        return switch (databaseConfigType) {
            case SQLITE -> connectionStringProvider.getSqliteJdbcUrl();
            case MYSQL -> connectionStringProvider.getMySqlJdbcUrl();
        };
    }

}
