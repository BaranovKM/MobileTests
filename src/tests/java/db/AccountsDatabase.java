package db;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Класс для работы со счетами.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Получение счетов по ID пользователя / ID счёта / номеру счёта</li>
 *   <li>Фильтрация счетов по статусу и валюте</li>
 *   <li>Получение баланса</li>
 * </ul>
 *
 * <p>Использует базу данных: {@code accounts} (PostgreSQL).</p>
 *
 */
public class AccountsDatabase extends BaseDatabase {

    private static final String DB_NAME = "accounts";

    private static final String SQL_GET_ALL_ACCOUNTS_BY_USER_ID =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE user_id = ? ORDER BY created_at DESC";

    private static final String SQL_GET_ACCOUNT_BY_ID =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE id = ?";

    private static final String SQL_GET_ACCOUNT_BY_NUMBER =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE account_number = ?";

    private static final String SQL_GET_ACCOUNTS_BY_STATUS =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE user_id = ? AND status = ?";

    private static final String SQL_GET_ACCOUNTS_BY_CURRENCY =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE user_id = ? AND currency = ?";

    private static final String SQL_GET_ACCOUNTS_BY_TYPE =
        "SELECT id, user_id, account_number, account_type, balance, currency, " +
        "status, created_at, updated_at " +
        "FROM accounts WHERE user_id = ? AND account_type = ?";

    private static final String SQL_CREATE_ACCOUNT =
        "INSERT INTO accounts (user_id, account_number, account_type, currency, balance) " +
        "VALUES (?, ?, ?, ?, 0.00) RETURNING id";


    public AccountsDatabase() {
        super(DB_NAME);
    }

    // ==================== SELECT-операции ====================

    /**
     * Получает все счета пользователя.
     *
     * @param userId ID пользователя
     * @return список счетов
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getAccountsByUserId(String userId) throws SQLException {
        return query(SQL_GET_ALL_ACCOUNTS_BY_USER_ID, userId);
    }

    /**
     * Получает счёт по ID.
     *
     * @param accountId ID счёта
     * @return Map с данными счёта или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getAccountById(String accountId) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_ACCOUNT_BY_ID, accountId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает счёт по номеру.
     *
     * @param accountNumber номер счёта
     * @return Map с данными счёта или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getAccountByNumber(String accountNumber) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_ACCOUNT_BY_NUMBER, accountNumber);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает счета пользователя с указанным статусом.
     *
     * @param userId   ID пользователя
     * @param status   статус счёта для фильтрации
     * @return список счетов с указанным статусом; пустой список, если не найдено
     * @throws SQLException если ошибка выполнения запроса
     */
    public List<Map<String, Object>> getAccountsByStatus(String userId, String status) throws SQLException {
        return query(SQL_GET_ACCOUNTS_BY_STATUS, userId, status);
    }

    /**
     * Получает счета пользователя с указанной валютой.
     *
     * @param userId   ID пользователя
     * @param currency валюта (RUB, USD, EUR и т.д.)
     * @return список счетов с указанной валютой; пустой список, если не найдено
     * @throws SQLException если ошибка выполнения запроса
     */
    public List<Map<String, Object>> getAccountsByCurrency(String userId, String currency) throws SQLException {
        return query(SQL_GET_ACCOUNTS_BY_CURRENCY, userId, currency);
    }

    /**
     * Получает счета пользователя с указанным типом.
     *
     * @param userId      ID пользователя
     * @param accountType тип счёта (CURRENT, SAVINGS, etc.)
     * @return список счетов с указанным типом; пустой список, если не найдено
     * @throws SQLException если ошибка выполнения запроса
     */
    public List<Map<String, Object>> getAccountsByType(String userId, String accountType) throws SQLException {
        return query(SQL_GET_ACCOUNTS_BY_TYPE, userId, accountType);
    }

    /**
     * Получает баланс счёта.
     *
     * @param accountId ID счёта
     * @return баланс или null, если счёт не найден
     * @throws SQLException если ошибка выполнения
     */
    public Double getBalance(String accountId) throws SQLException {
        Map<String, Object> account = getAccountById(accountId);
        if (account != null && account.get("balance") != null) {
            return ((Number) account.get("balance")).doubleValue();
        }
        return null;
    }

    /**
     * Проверяет что счёт существует.
     *
     * @param accountId ID счёта
     * @return true если счёт существует
     * @throws SQLException если ошибка выполнения
     */
    public boolean accountExists(String accountId) throws SQLException {
        List<Map<String, Object>> results = query(
            "SELECT COUNT(*) FROM accounts WHERE id = ?", accountId);
        if (!results.isEmpty()) {
            Number count = (Number) results.get(0).get("count");
            return count != null && count.intValue() > 0;
        }
        return false;
    }

    // ==================== INSERT-операции ====================

    /**
     * Создаёт новый счёт.
     *
     * @param userId      ID пользователя
     * @param accountNumber номер счёта
     * @param accountType тип счёта (CHECKING, SAVINGS, etc.)
     * @param currency    валюта
     * @return сгенерированный ID счёта
     * @throws SQLException если ошибка выполнения
     */
    public long createAccount(String userId, String accountNumber, String accountType, String currency) throws SQLException {
        return insertAndGetId(SQL_CREATE_ACCOUNT, userId, accountNumber, accountType, currency);
    }
}
