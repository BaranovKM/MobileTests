package db;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Конфигурация подключения к базе данных.
 *
 * <p>Загружает параметры из {@code databases.properties} при первом обращении к классу.
 * Поддерживаемый формат файла:</p>
 * <pre>
 *   user.login=${DB_USER_LOGIN}
 *   user.password=${DB_USER_PASS}
 *   {dbName}.url=jdbc:postgresql://host:port/dbname
 *   {dbName}.max.pool.size=50
 *   {dbName}.max.lifetime=1800000
 * </pre>
 *
 * <p>Параметры {@code user.login} и {@code user.password} — глобальные учётные данные
 * для всех баз. Параметры {@code url}, {@code max.pool.size} и {@code max.lifetime}
 * задаются для каждой базы отдельно по имени.</p>
 *
 * <p>Кэш конфигураций: результаты {@link #getConfig(String)} кэшируются в {@code ConcurrentHashMap}.
 *
 * <p>Пример использования:</p>
 * <pre>{@code
 *   DatabaseConfig config = DatabaseConfig.getConfig("clients");
 * }</pre>
 */
public class DatabaseConfig {

    private static final Properties PROPERTIES = new Properties();
    private static final Map<String, DatabaseConfig> CONFIGS = new ConcurrentHashMap<>();
    private static volatile boolean propertiesLoaded = false;

    private final String jdbcUrl;
    private final String username;
    private final String password;
    private final int maxPoolSize;
    private final long maxLifetime;

    static {
        loadProperties();
    }

    private DatabaseConfig(Builder builder) {
        this.jdbcUrl = builder.jdbcUrl;
        this.username = builder.username;
        this.password = builder.password;
        this.maxPoolSize = builder.maxPoolSize;
        this.maxLifetime = builder.maxLifetime;
    }

    /**
     * Загружает databases.properties при первом обращении к классу.
     */
    private static synchronized void loadProperties() {
        if (propertiesLoaded) {
            return;
        }
        try (InputStream is = DatabaseConfig.class.getClassLoader()
                .getResourceAsStream("databases.properties")) {
            if (is != null) {
                PROPERTIES.load(is);
            } else {
                throw new IllegalStateException("databases.properties not found on classpath");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load databases.properties", e);
        }
        propertiesLoaded = true;
    }

    /**
     * Получает конфигурацию по имени базы данных.
     *
     * @param dbName имя базы данных (ключ в properties, например "clients")
     * @return DatabaseConfig
     */
    public static DatabaseConfig getConfig(String dbName) {
        return CONFIGS.computeIfAbsent(dbName, DatabaseConfig::createConfig);
    }

    /**
     * Создаёт конфигурацию для указанной БД из properties.
     */
    private static DatabaseConfig createConfig(String dbName) {
        //TODO: add upload creds from ci/cd secrets
        return new Builder()
                .username(PROPERTIES.getProperty("user.login"))
                .password(PROPERTIES.getProperty("user.password"))
                .jdbcUrl(PROPERTIES.getProperty(dbName + ".url"))
                .maxPoolSize(Integer.parseInt(PROPERTIES.getProperty(dbName + ".max.pool.size")))
                .maxLifetime(Integer.parseInt(PROPERTIES.getProperty(dbName + ".max.lifetime")))
                .build();
    }

    // Getters

    public String getJdbcUrl() {
        return jdbcUrl;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    public long getMaxLifetime() {
        return maxLifetime;
    }

    /**
     * Builder для DatabaseConfig.
     */
    public static class Builder {
        private String jdbcUrl;
        private String username;
        private String password;
        private int maxPoolSize = 10;
        private long maxLifetime = 600000;

        public Builder jdbcUrl(String jdbcUrl) {
            this.jdbcUrl = jdbcUrl;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder maxPoolSize(int maxPoolSize) {
            this.maxPoolSize = maxPoolSize;
            return this;
        }

        public Builder maxLifetime(long maxLifetime) {
            this.maxLifetime = maxLifetime;
            return this;
        }

        public DatabaseConfig build() {
            return new DatabaseConfig(this);
        }
    }
}
