package api;

/**
 * Централизованное хранилище токенов авторизации.
 *
 * <h3>Потокобезопасность</h3>
 * Использует {@link ThreadLocal} — каждый поток получает изолированное хранилище токенов.
 * Подходит для параллельного запуска автотестов.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * authApi.login(phone);
 * }
 * </pre>
 *
 * <h3>Очистка</h3>
 * Вызывайте {@link #cleanup()} в {@code @After} / {@code @AfterAll} для освобождения ThreadLocal.
 *
 */
public class TokenManager {

    private static final ThreadLocal<String> accessToken = ThreadLocal.withInitial(() -> null);
    private static final ThreadLocal<String> refreshToken = ThreadLocal.withInitial(() -> null);
    private static final ThreadLocal<String> challengeId = ThreadLocal.withInitial(() -> null);

    // ======================== Setters & Getters ========================

    /**
     * Устанавливает challengeId сессии подтверждения авторизации.
     */
    public static void setChallengeId(String value) {
        challengeId.set(value);
    }

    /**
     * Возвращает текущий challengeId сессии подтверждения авторизации.
     */
    public static String getChallengeId() {
        return challengeId.get();
    }


    /**
     * Устанавливает access и refresh токены.
     */
    public static void setTokens(String newAccessToken, String newRefreshToken) {
        accessToken.set(newAccessToken);
        refreshToken.set(newRefreshToken);
    }

    /**
     * Устанавливает только access-токен.
     */
    public static void setAccessToken(String newAccessToken) {
        accessToken.set(newAccessToken);
    }

    /**
     * Устанавливает только refresh-токен.
     */
    public static void setRefreshToken(String newRefreshToken) {
        refreshToken.set(newRefreshToken);
    }

    /**
     * Возвращает текущий access-токен.
     */
    //TODO add authorization for cases if token is not set
    public static String getAccessToken() {
        return accessToken.get();
    }

    /**
     * Возвращает текущий refresh-токен.
     */
    public static String getRefreshToken() {
        return refreshToken.get();
    }

    /**
     * Проверяет наличие access-токена.
     */
    public static boolean hasAccessToken() {
        String token = accessToken.get();
        return token != null && !token.isBlank();
    }

    /**
     * Проверяет наличие refresh-токена.
     */
    public static boolean hasRefreshToken() {
        String token = refreshToken.get();
        return token != null && !token.isBlank();
    }

    // ======================== Очистка ========================

    /**
     * Очищает все токены текущего потока.
     */
    public static void clear() {
        accessToken.remove();
        refreshToken.remove();
        challengeId.remove();
    }

    /**
     * Очищает только access-токен текущего потока.
     */
    public static void clearAccessToken() {
        accessToken.remove();
    }

    /**
     * Очищает только refresh-токен текущего потока.
     */
    public static void clearRefreshToken() {
        refreshToken.remove();
    }

    /**
     * Очищает все токены текущего потока и удаляет из ThreadLocal.
     * Вызывать в @After / @AfterAll hook.
     */
    public static void cleanup() {
        clear();
    }
}
