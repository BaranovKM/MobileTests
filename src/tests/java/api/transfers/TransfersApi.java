package api.transfers;

import api.BaseApi;
import api.transfers.model.Transfer;
import api.transfers.model.TransferRequest;
import api.transfers.model.TransferType;
import com.fasterxml.jackson.core.type.TypeReference;
import io.restassured.response.Response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * API-клиент для микросервиса переводов.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * // 1. Авторизация
 * authApi.login(phone);
 *
 * // 2. Работа с переводами (токен берётся из TokenManager)
 * Transfer transfer = transfersApi.innerTransfer("card-123", "card-456", 1000.0, "Оплата");
 * List<Transfer> transfers = transfersApi.getTransfers();
 * }
 * </pre>
 *
 */
public class TransfersApi extends BaseApi {

    private static final String TRANSFERS_PATH = "/transfers";
    private static final TypeReference<List<Transfer>> TRANSFERS_LIST_TYPE = new TypeReference<>() {
    };

    // ======================== Создание переводов ========================

    /**
     * Создаёт перевод между своими картами/счетами.
     *
     * @param fromAccountNumber номер карты/счета списания
     * @param toAccountNumber   номер карты/счета карты пополнения
     * @param amount            сумма
     * @return созданный перевод
     */
    public Transfer selfTransfer(String fromAccountNumber, String toAccountNumber, Double amount) {
        TransferRequest request = new TransferRequest(
                fromAccountNumber, toAccountNumber, amount, "", TransferType.SELF, "RUB"
        );
        return createTransfer(request);
    }

    /**
     * Создаёт перевод внутри банка.
     *
     * @param senderAccountNumber    номер карты/счета отправителя
     * @param recipientAccountNumber номер карты/счета карты получателя
     * @param amount                 сумма
     * @param comment                комментарий
     * @return созданный перевод
     */
    public Transfer internalTransfer(String senderAccountNumber, String recipientAccountNumber,
                                     Double amount, String comment) {
        TransferRequest request = new TransferRequest(
                senderAccountNumber, recipientAccountNumber, amount, comment, TransferType.INTERNAL, "RUB"
        );
        return createTransfer(request);
    }

    /**
     * Создаёт внешний перевод в другой банк.
     *
     * @param senderAccountNumber    номер карты/счета отправителя
     * @param recipientAccountNumber номер карты/счета получателя
     * @param amount                 сумма
     * @param comment                комментарий
     * @param currency               валюта (RUB, USD, EUR)
     * @return созданный перевод
     */
    public Transfer externalTransfer(String senderAccountNumber, String recipientAccountNumber,
                                     Double amount, String comment, String currency) {
        TransferRequest request = new TransferRequest(
                senderAccountNumber, recipientAccountNumber, amount, comment, TransferType.EXTERNAL, currency
        );
        return createTransfer(request);
    }

    /**
     * Создаёт перевод с параметризированным запросом.
     *
     * @param request запрос на перевод
     * @return созданный перевод
     */
    public Transfer createTransfer(TransferRequest request) {
        Response response = post(TRANSFERS_PATH, request);
        return parseResponse(response, Transfer.class);
    }

    // ======================== История переводов ========================

    /**
     * Получает список переводов текущего пользователя.
     *
     * @return список переводов
     */
    public List<Transfer> getTransfers() {
        Response response = get(TRANSFERS_PATH);
        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    /**
     * Получает перевод по ID.
     *
     * @param transferId ID перевода
     * @return объект перевода
     */
    public Transfer getTransferById(String transferId) {
        Response response = get(TRANSFERS_PATH + "/" + transferId);
        return parseResponse(response, Transfer.class);
    }

    /**
     * Получает переводы по статусу.
     *
     * @param status статус (PENDING, COMPLETED, FAILED)
     * @return список переводов
     */
    public List<Transfer> getTransfersByStatus(String status) {
        String path = TRANSFERS_PATH + "/status/" + status;
        Response response = get(path);
        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    /**
     * Получает переводы между своими картами/счетами.
     *
     * @return список внутренних переводов
     */
    public List<Transfer> getSelfTransfers() {
        Response response = get(TRANSFERS_PATH + "/self");
        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    /**
     * Получает переводы на чужие карты/счета.
     *
     * @return список внешних переводов
     */
    public List<Transfer> getExternalTransfers() {
        Response response = get(TRANSFERS_PATH + "/external");
        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    /**
     * Получает переводы по валюте.
     *
     * @param currency валюта (RUB, USD, EUR)
     * @return список переводов
     */
    public List<Transfer> getTransfersByCurrency(String currency) {
        String path = TRANSFERS_PATH + "/currency/" + currency;
        Response response = get(path);
        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    /**
     * Получает переводы за период.
     *
     * @param fromDate дата начала
     * @param toDate   дата окончания
     * @return список переводов
     */
    public List<Transfer> getTransfersByDateRange(LocalDateTime fromDate, LocalDateTime toDate) {
        Response response = spec.when()
                .param("from", fromDate.toString())
                .param("to", toDate.toString())
                .get(TRANSFERS_PATH);

        return parseResponse(response, TRANSFERS_LIST_TYPE);
    }

    // ======================== Подтверждение ========================

    /**
     * Подтверждает перевод (для переводов с SMS-подтверждением).
     *
     * @param transferId ID перевода
     * @param otpCode    OTP-код подтверждения
     * @return обновлённый перевод
     */
    public Transfer confirmTransfer(String transferId, String otpCode) {
        String path = TRANSFERS_PATH + "/" + transferId + "/confirm";
        Map<String, Object> body = Map.of("transferId", transferId, "otpCode", otpCode);
        Response response = post(path, body);
        return parseResponse(response, Transfer.class);
    }

}
