package api.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос на подтверждение входа кодом из СМС или push-уведомления.
 *
 * Пример JSON-запроса:
 * <pre>
 * {
 *   "deviceId": "device-uuid-12345",
 *   "otpCode": "123456"
 * }
 * </pre>
 */
public class AuthVerifyRequest {

    private String challengeId;

    private String otpCode;

    public AuthVerifyRequest() {
    }

    public AuthVerifyRequest(String challengeId, String otpCode) {
        this.challengeId = challengeId;
        this.otpCode = otpCode;
    }

    public String getChallengeId() {
        return challengeId;
    }

    public void setChallengeId(String challengeId) {
        this.challengeId = challengeId;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }
}
