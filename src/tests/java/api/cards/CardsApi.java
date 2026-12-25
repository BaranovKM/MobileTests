package api.cards;

import api.BaseApi;
import api.cards.model.Card;
import api.cards.model.CardsList;
import io.restassured.response.Response;

import java.util.List;

/**
 * API-клиент для микросервиса карт.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * // 1. Авторизация
 * authApi.login(phone);
 *
 * // 2. Работа с картами (токен берётся из TokenManager)
 * List<Card> cards = cardsApi.getCards();
 * Card card = cardsApi.getCardById("card-123");
 * }
 * </pre>
 *
 */
public class CardsApi extends BaseApi {

    private static final String CARDS_PATH = "/cards";

    /**
     * Получает список карт текущего пользователя.
     *
     * @return список карт
     */
    public List<Card> getCards() {
        Response response = get(CARDS_PATH);
        return parseResponse(response, CardsList.class).getCards();
    }

    /**
     * Получает карту по ID.
     *
     * @param cardId ID карты
     * @return объект карты
     */
    public Card getCardById(String cardId) {
        Response response = get(CARDS_PATH + "/" + cardId);
        return parseResponse(response, Card.class);
    }

    /**
     * Получает карты по статусу.
     *
     * @param cardStatus статус карты (ACTIVE, BLOCKED, CLOSED и т.д.)
     * @return список карт с указанным статусом
     */
    public List<Card> getCardsByStatus(String cardStatus) {
        Response response = get(CARDS_PATH + "/" + cardStatus);
        return parseResponse(response, CardsList.class).getCards();
    }

    /**
     * Получает карты по платёжной системе.
     *
     * @param paymentSystem платёжная система (VISA, MASTERCARD, MIR и т.д.)
     * @return список карт указанной платёжной системы
     */
    public List<Card> getCardsByPaymentSystem(String paymentSystem) {
        Response response = get(CARDS_PATH + "/" + paymentSystem);
        return parseResponse(response, CardsList.class).getCards();
    }

    /**
     * Получает карты по валюте баланса.
     *
     * @param currency код валюты (RUB, USD, EUR)
     * @return список карт в указанной валюте
     */
    public List<Card> getCardsByCurrency(String currency) {
        Response response = get(CARDS_PATH + "/" + currency);
        return parseResponse(response, CardsList.class).getCards();
    }

    /**
     * Получает баланс карты по ID.
     *
     * @param cardId ID карты
     * @return баланс карты
     */
    public Double getCardBalance(String cardId) {
        Card card = getCardById(cardId);
        return card.getBalance();
    }

    /**
     * Блокирует карту по ID.
     *
     * @param cardId ID карты
     * @return обновлённый объект карты
     */
    public Card blockCard(String cardId) {
        Response response = patch(CARDS_PATH + "/" + cardId + "/block");
        return parseResponse(response, Card.class);
    }

    /**
     * Разблокирует карту по ID.
     *
     * @param cardId ID карты
     * @return обновлённый объект карты
     */
    public Card unblockCard(String cardId) {
        Response response = patch(CARDS_PATH + "/" + cardId + "/unblock");
        return parseResponse(response, Card.class);
    }
}
