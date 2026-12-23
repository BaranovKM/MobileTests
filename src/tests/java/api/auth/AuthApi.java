package api.auth;

import api.BaseApi;
import api.auth.model.AuthInitRequest;
import api.auth.model.AuthInitResponse;
import api.auth.model.AuthVerifyResponse;
import api.auth.model.AuthVerifyRequest;
import io.restassured.response.Response;
import api.TokenManager;
import lombok.SneakyThrows;

import java.util.Map;

import static org.hamcrest.Matchers.isOneOf;

/**
 * API-клиент для микросервиса авторизации.
 *
 * <h3>Пример двухшагового входа (телефон + карта + код из СМС)</h3>
 * <pre>
 * {@code
 * AuthApi authApi = AuthApi.builder()
 *         .baseUrl("https://api.bank.example.com")
 *         .build();
 * AuthInitResponse initResponse = authApi.authInit("+79991234567", "4276123456781234", "device-uuid");
 * authApi.authVerify(initResponse.getChallengeId(), "123456");
 * }
 * </pre>
 *
 * <h3>Пример быстрого входа (телефон + OTP)</h3>
 * <pre>
 * {@code
 * AuthApi authApi = AuthApi.builder()
 *         .baseUrl("https://api.bank.example.com")
 *         .build();
 * authApi.login("+79991234567", "123456");
 * }
 * </pre>
 */
public class AuthApi extends BaseApi {

    private static final String AUTH_INIT_PATH = "/auth/init";
    private static final String AUTH_VERIFY_PATH = "/auth/verify";
    private static final String AUTH_REFRESH_PATH = "/auth/refresh";
    private static final String AUTH_LOGOUT_PATH = "/auth/logout";

    // ==================== Двухфакторная аутентификация (2FA) ====================

    /**
     * Шаг 1: инициализация входа по номеру телефона, номеру карты и deviceId.
     *
     * @param phone      номер телефона
     * @param cardNumber номер карты
     * @param deviceId   идентификатор устройства
     * @return ответ с challengeId и статусом
     */
    public AuthInitResponse authInit(String phone, String cardNumber, String deviceId) {
        //TODO add PII masking
        AuthInitRequest request = new AuthInitRequest(phone, cardNumber, deviceId);
        Response response = post(AUTH_INIT_PATH, request);
        AuthInitResponse authInitResponse = parseResponse(response, AuthInitResponse.class);
        TokenManager.setChallengeId(authInitResponse.getChallengeId());
        return authInitResponse;
    }

    /**
     * Шаг 2: подтверждение входа кодом из СМС или push-уведомления.
     * Токены автоматически сохраняются в {@link TokenManager}.
     *
     * @param challengeId идентификатор сессии подтверждения авторизации
     * @param otpCode     код подтверждения
     * @return объект с токенами
     */
    @SneakyThrows
    public AuthVerifyResponse authVerify(String challengeId, String otpCode) {
        AuthVerifyRequest request = new AuthVerifyRequest(challengeId, otpCode);
        Response response = post(AUTH_VERIFY_PATH, request);
        AuthVerifyResponse authVerifyResponse = parseResponse(response, AuthVerifyResponse.class);
        TokenManager.setTokens(authVerifyResponse.getAccessToken(), authVerifyResponse.getRefreshToken());
        return authVerifyResponse;
    }

    // ==================== Быстрый вход ====================

    /**
     * Выполняет полный двухшаговый вход по номеру телефона.
     * <p>
     * Метод-обёртка над {@link #authInit(String, String, String)} и {@link #authVerify(String, String)}.
     * <ol>
     *   <li>Инициализирует вход по номеру телефона и привязанной карте</li>
     *   <li>Получает OTP-код из базы данных по номеру телефона</li>
     *   <li>Подтверждает вход кодом из СМС</li>
     * </ol>
     * <p>
     * Токены автоматически сохраняются в {@link TokenManager}.
     *
     * @param phone номер телефона для входа
     */
    public void login(String phone) {
        //TODO: get card from TestDataProvider by phone
        authInit(phone, "1234567890123456", "abc123");
        //TODO: get otp from DB by phone
        authVerify(TokenManager.getChallengeId(), "123456");
    }

    //TODO add requests for biometric authentication

    /**
     * Обновляет access-токен с помощью refresh-токена.
     * Обновлённые токены автоматически сохраняются в {@link TokenManager}.
     *
     * @param refreshToken refresh-токен
     */
    public void refreshToken(String refreshToken) {
        Response response = post(AUTH_REFRESH_PATH, Map.of("refreshToken", refreshToken));
        AuthVerifyResponse authVerifyResponse = parseResponse(response, AuthVerifyResponse.class);
        TokenManager.setTokens(authVerifyResponse.getAccessToken(), authVerifyResponse.getRefreshToken());
    }

    public void refreshToken() {
        String token = TokenManager.getRefreshToken();
        if (token == null) throw new IllegalStateException("No refresh token");
        refreshToken(token);
    }


    /**
     * Выполняет выход (logout).
     * Очищает токены в {@link TokenManager}.
     */
    public void logout() {
        String token = TokenManager.getAccessToken();
        if (token != null) {
            delete(AUTH_LOGOUT_PATH);
            TokenManager.clear();
        }
    }
}
