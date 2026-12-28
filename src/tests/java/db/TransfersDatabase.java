package db;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Класс для работы с базой данных переводов.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Получение переводов по ID пользователя / ID перевода / ID карты отправителя</li>
 *   <li>Фильтрация переводов по статусу и типу</li>
 *   <li>Создание и обновление переводов</li>
 *   <li>Подсчёт сумм и статистики переводов</li>
 * </ul>
 *
 * <p>Использует базу данных: {@code transactions} (PostgreSQL).</p>
 *
 */
public class TransfersDatabase extends BaseDatabase {

    private static final String DB_NAME = "transactions";

    private static final String SQL_UPDATE_TRANSFER_STATUS =
            "UPDATE transfer_records SET status = ?, transaction_date = CURRENT_TIMESTAMP WHERE id = ?";


    private static final String SQL_GET_TRANSFER_BY_ID =
            "SELECT id, sender_card_id, recipient_card_number, amount, currency, " +
                    "description, transfer_type, transaction_date, status, sms_confirmation_required " +
                    "FROM transfer_records WHERE id = ?";

    private static final String SQL_GET_TRANSFERS_BY_RECIPIENT_CARD =
            "SELECT id, sender_card_id, recipient_card_number, amount, currency, " +
                    "description, transfer_type, transaction_date, status, sms_confirmation_required " +
                    "FROM transfer_records " +
                    "WHERE recipient_card_number = ? ORDER BY transaction_date DESC";


    private static final String SQL_GET_TOTAL_TRANSFER_AMOUNT_BY_USER =
            "SELECT SUM(amount) as total FROM transfer_records tr " +
                    "JOIN cards c ON tr.sender_card_id = c.id " +
                    "WHERE c.user_id = ? AND tr.transaction_date BETWEEN ? AND ?";


    private static final String SQL_GET_TRANSFER_COUNT_BY_USER =
            "SELECT COUNT(*) as count FROM transfer_records tr " +
                    "JOIN cards c ON tr.sender_card_id = c.id " +
                    "WHERE c.user_id = ? AND tr.transaction_date BETWEEN ? AND ?";

    private static final String SQL_CREATE_TRANSFER =
            "INSERT INTO transfer_records (sender_card_id, recipient_card_number, amount, " +
                    "currency, description, transfer_type, transaction_date, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, 'PENDING') RETURNING id";

    //TODO move fat query to separate class or helper
    private static final String SQL_GET_INTERNAL_TRANSFERS_BY_USER =
            "SELECT tr.id, tr.sender_card_id, tr.recipient_card_number, tr.amount, " +
                    "tr.currency, tr.description, tr.transfer_type, tr.transaction_date, " +
                    "tr.status, tr.sms_confirmation_required " +
                    "FROM transfer_records tr " +
                    "JOIN cards c ON tr.sender_card_id = c.id " +
                    "WHERE c.user_id = ? AND tr.transfer_type = 'INTERNAL' " +
                    "AND tr.transaction_date BETWEEN ? AND ? " +
                    "ORDER BY tr.transaction_date DESC";

    private static final String SQL_GET_ALL_TRANSFERS_BY_USER_ID =
            "SELECT tr.id, tr.sender_card_id, tr.recipient_card_number, tr.amount, " +
                    "tr.currency, tr.description, tr.transfer_type, tr.transaction_date, " +
                    "tr.status, tr.sms_confirmation_required " +
                    "FROM transfer_records tr " +
                    "JOIN cards c ON tr.sender_card_id = c.id " +
                    "WHERE c.user_id = ? AND tr.transaction_date BETWEEN ? AND ? " +
                    "ORDER BY tr.transaction_date DESC";

    private static final String SQL_GET_TRANSFERS_BY_USER_AND_STATUS =
            "SELECT tr.id, tr.sender_card_id, tr.recipient_card_number, tr.amount, " +
                    "tr.currency, tr.description, tr.transfer_type, tr.transaction_date, " +
                    "tr.status, tr.sms_confirmation_required " +
                    "FROM transfer_records tr " +
                    "JOIN cards c ON tr.sender_card_id = c.id " +
                    "WHERE c.user_id = ? AND tr.status = ? " +
                    "AND tr.transaction_date BETWEEN ? AND ? " +
                    "ORDER BY tr.transaction_date DESC";

    public TransfersDatabase() {
        super(DB_NAME);
    }

    // ==================== SELECT-операции ====================

    /**
     * Получает все переводы пользователя за период.
     *
     * @param userId   ID пользователя
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return список переводов
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getTransfersByUserId(String userId, String fromDate, String toDate) throws SQLException {
        return query(SQL_GET_ALL_TRANSFERS_BY_USER_ID, userId, fromDate, toDate);
    }

    /**
     * Получает перевод по ID.
     *
     * @param transferId ID перевода
     * @return Map с данными перевода или null
     * @throws SQLException если ошибка выполнения
     */
    public Map<String, Object> getTransferById(String transferId) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_TRANSFER_BY_ID, transferId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Получает переводы пользователя по статусу.
     *
     * @param userId   ID пользователя
     * @param status   статус (PENDING, COMPLETED, FAILED, CANCELLED)
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return список переводов
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getTransfersByStatus(String userId, String status,
                                                          String fromDate, String toDate) throws SQLException {
        //TODO refactoring this query
        return query(SQL_GET_TRANSFERS_BY_USER_AND_STATUS, userId, status, fromDate, toDate);
    }

    /**
     * Получает переводы по карте получателя.
     *
     * @param recipientCardNumber номер карты получателя
     * @return список переводов
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getTransfersByRecipientCard(String recipientCardNumber) throws SQLException {
        return query(SQL_GET_TRANSFERS_BY_RECIPIENT_CARD, recipientCardNumber);
    }

    /**
     * Получает переводы между своими картами/cчетами.
     *
     * @param userId   ID пользователя
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return список переводов
     * @throws SQLException если ошибка выполнения
     */
    public List<Map<String, Object>> getTransfersToSelf(String userId, String fromDate, String toDate) throws SQLException {
        return query(SQL_GET_INTERNAL_TRANSFERS_BY_USER, userId, fromDate, toDate);
    }

    /**
     * Проверяет что перевод существует.
     *
     * @param transferId ID перевода
     * @return true если перевод существует
     * @throws SQLException если ошибка выполнения
     */
    public boolean transferExists(String transferId) throws SQLException {
        List<Map<String, Object>> results = query(
                "SELECT COUNT(*) FROM transfer_records WHERE id = ?", transferId);
        if (!results.isEmpty()) {
            Number count = (Number) results.get(0).get("count");
            return count != null && count.intValue() > 0;
        }
        return false;
    }

    // ==================== Статистика ====================

    /**
     * Получает общую сумму переводов пользователя за период.
     *
     * @param userId   ID пользователя
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return сумма переводов или 0.0 если переводов нет
     * @throws SQLException если ошибка выполнения
     */
    public Double getTotalTransferAmount(String userId, String fromDate, String toDate) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_TOTAL_TRANSFER_AMOUNT_BY_USER, userId, fromDate, toDate);
        if (!results.isEmpty()) {
            Number total = (Number) results.get(0).get("total");
            return total.doubleValue();
        }
        return 0.0;
    }

    /**
     * Получает количество переводов пользователя за период.
     *
     * @param userId   ID пользователя
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return количество переводов
     * @throws SQLException если ошибка выполнения
     */
    public int getTransferCount(String userId, String fromDate, String toDate) throws SQLException {
        List<Map<String, Object>> results = query(SQL_GET_TRANSFER_COUNT_BY_USER, userId, fromDate, toDate);
        if (!results.isEmpty()) {
            Number count = (Number) results.get(0).get("count");
            return count.intValue();
        }
        return 0;
    }


    /**
     * Создаёт новый перевод.
     *
     * @param senderCardId        ID карты отправителя
     * @param recipientCardNumber номер карты получателя
     * @param amount              сумма
     * @param currency            валюта
     * @param description         описание
     * @param transferType        тип перевода (INTERNAL, EXTERNAL)
     * @return сгенерированный ID перевода
     * @throws SQLException если ошибка выполнения
     */
    public long createTransfer(String senderCardId, String recipientCardNumber, Double amount,
                               String currency, String description, String transferType) throws SQLException {
        return insertAndGetId(SQL_CREATE_TRANSFER,
                senderCardId, recipientCardNumber, amount, currency, description, transferType);
    }

    /**
     * Обновляет статус перевода.
     *
     * @param transferId ID перевода
     * @param status     новый статус (COMPLETED, FAILED, CANCELLED)
     * @throws SQLException если ошибка выполнения
     */
    public void updateTransferStatus(String transferId, String status) throws SQLException {
        executeUpdate(SQL_UPDATE_TRANSFER_STATUS, status, transferId);
    }

}
