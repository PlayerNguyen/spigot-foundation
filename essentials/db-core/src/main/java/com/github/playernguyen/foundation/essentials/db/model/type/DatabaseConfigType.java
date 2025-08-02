package com.github.playernguyen.foundation.essentials.db.model.type;

import java.util.Objects;

public enum DatabaseConfigType {

    SQLITE,
    MYSQL;

    public static DatabaseConfigType from(String s) {
        Objects.requireNonNull(s, "Database type string must not be null");

        for (DatabaseConfigType type : values()) {
            if (type.name().equalsIgnoreCase(s)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown database type: " + s);
    }


}
