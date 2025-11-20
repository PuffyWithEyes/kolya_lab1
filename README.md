# Запуск

```shell
mvn compile exec:java -Dexec.mainClass="com.nicko.Main"
```

# `Song.java` - Класс сущности (Entity)

```java
public class Song {
    private Integer id;
    private String title;
    private Integer lengthSeconds;
    // конструкторы, геттеры, сеттеры, toString()
}
```

Представляет объект песни в коде:

 - **id** - уникальный идентификатор (генерируется базой данных)

 - **title** - название песни

 - **lengthSeconds** - длительность в секундах

 - **Методы** - обеспечивают доступ к полям и преобразование в строку

# `SongRepository.java` - Класс для работы с базой данных

```java
public class SongRepository {
    public int save(Song song) { /* вставка */ }
    public Optional<Song> findById(int id) { /* поиск по ID */ }
    public List<Song> findAll() { /* все записи */ }
    public boolean update(Song song) { /* обновление */ }
    public void deleteById(int id) { /* удаление */ }
}
```

Реализует CRUD-операции (Create, Read, Update, Delete):

 - `save()` - сохраняет новую песню, возвращает её ID

 - `findById()` - ищет песню по ID, возвращает Optional (может быть пустым)

 - `findAll()` - возвращает список всех песен

 - `update()` - обновляет существующую песню, возвращает успех/неудачу

 - `deleteById()` - удаляет песню по ID

Все методы идемпотентны - многократный вызов дает одинаковый результат

# `DatabaseMigrator.java` - Класс для управления миграциями БД

```java
public class DatabaseMigrator {
    public static void runMigrations(HikariDataSource dataSource) {
        // Создает таблицы при их отсутствии
    }
}
```

Отвечает за применение миграций базы данных:

 - Проверяет текущее состояние схемы БД

 - Создает недостающие таблицы и структуры

 - Ведет журнал примененных изменений

 - Гарантирует, что структура БД соответствует коду

# `db.changelog-master.xml` - Главный файл миграций

```xml
<createTable tableName="song" schemaName="schema_14">
    <column name="id" type="SERIAL" primaryKey="true"/>
    <column name="title" type="VARCHAR(255)"/>
    <column name="length_seconds" type="INTEGER"/>
</createTable>
```

Описывает структуру таблицы в БД:

 - **createTable** - команда создания таблицы

 - **column** - определение колонок с типами данных и ограничениями

 - **SERIAL** - автоинкрементируемый первичный ключ

 - **VARCHAR(255)** - строка переменной длины

 - **INTEGER** - целое число

# `Main.java` - Главный класс приложения

```java
public class Main {
    public static void main(String[] args) {
        // 1. Настройка подключения к БД
        // 2. Запуск миграций
        // 3. Демонстрация всех операций CRUD
        // 4. Очистка ресурсов
    }
}
```

Точка входа в приложение, демонстрирует работу:

 - **Настройка `HikariCP`** - конфигурация пула соединений

 - **Запуск миграций** - подготовка структуры БД

 - **Тестирование репозитория** - последовательный вызов всех CRUD-методов

 - **Демонстрация результатов** - вывод в консоль для проверки работы

# Взаимодействие файлов:

```text
Main.java → DatabaseMigrator.java → db.changelog-master.xml (создает таблицу)
     ↓
SongRepository.java (работает с БД через HikariCP)
     ↓
Song.java (передает данные между слоями)
     ↓
PostgreSQL БД (хранит данные)
```

# Что означает знак `?` в запросах?

Знак `?` в запросах нужен для того, чтобы понять, куда подставлять тот или иной элемент. Но почему нельзя просто взять строку и создать запрос с помощью:
```java
String msg = "Строка 0" + someData + "Строка 1"
```
??? Запросы следующего типа:
```java
"DELETE FROM schema_13.album WHERE id = ?";
```
защищают нас от SQL *инъекций*, вызванных с помошью **Escape-последовательностей**, поэтому мы полагаемся на библиотеку для генерации запроса, а не самостоятельно (хотя можно сделать самому, просто геморно)
