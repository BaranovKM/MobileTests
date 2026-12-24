package api.accounts;

import api.BaseApi;
import api.accounts.model.Account;
import api.accounts.model.AccountStatement;
import api.accounts.model.AccountStatus;
import api.accounts.model.AccountType;
import com.fasterxml.jackson.core.type.TypeReference;
import io.restassured.response.Response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * API-клиент для микросервиса счетов.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * // 1. Авторизация
 * authApi.login(phone);
 *
 * // 2. Работа со счетами (токен берётся из TokenManager)
 * List<Account> accounts = accountsApi.getAccounts();
 * Account account = accountsApi.getAccountById("account-123");
 * }
 * </pre>
 *
 */
public class AccountsApi extends BaseApi {

    private static final String ACCOUNTS_PATH = "/accounts";
    private static final TypeReference<List<Account>> ACCOUNTS_LIST_TYPE = new TypeReference<>() {};

    /**
     * Получает список счетов текущего пользователя.
     *
     * @return список счетов
     */
    public List<Account> getAccounts() {
        Response response = get(ACCOUNTS_PATH);
        return parseResponse(response, ACCOUNTS_LIST_TYPE);
    }

    /**
     * Получает счёт по ID.
     *
     * @param accountId ID счёта
     * @return объект счёта
     */
    public Account getAccountById(String accountId) {
        Response response = get(ACCOUNTS_PATH + "/" + accountId);
        return parseResponse(response, Account.class);
    }

    /**
     * Получает баланс счёта.
     *
     * @param accountId ID счёта
     * @return баланс
     */
    public Double getBalance(String accountId) {
        Account account = getAccountById(accountId);
        return account.getBalance();
    }

    /**
     * Получает счета по статусу.
     *
     * @param status статус счетов (ACTIVE, BLOCKED, CLOSED, PENDING)
     * @return список счетов
     */
    public List<Account> getAccountsByStatus(AccountStatus status) {
        Response response = get(ACCOUNTS_PATH + "/status/" + status);
        return parseResponse(response, ACCOUNTS_LIST_TYPE);
    }

    /**
     * Получает счета по типу.
     *
     * @param type тип счетов (CURRENT, SAVINGS, CREDIT, DEPOSIT)
     * @return список счетов
     */
    public List<Account> getAccountsByType(AccountType type) {
        Response response = get(ACCOUNTS_PATH + "/type/" + type);
        return parseResponse(response, ACCOUNTS_LIST_TYPE);
    }

    /**
     * Получает счета по валюте.
     *
     * @param currency валюта (RUB, USD, EUR)
     * @return список счетов
     */
    public List<Account> getAccountsByCurrency(String currency) {
        Response response = get(ACCOUNTS_PATH + "/currency/" + currency);
        return parseResponse(response, ACCOUNTS_LIST_TYPE);
    }

    // ======================== Операции со счетами ========================

    /**
     * Создаёт новый счёт.
     *
     * @param accountType тип счёта
     * @param currency    валюта (RUB, USD, EUR)
     * @return созданный счёт
     */
    public Account createAccount(AccountType accountType, String currency) {
        Map <String, Object> body = Map.of("refreshToken", accountType, "currency", currency);
        Response response = post(ACCOUNTS_PATH, body);
        return parseResponse(response, Account.class);
    }

    /**
     * Закрывает счёт по ID.
     *
     * @param accountId ID счёта
     * @return обновлённый объект счёта
     */
    public Account closeAccount(String accountId) {
        Response response = patch(ACCOUNTS_PATH + "/" + accountId + "/close");
        return parseResponse(response, Account.class);
    }

    // ======================== Выписки ========================

    /**
     * Получает выписку по счёту (последние операции).
     *
     * @param accountId ID счёта
     * @return список операций
     */
    public List<AccountStatement> getStatement(String accountId) {
        Response response = get(ACCOUNTS_PATH + "/" + accountId + "/statement");
        return parseResponse(response, new TypeReference<List<AccountStatement>>() {});
    }

    /**
     * Получает выписку по счёту за период.
     *
     * @param accountId   ID счёта
     * @param fromDate    дата начала
     * @param toDate      дата окончания
     * @return список операций
     */
    public List<AccountStatement> getStatement(String accountId, LocalDateTime fromDate, LocalDateTime toDate) {
        Response response = spec.when()
                .param("from", fromDate.toString())
                .param("to", toDate.toString())
                .get(ACCOUNTS_PATH + "/" + accountId + "/statement");

        return parseResponse(response, new TypeReference<List<AccountStatement>>() {});
    }

    /**
     * Получает операцию по ID.
     *
     * @param accountId   ID счёта
     * @param statementId ID операции
     * @return объект операции
     */
    public AccountStatement getStatementItem(String accountId, String statementId) {
        Response response = get(ACCOUNTS_PATH + "/" + accountId
                        + "/statement/" + statementId);
        return parseResponse(response, AccountStatement.class);
    }
}
