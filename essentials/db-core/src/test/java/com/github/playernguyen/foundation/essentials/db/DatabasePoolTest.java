package com.github.playernguyen.foundation.essentials.db;

import com.github.playernguyen.foundation.essentials.db.config.ApplicationConfigTest;
import com.github.playernguyen.foundation.essentials.db.pool.DatabasePool;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.hocon.HoconConfigurationLoader;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DatabasePoolTest {

    public static <T> T loadConfig(Path path, Class<T> configClass) {
        try {
            HoconConfigurationLoader loader = HoconConfigurationLoader.builder()
                    .path(path)
                    .build();

            ConfigurationNode root = loader.load();

            return root.get(configClass);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config", e);
        }
    }

    @Test
    public void testConnectionWithSqliteSuccessfully() throws URISyntaxException {
        // Arrange
        Path path = Paths.get(getClass().getClassLoader().getResource("config/database.conf").toURI());
        ApplicationConfigTest applicationConfigTest = loadConfig(path, ApplicationConfigTest.class);
        DatabasePool databasePool = new DatabasePool(applicationConfigTest.getDatabase());

        // Act and assert
        Assertions.assertDoesNotThrow(() -> databasePool.getDataSource().getConnection());
    }

}
