package com.github.playernguyen.foundation.essentials.db.config;

import lombok.Data;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Data
@ConfigSerializable
public class SqliteDatabaseConfig {

    private String filename;

}
