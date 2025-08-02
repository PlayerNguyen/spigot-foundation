package com.github.playernguyen.foundation.essentials.db.config;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Setter
@Getter
@RequiredArgsConstructor
public class ApplicationConfigTest {

    private BaseDatabaseConfig database;

}
