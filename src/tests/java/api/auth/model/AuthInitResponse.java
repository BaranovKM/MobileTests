package api.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Ответ на инициализацию входа.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "status": "otpRequired",
 *   "challengeId": "temp_session_987654321",
 *   "otpTtl": 180,
 *   "deliveryChannel": "sms"
 * }
 * </pre>
 */
public class AuthInitResponse {

    private String status;

    private String challengeId;

    private int otpTtl;

    private String deliveryChannel;

    public AuthInitResponse() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getChallengeId() {
        return challengeId;
    }

    public void setChallengeId(String challengeId) {
        this.challengeId = challengeId;
    }

    public Integer getOtpTtl() {
        return otpTtl;
    }

    public void setOtpTtl(Integer otpTtl) {
        this.otpTtl = otpTtl;
    }

    public String getDeliveryChannel() {
        return deliveryChannel;
    }

    public void setDeliveryChannel(String deliveryChannel) {
        this.deliveryChannel = deliveryChannel;
    }
}
