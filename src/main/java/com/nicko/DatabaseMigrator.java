package com.nicko;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;

import java.sql.Connection;

import com.zaxxer.hikari.HikariDataSource;

public class DatabaseMigrator {
	public static void runMigrations(HikariDataSource dataSource) {
        try (Connection connection = dataSource.getConnection()) {
            Database database = DatabaseFactory.getInstance()
                    .findCorrectDatabaseImplementation(new JdbcConnection(connection));

            try (Liquibase liquibase = new Liquibase(
                    "db/changelog/db.changelog-master.xml",
                    new ClassLoaderResourceAccessor(),
                    database
            )) {
                liquibase.update("");
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка выполнения миграций", e);
        }
    }
}
