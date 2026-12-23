package api.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Ответ авторизации.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "accessToken": "eyJhbGciOiJIUzI1NiIs...",
 *   "refreshToken": "dGhpcyBpcyBhIHJlZnJl...",
 *   "expiresIn": 3600
 * }
 * </pre>
 *
 */
public class AuthVerifyResponse {

    private String accessToken;

    private String refreshToken;

    private Integer expiresIn;

    public AuthVerifyResponse() {
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Integer getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Integer expiresIn) {
        this.expiresIn = expiresIn;
    }
}
