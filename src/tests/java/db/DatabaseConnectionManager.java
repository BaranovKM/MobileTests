package db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Менеджер подключений к базе данных
 * <p>
 * Управляет пулами подключений к нескольким базам данных. Каждая БД регистрируется
 * по уникальному имени и получает изолированный пул соединений.
 *
 * <p>Пример использования:</p>
 * <pre>{@code
 * try (Connection conn = DatabaseConnectionManager.getInstance()
 *         .getConnection("clients")) {
 *     ResultSet rs = conn.createStatement()
 *         .executeQuery("SELECT * FROM users WHERE id = 42");
 * }
 *
 * DatabaseConnectionManager.getInstance().close();
 * }</pre>
 *
 * <p>Потокобезопасен: {@code HikariDataSource} и {@code ConcurrentHashMap}
 * обеспечивают безопасную работу из нескольких потоков.</p>
 */
public class DatabaseConnectionManager implements AutoCloseable {

    private static final DatabaseConnectionManager INSTANCE = new DatabaseConnectionManager();

    private final Map<String, HikariDataSource> dataSources = new ConcurrentHashMap<>();

    private DatabaseConnectionManager() {
    }

    /**
     * Возвращает единственный экземпляр менеджера.
     */
    public static DatabaseConnectionManager getInstance() {
        return INSTANCE;
    }

    private HikariDataSource createDataSource(DatabaseConfig config) {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(config.getJdbcUrl());
        hikariConfig.setUsername(config.getUsername());
        hikariConfig.setPassword(config.getPassword());
        hikariConfig.setMaximumPoolSize(config.getMaxPoolSize());
        hikariConfig.setMaxLifetime(config.getMaxLifetime());
        return new HikariDataSource(hikariConfig);
    }

    /**
     * Получает подключение из пула для указанной базы данных.
     *
     * <p>Если база не зарегистрирована, выполняется ленивая регистрация
     * через {@link DatabaseConfig#getConfig(String)}.</p>
     *
     * <p>Возвращённое соединение нужно обязательно закрыть — это вернёт
     * соединение в пул, а не закроет его физически.</p>
     *
     * @param dbName имя базы данных
     * @return готовое к использованию JDBC-соединение
     * @throws SQLException если пул закрыт
     */
    public Connection getConnection(String dbName) throws SQLException {
        HikariDataSource dataSource = dataSources.computeIfAbsent(dbName,
            name -> {
                DatabaseConfig config = DatabaseConfig.getConfig(name);
                return createDataSource(config);
            });
        return dataSource.getConnection();
    }

    /**
     * Закрывает все пулы подключений и освобождает ресурсы.
     *
     * <p>После вызова все полученные соединения становятся недействительными.
     * Метод безопасен для многократного вызова — повторные вызовы игнорируются
     * после первой очистки.</p>
     *
     * @implNote Реализует {@link AutoCloseable} для использования в try-with-resources.
     */
    public void close() {
        for (Map.Entry<String, HikariDataSource> entry : dataSources.entrySet()) {
            try {
                HikariDataSource dataSource = entry.getValue();
                if (!dataSource.isClosed()) {
                    dataSource.close();
                }
            } catch (Exception e) {
                // ignore
            }
        }
        dataSources.clear();
    }
}
