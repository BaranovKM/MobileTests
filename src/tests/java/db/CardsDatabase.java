package db;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Класс для работы с бд карт.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Получение карт по ID пользователя / ID карты / номеру карты</li>
 *   <li>Фильтрация карт по статусу</li>
 *   <li>Проверка статуса блокировки карты</li>
 *   <li>Управление дневными и месячными лимитами</li>
 *   <li>Получение информации о текущих лимитах</li>
 * </ul>
 *
 * <p>Использует базу данных: {@code cards-db} (PostgreSQL).</p>
 *
 */
public class CardsDatabase extends BaseDatabase {

    private static final String DB_NAME = "cards-db";

    // SELECT-запросы
    private static final String SQL_GET_ALL_CARDS_BY_USER_ID =
        "SELECT id, user_id, card_number, card_type, balance, currency, " +
        "status, blocked, expiry_date, created_at " +
        "FROM cards WHERE user_id = ? ORDER BY created_at DESC";

    private static final String SQL_GET_CARD_BY_ID =
        "SELECT id, user_id, card_number, card_type, balance, currency, " +
        "status, blocked, expiry_date, created_at " +
        "FROM cards WHERE id = ?";

    private static final String SQL_GET_CARD_BY_NUMBER =
        "SELECT id, user_id, card_number, card_type, balance, currency, " +
        "status, blocked, expiry_date, created_at " +
        "FROM cards WHERE card_number = ?";

    private static final String SQL_GET_CARD_BY_STATUS =
        "SELECT id, user_id, card_number, card_type, balance, currency, " +
        "status, blocked, expiry_date, created_at " +
        "FROM cards WHERE user_id = ? AND status = ?";

    private static final String SQL_GET_LIMITS =
            "SELECT card_id, daily_limit, monthly_limit, used_daily, used_monthly " +
                    "FROM card_limits WHERE card_id = ?";

    // INSERT-запросы
    private static final String SQL_SET_DAILY_LIMIT =
        "INSERT INTO card_limits (card_id, daily_limit) " +
        "VALUES (?, ?) ON CONFLICT (card_id) DO UPDATE SET daily_limit = ?";

    private static final String SQL_SET_MONTHLY_LIMIT =
        "INSERT INTO card_limits (card_id, monthly_limit) " +
        "VALUES (?, ?) ON CONFLICT (card_id) DO UPDATE SET monthly_limit = ?";



    /**
     * Создаёт репозиторий карт.
     *
     * @param connectionManager менеджер подключений
     */
    public CardsDatabase(DatabaseConnectionManager connectionManager) {
        super(connectionManager, DB_NAME);
    }

    /**
     * Получает все карты пользователя.
     *
     * @param userId ID пользователя
     * @return список карт
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getCardsByUserId(String userId) throws SQLException {
        return query(SQL_GET_ALL_CARDS_BY_USER_ID, userId);
    }

    /**
     * Получает карту по ID.
     *
     * @param cardId ID карты
     * @return Map с данными карты или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getCardById(String cardId) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_CARD_BY_ID, cardId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает карту по номеру.
     *
     * @param cardNumber номер карты
     * @return Map с данными карты или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getCardByNumber(String cardNumber) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_CARD_BY_NUMBER, cardNumber);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает карты пользователя с указанным статусом.
     *
     * @param userId   ID пользователя
     * @param status   статус карты для фильтрации
     * @return список карт с указанным статусом; пустой список, если не найдено
     * @throws SQLException если ошибка выполнения запроса
     */
    public List<Map<String, Object>> getCardsByStatus(String userId, String status) throws SQLException {
        return query(SQL_GET_CARD_BY_STATUS, userId, status);
    }

    /**
     * Проверяет что карта заблокирована.
     *
     * @param cardId ID карты
     * @return true если карта заблокирована
     * @throws SQLException если ошибка выполнения
     */
    public boolean isCardBlocked(String cardId) throws SQLException {
        Map<String, Object> card = getCardById(cardId);

        if (card != null && card.get("blocked") != null) {
            return (Boolean) card.get("blocked");
        }
        return false;
    }

    /**
     * Устанавливает дневной лимит.
     *
     * @param cardId ID карты
     * @param dailyLimit дневной лимит
     * @throws SQLException если ошибка выполнения
     */
    public void setDailyLimit(String cardId, Double dailyLimit) throws SQLException {
        executeUpdate(SQL_SET_DAILY_LIMIT, cardId, dailyLimit);
    }

    /**
     * Устанавливает месячный лимит.
     *
     * @param cardId ID карты
     * @param monthlyLimit месячный лимит
     * @throws SQLException если ошибка выполнения
     */
    public void setMonthlyLimit(String cardId, Double monthlyLimit) throws SQLException {
        executeUpdate(SQL_SET_MONTHLY_LIMIT, cardId, monthlyLimit);
    }

    /**
     * Получает лимиты карты.
     *
     * @param cardId ID карты
     * @return Map с лимитами или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getCardLimits(String cardId) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_LIMITS, cardId);
        return results.isEmpty() ? null : results.get(0);
    }
}
