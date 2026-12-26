package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Helper для работы с базой данных через PreparedStatement.
 * <p>
 * Обеспечивает:
 * - Безопасную работу с ресурсами (try-with-resources)
 * - Выполнение SELECT, INSERT, UPDATE, DELETE запросов
 * - Преобразование ResultSet в {@code List<Map<String, Object>>}
 * - Поддержку параметров в запросах (PreparedStatement)
 * - Управление транзакциями
 * <p>
 * Пример использования:
 * <pre>{@code
 * DatabaseHelper helper = new DatabaseHelper(dataSource.getConnection());
 *
 * // SELECT
 * List<Map<String, Object>> users = helper.query(
 *     "SELECT id, login FROM users WHERE status = ?", "active");
 *
 * // INSERT с возвратом ID
 * long userId = helper.insertAndGetId(
 *     "INSERT INTO users (login) VALUES (?)", "admin");
 *
 * // UPDATE
 * int updated = helper.executeUpdate(
 *     "UPDATE users SET status = ? WHERE id = ?", "inactive", userId);
 *
 * // Транзакция
 * helper.executeTransaction(() -> {
 *     helper.executeUpdate("INSERT INTO ...", ...);
 *     helper.executeUpdate("UPDATE ...", ...);
 * });
 * }</pre>
 * <p>
 * Все методы автоматически закрывают {@link PreparedStatement} и {@link ResultSet}.
 */
public class DatabaseHelper {

    private final Connection connection;

    /**
     * Создаёт helper с заданным подключением.
     * <p>
     * @throws NullPointerException если connection равен {@code null}
     */
    public DatabaseHelper(Connection connection) {
        this.connection = Objects.requireNonNull(connection, "Connection must not be null");
    }

    /**
     * Выполняет SELECT запрос и возвращает все строки результата.
     * <p>
     * Пример:
     * <pre>{@code
     * List<Map<String, Object>> rows = helper.query(
     *     "SELECT id, login, email FROM users WHERE status = ?", "active");
     * }</pre>
     *
     * @param sql    SQL SELECT запрос с параметрами ({@code ?})
     * @param params параметры запроса (подставляются вместо {@code ?})
     * @return список строк в виде {@code Map<column_name, value>}
     * @throws SQLException если ошибка выполнения запроса
     */
    public List<Map<String, Object>> query(String sql, Object... params) throws SQLException {
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            setParameters(pstmt, params);

            try (ResultSet rs = pstmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                List<Map<String, Object>> results = new ArrayList<>();
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = metaData.getColumnLabel(i);
                        row.put(columnName, rs.getObject(i));
                    }
                    results.add(row);
                }

                return results;
            }
        }
    }

    /**
     * Возвращает первую строку результата или {@code null} если строки отсутствуют.
     * <p>
     * Пример:
     * <pre>{@code
     * Map<String, Object> user = helper.getFirstRow(
     *     "SELECT * FROM users WHERE login = ?", "admin");
     * if (user != null) {
     *     long id = (Long) user.get("id");
     * }
     * }</pre>
     *
     * @param sql    SQL SELECT запрос с параметрами
     * @param params параметры запроса
     * @return первая строка результата или {@code null}
     * @throws SQLException если ошибка выполнения запроса
     */
    public Map<String, Object> getFirstRow(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> rows = query(sql, params);
        return rows.isEmpty() ? null : rows.get(0);
    }

    /**
     * Возвращает одно значение из первой строки первого столбца.
     * <p>
     * Пример:
     * <pre>{@code
     * Object value = helper.getSingleValue("SELECT COUNT(*) FROM users");
     * Object status = helper.getSingleValue(
     *     "SELECT status FROM users WHERE id = ?", userId);
     * }</pre>
     *
     * @param sql    SQL запрос с параметрами
     * @param params параметры запроса
     * @return значение первого столбца первой строки или {@code null}
     * @throws SQLException если ошибка выполнения запроса
     */
    public Object getSingleValue(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> rows = query(sql, params);
        if (rows.isEmpty()) return null;
        Map<String, Object> first = rows.get(0);
        return first.values().iterator().next();
    }

    /**
     * Выполняет INSERT, UPDATE или DELETE запрос.
     * <p>
     * Пример:
     * <pre>{@code
     * int updated = helper.executeUpdate(
     *     "UPDATE users SET status = ? WHERE id = ?", "inactive", userId);
     * }</pre>
     *
     * @param sql    SQL INSERT/UPDATE/DELETE запрос с параметрами
     * @param params параметры запроса
     * @return количество затронутых строк
     * @throws SQLException если ошибка выполнения запроса
     */
    public int executeUpdate(String sql, Object... params) throws SQLException {
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            setParameters(pstmt, params);
            return pstmt.executeUpdate();
        }
    }

    /**
     * Выполняет INSERT запрос и возвращает сгенерированный ID.
     * <p>
     * Пример:
     * <pre>{@code
     * long userId = helper.insertAndGetId(
     *     "INSERT INTO users (login, email) VALUES (?, ?)", "admin", "admin@example.com");
     * }</pre>
     *
     * @param sql    SQL INSERT запрос с параметрами
     * @param params параметры запроса
     * @return сгенерированный ID первой строки
     * @throws SQLException если ошибка выполнения или не сгенерирован ID
     */
    public long insertAndGetId(String sql, Object... params) throws SQLException {
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setParameters(pstmt, params);
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }

            throw new SQLException("INSERT failed: no generated ID");
        }
    }

    /**
     * Выполняет набор операций в рамках одной транзакции.
     * <p>
     * При успешном завершении — {@code commit}, при ошибке — {@code rollback}.
     * Автоматически восстанавливает {@code autoCommit} в исходное состояние.
     * <p>
     * Пример:
     * <pre>{@code
     * helper.executeTransaction(() -> {
     *     helper.executeUpdate("INSERT INTO orders (user_id) VALUES (?)", userId);
     *     helper.executeUpdate("UPDATE users SET balance = balance - ? WHERE id = ?", price, userId);
     * });
     * }</pre>
     *
     * @param transactionHandler обработчик транзакции
     * @throws SQLException если ошибка выполнения (транзакция откатывается)
     */
    public void executeTransaction(TransactionHandler transactionHandler) throws SQLException {
        boolean autoCommit = connection.getAutoCommit();
        try {
            connection.setAutoCommit(false);
            transactionHandler.handle();
            connection.commit();

        } catch (SQLException e) {
            connection.rollback();
            throw e;

        } finally {
            connection.setAutoCommit(autoCommit);
        }
    }

    /**
     * Устанавливает параметры в {@code PreparedStatement}.
     *
     * @param pstmt подготовленный запрос
     * @param params параметры для подстановки
     * @throws SQLException если ошибка установки параметров
     */
    private void setParameters(PreparedStatement pstmt, Object[] params) throws SQLException {
        if (params != null) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
        }
    }

    /**
     * Callback для обработки транзакции.
     *
     * @see DatabaseHelper#executeTransaction(TransactionHandler)
     */
    @FunctionalInterface
    public interface TransactionHandler {
        void handle() throws SQLException;
    }
}
