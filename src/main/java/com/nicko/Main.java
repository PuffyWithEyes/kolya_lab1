package com.nicko;

import java.util.Optional;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class Main {
	public static void main(String[] args) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/labs");
        config.setUsername("student_14");
        config.setPassword("TzlusPhoqjCNTu");
        config.setSchema("schema_14");

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);

        try (HikariDataSource dataSource = new HikariDataSource(config)) {
            // Запуск миграций
            DatabaseMigrator.runMigrations(dataSource);

            SongRepository repository = new SongRepository(dataSource);

            // Тестирование CRUD операций
            System.out.println("=== СОЗДАНИЕ ===");
            Song newSong = new Song("Тестовая песенка", 120);
            int newId = repository.save(newSong);
            System.out.println("Создана запись с ID: " + newId);

            System.out.println("\n=== ЧТЕНИЕ ===");
            Optional<Song> found = repository.findById(newId);
            found.ifPresent(song -> System.out.println("Найдена: " + song));

            System.out.println("\n=== ОБНОВЛЕНИЕ ===");
            Song updatedSong = new Song("Обновленная песенка", 150);
            updatedSong.setId(newId);
            boolean isUpdated = repository.update(updatedSong);
            System.out.println("Обновление: " + (isUpdated ? "успешно" : "не удалось"));

            System.out.println("\n=== ПРОВЕРКА ОБНОВЛЕНИЯ ===");
            repository.findById(newId).ifPresent(System.out::println);

            System.out.println("\n=== НАЙТИ ВСЕ ===");
            repository.findAll().forEach(System.out::println);

            System.out.println("\n=== УДАЛЕНИЕ ===");
            repository.deleteById(newId);
            System.out.println("Запись удалена");

            System.out.println("\n=== ПРОВЕРКА УДАЛЕНИЯ ===");
            Optional<Song> deleted = repository.findById(newId);
            System.out.println("Поиск удаленной записи: " +
                (deleted.isPresent() ? "найдена" : "не найдена"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}