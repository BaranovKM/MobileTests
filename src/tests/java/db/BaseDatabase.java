package db;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Базовый абстрактный класс для работы с базой данных в тестах.
 * <p>
 * Использует {@code HikariCP} через {@link DatabaseConnectionManager} для управления пулом подключений.
 * Каждый запрос автоматически получает подключение из пула, выполняет операцию
 * и возвращает подключение обратно в пул.
 * <p>
 * Поддерживаемые операции:
 * <ul>
 *   <li>{@link #query(String, Object...)} — SELECT запросы, возвращает {@code List<Map>}</li>
 *   <li>{@link #executeUpdate(String, Object...)} — INSERT / UPDATE / DELETE, возвращает affected rows</li>
 *   <li>{@link #insertAndGetId(String, Object...)} — INSERT с возвратом сгенерированного ID</li>
 * </ul>
 * <p>
 * Все SQL-запросы должны использовать параметризованные формы ({@code ?})
 * для корректной подстановки параметров и избежания ошибок экранирования
 * <p>
 * Пример использования:
 * <pre>{@code
 * public class UserRepository extends BaseDatabase {
 *     public UserRepository(DatabaseConnectionManager manager) {
 *         super(manager, "user-db");
 *     }
 *
 *     public Map<String, Object> findById(long userId) {
 *         List<Map<String, Object>> rows = query(
 *             "SELECT id, login, email FROM users WHERE id = ?", userId);
 *         return rows.isEmpty() ? null : rows.get(0);
 *     }
 * }
 * }</pre>
 *
 */
public abstract class BaseDatabase {

    protected final String dbName;
    protected final DatabaseConnectionManager connectionManager;
    protected DatabaseHelper dbHelper;
    protected Connection connection;

    /**
     * Создаёт класс базы данных, регистрируя имя базы данных для последующих подключений.
     * <p>
     * Имя базы данных ({@code dbName}) должно соответствовать зарегистрированному
     * в {@code DatabaseConnectionManager} ключу (например, {@code "default"}, {@code "user-db"}, {@code "card-db"}).
     *
     * @param connectionManager менеджер подключений (HikariCP pool manager)
     * @param dbName            имя базы данных для подключений
     * @throws IllegalArgumentException если {@code dbName} не зарегистрирован в {@code connectionManager}
     */
    protected BaseDatabase(DatabaseConnectionManager connectionManager, String dbName) {
        this.connectionManager = connectionManager;
        this.dbName = dbName;
    }

    /**
     * Получает подключение из пула и инициализирует {@link DatabaseHelper}.
     * <p>
     * Подключение берётся из {@code HikariCP} пула через {@code connectionManager}.
     * {@code dbHelper} создаётся однократно и переиспользуется. При повторных вызовах
     * без создания нового экземпляра класса старый {@code dbHelper} продолжает
     * работать с текущим подключением.
     *
     * @throws SQLException если не удалось получить подключение из пула
     */
    protected void openConnection() throws SQLException {
        connection = connectionManager.getConnection(dbName);
        if (dbHelper == null) {
            dbHelper = new DatabaseHelper(connection);
        }
    }

    /**
     * Возвращает подключение в пул и очищает состояние.
     * <p>
     * Вызов {@code close()} на подключении из {@code HikariCP} пула не закрывает
     * физическое соединение, а возвращает его в пул для повторного использования.
     * После вызова {@code dbHelper} и {@code connection} обнуляются.
     *
     * @throws SQLException если не удалось вернуть подключение в пул
     */
    protected void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
        dbHelper = null;
        connection = null;
    }

    /**
     * Выполняет SELECT запрос и возвращает результаты как список карт.
     * <p>
     * Автоматически открывает подключение, выполняет запрос и возвращает подключение в пул.
     * <p>
     * Пример:
     * <pre>{@code
     * List<Map<String, Object>> users = query(
     *     "SELECT id, login, email FROM users WHERE status = ?", "active");
     * // result: [{"id": 1, "login": "admin", "email": "admin@example.com"}, ...]
     * }</pre>
     *
     * @param sql    SQL SELECT запрос с параметрами ({@code ?})
     * @param params параметры запроса (подставляются вместо {@code ?} слева направо)
     * @return список строк в виде {@code List<Map<columnName, value>>}; пустой список если ничего не найдено
     * @throws SQLException если ошибка выполнения запроса или не удалось получить подключение
     */
    protected List<Map<String, Object>> query(String sql, Object... params) throws SQLException {
        try {
            openConnection();
            return dbHelper.query(sql, params);
        } finally {
            closeConnection();
        }
    }

    /**
     * Выполняет модифицирующий SQL запрос (INSERT, UPDATE или DELETE).
     * <p>
     * Автоматически открывает подключение, выполняет запрос и возвращает подключение в пул.
     * <p>
     * Пример:
     * <pre>{@code
     * int deleted = executeUpdate("DELETE FROM sessions WHERE user_id = ?", userId);
     * }</pre>
     *
     * @param sql    SQL INSERT / UPDATE / DELETE запрос с параметрами ({@code ?})
     * @param params параметры запроса (подставляются вместо {@code ?} слева направо)
     * @return количество затронутых (affected) строк
     * @throws SQLException если ошибка выполнения запроса или не удалось получить подключение
     */
    protected int executeUpdate(String sql, Object... params) throws SQLException {
        try {
            openConnection();
            return dbHelper.executeUpdate(sql, params);
        } finally {
            closeConnection();
        }
    }

    /**
     * Выполняет INSERT запрос и возвращает автоматически сгенерированный ID.
     * <p>
     * Автоматически открывает подключение, выполняет INSERT с {@code RETURN_GENERATED_KEYS}
     * и возвращает подключение в пул.
     * <p>
     * Пример:
     * <pre>{@code
     * long userId = insertAndGetId(
     *     "INSERT INTO users (login, email) VALUES (?, ?)", "admin", "admin@example.com");
     * }</pre>
     *
     * @param sql    SQL INSERT запрос с параметрами ({@code ?})
     * @param params параметры запроса (подставляются вместо {@code ?} слева направо)
     * @return сгенерированный ID первой вставленной строки
     * @throws SQLException если ошибка выполнения запроса, не удалось получить подключение
     *         или INSERT не вернул сгенерированный ID
     */
    protected long insertAndGetId(String sql, Object... params) throws SQLException {
        try {
            openConnection();
            return dbHelper.insertAndGetId(sql, params);
        } finally {
            closeConnection();
        }
    }
}
