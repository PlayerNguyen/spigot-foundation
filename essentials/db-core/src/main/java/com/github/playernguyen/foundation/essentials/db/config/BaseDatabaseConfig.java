package com.github.playernguyen.foundation.essentials.db.config;

import com.github.playernguyen.foundation.essentials.db.model.type.DatabaseConfigType;
import lombok.Getter;
import lombok.Setter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@Setter
@ConfigSerializable
public class BaseDatabaseConfig {

    private DatabaseConfigType type;
    private SqliteDatabaseConfig sqlite;
    private MySQLDatabaseConfig mysql;

    private String hostname;
    private Integer port;
    private final Integer maxPoolSize = 12;
}
