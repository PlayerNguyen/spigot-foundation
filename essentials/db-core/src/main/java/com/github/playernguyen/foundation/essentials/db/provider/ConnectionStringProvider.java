package com.github.playernguyen.foundation.essentials.db.provider;

import com.github.playernguyen.foundation.essentials.db.config.BaseDatabaseConfig;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConnectionStringProvider {

    private final BaseDatabaseConfig config;

    public String getSqliteJdbcUrl() {
        return String.format("jdbc:sqlite:%s", config.getSqlite().getFilename());
    }

    public String getMySqlJdbcUrl() {
        return String.format("jdbc:mysql://%s:%s@%s:%d/%s",
                config.getMysql().getUsername(),
                config.getMysql().getPassword(),
                config.getHostname(),
                config.getPort(),
                config.getMysql().getDatabase()
        );
    }

}
