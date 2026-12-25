package api;

import api.accounts.AccountsApi;
import api.auth.AuthApi;
import api.cards.CardsApi;
import api.transfers.TransfersApi;

/**
 * Static-фабрика для быстрого создания API-клиентов.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * Api.auth().login(phone);
 * Api.cards().getCards();
 * }
 * </pre>
 *
 */
public class ApiManager {

    /**
     * Создаёт AuthApi для base URL.
     */
    public static AuthApi auth() {
        return new AuthApi();
    }

    /**
     * Создаёт CardsApi с токеном из {@link TokenManager}.
     *
     */
    public static CardsApi cards() {
        return new CardsApi();
    }

    /**
     * Создаёт TransfersApi с токеном из {@link TokenManager}.
     *
     */
    public static TransfersApi transfers() {
        return new TransfersApi();
    }

    /**
     * Создаёт AccountsApi с токеном из {@link TokenManager}.
     *
     */
    public static AccountsApi accounts() {
        return new AccountsApi();
    }
}