package db;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Класс для работы с бд по клиентам.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Получение пользователей по ID / телефону</li>
 *   <li>Фильтрация пользователей по статусу и роли</li>
 *   <li>Создание и блокировку пользователей</li>
 *   <li>Обновление данных профиля</li>
 * </ul>
 *
 * <p>Использует базу данных: {@code clients} (PostgreSQL).</p>
 *
 */
public class ClientsDatabase extends BaseDatabase {

    private static final String DB_NAME = "clients";

    // ==================== SELECT-запросы ====================

    private static final String SQL_GET_USER_BY_ID =
        "SELECT id, login, phone, email, full_name, role, status, pin_hash, created_at, updated_at " +
        "FROM users WHERE id = ?";

    private static final String SQL_GET_USER_BY_PHONE =
        "SELECT id, login, phone, email, full_name, role, status, pin_hash, created_at, updated_at " +
        "FROM users WHERE phone = ?";

    private static final String SQL_GET_USERS_BY_STATUS =
        "SELECT id, login, phone, email, full_name, role, status, pin_hash, created_at, updated_at " +
        "FROM users WHERE status = ? ORDER BY created_at DESC";

    private static final String SQL_COUNT_USERS_BY_PHONE =
        "SELECT COUNT(*) FROM users WHERE phone = ?";

    private static final String SQL_COUNT_USERS_BY_STATUS =
        "SELECT COUNT(*) FROM users WHERE status = ?";

    // ==================== INSERT-запросы ====================

    private static final String SQL_CREATE_USER =
        "INSERT INTO users (login, phone, email, full_name, role, status) " +
        "VALUES (?, ?, ?, ?, ?, 'ACTIVE') RETURNING id";

    // ==================== UPDATE-запросы ====================

    private static final String SQL_UPDATE_USER =
        "UPDATE users SET login = ?, phone = ?, email = ?, full_name = ?, " +
        "updated_at = CURRENT_TIMESTAMP WHERE id = ?";

    private static final String SQL_UPDATE_USER_STATUS =
        "UPDATE users SET status = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";

    public ClientsDatabase() {
        super(DB_NAME);
    }

    // ==================== SELECT-операции ====================

    /**
     * Получает пользователя по ID.
     *
     * @param userId ID пользователя
     * @return Map с данными пользователя или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getUserById(String userId) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_USER_BY_ID, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает пользователя по телефону.
     *
     * @param phone телефон пользователя
     * @return Map с данными пользователя или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getUserByPhone(String phone) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_USER_BY_PHONE, phone);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает пользователей с указанным статусом.
     *
     * @param status статус пользователя (ACTIVE, BLOCKED, DELETED)
     * @return список пользователей
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getUsersByStatus(String status) throws SQLException {
        return query(SQL_GET_USERS_BY_STATUS, status);
    }

    // ==================== Проверки ====================

    /**
     * Проверяет что пользователь существует.
     *
     * @param userId ID пользователя
     * @return true если пользователь существует
     * @throws SQLException если ошибка выполнения
     */
    public boolean userExists(String userId) throws SQLException {
        Map<String, Object> user = getUserById(userId);
        return user != null;
    }

    // ==================== Статистика ====================

    /**
     * Получает количество пользователей с указанным телефоном.
     *
     * @param phone номер телефона
     * @return количество пользователей
     * @throws SQLException если ошибка выполнения
     */
    public int countUsersByPhone(String phone) throws SQLException {
        return getCount(SQL_COUNT_USERS_BY_PHONE, phone);
    }

    /**
     * Получает количество пользователей с указанным статусом.
     *
     * @param status статус
     * @return количество пользователей
     * @throws SQLException если ошибка выполнения
     */
    public int countUsersByStatus(String status) throws SQLException {
        return getCount(SQL_COUNT_USERS_BY_STATUS, status);
    }

    private int getCount(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> results = query(sql, params);
        if (!results.isEmpty()) {
            Number count = (Number) results.get(0).get("count");
            return count != null ? count.intValue() : 0;
        }
        return 0;
    }

    /**
     * Создаёт нового пользователя.
     *
     * @param login    логин
     * @param phone    телефон
     * @param email    email
     * @param fullName ФИО
     * @param role     роль
     * @return сгенерированный ID пользователя
     * @throws SQLException если ошибка выполнения
     */
    public long createUser(String login, String phone, String email, String fullName, String role) throws SQLException {
        return insertAndGetId(SQL_CREATE_USER, login, phone, email, fullName, role);
    }

    // ==================== UPDATE-операции ====================

    /**
     * Обновляет данные пользователя.
     *
     * @param userId   ID пользователя
     * @param login    логин
     * @param phone    телефон
     * @param email    email
     * @param fullName ФИО
     * @throws SQLException если ошибка выполнения
     */
    public void updateUser(String userId, String login, String phone, String email, String fullName) throws SQLException {
        executeUpdate(SQL_UPDATE_USER, login, phone, email, fullName, userId);
    }

    /**
     * Обновляет статус пользователя.
     *
     * @param userId ID пользователя
     * @param status новый статус (ACTIVE, BLOCKED, DELETED)
     * @throws SQLException если ошибка выполнения
     */
    public void updateUserStatus(String userId, String status) throws SQLException {
        executeUpdate(SQL_UPDATE_USER_STATUS, status, userId);
    }

    /**
     * Активирует пользователя.
     *
     * @param userId ID пользователя
     * @throws SQLException если ошибка выполнения
     */
    public void activateUser(String userId) throws SQLException {
        updateUserStatus(userId, "ACTIVE");
    }

    /**
     * Блокирует пользователя.
     *
     * @param userId ID пользователя
     * @throws SQLException если ошибка выполнения
     */
    public void blockUser(String userId) throws SQLException {
        updateUserStatus(userId, "BLOCKED");
    }
}
