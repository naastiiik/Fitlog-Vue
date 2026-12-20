package com.fitlog.config;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

public final class DatabaseConfig {
    private DatabaseConfig() {
    }

    public static DriverManagerDataSource getDataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl(System.getenv().getOrDefault(
                "FITLOG_DB_URL",
                "jdbc:postgresql://localhost:5432/fitlog-vue"
        ));
        dataSource.setUsername(System.getenv().getOrDefault(
                "FITLOG_DB_USERNAME",
                "postgres"
        ));
        dataSource.setPassword(System.getenv().getOrDefault(
                "FITLOG_DB_PASSWORD",
                "postgres"
        ));

        return dataSource;
    }
}
