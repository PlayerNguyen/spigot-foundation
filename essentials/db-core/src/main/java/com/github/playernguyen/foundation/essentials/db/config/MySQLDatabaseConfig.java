package com.github.playernguyen.foundation.essentials.db.config;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Setter
@Getter
@ConfigSerializable
public class MySQLDatabaseConfig {

    private String database;
    private String username;
    private String password;

}
